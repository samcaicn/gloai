package com.yunke.helper.service;
public final class PushYunkeLogService extends android.app.IntentService {
    public static final int b = 8;
    private final java.util.List a;

    static PushYunkeLogService()
    {
        return;
    }

    public PushYunkeLogService()
    {
        super(com.yunke.helper.service.PushYunkeLogService.getName());
        super.a = new java.util.ArrayList();
        return;
    }

    public static final synthetic void a(com.yunke.helper.service.PushYunkeLogService p0, String p1)
    {
        p0.d(p1);
        return;
    }

    private final boolean b()
    {
        int v0_6 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        java.io.File v1_4 = java.io.File.separator;
        String v2_0 = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append(v0_6);
        v3_1.append(v1_4);
        v3_1.append("Android");
        v3_1.append(v1_4);
        v3_1.append("yunke");
        v3_1.append(v1_4);
        v3_1.append("com.yunke.info");
        v3_1.append(v1_4);
        v3_1.append("yunke-wxz-");
        v3_1.append(v2_0);
        v3_1.append("-log.zip");
        int v0_7 = v3_1.toString();
        if (new java.io.File(v0_7).exists()) {
            this.d(v0_7);
        }
        if (!this.a.isEmpty()) {
            this.j(this.a, v0_7);
            java.io.File v1_8 = new java.io.File(v0_7);
            if (v1_8.exists()) {
                this.g(v1_8);
                return 1;
            }
        }
        return 0;
    }

    private final void c()
    {
        try {
            String v0_7 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
            int v1_3 = java.io.File.separator;
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append(v0_7);
            v2_3.append(v1_3);
            v2_3.append("Android");
            v2_3.append(v1_3);
            v2_3.append("yunke");
            v2_3.append(v1_3);
            v2_3.append("com.yunke.info");
            v2_3.append(v1_3);
            v2_3.append("yunke_helper_execute");
            v2_3.append(v1_3);
            int v1_1 = new java.io.File(v2_3.toString());
        } catch (String v0_8) {
            String v0_9 = v0_8.getMessage();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("---------文件删除异常=");
            v2_1.append(v0_9);
            com.yunke.util.LogUtils.a.c(v2_1.toString());
            return;
        }
        if ((!v1_1.exists()) || (!v1_1.isDirectory())) {
            return;
        } else {
            com.yunke.common.utils.m.a(v1_1);
            com.yunke.common.utils.b0.q("key_clear_execute_file", 1);
            return;
        }
    }

    private final void d(String p2)
    {
        java.io.File v0_1 = new java.io.File(p2);
        if (v0_1.isFile()) {
            v0_1.delete();
        }
        return;
    }

    private final java.util.List e(String p6)
    {
        java.util.Iterator v0_1 = new java.io.File(p6);
        if ((v0_1.exists()) && (v0_1.isDirectory())) {
            java.util.List v6_2;
            java.util.List v6_1 = v0_1.listFiles();
            if (v6_1 == null) {
                v6_2 = 0;
            } else {
                v6_2 = kotlin.collections.ArraysKt.toMutableList(v6_1);
            }
            if ((v6_2 != null) && (!v6_2.isEmpty())) {
                if (v6_2.size() > 1) {
                    kotlin.collections.CollectionsKt.sortWith(v6_2, new com.yunke.helper.service.PushYunkeLogService$getFileList$$inlined$sortByDescending$1());
                }
                if (v6_2.size() > 10) {
                    v6_2 = v6_2.subList(0, 10);
                }
                java.util.Iterator v0_8 = v6_2.iterator();
                while (v0_8.hasNext()) {
                    String v1_6 = ((java.io.File) v0_8.next()).getName();
                    StringBuilder v3_1 = new StringBuilder();
                    v3_1.append("---------云客log 文件路径=");
                    v3_1.append(v1_6);
                    com.yunke.util.LogUtils.a.c(v3_1.toString());
                }
                return v6_2;
            }
        }
        return 0;
    }

    private final void f()
    {
        java.util.List v0_1 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        java.util.List v1_0 = java.io.File.separator;
        java.util.List v2_3 = new StringBuilder();
        v2_3.append(v0_1);
        v2_3.append(v1_0);
        v2_3.append("Android");
        v2_3.append(v1_0);
        v2_3.append("yunke");
        v2_3.append(v1_0);
        v2_3.append("com.yunke.info");
        v2_3.append(v1_0);
        v2_3.append("yunke-gkzs");
        v2_3.append(v1_0);
        v2_3.append("yunke-gkzs-crash");
        v2_3.append(v1_0);
        java.util.List v2_0 = v2_3.toString();
        String v6_2 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append(v6_2);
        v7_1.append(v1_0);
        v7_1.append("Android");
        v7_1.append(v1_0);
        v7_1.append("yunke");
        v7_1.append(v1_0);
        v7_1.append("com.yunke.info");
        v7_1.append(v1_0);
        v7_1.append("yunke-gkzs");
        v7_1.append(v1_0);
        v7_1.append("yunke-gkzs-exec");
        v7_1.append(v1_0);
        java.util.List v0_3 = v7_1.toString();
        java.util.List v1_1 = this.e(v2_0);
        if (v1_1 != null) {
            this.a.addAll(v1_1);
        }
        java.util.List v0_4 = this.e(v0_3);
        if (v0_4 != null) {
            this.a.addAll(v0_4);
        }
        return;
    }

    private final void g(java.io.File p10)
    {
        com.yunke.helper.service.PushYunkeLogService$pushLogFile$1 v1_18;
        retrofit2.Call v0_0 = com.yunke.common.utils.b0.a();
        if (!android.text.TextUtils.isEmpty(v0_0.getUserId())) {
            v1_18 = v0_0.getUserId();
        } else {
            v1_18 = "sys";
        }
        String v2_3;
        if (!android.text.TextUtils.isEmpty(v0_0.getName())) {
            v2_3 = v0_0.getName();
        } else {
            v2_3 = "wxz";
        }
        retrofit2.Call v0_4;
        if (!android.text.TextUtils.isEmpty(v0_0.getName())) {
            v0_4 = v0_0.getCompanyCode();
        } else {
            v0_4 = "yunkecn";
        }
        java.util.LinkedHashMap v3_3 = new java.util.LinkedHashMap();
        okhttp3.RequestBody v4_1 = okhttp3.RequestBody.Companion;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_18, "userId");
        okhttp3.MediaType$Companion v6 = okhttp3.MediaType.Companion;
        v3_3.put("userId", v4_1.create(v1_18, v6.parse("multipart/form-data")));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "userName");
        v3_3.put("userName", v4_1.create(v2_3, v6.parse("multipart/form-data")));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "companyCode");
        v3_3.put("companyCode", v4_1.create(v0_4, v6.parse("multipart/form-data")));
        retrofit2.Call v0_8 = this.getPackageManager().getPackageInfo(this.getPackageName(), 0).versionName;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "packageManager.getPackag…ckageName, 0).versionName");
        v3_3.put("version", v4_1.create(v0_8, v6.parse("multipart/form-data")));
        retrofit2.Call v0_10 = com.yunke.helper.util.g.D(this);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "getWechatVersionName(this@PushYunkeLogService)");
        v3_3.put("wxVersion", v4_1.create(v0_10, v6.parse("multipart/form-data")));
        retrofit2.Call v0_12 = com.blankj.utilcode.util.d0.m();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "getSDKVersionName()");
        v3_3.put("systemVersion", v4_1.create(v0_12, v6.parse("multipart/form-data")));
        retrofit2.Call v0_14 = com.blankj.utilcode.util.d0.j();
        com.yunke.helper.service.PushYunkeLogService$pushLogFile$1 v1_22 = com.blankj.utilcode.util.d0.k();
        String v2_8 = new StringBuilder();
        v2_8.append(v0_14);
        v2_8.append("-");
        v2_8.append(v1_22);
        v3_3.put("phoneVersion", v4_1.create(v2_8.toString(), v6.parse("multipart/form-data")));
        com.yunke.common.net.d.witchNewWxz().L2(v3_3, okhttp3.MultipartBody$Part.Companion.createFormData("file", p10.getName(), v4_1.create(p10, v6.parse("*/*")))).enqueue(new com.yunke.helper.service.PushYunkeLogService$pushLogFile$1(this, p10));
        return;
    }

    private final void h()
    {
        java.util.List v0_1 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        java.util.List v1_0 = java.io.File.separator;
        java.util.List v2_3 = new StringBuilder();
        v2_3.append(v0_1);
        v2_3.append(v1_0);
        v2_3.append("Android");
        v2_3.append(v1_0);
        v2_3.append("yunke");
        v2_3.append(v1_0);
        v2_3.append("com.yunke.info");
        v2_3.append(v1_0);
        v2_3.append("yunke-wjc");
        v2_3.append(v1_0);
        v2_3.append("yunke-wjc-crash");
        v2_3.append(v1_0);
        java.util.List v2_0 = v2_3.toString();
        String v6_2 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append(v6_2);
        v7_1.append(v1_0);
        v7_1.append("Android");
        v7_1.append(v1_0);
        v7_1.append("yunke");
        v7_1.append(v1_0);
        v7_1.append("com.yunke.info");
        v7_1.append(v1_0);
        v7_1.append("yunke-wjc");
        v7_1.append(v1_0);
        v7_1.append("yunke-wjc-exec");
        v7_1.append(v1_0);
        java.util.List v0_3 = v7_1.toString();
        java.util.List v1_1 = this.e(v2_0);
        if (v1_1 != null) {
            this.a.addAll(v1_1);
        }
        java.util.List v0_4 = this.e(v0_3);
        if (v0_4 != null) {
            this.a.addAll(v0_4);
        }
        return;
    }

    private final void i()
    {
        java.util.List v0_1 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        java.util.List v1_0 = java.io.File.separator;
        java.util.List v2_3 = new StringBuilder();
        v2_3.append(v0_1);
        v2_3.append(v1_0);
        v2_3.append("Android");
        v2_3.append(v1_0);
        v2_3.append("yunke");
        v2_3.append(v1_0);
        v2_3.append("com.yunke.info");
        v2_3.append(v1_0);
        v2_3.append("yunke_helper_crash");
        v2_3.append(v1_0);
        java.util.List v2_0 = v2_3.toString();
        String v5_2 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append(v5_2);
        v6_1.append(v1_0);
        v6_1.append("Android");
        v6_1.append(v1_0);
        v6_1.append("yunke");
        v6_1.append(v1_0);
        v6_1.append("com.yunke.info");
        v6_1.append(v1_0);
        v6_1.append("yunke_helper_execute");
        v6_1.append(v1_0);
        java.util.List v0_3 = v6_1.toString();
        java.util.List v1_1 = this.e(v2_0);
        if (v1_1 != null) {
            this.a.addAll(v1_1);
        }
        java.util.List v0_4 = this.e(v0_3);
        if (v0_4 != null) {
            this.a.addAll(v0_4);
        }
        return;
    }

    private final void j(java.util.List p7, String p8)
    {
        StringBuilder v1_8 = com.yunke.common.utils.e.N(new java.util.Date().getTime(), "yyyy-MM-dd HH:mm:ss.sss");
        String v2_7 = new StringBuilder();
        v2_7.append("---------云客log 文件压缩开始=");
        v2_7.append(v1_8);
        com.yunke.util.LogUtils.a.c(v2_7.toString());
        int v8_1 = 0;
        try {
            StringBuilder v1_6 = new java.util.zip.ZipOutputStream(new java.io.FileOutputStream(new java.io.File(p8)));
        } catch (com.yunke.util.LogUtils v7_1) {
            com.yunke.util.LogUtils v7_5 = v7_1.getMessage();
            StringBuilder v1_10 = new StringBuilder();
            v1_10.append("---------云客log 文件压缩异常=");
            v1_10.append(v7_5);
            com.yunke.util.LogUtils.a.c(v1_10.toString());
            if (v8_1 == 0) {
                return;
            } else {
                v8_1.close();
                return;
            }
        } catch (com.yunke.util.LogUtils v7_4) {
            try {
                if (v8_1 != 0) {
                    v8_1.close();
                }
            } catch (java.io.IOException) {
            }
            throw v7_4;
        } catch (java.io.IOException) {
            return;
        }
        com.yunke.util.LogUtils v7_2 = p7.iterator();
        while (v7_2.hasNext()) {
            int v8_9 = ((java.io.File) v7_2.next());
            StringBuilder v0_6 = new byte[1024];
            v1_6.putNextEntry(new java.util.zip.ZipEntry(v8_9.getName()));
            String v2_4 = new java.io.FileInputStream(v8_9);
            while(true) {
                int v8_10 = v2_4.read(v0_6);
                if (v8_10 == -1) {
                    break;
                }
                v1_6.write(v0_6, 0, v8_10);
            }
            v1_6.closeEntry();
            v2_4.close();
        }
        int v8_5 = com.yunke.common.utils.e.N(new java.util.Date().getTime(), "yyyy-MM-dd HH:mm:ss.sss");
        StringBuilder v0_4 = new StringBuilder();
        v0_4.append("---------云客log 文件压缩完成=");
        v0_4.append(v8_5);
        v0_4.append(" ");
        com.yunke.util.LogUtils.a.c(v0_4.toString());
        v1_6.close();
        return;
    }

    protected void onHandleIntent(android.content.Intent p2)
    {
        if (p2) {
            boolean v2_4 = p2.getStringExtra("logType");
            if (v2_4) {
                switch (v2_4.hashCode()) {
                    case 49:
                        if (v2_4.equals("1")) {
                            this.i();
                            this.f();
                            this.h();
                            this.b();
                        }
                        break;
                    case 50:
                        if (v2_4.equals("2")) {
                            this.i();
                            this.b();
                            return;
                        }
                    case 51:
                        if (v2_4.equals("3")) {
                            this.f();
                            this.b();
                            return;
                        }
                    case 52:
                        if (v2_4.equals("4")) {
                            this.h();
                            this.b();
                            return;
                        }
                    case 53:
                        if (v2_4.equals("5")) {
                            this.c();
                            return;
                        }
                    default:
                }
            }
        }
        return;
    }
}
