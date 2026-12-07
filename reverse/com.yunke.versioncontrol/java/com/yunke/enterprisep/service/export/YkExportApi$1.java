package com.yunke.enterprisep.service.export;
 class YkExportApi$1 extends com.yunke.enterprise.service.common.aidl.CommonMessenger {
    final synthetic com.yunke.enterprisep.service.export.InstallCallback val$callback;

    public YkExportApi$1(com.yunke.enterprisep.service.export.InstallCallback p1)
    {
        this.val$callback = p1;
        return;
    }

    public void handle(android.os.Bundle p2)
    {
        super.handle(p2);
        boolean vtmp1 = p2.getBoolean("extra_boolean");
        com.yunke.enterprisep.service.export.InstallCallback v0_1 = this.val$callback;
        if (v0_1 != null) {
            v0_1.isInstallEnabled(vtmp1);
        }
        return;
    }
}
