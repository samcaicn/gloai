package com.bytedance.applog.engine;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.applog.monitor.MonitorState;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class BaseWorker {
    static final long[] RETRY_SAME = {180000, 180000, 360000, 360000, 540000, 540000, 720000, 720000};
    protected final Engine mEngine;
    private int mFailCount;
    volatile boolean mImmediately;
    private long mLastTime;
    protected long mStartTime;
    private boolean mStop;

    public abstract boolean doWork(int i) throws JSONException;

    public abstract String getName();

    public abstract long[] getRetryIntervals();

    public abstract boolean needNet();

    public abstract long nextInterval();

    public BaseWorker(Engine engine) {
        this.mEngine = engine;
    }

    public BaseWorker(Engine engine, long j) {
        this(engine);
        this.mLastTime = j;
    }

    public void setStop(boolean z) {
        this.mStop = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isStop() {
        return !getAppLog().hasStarted() || this.mStop;
    }

    public AppLogInstance getAppLog() {
        return this.mEngine.getAppLog();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final long checkToWork(int i) {
        long checkWorkTime = checkWorkTime();
        return checkWorkTime <= System.currentTimeMillis() ? work(i) : checkWorkTime;
    }

    private long checkWorkTime() {
        long nextInterval = nextInterval();
        if (needNet() && !NetworkUtils.isNetworkAvailableFast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.mEngine.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            getAppLog().getLogger().warn("checkWorkTime, " + getName() + ", network not available", new Object[0]);
            this.mEngine.getAppLog().getMonitor().recordCount(MonitorKey.pack, MonitorState.f_no_network, 1);
        } else if (this.mImmediately) {
            this.mLastTime = 0L;
            this.mImmediately = false;
            nextInterval = 0;
        } else {
            int i = this.mFailCount;
            if (i > 0) {
                nextInterval = getFailInterval(i - 1);
            }
        }
        return this.mLastTime + nextInterval;
    }

    private synchronized long work(int i) {
        try {
            boolean doWork = doWork(i);
            this.mLastTime = System.currentTimeMillis();
            if (doWork) {
                this.mFailCount = 0;
            } else {
                this.mFailCount++;
            }
            getAppLog().getLogger().debug(getName() + " worked:" + doWork, new Object[0]);
        } catch (Throwable th) {
            try {
                getAppLog().getLogger().error("work failed", th, new Object[0]);
                this.mLastTime = System.currentTimeMillis();
                this.mFailCount++;
                getAppLog().getLogger().debug(getName() + " worked:false", new Object[0]);
            } catch (Throwable th2) {
                this.mLastTime = System.currentTimeMillis();
                this.mFailCount++;
                getAppLog().getLogger().debug(getName() + " worked:false", new Object[0]);
                throw th2;
            }
        }
        return checkWorkTime();
    }

    private long getFailInterval(int i) {
        long[] retryIntervals = getRetryIntervals();
        return retryIntervals[i % retryIntervals.length];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public <T extends BaseWorker> T setImmediately() {
        this.mImmediately = true;
        return this;
    }
}
