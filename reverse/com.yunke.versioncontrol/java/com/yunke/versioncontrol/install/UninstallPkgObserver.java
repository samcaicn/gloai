package com.yunke.versioncontrol.install;
public class UninstallPkgObserver extends android.content.pm.IPackageDeleteObserver$Stub {
    private static final String TAG = "UninstallPkgObserver";
    private com.yunke.versioncontrol.model.DownloadInfo mDownloadInfo;

    public UninstallPkgObserver()
    {
        return;
    }

    public void packageDeleted(String p4, int p5)
    {
        StringBuilder v1_1 = new StringBuilder("version control UninstallPackageObserver.packageDeleted: packageName=");
        v1_1.append(p4);
        v1_1.append(" returnCode=");
        v1_1.append(p5);
        com.elvishew.xlog.XLog$Log.v(com.yunke.versioncontrol.install.UninstallPkgObserver.TAG, v1_1.toString());
        return;
    }

    public void setDownloadInfo(com.yunke.versioncontrol.model.DownloadInfo p1)
    {
        this.mDownloadInfo = p1;
        return;
    }
}
