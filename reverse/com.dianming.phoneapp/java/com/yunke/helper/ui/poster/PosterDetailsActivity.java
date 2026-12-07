package com.yunke.helper.ui.poster;
public final class PosterDetailsActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int h = 8;
    private com.yunke.helper.ui.databinding.ActivityPosterDetailsBinding a;
    private String b;
    private String c;
    private int d;
    private String e;
    private com.yunke.helper.ui.poster.PosterDetailsActivity$onTitleBarListener$1 f;
    private android.view.View$OnClickListener g;

    static PosterDetailsActivity()
    {
        return;
    }

    public PosterDetailsActivity()
    {
        this.d = 1;
        this.e = "未命名";
        this.f = new com.yunke.helper.ui.poster.PosterDetailsActivity$onTitleBarListener$1(this);
        this.g = new com.yunke.helper.ui.poster.b(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.poster.PosterDetailsActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.poster.PosterDetailsActivity.c0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.poster.PosterDetailsActivity p0, String p1)
    {
        com.yunke.helper.ui.poster.PosterDetailsActivity.d0(p0, p1);
        return;
    }

    public static final synthetic void L(com.yunke.helper.ui.poster.PosterDetailsActivity p0)
    {
        p0.X();
        return;
    }

    public static final synthetic void M(com.yunke.helper.ui.poster.PosterDetailsActivity p0)
    {
        p0.Y();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityPosterDetailsBinding N(com.yunke.helper.ui.poster.PosterDetailsActivity p0)
    {
        return p0.a;
    }

    public static final synthetic String O(com.yunke.helper.ui.poster.PosterDetailsActivity p0)
    {
        return p0.b;
    }

    public static final synthetic int P(com.yunke.helper.ui.poster.PosterDetailsActivity p0)
    {
        return p0.d;
    }

    public static final synthetic android.graphics.Bitmap Q(com.yunke.helper.ui.poster.PosterDetailsActivity p0)
    {
        return p0.a0();
    }

    public static final synthetic String R(com.yunke.helper.ui.poster.PosterDetailsActivity p0, android.graphics.Bitmap p1, boolean p2)
    {
        return p0.e0(p1, p2);
    }

    public static final synthetic void S(com.yunke.helper.ui.poster.PosterDetailsActivity p0, String p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void T(com.yunke.helper.ui.poster.PosterDetailsActivity p0, String p1)
    {
        p0.b = p1;
        return;
    }

    public static final synthetic void U(com.yunke.helper.ui.poster.PosterDetailsActivity p0, String p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void V(com.yunke.helper.ui.poster.PosterDetailsActivity p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void W(com.yunke.helper.ui.poster.PosterDetailsActivity p0)
    {
        p0.g0();
        return;
    }

    private final void X()
    {
        com.yunke.helper.ui.databinding.ActivityPosterDetailsBinding v2 = 0;
        if (this.d != 1) {
            android.widget.TextView v0_15 = this.a;
            if (v0_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_15 = 0;
            }
            v0_15.titleBar.setRightText("隐藏名片");
            android.widget.TextView v0_2 = this.a;
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            v0_2.clCard.setVisibility(0);
            android.widget.TextView v0_4 = this.a;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            v0_4.tvPosterName.setPadding(com.yunke.helper.ui.DpUtil.a(this, 16), 0, 0, 0);
            android.widget.TextView v0_6 = this.a;
            if (v0_6 != null) {
                v2 = v0_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.tvTime.setPadding(com.yunke.helper.ui.DpUtil.a(this, 16), 0, 0, 0);
            return;
        } else {
            android.widget.TextView v0_8 = this.a;
            if (v0_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_8 = 0;
            }
            v0_8.titleBar.setRightText("展示名片");
            android.widget.TextView v0_10 = this.a;
            if (v0_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_10 = 0;
            }
            v0_10.clCard.setVisibility(8);
            android.widget.TextView v0_12 = this.a;
            if (v0_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_12 = 0;
            }
            v0_12.tvPosterName.setPadding(0, 0, 0, 0);
            android.widget.TextView v0_14 = this.a;
            if (v0_14 != null) {
                v2 = v0_14;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.tvTime.setPadding(0, 0, 0, 0);
            return;
        }
    }

    private final void Y()
    {
        com.yunke.common.net.d.witchNewWxz().z(new com.yunke.common.net.request.poster.PosterUpdateNameBody().setId(this.b)).enqueue(new com.yunke.helper.ui.poster.PosterDetailsActivity$deletePoster$1(this));
        return;
    }

    private final void Z()
    {
        com.yunke.common.net.d.witchNewWxz().y0(new com.yunke.common.net.request.poster.PosterDetailsBody().setId(this.b)).enqueue(new com.yunke.helper.ui.poster.PosterDetailsActivity$getPosterInfo$1(this));
        return;
    }

    private final android.graphics.Bitmap a0()
    {
        android.graphics.Bitmap v0_0 = this.a;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.graphics.Bitmap v0_3 = v0_0.clContent.getWidth();
        android.graphics.Canvas v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        android.graphics.Bitmap v0_1 = android.graphics.Bitmap.createBitmap(v0_3, v3_0.clContent.getHeight(), android.graphics.Bitmap$Config.ARGB_8888);
        android.graphics.Canvas v3_4 = new android.graphics.Canvas(v0_1);
        com.yunke.helper.ui.databinding.ActivityPosterDetailsBinding v4_1 = this.a;
        if (v4_1 != null) {
            v1_0 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.clContent.draw(v3_4);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "bmp");
        return v0_1;
    }

    private final void b0()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.view.TitlebarUI v0_2 = v0_0.titleBar;
        v0_2.setRightText("展示名片");
        v0_2.a(this, "海报详情");
        return;
    }

    private static final void c0(com.yunke.helper.ui.poster.PosterDetailsActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if ((!android.text.TextUtils.isEmpty(p3.b)) && (!android.text.TextUtils.isEmpty(p3.c))) {
            switch (p4.getId()) {
                case 2131362365:
                    com.yunke.helper.dialog.PosterDialog v4_10 = com.yunke.helper.dialog.PosterEditDialog.p(p3);
                    v4_10.q(new com.yunke.helper.ui.poster.a(p3));
                    v4_10.show(p3.getSupportFragmentManager(), "");
                    return;
                case 2131363539:
                    com.hjq.permissions.g0.a0(p3).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})).s(new com.yunke.helper.ui.poster.PosterDetailsActivity$onClickListener$1$4(p3));
                    return;
                case 2131363570:
                    com.hjq.permissions.g0.a0(p3).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})).s(new com.yunke.helper.ui.poster.PosterDetailsActivity$onClickListener$1$2(p3));
                    return;
                case 2131363642:
                    com.yunke.helper.dialog.PosterDialog v4_5 = com.yunke.helper.dialog.PosterDialog.m(p3, 2);
                    v4_5.n(new com.yunke.helper.ui.poster.PosterDetailsActivity$onClickListener$1$5(p3));
                    v4_5.show(p3.getSupportFragmentManager(), "");
                    return;
                case 2131363747:
                    com.yunke.helper.dialog.PosterDialog v4_3 = com.yunke.helper.dialog.PosterDialog.m(p3, 1);
                    v4_3.n(new com.yunke.helper.ui.poster.PosterDetailsActivity$onClickListener$1$3(p3));
                    v4_3.show(p3.getSupportFragmentManager(), "");
                    return;
                default:
                    return;
            }
        } else {
            com.yunke.helper.util.f.a("海报异常 请稍后重试");
            return;
        }
    }

    private static final void d0(com.yunke.helper.ui.poster.PosterDetailsActivity p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        String v0_1 = p1.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvPosterName.setText(p2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "content");
        p1.h0(p2);
        return;
    }

    private final String e0(android.graphics.Bitmap p7, boolean p8)
    {
        java.io.File v2_4;
        java.io.File v2_3 = this.getExternalCacheDir();
        if (v2_3 == null) {
            v2_4 = 0;
        } else {
            v2_4 = v2_3.getPath();
        }
        String v1_1 = new java.io.File(v2_4, "海报");
        if (!v1_1.exists()) {
            v1_1.mkdirs();
        }
        try {
            StringBuilder v4_0 = this.e;
            int v5_1 = new StringBuilder();
            v5_1.append(v4_0);
            v5_1.append(".png");
            java.io.File v2_2 = new java.io.File(v1_1, v5_1.toString());
            String v1_3 = new java.io.FileOutputStream(v2_2);
            p7.compress(android.graphics.Bitmap$CompressFormat.PNG, 90, v1_3);
            v1_3.flush();
            v1_3.close();
        } catch (Exception) {
            return "";
        }
        if (p8 != null) {
            String v7_1 = this.getContentResolver();
            String v8_1 = v2_2.getAbsolutePath();
            String v1_4 = this.e;
            StringBuilder v4_4 = new StringBuilder();
            v4_4.append(v1_4);
            v4_4.append(".png");
            android.provider.MediaStore$Images$Media.insertImage(v7_1, v8_1, v4_4.toString(), 0);
            com.yunke.common.utils.m.D(this, v2_2.getAbsolutePath());
        }
        String v7_4 = v2_2.getAbsolutePath();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "file.absolutePath");
        return v7_4;
    }

    private final void f0()
    {
        android.widget.ImageView v0_0 = this.a;
        android.view.View$OnClickListener v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.setTitleClickListener(this.f);
        android.widget.ImageView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.clEdit.setOnClickListener(this.g);
        android.widget.ImageView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.ivGroupSend.setOnClickListener(this.g);
        android.widget.ImageView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.ivShare.setOnClickListener(this.g);
        android.widget.ImageView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.ivDownload.setOnClickListener(this.g);
        android.widget.ImageView v0_9 = this.a;
        if (v0_9 != null) {
            v1_0 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.ivMore.setOnClickListener(this.g);
        return;
    }

    private final void g0()
    {
        com.yunke.common.net.d.witchNewWxz().G(new com.yunke.common.net.request.poster.PosterUpdateCardBody().setId(this.b).setShowCard(this.d)).enqueue(new com.yunke.helper.ui.poster.PosterDetailsActivity$updatePosterCard$1());
        return;
    }

    private final void h0(String p4)
    {
        com.yunke.common.net.d.witchNewWxz().m0(new com.yunke.common.net.request.poster.PosterUpdateNameBody().setId(this.b).setName(p4)).enqueue(new com.yunke.helper.ui.poster.PosterDetailsActivity$updatePosterName$1(this));
        return;
    }

    protected void initView()
    {
        boolean v0_1 = this.getIntent().getStringExtra("id");
        this.b = v0_1;
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            this.b0();
            this.Z();
            this.f0();
            return;
        } else {
            this.finish();
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityPosterDetailsBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…s@PosterDetailsActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
