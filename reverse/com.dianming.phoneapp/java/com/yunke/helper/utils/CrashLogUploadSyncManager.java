package com.yunke.helper.utils;
public final class CrashLogUploadSyncManager {
    public static final com.yunke.helper.utils.CrashLogUploadSyncManager a = None;
    private static final String b = "6";
    private static final String c;
    private static final String d;
    private static final String e;
    public static final int f;

    static CrashLogUploadSyncManager()
    {
        com.yunke.helper.utils.CrashLogUploadSyncManager.a = new com.yunke.helper.utils.CrashLogUploadSyncManager();
        String v0_4 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        String v1 = java.io.File.separator;
        String v2_8 = new StringBuilder();
        v2_8.append(v0_4);
        v2_8.append(v1);
        v2_8.append("Android");
        v2_8.append(v1);
        v2_8.append("yunke");
        v2_8.append(v1);
        v2_8.append("com.yunke.info");
        v2_8.append(v1);
        v2_8.append("yunke_helper_crash");
        v2_8.append(v1);
        com.yunke.helper.utils.CrashLogUploadSyncManager.c = v2_8.toString();
        String v2_2 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        StringBuilder v5_2 = new StringBuilder();
        v5_2.append(v2_2);
        v5_2.append(v1);
        v5_2.append("Android");
        v5_2.append(v1);
        v5_2.append("yunke");
        v5_2.append(v1);
        v5_2.append("com.yunke.info");
        v5_2.append(v1);
        v5_2.append("yunke_helper_execute");
        v5_2.append(v1);
        com.yunke.helper.utils.CrashLogUploadSyncManager.d = v5_2.toString();
        String v2_6 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        StringBuilder v5_4 = new StringBuilder();
        v5_4.append(v2_6);
        v5_4.append(v1);
        v5_4.append("Android");
        v5_4.append(v1);
        v5_4.append("yunke");
        v5_4.append(v1);
        v5_4.append("com.yunke.info");
        v5_4.append(v1);
        com.yunke.helper.utils.CrashLogUploadSyncManager.e = v5_4.toString();
        return;
    }

    private CrashLogUploadSyncManager()
    {
        return;
    }

    public static final synthetic String a()
    {
        return com.yunke.helper.utils.CrashLogUploadSyncManager.c;
    }

    public static final synthetic String b()
    {
        return com.yunke.helper.utils.CrashLogUploadSyncManager.d;
    }

    public static final synthetic String c()
    {
        return com.yunke.helper.utils.CrashLogUploadSyncManager.e;
    }

    public static final synthetic void d(com.yunke.helper.utils.CrashLogUploadSyncManager p0, android.content.Context p1, String p2, java.io.File p3, int p4, int p5)
    {
        p0.h(p1, p2, p3, p4, p5);
        return;
    }

    private final void h(android.content.Context p9, String p10, java.io.File p11, int p12, int p13)
    {
        String v1_3;
        com.yunke.util.j.c("CrashLogUploadSyncManager", "----pushLogFile---");
        okhttp3.MultipartBody$Part v0_11 = com.yunke.login.l0.C();
        if (!android.text.TextUtils.isEmpty(v0_11.getUserId())) {
            v1_3 = v0_11.getUserId();
        } else {
            v1_3 = "sys";
        }
        okhttp3.RequestBody v2_7;
        if (!android.text.TextUtils.isEmpty(v0_11.getName())) {
            v2_7 = v0_11.getName();
        } else {
            v2_7 = "wxz";
        }
        okhttp3.MultipartBody$Part v0_10;
        if (!android.text.TextUtils.isEmpty(v0_11.getName())) {
            v0_10 = v0_11.getCompanyCode();
        } else {
            v0_10 = "yunkecn";
        }
        String v3_4 = new StringBuilder();
        v3_4.append("自动上传日志--崩溃次数");
        v3_4.append(p12);
        v3_4.append("--脚本异常次数");
        v3_4.append(p13);
        retrofit2.Call v12_7 = v3_4.toString();
        com.yunke.helper.utils.CrashLogUploadSyncManager$pushLogFile$1 v13_4 = new java.util.LinkedHashMap();
        String v3_5 = okhttp3.RequestBody.Companion;
        okhttp3.MediaType$Companion v4_1 = okhttp3.MediaType.Companion;
        v13_4.put("type", v3_5.create("6", v4_1.parse("multipart/form-data")));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "userId");
        v13_4.put("userId", v3_5.create(v1_3, v4_1.parse("multipart/form-data")));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "userName");
        v13_4.put("userName", v3_5.create(v2_7, v4_1.parse("multipart/form-data")));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "companyCode");
        v13_4.put("companyCode", v3_5.create(v0_10, v4_1.parse("multipart/form-data")));
        okhttp3.MultipartBody$Part v0_13 = com.blankj.utilcode.util.h.G();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "getAppVersionName()");
        v13_4.put("version", v3_5.create(v0_13, v4_1.parse("multipart/form-data")));
        okhttp3.MultipartBody$Part v0_15 = com.yunke.helper.util.g.D(p9);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "getWechatVersionName(context)");
        v13_4.put("wxVersion", v3_5.create(v0_15, v4_1.parse("multipart/form-data")));
        okhttp3.MultipartBody$Part v0_17 = com.blankj.utilcode.util.d0.m();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_17, "getSDKVersionName()");
        v13_4.put("systemVersion", v3_5.create(v0_17, v4_1.parse("multipart/form-data")));
        okhttp3.MultipartBody$Part v0_1 = com.blankj.utilcode.util.d0.j();
        String v1_2 = com.blankj.utilcode.util.d0.k();
        okhttp3.RequestBody v2_1 = new StringBuilder();
        v2_1.append(v0_1);
        v2_1.append("-");
        v2_1.append(v1_2);
        v13_4.put("phoneVersion", v3_5.create(v2_1.toString(), v4_1.parse("multipart/form-data")));
        v13_4.put("problemDesc", v3_5.create(v12_7, v4_1.parse("multipart/form-data")));
        ((com.yunke.common.net.r) com.yunke.helper.ui.SplashActivity.X().create(com.yunke.common.net.r)).l0(v13_4, okhttp3.MultipartBody$Part.Companion.createFormData("file", p11.getName(), v3_5.create(p11, v4_1.parse("*/*")))).enqueue(new com.yunke.helper.utils.CrashLogUploadSyncManager$pushLogFile$1(p11, p9, p10));
        return;
    }

    public final void e(android.content.Context p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        com.yunke.util.j.c("CrashLogUploadSyncManager", "---checkUpload---");
        if (com.hjq.permissions.g0.j(p9, new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}))) {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.utils.CrashLogUploadSyncManager$a(p9, 0), 3, 0);
            return;
        } else {
            com.yunke.util.j.c("CrashLogUploadSyncManager", "---checkUpload---当前没有权限，不去获取待上传任务");
            return;
        }
    }

    public final String f(String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "path");
        java.io.File v2_7 = new java.io.File(p8);
        if (com.blankj.utilcode.util.h0.c0(v2_7)) {
            StringBuilder v8_1 = com.blankj.utilcode.util.h0.m0(v2_7);
            if (v8_1 != null) {
                if (!v8_1.isEmpty()) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "it");
                    StringBuilder v8_2 = v8_1.iterator();
                    while (v8_2.hasNext()) {
                        java.io.File v2_3 = v8_2.next();
                        String v3_2 = ((java.io.File) v2_3).getName();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "i.name");
                        if (kotlin.text.StringsKt.contains$default(v3_2, p7, 0, 2, 0)) {
                        }
                        java.io.File v2_4 = ((java.io.File) v2_3);
                        if (v2_4 != null) {
                            String v7_1 = v2_4.getAbsolutePath();
                            StringBuilder v8_4 = new StringBuilder();
                            v8_4.append("---文件找到：");
                            v8_4.append(v7_1);
                            v8_4.append("--");
                            com.yunke.util.j.c("CrashLogUploadSyncManager", v8_4.toString());
                            return v2_4.getAbsolutePath();
                        }
                    }
                    v2_3 = 0;
                } else {
                }
            }
            com.yunke.util.j.c("CrashLogUploadSyncManager", "---没有指定日期的文件--");
            return 0;
        } else {
            String v7_7 = new StringBuilder();
            v7_7.append("---该目录不存在--");
            v7_7.append(p8);
            com.yunke.util.j.c("CrashLogUploadSyncManager", v7_7.toString());
            return 0;
        }
    }

    public final void g(android.content.Context p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        com.yunke.util.j.c("CrashLogUploadSyncManager", "---insertCrashRoom---");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.utils.CrashLogUploadSyncManager$b(p9, p10, 0), 3, 0);
        return;
    }

    public final void i(android.content.Context p9, String p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "key");
        com.yunke.util.j.c("CrashLogUploadSyncManager", "---updateCrashUpload---");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.utils.CrashLogUploadSyncManager$c(p9, p10, p11, 0), 3, 0);
        return;
    }
}
