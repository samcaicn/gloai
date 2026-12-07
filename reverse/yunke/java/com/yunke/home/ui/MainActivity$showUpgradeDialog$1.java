package com.yunke.home.ui;
public final class MainActivity$showUpgradeDialog$1 implements com.yunke.home.ui.dialog.UpgradeDialog$a {
    public final synthetic com.yunke.home.ui.MainActivity a;
    public final synthetic com.yunke.home.model.response.VersionInfo b;

    public MainActivity$showUpgradeDialog$1(com.yunke.home.ui.MainActivity p1, com.yunke.home.model.response.VersionInfo p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.MainActivity$showUpgradeDialog$1$download$1(this.a, 0), 3, 0);
        try {
            com.yunke.home.model.AppDownloadManager.INSTANCE.download(this.b.getUrl(), this.b.getUrl(), new com.yunke.home.ui.MainActivity$showUpgradeDialog$1$download$2(this.a, this.b));
            return;
        } catch (timber.log.Timber$a v0_2) {
            timber.log.Timber.a.e(v0_2);
            return;
        }
    }

    public void b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "apkFile");
        com.yunke.home.ui.MainActivity.t(this.a, this.b, p2);
        return;
    }

    public void cancel()
    {
        com.yunke.home.model.AppDownloadManager.INSTANCE.cancelAll();
        return;
    }
}
