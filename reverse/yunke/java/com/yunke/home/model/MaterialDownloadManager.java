package com.yunke.home.model;
public final class MaterialDownloadManager {
    public static final com.yunke.home.model.MaterialDownloadManager INSTANCE = None;
    public static final long PART_SIZE = 10485760;
    private static final java.util.HashMap downloadTaskMap;
    private static final java.util.concurrent.CopyOnWriteArrayList progressCallbacks;

    static MaterialDownloadManager()
    {
        com.yunke.home.model.MaterialDownloadManager.INSTANCE = new com.yunke.home.model.MaterialDownloadManager();
        com.yunke.home.model.MaterialDownloadManager.downloadTaskMap = new java.util.HashMap();
        com.yunke.home.model.MaterialDownloadManager.progressCallbacks = new java.util.concurrent.CopyOnWriteArrayList();
        return;
    }

    private MaterialDownloadManager()
    {
        return;
    }

    public static synthetic void a(ref.WeakReference p0, String p1, com.yunke.api.live.model.LivePlatform p2, String p3, String p4, com.sdk.android.download.model.ResumableDownloadRequest p5, long p6, long p8)
    {
        com.yunke.home.model.MaterialDownloadManager.buildResumeableDownloadRequest$lambda$2$lambda$1(p0, p1, p2, p3, p4, p5, p6, p8);
        return;
    }

    public static final synthetic java.util.HashMap access$getDownloadTaskMap$p()
    {
        return com.yunke.home.model.MaterialDownloadManager.downloadTaskMap;
    }

    public static final synthetic java.util.concurrent.CopyOnWriteArrayList access$getProgressCallbacks$p()
    {
        return com.yunke.home.model.MaterialDownloadManager.progressCallbacks;
    }

    public static synthetic com.sdk.android.download.model.ResumableDownloadRequest buildResumeableDownloadRequest$default(com.yunke.home.model.MaterialDownloadManager p7, String p8, String p9, String p10, com.yunke.api.live.model.LivePlatform p11, String p12, ref.WeakReference p13, int p14, Object p15)
    {
        if ((p14 & 32) != 0) {
            p13 = 0;
        }
        return p7.buildResumeableDownloadRequest(p8, p9, p10, p11, p12, p13);
    }

    private static final void buildResumeableDownloadRequest$lambda$2$lambda$1(ref.WeakReference p0, String p1, com.yunke.api.live.model.LivePlatform p2, String p3, String p4, com.sdk.android.download.model.ResumableDownloadRequest p5, long p6, long p8)
    {
        String v2_1;
        String v3_1;
        com.yunke.api.live.model.LivePlatform v4_1;
        String v5_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$url");
        if (p0 == null) {
            v5_1 = p4;
            v4_1 = p3;
            v3_1 = p2;
            v2_1 = p1;
        } else {
            java.util.Iterator v0_2 = ((com.yunke.home.model.DownloadCallback) p0.get());
            if (v0_2 == null) {
            } else {
                v5_1 = p4;
                v4_1 = p3;
                v3_1 = p2;
                v2_1 = p1;
                v0_2.onProgress(p1, p2, p3, p4, p6, p8);
            }
        }
        java.util.Iterator v0_4 = com.yunke.home.model.MaterialDownloadManager.progressCallbacks.iterator();
        while (v0_4.hasNext()) {
            ((com.yunke.home.model.DownloadCallback) v0_4.next()).onProgress(v2_1, v3_1, v4_1, v5_1, p6, p8);
        }
        return;
    }

    public static synthetic void download$default(com.yunke.home.model.MaterialDownloadManager p6, String p7, String p8, String p9, com.yunke.api.live.model.LivePlatform p10, com.yunke.home.model.DownloadCallback p11, int p12, Object p13)
    {
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        p6.download(p7, p8, p9, p10, p11);
        return;
    }

    public final void addProgressCallback(com.yunke.home.model.DownloadCallback p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "callback");
        java.util.concurrent.CopyOnWriteArrayList v1_1 = com.yunke.home.model.MaterialDownloadManager.progressCallbacks;
        if (!v1_1.contains(p2)) {
            v1_1.add(p2);
        }
        return;
    }

    public final com.sdk.android.download.model.ResumableDownloadRequest buildResumeableDownloadRequest(String p7, String p8, String p9, com.yunke.api.live.model.LivePlatform p10, String p11, ref.WeakReference p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "localFilePath");
        com.sdk.android.download.model.ResumableDownloadRequest v6_1 = new com.sdk.android.download.model.ResumableDownloadRequest;
        v6_1(p9, p11);
        v6_1.setEnableCheckPoint(Boolean.TRUE);
        v6_1.setCheckPointFilePath(com.yunke.base.utils.TaskFileDirUtil.a.b());
        v6_1.setPartSize(10485760);
        v6_1.setCRC64(com.sdk.android.download.model.OSSRequest$CRC64Config.YES);
        v6_1.setProgressListener(new com.yunke.home.model.b(p12, p7, p10, p8, p9));
        return v6_1;
    }

    public final void cancelAll()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.home.model.MaterialDownloadManager$cancelAll$1(0), 3, 0);
        return;
    }

    public final void download(String p11, String p12, String p13, com.yunke.api.live.model.LivePlatform p14, com.yunke.home.model.DownloadCallback p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "livePlatform");
        if ((p13 != null) && (!this.isDownloading(p13))) {
            boolean v0_1 = com.yunke.base.utils.TaskFileDirUtil.a;
            com.yunke.base.YKAppContext$Companion v1 = com.yunke.base.YKAppContext.Companion;
            com.yunke.home.model.DownloadCallback v8_0 = v0_1.a(v1.getContext(), p13);
            if (!w.b.a(new java.io.File(v8_0))) {
                String v15_1 = v8_0;
                java.io.File v2_5 = new java.io.File(v0_1.b());
                if (!w.b.a(v2_5)) {
                    v2_5.mkdirs();
                }
                String v9_0 = new ref.WeakReference(p15);
                com.sdk.android.download.internal.OSSAsyncTask v10_2 = v1.getContext().getDownloadClient().asyncResumableDownload(this.buildResumeableDownloadRequest(p11, p12, p13, p14, v15_1, v9_0), new com.yunke.home.model.MaterialDownloadManager$download$callback$1(p13, v9_0, p11, p14, p12, v15_1));
                if (v10_2 != null) {
                    com.yunke.home.model.MaterialDownloadManager.downloadTaskMap.put(p13, v10_2);
                }
            } else {
                com.yunke.home.model.MaterialDownloadManager.downloadTaskMap.remove(p13);
                if (p15 != null) {
                    p15.onComplete(p11, p14, p12, p13, v8_0);
                    return;
                }
            }
        }
        return;
    }

    public final boolean isDownloading(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "url");
        return com.yunke.home.model.MaterialDownloadManager.downloadTaskMap.containsKey(p1);
    }

    public final void removeAllCallback()
    {
        com.yunke.home.model.MaterialDownloadManager.progressCallbacks.clear();
        return;
    }

    public final void removeProgressCallback(com.yunke.home.model.DownloadCallback p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "callback");
        com.yunke.home.model.MaterialDownloadManager.progressCallbacks.remove(p1);
        return;
    }
}
