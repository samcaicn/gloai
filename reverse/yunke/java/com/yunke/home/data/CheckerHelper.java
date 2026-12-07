package com.yunke.home.data;
public final class CheckerHelper {
    public static final com.yunke.home.data.CheckerHelper a;

    static CheckerHelper()
    {
        com.yunke.home.data.CheckerHelper.a = new com.yunke.home.data.CheckerHelper();
        return;
    }

    private CheckerHelper()
    {
        return;
    }

    public final com.sdk.android.download.model.ResumableDownloadRequest a(String p1, String p2)
    {
        this = new com.sdk.android.download.model.ResumableDownloadRequest;
        this(p1, p2);
        this.setEnableCheckPoint(Boolean.TRUE);
        this.setCheckPointFilePath(com.yunke.base.utils.TaskFileDirUtil.a.b());
        this.setPartSize(10485760);
        this.setCRC64(com.sdk.android.download.model.OSSRequest$CRC64Config.YES);
        return this;
    }

    public final Object b(String p9, kotlin.coroutines.c p10)
    {
        com.yunke.home.data.CheckerHelper$downloadRemoteUrl$1 v0_2;
        if (!(p10 instanceof com.yunke.home.data.CheckerHelper$downloadRemoteUrl$1)) {
            v0_2 = new com.yunke.home.data.CheckerHelper$downloadRemoteUrl$1(this, p10);
        } else {
            v0_2 = ((com.yunke.home.data.CheckerHelper$downloadRemoteUrl$1) p10);
            Object v1_2 = ((com.yunke.home.data.CheckerHelper$downloadRemoteUrl$1) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.CheckerHelper$downloadRemoteUrl$1) p10).label = (v1_2 - -2147483648);
            }
        }
        int v10_2;
        int v10_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        Object v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v10_1);
            v10_2 = 2;
        } else {
            if (v2_0 != 1) {
                Boolean v8_1 = new IllegalStateException;
                v8_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v8_1;
            } else {
                Boolean v8_2 = v0_2.I$0;
                p9 = ((String) v0_2.L$1);
                Object v2_2 = ((com.yunke.home.data.CheckerHelper) v0_2.L$0);
                kotlin.e.b(v10_1);
                v10_2 = v8_2;
                this = v2_2;
            }
        }
        while (v10_2 > 0) {
            long v4_0 = com.yunke.base.utils.TaskFileDirUtil.a;
            com.sdk.android.download.DownloadClient v5_0 = com.yunke.base.YKAppContext.Companion;
            int v6_1 = v4_0.a(v5_0.getContext(), p9);
            if (!w.b.a(new java.io.File(v6_1))) {
                java.io.File v7_4 = new java.io.File(v4_0.b());
                if (!w.b.a(v7_4)) {
                    v7_4.mkdirs();
                }
                v5_0.getContext().getDownloadClient().asyncResumableDownload(this.a(p9, v6_1), 0).waitUntilFinished();
                return d4.a.a(1);
            } else {
                this = d4.a.a(1);
                return this;
            }
        }
        return d4.a.a(0);
    }
}
