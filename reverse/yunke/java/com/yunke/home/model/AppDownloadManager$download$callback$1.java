package com.yunke.home.model;
public final class AppDownloadManager$download$callback$1 implements com.sdk.android.download.callback.OSSCompletedCallback {
    final synthetic String $id;
    final synthetic String $localFile;
    final synthetic com.yunke.home.model.AppDownloadCallback $progressCallback;
    final synthetic String $url;

    public AppDownloadManager$download$callback$1(String p1, com.yunke.home.model.AppDownloadCallback p2, String p3, String p4)
    {
        this.$url = p1;
        this.$progressCallback = p2;
        this.$id = p3;
        this.$localFile = p4;
        return;
    }

    public bridge synthetic void onFailure(com.sdk.android.download.model.OSSRequest p1, com.sdk.android.download.ClientException p2, com.sdk.android.download.ServiceException p3)
    {
        this.onFailure(((com.sdk.android.download.model.ResumableDownloadRequest) p1), p2, p3);
        return;
    }

    public void onFailure(com.sdk.android.download.model.ResumableDownloadRequest p6, com.sdk.android.download.ClientException p7, com.sdk.android.download.ServiceException p8)
    {
        com.yunke.home.model.AppDownloadCallback v6_4;
        Object[] v1_0 = 0;
        if (p6 == null) {
            v6_4 = 0;
        } else {
            v6_4 = p6.getUrl();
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
        v3_1.append(v6_4);
        v3_1.append(", clientException: ");
        v3_1.append(v2);
        v3_1.append(", serviceException:");
        v3_1.append(v1_0);
        Object[] v1_2 = new Object[0];
        timber.log.Timber.a.r(v3_1.toString(), v1_2);
        com.yunke.home.model.AppDownloadManager.access$getDownloadTaskMap$p().remove(this.$url);
        com.yunke.home.model.AppDownloadCallback v6_6 = this.$progressCallback;
        if (v6_6 != null) {
            if (p7 == null) {
                p7 = p8;
            }
            v6_6.onFailure(this.$id, this.$url, p7);
        }
        return;
    }

    public bridge synthetic void onSuccess(com.sdk.android.download.model.OSSRequest p1, com.sdk.android.download.model.OSSResult p2)
    {
        this.onSuccess(((com.sdk.android.download.model.ResumableDownloadRequest) p1), ((com.sdk.android.download.model.ResumableDownloadResult) p2));
        return;
    }

    public void onSuccess(com.sdk.android.download.model.ResumableDownloadRequest p3, com.sdk.android.download.model.ResumableDownloadResult p4)
    {
        com.yunke.home.model.AppDownloadCallback v3_4;
        if (p3 == null) {
            v3_4 = 0;
        } else {
            v3_4 = p3.getUrl();
        }
        String v0_4 = new StringBuilder();
        v0_4.append("下载完成:");
        v0_4.append(v3_4);
        String v0_1 = new Object[0];
        timber.log.Timber.a.a(v0_4.toString(), v0_1);
        com.yunke.home.model.AppDownloadManager.access$getDownloadTaskMap$p().remove(this.$url);
        com.yunke.home.model.AppDownloadCallback v3_3 = this.$progressCallback;
        if (v3_3 != null) {
            v3_3.onComplete(this.$id, this.$url, this.$localFile);
        }
        return;
    }
}
