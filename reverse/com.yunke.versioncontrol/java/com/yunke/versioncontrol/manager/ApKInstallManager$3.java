package com.yunke.versioncontrol.manager;
 class ApKInstallManager$3 extends android.content.pm.IPackageInstallObserver2$Stub {
    final synthetic com.yunke.versioncontrol.manager.ApKInstallManager this$0;

    public ApKInstallManager$3(com.yunke.versioncontrol.manager.ApKInstallManager p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onPackageInstalled(String p4, int p5, String p6, android.os.Bundle p7)
    {
        com.yunke.versioncontrol.install.InstallApkObserver v0_0 = com.yunke.versioncontrol.manager.ApKInstallManager.access$000();
        String v1_2 = new StringBuilder("oldInstallPackage 包安装完成:");
        v1_2.append(p4);
        v1_2.append("returnCode:");
        v1_2.append(p5);
        v1_2.append(" msg:");
        v1_2.append(p6);
        com.elvishew.xlog.XLog$Log.d(v0_0, v1_2.toString());
        com.yunke.versioncontrol.manager.ApKInstallManager.access$200(this.this$0).onPackageInstalled(p4, p5, p6, p7);
        return;
    }

    public void onUserActionRequired(android.content.Intent p1)
    {
        return;
    }
}
