package com.yunke.enterprisep.service.impl;
public class UsageObserverManager$InnerUsageObserverManager {
    private com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver sCompObserver;
    private com.yunke.enterprise.service.common.usage.YkUsageObserver$PackageObserver sPackageObserver;

    static bridge synthetic com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver -$$Nest$fgetsCompObserver(com.yunke.enterprisep.service.impl.UsageObserverManager$InnerUsageObserverManager p0)
    {
        return p0.sCompObserver;
    }

    public UsageObserverManager$InnerUsageObserverManager()
    {
        return;
    }

    public void registerComp(android.os.Messenger p3)
    {
        if (this.sCompObserver == null) {
            this.sCompObserver = new com.yunke.enterprisep.service.impl.UsageObserverManager$InnerUsageObserverManager$1(this, p3);
            try {
                p3.getBinder().linkToDeath(new com.yunke.enterprisep.service.impl.UsageObserverManager$InnerUsageObserverManager$2(this, p3), 0);
            } catch (Throwable) {
            }
            com.yunke.enterprise.service.common.usage.YkUsageObservable.getInstance(com.yunke.enterprisep.service.impl.PluginEnv.getContext()).register(this.sCompObserver);
            com.elvishew.xlog.XLog$Log.e("ExportProvider:Usage", "registerComp!!!");
        }
        return;
    }

    public void registerPackage(android.os.Messenger p3)
    {
        if (this.sPackageObserver == null) {
            this.sPackageObserver = new com.yunke.enterprisep.service.impl.UsageObserverManager$InnerUsageObserverManager$3(this, p3);
            try {
                p3.getBinder().linkToDeath(new com.yunke.enterprisep.service.impl.UsageObserverManager$InnerUsageObserverManager$4(this, p3), 0);
            } catch (Throwable) {
            }
            com.yunke.enterprise.service.common.usage.YkUsageObservable.getInstance(com.yunke.enterprisep.service.impl.PluginEnv.getContext()).register(this.sPackageObserver);
            com.elvishew.xlog.XLog$Log.e("ExportProvider:Usage", "registerPackage!!!");
        }
        return;
    }

    public void unregisterComp()
    {
        if (this.sCompObserver != null) {
            com.yunke.enterprise.service.common.usage.YkUsageObservable.getInstance(com.yunke.enterprisep.service.impl.PluginEnv.getContext()).unregister(this.sCompObserver);
            this.sCompObserver = 0;
            com.elvishew.xlog.XLog$Log.e("ExportProvider:Usage", "unregisterComp!!!");
        }
        return;
    }

    public void unregisterPackage()
    {
        if (this.sPackageObserver != null) {
            com.yunke.enterprise.service.common.usage.YkUsageObservable.getInstance(com.yunke.enterprisep.service.impl.PluginEnv.getContext()).unregister(this.sPackageObserver);
            this.sPackageObserver = 0;
            com.elvishew.xlog.XLog$Log.e("ExportProvider:Usage", "unregisterPackage!!!");
        }
        return;
    }
}
