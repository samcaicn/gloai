package com.yunke.enterprise.service.common.usage;
public class YkCompChangedMonitor implements android.os.Handler$Callback {
    private static final String TAG = "WeChatCompMonitor";
    private final int WHAT_DELAY_TASK;
    private boolean executing;
    private final com.yunke.enterprise.service.common.scheduler.YkHandlerThread handler;
    private com.yunke.enterprise.service.common.usage.YkCompChangedMonitor$CompOnTopListener listener;
    private final java.util.List mComps;
    private com.yunke.enterprise.service.common.usage.YkCompChangedMonitor$Monitor monitor;

    public YkCompChangedMonitor()
    {
        this.WHAT_DELAY_TASK = 1;
        this.mComps = new java.util.ArrayList();
        this.handler = new com.yunke.enterprise.service.common.scheduler.YkHandlerThread(this, "WeChatCompMonitor");
        return;
    }

    public static synthetic void a(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor p0, java.util.List p1, long p2)
    {
        p0.lambda$start$0(p1, p2);
        return;
    }

    public static bridge synthetic com.yunke.enterprise.service.common.scheduler.YkHandlerThread b(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor p0)
    {
        return p0.handler;
    }

    public static bridge synthetic com.yunke.enterprise.service.common.usage.YkCompChangedMonitor$CompOnTopListener c(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor p0)
    {
        return p0.listener;
    }

    private void checkRunningState()
    {
        if (this.executing) {
            com.elvishew.xlog.XLog$Log.e("WeChatCompMonitor", "current is running");
        }
        return;
    }

    public static bridge synthetic java.util.List d(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor p0)
    {
        return p0.mComps;
    }

    public static bridge synthetic void e(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor p1)
    {
        p1.executing = 0;
        return;
    }

    public static bridge synthetic void f(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor p0)
    {
        p0.stopMonitor();
        return;
    }

    private synthetic void lambda$start$0(java.util.List p5, long p6)
    {
        this.checkRunningState();
        if ((p5 != null) && (!p5.isEmpty())) {
            if (p6 > 0) {
                int v1_1 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopComp(com.yunke.enterprise.service.common.AppEnv.getContext());
                String v2_1 = new StringBuilder("start current top: ");
                v2_1.append(v1_1);
                com.elvishew.xlog.XLog$Log.i("WeChatCompMonitor", v2_1.toString());
                if ((v1_1 == 0) || (!p5.contains(v1_1))) {
                    this.handler.sendEmptyMessageDelayed(1, p6);
                    this.executing = 1;
                    this.mComps.clear();
                    this.mComps.addAll(p5);
                    this.startMonitor();
                    return;
                } else {
                    this.listener.onSuccess();
                    return;
                }
            } else {
                com.elvishew.xlog.XLog$Log.e("WeChatCompMonitor", "delay Time cannot be less than 0");
                return;
            }
        } else {
            com.elvishew.xlog.XLog$Log.e("WeChatCompMonitor", "comps is empty");
            return;
        }
    }

    private void startMonitor()
    {
        if (this.monitor == null) {
            this.monitor = new com.yunke.enterprise.service.common.usage.YkCompChangedMonitor$Monitor(this, 0);
            com.yunke.enterprise.service.common.usage.YkUsageObservable.getInstance(com.yunke.enterprise.service.common.AppEnv.getContext()).register(this.monitor);
        }
        return;
    }

    private void stopMonitor()
    {
        if (this.monitor != null) {
            com.yunke.enterprise.service.common.usage.YkUsageObservable.getInstance(com.yunke.enterprise.service.common.AppEnv.getContext()).unregister(this.monitor);
            this.monitor = 0;
        }
        return;
    }

    public boolean handleMessage(android.os.Message p4)
    {
        if (p4 != null) {
            if (p4.what == 1) {
                this.stopMonitor();
                this.executing = 0;
                java.util.List v4_1 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopComp(com.yunke.enterprise.service.common.AppEnv.getContext());
                java.util.List v0_2 = new StringBuilder("handleMessage current top: ");
                v0_2.append(v4_1);
                com.elvishew.xlog.XLog$Log.i("WeChatCompMonitor", v0_2.toString());
                if ((v4_1 == null) || (!this.mComps.contains(v4_1))) {
                    this.listener.onFail();
                } else {
                    this.listener.onSuccess();
                }
                this.mComps.clear();
            }
            return 1;
        } else {
            return 0;
        }
    }

    public void setListener(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor$CompOnTopListener p1)
    {
        this.checkRunningState();
        this.listener = p1;
        return;
    }

    public void start(android.content.ComponentName p1, long p2)
    {
        this.checkRunningState();
        this.start(java.util.Collections.singletonList(p1), p2);
        return;
    }

    public void start(java.util.List p9, long p10)
    {
        com.yunke.enterprise.service.common.scheduler.YkHandlerThread v0 = this.handler;
        androidx.camera.core.impl.d v7 = new androidx.camera.core.impl.d;
        v7(this, p9, p10, 1);
        v0.post(v7);
        return;
    }
}
