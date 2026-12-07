package com.yunke.home.model;
public final class MaterialDownloadManager$download$callback$1 implements com.sdk.android.download.callback.OSSCompletedCallback {
    final synthetic ref.WeakReference $completedCallbackWeakReference;
    final synthetic String $id;
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    final synthetic String $localFile;
    final synthetic String $name;
    final synthetic String $url;

    public MaterialDownloadManager$download$callback$1(String p1, ref.WeakReference p2, String p3, com.yunke.api.live.model.LivePlatform p4, String p5, String p6)
    {
        this.$url = p1;
        this.$completedCallbackWeakReference = p2;
        this.$id = p3;
        this.$livePlatform = p4;
        this.$name = p5;
        this.$localFile = p6;
        return;
    }

    public bridge synthetic void onFailure(com.sdk.android.download.model.OSSRequest p1, com.sdk.android.download.ClientException p2, com.sdk.android.download.ServiceException p3)
    {
        this.onFailure(((com.sdk.android.download.model.ResumableDownloadRequest) p1), p2, p3);
        return;
    }

    public void onFailure(com.sdk.android.download.model.ResumableDownloadRequest p7, com.sdk.android.download.ClientException p8, com.sdk.android.download.ServiceException p9)
    {
        Object v7_4;
        String v1_0 = 0;
        if (p7 == null) {
            v7_4 = 0;
        } else {
            v7_4 = p7.getUrl();
        }
        com.yunke.api.live.model.LivePlatform v2_2;
        if (p8 == null) {
            v2_2 = 0;
        } else {
            v2_2 = com.yunke.base.utils.h.a(p8);
        }
        if (p9 != null) {
            v1_0 = com.yunke.base.utils.h.a(p9);
        }
        String v3_1 = new StringBuilder();
        v3_1.append("下载失败:");
        v3_1.append(v7_4);
        v3_1.append(", clientException: ");
        v3_1.append(v2_2);
        v3_1.append(", serviceException:");
        v3_1.append(v1_0);
        String v1_2 = new Object[0];
        timber.log.Timber.a.r(v3_1.toString(), v1_2);
        com.yunke.home.model.MaterialDownloadManager.access$getDownloadTaskMap$p().remove(this.$url);
        com.yunke.home.model.DownloadCallback v0_3 = ((com.yunke.home.model.DownloadCallback) this.$completedCallbackWeakReference.get());
        if (v0_3 != null) {
            com.sdk.android.download.ServiceException v5_0;
            if (p8 == null) {
                v5_0 = p9;
            } else {
                v5_0 = p8;
            }
            v0_3.onFailure(this.$id, this.$livePlatform, this.$name, this.$url, v5_0);
        }
        String v1_4 = this.$id;
        com.yunke.api.live.model.LivePlatform v2_1 = this.$livePlatform;
        String v3_3 = this.$name;
        String v4_2 = this.$url;
        java.util.Iterator v6_1 = com.yunke.home.model.MaterialDownloadManager.access$getProgressCallbacks$p().iterator();
        while (v6_1.hasNext()) {
            com.sdk.android.download.ServiceException v5_1;
            Object v7_10 = v6_1.next();
            if (p8 == null) {
                v5_1 = p9;
            } else {
                v5_1 = p8;
            }
            ((com.yunke.home.model.DownloadCallback) v7_10).onFailure(v1_4, v2_1, v3_3, v4_2, v5_1);
        }
        return;
    }

    public bridge synthetic void onSuccess(com.sdk.android.download.model.OSSRequest p1, com.sdk.android.download.model.OSSResult p2)
    {
        this.onSuccess(((com.sdk.android.download.model.ResumableDownloadRequest) p1), ((com.sdk.android.download.model.ResumableDownloadResult) p2));
        return;
    }

    public void onSuccess(com.sdk.android.download.model.ResumableDownloadRequest p7, com.sdk.android.download.model.ResumableDownloadResult p8)
    {
        Object v7_4;
        if (p7 == null) {
            v7_4 = 0;
        } else {
            v7_4 = p7.getUrl();
        }
        com.yunke.home.model.DownloadCallback v0_7 = new StringBuilder();
        v0_7.append("下载完成:");
        v0_7.append(v7_4);
        com.yunke.home.model.DownloadCallback v0_1 = new Object[0];
        timber.log.Timber.a.a(v0_7.toString(), v0_1);
        com.yunke.home.model.MaterialDownloadManager.access$getDownloadTaskMap$p().remove(this.$url);
        com.yunke.home.model.DownloadCallback v0_3 = ((com.yunke.home.model.DownloadCallback) this.$completedCallbackWeakReference.get());
        if (v0_3 != null) {
            v0_3.onComplete(this.$id, this.$livePlatform, this.$name, this.$url, this.$localFile);
        }
        String v1_1 = this.$id;
        com.yunke.api.live.model.LivePlatform v2_1 = this.$livePlatform;
        String v3_1 = this.$name;
        String v4_1 = this.$url;
        String v5_1 = this.$localFile;
        java.util.Iterator v6_1 = com.yunke.home.model.MaterialDownloadManager.access$getProgressCallbacks$p().iterator();
        while (v6_1.hasNext()) {
            ((com.yunke.home.model.DownloadCallback) v6_1.next()).onComplete(v1_1, v2_1, v3_1, v4_1, v5_1);
        }
        return;
    }
}
