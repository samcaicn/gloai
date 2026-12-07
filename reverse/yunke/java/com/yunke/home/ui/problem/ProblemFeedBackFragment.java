package com.yunke.home.ui.problem;
public final class ProblemFeedBackFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public String a;
    public com.lxj.xpopup.impl.LoadingPopupView b;
    public final java.util.List c;
    public String d;
    public String e;
    public String f;

    public ProblemFeedBackFragment()
    {
        this.c = new java.util.ArrayList();
        this.d = "sys";
        this.e = "dbt";
        this.f = "yunkecn";
        return;
    }

    public static final synthetic Object A(com.yunke.home.ui.problem.ProblemFeedBackFragment p0, kotlin.coroutines.c p1)
    {
        return p0.F(p1);
    }

    public static final synthetic void B(com.yunke.home.ui.problem.ProblemFeedBackFragment p0, String p1)
    {
        p0.G(p1);
        return;
    }

    public static final synthetic String C(com.yunke.home.ui.problem.ProblemFeedBackFragment p0)
    {
        return p0.a;
    }

    public static final synthetic java.util.List D(com.yunke.home.ui.problem.ProblemFeedBackFragment p0)
    {
        return p0.c;
    }

    public static final synthetic void E(com.yunke.home.ui.problem.ProblemFeedBackFragment p0, java.io.File p1)
    {
        p0.L(p1);
        return;
    }

    private final void J()
    {
        com.hjq.bar.TitleBar v0_6 = ((com.yunke.home.databinding.FragmentProblemFeedbackBinding) this.getVb()).tvContent;
        com.yunke.home.ui.problem.ProblemFeedBackFragment$b v1_5 = com.blankj.utilcode.util.d.a();
        String v2_4 = new StringBuilder();
        v2_4.append("请描述");
        v2_4.append(v1_5);
        v2_4.append("使用问题");
        v0_6.setText(v2_4.toString());
        com.hjq.bar.TitleBar v0_4 = com.yunke.base.YKAppContext.Companion.getContext().getExternalFilesDir("upload_log");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
        com.hjq.bar.TitleBar v0_5 = v0_4.getAbsolutePath();
        String v2_2 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(new java.util.Date());
        StringBuilder v3_4 = new StringBuilder();
        v3_4.append(v0_5);
        v3_4.append(java.io.File.separator);
        v3_4.append(v2_2);
        v3_4.append("-log.zip");
        this.a = v3_4.toString();
        ((com.yunke.home.databinding.FragmentProblemFeedbackBinding) this.getVb()).btn.setOnClickListener(new com.yunke.home.ui.problem.b(this));
        ((com.yunke.home.databinding.FragmentProblemFeedbackBinding) this.getVb()).titlebar.t(new com.yunke.home.ui.problem.ProblemFeedBackFragment$b(this));
        return;
    }

    public static final void K(com.yunke.home.ui.problem.ProblemFeedBackFragment p6, android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(p6), 0, 0, new com.yunke.home.ui.problem.ProblemFeedBackFragment$init$1$1(p6, 0), 3, 0);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.problem.ProblemFeedBackFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.problem.ProblemFeedBackFragment.K(p0, p1);
        return;
    }

    public final Object F(kotlin.coroutines.c p8)
    {
        this.c.clear();
        Object[] v0_9 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "requireContext(...)");
        Object[] v8_1 = com.yunke.base.utils.n.a.c(v0_9).iterator();
        while (v8_1.hasNext()) {
            Object[] v0_4 = ((java.io.File) v8_1.next()).getAbsolutePath();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "getAbsolutePath(...)");
            this.O(v0_4);
        }
        if (this.c.size() > 1) {
            Object[] v8_6 = this.c;
            Object[] v0_7 = new java.util.HashSet();
            String v1_4 = new java.util.ArrayList();
            Object[] v8_8 = v8_6.iterator();
            while (v8_8.hasNext()) {
                String v2_3 = v8_8.next();
                if (v0_7.add(((java.io.File) v2_3).getAbsolutePath())) {
                    v1_4.add(v2_3);
                }
            }
            this.c.clear();
            this.c.addAll(v1_4);
        }
        Object[] v0_8 = this.a;
        String v1_0 = 0;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yunKeLogZipFilePath");
            v0_8 = 0;
        }
        if (new java.io.File(v0_8).exists()) {
            Object[] v8_14 = this.a;
            if (v8_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yunKeLogZipFilePath");
                v8_14 = 0;
            }
            this.G(v8_14);
        }
        if (this.c.isEmpty()) {
            String v1_6 = new Object[0];
            timber.log.Timber.a.a("未找到日志文件，yunkeLogFiles为空", v1_6);
            return d4.a.a(0);
        } else {
            boolean v3_6 = this.c.size();
            timber.log.Timber$a v4_1 = this.c;
            String v5_2 = new java.util.ArrayList(kotlin.collections.p.t(v4_1, 10));
            timber.log.Timber$a v4_2 = v4_1.iterator();
            while (v4_2.hasNext()) {
                v5_2.add(((java.io.File) v4_2.next()).getName());
            }
            timber.log.Timber$a v4_4 = new StringBuilder();
            v4_4.append("开始压缩文件，文件数量: ");
            v4_4.append(v3_6);
            v4_4.append(", 文件列表: ");
            v4_4.append(v5_2);
            timber.log.Timber$a v4_5 = new Object[0];
            timber.log.Timber.a.a(v4_4.toString(), v4_5);
            Object[] v8_20 = this.c;
            boolean v3_9 = this.a;
            if (!v3_9) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yunKeLogZipFilePath");
                v3_9 = 0;
            }
            this.P(v8_20, v3_9);
            boolean v3_10 = this.a;
            if (!v3_10) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yunKeLogZipFilePath");
                v3_10 = 0;
            }
            Object[] v8_22 = new java.io.File(v3_10);
            boolean v3_0 = v8_22.exists();
            if (!v3_0) {
                Boolean v7_1 = this.a;
                if (v7_1 != null) {
                    v1_0 = v7_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yunKeLogZipFilePath");
                }
                Boolean v7_2 = new StringBuilder;
                v7_2();
                v7_2.append("压缩文件失败，文件不存在: ");
                v7_2.append(v1_0);
                Object[] v0_0 = new Object[0];
                timber.log.Timber.a.a(v7_2.toString(), v0_0);
            } else {
                Boolean v7_4 = this.a;
                if (v7_4 != null) {
                    v1_0 = v7_4;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yunKeLogZipFilePath");
                }
                Boolean v7_5 = v8_22.length();
                String v2_2 = new StringBuilder();
                v2_2.append("压缩文件成功，路径: ");
                v2_2.append(v1_0);
                v2_2.append(", 大小: ");
                v2_2.append(v7_5);
                v2_2.append(" bytes");
                Object[] v8_3 = new Object[0];
                timber.log.Timber.a.a(v2_2.toString(), v8_3);
            }
            return d4.a.a(v3_0);
        }
    }

    public final void G(String p1)
    {
        this = new java.io.File;
        this(p1);
        if (this.isFile()) {
            this.delete();
        }
        return;
    }

    public final java.util.List H(String p9)
    {
        java.util.List v8_0 = new java.io.File;
        v8_0(p9);
        Object[] v0_0 = timber.log.Timber.a;
        int v1_1 = v8_0.exists();
        int v2_2 = v8_0.isDirectory();
        int v3_2 = new StringBuilder();
        v3_2.append("检查文件路径: ");
        v3_2.append(p9);
        v3_2.append(", 存在: ");
        v3_2.append(v1_1);
        v3_2.append(", 是目录: ");
        v3_2.append(v2_2);
        int v2_0 = new Object[0];
        v0_0.a(v3_2.toString(), v2_0);
        if ((v8_0.exists()) && (v8_0.isDirectory())) {
            java.util.List v8_5;
            java.util.List v8_1 = v8_0.listFiles();
            if (v8_1 == null) {
                v8_5 = 0;
            } else {
                int v9_7 = new java.util.ArrayList();
                Object[] v0_1 = v8_1.length;
                int v3_0 = 0;
                while (v3_0 < v0_1) {
                    int v4_0 = v8_1[v3_0];
                    if (v4_0.isFile()) {
                        boolean v5_1 = v4_0.getName();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "getName(...)");
                        if (!kotlin.text.t.F(v5_1, ".", 0, 2, 0)) {
                            v9_7.add(v4_0);
                        }
                    }
                    v3_0++;
                }
                java.util.List v8_2 = new com.yunke.home.ui.problem.ProblemFeedBackFragment$a;
                v8_2();
                java.util.List v8_3 = kotlin.collections.CollectionsKt___CollectionsKt.y0(v9_7, v8_2);
                if (v8_3 == null) {
                } else {
                    java.util.List v8_4 = kotlin.collections.CollectionsKt___CollectionsKt.z0(v8_3, 3);
                    if (v8_4 == null) {
                    } else {
                        v8_5 = kotlin.collections.CollectionsKt___CollectionsKt.H0(v8_4);
                    }
                }
            }
            if ((v8_5 != null) && (!v8_5.isEmpty())) {
                return v8_5;
            } else {
                Object[] v0_2 = new Object[0];
                timber.log.Timber.a.a("目录为空或无法读取文件列表", v0_2);
                return 0;
            }
        } else {
            int v9_11 = new Object[0];
            v0_0.a("文件路径不存在或不是目录", v9_11);
            return 0;
        }
    }

    public final com.lxj.xpopup.impl.LoadingPopupView I()
    {
        int v0_1 = this.b;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("loading");
            return 0;
        } else {
            return v0_1;
        }
    }

    public final void L(java.io.File p8)
    {
        this.I().J();
        com.yunke.home.ui.problem.ProblemFeedBackFragment$pushLogFile$1 v0_5 = com.yunke.base.data.d.a;
        com.yunke.home.ui.problem.a v1_0 = v0_5.l();
        if (v1_0 == null) {
            v0_5.j(1);
            v1_0 = v0_5.l();
        }
        String v5_3;
        com.yunke.home.ui.problem.ProblemFeedBackFragment$pushLogFile$1 v0_2 = new java.util.LinkedHashMap();
        String v2_0 = okhttp3.RequestBody.Companion;
        okhttp3.MediaType v3_1 = okhttp3.MediaType.Companion;
        v0_2.put("type", v2_0.create("4", v3_1.parse("multipart/form-data")));
        if (v1_0 == null) {
            v5_3 = this.d;
        } else {
            v5_3 = v1_0.getUserId();
            if (v5_3 == null) {
            }
        }
        String v5_5;
        v0_2.put("userId", v2_0.create(v5_3, v3_1.parse("multipart/form-data")));
        if (v1_0 == null) {
            v5_5 = this.e;
        } else {
            v5_5 = v1_0.getUserName();
            if (v5_5 == null) {
            }
        }
        com.yunke.home.ui.problem.a v1_12;
        v0_2.put("userName", v2_0.create(v5_5, v3_1.parse("multipart/form-data")));
        if (v1_0 == null) {
            v1_12 = this.f;
        } else {
            v1_12 = v1_0.getCompany();
            if (v1_12 == null) {
            }
        }
        v0_2.put("companyCode", v2_0.create(v1_12, v3_1.parse("multipart/form-data")));
        com.yunke.home.ui.problem.a v1_14 = com.blankj.utilcode.util.d.e();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14, "getAppVersionName(...)");
        v0_2.put("version", v2_0.create(v1_14, v3_1.parse("multipart/form-data")));
        v0_2.put("wxVersion", v2_0.create("1.0.0", v3_1.parse("multipart/form-data")));
        com.yunke.home.ui.problem.a v1_19 = com.blankj.utilcode.util.f.c();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_19, "getSDKVersionName(...)");
        v0_2.put("systemVersion", v2_0.create(v1_19, v3_1.parse("multipart/form-data")));
        com.yunke.home.ui.problem.a v1_21 = com.blankj.utilcode.util.f.a();
        String v5_17 = com.blankj.utilcode.util.f.b();
        String v6_8 = new StringBuilder();
        v6_8.append(v1_21);
        v6_8.append("-");
        v6_8.append(v5_17);
        v0_2.put("phoneVersion", v2_0.create(v6_8.toString(), v3_1.parse("multipart/form-data")));
        v0_2.put("problemDesc", v2_0.create(((com.yunke.home.databinding.FragmentProblemFeedbackBinding) this.getVb()).etContent.getText().toString(), v3_1.parse("multipart/form-data")));
        ((com.yunke.home.ui.problem.a) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.home.ui.problem.a)).a(v0_2, okhttp3.MultipartBody$Part.Companion.createFormData("file", p8.getName(), v2_0.create(p8, v3_1.parse("*/*")))).enqueue(new com.yunke.home.ui.problem.ProblemFeedBackFragment$pushLogFile$1(this));
        return;
    }

    public final void M(com.lxj.xpopup.impl.LoadingPopupView p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final String N(java.io.File p5, java.util.Set p6)
    {
        String v4_2;
        String v4_0 = p5.getParentFile();
        if (v4_0 == null) {
            v4_2 = 0;
        } else {
            v4_2 = v4_0.getName();
        }
        if (v4_2 == null) {
            v4_2 = "log";
        }
        String v5_2 = p5.getName();
        int v0_1 = new StringBuilder();
        v0_1.append(v4_2);
        v0_1.append("_");
        v0_1.append(v5_2);
        String v5_1 = v0_1.toString();
        int v0_2 = 1;
        String v1_0 = v5_1;
        while (!p6.add(v1_0)) {
            String v1_1 = (v0_2 + 1);
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append(v5_1);
            v2_2.append("_");
            v2_2.append(v0_2);
            v1_0 = v2_2.toString();
            v0_2 = v1_1;
        }
        return v1_0;
    }

    public final void O(String p5)
    {
        timber.log.Timber$a v0 = timber.log.Timber.a;
        String v1_3 = new StringBuilder();
        v1_3.append("开始检查日志路径: ");
        v1_3.append(p5);
        boolean v3_1 = new Object[0];
        v0.a(v1_3.toString(), v3_1);
        String v1_1 = this.H(p5);
        if ((v1_1 == null) || (v1_1.isEmpty())) {
            String v4_1 = new StringBuilder;
            v4_1();
            v4_1.append("日志路径不存在或为空: ");
            v4_1.append(p5);
            Object[] v5_1 = new Object[0];
            v0.a(v4_1.toString(), v5_1);
            return;
        } else {
            this.c.addAll(v1_1);
            String v4_4 = v1_1.size();
            Object[] v5_3 = new StringBuilder();
            v5_3.append("找到日志文件数量: ");
            v5_3.append(v4_4);
            Object[] v5_4 = new Object[0];
            v0.a(v5_3.toString(), v5_4);
            return;
        }
    }

    public final void P(java.util.List p7, String p8)
    {
        java.util.zip.ZipOutputStream v8_1 = 0;
        try {
            java.util.zip.ZipOutputStream v1_3 = new java.util.zip.ZipOutputStream(new java.io.FileOutputStream(new java.io.File(p8)));
            try {
                String v0_4 = new java.util.HashSet();
                Throwable v7_1 = p7.iterator();
            } catch (Throwable v6_3) {
                v8_1 = v1_3;
                Throwable v6_4 = v6_3.getMessage();
                Throwable v7_4 = new StringBuilder();
                v7_4.append("--------- 文件压缩异常=");
                v7_4.append(v6_4);
                com.blankj.utilcode.util.n.i(new Object[] {v7_4.toString()}));
                if (v8_1 == null) {
                    return;
                } else {
                    v8_1.close();
                    return;
                }
            } catch (Throwable v6_2) {
                v8_1 = v1_3;
                if (v8_1 != null) {
                    try {
                        v8_1.close();
                    } catch (Throwable v7_5) {
                        v7_5.printStackTrace();
                    }
                }
                throw v6_2;
            }
            while (v7_1.hasNext()) {
                kotlin.l v2_2 = ((java.io.File) v7_1.next());
                byte[] v3_1 = new byte[1024];
                v1_3.putNextEntry(new java.util.zip.ZipEntry(this.N(v2_2, v0_4)));
                java.io.FileInputStream v4_3 = new java.io.FileInputStream(v2_2);
                while(true) {
                    kotlin.l v2_3 = v4_3.read(v3_1);
                    if (v2_3 == -1) {
                        break;
                    }
                    v1_3.write(v3_1, 0, v2_3);
                }
                kotlin.io.b.a(v4_3, 0);
                v1_3.closeEntry();
            }
            v1_3.close();
            return;
        } catch (Throwable v6_3) {
        } catch (Throwable v6_2) {
        } catch (Throwable v6_7) {
            v6_7.printStackTrace();
            return;
        }
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        com.lxj.xpopup.impl.LoadingPopupView v2_3 = new y1.a$a(this.requireActivity()).e("正在上传中");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "asLoading(...)");
        this.M(v2_3);
        this.J();
        return;
    }
}
