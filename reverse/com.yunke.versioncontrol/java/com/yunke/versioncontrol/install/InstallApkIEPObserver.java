package com.yunke.versioncontrol.install;
public class InstallApkIEPObserver extends com.miui.enterprise.sdk.IEpInstallPackageObserver$Stub {
    private static final String TAG = "InstallApkIEPObserver";
    private final com.yunke.versioncontrol.install.InstallApkObserver mInstallApkObserver;

    public InstallApkIEPObserver()
    {
        this.mInstallApkObserver = new com.yunke.versioncontrol.install.InstallApkObserver();
        return;
    }

    public void onPackageInstalled(String p4, int p5, String p6, android.os.Bundle p7)
    {
        String v1_2 = new StringBuilder("onPackageInstalled call basePackageName: ");
        v1_2.append(p4);
        v1_2.append(" returnCode:");
        v1_2.append(p5);
        v1_2.append(" msg: ");
        v1_2.append(p6);
        com.elvishew.xlog.XLog$Log.d(com.yunke.versioncontrol.install.InstallApkIEPObserver.TAG, v1_2.toString());
        this.mInstallApkObserver.onPackageInstalled(p4, p5, p6, p7);
        return;
    }
}
