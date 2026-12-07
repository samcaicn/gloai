package com.yunke.home.model;
public final class AppDownloadManager {
    public static final com.yunke.home.model.AppDownloadManager INSTANCE = None;
    private static final long PART_SIZE = 10485760;
    private static final kotlin.c checkPointFilePath$delegate;
    private static final java.util.HashMap downloadTaskMap;

    static AppDownloadManager()
    {
        com.yunke.home.model.AppDownloadManager.INSTANCE = new com.yunke.home.model.AppDownloadManager();
        com.yunke.home.model.AppDownloadManager.downloadTaskMap = new java.util.HashMap();
        com.yunke.home.model.AppDownloadManager.checkPointFilePath$delegate = kotlin.d.b(kotlin.LazyThreadSafetyMode.SYNCHRONIZED, com.yunke.home.model.AppDownloadManager$checkPointFilePath$2.INSTANCE);
        return;
    }

    private AppDownloadManager()
    {
        return;
    }

    public static synthetic void a(com.yunke.home.model.AppDownloadCallback p0, String p1, String p2, com.sdk.android.download.model.ResumableDownloadRequest p3, long p4, long p6)
    {
        com.yunke.home.model.AppDownloadManager.buildResumeableDownloadRequest$lambda$1$lambda$0(p0, p1, p2, p3, p4, p6);
        return;
    }

    public static final synthetic String access$getCheckPointFilePath(com.yunke.home.model.AppDownloadManager p0)
    {
        return p0.getCheckPointFilePath();
    }

    public static final synthetic java.io.File access$getDownloadDir(com.yunke.home.model.AppDownloadManager p0)
    {
        return p0.getDownloadDir();
    }

    public static final synthetic java.util.HashMap access$getDownloadTaskMap$p()
    {
        return com.yunke.home.model.AppDownloadManager.downloadTaskMap;
    }

    private final com.sdk.android.download.model.ResumableDownloadRequest buildResumeableDownloadRequest(String p4, String p5, String p6, com.yunke.home.model.AppDownloadCallback p7)
    {
        com.sdk.android.download.model.ResumableDownloadRequest v0_1 = new com.sdk.android.download.model.ResumableDownloadRequest(p5, p6);
        v0_1.setEnableCheckPoint(Boolean.TRUE);
        v0_1.setCheckPointFilePath(this.getCheckPointFilePath());
        v0_1.setPartSize(10485760);
        v0_1.setCRC64(com.sdk.android.download.model.OSSRequest$CRC64Config.YES);
        com.yunke.home.model.a v3_1 = new com.yunke.home.model.a;
        v3_1(p7, p4, p5);
        v0_1.setProgressListener(v3_1);
        return v0_1;
    }

    public static synthetic com.sdk.android.download.model.ResumableDownloadRequest buildResumeableDownloadRequest$default(com.yunke.home.model.AppDownloadManager p0, String p1, String p2, String p3, com.yunke.home.model.AppDownloadCallback p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        return p0.buildResumeableDownloadRequest(p1, p2, p3, p4);
    }

    private static final void buildResumeableDownloadRequest$lambda$1$lambda$0(com.yunke.home.model.AppDownloadCallback p7, String p8, String p9, com.sdk.android.download.model.ResumableDownloadRequest p10, long p11, long p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "$url");
        if (p7 != null) {
            p7.onProgress(p8, p9, p11, p13);
        }
        return;
    }

    public static synthetic void download$default(com.yunke.home.model.AppDownloadManager p0, String p1, String p2, com.yunke.home.model.AppDownloadCallback p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.download(p1, p2, p3);
        return;
    }

    private final String getCheckPointFilePath()
    {
        return ((String) com.yunke.home.model.AppDownloadManager.checkPointFilePath$delegate.getValue());
    }

    private final java.io.File getDownloadDir()
    {
        this = new java.io.File;
        String v0_3 = android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_DOWNLOADS).getAbsolutePath();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_3);
        v1_1.append("/yklivedirector");
        this(v1_1.toString());
        return this;
    }

    public final String buildSaveFilePath(android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        String v2_7 = this.getDownloadDir().getAbsolutePath();
        int v4_1 = com.android.lib.base.utils.f.a(p4);
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v2_7);
        v1_1.append(java.io.File.separator);
        v1_1.append(v4_1);
        String v3_1 = new java.io.File(v1_1.toString());
        String v2_2 = v3_1.getParentFile();
        if ((v2_2 == null) || (v2_2.exists() != 1)) {
            String v2_4 = v3_1.getParentFile();
            if (v2_4 != null) {
                v2_4.mkdirs();
            }
        }
        String v2_5 = v3_1.getAbsolutePath();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "getAbsolutePath(...)");
        return v2_5;
    }

    public final void cancelAll()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.home.model.AppDownloadManager$cancelAll$1(0), 3, 0);
        return;
    }

    public final void deleteAllFile()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.home.model.AppDownloadManager$deleteAllFile$1(0), 3, 0);
        return;
    }

    public final void download(String p5, String p6, com.yunke.home.model.AppDownloadCallback p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "url");
        if (!this.isDownloading(p6)) {
            com.yunke.base.YKAppContext$Companion v0_3 = com.yunke.base.YKAppContext.Companion;
            String v1_0 = this.buildSaveFilePath(v0_3.getContext(), p6);
            if (!w.b.a(new java.io.File(v1_0))) {
                com.yunke.home.model.AppDownloadManager$download$callback$1 v2_5 = new java.io.File(v1_0).getParentFile();
                if (v2_5 != null) {
                    v2_5.mkdirs();
                }
                com.yunke.home.model.AppDownloadManager$download$callback$1 v2_7 = new java.io.File(this.getCheckPointFilePath());
                if (!w.b.a(v2_7)) {
                    v2_7.mkdirs();
                }
                com.sdk.android.download.internal.OSSAsyncTask v4_2 = v0_3.getContext().getDownloadClient().asyncResumableDownload(this.buildResumeableDownloadRequest(p5, p6, v1_0, p7), new com.yunke.home.model.AppDownloadManager$download$callback$1(p6, p7, p5, v1_0));
                if (v4_2 != null) {
                    com.yunke.home.model.AppDownloadManager.downloadTaskMap.put(p6, v4_2);
                }
            } else {
                com.yunke.home.model.AppDownloadManager.downloadTaskMap.remove(p6);
                if (p7 != null) {
                    p7.onComplete(p5, p6, v1_0);
                    return;
                }
            }
            return;
        } else {
            com.sdk.android.download.internal.OSSAsyncTask v4_4 = com.yunke.home.model.AppDownloadManager.downloadTaskMap;
            java.util.HashMap v5_5 = ((com.sdk.android.download.internal.OSSAsyncTask) v4_4.get(p6));
            if (v5_5 != null) {
                v5_5.cancel();
            }
            v4_4.remove(p6);
            return;
        }
    }

    public final boolean isDownloading(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "url");
        return com.yunke.home.model.AppDownloadManager.downloadTaskMap.containsKey(p1);
    }
}
