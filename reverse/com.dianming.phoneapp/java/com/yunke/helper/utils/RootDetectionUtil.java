package com.yunke.helper.utils;
public final class RootDetectionUtil {
    public static final com.yunke.helper.utils.RootDetectionUtil a = None;
    private static final String[] b = None;
    private static final String c = "magisk";
    public static final int d;

    static RootDetectionUtil()
    {
        com.yunke.helper.utils.RootDetectionUtil.a = new com.yunke.helper.utils.RootDetectionUtil();
        String v3 = "/system/app/Superuser.apk";
        String v5 = "/system/app/Superuser";
        com.yunke.helper.utils.RootDetectionUtil.b = new String[] {"/system/xbin/su", "/su/bin"});
        com.yunke.helper.utils.RootDetectionUtil.d = 8;
        return;
    }

    private RootDetectionUtil()
    {
        return;
    }

    private final boolean a(String p2)
    {
        try {
            return new java.io.File(p2).exists();
        } catch (Exception) {
            return 0;
        }
    }

    public final boolean b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "path");
        return this.a(p2);
    }

    public final java.util.List c(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        try {
            java.util.ArrayList v8_6 = p8.getPackageManager().getInstalledPackages(0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "packageManager.getInstalledPackages(0)");
            java.util.Iterator v1_0 = new java.util.ArrayList();
            java.util.ArrayList v8_1 = v8_6.iterator();
        } catch (Exception) {
            return kotlin.collections.CollectionsKt.emptyList();
        }
        while (v8_1.hasNext()) {
            Object v2_5 = ((android.content.pm.PackageInfo) v8_1.next()).packageName;
            if (v2_5 != null) {
                v1_0.add(v2_5);
            }
        }
        java.util.ArrayList v8_3 = new java.util.ArrayList();
        java.util.Iterator v1_1 = v1_0.iterator();
        while (v1_1.hasNext()) {
            Object v2_2 = v1_1.next();
            boolean v3_2 = ((String) v2_2).toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (kotlin.text.StringsKt.contains$default(v3_2, "magisk", 0, 2, 0)) {
                v8_3.add(v2_2);
            }
        }
        return v8_3;
    }

    public final com.yunke.helper.utils.RootDetectionUtil$RootDetectionInfo d()
    {
        java.util.List v2 = this.f();
        return new com.yunke.helper.utils.RootDetectionUtil$RootDetectionInfo((v2.isEmpty() ^ 1), v2, kotlin.collections.ArraysKt.toList(com.yunke.helper.utils.RootDetectionUtil.b), 0, kotlin.collections.CollectionsKt.emptyList());
    }

    public final com.yunke.helper.utils.RootDetectionUtil$RootDetectionInfo e(android.content.Context p8)
    {
        int v2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        java.util.List v3 = this.f();
        java.util.List v6 = this.c(p8);
        if ((v3.isEmpty()) && (v6.isEmpty())) {
            v2 = 0;
        } else {
            v2 = 1;
        }
        return new com.yunke.helper.utils.RootDetectionUtil$RootDetectionInfo(v2, v3, kotlin.collections.ArraysKt.toList(com.yunke.helper.utils.RootDetectionUtil.b), (v6.isEmpty() ^ 1), v6);
    }

    public final java.util.List f()
    {
        String[] v0 = com.yunke.helper.utils.RootDetectionUtil.b;
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        int v2 = v0.length;
        int v3 = 0;
        while (v3 < v2) {
            String v4 = v0[v3];
            if (com.yunke.helper.utils.RootDetectionUtil.a.a(v4)) {
                v1_1.add(v4);
            }
            v3++;
        }
        return v1_1;
    }

    public final String g(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        try {
            return ((String) kotlin.collections.CollectionsKt.firstOrNull(this.c(p2)));
        } catch (Exception) {
            return 0;
        }
    }

    public final boolean h(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        try {
            return (this.c(p2).isEmpty() ^ 1);
        } catch (Exception) {
            return 0;
        }
    }

    public final boolean i()
    {
        int v0_0 = com.yunke.helper.utils.RootDetectionUtil.b;
        int v3 = 0;
        while (v3 < v0_0.length) {
            if (!com.yunke.helper.utils.RootDetectionUtil.a.a(v0_0[v3])) {
                v3++;
            } else {
                return 1;
            }
        }
        return 0;
    }

    public final boolean j()
    {
        try {
            String[] v1 = com.yunke.helper.utils.RootDetectionUtil.b;
            int v3 = 0;
        } catch (Exception) {
            return 0;
        }
        while (v3 < v1.length) {
            if (!new java.io.File(v1[v3]).exists()) {
                v3++;
            } else {
                return 1;
            }
        }
        return 0;
    }
}
