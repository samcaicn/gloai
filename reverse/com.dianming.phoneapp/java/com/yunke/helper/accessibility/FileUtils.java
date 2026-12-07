package com.yunke.helper.accessibility;
public final class FileUtils {
    public static final com.yunke.helper.accessibility.FileUtils a;
    public static final int b;

    static FileUtils()
    {
        com.yunke.helper.accessibility.FileUtils.a = new com.yunke.helper.accessibility.FileUtils();
        return;
    }

    private FileUtils()
    {
        return;
    }

    private final boolean b(String p7)
    {
        java.io.File v0_0 = java.io.File.separator;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "separator");
        if (!kotlin.text.StringsKt.endsWith$default(p7, v0_0, 0, 2, 0)) {
            int v1_1 = new StringBuilder();
            v1_1.append(p7);
            v1_1.append(v0_0);
            p7 = v1_1.toString();
        }
        java.io.File v0_2 = new java.io.File(p7);
        if ((v0_2.exists()) && (v0_2.isDirectory())) {
            boolean v7_3 = v0_2.listFiles();
            int v1_2 = v7_3.length;
            boolean v2_0 = 1;
            int v4 = 0;
            while (v4 < v1_2) {
                if (!v7_3[v4].isFile()) {
                    boolean v2_4 = v7_3[v4].getAbsolutePath();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "files[i].absolutePath");
                    v2_0 = this.b(v2_4);
                    if (!v2_0) {
                        break;
                    }
                } else {
                    v2_0 = this.c(v7_3[v4].getAbsolutePath());
                    if (!v2_0) {
                        break;
                    }
                }
                v4++;
            }
            if (v2_0) {
                return v0_2.delete();
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean c(String p2)
    {
        java.io.File v0_1 = new java.io.File(p2);
        if ((!v0_1.isFile()) || (!v0_1.exists())) {
            return 0;
        } else {
            return v0_1.delete();
        }
    }

    public final String a(String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "fileName");
        try {
            StringBuilder v0_6 = com.yunke.helper.UiApp.mContext.getAssets().open(p8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "mContext.assets.open(fileName)");
            java.io.FileOutputStream v1_1 = new java.io.FileOutputStream(new java.io.File(p7, p8));
            byte[] v2_3 = new byte[1024];
            kotlin.jvm.internal.Ref$IntRef v3_1 = new kotlin.jvm.internal.Ref$IntRef();
        } catch (Exception) {
            return "";
        }
        while(true) {
            int v4 = v0_6.read(v2_3);
            v3_1.element = v4;
            if (v4 == -1) {
                break;
            }
            v1_1.write(v2_3, 0, v4);
        }
        v1_1.flush();
        v0_6.close();
        v1_1.close();
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append(p7);
        v0_3.append("/");
        v0_3.append(p8);
        return v0_3.toString();
    }

    public final boolean d(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "filePath");
        boolean v0_2 = new java.io.File(p3);
        if (v0_2.exists()) {
            if (!v0_2.isFile()) {
                return this.b(p3);
            } else {
                return this.c(p3);
            }
        } else {
            return 0;
        }
    }

    public final java.util.Map e(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "path");
        java.util.HashMap v0_4 = new java.io.File(p7);
        if (v0_4.exists()) {
            java.io.File[] v7_2 = v0_4.listFiles();
            if (v7_2 != null) {
                java.util.HashMap v0_2 = new java.util.HashMap();
                int v1_0 = v7_2.length;
                int v2 = 0;
                while (v2 < v1_0) {
                    String v3_1 = v7_2[v2].getName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "files[i].name");
                    String v4_2 = v7_2[v2].getAbsolutePath();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "files[i].absolutePath");
                    v0_2.put(v3_1, v4_2);
                    v2++;
                }
                return v0_2;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
