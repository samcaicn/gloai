package com.yunke.home.business.download.oss;
public final class OSSDownloadManager$b implements com.sdk.android.download.callback.OSSCompletedCallback {
    public final synthetic com.yunke.home.business.download.oss.OSSDownloadManager a;
    public final synthetic String b;
    public final synthetic com.yunke.api.live.b c;
    public final synthetic String d;

    public OSSDownloadManager$b(com.yunke.home.business.download.oss.OSSDownloadManager p1, String p2, com.yunke.api.live.b p3, String p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void a(com.sdk.android.download.model.ResumableDownloadRequest p6, com.sdk.android.download.ClientException p7, com.sdk.android.download.ServiceException p8)
    {
        java.util.HashMap v6_5;
        Object[] v1_0 = 0;
        if (p6 == null) {
            v6_5 = 0;
        } else {
            v6_5 = p6.getUrl();
        }
        int v2;
        if (p7 == null) {
            v2 = 0;
        } else {
            v2 = com.yunke.base.utils.h.a(p7);
        }
        if (p8 != null) {
            v1_0 = com.yunke.base.utils.h.a(p8);
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("下载失败:");
        v3_1.append(v6_5);
        v3_1.append(", clientException: ");
        v3_1.append(v2);
        v3_1.append(", serviceException:");
        v3_1.append(v1_0);
        Object[] v1_2 = new Object[0];
        timber.log.Timber.a.r(v3_1.toString(), v1_2);
        com.yunke.home.business.download.oss.OSSDownloadManager.a(this.a).remove(this.b);
        com.yunke.api.live.b v5_1 = this.c;
        if (v5_1 != null) {
            if (p7 == null) {
                p7 = p8;
            }
            v5_1.onFailure(p7);
        }
        return;
    }

    public void b(com.sdk.android.download.model.ResumableDownloadRequest p3, com.sdk.android.download.model.ResumableDownloadResult p4)
    {
        com.yunke.api.live.b v3_4;
        if (p3 == null) {
            v3_4 = 0;
        } else {
            v3_4 = p3.getUrl();
        }
        Object[] v0_3 = new StringBuilder();
        v0_3.append("下载完成:");
        v0_3.append(v3_4);
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.a(v0_3.toString(), v0_1);
        com.yunke.home.business.download.oss.OSSDownloadManager.a(this.a).remove(this.b);
        com.yunke.api.live.b v3_5 = this.c;
        if (v3_5 != null) {
            v3_5.a(this.b, this.d);
        }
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
