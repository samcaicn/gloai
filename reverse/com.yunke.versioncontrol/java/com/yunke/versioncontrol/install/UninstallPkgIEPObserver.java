package com.yunke.versioncontrol.install;
public class UninstallPkgIEPObserver extends com.miui.enterprise.sdk.IEpDeletePackageObserver$Stub {
    private static final String TAG = "UninstallPkgIEPObserver";
    private final com.yunke.versioncontrol.install.UninstallPkgObserver mUninstallPkgObserver;

    public UninstallPkgIEPObserver()
    {
        this.mUninstallPkgObserver = new com.yunke.versioncontrol.install.UninstallPkgObserver();
        return;
    }

    public void onPackageDeleted(String p2, int p3)
    {
        this.mUninstallPkgObserver.packageDeleted(p2, p3);
        return;
    }

    public void setDownloadInfo(com.yunke.versioncontrol.model.DownloadInfo p2)
    {
        this.mUninstallPkgObserver.setDownloadInfo(p2);
        return;
    }
}
