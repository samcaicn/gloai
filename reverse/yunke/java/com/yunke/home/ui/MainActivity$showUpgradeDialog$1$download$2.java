package com.yunke.home.ui;
public final class MainActivity$showUpgradeDialog$1$download$2 implements com.yunke.home.model.AppDownloadCallback {
    public final synthetic com.yunke.home.ui.MainActivity a;
    public final synthetic com.yunke.home.model.response.VersionInfo b;

    public MainActivity$showUpgradeDialog$1$download$2(com.yunke.home.ui.MainActivity p1, com.yunke.home.model.response.VersionInfo p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onComplete(String p7, String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "localFile");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.MainActivity$showUpgradeDialog$1$download$2$onComplete$1(this.a, p9, this.b, 0), 3, 0);
        return;
    }

    public void onFailure(String p7, String p8, Exception p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "url");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.MainActivity$showUpgradeDialog$1$download$2$onFailure$1(this.a, 0), 3, 0);
        return;
    }

    public void onProgress(String p7, String p8, long p9, long p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "url");
        androidx.lifecycle.LifecycleCoroutineScope v0_2 = 0;
        if (p11 > 0) {
            v0_2 = ((((long) 100) * p9) / p11);
        }
        String v8_2 = new StringBuilder();
        v8_2.append("下载进度:");
        v8_2.append(v0_2);
        androidx.lifecycle.LifecycleCoroutineScope v0_4 = new Object[0];
        timber.log.Timber.a.a(v8_2.toString(), v0_4);
        androidx.lifecycle.LifecycleCoroutineScope v0_5 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a);
        com.yunke.home.ui.MainActivity$showUpgradeDialog$1$download$2$onProgress$1 v3 = new com.yunke.home.ui.MainActivity$showUpgradeDialog$1$download$2$onProgress$1;
        v3(p11, p9, this.a, 0);
        kotlinx.coroutines.g.b(v0_5, 0, 0, v3, 3, 0);
        return;
    }
}
