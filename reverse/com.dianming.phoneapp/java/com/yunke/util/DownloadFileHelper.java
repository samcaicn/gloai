package com.yunke.util;
public final class DownloadFileHelper {
    public static final com.yunke.util.DownloadFileHelper a;
    private static final String b;

    static DownloadFileHelper()
    {
        com.yunke.util.DownloadFileHelper.a = new com.yunke.util.DownloadFileHelper();
        com.yunke.util.DownloadFileHelper.b = "DownloadFileHelper";
        return;
    }

    private DownloadFileHelper()
    {
        return;
    }

    public final boolean a(android.content.Context p3, com.yunke.common.net.entity.DownloadModel p4, String p5)
    {
        int v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "sourceType");
        int v3_7 = p3.getExternalFilesDir(android.os.Environment.DIRECTORY_DOWNLOADS);
        if (v3_7 == 0) {
            v3_1 = 0;
        } else {
            v3_1 = v3_7.getPath();
        }
        String v5_1 = new java.io.File(v3_1, p4.getSourceType());
        String v0_3 = new StringBuilder();
        v0_3.append("-------资源下载 files地址 ");
        v0_3.append(v5_1.exists());
        v0_3.append("----");
        v0_3.append(v5_1.getPath());
        com.yunke.util.j.c(com.yunke.util.DownloadFileHelper.b, v0_3.toString());
        if (!v5_1.exists()) {
            v5_1.mkdirs();
        }
        int v3_5 = new java.io.File(v5_1.getPath(), p4.getMediaType());
        if (!v3_5.exists()) {
            v3_5.mkdirs();
        }
        return 0;
    }
}
