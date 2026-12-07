package com.yunke.home.business.download.oss;
public final class OSSDownloadManager {
    public static final com.yunke.home.business.download.oss.OSSDownloadManager$Companion Companion;
    public static final com.yunke.home.business.download.oss.OSSDownloadManager b;
    public final java.util.HashMap a;

    static OSSDownloadManager()
    {
        com.yunke.home.business.download.oss.OSSDownloadManager.Companion = new com.yunke.home.business.download.oss.OSSDownloadManager$Companion(0);
        com.yunke.home.business.download.oss.OSSDownloadManager.b = com.yunke.home.business.download.oss.OSSDownloadManager$a.a.a();
        return;
    }

    private OSSDownloadManager()
    {
        this.a = new java.util.HashMap();
        return;
    }

    public synthetic OSSDownloadManager(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic java.util.HashMap a(com.yunke.home.business.download.oss.OSSDownloadManager p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.home.business.download.oss.OSSDownloadManager b()
    {
        return com.yunke.home.business.download.oss.OSSDownloadManager.b;
    }

    public final declared_synchronized com.sdk.android.download.internal.OSSAsyncTask c(String p8, com.yunke.api.live.b p9)
    {
        try {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "url");
            java.util.HashMap v0_1 = com.yunke.base.utils.TaskFileDirUtil.a;
            com.yunke.base.YKAppContext$Companion v1 = com.yunke.base.YKAppContext.Companion;
            String v2_1 = v0_1.a(v1.getContext(), p8);
        } catch (com.yunke.api.live.model.excetions.FileExistsException v8_3) {
            throw v8_3;
        }
        if (w.b.a(new java.io.File(v2_1))) {
            throw new com.yunke.api.live.model.excetions.FileExistsException();
        } else {
            if (this.a.containsKey(p8)) {
                com.yunke.home.business.download.oss.OSSDownloadManager$b v3_5 = ((com.sdk.android.download.internal.OSSAsyncTask) this.a.get(p8));
                if (v3_5 != null) {
                    Object[] v6_1 = new Object[0];
                    timber.log.Timber.a.a("该地址已在下载中", v6_1);
                    if ((!v3_5.isCanceled()) && (!v3_5.isCompleted())) {
                        return v3_5;
                    }
                }
            }
            com.yunke.home.business.download.oss.OSSDownloadManager$b v3_7 = new java.io.File(v0_1.b());
            if (!w.b.a(v3_7)) {
                v3_7.mkdirs();
            }
            com.sdk.android.download.internal.OSSAsyncTask v9_3 = v1.getContext().getDownloadClient().asyncResumableDownload(this.d(p8, v2_1), new com.yunke.home.business.download.oss.OSSDownloadManager$b(this, p8, p9, v2_1));
            if (v9_3 != null) {
                this.a.put(p8, v9_3);
            }
            return v9_3;
        }
    }

    public final com.sdk.android.download.model.ResumableDownloadRequest d(String p1, String p2)
    {
        this = new com.sdk.android.download.model.ResumableDownloadRequest;
        this(p1, p2);
        this.setEnableCheckPoint(Boolean.TRUE);
        this.setCheckPointFilePath(com.yunke.base.utils.TaskFileDirUtil.a.b());
        this.setPartSize(10485760);
        this.setCRC64(com.sdk.android.download.model.OSSRequest$CRC64Config.YES);
        return this;
    }

    public final declared_synchronized void e()
    {
        java.util.HashMap v0_3 = this.a.entrySet().iterator();
        while (v0_3.hasNext()) {
            com.sdk.android.download.internal.OSSAsyncTask v1_3 = ((com.sdk.android.download.internal.OSSAsyncTask) ((java.util.Map$Entry) v0_3.next()).getValue());
            if ((!v1_3.isCompleted()) && (!v1_3.isCanceled())) {
                v1_3.cancel();
            }
        }
        this.a.clear();
        return;
    }
}
