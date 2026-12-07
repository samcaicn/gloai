package com.yunke.enterprise.service.common.usage;
public class YkCompChangedMonitor implements android.os.Handler$Callback {
    private static final String TAG = "WeChatCompMonitor";
    private final int WHAT_DELAY_TASK;
    private boolean executing;
    private final com.yunke.enterprise.service.common.scheduler.YkHandlerThread handler;
    private com.yunke.enterprise.service.common.usage.YkCompChangedMonitor$CompOnTopListener listener;
    private final java.util.List mComps;
    private com.yunke.enterprise.service.common.usage.YkCompChangedMonitor$Monitor monitor;

    static bridge synthetic com.yunke.enterprise.service.common.scheduler.YkHandlerThread -$$Nest$fgethandler(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor p0)
    {
        return p0.handler;
    }

    static bridge synthetic com.yunke.enterprise.service.common.usage.YkCompChangedMonitor$CompOnTopListener -$$Nest$fgetlistener(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor p0)
    {
        return p0.listener;
    }

    static bridge synthetic java.util.List -$$Nest$fgetmComps(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor p0)
    {
        return p0.mComps;
    }

    static bridge synthetic void -$$Nest$fputexecuting(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor p0, boolean p1)
    {
        p0.executing = p1;
        return;
    }

    static bridge synthetic void -$$Nest$mstopMonitor(com.yunke.enterprise.service.common.usage.YkCompChangedMonitor p0)
    {
        p0.stopMonitor();
        return;
    }

    public YkCompChangedMonitor()
    {
        this.WHAT_DELAY_TASK = 1;
        this.mComps = new java.util.ArrayList();
        this.handler = new com.yunke.enterprise.service.common.scheduler.YkHandlerThread(this, "WeChatCompMonitor");
        return;
    }

    private void checkRunningState()
    {
        if (this.executing) {
            com.elvishew.xlog.XLog$Log.e("WeChatCompMonitor", "current is running");
        }
        return;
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
                com.elvishew.xlog.XLog$Log.i("WeChatCompMonitor", new StringBuilder("handleMessage current top: ").append(v4_1).toString());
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

    synthetic void lambda$start$0$com-yunke-enterprise-service-common-usage-YkCompChangedMonitor(java.util.List p5, long p6)
    {
        this.checkRunningState();
        if ((p5 != null) && (!p5.isEmpty())) {
            if (p6 > 0) {
                int v1_1 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopComp(com.yunke.enterprise.service.common.AppEnv.getContext());
                com.elvishew.xlog.XLog$Log.i("WeChatCompMonitor", new StringBuilder("start current top: ").append(v1_1).toString());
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

    public void start(java.util.List p3, long p4)
    {
        this.handler.post(new com.yunke.enterprise.service.common.usage.YkCompChangedMonitor$$ExternalSyntheticLambda0(this, p3, p4));
        return;
    }
}
