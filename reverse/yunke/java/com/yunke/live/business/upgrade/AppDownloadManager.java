package com.yunke.live.business.upgrade;
public final class AppDownloadManager {
    public static final com.yunke.live.business.upgrade.AppDownloadManager a;
    public static final java.util.HashMap b;
    public static final kotlin.c c;

    static AppDownloadManager()
    {
        com.yunke.live.business.upgrade.AppDownloadManager.a = new com.yunke.live.business.upgrade.AppDownloadManager();
        com.yunke.live.business.upgrade.AppDownloadManager.b = new java.util.HashMap();
        com.yunke.live.business.upgrade.AppDownloadManager.c = kotlin.d.b(kotlin.LazyThreadSafetyMode.SYNCHRONIZED, com.yunke.live.business.upgrade.AppDownloadManager$checkPointFilePath$2.INSTANCE);
        return;
    }

    private AppDownloadManager()
    {
        return;
    }

    public static synthetic void a(com.yunke.live.business.upgrade.a p0, String p1, String p2, com.sdk.android.download.model.ResumableDownloadRequest p3, long p4, long p6)
    {
        com.yunke.live.business.upgrade.AppDownloadManager.f(p0, p1, p2, p3, p4, p6);
        return;
    }

    public static final synthetic String b(com.yunke.live.business.upgrade.AppDownloadManager p0)
    {
        return p0.j();
    }

    public static final synthetic java.io.File c(com.yunke.live.business.upgrade.AppDownloadManager p0)
    {
        return p0.k();
    }

    public static final synthetic java.util.HashMap d()
    {
        return com.yunke.live.business.upgrade.AppDownloadManager.b;
    }

    public static final void f(com.yunke.live.business.upgrade.a p7, String p8, String p9, com.sdk.android.download.model.ResumableDownloadRequest p10, long p11, long p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "$url");
        if (p7 != null) {
            p7.onProgress(p8, p9, p11, p13);
        }
        return;
    }

    public final com.sdk.android.download.model.ResumableDownloadRequest e(String p4, String p5, String p6, com.yunke.live.business.upgrade.a p7)
    {
        com.sdk.android.download.model.ResumableDownloadRequest v0_1 = new com.sdk.android.download.model.ResumableDownloadRequest(p5, p6);
        v0_1.setEnableCheckPoint(Boolean.TRUE);
        v0_1.setCheckPointFilePath(this.j());
        v0_1.setPartSize(10485760);
        v0_1.setCRC64(com.sdk.android.download.model.OSSRequest$CRC64Config.YES);
        com.yunke.live.business.upgrade.b v3_1 = new com.yunke.live.business.upgrade.b;
        v3_1(p7, p4, p5);
        v0_1.setProgressListener(v3_1);
        return v0_1;
    }

    public final String g(android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        String v2_7 = this.k().getAbsolutePath();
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

    public final void h()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.live.business.upgrade.AppDownloadManager$deleteAllFile$1(0), 3, 0);
        return;
    }

    public final void i(String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "url");
        if (this.l(p6)) {
            com.sdk.android.download.DownloadClient v0_6 = com.yunke.live.business.upgrade.AppDownloadManager.b;
            String v1_0 = ((com.sdk.android.download.internal.OSSAsyncTask) v0_6.get(p6));
            if (v1_0 != null) {
                v1_0.cancel();
            }
            v0_6.remove(p6);
        }
        com.sdk.android.download.DownloadClient v0_1 = com.yunke.base.YKAppContext.Companion;
        String v1_2 = this.g(v0_1.getContext(), p6);
        if (!w.b.a(new java.io.File(v1_2))) {
            int v2_5 = new java.io.File(v1_2).getParentFile();
            if (v2_5 != 0) {
                v2_5.mkdirs();
            }
            int v2_7 = new java.io.File(this.j());
            if (!w.b.a(v2_7)) {
                v2_7.mkdirs();
            }
            com.sdk.android.download.internal.OSSAsyncTask v4_2 = v0_1.getContext().getDownloadClient().asyncResumableDownload(this.e(p5, p6, v1_2, 0), new com.yunke.live.business.upgrade.AppDownloadManager$a(p6));
            if (v4_2 != null) {
                com.yunke.live.business.upgrade.AppDownloadManager.b.put(p6, v4_2);
            }
            v4_2.waitUntilFinished();
            return;
        } else {
            com.yunke.live.business.upgrade.AppDownloadManager.b.remove(p6);
            return;
        }
    }

    public final String j()
    {
        return ((String) com.yunke.live.business.upgrade.AppDownloadManager.c.getValue());
    }

    public final java.io.File k()
    {
        this = new java.io.File;
        String v0_3 = android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_DOWNLOADS).getAbsolutePath();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_3);
        v1_1.append("/yklivedirector/upgrade");
        this(v1_1.toString());
        return this;
    }

    public final boolean l(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "url");
        return com.yunke.live.business.upgrade.AppDownloadManager.b.containsKey(p1);
    }
}
