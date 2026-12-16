package android.os;

import android.app.ActivityThread;
import android.telephony.SmsManager;
import android.util.Log;
import com.oplus.android.internal.util.OplusFrameworkStatsLog;
import java.util.function.Supplier;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public final class JankFactorTracker {
    private static final int NS_TO_MS = 1000000;
    private static final String PKG_LAUNCHER = "com.android.launcher";
    private static final String PKG_SYSTEM_UI = "com.android.systemui";
    private static final String QUALITY_LOG_TAG = "Quality";
    private static final String TAG = "JankFactorTracker";
    private static final int THRESHOLD_OF_DECODE_WARN = 50000000;
    private static final int THRESHOLD_OF_GET_RESOURCE_WARN = 50000000;
    private static final int THRESHOLD_OF_INFLATE_WARN = 100000000;
    private static final int THRESHOLD_OF_SCENE_BINDER = 40000000;
    private static final int THRESHOLD_OF_SLOW_BINDER = 100000000;
    private static final int THRESHOLD_OF_SLOW_SQLITE = 10;
    private static final int THRESHOLD_OF_SURFACE_TEXTURE_DESTORY_WARN = 16000000;
    private boolean mIsSpecialApp;
    private int mPid;
    private static final boolean PRINT_CALL_STACK = SystemProperties.get("ro.build.version.ota", "").contains("PRE_");
    private static volatile JankFactorTracker sInstance = null;
    private ThreadLocal<Long> mBinderStartTime = ThreadLocal.withInitial(new Supplier() { // from class: android.os.JankFactorTracker$$ExternalSyntheticLambda0
        @Override // java.util.function.Supplier
        public final Object get() {
            return JankFactorTracker.lambda$new$0();
        }
    });
    private ThreadLocal<Boolean> mScheduledVsync = ThreadLocal.withInitial(new Supplier() { // from class: android.os.JankFactorTracker$$ExternalSyntheticLambda1
        @Override // java.util.function.Supplier
        public final Object get() {
            return JankFactorTracker.lambda$new$1();
        }
    });
    private ThreadLocal<Boolean> mTrackerEnabled = ThreadLocal.withInitial(new Supplier() { // from class: android.os.JankFactorTracker$$ExternalSyntheticLambda2
        @Override // java.util.function.Supplier
        public final Object get() {
            return JankFactorTracker.lambda$new$2();
        }
    });
    private long mDecodeTime = 0;
    private long mGetResTime = 0;
    private long mBinderTime = 0;
    private long mSurfaceDestoryCostTime = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Long lambda$new$0() {
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Boolean lambda$new$1() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Boolean lambda$new$2() {
        return false;
    }

    private JankFactorTracker() {
        this.mPid = 0;
        this.mIsSpecialApp = false;
        this.mPid = Process.myPid();
        String pkg = ActivityThread.currentPackageName();
        this.mIsSpecialApp = PKG_LAUNCHER.equals(pkg) || PKG_SYSTEM_UI.equals(pkg);
    }

    public static JankFactorTracker getInstance() {
        if (sInstance == null) {
            synchronized (JankFactorTracker.class) {
                if (sInstance == null) {
                    sInstance = new JankFactorTracker();
                }
            }
        }
        return sInstance;
    }

    private boolean isUIThread() {
        Looper looper = Looper.myLooper();
        if (looper != null && looper == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }

    public void setScheduleVsync() {
        this.mScheduledVsync.set(true);
        startTracker();
    }

    public void consumeVsync() {
        this.mScheduledVsync.set(false);
    }

    public void startTracker() {
        if (this.mTrackerEnabled.get().booleanValue() || !isUIThread()) {
            return;
        }
        this.mGetResTime = 0L;
        this.mDecodeTime = 0L;
        this.mBinderTime = 0L;
        this.mTrackerEnabled.set(true);
    }

    public void stopTracker() {
        this.mTrackerEnabled.set(false);
        if (this.mScheduledVsync.get().booleanValue()) {
            startTracker();
        }
    }

    public void endTracker() {
        if (isUIThread()) {
            if (this.mDecodeTime > 50000000) {
                Log.p(QUALITY_LOG_TAG, "DecodeBitmapInfo:decodeTime," + this.mDecodeTime);
                OplusFrameworkStatsLog.write(100029, System.currentTimeMillis(), "decodeTime", this.mPid, Process.myTid(), this.mDecodeTime);
            }
            if (this.mGetResTime > 50000000) {
                Log.p(QUALITY_LOG_TAG, "GetResourcesInfo:" + this.mGetResTime + ",total");
                OplusFrameworkStatsLog.write(100028, System.currentTimeMillis(), "RES_TYPE", this.mPid, Process.myTid(), this.mGetResTime, "total");
            }
            if (this.mBinderTime > 100000000) {
                Log.p(QUALITY_LOG_TAG, "UISlowBinder:" + this.mBinderTime);
                OplusFrameworkStatsLog.write(100077, System.currentTimeMillis(), this.mPid, this.mBinderTime);
            }
        }
    }

    public void endSqliteOperation(String kind, String path, boolean isInMemoryDb, boolean isReadOnlyDb, long execTime) {
        if (execTime < 10 || !isUIThread()) {
            return;
        }
        if (PRINT_CALL_STACK) {
            Log.i(TAG, Log.getStackTraceString(new Throwable()));
        }
        StringBuilder builder = new StringBuilder();
        builder.append(kind);
        builder.append(SmsManager.REGEX_PREFIX_DELIMITER);
        builder.append(path);
        builder.append(SmsManager.REGEX_PREFIX_DELIMITER);
        builder.append(isInMemoryDb);
        builder.append(SmsManager.REGEX_PREFIX_DELIMITER);
        builder.append(isReadOnlyDb);
        Log.p(QUALITY_LOG_TAG, "SlowSqliteOp:" + builder.toString() + SmsManager.REGEX_PREFIX_DELIMITER + execTime);
        OplusFrameworkStatsLog.write(100043, System.currentTimeMillis(), Process.myPid(), builder.toString(), execTime);
    }

    public void binderStart() {
        this.mBinderStartTime.set(Long.valueOf(System.nanoTime()));
    }

    public void binderEnd(int code) {
        if (this.mBinderStartTime.get().longValue() != 0) {
            long costTime = System.nanoTime() - this.mBinderStartTime.get().longValue();
            if (this.mTrackerEnabled.get().booleanValue()) {
                this.mBinderTime += costTime;
                if (PRINT_CALL_STACK) {
                    if (costTime >= 100000000 || (costTime > 40000000 && this.mIsSpecialApp)) {
                        String stackInfo = Log.getStackTraceString(new Throwable(String.valueOf(code)));
                        OplusFrameworkStatsLog.write(100007, System.currentTimeMillis(), this.mPid, (String) null, (String) null, (int) (costTime / 1000000), code, stackInfo);
                        Log.i(TAG, stackInfo);
                    }
                } else if (costTime >= 100000000) {
                    OplusFrameworkStatsLog.write(100007, System.currentTimeMillis(), this.mPid, (String) null, (String) null, (int) (costTime / 1000000), code, Log.getStackTraceString(new Throwable(String.valueOf(code))));
                }
            }
            this.mBinderStartTime.set(0L);
        }
    }

    public long getBinderTime() {
        if (this.mTrackerEnabled.get().booleanValue()) {
            return this.mBinderTime;
        }
        return 0L;
    }

    public void endDecodeByteArray(long startTime) {
        if (!isUIThread()) {
            return;
        }
        long costTime = System.nanoTime() - startTime;
        if (costTime > 50000000) {
            Log.p(QUALITY_LOG_TAG, "DecodeBitmapInfo:decodeByteArray," + costTime);
            OplusFrameworkStatsLog.write(100029, System.currentTimeMillis(), "decodeByteArray", Process.myPid(), Process.myTid(), costTime);
        }
        if (this.mTrackerEnabled.get().booleanValue()) {
            this.mDecodeTime += costTime;
        }
    }

    public void endDecodeStream(long startTime) {
        if (!isUIThread()) {
            return;
        }
        long costTime = System.nanoTime() - startTime;
        if (costTime > 50000000) {
            Log.p(QUALITY_LOG_TAG, "DecodeBitmapInfo:decodeStream," + costTime);
            OplusFrameworkStatsLog.write(100029, System.currentTimeMillis(), "decodeStream", Process.myPid(), Process.myTid(), costTime);
        }
        if (this.mTrackerEnabled.get().booleanValue()) {
            this.mDecodeTime += costTime;
        }
    }

    public void endInflate(long startTime, String name) {
        if (!isUIThread()) {
            return;
        }
        long costTime = System.nanoTime() - startTime;
        if (costTime > 100000000) {
            Log.p(QUALITY_LOG_TAG, "InflateViewInfo:" + costTime + SmsManager.REGEX_PREFIX_DELIMITER + name);
            OplusFrameworkStatsLog.write(100028, System.currentTimeMillis(), "INFLATE_VIEW_TYPE", Process.myPid(), Process.myTid(), costTime, name);
        }
    }

    public void endGetResources(long startTime, String resDir) {
        if (!isUIThread()) {
            return;
        }
        long costTime = System.nanoTime() - startTime;
        if (costTime > 50000000) {
            Log.p(QUALITY_LOG_TAG, "GetResourcesInfo:" + costTime + SmsManager.REGEX_PREFIX_DELIMITER + resDir);
            OplusFrameworkStatsLog.write(100028, System.currentTimeMillis(), "RES_TYPE", Process.myPid(), Process.myTid(), costTime, resDir);
        }
        if (this.mTrackerEnabled.get().booleanValue()) {
            this.mGetResTime += costTime;
        }
    }

    public void onSurfaceTextureDestroyed(long startTime) {
        if (this.mTrackerEnabled.get().booleanValue()) {
            this.mSurfaceDestoryCostTime = System.nanoTime() - startTime;
            if (PRINT_CALL_STACK && this.mSurfaceDestoryCostTime > 16000000) {
                Log.i(TAG, Log.getStackTraceString(new Throwable()));
            }
        }
    }

    public long getTextureDestroyedTime() {
        if (this.mTrackerEnabled.get().booleanValue()) {
            return this.mSurfaceDestoryCostTime;
        }
        return 0L;
    }
}
