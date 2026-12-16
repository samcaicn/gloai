package android.os;

import android.app.ActivityThread;
import android.app.OplusActivityManager;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class LooperExtImpl implements ILooperExt {
    private static final String ANR_LOG = "ANR_LOG";
    private static final long LOOPER_DISPATCH_TIMEOUT = 1500;
    private static final long LOOPER_MONITOR_TIMEOUT = 100;
    private Looper mBase;
    private Message mCurrentMsg;
    private boolean mDebug;
    private long mDebugWallTime;
    private long mOPlusWallTime;
    private OplusActivityManager mOplusActivityManager;
    private long mTimeFirst;
    private LooperMsgTimeTracker mMsgTimeTracker = null;
    private LooperMessageSuperviser mLooperMessageSuperviser = null;
    private OplusLooperMsgDispatcher mMsgDispatcher = null;
    private OplusLooperEntry mEntry = new OplusLooperEntry();
    private int mCpuload = 0;
    private int mLevel = 1;
    private long mOplusTime = 0;

    public LooperExtImpl(Object base) {
        this.mBase = (Looper) base;
    }

    public void initLoop(String threadName) {
        boolean mainThread = "main".equals(threadName);
        if (mainThread) {
            this.mLevel = SystemProperties.getInt("persist.sys.looper.level", 1);
            this.mDebug = SystemProperties.getBoolean("persist.sys.looper.dump", false);
            if (this.mOplusActivityManager == null) {
                this.mOplusActivityManager = new OplusActivityManager();
            }
            this.mLooperMessageSuperviser = new LooperMessageSuperviser();
            try {
                this.mCpuload = this.mOplusActivityManager.getLoopCpuLoad();
            } catch (RemoteException e) {
                Log.w("Looper", "unable to ", e);
            }
            OplusSigProtector.init(this.mBase);
            TheiaSigprotector.initSigprotector(this.mBase);
        }
    }

    public void startLooperMessageMonitor(Message msg, int pid, boolean threadExist) {
        if (this.mLooperMessageSuperviser != null && threadExist) {
            this.mTimeFirst = SystemClock.uptimeMillis();
            this.mLooperMessageSuperviser.setForebackStatus();
            this.mLooperMessageSuperviser.beginLooperMessage(this.mEntry, msg, pid, this.mLevel, this.mCpuload);
        }
    }

    public void stopLooperMessageMonitor(Message msg, int pid, boolean threadExist) {
        if (this.mLooperMessageSuperviser != null && threadExist) {
            this.mOplusTime = SystemClock.uptimeMillis();
            this.mLooperMessageSuperviser.setForebackStatus();
            this.mLooperMessageSuperviser.endLooperMessage(this.mEntry, msg, this.mTimeFirst, pid, this.mLevel, this.mCpuload);
        }
    }

    public void traceBegin(Message msg) {
        if (OneTraceExtImpl.INSTANCE.isEnable(4294967296L)) {
            Trace.traceBegin(4294967296L, msg.target.getTraceName(msg));
        }
    }

    public void traceEnd() {
        if (OneTraceExtImpl.INSTANCE.isEnable(4294967296L)) {
            Trace.traceEnd(4294967296L);
        }
    }

    public void dumpMessage() {
        if (this.mBase == null) {
            return;
        }
        MessageQueue messageQueue = this.mBase.getQueue();
        this.mLooperMessageSuperviser.dumpMessage(messageQueue);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0078 -> B:19:0x0080). Please report as a decompilation issue!!! */
    public void updatOplusMessage(long timeEnd) {
        if (this.mEntry == null) {
            return;
        }
        this.mOPlusWallTime = timeEnd - this.mOplusTime;
        String pkg = ActivityThread.currentPackageName();
        StringBuilder buffer = new StringBuilder();
        buffer.append(pkg);
        buffer.append(",");
        buffer.append(this.mEntry.getTarget());
        buffer.append(",");
        buffer.append(this.mEntry.getWhen());
        if (this.mDebug) {
            this.mDebugWallTime = SystemProperties.getInt("persist.sys.looper.Walltime", 0);
        }
        if (this.mOPlusWallTime > LOOPER_MONITOR_TIMEOUT || (this.mDebug && this.mOPlusWallTime > this.mDebugWallTime)) {
            try {
                if (this.mOplusActivityManager != null) {
                    this.mOplusActivityManager.addOplusLoopLoadTime(this.mOPlusWallTime, buffer.toString());
                } else {
                    this.mOplusActivityManager = new OplusActivityManager();
                    this.mOplusActivityManager.addOplusLoopLoadTime(this.mOPlusWallTime, buffer.toString());
                }
            } catch (RemoteException e) {
                Log.w("Looper", "unable to ", e);
            }
        }
    }

    public void onLooperMsg(Message msg) {
        if (StrictMode.isPerfMonitorEnable() && msg.callback != null && msg.callback.getClass() != null) {
            String claseName = msg.callback.getClass().getName();
            if (!claseName.contains("android.os.StrictMode") && !claseName.contains("android.view.Choreographer") && !claseName.contains("android.graphics.HardwareRendererObserver")) {
                StrictMode.mStrictModeExt.onLooperMsg(msg.toString());
            }
        }
    }

    public void showSlowLog(String msg) {
        if (StrictMode.isPerfMonitorEnable()) {
            StrictMode.mStrictModeExt.onSlowLooperMsg(msg);
        }
    }

    public boolean isPerfMonitorEnable() {
        return StrictMode.isPerfMonitorEnable();
    }

    public void dumpMergedQueue() {
        Log.d("Looper", "dumpMergedQueue");
        OplusLooperMsgDispatcher.getInstance().dumpMsgWhenAnr();
    }
}
