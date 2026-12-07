package com.yunke.live.data;
public final class UploadLogRepository {
    public final String a;
    public final kotlin.c b;

    public UploadLogRepository()
    {
        this.a = "UploadLogRepository";
        this.b = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, com.yunke.live.data.UploadLogRepository$appApi$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.live.data.b a(com.yunke.live.data.UploadLogRepository p0)
    {
        return p0.e();
    }

    public static final synthetic String b(com.yunke.live.data.UploadLogRepository p0)
    {
        return p0.a;
    }

    public static final synthetic void c(com.yunke.live.data.UploadLogRepository p0, java.util.List p1, String p2)
    {
        p0.g(p1, p2);
        return;
    }

    public final Object d(String p8, boolean p9, kotlin.coroutines.c p10)
    {
        kotlin.l v7_1 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.live.data.UploadLogRepository$doUploadFile$2(new java.io.File(p8), p9, this, p8, 0), p10);
        if (v7_1 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v7_1;
        }
    }

    public final com.yunke.live.data.b e()
    {
        return ((com.yunke.live.data.b) this.b.getValue());
    }

    public final Object f(com.yunke.live.model.info.UploadLogParam p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.live.data.UploadLogRepository$uploadLog$2(p4, this, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final void g(java.util.List p7, String p8)
    {
        try {
            java.io.FileOutputStream v1_1 = new java.io.FileOutputStream(new java.io.File(p8));
            try {
                Throwable v8_5 = new java.util.zip.ZipOutputStream(v1_1);
            } catch (int v7_3) {
                try {
                    throw v7_3;
                } catch (Throwable v8_1) {
                    kotlin.io.b.a(v1_1, v7_3);
                    throw v8_1;
                }
            }
            int v7_5 = p7.iterator();
            while (v7_5.hasNext()) {
                int v2_2 = ((java.io.File) v7_5.next());
                byte[] v3_1 = new byte[1024];
                v8_5.putNextEntry(new java.util.zip.ZipEntry(v2_2.getName()));
                java.io.FileInputStream v4_3 = new java.io.FileInputStream(v2_2);
                while(true) {
                    int v2_5 = v4_3.read(v3_1);
                    if (v2_5 == -1) {
                        break;
                    }
                    v8_5.write(v3_1, 0, v2_5);
                }
                v8_5.closeEntry();
            }
            kotlin.io.b.a(v8_5, 0);
            kotlin.io.b.a(v1_1, 0);
            return;
        } catch (int v7_4) {
            Throwable v8_4 = new Object[0];
            timber.log.Timber.a.v(this.a).t(v7_4, "--------- 文件压缩异常=$", v8_4);
            return;
        }
    }
}
