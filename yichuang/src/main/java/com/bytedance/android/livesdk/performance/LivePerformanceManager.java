package com.bytedance.android.livesdk.performance;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.android.livehostapi.platform.depend.FpsMonitorCallback;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.config.LiveGpuMonitorConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.performance.IStallCallback;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.Set;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LivePerformanceManager implements IPerformanceManager {
    public static final int DURATION_DELAY = 3;
    public static final int DURATION_FPS = 4;
    public static final int INTERVAL_MIN = 2;
    public static final int INTERVAL_RESIDENT = 1;
    private final FpsMonitorCallback fpsMonitorCallback;
    private final Runnable fpsRunnable;
    private volatile boolean isFPSMonitoring;
    private volatile boolean isPerformanceMonitoring;
    private volatile boolean isTimerMonitoring;
    private final Runnable mBasePerformanceRunnable;
    private final e mDegradeStrategyManager;
    private long mEnterOnePlayRoomTime;
    private com.bytedance.android.livesdk.performance.a_.f mJsonPerformanceReporter;
    private long mLastMonitorTimestamp;
    private com.bytedance.android.livesdk.chatroom.room.b.a mLiveMkStallManager;
    private final com.bytedance.android.livesdk.performance.c_.b mLivePlayerStallManager;
    private com.bytedance.android.livesdk.performance.b_.a mLoadStallManager;
    private Handler mMainHandler;
    private final i mModulesManager;
    private final PerformanceCacheData mPerformanceCacheData;
    private IHostPerformanceMonitor mPerformanceMonitor;
    private com.bytedance.android.livesdk.performance.d_.i mPerformanceReporterV2;
    private com.bytedance.android.livesdk.performance.c_.c mPlayerStallMonitor;
    private long mStartFpsMonitorTime;
    private int mTimerCollectionTag;
    private Handler mWorkHandler;
    private HandlerThread mWorkThread;
    private final Runnable timerMonitorRunnable;

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onEnterRoom() {
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onExitPlay() {
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onExitRoom() {
    }

    public LivePerformanceManager() {
        com.bytedance.android.livesdk.performance.c_.b bVar = new com.bytedance.android.livesdk.performance.c_.b();
        this.mLivePlayerStallManager = bVar;
        this.mDegradeStrategyManager = new e();
        i iVar = new i();
        this.mModulesManager = iVar;
        this.mLoadStallManager = new com.bytedance.android.livesdk.performance.b_.a(this, bVar);
        this.mLiveMkStallManager = new com.bytedance.android.livesdk.chatroom.room.b.a(this, new com.bytedance.android.livesdk.performance.c_.b());
        this.mPerformanceCacheData = new PerformanceCacheData();
        this.mTimerCollectionTag = -1;
        this.mStartFpsMonitorTime = -1L;
        this.mEnterOnePlayRoomTime = -1L;
        this.mJsonPerformanceReporter = new com.bytedance.android.livesdk.performance.a_.f(iVar);
        this.mPerformanceReporterV2 = new com.bytedance.android.livesdk.performance.d_.i(iVar);
        this.mBasePerformanceRunnable = new Runnable() { // from class: com.bytedance.android.livesdk.performance.LivePerformanceManager.1
            @Override // java.lang.Runnable
            public void run() {
                Room currentRoom;
                if (LivePerformanceManager.this.mPerformanceMonitor != null) {
                    LivePerformanceManager.this.mPerformanceCacheData.a(LivePerformanceManager.this.mPerformanceMonitor.getCpuRate());
                    LivePerformanceManager.this.mPerformanceCacheData.a(LivePerformanceManager.this.mPerformanceMonitor.getGpuUsage());
                    LivePerformanceManager.this.mPerformanceCacheData.b(LivePerformanceManager.this.mPerformanceMonitor.getMemory());
                    LivePerformanceManager.this.mPerformanceCacheData.c(h.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                    float c = c.a().c();
                    LivePerformanceManager.this.mPerformanceCacheData.a(c);
                    IGiftService iGiftService = (IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (iGiftService != null) {
                        iGiftService.updateHotRoomInfo(c, -1.0d, -1.0d);
                    }
                    if (!LivePerformanceManager.this.mPerformanceCacheData.getB()) {
                        LivePerformanceManager.this.mPerformanceCacheData.a();
                    } else if (iGiftService != null) {
                        iGiftService.updateHotRoomInfo(-1.0f, -1.0d, LivePerformanceManager.this.mPerformanceCacheData.getF());
                    }
                    LivePerformanceManager.this.mPerformanceCacheData.d(LivePerformanceManager.this.mPerformanceMonitor.getCacheInfo());
                    LivePerformanceManager.this.mPerformanceCacheData.b();
                    LivePerformanceManager.this.mPerformanceCacheData.c();
                    LivePerformanceManager.this.mPerformanceCacheData.e(((IHostApp) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostApp.class), IHostApp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getNQEParams());
                    com.bytedance.android.live.room.m mVar = (com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (mVar != null && (currentRoom = mVar.getCurrentRoom()) != null) {
                        LivePerformanceManager.this.mPerformanceCacheData.b(currentRoom.getUserCount());
                    }
                    if (LivePerformanceManager.this.mEnterOnePlayRoomTime <= 0) {
                        LivePerformanceManager.this.mEnterOnePlayRoomTime = System.currentTimeMillis();
                    }
                    LivePerformanceManager.this.mPerformanceCacheData.c(System.currentTimeMillis() - LivePerformanceManager.this.mEnterOnePlayRoomTime);
                }
                LivePerformanceManager.this.isPerformanceMonitoring = false;
                LivePerformanceManager.this.updateLastMonitorTime();
                LivePerformanceManager.this.notifyBaseDataReady();
            }
        };
        this.fpsMonitorCallback = new FpsMonitorCallback() { // from class: com.bytedance.android.livesdk.performance.LivePerformanceManager.2
            public void onDataReady(double d, JSONObject jSONObject) {
                long currentTimeMillis = System.currentTimeMillis() - LivePerformanceManager.this.mStartFpsMonitorTime;
                LivePerformanceManager.this.mStartFpsMonitorTime = -1L;
                LivePerformanceManager.this.mPerformanceCacheData.a(d, jSONObject);
                LivePerformanceManager.this.mPerformanceCacheData.f(LivePerformanceManager.this.mPlayerStallMonitor.b());
                LivePerformanceManager.this.mPerformanceCacheData.a(currentTimeMillis);
                IGiftService iGiftService = (IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (iGiftService != null) {
                    iGiftService.updateHotRoomInfo(-1.0f, d, -1.0d);
                }
                LivePerformanceManager.this.isFPSMonitoring = false;
                LivePerformanceManager.this.updateLastMonitorTime();
                LivePerformanceManager.this.notifyFpsDataReady();
            }
        };
        this.fpsRunnable = new Runnable() { // from class: com.bytedance.android.livesdk.performance.LivePerformanceManager.3
            @Override // java.lang.Runnable
            public void run() {
                if (LivePerformanceManager.this.mPerformanceMonitor != null) {
                    LivePerformanceManager.this.mPerformanceMonitor.stopFpsTracer(LivePerformanceManager.this.fpsMonitorCallback);
                }
            }
        };
        this.timerMonitorRunnable = new Runnable() { // from class: com.bytedance.android.livesdk.performance.LivePerformanceManager.4
            @Override // java.lang.Runnable
            public void run() {
                LivePerformanceManager.this.monitorPerformance(IPerformanceManager.SCENE_RESIDENT);
                if (LivePerformanceManager.this.isTimerMonitoring) {
                    LivePerformanceManager.this.mWorkHandler.postDelayed(LivePerformanceManager.this.timerMonitorRunnable, LivePerformanceManager.this.getDuration(1));
                }
            }
        };
        init();
    }

    public void init() {
        com.bytedance.android.live.m.e.a(IPerformanceManager.class, this);
        if (LiveInitSettingKeys.get_LIVE_PERFORMANCE_SETTING().enable) {
            HandlerThread handlerThread = new HandlerThread("LivePerformanceManagerThread", 0);
            this.mWorkThread = handlerThread;
            handlerThread.start();
            this.mWorkHandler = new Handler(this.mWorkThread.getLooper());
            this.mMainHandler = new Handler(Looper.getMainLooper());
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void startTimerMonitor(int i) {
        this.mTimerCollectionTag = i;
        if (check() && !this.isTimerMonitoring) {
            this.isTimerMonitoring = true;
            startGpuMonitor();
            this.mWorkHandler.removeCallbacks(this.timerMonitorRunnable);
            this.mWorkHandler.post(this.timerMonitorRunnable);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void stopTimerMonitor(int i) {
        if (check() && this.isTimerMonitoring && i == this.mTimerCollectionTag) {
            this.isTimerMonitoring = false;
            stopGpuMonitor();
            this.mWorkHandler.removeCallbacks(this.timerMonitorRunnable);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void monitorPerformance(String str) {
        if (!check() || this.isPerformanceMonitoring || this.isFPSMonitoring || !checkMinInterval()) {
            return;
        }
        this.isPerformanceMonitoring = true;
        this.mPerformanceCacheData.ap();
        this.mPerformanceCacheData.a(str);
        this.mWorkHandler.removeCallbacks(this.mBasePerformanceRunnable);
        this.mWorkHandler.postDelayed(this.mBasePerformanceRunnable, getDuration(3));
        monitorFps();
        if (IPerformanceManager.SCENE_RESIDENT.equals(str) || !this.isTimerMonitoring) {
            return;
        }
        this.mWorkHandler.removeCallbacks(this.timerMonitorRunnable);
        this.mWorkHandler.postDelayed(this.timerMonitorRunnable, getDuration(1));
    }

    private void monitorFps() {
        if (!check() || this.isFPSMonitoring) {
            return;
        }
        this.isFPSMonitoring = true;
        this.mPerformanceMonitor.startFpsTracer();
        this.mPlayerStallMonitor.a();
        this.mStartFpsMonitorTime = System.currentTimeMillis();
        this.mMainHandler.postDelayed(this.fpsRunnable, getDuration(4));
    }

    private boolean check() {
        HandlerThread handlerThread;
        HandlerThread handlerThread2;
        if (!LiveInitSettingKeys.get_LIVE_PERFORMANCE_SETTING().enable) {
            return false;
        }
        if (this.mWorkHandler == null || this.mMainHandler == null || (handlerThread2 = this.mWorkThread) == null || !handlerThread2.isAlive()) {
            init();
        }
        if (this.mPerformanceMonitor == null && TTLiveSDKContext.getHostService() != null) {
            this.mPerformanceMonitor = TTLiveSDKContext.getHostService().l();
        }
        if (this.mPlayerStallMonitor == null) {
            this.mPlayerStallMonitor = new com.bytedance.android.livesdk.performance.c_.c(this.mLivePlayerStallManager);
        }
        initGpuMonitor();
        c.a().registerReceiver();
        return (this.mWorkHandler == null || this.mMainHandler == null || (handlerThread = this.mWorkThread) == null || !handlerThread.isAlive() || this.mPerformanceMonitor == null) ? false : true;
    }

    private boolean checkMinInterval() {
        return System.currentTimeMillis() - this.mLastMonitorTimestamp > getDuration(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLastMonitorTime() {
        if (this.isPerformanceMonitoring || this.isFPSMonitoring) {
            return;
        }
        this.mLastMonitorTimestamp = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyBaseDataReady() {
        runOnUIThread(new Runnable() { // from class: com.bytedance.android.livesdk.performance.-$$Lambda$LivePerformanceManager$43dIwH0tSD6AiE4Twsxv4jX_0Y0
            @Override // java.lang.Runnable
            public final void run() {
                LivePerformanceManager.this.lambda$notifyBaseDataReady$0$LivePerformanceManager();
            }
        });
    }

    public /* synthetic */ void lambda$notifyBaseDataReady$0$LivePerformanceManager() {
        this.mJsonPerformanceReporter.a(this.mPerformanceCacheData);
        this.mPerformanceReporterV2.a(this.mPerformanceCacheData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyFpsDataReady() {
        runOnUIThread(new Runnable() { // from class: com.bytedance.android.livesdk.performance.-$$Lambda$LivePerformanceManager$ShzE4v8he8htl7bAz67oKLuAqqk
            @Override // java.lang.Runnable
            public final void run() {
                LivePerformanceManager.this.lambda$notifyFpsDataReady$1$LivePerformanceManager();
            }
        });
        this.mDegradeStrategyManager.a(this.mPerformanceCacheData);
    }

    public /* synthetic */ void lambda$notifyFpsDataReady$1$LivePerformanceManager() {
        this.mJsonPerformanceReporter.b(this.mPerformanceCacheData);
        this.mPerformanceReporterV2.b(this.mPerformanceCacheData);
    }

    public void runOnUIThread(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable2.run();
        } else {
            this.mMainHandler.post(runnable2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getDuration(int i) {
        long j;
        long j2;
        PerformanceSetting _live_performance_setting = LiveInitSettingKeys.get_LIVE_PERFORMANCE_SETTING();
        if (i == 1) {
            j = 15000;
            if (this.mPerformanceCacheData.getB()) {
                if (_live_performance_setting.residentIntervalAnchor > 0) {
                    j2 = _live_performance_setting.residentIntervalAnchor;
                    return j2;
                }
                return j;
            }
            if (_live_performance_setting.residentInterval > 0) {
                j2 = _live_performance_setting.residentInterval;
                return j2;
            }
            return j;
        }
        if (i == 2) {
            j = 8000;
            if (this.mPerformanceCacheData.getB()) {
                if (_live_performance_setting.minMonitorIntervalAnchor >= 0) {
                    j2 = _live_performance_setting.minMonitorIntervalAnchor;
                    return j2;
                }
                return j;
            }
            if (_live_performance_setting.minMonitorInterval >= 0) {
                j2 = _live_performance_setting.minMonitorInterval;
                return j2;
            }
            return j;
        }
        if (i != 3) {
            if (i != 4) {
                return 0L;
            }
            j = 3000;
            if (this.mPerformanceCacheData.getB()) {
                if (_live_performance_setting.fpsDurationAnchor > 0) {
                    j2 = _live_performance_setting.fpsDurationAnchor;
                }
                return j;
            }
            if (_live_performance_setting.fpsDuration > 0) {
                j2 = _live_performance_setting.fpsDuration;
            }
            return j;
        }
        j2 = _live_performance_setting.monitorDelay >= 0 ? _live_performance_setting.monitorDelay : 1000L;
        return j2;
    }

    private boolean enableGpu() {
        return ((ad) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_GPU_MONITOR_OPT.getValue(), ad.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
    }

    private void initGpuMonitor() {
        if (enableGpu()) {
            this.mWorkHandler.post(new Runnable() { // from class: com.bytedance.android.livesdk.performance.-$$Lambda$LivePerformanceManager$k7_UKuVyjjQN8CruGxtN8BV7c1o
                @Override // java.lang.Runnable
                public final void run() {
                    LivePerformanceManager.this.lambda$initGpuMonitor$2$LivePerformanceManager();
                }
            });
        }
    }

    public /* synthetic */ void lambda$initGpuMonitor$2$LivePerformanceManager() {
        IHostPerformanceMonitor iHostPerformanceMonitor = this.mPerformanceMonitor;
        if (iHostPerformanceMonitor != null) {
            iHostPerformanceMonitor.initGpuMonitor();
        }
    }

    private void startGpuMonitor() {
        if (enableGpu()) {
            this.mWorkHandler.post(new Runnable() { // from class: com.bytedance.android.livesdk.performance.-$$Lambda$LivePerformanceManager$6_DY1Epd5k7xiZyboaLYuk4gtM0
                @Override // java.lang.Runnable
                public final void run() {
                    LivePerformanceManager.this.lambda$startGpuMonitor$3$LivePerformanceManager();
                }
            });
        }
    }

    public /* synthetic */ void lambda$startGpuMonitor$3$LivePerformanceManager() {
        IHostPerformanceMonitor iHostPerformanceMonitor = this.mPerformanceMonitor;
        if (iHostPerformanceMonitor != null) {
            iHostPerformanceMonitor.startGpuMonitor();
        }
    }

    private void stopGpuMonitor() {
        if (enableGpu()) {
            this.mWorkHandler.post(new Runnable() { // from class: com.bytedance.android.livesdk.performance.-$$Lambda$LivePerformanceManager$nserO8JRvMx7mFw0amV2BJvx6P8
                @Override // java.lang.Runnable
                public final void run() {
                    LivePerformanceManager.this.lambda$stopGpuMonitor$4$LivePerformanceManager();
                }
            });
        }
    }

    public /* synthetic */ void lambda$stopGpuMonitor$4$LivePerformanceManager() {
        IHostPerformanceMonitor iHostPerformanceMonitor = this.mPerformanceMonitor;
        if (iHostPerformanceMonitor != null) {
            iHostPerformanceMonitor.stopGpuMonitor();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void setIsAnchor(boolean z) {
        this.mPerformanceCacheData.a(z);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void setIsLive(boolean z) {
        this.mPerformanceCacheData.b(z);
    }

    public static String convertRoomType(LiveMode liveMode) {
        return PerformanceCacheData.a.a(liveMode);
    }

    public static String convertRoomType(int i) {
        return PerformanceCacheData.a.a(i);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void setStreamType(LiveMode liveMode) {
        this.mPerformanceCacheData.a(liveMode);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void setStreamType(int i) {
        this.mPerformanceCacheData.a(i);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onModuleStart(String str, Map<String, String> map) {
        this.mModulesManager.a(str, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onModuleStop(String str) {
        this.mModulesManager.a(str);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onEnterPlay() {
        this.mEnterOnePlayRoomTime = System.currentTimeMillis();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void release(int i) {
        if (i != this.mTimerCollectionTag) {
            return;
        }
        c.a().b();
        Handler handler = this.mWorkHandler;
        if (handler != null) {
            handler.removeCallbacks(this.timerMonitorRunnable);
            this.mWorkHandler.removeCallbacks(this.mBasePerformanceRunnable);
        }
        Handler handler2 = this.mMainHandler;
        if (handler2 != null) {
            handler2.removeCallbacks(this.fpsRunnable);
        }
        if (this.mWorkHandler != null) {
            stopGpuMonitor();
        }
        this.isTimerMonitoring = false;
        this.isPerformanceMonitoring = false;
        this.isFPSMonitoring = false;
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void startMonitorFps(String str) {
        if (check()) {
            this.mPerformanceMonitor.startFpsTracer(str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void stopMonitorFps(String str, IStallCallback iStallCallback) {
        IStallCallback iStallCallback2 = (IStallCallback) ZeusTransformUtils.wrapperContextForParams(iStallCallback, IStallCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (check()) {
            n nVar = new n(iStallCallback2);
            this.mPerformanceMonitor.stopFpsTracer(str, nVar, nVar);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void releaseFpsMonitor(String str) {
        if (check()) {
            this.mPerformanceMonitor.removeFpsTracer(str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void setPushStreamInfo(double d, double d2, double d3) {
        this.mPerformanceCacheData.a(d, d2, d3);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public double getCpuRate() {
        return this.mPerformanceCacheData.getJ();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public double getCpuSpeed() {
        return this.mPerformanceCacheData.getK();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public double getGpuUsed() {
        return this.mPerformanceCacheData.getL();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public long getPssTotal() {
        return this.mPerformanceCacheData.getM();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public long getPssDalvik() {
        return this.mPerformanceCacheData.getN();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public long getGraphics() {
        return this.mPerformanceCacheData.getX();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public long getJavaHeapSum() {
        return this.mPerformanceCacheData.getV();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public long getNativeHeapSum() {
        return this.mPerformanceCacheData.getW();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public double getVideoCaptureFps() {
        return this.mPerformanceCacheData.getK();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public double getStreamRealFps() {
        return this.mPerformanceCacheData.getF();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public double getStreamRenderFps() {
        return this.mPerformanceCacheData.getE();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public float getTemperature() {
        return this.mPerformanceCacheData.getC();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public double getBatteryCurrent() {
        return this.mPerformanceCacheData.getT();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public float getFps() {
        return this.mPerformanceCacheData.getY();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public float getUIStallRate() {
        return this.mPerformanceCacheData.getAa();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public float getUIStallDuration() {
        return this.mPerformanceCacheData.getAo();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public Set<String> getModulesInfo() {
        return this.mModulesManager.b();
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onVideoRenderStall(Long l) {
        this.mLivePlayerStallManager.a(l);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onAudioStall(Long l) {
        this.mLivePlayerStallManager.b(l);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onStreamNetStall(Long l) {
        this.mLivePlayerStallManager.c(l);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void startLoadStallMonitor(long j) {
        this.mLoadStallManager.a(j);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void forceStopLoadStallMonitor(long j) {
        this.mLoadStallManager.b(j);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void startMkStallMonitor(long j) {
        this.mLiveMkStallManager.a(j);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void stopMkStallMonitor(long j, String str, String str2, boolean z, Function0<ab> function0) {
        this.mLiveMkStallManager.a(j, str, str2, z, (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onP1WidgetLoaded(long j, String str) {
        this.mLiveMkStallManager.a(j, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onP2WidgetLoaded(long j, String str) {
        this.mLiveMkStallManager.b(j, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.IPerformanceManager
    public void onWidgetLoaded(long j, String str) {
        this.mLiveMkStallManager.c(j, str);
    }
}
