package com.yunke.live.business.upgrade;
public final class AppDownloadManager$a implements com.sdk.android.download.callback.OSSCompletedCallback {
    public final synthetic String a;

    public AppDownloadManager$a(String p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.sdk.android.download.model.ResumableDownloadRequest p4, com.sdk.android.download.ClientException p5, com.sdk.android.download.ServiceException p6)
    {
        java.util.HashMap v4_4;
        String v1 = 0;
        if (p4 == null) {
            v4_4 = 0;
        } else {
            v4_4 = p4.getUrl();
        }
        Object[] v5_3;
        if (p5 == null) {
            v5_3 = 0;
        } else {
            v5_3 = com.yunke.base.utils.h.a(p5);
        }
        if (p6 != null) {
            v1 = com.yunke.base.utils.h.a(p6);
        }
        StringBuilder v6_2 = new StringBuilder();
        v6_2.append("下载失败:");
        v6_2.append(v4_4);
        v6_2.append(", clientException: ");
        v6_2.append(v5_3);
        v6_2.append(", serviceException:");
        v6_2.append(v1);
        Object[] v5_2 = new Object[0];
        timber.log.Timber.a.r(v6_2.toString(), v5_2);
        com.yunke.live.business.upgrade.AppDownloadManager.d().remove(this.a);
        return;
    }

    public void b(com.sdk.android.download.model.ResumableDownloadRequest p3, com.sdk.android.download.model.ResumableDownloadResult p4)
    {
        java.util.HashMap v3_3;
        if (p3 == null) {
            v3_3 = 0;
        } else {
            v3_3 = p3.getUrl();
        }
        Object[] v0_3 = new StringBuilder();
        v0_3.append("下载完成:");
        v0_3.append(v3_3);
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.a(v0_3.toString(), v0_1);
        com.yunke.live.business.upgrade.AppDownloadManager.d().remove(this.a);
        return;
    }

    public bridge synthetic void onFailure(com.sdk.android.download.model.OSSRequest p1, com.sdk.android.download.ClientException p2, com.sdk.android.download.ServiceException p3)
    {
        this.a(((com.sdk.android.download.model.ResumableDownloadRequest) p1), p2, p3);
        return;
    }

    public bridge synthetic void onSuccess(com.sdk.android.download.model.OSSRequest p1, com.sdk.android.download.model.OSSResult p2)
    {
        this.b(((com.sdk.android.download.model.ResumableDownloadRequest) p1), ((com.sdk.android.download.model.ResumableDownloadResult) p2));
        return;
    }
}
