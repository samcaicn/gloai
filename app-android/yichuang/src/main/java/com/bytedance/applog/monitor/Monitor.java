package com.bytedance.applog.monitor;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.NativeLoggerImpl;
import com.bytedance.applog.monitor.Store;
import com.bytedance.common.utility.date.DateDef;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Monitor implements Handler.Callback {
    public static long INTERVAL_REPORT = 86400000;
    private static final long INTERVAL_SAVE = 10000;
    public static final long INVALIDATE_DURATION = -1;
    static final int MSG_LOAD = 1;
    private static final int MSG_RECORD_COUNT = 2;
    private static final int MSG_RECORD_TIME = 3;
    private static final int MSG_SAVE = 4;
    private static final int version_code = 3;
    private volatile boolean loaded;
    private Context mContext;
    private long mInstallTime;
    private long mLastReportTs;
    private IAppLogLogger mLogger;
    private Map<String, Map<String, Record>> mRecords;
    private volatile boolean mSaving;
    private Store mStore;
    private final String mStoreFilePrefix;
    private volatile IMonitorUploader mUploader;
    private final Handler mWorkHandler;

    public Monitor(Looper looper, IMonitorUploader iMonitorUploader, String str) {
        IMonitorUploader iMonitorUploader2 = (IMonitorUploader) ZeusTransformUtils.wrapperContextForParams(iMonitorUploader, IMonitorUploader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.loaded = false;
        this.mRecords = new ConcurrentHashMap();
        this.mInstallTime = 0L;
        this.mStoreFilePrefix = str;
        this.mUploader = iMonitorUploader2;
        if (looper == null) {
            HandlerThread handlerThread = new HandlerThread("bd_monitor_wt");
            handlerThread.start();
            looper = handlerThread.getLooper();
        }
        this.mWorkHandler = new Handler(looper, this);
        this.mLogger = new NativeLoggerImpl("AppLog:Monitor");
    }

    public void setContext(Context context, long j) {
        this.mContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mWorkHandler.sendEmptyMessageDelayed(1, j);
    }

    public void setContext(Context context) {
        this.mContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mWorkHandler.sendEmptyMessage(1);
    }

    public void setMonitorUploader(IMonitorUploader iMonitorUploader) {
        this.mUploader = (IMonitorUploader) ZeusTransformUtils.wrapperContextForParams(iMonitorUploader, IMonitorUploader.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void setLogger(IAppLogLogger iAppLogLogger) {
        this.mLogger = (IAppLogLogger) ZeusTransformUtils.wrapperContextForParams(iAppLogLogger, IAppLogLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void record(String str, String str2) {
        recordCount(str, str2, 1);
    }

    public void recordCustomState(String str, String str2) {
        if (str == null) {
            return;
        }
        recordCustomCount(str, str2, 1);
    }

    public void recordCustom(String str, String str2) {
        recordCustomCount(str, str2, 1);
    }

    public void recordCount(String str, String str2, int i) {
        if (str == null || str2 == null || i <= 0) {
            return;
        }
        recordCustomCount(str, str2, i);
    }

    public void recordCustomCount(String str, String str2, int i) {
        if (str == null || str2 == null || i <= 0) {
            return;
        }
        this.mWorkHandler.obtainMessage(2, new NewRecordMessage(str, str2, i, -1L)).sendToTarget();
    }

    public void recordTime(String str, String str2, long j) {
        if (str == null || str2 == null || j <= 0) {
            return;
        }
        recordCustomTime(str, str2, j);
    }

    public void recordCustomTime(String str, String str2, long j) {
        if (str == null || str2 == null || j <= 0) {
            return;
        }
        this.mWorkHandler.obtainMessage(3, new NewRecordMessage(str, str2, 0, j)).sendToTarget();
    }

    public void setReportInterval(long j) {
        INTERVAL_REPORT = Math.min(j, DateDef.HOUR);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            load();
        } else if (i == 2 || i == 3) {
            doRecord(message);
        } else if (i == 4) {
            save();
        }
        return true;
    }

    private void load() {
        Context context = this.mContext;
        if (context == null) {
            return;
        }
        if (this.mStore == null) {
            this.mStore = new Store(context, this.mStoreFilePrefix, this.mLogger);
        }
        Store.StoreDataWrapper load = this.mStore.load();
        this.mRecords = TransformUtils.mergeRecords(TransformUtils.jsonToMap(load.jsonObjects), this.mRecords);
        this.mLastReportTs = load.lastReportTS;
        loadInstallTimeOrSaveNow();
        this.loaded = true;
    }

    private void loadInstallTimeOrSaveNow() {
        Context context = this.mContext;
        if (context == null) {
            this.mLogger.warn(8, "loadInstallTimeOrSaveNow: context is null", new Object[0]);
            return;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(this.mStoreFilePrefix + "monitor", 0);
            long j = sharedPreferences.getLong("monitor_install_time3", 0L);
            this.mInstallTime = j;
            if (j <= 0 || j > System.currentTimeMillis()) {
                this.mInstallTime = System.currentTimeMillis();
                sharedPreferences.edit().putLong("monitor_install_time3", this.mInstallTime).apply();
            }
        } catch (Throwable th) {
            this.mLogger.error(8, "loadInstallTimeOrSaveNow error", th, new Object[0]);
        }
        this.mLogger.debug(8, "loadInstallTimeOrSaveNow: mInstallTime = " + this.mInstallTime, new Object[0]);
    }

    private void save() {
        if (this.mContext == null) {
            this.mSaving = false;
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (Math.abs(currentTimeMillis - this.mLastReportTs) >= INTERVAL_REPORT && report()) {
            this.mLastReportTs = currentTimeMillis;
            this.mRecords.clear();
        }
        this.mSaving = false;
        doSave();
    }

    private void doSave() {
        Store store = this.mStore;
        if (store == null) {
            this.mStore = new Store(this.mContext, this.mStoreFilePrefix, this.mLogger);
        } else {
            store.delete();
        }
        if (this.mRecords.isEmpty()) {
            return;
        }
        this.mStore.save(this.mLastReportTs, TransformUtils.mapToJson(this.mRecords));
    }

    private boolean report() {
        List<ReportData> reportDataLists = TransformUtils.getReportDataLists(this.mRecords);
        if (this.mUploader == null || reportDataLists.size() == 0) {
            return false;
        }
        this.mLogger.debug(8, "[report]: reportDataLists:" + reportDataLists.size(), new Object[0]);
        return this.mUploader.onUpload(reportDataLists);
    }

    private void doRecord(Message message) {
        if (this.mContext != null && !this.mSaving && this.loaded) {
            this.mSaving = true;
            this.mWorkHandler.removeMessages(4);
            this.mWorkHandler.sendEmptyMessageDelayed(4, INTERVAL_SAVE);
        }
        NewRecordMessage newRecordMessage = (NewRecordMessage) ZeusTransformUtils.preCheckCast(message.obj, NewRecordMessage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str = newRecordMessage.key;
        String str2 = newRecordMessage.state;
        int i = newRecordMessage.total;
        long j = newRecordMessage.duration;
        Map<String, Record> map = (Map) ZeusTransformUtils.preCheckCast(this.mRecords.get(str), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map == null) {
            map = new HashMap<>(4);
            this.mRecords.put(str, map);
        }
        Record record = (Record) ZeusTransformUtils.preCheckCast(map.get(str2), Record.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (record == null) {
            record = new Record();
        }
        if (message.what == 2) {
            record.total += i;
            record.duration = -1L;
        } else if (message.what == 3) {
            record.duration += j;
            record.total++;
        }
        map.put(str2, record);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class NewRecordMessage {
        long duration;
        String key;
        String state;
        int total;

        public NewRecordMessage(String str, String str2, int i, long j) {
            this.key = str;
            this.state = str2;
            this.total = i;
            this.duration = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Record {
        long duration;
        int total;
        long ts;

        public Record(long j) {
            this.ts = j;
        }

        public Record() {
            this.ts = System.currentTimeMillis();
        }
    }
}
