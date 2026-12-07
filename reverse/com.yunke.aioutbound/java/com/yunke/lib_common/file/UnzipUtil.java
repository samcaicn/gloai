package com.yunke.lib_common.file;
public final class UnzipUtil {
    public static final com.yunke.lib_common.file.UnzipUtil INSTANCE;
    private static final String TAG;

    static UnzipUtil()
    {
        com.yunke.lib_common.file.UnzipUtil.INSTANCE = new com.yunke.lib_common.file.UnzipUtil();
        com.yunke.lib_common.file.UnzipUtil.TAG = "UnzipUtil";
        return;
    }

    private UnzipUtil()
    {
        return;
    }

    public static synthetic java.io.File compressFileToZip$default(com.yunke.lib_common.file.UnzipUtil p0, java.io.File p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.compressFileToZip(p1, p2);
    }

    private final void extractFile(java.util.zip.ZipInputStream p3, String p4)
    {
        this = new java.io.FileOutputStream;
        this(p4);
        Throwable v4_3 = new byte[4096];
        while(true) {
            int v0 = p3.read(v4_3);
            if (v0 == -1) {
                break;
            }
            this.write(v4_3, 0, v0);
        }
        kotlin.io.CloseableKt.closeFinally(this, 0);
        return;
    }

    public final java.io.File compressFileToZip(java.io.File p4, String p5)
    {
        p4.getClass();
        Throwable v3_0 = new java.io.File;
        java.io.FileInputStream v0_7 = p4.getParent();
        if (p5 == null) {
            p5 = kotlin.io.FilesKt.getNameWithoutExtension(p4);
        }
        v3_0(v0_7, a65.a(p5, ".zip"));
        java.util.zip.ZipOutputStream v5_1 = v3_0.getAbsolutePath();
        java.io.FileInputStream v0_1 = new StringBuilder("zipFile=");
        v0_1.append(v5_1);
        com.yunke.lib_common.util.LogUtil.w("FeedbackViewModel", v0_1.toString());
        java.util.zip.ZipOutputStream v5_4 = new java.util.zip.ZipOutputStream(new java.io.FileOutputStream(v3_0));
        try {
            java.io.FileInputStream v0_6 = new java.io.FileInputStream(p4);
        } catch (Throwable v3_2) {
            try {
                throw v3_2;
            } catch (Throwable v4_6) {
                kotlin.io.CloseableKt.closeFinally(v5_4, v3_2);
                throw v4_6;
            }
        }
        v5_4.putNextEntry(new java.util.zip.ZipEntry(p4.getName()));
        Throwable v4_3 = new byte[1024];
        while(true) {
            int v1_3 = v0_6.read(v4_3);
            if (v1_3 < 0) {
                break;
            }
            v5_4.write(v4_3, 0, v1_3);
        }
        v5_4.closeEntry();
        kotlin.io.CloseableKt.closeFinally(v0_6, 0);
        kotlin.io.CloseableKt.closeFinally(v5_4, 0);
        return v3_0;
    }

    public final void unzip(android.content.Context p3, android.net.Uri p4, String p5)
    {
        p3.getClass();
        p4.getClass();
        p5.getClass();
        java.io.FileOutputStream v2_6 = new java.io.File;
        v2_6(p5);
        if (!v2_6.exists()) {
            v2_6.mkdirs();
        }
        try {
            String v3_2 = new java.util.zip.ZipInputStream(p3.getContentResolver().openInputStream(p4));
            java.io.FileOutputStream v2_2 = v3_2.getNextEntry();
        } catch (java.io.FileOutputStream v2_9) {
            java.io.FileOutputStream v2_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_9));
            java.io.FileOutputStream v2_11 = kotlin.Result.exceptionOrNull-impl(v2_4);
            if (v2_11 != null) {
                String v3_4 = new StringBuilder("解压报错 ");
                v3_4.append(v2_11);
                com.yunke.lib_common.util.LogUtil.i("ScriptViewModel", v3_4.toString());
            }
            return;
        }
        while (v2_2 != null) {
            int v0_1 = new java.io.File(p5, v2_2.getName());
            if (!v2_2.isDirectory()) {
                java.io.FileOutputStream v2_7 = v0_1.getParentFile();
                if ((v2_7 != null) && (!v2_7.exists())) {
                    v2_7.mkdirs();
                }
                java.io.FileOutputStream v2_8 = new java.io.FileOutputStream;
                v2_8(v0_1);
                byte[] v4_4 = new byte[1024];
                while(true) {
                    int v0_2 = v3_2.read(v4_4);
                    if (v0_2 <= 0) {
                        break;
                    }
                    v2_8.write(v4_4, 0, v0_2);
                }
                v2_8.close();
            } else {
                v0_1.mkdirs();
            }
            v3_2.closeEntry();
            v2_2 = v3_2.getNextEntry();
        }
        v3_2.close();
        v2_4 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
    }

    public final void unzip(String p4, String p5)
    {
        p4.getClass();
        p5.getClass();
        java.util.zip.ZipEntry v3_2 = new java.io.File;
        v3_2(p5);
        if (!v3_2.exists()) {
            v3_2.mkdirs();
        }
        java.util.zip.ZipEntry v3_9 = new java.io.File;
        v3_9(p4);
        if (!v3_9.exists()) {
            pl0.g(ee.h("Zip file does not exist: ", p4));
            return;
        } else {
            java.util.zip.ZipInputStream v4_2 = new java.util.zip.ZipInputStream(new java.io.FileInputStream(v3_9));
            java.util.zip.ZipEntry v3_3 = v4_2.getNextEntry();
            while (v3_3 != null) {
                String v1 = v3_3.getName();
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append(p5);
                v2_1.append(java.io.File.separator);
                v2_1.append(v1);
                String v0_4 = v2_1.toString();
                if (v3_3.isDirectory()) {
                    java.util.zip.ZipEntry v3_6 = new java.io.File;
                    v3_6(v0_4);
                    v3_6.mkdirs();
                } else {
                    com.yunke.lib_common.file.UnzipUtil.INSTANCE.extractFile(v4_2, v0_4);
                }
                v4_2.closeEntry();
                v3_3 = v4_2.getNextEntry();
            }
            kotlin.io.CloseableKt.closeFinally(v4_2, 0);
            return;
        }
    }
}
