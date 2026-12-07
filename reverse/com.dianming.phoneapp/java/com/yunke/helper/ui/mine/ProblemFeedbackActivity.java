package com.yunke.helper.ui.mine;
public final class ProblemFeedbackActivity extends androidx.appcompat.app.AppCompatActivity {
    public static final int i = 8;
    private com.yunke.helper.ui.databinding.ActivityProblemFeedbackBinding a;
    public String b;
    public com.lxj.xpopup.impl.LoadingPopupView c;
    private String d;
    private String e;
    private String f;
    private boolean g;
    private volatile boolean h;

    static ProblemFeedbackActivity()
    {
        return;
    }

    public ProblemFeedbackActivity()
    {
        this.d = "sys";
        this.e = "wxz";
        this.f = "yunkecn";
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.mine.ProblemFeedbackActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.mine.ProblemFeedbackActivity.Z(p0, p1);
        return;
    }

    public static final synthetic void K(com.yunke.helper.ui.mine.ProblemFeedbackActivity p0)
    {
        p0.R();
        return;
    }

    public static final synthetic void L(com.yunke.helper.ui.mine.ProblemFeedbackActivity p0, String p1)
    {
        p0.S(p1);
        return;
    }

    public static final synthetic boolean M(com.yunke.helper.ui.mine.ProblemFeedbackActivity p0)
    {
        return p0.g;
    }

    public static final synthetic java.io.File N(com.yunke.helper.ui.mine.ProblemFeedbackActivity p0)
    {
        return p0.a0();
    }

    public static final synthetic void O(com.yunke.helper.ui.mine.ProblemFeedbackActivity p0, java.io.File p1)
    {
        p0.b0(p1);
        return;
    }

    public static final synthetic void P(com.yunke.helper.ui.mine.ProblemFeedbackActivity p0, boolean p1)
    {
        p0.f0(p1);
        return;
    }

    private final String Q(java.io.File p3)
    {
        int v0_1;
        int v0_0 = p3.getParentFile();
        if (v0_0 == 0) {
            v0_1 = "log";
        } else {
            v0_1 = v0_0.getName();
            if (v0_1 == 0) {
            } else {
                if (kotlin.text.StringsKt.isBlank(v0_1)) {
                    v0_1 = 0;
                }
                if (v0_1 == 0) {
                }
            }
        }
        String v3_1 = p3.getName();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_1);
        v1_1.append("_");
        v1_1.append(v3_1);
        return v1_1.toString();
    }

    private final void R()
    {
        if (!this.h) {
            this.f0(1);
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.helper.ui.mine.ProblemFeedbackActivity$collectAndUploadLogsAsync$1(this, 0), 3, 0);
            return;
        } else {
            int v0_2 = new Object[0];
            com.blankj.utilcode.util.ToastUtils.W("正在处理，请稍候", v0_2);
            return;
        }
    }

    private final void S(String p2)
    {
        java.io.File v0_1 = new java.io.File(p2);
        if (v0_1.isFile()) {
            v0_1.delete();
        }
        return;
    }

    private final java.util.List T(String p6)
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
                    kotlin.collections.CollectionsKt.sortWith(v6_2, new com.yunke.helper.ui.mine.ProblemFeedbackActivity$getFileList$$inlined$sortByDescending$1());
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

    private final retrofit2.Retrofit V()
    {
        com.yunke.common.net.ApiDns v2_1 = java.util.concurrent.TimeUnit.SECONDS;
        retrofit2.Retrofit v0_3 = new retrofit2.Retrofit$Builder().baseUrl("http://crm.yunkecn.com/").addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).client(new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(10, v2_1).readTimeout(10, v2_1).writeTimeout(10, v2_1).addInterceptor(new com.yunke.common.net.h()).dns(new com.yunke.common.net.ApiDns()).build()).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "Builder()\n            .b…   )\n            .build()");
        return v0_3;
    }

    private final com.yunke.common.net.entity.APPUser W()
    {
        com.yunke.common.net.entity.APPUser v0_4 = com.tencent.mmkv.MMKV.mmkvWithID("saveDates", 2).getString("appUser", 0);
        if (android.text.TextUtils.isEmpty(v0_4)) {
            return 0;
        } else {
            return ((com.yunke.common.net.entity.APPUser) com.blankj.utilcode.util.k0.h(v0_4, com.yunke.common.net.entity.APPUser));
        }
    }

    private static final void Z(com.yunke.helper.ui.mine.ProblemFeedbackActivity p5, android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        Object[] v6_5 = p5.a;
        String v0_0 = 0;
        if (v6_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_5 = 0;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual("Tkq_s987%im-Woqpsk&T&9jp", v6_5.etContent.getText().toString())) {
            Object[] v6_4 = p5.a;
            if (v6_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_4 = 0;
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual("Tkq_s987%im-Woqosj&&&a&9087w", v6_4.etContent.getText().toString())) {
                Object[] v6_10 = p5.a;
                if (v6_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_10 = 0;
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual("Tkq_s987%im-add_friend_time_qwqewsdjfasjfijasidjfs", v6_10.etContent.getText().toString())) {
                    com.hjq.permissions.g0.a0(p5).r(new String[][] {com.hjq.permissions.g$a.a})).s(new com.yunke.helper.ui.mine.ProblemFeedbackActivity$onCreate$2$1(p5));
                    return;
                } else {
                    Object[] v6_17 = p5.a;
                    if (v6_17 != null) {
                        v0_0 = v6_17;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    void v5_1 = p5.c0("KEY_AUTO_ADD_FRIEND_TIME_SIGNAL", v0_0.etContent.getText().toString());
                    Object[] v6_21 = new Object[0];
                    com.blankj.utilcode.util.ToastUtils.S("反馈成功", v6_21);
                    v5_1.finish();
                    return;
                }
            } else {
                Object[] v6_22 = p5.a;
                if (v6_22 != null) {
                    v0_0 = v6_22;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                void v5_2 = p5.c0("KEY_SECRET_YH_SIGNAL", v0_0.etContent.getText().toString());
                Object[] v6_27 = new Object[0];
                com.blankj.utilcode.util.ToastUtils.S("反馈成功", v6_27);
                v5_2.finish();
                return;
            }
        } else {
            Object[] v6_28 = p5.a;
            if (v6_28 != null) {
                v0_0 = v6_28;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            void v5_3 = p5.c0("key_secret_signal", v0_0.etContent.getText().toString());
            Object[] v6_32 = new Object[0];
            com.blankj.utilcode.util.ToastUtils.S("反馈成功", v6_32);
            v5_3.finish();
            return;
        }
    }

    private final java.io.File a0()
    {
        boolean v0_1 = new java.util.ArrayList();
        this.g0(v0_1);
        if (new java.io.File(this.X()).exists()) {
            this.S(this.X());
        }
        if (!v0_1.isEmpty()) {
            boolean v0_2 = this.h0(v0_1, this.X());
            java.io.File v1_4 = new java.io.File(this.X());
            if ((v0_2) && (v1_4.exists())) {
                return v1_4;
            }
        }
        return 0;
    }

    private final void b0(java.io.File p8)
    {
        com.yunke.helper.ui.mine.ProblemFeedbackActivity$pushLogFile$1 v0_1 = new java.util.LinkedHashMap();
        String v1_1 = okhttp3.RequestBody.Companion;
        okhttp3.MediaType v3_1 = okhttp3.MediaType.Companion;
        v0_1.put("userId", v1_1.create(this.d, v3_1.parse("multipart/form-data")));
        v0_1.put("userName", v1_1.create(this.e, v3_1.parse("multipart/form-data")));
        v0_1.put("companyCode", v1_1.create(this.f, v3_1.parse("multipart/form-data")));
        com.yunke.common.net.r v2_4 = com.blankj.utilcode.util.h.G();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "getAppVersionName()");
        v0_1.put("version", v1_1.create(v2_4, v3_1.parse("multipart/form-data")));
        com.yunke.common.net.r v2_7 = com.yunke.helper.util.g.D(this);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "getWechatVersionName(this@ProblemFeedbackActivity)");
        v0_1.put("wxVersion", v1_1.create(v2_7, v3_1.parse("multipart/form-data")));
        com.yunke.common.net.r v2_9 = com.blankj.utilcode.util.d0.m();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_9, "getSDKVersionName()");
        v0_1.put("systemVersion", v1_1.create(v2_9, v3_1.parse("multipart/form-data")));
        com.yunke.common.net.r v2_11 = com.blankj.utilcode.util.d0.j();
        String v5_14 = com.blankj.utilcode.util.d0.k();
        String v6_1 = new StringBuilder();
        v6_1.append(v2_11);
        v6_1.append("-");
        v6_1.append(v5_14);
        v0_1.put("phoneVersion", v1_1.create(v6_1.toString(), v3_1.parse("multipart/form-data")));
        com.yunke.common.net.r v2_15 = this.a;
        if (v2_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_15 = 0;
        }
        v0_1.put("problemDesc", v1_1.create(v2_15.etContent.getText().toString(), v3_1.parse("multipart/form-data")));
        ((com.yunke.common.net.r) this.V().create(com.yunke.common.net.r)).l0(v0_1, okhttp3.MultipartBody$Part.Companion.createFormData("file", p8.getName(), v1_1.create(p8, v3_1.parse("*/*")))).enqueue(new com.yunke.helper.ui.mine.ProblemFeedbackActivity$pushLogFile$1(this));
        return;
    }

    private final void c0(String p3, String p4)
    {
        com.tencent.mmkv.MMKV.mmkvWithID("yunke_helper", 2).edit().putString(p3, p4);
        return;
    }

    private final void f0(boolean p3)
    {
        this.h = p3;
        android.widget.Button v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.btn.setEnabled((p3 ^ 1));
        if (p3 == null) {
            this.U().t();
            return;
        } else {
            this.U().P();
            return;
        }
    }

    private final void g0(java.util.List p8)
    {
        java.util.List v0_1 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        java.util.List v1_0 = java.io.File.separator;
        String v2_2 = new StringBuilder();
        v2_2.append(v0_1);
        v2_2.append(v1_0);
        v2_2.append("Android");
        v2_2.append(v1_0);
        v2_2.append("yunke");
        v2_2.append(v1_0);
        v2_2.append("com.yunke.info");
        v2_2.append(v1_0);
        v2_2.append("yunke_helper_crash");
        v2_2.append(v1_0);
        String v2_0 = v2_2.toString();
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
        java.util.List v1_1 = this.T(v2_0);
        if (v1_1 != null) {
            p8.addAll(v1_1);
        }
        java.util.List v0_4 = this.T(v0_3);
        if (v0_4 != null) {
            p8.addAll(v0_4);
        }
        return;
    }

    private final boolean h0(java.util.List p8, String p9)
    {
        Throwable v1_14 = com.yunke.common.utils.e.N(new java.util.Date().getTime(), "yyyy-MM-dd HH:mm:ss.sss");
        String v2_7 = new StringBuilder();
        v2_7.append("---------云客log 文件压缩开始=");
        v2_7.append(v1_14);
        com.yunke.util.LogUtils.a.c(v2_7.toString());
        Throwable v1_5 = new java.io.File(p9);
        String v9_1 = v1_5.getParentFile();
        if ((v9_1 != null) && (!v9_1.exists())) {
            v9_1.mkdirs();
        }
        String v9_3 = new java.util.zip.ZipOutputStream(new java.io.BufferedOutputStream(new java.io.FileOutputStream(v1_5)));
        try {
            Throwable v8_3 = p8.iterator();
        } catch (Throwable v8_7) {
            try {
                throw v8_7;
            } catch (Throwable v1_18) {
                kotlin.io.CloseableKt.closeFinally(v9_3, v8_7);
                throw v1_18;
            }
        }
        while (v8_3.hasNext()) {
            Throwable v1_13 = ((java.io.File) v8_3.next());
            if (v1_13.exists()) {
                if (v1_13.isFile()) {
                    java.io.BufferedInputStream v4_6 = new java.io.BufferedInputStream(new java.io.FileInputStream(v1_13));
                    byte[] v5_3 = new byte[8192];
                    v9_3.putNextEntry(new java.util.zip.ZipEntry(this.Q(v1_13)));
                    while(true) {
                        Throwable v1_16 = v4_6.read(v5_3);
                        if (v1_16 == -1) {
                            break;
                        }
                        v9_3.write(v5_3, 0, v1_16);
                    }
                    v9_3.closeEntry();
                    kotlin.io.CloseableKt.closeFinally(v4_6, 0);
                } else {
                }
            }
        }
        kotlin.io.CloseableKt.closeFinally(v9_3, 0);
        String v9_6 = com.yunke.common.utils.e.N(new java.util.Date().getTime(), "yyyy-MM-dd HH:mm:ss.sss");
        Throwable v1_11 = new StringBuilder();
        v1_11.append("---------云客log 文件压缩完成=");
        v1_11.append(v9_6);
        v1_11.append(" ");
        com.yunke.util.LogUtils.a.c(v1_11.toString());
        return 1;
    }

    public final com.lxj.xpopup.impl.LoadingPopupView U()
    {
        int v0_0 = this.c;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("loading");
            return 0;
        } else {
            return v0_0;
        }
    }

    public final String X()
    {
        int v0_0 = this.b;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yunKeLogZipFilePath");
            return 0;
        } else {
            return v0_0;
        }
    }

    public final void Y()
    {
        return;
    }

    public final void d0(com.lxj.xpopup.impl.LoadingPopupView p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.c = p2;
        return;
    }

    public final void e0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public void onBackPressed()
    {
        if (!this.g) {
            System.exit(0);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        } else {
            this.finish();
            return;
        }
    }

    protected void onCreate(android.os.Bundle p7)
    {
        super.onCreate(p7);
        android.widget.Button v7_4 = com.yunke.helper.ui.databinding.ActivityProblemFeedbackBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "inflate(LayoutInflater.f…ProblemFeedbackActivity))");
        this.a = v7_4;
        com.yunke.helper.ui.mine.d v0_0 = 0;
        if (v7_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_4 = 0;
        }
        this.setContentView(v7_4.getRoot());
        if (this.getIntent() != null) {
            this.g = this.getIntent().getBooleanExtra("setting", 0);
            if (this.getIntent().getBooleanExtra("sqlite", 0)) {
                android.widget.Button v7_19 = com.blankj.utilcode.util.h.l();
                String v2_16 = new StringBuilder();
                v2_16.append("数据重制中，请再次启动");
                v2_16.append(v7_19);
                String v2_17 = new Object[0];
                com.blankj.utilcode.util.ToastUtils.W(v2_16.toString(), v2_17);
                android.widget.Button v7_21 = this.getPackageName();
                String v2_19 = new StringBuilder();
                v2_19.append("/data/data/");
                v2_19.append(v7_21);
                v2_19.append("/databases");
                com.blankj.utilcode.util.h0.p(v2_19.toString());
            }
        }
        android.widget.Button v7_24 = this.a;
        if (v7_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_24 = 0;
        }
        android.widget.Button v7_25 = v7_24.tvContent;
        String v2_20 = com.blankj.utilcode.util.h.l();
        String v3_6 = new StringBuilder();
        v3_6.append("请描述");
        v3_6.append(v2_20);
        v3_6.append("使用问题");
        v7_25.setText(v3_6.toString());
        android.widget.Button v7_27 = android.os.Environment.getExternalStorageDirectory().getAbsolutePath();
        String v2_23 = java.io.File.separator;
        String v3_9 = new java.text.SimpleDateFormat("yyyy-MM-dd-HH-mm", java.util.Locale.getDefault()).format(new java.util.Date());
        StringBuilder v4_6 = new StringBuilder();
        v4_6.append(v7_27);
        v4_6.append(v2_23);
        v4_6.append("Android");
        v4_6.append(v2_23);
        v4_6.append("yunke");
        v4_6.append(v2_23);
        v4_6.append("com.yunke.info");
        v4_6.append(v2_23);
        v4_6.append("yunke-wxz-");
        v4_6.append(v3_9);
        v4_6.append("-log.zip");
        this.e0(v4_6.toString());
        android.widget.Button v7_3 = this.W();
        if (v7_3 != null) {
            if (!android.text.TextUtils.isEmpty(v7_3.userId)) {
                String v2_2 = v7_3.userId;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "appUser.userId");
                this.d = v2_2;
            }
            if (!android.text.TextUtils.isEmpty(v7_3.name)) {
                String v2_5 = v7_3.name;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "appUser.name");
                this.e = v2_5;
            }
            if (!android.text.TextUtils.isEmpty(v7_3.companyCode)) {
                String v2_8 = v7_3.companyCode;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_8, "appUser.companyCode");
                this.f = v2_8;
            }
        }
        com.blankj.utilcode.util.k0.v(v7_3);
        android.widget.Button v7_7 = new com.lxj.xpopup.XPopup$Builder(this).B("正在上传中");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_7, "Builder(this@ProblemFeed…      .asLoading(\"正在上传中\")");
        this.d0(v7_7);
        android.widget.Button v7_9 = this.a;
        if (v7_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_9 = 0;
        }
        v7_9.titlebar.D(new com.yunke.helper.ui.mine.ProblemFeedbackActivity$onCreate$1(this));
        com.blankj.utilcode.util.d0.m();
        com.blankj.utilcode.util.d0.l();
        com.blankj.utilcode.util.d0.k();
        com.blankj.utilcode.util.d0.j();
        android.widget.Button v7_11 = this.a;
        if (v7_11 != null) {
            v0_0 = v7_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        com.blankj.utilcode.util.u.q(v0_0.btn, 50000, new com.yunke.helper.ui.mine.d(this));
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        try {
            if (!this.h) {
                this.S(this.X());
            }
        } catch (Exception) {
        }
        return;
    }
}
