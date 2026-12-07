package com.yunke.api.live.errlog;
public final class ErrorLogUploadRepository {
    public final kotlin.c a;

    public ErrorLogUploadRepository()
    {
        this.a = kotlin.d.a(com.yunke.api.live.errlog.ErrorLogUploadRepository$reportApi$2.INSTANCE);
        return;
    }

    public static final synthetic String a(com.yunke.api.live.errlog.ErrorLogUploadRepository p0, android.content.Context p1, String p2)
    {
        return p0.d(p1, p2);
    }

    public static final synthetic String b(com.yunke.api.live.errlog.ErrorLogUploadRepository p0, android.content.Context p1, String p2)
    {
        return p0.f(p1, p2);
    }

    public static final synthetic com.yunke.base.network.a c(com.yunke.api.live.errlog.ErrorLogUploadRepository p0)
    {
        return p0.g();
    }

    public final String d(android.content.Context p5, String p6)
    {
        try {
            android.net.Uri v1_3 = p5.getExternalCacheDir();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
            android.net.Uri v1_6 = v1_3.getAbsolutePath();
            int v2_1 = java.io.File.separator;
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append(v1_6);
            v3_1.append(v2_1);
            v3_1.append("captureScreen");
            v3_1.append(v2_1);
            v3_1.append(p6);
            String v0 = v3_1.toString();
            android.os.Bundle v6_2 = new java.io.File(v0);
        } catch (Exception) {
            return v0;
        }
        if (!w.b.a(v6_2)) {
            android.net.Uri v1_1 = v6_2.getParentFile();
            if (v1_1 != null) {
                v1_1.mkdirs();
            }
            v6_2.createNewFile();
        }
        android.os.Bundle v6_4 = new android.os.Bundle();
        v6_4.putString("path", v0);
        p5.getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider"), "captureScreen", 0, v6_4);
        return v0;
    }

    public final Object e(android.content.Context p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.api.live.errlog.ErrorLogUploadRepository$captureScreenAndUpload$2(this, p4, 0), p5);
    }

    public final String f(android.content.Context p5, String p6)
    {
        try {
            java.io.File v1_3 = p5.getExternalFilesDir("captureScreen");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
            java.io.File v1_4 = v1_3.getAbsolutePath();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append(v1_4);
            v3_1.append(java.io.File.separator);
            v3_1.append(p6);
            String v0 = v3_1.toString();
            com.yunke.base.utils.q v6_2 = new java.io.File(v0);
        } catch (Exception) {
            return v0;
        }
        if (!w.b.a(v6_2)) {
            java.io.File v1_2 = v6_2.getParentFile();
            if (v1_2 != null) {
                v1_2.mkdirs();
            }
            v6_2.createNewFile();
        }
        android.graphics.Bitmap v5_1 = com.yunke.base.utils.q.a.c(p5);
        if (v5_1 == null) {
            return v0;
        } else {
            this.h(v5_1, v0);
            return v0;
        }
    }

    public final com.yunke.base.network.a g()
    {
        return ((com.yunke.base.network.a) this.a.getValue());
    }

    public final boolean h(android.graphics.Bitmap p2, String p3)
    {
        try {
            int v1_0 = new java.io.File;
            v1_0(p3);
        } catch (int v1_5) {
            v1_5.printStackTrace();
            return 0;
        }
        if (!v1_0.exists()) {
            java.io.FileOutputStream v3_4 = v1_0.getParentFile();
            if (v3_4 != null) {
                v3_4.mkdirs();
            }
            v1_0.createNewFile();
        }
        java.io.FileOutputStream v3_2 = new java.io.FileOutputStream(v1_0);
        try {
            p2.compress(android.graphics.Bitmap$CompressFormat.JPEG, 100, v3_2);
            v3_2.flush();
        } catch (int v1_3) {
            try {
                throw v1_3;
            } catch (Throwable v2_1) {
                kotlin.io.b.a(v3_2, v1_3);
                throw v2_1;
            }
        }
        kotlin.io.b.a(v3_2, 0);
        return 1;
    }

    public final Object i(android.content.Context p10, String p11, com.yunke.api.live.model.LivePlatform p12, String p13, String p14, kotlin.coroutines.c p15)
    {
        kotlin.l v9_1 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.api.live.errlog.ErrorLogUploadRepository$uploadError$2(this, p10, p12, p11, p13, p14, 0), p15);
        if (v9_1 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v9_1;
        }
    }

    public final Object j(String p10, com.yunke.api.live.model.LivePlatform p11, String p12, String p13, String p14, kotlin.coroutines.c p15)
    {
        kotlin.l v9_1 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.api.live.errlog.ErrorLogUploadRepository$uploadErrorWithUrl$2(this, p11, p10, p12, p13, p14, 0), p15);
        if (v9_1 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v9_1;
        }
    }
}
