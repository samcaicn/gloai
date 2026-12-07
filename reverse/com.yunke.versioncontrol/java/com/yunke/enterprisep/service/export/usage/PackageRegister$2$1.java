package com.yunke.enterprisep.service.export.usage;
 class PackageRegister$2$1 implements java.lang.Runnable {
    final synthetic com.yunke.enterprisep.service.export.usage.PackageRegister$2 this$0;

    public PackageRegister$2$1(com.yunke.enterprisep.service.export.usage.PackageRegister$2 p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        int v0_0 = 0;
        try {
            while ((v0_0 < 5) && (!com.yunke.enterprisep.service.export.usage.PackageRegister.g(com.yunke.enterprise.service.common.AppEnv.getContext()))) {
                v0_0++;
                android.os.SystemClock.sleep(1000);
            }
        } catch (int v0_1) {
            com.elvishew.xlog.XLog$Log.e("YkExportApi:PackageRegister", "call cause exception", v0_1);
        }
        return;
    }
}
