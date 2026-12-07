package com.yunke.enterprisep.service.export.usage;
 class PackageRegister$2 implements android.os.IBinder$DeathRecipient {

    public PackageRegister$2()
    {
        return;
    }

    public void binderDied()
    {
        com.elvishew.xlog.XLog$Log.i("YkExportApi:PackageRegister", "binderDied!!!");
        com.yunke.enterprisep.service.export.usage.PackageRegister.d().unlinkToDeath(this, 0);
        com.yunke.enterprisep.service.export.YkExportApi.getThread().postDelayed(new com.yunke.enterprisep.service.export.usage.PackageRegister$2$1(this), 2000);
        return;
    }
}
