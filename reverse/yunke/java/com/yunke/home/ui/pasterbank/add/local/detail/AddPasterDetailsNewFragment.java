package com.yunke.home.ui.pasterbank.add.local.detail;
public final class AddPasterDetailsNewFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment$Companion Companion;
    public boolean a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public com.yunke.home.model.db.table.PasterMaterialEntity j;
    public com.yunke.home.ui.pasterbank.add.local.k k;
    public String l;

    static AddPasterDetailsNewFragment()
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment.Companion = new com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment$Companion(0);
        return;
    }

    public AddPasterDetailsNewFragment()
    {
        this.a = 1;
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.l = "";
        return;
    }

    public static synthetic void A(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment.b0(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment.W(p0, p1);
        return;
    }

    public static synthetic void C(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment.X(p0, p1);
        return;
    }

    public static synthetic void D(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment.a0(p0, p1);
        return;
    }

    public static synthetic void E(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment.Y(p0, p1);
        return;
    }

    public static synthetic void F(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment.V(p0, p1);
        return;
    }

    public static final synthetic void G(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0)
    {
        p0.P();
        return;
    }

    public static final synthetic String H(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0)
    {
        return p0.b;
    }

    public static final synthetic String I(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0)
    {
        return p0.d;
    }

    public static final synthetic void J(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0)
    {
        p0.c0();
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0, String p1)
    {
        p0.b = p1;
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0, String p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void M(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0, String p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void N(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0, String p1)
    {
        p0.e = p1;
        return;
    }

    private final void O()
    {
        int v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        String v2_2 = this.getString(com.yunke.home.R$string.dialog_back_page_title);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getString(...)");
        String v4_1 = this.getString(com.yunke.home.R$string.dialog_content_no_save);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getString(...)");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_3, v2_2, v4_1);
        v0_1.S(new com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment$a(this));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final void Q()
    {
        int v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        com.yunke.home.ui.dialog.ChangeNameDialog v0_1 = new com.yunke.home.ui.dialog.ChangeNameDialog(v1_3, "", "请输入场景名称");
        v0_1.T(new com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment$b(this));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final String T()
    {
        return "";
    }

    public static final void V(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v0_1 = p0.k;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cameraPreviewUtil");
            v0_1 = 0;
        }
        v0_1.i();
        return;
    }

    public static final void W(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.O();
        return;
    }

    public static final void X(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p1, android.view.View p2)
    {
        int v1_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.b = "";
        p1.P();
        com.bumptech.glide.Glide.with(p1.requireContext()).asBitmap().load(p1.b).apply(com.bumptech.glide.request.RequestOptions.diskCacheStrategyOf(com.bumptech.glide.load.engine.DiskCacheStrategy.ALL)).into(((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) p1.getVb()).ivAllBg);
        if (!android.text.TextUtils.isEmpty(p1.b)) {
            v1_3 = 0;
        } else {
            v1_3 = 8;
        }
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) p1.getVb()).ivDelBg.setVisibility(v1_3);
        return;
    }

    public static final void Y(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.c0();
        return;
    }

    public static final void Z(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_2 = (p0.a ^ 1);
        p0.a = v1_2;
        p0.U(v1_2);
        return;
    }

    public static final void a0(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        j1.f.c(p1).e(k1.d.c()).h(1).c(0).a(0).g(l2.a.g()).forResult(new com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment$c(p1));
        return;
    }

    public static final void b0(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        j1.f.c(p1).e(k1.d.c()).h(1).c(0).a(0).g(l2.a.g()).forResult(new com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment$d(p1));
        return;
    }

    private final void c0()
    {
        androidx.fragment.app.FragmentActivity v1_6 = com.yunke.home.view.stickerlibrary.c.d().e();
        if (((v1_6 != null) && (v1_6.size() != 0)) || (!android.text.TextUtils.isEmpty(this.b))) {
            if ((this.j != null) || (!android.text.TextUtils.isEmpty(this.l))) {
                kotlin.l v3_0 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v3_0, "保存中，请稍后...");
                this.U(0);
                ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.getVb()).tvPreview.setVisibility(8);
                Thread.sleep(200);
                kotlin.l v3_7 = ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.getVb()).clAllContent;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "clAllContent");
                this.S(v3_7);
                Thread.sleep(800);
                kotlin.l v3_11 = ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.getVb()).allBg;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_11, "allBg");
                this.R(v3_11);
                kotlin.l v3_12 = com.blankj.utilcode.util.i.g(v1_6);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_12, "toJson(...)");
                int v5_1 = new StringBuilder();
                v5_1.append("paster_save--json");
                v5_1.append(v3_12);
                v5_1.append(" ");
                android.content.Intent v2_7 = new Object[0];
                timber.log.Timber.a.a(v5_1.toString(), v2_7);
                androidx.fragment.app.FragmentActivity v1_7 = v1_6.size();
                android.content.Intent v2_9 = this.j;
                if (v2_9 != null) {
                    if (v2_9 != null) {
                        v2_9.setFileBgPath(this.b);
                        v2_9.setEndShowFilePath(this.f);
                        v2_9.setFileBgName(this.c);
                        v2_9.setFileContentPath(this.d);
                        v2_9.setFileContentName(this.e);
                        v2_9.setEndShowFileName(this.g);
                        v2_9.setFilePath(this.h);
                        v2_9.setFileContentJson(v3_12);
                        v2_9.setMaterialPasterCount(v1_7);
                        v2_9.setMaterialJson(this.T());
                    }
                    androidx.fragment.app.FragmentActivity v1_9 = this.requireActivity();
                    android.content.Intent v2_12 = new android.content.Intent();
                    v2_12.putExtra("pasterMaterial", this.j);
                    v1_9.setResult(-1, v2_12);
                } else {
                    android.content.Intent v2_0 = this.requireActivity();
                    String v6_1 = new android.content.Intent();
                    com.yunke.home.model.db.table.PasterMaterialEntity v7_1 = new com.yunke.home.model.db.table.PasterMaterialEntity(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 262143, 0);
                    v7_1.setFileBgPath(this.b);
                    v7_1.setFileBgName(this.c);
                    v7_1.setFileContentPath(this.d);
                    v7_1.setFileContentName(this.e);
                    v7_1.setMaterialPasterCount(v1_7);
                    v7_1.setPasterName(this.l);
                    v7_1.setEndShowFilePath(this.f);
                    v7_1.setEndShowFileName(this.g);
                    v7_1.setFilePath(this.h);
                    v7_1.setFileContentJson(v3_12);
                    v7_1.setMaterialJson(this.T());
                    android.content.Intent vtmp18 = v6_1.putExtra("pasterMaterial", v7_1);
                    v2_0.setResult(-1, v6_1);
                }
                this.requireActivity().finish();
                return;
            } else {
                this.Q();
                return;
            }
        } else {
            return;
        }
    }

    private final void f0()
    {
        java.util.List v0_0 = this.j;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        java.util.List v0_7 = v0_0.getFileBgPath();
        this.b = v0_7;
        int v1 = 0;
        if (!android.text.TextUtils.isEmpty(v0_7)) {
            int v2_6;
            com.bumptech.glide.Glide.with(this.requireContext()).load(this.b).into(((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.getVb()).ivAllBg);
            this.P();
            if (!android.text.TextUtils.isEmpty(this.b)) {
                v2_6 = 0;
            } else {
                v2_6 = 8;
            }
            ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.getVb()).ivDelBg.setVisibility(v2_6);
        }
        java.util.List v0_8 = this.j;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_8);
        java.util.List v0_9 = v0_8.getFileContentJson();
        com.bumptech.glide.RequestBuilder v3_1 = new StringBuilder();
        v3_1.append("paster_get--json");
        v3_1.append(v0_9);
        v3_1.append(" ");
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment$e v4_2 = new Object[0];
        timber.log.Timber.a.a(v3_1.toString(), v4_2);
        if (!android.text.TextUtils.isEmpty(v0_9)) {
            java.util.List v0_10 = new com.google.gson.Gson().fromJson(v0_9, new com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment$showImg$listType$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "fromJson(...)");
            java.util.List v0_12 = ((java.util.List) v0_10);
            if (!v0_12.isEmpty()) {
                int v2_14 = v0_12.size();
                while (v1 < v2_14) {
                    com.bumptech.glide.Glide.with(this.requireContext()).asBitmap().load(((com.yunke.home.model.SaveStickerBean) v0_12.get(v1)).getUrl()).apply(com.bumptech.glide.request.RequestOptions.diskCacheStrategyOf(com.bumptech.glide.load.engine.DiskCacheStrategy.ALL)).into(new com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment$e(this, v0_12, v1));
                    v1++;
                }
            }
        }
        return;
    }

    private final void g0()
    {
        return;
    }

    private final void initView()
    {
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.getVb()).clChangePhoto.setOnClickListener(new v2.l(this));
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.getVb()).ivClose.setOnClickListener(new v2.m(this));
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.getVb()).ivDelBg.setOnClickListener(new v2.n(this));
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.getVb()).tvAdd.setOnClickListener(new v2.o(this));
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.getVb()).tvPreview.setOnClickListener(new v2.p(this));
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.getVb()).clAddPaster.setOnClickListener(new v2.q(this));
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.getVb()).clAddBg.setOnClickListener(new v2.r(this));
        return;
    }

    public static synthetic void z(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment.Z(p0, p1);
        return;
    }

    public final void P()
    {
        String v2_1;
        android.widget.TextView v0_2 = ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.getVb()).ivBgAdd;
        android.content.Context v1 = this.requireContext();
        if (!android.text.TextUtils.isEmpty(this.b)) {
            v2_1 = com.yunke.home.R$string.change_paster_bg;
        } else {
            v2_1 = com.yunke.home.R$string.add_paster_bg;
        }
        v0_2.setText(v1.getString(v2_1));
        return;
    }

    public final void R(android.view.View p6)
    {
        Object[] v0_9 = ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.getVb()).ivBgReal.getBitmap();
        if (v0_9 != null) {
            String v1_0 = android.graphics.Bitmap.createBitmap(v0_9.getWidth(), v0_9.getHeight(), android.graphics.Bitmap$Config.ARGB_8888);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "createBitmap(...)");
            android.graphics.Canvas v2_3 = new android.graphics.Canvas(v1_0);
            v2_3.drawBitmap(v0_9, 0, 0, 0);
            p6.draw(v2_3);
            timber.log.Timber$a v6_1 = this.d0(v1_0);
            if (v6_1 != null) {
                Object[] v0_2 = v6_1.getAbsolutePath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "getAbsolutePath(...)");
                this.h = v0_2;
                timber.log.Timber$a v6_2 = v6_1.getName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "getName(...)");
                this.i = v6_2;
                String v5_1 = this.h;
                Object[] v0_6 = new StringBuilder();
                v0_6.append("paster--json");
                v0_6.append(v5_1);
                v0_6.append(" ");
                Object[] v0_8 = new Object[0];
                timber.log.Timber.a.a(v0_6.toString(), v0_8);
            }
        }
        return;
    }

    public final void S(android.view.View p4)
    {
        String v0_3 = android.graphics.Bitmap.createBitmap(p4.getWidth(), p4.getHeight(), android.graphics.Bitmap$Config.ARGB_8888);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "createBitmap(...)");
        p4.draw(new android.graphics.Canvas(v0_3));
        String v4_1 = this.d0(v0_3);
        if (v4_1 != null) {
            String v0_1 = v4_1.getAbsolutePath();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getAbsolutePath(...)");
            this.f = v0_1;
            String v4_2 = v4_1.getName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "getName(...)");
            this.g = v4_2;
        }
        return;
    }

    public final void U(boolean p5)
    {
        int v3_0;
        com.yunke.home.view.stickerlibrary.c.d().b();
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.getVb()).sticker.invalidate();
        android.widget.ImageView v0_21 = this.getVb();
        int v1 = 0;
        if (p5) {
            v3_0 = 0;
        } else {
            v3_0 = 8;
        }
        int v3_1;
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) v0_21).clAddBg.setVisibility(v3_0);
        android.widget.ImageView v0_3 = this.getVb();
        if (p5) {
            v3_1 = 0;
        } else {
            v3_1 = 8;
        }
        int v3_2;
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) v0_3).clAddPaster.setVisibility(v3_1);
        android.widget.ImageView v0_6 = this.getVb();
        if (p5) {
            v3_2 = 0;
        } else {
            v3_2 = 8;
        }
        int v3_3;
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) v0_6).clChangePhoto.setVisibility(v3_2);
        android.widget.ImageView v0_9 = this.getVb();
        if (p5) {
            v3_3 = 0;
        } else {
            v3_3 = 8;
        }
        int v3_4;
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) v0_9).clBottom.setVisibility(v3_3);
        android.widget.ImageView v0_13 = this.getVb();
        if (p5) {
            v3_4 = 0;
        } else {
            v3_4 = 8;
        }
        int v3_7;
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) v0_13).ivClose.setVisibility(v3_4);
        if (!android.text.TextUtils.isEmpty(this.b)) {
            v3_7 = 0;
        } else {
            v3_7 = 8;
        }
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.getVb()).ivDelBg.setVisibility(v3_7);
        android.widget.ImageView v4_1 = this.getVb();
        if (!p5) {
            v1 = 8;
        }
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) v4_1).ivDelBg.setVisibility(v1);
        return;
    }

    public final java.io.File d0(android.graphics.Bitmap p6)
    {
        int v5_3 = this.requireContext().getExternalFilesDir(android.os.Environment.DIRECTORY_PICTURES);
        java.io.FileOutputStream v1_4 = System.currentTimeMillis();
        int v3_2 = new StringBuilder();
        v3_2.append("image_");
        v3_2.append(v1_4);
        v3_2.append(".png");
        Throwable v0_0 = new java.io.File(v5_3, v3_2.toString());
        try {
            java.io.FileOutputStream v1_3 = new java.io.FileOutputStream(v0_0);
            try {
                p6.compress(android.graphics.Bitmap$CompressFormat.PNG, 100, v1_3);
            } catch (Throwable v6_1) {
                try {
                    throw v6_1;
                } catch (Throwable v0_2) {
                    kotlin.io.b.a(v1_3, v6_1);
                    throw v0_2;
                }
            }
            kotlin.io.b.a(v1_3, 0);
            return v0_0;
        } catch (Throwable v6_2) {
            v6_2.printStackTrace();
            return 0;
        }
    }

    public final void e0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.l = p2;
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        int v2_2;
        super.onCreate(p2);
        int v2_1 = this.getArguments();
        if (v2_1 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = ((com.yunke.home.model.db.table.PasterMaterialEntity) v2_1.getParcelable("DATA"));
        }
        this.j = v2_2;
        com.yunke.base.YKAppContext.Companion.getContext().getLiveService().dismissDebugWindowOneTime();
        return;
    }

    public void onDestroy()
    {
        com.yunke.base.YKAppContext.Companion.getContext().getLiveService().showDebugWindowIfNeed();
        super.onDestroy();
        return;
    }

    public void onDestroyView()
    {
        super.onDestroyView();
        com.yunke.home.view.stickerlibrary.c.d().h();
        int v1_1 = this.k;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cameraPreviewUtil");
            v1_1 = 0;
        }
        v1_1.e();
        return;
    }

    public void onPause()
    {
        super.onPause();
        int v0_1 = this.k;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cameraPreviewUtil");
            v0_1 = 0;
        }
        v0_1.e();
        return;
    }

    public void onResume()
    {
        super.onResume();
        int v0_1 = this.k;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("cameraPreviewUtil");
            v0_1 = 0;
        }
        v0_1.g();
        return;
    }

    public void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        super.onViewCreated(p3, p4);
        this.g0();
        android.content.Context v4_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "requireContext(...)");
        androidx.camera.view.PreviewView v0_3 = ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.getVb()).ivBgReal;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "ivBgReal");
        com.yunke.home.model.db.table.PasterMaterialEntity v3_1 = new com.yunke.home.ui.pasterbank.add.local.k(v4_1, v0_3, this);
        this.k = v3_1;
        v3_1.g();
        this.initView();
        if (this.j != null) {
            this.f0();
        }
        return;
    }
}
