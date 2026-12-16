package android.view;

import android.app.ActivityThread;
import android.os.Handler;
import android.os.Process;
import android.os.SystemProperties;
import android.util.Log;
import android.view.SurfaceControl;
import com.oplus.android.internal.util.OplusFrameworkStatsLog;
import com.oplus.view.OplusSmoothRoundedManager;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class TransactionExtImpl implements ITransactionExt {
    private static final boolean DEFAULT_LAYER_SHADOW;
    private static final int PRINT_COUNT;
    private static final String TAG = "TransactionExtImpl";
    private static final long TIME_OUT_FOR_TRANSACTION = 5000;
    private static int sApplyMergeCount;
    private static StringBuilder sApplyMergeLog;
    private final Executor mSimpleExecutor = new Executor() { // from class: android.view.TransactionExtImpl$$ExternalSyntheticLambda0
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };
    private long mTimeoutLimitMillis;
    private TransactionTimeoutTask mTimeoutTask;
    private SurfaceControl.Transaction mTransaction;
    private static final boolean DEBUG_EGINGTEST = !"0".equals(SystemProperties.get("persist.sys.agingtest", "0"));
    private static final DateTimeFormatter DATA_FORMAT = DateTimeFormatter.ofPattern(" MM-dd HH:mm:ss:SSS");

    static {
        PRINT_COUNT = DEBUG_EGINGTEST ? 35 : 20;
        DEFAULT_LAYER_SHADOW = SystemProperties.getBoolean("persist.sys.oplus.default_layer_shadow", true);
        sApplyMergeLog = new StringBuilder(0);
        sApplyMergeCount = 0;
    }

    public TransactionExtImpl(Object object) {
        if (object instanceof SurfaceControl.Transaction) {
            this.mTransaction = (SurfaceControl.Transaction) object;
        }
    }

    public void createInstance() {
        checkTimeoutIfNeeded();
    }

    public void onApply() {
        lambda$checkTimeoutIfNeeded$0();
    }

    public long getTimeoutLimitMillis() {
        return this.mTimeoutLimitMillis;
    }

    public void logApply(long transactionId) {
        try {
            if (DynamicLoggerObserver.isLogToolRun()) {
                Instant instant = Instant.ofEpochMilli(System.currentTimeMillis());
                sApplyMergeLog.append("[Thread=");
                sApplyMergeLog.append(Process.myTid());
                sApplyMergeLog.append(LocalDateTime.ofInstant(instant, ZoneId.systemDefault()).format(DATA_FORMAT));
                sApplyMergeLog.append(" apply tx=");
                sApplyMergeLog.append(transactionId);
                sApplyMergeLog.append("], ");
                sApplyMergeCount++;
            }
            if (sApplyMergeCount >= PRINT_COUNT) {
                sApplyMergeCount = 0;
                Log.v(TAG, sApplyMergeLog.toString());
                sApplyMergeLog.delete(0, sApplyMergeLog.length());
            }
        } catch (Exception e) {
            sApplyMergeLog = new StringBuilder();
            Log.v(TAG, "logApply error:" + e.getMessage());
        }
    }

    public void logMerge(long transactionId, long otherTransactionId) {
        try {
            if (DynamicLoggerObserver.isLogToolRun()) {
                Instant instant = Instant.ofEpochMilli(System.currentTimeMillis());
                sApplyMergeLog.append("[Thread=");
                sApplyMergeLog.append(Process.myTid());
                sApplyMergeLog.append(LocalDateTime.ofInstant(instant, ZoneId.systemDefault()).format(DATA_FORMAT));
                sApplyMergeLog.append(" tx:");
                sApplyMergeLog.append(otherTransactionId);
                sApplyMergeLog.append(" merged to tx:");
                sApplyMergeLog.append(transactionId);
                sApplyMergeLog.append("], ");
                sApplyMergeCount++;
            }
            if (sApplyMergeCount >= PRINT_COUNT) {
                sApplyMergeCount = 0;
                Log.v(TAG, sApplyMergeLog.toString());
                sApplyMergeLog.delete(0, sApplyMergeLog.length());
            }
        } catch (Exception e) {
            sApplyMergeLog = new StringBuilder();
            Log.v(TAG, "logApply error:" + e.getMessage());
        }
    }

    public void setTimeoutLimitMillis(long time) {
        this.mTimeoutLimitMillis = time;
    }

    public void scheduleTimeoutTask() {
        this.mTimeoutLimitMillis = TIME_OUT_FOR_TRANSACTION;
        checkTimeoutIfNeeded();
    }

    private void checkTimeoutIfNeeded() {
        if (this.mTimeoutTask == null && this.mTimeoutLimitMillis > 0) {
            this.mTimeoutTask = new TransactionTimeoutTask();
            Handler viewBgHandler = OplusViewBackgroundThread.getHandler();
            viewBgHandler.postDelayed(this.mTimeoutTask, this.mTimeoutLimitMillis);
            this.mTransaction.addTransactionCommittedListener(this.mSimpleExecutor, new SurfaceControl.TransactionCommittedListener() { // from class: android.view.TransactionExtImpl$$ExternalSyntheticLambda1
                @Override // android.view.SurfaceControl.TransactionCommittedListener
                public final void onTransactionCommitted() {
                    TransactionExtImpl.this.lambda$checkTimeoutIfNeeded$0();
                }
            });
            Log.d(TAG, "Post timeout task for " + this.mTransaction.mNativeObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cancelTimeoutTask, reason: merged with bridge method [inline-methods] */
    public void lambda$checkTimeoutIfNeeded$0() {
        Handler viewBackgroundHandler = OplusViewBackgroundThread.getHandler();
        if (viewBackgroundHandler != null && this.mTimeoutTask != null) {
            try {
                viewBackgroundHandler.removeCallbacks(this.mTimeoutTask);
                Log.d(TAG, "Remove timeout task for " + this.mTransaction.mNativeObject);
            } catch (Exception e) {
                Log.d(TAG, "Failed to remove timeout task " + e.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class TransactionTimeoutTask implements Runnable {
        private TransactionTimeoutTask() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.d(TransactionExtImpl.TAG, "There is a transaction out of time " + TransactionExtImpl.this.mTransaction.mNativeObject);
            long currentTimeMillis = System.currentTimeMillis();
            String packageName = ActivityThread.currentPackageName();
            OplusFrameworkStatsLog.write(101362, 20080, "barrier_transaction_monitor", "transaction_monitor_event", currentTimeMillis, packageName, TransactionExtImpl.this.mTransaction.mNativeObject);
        }
    }

    public boolean isSmoothRadiusOn() {
        return OplusSmoothRoundedManager.isSmoothRadiusOn();
    }

    public float getDefaultWeight() {
        return OplusSmoothRoundedManager.getDefaultWeight();
    }

    public boolean isLayerShadowOn() {
        return DEFAULT_LAYER_SHADOW;
    }
}
