package com.bytedance.applog.task;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TeaThread extends HandlerThread {
    private static final int LIMIT_RUN_SIZE = 1000;
    private static final String TAG = "TeaThread";
    private static volatile TeaThread sInst;
    private final LinkedList<Runnable> afterLooperPrepared;
    private volatile boolean isLooperPrepared;
    private final Object lock;
    private volatile Handler mHandler;

    private TeaThread() {
        super(TAG);
        this.lock = new Object();
        this.isLooperPrepared = false;
        this.afterLooperPrepared = new LinkedList<>();
    }

    private TeaThread(String str) {
        super(str);
        this.lock = new Object();
        this.isLooperPrepared = false;
        this.afterLooperPrepared = new LinkedList<>();
    }

    public static TeaThread getInst() {
        if (sInst == null) {
            synchronized (TeaThread.class) {
                if (sInst == null) {
                    sInst = new TeaThread();
                    sInst.start();
                }
            }
        }
        return sInst;
    }

    public static TeaThread createNewThread(String str) {
        return new TeaThread(str);
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        super.onLooperPrepared();
        synchronized (this.lock) {
            this.isLooperPrepared = true;
            ArrayList arrayList = new ArrayList(this.afterLooperPrepared);
            this.afterLooperPrepared.clear();
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    post((Runnable) ZeusTransformUtils.preCheckCast(it.next(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
        }
    }

    public void ensureTeaThreadLite(Runnable runnable) {
        ensureTeaThreadLiteDelay((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0L);
    }

    public void ensureTeaThreadLiteDelay(Runnable runnable, long j) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (runnable2 == null) {
            return;
        }
        if (this.isLooperPrepared) {
            postDelay(runnable2, j);
            return;
        }
        synchronized (this.lock) {
            if (this.isLooperPrepared) {
                postDelay(runnable2, j);
            } else {
                if (this.afterLooperPrepared.size() > 1000) {
                    this.afterLooperPrepared.poll();
                }
                this.afterLooperPrepared.add(runnable2);
            }
        }
    }

    public void post(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (runnable2 != null) {
            getTeaHandler().post(runnable2);
        }
    }

    public void repost(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (runnable2 != null) {
            removeCallbacks(runnable2);
            post(runnable2);
        }
    }

    public void repost(Runnable runnable, long j) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (runnable2 != null) {
            removeCallbacks(runnable2);
            postDelay(runnable2, j);
        }
    }

    public void postDelay(Runnable runnable, long j) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (runnable2 != null) {
            getTeaHandler().postDelayed(runnable2, j);
        }
    }

    public void removeCallbacks(Runnable runnable) {
        getTeaHandler().removeCallbacks((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void ensureTeaThread(Runnable runnable) {
        ensureTeaThreadLite((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public Handler getTeaHandler() {
        if (this.mHandler == null) {
            synchronized (this) {
                if (this.mHandler == null) {
                    this.mHandler = new Handler(getLooper());
                }
            }
        }
        return this.mHandler;
    }

    public Handler createTeaHandler() {
        return new Handler(getLooper());
    }
}
