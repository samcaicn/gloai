package com.bytedance.applog.engine;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogHelper;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.BDInstallInitHook;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.UriConfig;
import com.bytedance.applog.adaptor.OldAppLogDataMigrator;
import com.bytedance.applog.bdinstall.BdInstallImpl;
import com.bytedance.applog.bdinstall.IBdInstallService;
import com.bytedance.applog.collector.Collector;
import com.bytedance.applog.engine.Session;
import com.bytedance.applog.exception.GlobalExceptionHandler;
import com.bytedance.applog.exception.UncaughtExceptionCallback;
import com.bytedance.applog.filter.AbstractEventFilter;
import com.bytedance.applog.filter.HandlerEventFilter;
import com.bytedance.applog.filter.IEventFilter;
import com.bytedance.applog.filter.SamplingFilter;
import com.bytedance.applog.forward.EventForward;
import com.bytedance.applog.isolate.DataIsolateKey;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.applog.manager.AppLogCache;
import com.bytedance.applog.manager.ConfigManager;
import com.bytedance.applog.manager.DeviceManager;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.applog.monitor.MonitorState;
import com.bytedance.applog.priority.EventPriority;
import com.bytedance.applog.priority.EventPriorityItem;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.store.BaseData;
import com.bytedance.applog.store.DbStore;
import com.bytedance.applog.store.Event;
import com.bytedance.applog.store.EventMisc;
import com.bytedance.applog.store.EventV3;
import com.bytedance.applog.store.ForwardEvent;
import com.bytedance.applog.store.Launch;
import com.bytedance.applog.store.Pack;
import com.bytedance.applog.store.Page;
import com.bytedance.applog.task.TaskPresenter;
import com.bytedance.applog.task.TeaThread;
import com.bytedance.applog.throttle.BackoffController;
import com.bytedance.applog.util.BlockHelper;
import com.bytedance.applog.util.EventsSenderUtils;
import com.bytedance.applog.util.SensitiveUtils;
import com.bytedance.applog.util.UriConstants;
import com.bytedance.applog.util.Utils;
import com.bytedance.bdinstall.ah;
import com.bytedance.bdinstall.am;
import com.bytedance.bdinstall.r;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Engine implements Handler.Callback, Comparator<BaseData> {
    private static final int INTERVAL_PROCESS = 5;
    private static final int MSG_BG_SESSION_TASK = 22;
    private static final int MSG_BG_SESSION_TASK_LIFECYCLE = 23;
    private static final int MSG_CHECK_AB_CONFIG = 13;
    private static final int MSG_CHECK_STATE_READY = 2;
    private static final int MSG_CHECK_WORKER = 6;
    private static final int MSG_CLEAR_ABD_SET_ENV = 21;
    private static final int MSG_CLEAR_WHEN_SWITCH_CHILD_MODE = 18;
    private static final int MSG_DO_APPLOG_MIGRATE = 24;
    private static final int MSG_PROCESS = 4;
    private static final int MSG_PROCESS_CACHE = 10;
    private static final int MSG_RESET_AND_REINSTALL = 20;
    private static final int MSG_RESET_WHEN_SWITCH_CHILD_MODE = 19;
    private static final int MSG_SAVE_REAL_TIME = 8;
    private static final int MSG_SEND_IMMEDIATELY = 14;
    private static final int MSG_SET_UUID = 12;
    private static final int MSG_START_BDINSTALL_SERVICE = 1;
    private static final int MSG_START_WORK = 3;
    private static final int MSG_TERM = 7;
    private static final int MSG_UPDATE_PACK_SEND_RESULT = 16;
    private static final int MSG_UPDATE_SENDER_WORK = 17;
    private static final long REAL_FAIL_INTERVAL = 60000;
    private static final int STATE_BDINSTALL_ON_LOAD = 2;
    private static final int STATE_BDINSTALL_ON_UPDATE = 4;
    private static final int STATE_DEVICE_HEADER_READY = 8;
    private static final int STATE_START_BDINSTALL_SERVICE = 1;
    private static final int STATE_START_NET_WORK = 16;
    private static final long TERMINATE_IMMEDIATELY_DELAY = 500;
    private static final List<String> logTags = Collections.singletonList("Engine");
    private final AppLogCache appLogCache;
    private volatile TaskPresenter bgTaskPresenter;
    private final HandlerEventFilter handlerEventFilter;
    private final AppLogInstance mAppLogInst;
    private final IBdInstallService mBDInstallService;
    private final ConfigManager mConfig;
    private Configer mConfiger;
    private final ArrayList<BaseData> mDataList;
    private volatile DbStore mDbStore;
    private final List<AbsDelayedTask> mDelayedTasks;
    private final DeviceManager mDevice;
    private volatile int mEngineState;
    private volatile AbstractEventFilter mEventFilter;
    private volatile InitConfig.IpcDataChecker mIpcDataChecker;
    private volatile long mLastFlushTime;
    private volatile Handler mNetHandler;
    private final Looper mNtLooper;
    private long mRealFailTs;
    private List<BaseWorker> mSenderList;
    private final Session mSession;
    private volatile boolean mStarted;
    private UriConfig mUriConfig;
    volatile boolean mUuidChanged;
    private final Handler mWorkHandler;
    private final ArrayList<BaseWorker> mWorkers;
    private volatile SamplingFilter samplingFilter;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class PackSendResult {
        public ArrayList<Pack> mSended = new ArrayList<>();
        public ArrayList<Pack> mFailed = new ArrayList<>();
    }

    static /* synthetic */ void access$500(Engine engine, List list, EventPriorityItem eventPriorityItem, String[] strArr) {
        engine.handleRealTimeEvents((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), eventPriorityItem, strArr);
    }

    @Override // java.util.Comparator
    public /* synthetic */ int compare(BaseData baseData, BaseData baseData2) {
        return compare2((BaseData) ZeusTransformUtils.preCheckCast(baseData, BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (BaseData) ZeusTransformUtils.preCheckCast(baseData2, BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    abstract class AbsDelayedTask<T> {
        protected T mParam;

        public abstract void deferExcute();

        AbsDelayedTask(T t) {
            this.mParam = t;
        }
    }

    public AppLogInstance getAppLog() {
        return this.mAppLogInst;
    }

    public Session getSession() {
        return this.mSession;
    }

    public String getSessionId() {
        return this.mSession.getId();
    }

    public void destroy() {
        if (this.mNetHandler != null) {
            this.mNetHandler.removeCallbacksAndMessages(null);
            this.mNetHandler.getLooper().quit();
        }
        Handler handler = this.mWorkHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.mWorkHandler.getLooper().quit();
        }
        try {
            Thread.sleep(100L);
        } catch (InterruptedException unused) {
        }
    }

    public Engine(AppLogInstance appLogInstance, ConfigManager configManager, DeviceManager deviceManager, IBdInstallService iBdInstallService, BDInstallInitHook bDInstallInitHook, AppLogCache appLogCache) {
        IBdInstallService iBdInstallService2 = (IBdInstallService) ZeusTransformUtils.wrapperContextForParams(iBdInstallService, IBdInstallService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        BDInstallInitHook bDInstallInitHook2 = (BDInstallInitHook) ZeusTransformUtils.wrapperContextForParams(bDInstallInitHook, BDInstallInitHook.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mDataList = new ArrayList<>(32);
        this.mWorkers = new ArrayList<>(4);
        this.mDelayedTasks = new ArrayList();
        this.mEngineState = 0;
        this.mAppLogInst = appLogInstance;
        this.mConfig = configManager;
        configManager.setEngine(this);
        this.mDevice = deviceManager;
        this.appLogCache = appLogCache;
        this.mSession = new Session(this);
        this.mBDInstallService = iBdInstallService2;
        this.handlerEventFilter = new HandlerEventFilter(appLogInstance);
        String appId = getAppLog().getAppId();
        HandlerThread handlerThread = new HandlerThread("bd_tracker_w:" + appId);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), this);
        this.mWorkHandler = handler;
        HandlerThread handlerThread2 = new HandlerThread("bd_tracker_n:" + appId);
        handlerThread2.start();
        Looper looper = handlerThread2.getLooper();
        this.mNtLooper = looper;
        iBdInstallService2.init(configManager, getUriConfig().getInstallEnv(), looper, bDInstallInitHook2);
        if (appLogInstance.isEnableEventSampling()) {
            this.samplingFilter = SamplingFilter.parseEventSamplingFromLocal(this, AppLogHelper.getInstanceSpName(appLogInstance, "sampling_list"));
        }
        if (configManager.autoStart()) {
            this.mStarted = true;
            handler.sendEmptyMessage(1);
            handler.sendEmptyMessageDelayed(2, 200L);
        }
        handler.sendEmptyMessage(10);
        if (configManager.getInitConfig().getIpcDataChecker() != null && !configManager.isMainProcess()) {
            this.mIpcDataChecker = configManager.getInitConfig().getIpcDataChecker();
        }
        if (getAppLog().isMigrateOldAppLogDataEnabled() && AppLogHelper.isGlobalInstance(getAppLog())) {
            handler.sendEmptyMessageDelayed(24, 10000L);
        }
    }

    public Context getContext() {
        return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getAppLog().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public DbStore getDbStore() {
        if (this.mDbStore == null) {
            synchronized (this) {
                DbStore dbStore = this.mDbStore;
                if (dbStore == null) {
                    dbStore = new DbStore(this, getConfig().getInitConfig().getDbName());
                }
                this.mDbStore = dbStore;
            }
        }
        return this.mDbStore;
    }

    public long getBackgroundSessionKeepMills() {
        return getAppLog().isTerminateImmediately() ? TERMINATE_IMMEDIATELY_DELAY : getConfig().getSessionLife();
    }

    public void onBgSessionTaskResume() {
        Handler handler = this.mWorkHandler;
        if (handler != null) {
            handler.obtainMessage(22, true).sendToTarget();
        }
    }

    public void onBgSessionTaskPause() {
        Handler handler = this.mWorkHandler;
        if (handler != null) {
            handler.obtainMessage(22, false).sendToTarget();
        }
    }

    public DeviceManager getDm() {
        return this.mDevice;
    }

    public void setLanguageAndRegion(String str, String str2) {
        this.mBDInstallService.updateLanguageAndRegion((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, str2);
        workImmediately(this.mConfiger, 0);
    }

    public void setUriConfig(UriConfig uriConfig) {
        this.mUriConfig = uriConfig;
        this.mBDInstallService.setUriRuntime(uriConfig.getInstallEnv());
    }

    public UriConfig getUriConfig() {
        if (this.mUriConfig == null) {
            UriConfig uriConfig = getConfig().getInitConfig().getUriConfig();
            this.mUriConfig = uriConfig;
            if (uriConfig == null) {
                this.mUriConfig = UriConstants.createUriConfig(0);
            }
        }
        return this.mUriConfig;
    }

    public void start() {
        if (this.mStarted) {
            return;
        }
        this.mStarted = true;
        this.mWorkHandler.sendEmptyMessage(1);
        this.mWorkHandler.sendEmptyMessageDelayed(2, 200L);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int dumpData;
        if (message.what != 1) {
            BlockHelper.tryBlock();
        }
        switch (message.what) {
            case 1:
                this.mEngineState |= 1;
                if (this.mConfig.isMainProcess()) {
                    this.mBDInstallService.addDataObserver();
                    this.mBDInstallService.addHeaderAndInstallFinishListener(new BdInstallImpl.OnHeaderAndInstallInfoCallback() { // from class: com.bytedance.applog.engine.Engine.1
                        @Override // com.bytedance.applog.bdinstall.BdInstallImpl.OnHeaderAndInstallInfoCallback
                        public void onLoad(JSONObject jSONObject, ah ahVar) {
                            Engine.this.mEngineState |= 2;
                            Engine.this.onGotHeader(jSONObject);
                            Engine.this.getAppLog().getLogger().info(Engine.logTags, "bdinstall onLoad", new Object[0]);
                        }

                        @Override // com.bytedance.applog.bdinstall.BdInstallImpl.OnHeaderAndInstallInfoCallback
                        public void onUpdate(JSONObject jSONObject, ah ahVar) {
                            Engine.this.mEngineState |= 4;
                            Engine.this.onGotHeader(jSONObject);
                            Engine.this.getAppLog().getLogger().info(Engine.logTags, "bdinstall onUpdate", new Object[0]);
                        }
                    });
                }
                IAppLogLogger logger = getAppLog().getLogger();
                List<String> list = logTags;
                logger.info(list, "start bdinstall service begin", new Object[0]);
                this.mBDInstallService.start();
                getAppLog().getLogger().info(list, "start bdinstall service end", new Object[0]);
                return true;
            case 2:
                if (this.mConfig.isMainProcess()) {
                    if (this.mDevice.isHeaderReady()) {
                        this.mEngineState |= 8;
                        this.mNetHandler = new Handler(this.mNtLooper, this);
                        this.mNetHandler.sendEmptyMessage(3);
                        if (this.mDataList.size() > 0) {
                            this.mWorkHandler.removeMessages(4);
                            this.mWorkHandler.sendEmptyMessageDelayed(4, 1000L);
                        }
                        getAppLog().getLogger().info(logTags, "net handler start work", new Object[0]);
                    } else {
                        this.mWorkHandler.removeMessages(2);
                        JSONObject jSONObject = new JSONObject();
                        if (this.mBDInstallService.getCurrentHeader(jSONObject) && this.mDevice.isValidDidAndIid(jSONObject)) {
                            this.mDevice.updateHeader(jSONObject);
                            this.mWorkHandler.sendEmptyMessage(2);
                        } else {
                            this.mWorkHandler.sendEmptyMessageDelayed(2, 1000L);
                        }
                    }
                }
                return true;
            case 3:
                this.mEngineState |= 16;
                if (getAppLog().isInsertEventOptEnabled()) {
                    GlobalExceptionHandler.getInstance().addExceptionCallback(new UncaughtExceptionCallback() { // from class: com.bytedance.applog.engine.Engine.2
                        @Override // com.bytedance.applog.exception.UncaughtExceptionCallback
                        public void onException(Thread thread, Throwable th) {
                            Engine.this.process(null, false);
                        }
                    });
                }
                if (!TextUtils.isEmpty(getUriConfig().getSettingUri())) {
                    Configer configer = new Configer(this);
                    this.mConfiger = configer;
                    this.mWorkers.add(configer);
                }
                List<BaseWorker> senderList = getSenderList();
                this.mSenderList = senderList;
                this.mWorkers.addAll(senderList);
                checkAppUpdate();
                this.mNetHandler.removeMessages(6);
                this.mNetHandler.sendEmptyMessage(6);
                recordDbSize();
                if (!LogUtils.isDisabled()) {
                    LogUtils.sendJsonFetcher("start_end", new EventBus.DataFetcher() { // from class: com.bytedance.applog.engine.Engine.3
                        @Override // com.bytedance.applog.log.EventBus.DataFetcher
                        public Object fetch() {
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                jSONObject2.put("appId", Engine.this.mAppLogInst.getAppId());
                                jSONObject2.put("isMainProcess", Engine.this.mConfig.isMainProcess());
                            } catch (Throwable unused) {
                            }
                            return jSONObject2;
                        }
                    });
                }
                return true;
            case 4:
                process((String[]) message.obj, false);
                return true;
            case 5:
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            default:
                getAppLog().getLogger().warn(logTags, "Not support message type", new Object[0]);
                return true;
            case 6:
                this.mNetHandler.removeMessages(6);
                long eventInterval = this.mConfig.getEventInterval();
                if (!this.mConfig.getInitConfig().isSilenceInBackground() || this.mSession.isResume()) {
                    long j = Long.MAX_VALUE;
                    Iterator<BaseWorker> it = this.mWorkers.iterator();
                    while (it.hasNext()) {
                        BaseWorker baseWorker = (BaseWorker) ZeusTransformUtils.preCheckCast(it.next(), BaseWorker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (!baseWorker.isStop()) {
                            long checkToWork = baseWorker.checkToWork(message.arg1);
                            if (checkToWork < j) {
                                j = checkToWork;
                            }
                        }
                    }
                    eventInterval = j - System.currentTimeMillis();
                }
                Message obtainMessage = this.mNetHandler.obtainMessage(6);
                obtainMessage.arg1 = 2;
                this.mNetHandler.sendMessageDelayed(obtainMessage, eventInterval);
                if (this.mDelayedTasks.size() > 0) {
                    synchronized (this.mDelayedTasks) {
                        Iterator<AbsDelayedTask> it2 = this.mDelayedTasks.iterator();
                        while (it2.hasNext()) {
                            AbsDelayedTask absDelayedTask = (AbsDelayedTask) ZeusTransformUtils.preCheckCast(it2.next(), AbsDelayedTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (absDelayedTask != null) {
                                absDelayedTask.deferExcute();
                            }
                        }
                        this.mDelayedTasks.clear();
                    }
                }
                return true;
            case 7:
                getAppLog().getLogger().debug(logTags, "Terminate created", new Object[0]);
                synchronized (this.mDataList) {
                    this.mDataList.add(Session.getTermTrigger());
                }
                process(null, false);
                return true;
            case 8:
                ArrayList<BaseData> arrayList = (ArrayList) ZeusTransformUtils.preCheckCast(message.obj, ArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Iterator<BaseData> it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    BaseData baseData = (BaseData) ZeusTransformUtils.preCheckCast(it3.next(), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (baseData.getPriority() == 0) {
                        baseData.setPriority(-1);
                    }
                }
                getDbStore().save(arrayList);
                return true;
            case 10:
                synchronized (this.mDataList) {
                    dumpData = this.appLogCache.dumpData(this.mDataList);
                }
                getAppLog().getLogger().debug(logTags, "dump cache data count: " + dumpData, new Object[0]);
                process(this.appLogCache.getArray(), false);
                return true;
            case 12:
                Object[] objArr = (Object[]) message.obj;
                switchSessionAndSetUuid((String) ZeusTransformUtils.preCheckCast(objArr[0], String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Page) ZeusTransformUtils.preCheckCast(objArr[1], Page.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return true;
            case 14:
                process(null, true);
                return true;
            case 17:
                getAppLog().getLogger().info(logTags, "Start to update sender workers...", new Object[0]);
                this.mWorkers.removeAll(this.mSenderList);
                List<BaseWorker> senderList2 = getSenderList();
                this.mSenderList = senderList2;
                this.mWorkers.addAll(0, senderList2);
                return true;
            case 18:
                ChildModeParam childModeParam = (ChildModeParam) ZeusTransformUtils.preCheckCast(message.obj, ChildModeParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                doClearWhenSwitchChildMode(childModeParam.childMode);
                if (childModeParam.countDownLatch != null) {
                    childModeParam.countDownLatch.countDown();
                }
                return true;
            case 19:
                ChildModeParam childModeParam2 = (ChildModeParam) ZeusTransformUtils.preCheckCast(message.obj, ChildModeParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                doResetWhenSwitchChildMode(childModeParam2.childMode, childModeParam2.timeout, childModeParam2.listener);
                if (childModeParam2.countDownLatch != null) {
                    childModeParam2.countDownLatch.countDown();
                }
                return true;
            case 20:
                ChildModeParam childModeParam3 = (ChildModeParam) ZeusTransformUtils.preCheckCast(message.obj, ChildModeParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                doResetAndReInstall(childModeParam3.timeout, childModeParam3.listener);
                if (childModeParam3.countDownLatch != null) {
                    childModeParam3.countDownLatch.countDown();
                }
                return true;
            case 21:
                ChildModeParam childModeParam4 = (ChildModeParam) ZeusTransformUtils.preCheckCast(message.obj, ChildModeParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                doClearAndSetEnv();
                if (childModeParam4.countDownLatch != null) {
                    childModeParam4.countDownLatch.countDown();
                }
                return true;
            case 22:
                if (ZeusTransformUtils.instanceOf(message.obj, Boolean.class)) {
                    handleBgSessionTask(((Boolean) ZeusTransformUtils.preCheckCast(message.obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
                }
                return true;
            case 23:
                if (ZeusTransformUtils.instanceOf(message.obj, Page.class)) {
                    handleBgSessionTaskPage((Page) ZeusTransformUtils.preCheckCast(message.obj, Page.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                return true;
            case 24:
                OldAppLogDataMigrator.migrateStayDuration(getAppLog(), getDbStore());
                OldAppLogDataMigrator.migrateEvents(getAppLog(), getDbStore());
                OldAppLogDataMigrator.migrateQueueLogs(getAppLog(), getDbStore());
                return true;
        }
    }

    public TaskPresenter getBgTaskPresenter() {
        if (this.bgTaskPresenter == null) {
            synchronized (this) {
                TaskPresenter taskPresenter = this.bgTaskPresenter;
                if (taskPresenter == null) {
                    taskPresenter = new TaskPresenter(getAppLog(), getDbStore(), this.mDevice);
                }
                this.bgTaskPresenter = taskPresenter;
            }
        }
        return this.bgTaskPresenter;
    }

    private void handleBgSessionTask(boolean z) {
        if (!getAppLog().isEnableBgSessionTask()) {
            getAppLog().getLogger().info(logTags, "[Task] Background session task is not enabled, isResume = {} will not work!", Boolean.valueOf(z));
            return;
        }
        TaskPresenter bgTaskPresenter = getBgTaskPresenter();
        if (z) {
            bgTaskPresenter.onTaskResume();
        } else {
            bgTaskPresenter.onTaskPause();
        }
    }

    private void handleBgSessionTaskPage(Page page) {
        if (getAppLog().isEnableBgSessionTask()) {
            TaskPresenter bgTaskPresenter = getBgTaskPresenter();
            if (page.isResumeEvent()) {
                bgTaskPresenter.onExitBg(page.ts, page.sid);
            } else {
                bgTaskPresenter.onEnterBg(page.ts, page.sid);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGotHeader(JSONObject jSONObject) {
        this.mDevice.updateHeader(jSONObject);
        if ((this.mEngineState & 8) == 0) {
            this.mWorkHandler.removeMessages(2);
            this.mWorkHandler.sendEmptyMessage(2);
        }
    }

    private List<BaseWorker> getSenderList() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        EventPriority eventPriority = this.mConfig.getEventPriority();
        if (eventPriority == null || !eventPriority.isValid()) {
            z = false;
        } else {
            Iterator<EventPriorityItem> it = eventPriority.getEventPriorityItemMap().values().iterator();
            while (it.hasNext()) {
                EventPriorityItem eventPriorityItem = (EventPriorityItem) ZeusTransformUtils.preCheckCast(it.next(), EventPriorityItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (eventPriorityItem != null && eventPriorityItem.getPriority() != 0) {
                    arrayList.add(new Sender(this, eventPriorityItem));
                }
            }
            z = true;
        }
        if (!z) {
            arrayList.add(new Sender(this));
        }
        EventForward eventForward = this.mConfig.getEventForward();
        if (eventForward != null && eventForward.isEnabled()) {
            arrayList.add(new ForwardSender(this, eventForward));
        }
        return arrayList;
    }

    private void monitorRealtimeEvent(MonitorState monitorState, int i) {
        getAppLog().getMonitor().recordCount(MonitorKey.event_v3, monitorState, i);
        getAppLog().getMonitor().recordCount(MonitorKey.real_event, monitorState, i);
    }

    public void process(String[] strArr, boolean z) {
        ArrayList<BaseData> arrayList;
        synchronized (this.mDataList) {
            arrayList = (ArrayList) ZeusTransformUtils.preCheckCast(this.mDataList.clone(), ArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.mDataList.clear();
        }
        if (strArr != null) {
            arrayList.ensureCapacity(arrayList.size() + strArr.length);
            for (String str : strArr) {
                BaseData fromIpc = BaseData.fromIpc(str);
                if (fromIpc != null && (!Utils.isNotEmpty(fromIpc.getAppId()) || Utils.equal(getAppLog().getAppId(), fromIpc.getAppId()))) {
                    arrayList.add(fromIpc);
                }
            }
        }
        notifyEventObserverBeforeProcess(arrayList);
        filterEvent(arrayList);
        boolean filterBlock = this.mConfig.filterBlock(arrayList);
        if (this.mAppLogInst.isTouristMode() && !this.mAppLogInst.isEnableEventInTouristMode()) {
            getAppLog().getLogger().info(logTags, "not process events in tourist mode", new Object[0]);
            return;
        }
        if (arrayList.size() > 0) {
            if (this.mConfig.isMainProcess()) {
                if (filterBlock || arrayList.size() > 100) {
                    saveAndSend(arrayList);
                } else {
                    Iterator<BaseData> it = arrayList.iterator();
                    while (it.hasNext()) {
                        receive((BaseData) ZeusTransformUtils.preCheckCast(it.next(), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }
                }
            } else {
                Intent intent = new Intent((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Class<?>) Collector.class);
                int size = arrayList.size();
                String[] strArr2 = new String[size];
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    strArr2[i2] = ((BaseData) ZeusTransformUtils.preCheckCast(arrayList.get(i2), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toIpcJson().toString();
                    i += strArr2[i2].length();
                }
                boolean z2 = true;
                if (i >= 307200 && this.mIpcDataChecker != null) {
                    try {
                        z2 = this.mIpcDataChecker.checkIpcData(strArr2);
                    } catch (Throwable th) {
                        getAppLog().getLogger().warn(logTags, "check ipc data", th);
                    }
                    getAppLog().getLogger().error(logTags, "IPC over 300k", new Object[0]);
                }
                if (z2) {
                    intent.putExtra(Collector.KEY_DATA, strArr2);
                    ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).sendBroadcast(intent);
                }
            }
        }
        if (z && this.mConfig.isMainProcess() && this.mConfig.isFlushEnabled()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - this.mLastFlushTime) > 10000) {
                this.mLastFlushTime = currentTimeMillis;
                workImmediately(this.mSenderList, 4);
            }
        }
    }

    private void notifyEventObserverBeforeProcess(List<BaseData> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (getAppLog().getEventObserverHolder().noStage(2)) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            BaseData baseData = (BaseData) ZeusTransformUtils.preCheckCast(it.next(), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                if (ZeusTransformUtils.instanceOf(baseData, Event.class)) {
                    Event event = (Event) ZeusTransformUtils.preCheckCast(baseData, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    getAppLog().getEventObserverHolder().onEvent(2, event.category, event.tag, event.label, event.value, event.extValue, event.param);
                } else {
                    if (ZeusTransformUtils.instanceOf(baseData, EventV3.class)) {
                        EventV3 eventV3 = (EventV3) ZeusTransformUtils.preCheckCast(baseData, EventV3.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        getAppLog().getEventObserverHolder().onEventV3(2, eventV3.getEvent(), eventV3.getContent() != null ? new JSONObject(eventV3.getContent()) : null);
                    } else if (ZeusTransformUtils.instanceOf(baseData, EventMisc.class)) {
                        EventMisc eventMisc = (EventMisc) ZeusTransformUtils.preCheckCast(baseData, EventMisc.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        getAppLog().getEventObserverHolder().onMiscEvent(2, eventMisc.getLogType(), eventMisc.getContent() != null ? new JSONObject(eventMisc.getContent()) : null);
                    }
                }
            } catch (Throwable th) {
                getAppLog().getLogger().error(4, "notify event observer before process failed", th, new Object[0]);
            }
        }
    }

    private void saveAndSend(ArrayList<BaseData> arrayList) {
        Collections.sort(arrayList, this);
        ArrayList<BaseData> arrayList2 = new ArrayList<>(arrayList.size());
        EventPriority eventPriority = this.mConfig.getEventPriority();
        Iterator<BaseData> it = arrayList.iterator();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BaseData baseData = (BaseData) ZeusTransformUtils.preCheckCast(it.next(), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            boolean process = this.mSession.process(baseData, arrayList2);
            boolean isResumeEvent = Session.isResumeEvent(baseData);
            if (process && isResumeEvent) {
                z3 = true;
            }
            if (ZeusTransformUtils.instanceOf(baseData, Page.class)) {
                if (getAppLog().isEnableBgSessionTask()) {
                    this.mWorkHandler.obtainMessage(23, baseData).sendToTarget();
                }
                z2 = isResumeEvent;
                z = true;
            } else if (ZeusTransformUtils.instanceOf(baseData, EventV3.class)) {
                EventV3 eventV3 = (EventV3) ZeusTransformUtils.preCheckCast(baseData, EventV3.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                eventV3.updateEventPriority(eventPriority);
                handleEventForward(eventV3, arrayList2);
            } else if (ZeusTransformUtils.instanceOf(baseData, Session.TermTrigger.class)) {
                z4 = true;
            }
        }
        bypassToEventSender(arrayList2);
        filterRealEvent(arrayList2);
        getDbStore().save(arrayList2);
        if (z) {
            if (z2) {
                this.mWorkHandler.removeMessages(7);
            } else {
                this.mWorkHandler.sendEmptyMessageDelayed(7, getBackgroundSessionKeepMills());
            }
        }
        if (z3 || z4) {
            workImmediately(this.mSenderList, z3 ? 1 : 3);
            List<BaseWorker> list = this.mSenderList;
            if (list == null || list.isEmpty() || (2 & this.mEngineState) != 0) {
                return;
            }
            getAppLog().getMonitor().record(MonitorKey.engine, MonitorState.bdinstall_lost_header_ready_callback);
            Bundle bundle = new Bundle();
            bundle.putInt("engine_state", this.mEngineState);
            this.mAppLogInst.onEventV3("bdinstall_lost_callback", bundle);
            return;
        }
        if (this.mNetHandler != null) {
            this.mNetHandler.removeMessages(6);
            Message obtainMessage = this.mNetHandler.obtainMessage(6);
            obtainMessage.arg1 = 2;
            this.mNetHandler.sendMessage(obtainMessage);
        }
    }

    private void handleEventForward(EventV3 eventV3, ArrayList<BaseData> arrayList) {
        if (this.mConfig.getEventForward() == null || !this.mConfig.getEventForward().isEnabled()) {
            return;
        }
        EventForward eventForward = this.mConfig.getEventForward();
        String event = eventV3.getEvent();
        if (eventForward.hasEvent(event)) {
            getAppLog().getLogger().info(4, "Event: {} is match forward...", event);
            arrayList.add(ForwardEvent.fromEventV3(eventV3));
        }
    }

    private void filterRealEvent(List<BaseData> list) {
        List<BaseData> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.mDevice.isHeaderReady() && System.currentTimeMillis() - this.mRealFailTs >= 60000) {
            ArrayList<BaseData> filterReal = this.mConfig.filterReal(list2);
            if (filterReal == null || filterReal.size() <= 0) {
                return;
            }
            TeaThread.getInst().post(new Runnable(this, filterReal) { // from class: com.bytedance.applog.engine.Engine.4
                final /* synthetic */ Engine this$0;
                final /* synthetic */ List val$realData;

                {
                    List list3 = (List) ZeusTransformUtils.wrapperContextForParams(filterReal, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.this$0 = this;
                    this.val$realData = list3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    EventPriorityItem eventPriorityItem = this.this$0.mConfig.getEventPriorityItem(0);
                    Engine.access$500(this.this$0, this.val$realData, eventPriorityItem, this.this$0.getAppLog().getApiParamsUtil().getSendLogUris(this.this$0, true, eventPriorityItem));
                }
            });
            getAppLog().getMonitor().recordCount(MonitorKey.real_event, MonitorState.init, filterReal.size());
            return;
        }
        Iterator<BaseData> it = list2.iterator();
        while (it.hasNext()) {
            BaseData baseData = (BaseData) ZeusTransformUtils.preCheckCast(it.next(), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (baseData.getPriority() == 0) {
                baseData.setPriority(-1);
            }
        }
    }

    private void workImmediately(BaseWorker baseWorker, int i) {
        if (this.mNetHandler == null || baseWorker == null) {
            return;
        }
        baseWorker.setImmediately();
        if (Looper.myLooper() == this.mNetHandler.getLooper()) {
            if (baseWorker.isStop()) {
                return;
            }
            baseWorker.checkToWork(i);
        } else {
            this.mNetHandler.removeMessages(6);
            Message obtainMessage = this.mNetHandler.obtainMessage(6);
            obtainMessage.arg1 = i;
            this.mNetHandler.sendMessage(obtainMessage);
        }
    }

    private void workImmediately(List<? extends BaseWorker> list, int i) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            workImmediately((BaseWorker) ZeusTransformUtils.preCheckCast(it.next(), BaseWorker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        }
    }

    public void receive(BaseData baseData) {
        int size;
        if (baseData.ts == 0) {
            getAppLog().getLogger().error(logTags, "receive zero ts", new Object[0]);
        }
        synchronized (this.mDataList) {
            size = this.mDataList.size();
            this.mDataList.add(baseData);
        }
        boolean instanceOf = ZeusTransformUtils.instanceOf(baseData, Page.class);
        if (getAppLog().isInsertEventOptEnabled()) {
            if (instanceOf || (size + 1) % getAppLog().getBatchProcessEventCount() == 0) {
                this.mWorkHandler.removeMessages(4);
                this.mWorkHandler.sendEmptyMessage(4);
            } else if (!this.mWorkHandler.hasMessages(4)) {
                this.mWorkHandler.sendEmptyMessageDelayed(4, getAppLog().getBatchProcessIntervalMills());
            }
        } else if (size % 5 == 0 || instanceOf) {
            this.mWorkHandler.removeMessages(4);
            if (size != 0 || instanceOf) {
                this.mWorkHandler.sendEmptyMessage(4);
            } else {
                this.mWorkHandler.sendEmptyMessageDelayed(4, 200L);
            }
        }
        monitorEventCacheState(this.mDataList.size());
    }

    public void receive(String[] strArr) {
        this.mWorkHandler.removeMessages(4);
        this.mWorkHandler.obtainMessage(4, strArr).sendToTarget();
    }

    /* renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(BaseData baseData, BaseData baseData2) {
        long j = baseData.ts - baseData2.ts;
        if (j < 0) {
            return -1;
        }
        return j > 0 ? 1 : 0;
    }

    public ConfigManager getConfig() {
        return this.mConfig;
    }

    private void bypassToEventSender(ArrayList<BaseData> arrayList) {
        String type;
        if (EventsSenderUtils.isEnable(this.mAppLogInst.getAppId())) {
            Iterator<BaseData> it = arrayList.iterator();
            while (it.hasNext()) {
                BaseData baseData = (BaseData) ZeusTransformUtils.preCheckCast(it.next(), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!ZeusTransformUtils.instanceOf(baseData, ForwardEvent.class) && (type = EventsSenderUtils.getType(baseData)) != null) {
                    JSONArray jSONArray = new JSONArray();
                    JSONObject packJson = baseData.toPackJson();
                    packJson.remove(LogUtils.KEY_LOCAL_EVENT_ID);
                    jSONArray.put(packJson);
                    EventsSenderUtils.putEvent(this.mAppLogInst.getAppId(), type, jSONArray);
                }
            }
        }
    }

    public void setUserUniqueId(String str) {
        String userUniqueId = this.mDevice.getUserUniqueId();
        if ((TextUtils.isEmpty(str) && !TextUtils.isEmpty(userUniqueId)) || (!TextUtils.isEmpty(str) && !TextUtils.equals(str, userUniqueId))) {
            doSetUuid(str);
        }
        this.mDevice.setUserUniqueId(str);
    }

    public boolean isEventAndParamsHitSamplingDrop(String str, JSONObject jSONObject) {
        if (!getAppLog().isEnableEventSampling() || this.samplingFilter == null) {
            return false;
        }
        return this.samplingFilter.isHitSamplingDrop(str, jSONObject);
    }

    private void switchSessionAndSetUuid(String str, Page page) {
        workImmediately(this.mSenderList, 10);
        if (page == null && (page = getAppLog().getCurPage()) != null) {
            page = (Page) ZeusTransformUtils.preCheckCast(page.m62clone(), Page.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        ArrayList<BaseData> arrayList = new ArrayList<>();
        long currentTimeMillis = System.currentTimeMillis();
        if (page != null) {
            long j = currentTimeMillis - page.ts;
            page.setTs(currentTimeMillis);
            if (j < 0) {
                j = 0;
            }
            page.duration = j;
            page.lastSession = this.mSession.getLastFgId();
            this.mSession.fillSessionParams(page);
            arrayList.add(page);
        }
        doSetUuid(str);
        if (page != null) {
            Page page2 = (Page) ZeusTransformUtils.preCheckCast(page.m62clone(), Page.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            page2.setTs(currentTimeMillis + 1);
            page2.duration = -1L;
            Launch startSession = this.mSession.startSession(page2, arrayList, true);
            if (startSession != null) {
                startSession.lastSession = this.mSession.getLastFgId();
            }
            this.mSession.fillSessionParams(page2);
            arrayList.add(page2);
        }
        if (!arrayList.isEmpty()) {
            getDbStore().save(arrayList);
        }
        workImmediately(this.mSenderList, 10);
    }

    private void doSetUuid(String str) {
        this.mBDInstallService.updateUserUniqueId((Application) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
    }

    public void setEventFilter(AbstractEventFilter abstractEventFilter) {
        this.mEventFilter = abstractEventFilter;
    }

    public void sendImmediately() {
        this.mWorkHandler.removeMessages(14);
        this.mWorkHandler.sendEmptyMessage(14);
    }

    private void filterEvent(ArrayList<BaseData> arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        filterByAbsEventFilter(arrayList, this.handlerEventFilter);
        AbstractEventFilter eventFilterByClient = getAppLog().getEventFilterByClient();
        if (eventFilterByClient != null) {
            filterByAbsEventFilter(arrayList, eventFilterByClient);
        }
        if (getConfig().getInitConfig().isEventFilterEnable() && this.mEventFilter != null) {
            filterByAbsEventFilter(arrayList, this.mEventFilter);
        }
        if (!getAppLog().isEnableEventSampling() || this.samplingFilter == null) {
            return;
        }
        filterByEventSampling(arrayList, this.samplingFilter);
    }

    private void filterByEventSampling(ArrayList<BaseData> arrayList, SamplingFilter samplingFilter) {
        filterByAbsEventFilter(arrayList, samplingFilter);
    }

    private void filterByAbsEventFilter(ArrayList<BaseData> arrayList, IEventFilter iEventFilter) {
        IEventFilter iEventFilter2 = (IEventFilter) ZeusTransformUtils.wrapperContextForParams(iEventFilter, IEventFilter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iEventFilter2.noFilter()) {
            return;
        }
        Iterator<BaseData> it = arrayList.iterator();
        while (it.hasNext()) {
            BaseData baseData = (BaseData) ZeusTransformUtils.preCheckCast(it.next(), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(baseData, EventV3.class)) {
                EventV3 eventV3 = (EventV3) ZeusTransformUtils.preCheckCast(baseData, EventV3.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                tryFilterEvent(it, iEventFilter2, MonitorKey.event_v3, eventV3.getEvent(), eventV3.getContent());
            } else if (ZeusTransformUtils.instanceOf(baseData, Event.class)) {
                Event event = (Event) ZeusTransformUtils.preCheckCast(baseData, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                tryFilterEvent(it, iEventFilter2, MonitorKey.event, event.tag, event.param);
            } else if (ZeusTransformUtils.instanceOf(baseData, EventMisc.class)) {
                tryFilterEvent(it, iEventFilter2, MonitorKey.log_data, "log_data", ((EventMisc) ZeusTransformUtils.preCheckCast(baseData, EventMisc.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContent());
            }
        }
    }

    private void tryFilterEvent(Iterator<BaseData> it, IEventFilter iEventFilter, MonitorKey monitorKey, String str, String str2) {
        Iterator it2 = (Iterator) ZeusTransformUtils.wrapperContextForParams(it, Iterator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (((IEventFilter) ZeusTransformUtils.wrapperContextForParams(iEventFilter, IEventFilter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).filterAndDiscardEvent(monitorKey, str, str2)) {
            it2.remove();
        }
    }

    private void checkAppUpdate() {
        if (this.mDevice.getLastVersionCode() != this.mDevice.getVersionCode() || !TextUtils.equals(this.mConfig.getLastChannel(), this.mConfig.getChannel())) {
            Configer configer = this.mConfiger;
            if (configer != null) {
                configer.setImmediately();
            }
            if (getConfig().getInitConfig().isEventFilterEnable()) {
                setEventFilter(AbstractEventFilter.parseFilterFromServer(getAppLog(), AppLogHelper.getInstanceSpName(getAppLog(), AbstractEventFilter.SP_FILTER_NAME), null));
                return;
            }
            return;
        }
        if (getConfig().getInitConfig().isEventFilterEnable()) {
            setEventFilter(AbstractEventFilter.parseFilterFromLocal(getAppLog(), AppLogHelper.getInstanceSpName(getAppLog(), AbstractEventFilter.SP_FILTER_NAME)));
        }
    }

    private void monitorEventCacheState(int i) {
        if (i <= 0 || i % 500 != 0) {
            return;
        }
        getAppLog().getMonitor().record(MonitorKey.engine, MonitorState.engine_event_cache_overflow);
    }

    private void recordDbSize() {
        File databasePath = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDatabasePath(getConfig().getInitConfig().getDbName());
        if (databasePath != null) {
            getAppLog().getMonitor().recordTime(MonitorKey.database, MonitorState.init, databasePath.length());
        }
    }

    public SamplingFilter getEventSampling() {
        return this.samplingFilter;
    }

    public void setEventSampling(SamplingFilter samplingFilter) {
        this.samplingFilter = samplingFilter;
    }

    public void doUpdatePackSendResult(PackSendResult packSendResult) {
        if (packSendResult != null) {
            if (packSendResult.mSended.isEmpty() && packSendResult.mFailed.isEmpty()) {
                return;
            }
            getDbStore().setResult(packSendResult.mSended, packSendResult.mFailed);
            getAppLog().getMonitor().recordResult(packSendResult.mSended, packSendResult.mFailed);
        }
    }

    public void tryUpdateSenders() {
        if (this.mNetHandler != null) {
            this.mNetHandler.sendEmptyMessage(17);
        }
    }

    public void tryUpdateCongestionMaxRequestFrequency(EventPriorityItem eventPriorityItem, int i) {
        List<BaseWorker> list = this.mSenderList;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<BaseWorker> it = this.mSenderList.iterator();
        while (it.hasNext()) {
            BaseWorker baseWorker = (BaseWorker) ZeusTransformUtils.preCheckCast(it.next(), BaseWorker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(baseWorker, Sender.class)) {
                ((Sender) ZeusTransformUtils.preCheckCast(baseWorker, Sender.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).tryUpdateCongestionMaxRequestFrequency(eventPriorityItem, i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class ChildModeParam {
        boolean childMode;
        CountDownLatch countDownLatch;
        am listener;
        long timeout;

        private ChildModeParam() {
        }
    }

    public void clearWhenSwitchChildMode(boolean z) {
        clearOrResetWhenSwitchChildMode(z, 18, 0L, null);
    }

    public void resetDidWhenSwitchChildMode(boolean z, long j, am amVar) {
        clearOrResetWhenSwitchChildMode(z, 19, j, (am) ZeusTransformUtils.wrapperContextForParams(amVar, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void clearAndSetEnv() {
        clearOrResetWhenSwitchChildMode(false, 21, 0L, null);
    }

    public void resetAndReInstall(long j, am amVar) {
        clearOrResetWhenSwitchChildMode(false, 20, j, (am) ZeusTransformUtils.wrapperContextForParams(amVar, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void forceTimeoutReportSync(long j) {
        if (this.mSenderList == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        Iterator<BaseWorker> it = this.mSenderList.iterator();
        long j2 = j;
        while (it.hasNext()) {
            BaseWorker baseWorker = (BaseWorker) ZeusTransformUtils.preCheckCast(it.next(), BaseWorker.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(baseWorker, Sender.class)) {
                Sender sender = (Sender) ZeusTransformUtils.preCheckCast(baseWorker, Sender.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                sender.getCongestionController().setEnable(false);
                if (j2 > 0) {
                    sender.setWorkTimeout(j2);
                }
                try {
                    sender.doWork(12);
                } catch (Throwable th) {
                    getAppLog().getLogger().error(logTags, "force report by sender:{} failed", sender.getName(), th);
                }
                sender.getCongestionController().setEnable(true);
                sender.setWorkTimeout(0L);
                if (j > 0) {
                    j2 = j - (System.currentTimeMillis() - currentTimeMillis);
                    if (j2 <= 0) {
                        return;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    private String getIsolateKeyValue(DataIsolateKey dataIsolateKey) {
        if (dataIsolateKey == DataIsolateKey.USER_ID) {
            return String.valueOf(getSession().getUserId());
        }
        return null;
    }

    private void clearOrResetWhenSwitchChildMode(boolean z, int i, long j, am amVar) {
        am amVar2 = (am) ZeusTransformUtils.wrapperContextForParams(amVar, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Message obtainMessage = this.mWorkHandler.obtainMessage(i);
        ChildModeParam childModeParam = new ChildModeParam();
        childModeParam.childMode = z;
        childModeParam.listener = amVar2;
        childModeParam.timeout = j;
        childModeParam.countDownLatch = countDownLatch;
        obtainMessage.obj = childModeParam;
        this.mWorkHandler.sendMessage(obtainMessage);
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            getAppLog().getLogger().error(logTags, "clearOrResetWhenSwitchChildMode interrupted", e, new Object[0]);
        }
    }

    private void doClearWhenSwitchChildMode(boolean z) {
        r installEnv = getUriConfig().getInstallEnv();
        this.mBDInstallService.clearInstallInfoWhenSwitchChildMode(new r(installEnv.a(), installEnv.b(), installEnv.c(), z));
        getDbStore().clearAllTables();
        ArrayList<BaseData> arrayList = new ArrayList<>();
        Page curPage = getAppLog().getCurPage();
        if (curPage != null) {
            curPage = (Page) ZeusTransformUtils.preCheckCast(curPage.m62clone(), Page.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (curPage != null) {
            curPage.setTs(System.currentTimeMillis());
            curPage.duration = -1L;
            this.mSession.startSession(curPage, arrayList, true);
            this.mSession.fillSessionParams(curPage);
            arrayList.add(curPage);
        } else {
            this.mSession.startSession(null, arrayList, false);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        getDbStore().save(arrayList);
    }

    private void doResetWhenSwitchChildMode(boolean z, long j, am amVar) {
        am amVar2 = (am) ZeusTransformUtils.wrapperContextForParams(amVar, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        r installEnv = getUriConfig().getInstallEnv();
        this.mBDInstallService.resetInstallInfoWhenSwitchChildMode((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new r(installEnv.a(), installEnv.b(), installEnv.c(), z), j, amVar2);
    }

    private void doClearAndSetEnv() {
        r installEnv = getUriConfig().getInstallEnv();
        this.mBDInstallService.clearAndSetEnv(new r(installEnv.a(), installEnv.b(), installEnv.c(), installEnv.d()));
    }

    private void doResetAndReInstall(long j, am amVar) {
        am amVar2 = (am) ZeusTransformUtils.wrapperContextForParams(amVar, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        r installEnv = getUriConfig().getInstallEnv();
        this.mBDInstallService.resetAndReInstall((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new r(installEnv.a(), installEnv.b(), installEnv.c(), installEnv.d()), j, amVar2);
    }

    private void handleRealTimeEvents(List<BaseData> list, EventPriorityItem eventPriorityItem, String[] strArr) {
        trySendRealTimeEvents(strArr, eventPriorityItem, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), getUriConfig().getCommonHttpHeaders());
    }

    private void trySendRealTimeEvents(String[] strArr, EventPriorityItem eventPriorityItem, List<BaseData> list, Map<String, String> map) {
        List<BaseData> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!sendRealTime(strArr, eventPriorityItem, list2, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            this.mWorkHandler.obtainMessage(8, list2).sendToTarget();
        } else {
            getDbStore().notifyEventObserver(list2);
        }
    }

    private boolean sendRealTime(String[] strArr, EventPriorityItem eventPriorityItem, List<BaseData> list, Map<String, String> map) {
        boolean z;
        List<BaseData> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONObject transferHeader = SensitiveUtils.transferHeader(this.mDevice.getCopiedHeader());
        if (strArr.length > 0) {
            Pack realTimePack = Pack.realTimePack(this.mAppLogInst, list2, transferHeader, eventPriorityItem);
            BackoffController backoffController = eventPriorityItem != null ? eventPriorityItem.getBackoffController() : null;
            int size = list2.size();
            if (backoffController != null && backoffController.backoffLogRequestAsRatio(8)) {
                monitorRealtimeEvent(MonitorState.f_backoff_ratio, size);
                return false;
            }
            if (realTimePack.data == null || realTimePack.data.length <= 0) {
                monitorRealtimeEvent(MonitorState.f_send_check, size);
                return false;
            }
            int send = getAppLog().getApi().send(strArr, realTimePack.data, this, realTimePack.getPackKeyAndIv(), realTimePack.encodeType, realTimePack.encodeHeaders, map2, true);
            realTimePack.failHttpCode = send;
            if (send != 200) {
                if (Api.checkIfJamMsg(send)) {
                    this.mRealFailTs = System.currentTimeMillis();
                }
                monitorRealtimeEvent(MonitorState.f_net, size);
                if (eventPriorityItem != null) {
                    eventPriorityItem.checkPriorityUrisValid(send);
                }
                z = false;
            } else {
                this.mRealFailTs = 0L;
                z = true;
                monitorRealtimeEvent(MonitorState.success, size);
                if (!this.mDevice.isValidDidAndIid()) {
                    monitorRealtimeEvent(MonitorState.f_device_none, size);
                }
            }
            sendRealtimeEventsUpload2Devtools(list2, z);
        } else {
            z = false;
        }
        getAppLog().getLogger().debug(logTags, "sendRealTime, " + z, new Object[0]);
        return z;
    }

    private void sendRealtimeEventsUpload2Devtools(List<BaseData> list, final boolean z) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || list2.isEmpty() || LogUtils.isDisabled()) {
            return;
        }
        final JSONArray jSONArray = new JSONArray();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            BaseData baseData = (BaseData) ZeusTransformUtils.preCheckCast(it.next(), BaseData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (baseData != null && !TextUtils.isEmpty(baseData.localEventId)) {
                jSONArray.put(baseData.localEventId);
            }
        }
        LogUtils.sendJsonFetcher("event_upload_eid", new EventBus.DataFetcher() { // from class: com.bytedance.applog.engine.Engine.5
            @Override // com.bytedance.applog.log.EventBus.DataFetcher
            public Object fetch() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("$$APP_ID", Engine.this.getAppLog().getAppId());
                    jSONObject.put("$$EVENT_LOCAL_ID_ARRAY", jSONArray);
                    jSONObject.put("$$UPLOAD_STATUS", z ? "success" : "failed");
                } catch (JSONException unused) {
                }
                return jSONObject;
            }
        });
    }
}
