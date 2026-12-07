package com.yunke.enterprisep.service.export.usage;
 class CompRegister$2 implements android.os.IBinder$DeathRecipient {

    public CompRegister$2()
    {
        return;
    }

    public void binderDied()
    {
        com.elvishew.xlog.XLog$Log.i("YkExportApi:CompRegister", "binderDied!!!");
        com.yunke.enterprisep.service.export.usage.CompRegister.b().unlinkToDeath(this, 0);
        com.yunke.enterprisep.service.export.YkExportApi.getThread().postDelayed(new com.yunke.enterprisep.service.export.usage.CompRegister$2$1(this), 2000);
        return;
    }
}
