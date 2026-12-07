package com.yunke.home.ui.pasterbank.add.local.detail;
public final class AddPasterDetailsFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment$Companion Companion;
    public boolean a;
    public String b;
    public String c;
    public String d;
    public String e;
    public com.yunke.home.model.db.table.PasterMaterialEntity f;
    public String g;

    static AddPasterDetailsFragment()
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.Companion = new com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment$Companion(0);
        return;
    }

    public AddPasterDetailsFragment()
    {
        this.a = 1;
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.g = "";
        return;
    }

    public static synthetic void A(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.f0(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.g0(p0, p1);
        return;
    }

    public static synthetic void C(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.Z(p0, p1);
        return;
    }

    public static synthetic void D(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.b0(p0, p1);
        return;
    }

    public static synthetic void E(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.d0(p0, p1);
        return;
    }

    public static synthetic void F(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.c0(p0, p1);
        return;
    }

    public static synthetic void G(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.Y(p0, p1);
        return;
    }

    public static synthetic void H(android.view.View p0)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.W(p0);
        return;
    }

    public static synthetic void I(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.a0(p0, p1);
        return;
    }

    public static synthetic void J(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.e0(p0, p1);
        return;
    }

    public static final synthetic String K(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0)
    {
        return p0.b;
    }

    public static final synthetic String L(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0)
    {
        return p0.d;
    }

    public static final synthetic void M(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0)
    {
        p0.h0();
        return;
    }

    public static final synthetic void N(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, String p1)
    {
        p0.b = p1;
        return;
    }

    public static final synthetic void O(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, String p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void P(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, String p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void Q(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, String p1)
    {
        p0.e = p1;
        return;
    }

    private final void R()
    {
        int v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        String v2_2 = this.getString(com.yunke.home.R$string.dialog_back_page_title);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getString(...)");
        String v4_1 = this.getString(com.yunke.home.R$string.dialog_content_no_save);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getString(...)");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_3, v2_2, v4_1);
        v0_1.S(new com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment$a(this));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    public static final void W(android.view.View p0)
    {
        return;
    }

    public static final void X(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) p0.getVb()).flReal.bringToFront();
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) p0.getVb()).flReal.invalidate();
        return;
    }

    public static final void Y(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) p0.getVb()).ivBgBg.bringToFront();
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) p0.getVb()).ivBgBg.invalidate();
        return;
    }

    public static final void Z(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (!android.text.TextUtils.isEmpty(p0.d)) {
            ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) p0.getVb()).ivContent.setEditable(1);
            return;
        } else {
            return;
        }
    }

    public static final void a0(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) p1.getVb()).ivContent.setEditable(0);
        android.text.TextUtils.isEmpty(p1.b);
        return;
    }

    public static final void b0(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.R();
        return;
    }

    public static final void c0(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.h0();
        return;
    }

    public static final void d0(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.V();
        return;
    }

    public static final void e0(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        j1.f.c(p1).e(k1.d.c()).h(1).c(0).a(0).g(l2.a.g()).forResult(new com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment$c(p1));
        return;
    }

    public static final void f0(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        j1.f.c(p1).e(k1.d.c()).h(1).c(0).a(0).g(l2.a.g()).forResult(new com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment$d(p1));
        return;
    }

    public static final void g0(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) p0.getVb()).ivContent.bringToFront();
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) p0.getVb()).ivContent.invalidate();
        return;
    }

    private final void h0()
    {
        if ((this.f != null) || (!android.text.TextUtils.isEmpty(this.g))) {
            androidx.fragment.app.FragmentActivity v1_5 = this.f;
            if (v1_5 != null) {
                if (v1_5 != null) {
                    v1_5.setFileBgPath(this.b);
                    v1_5.setFileBgName(this.c);
                    v1_5.setFileContentPath(this.d);
                    v1_5.setFileContentName(this.e);
                    v1_5.setMaterialPasterCount(this.T());
                    v1_5.setMaterialJson(this.U());
                }
                androidx.fragment.app.FragmentActivity v1_1 = this.requireActivity();
                android.content.Intent v4_7 = new android.content.Intent();
                v4_7.putExtra("pasterMaterial", this.f);
                v1_1.setResult(-1, v4_7);
            } else {
                androidx.fragment.app.FragmentActivity v1_3 = this.requireActivity();
                android.content.Intent v4_9 = new android.content.Intent();
                com.yunke.home.model.db.table.PasterMaterialEntity v5_2 = new com.yunke.home.model.db.table.PasterMaterialEntity(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 262143, 0);
                v5_2.setFileBgPath(this.b);
                v5_2.setFileBgName(this.c);
                v5_2.setFileContentPath(this.d);
                v5_2.setFileContentName(this.e);
                v5_2.setMaterialPasterCount(this.T());
                v5_2.setPasterName(this.g);
                v5_2.setMaterialJson(this.U());
                android.content.Intent vtmp5 = v4_9.putExtra("pasterMaterial", v5_2);
                v1_3.setResult(-1, v4_9);
            }
            this.requireActivity().finish();
            return;
        } else {
            this.S();
            return;
        }
    }

    private final void initView()
    {
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.getVb()).ivContent.setEditable(0);
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.getVb()).ivChangePhotoShow02.setOnClickListener(new v2.a());
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.getVb()).ivChangeBigShow01.setOnClickListener(new v2.d(this));
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.getVb()).ivChangeBigShow02.setOnClickListener(new v2.e(this));
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.getVb()).ivClose.setOnClickListener(new v2.f(this));
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.getVb()).tvAdd.setOnClickListener(new v2.g(this));
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.getVb()).tvPreview.setOnClickListener(new v2.h(this));
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.getVb()).ivChangeImgShow01.setOnClickListener(new v2.i(this));
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.getVb()).ivChangeImgShow03.setOnClickListener(new v2.j(this));
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.getVb()).ivChangeSortShow01.setOnClickListener(new v2.k(this));
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.getVb()).ivChangeSortShow02.setOnClickListener(new v2.b(this));
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.getVb()).ivChangeSortShow03.setOnClickListener(new v2.c(this));
        return;
    }

    private final void k0()
    {
        return;
    }

    public static synthetic void z(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.X(p0, p1);
        return;
    }

    public final void S()
    {
        int v1_4 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireContext(...)");
        com.yunke.home.ui.dialog.ChangeNameDialog v0_1 = new com.yunke.home.ui.dialog.ChangeNameDialog(v1_4, "", 0, 4, 0);
        v0_1.T(new com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment$b(this));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    public final int T()
    {
        int v0_2 = (android.text.TextUtils.isEmpty(this.b) ^ 1);
        if (!android.text.TextUtils.isEmpty(this.d)) {
            v0_2++;
        }
        return v0_2;
    }

    public final String U()
    {
        if ((!android.text.TextUtils.isEmpty(this.d)) || (!android.text.TextUtils.isEmpty(this.b))) {
            String v0_2;
            if (android.text.TextUtils.isEmpty(this.d)) {
                v0_2 = 0;
            } else {
                String v6_4 = ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.getVb()).ivContent.getCoordinates();
                v0_2 = new com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO(v6_4[0], v6_4[1], v6_4[2], v6_4[3]);
            }
            String v6_6 = new com.yunke.home.model.vo.ShowPasterDetailsVO;
            v6_6(0, v0_2, 0);
            String v6_7 = com.blankj.utilcode.util.i.g(v6_6);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_7, "toJson(...)");
            return v6_7;
        } else {
            return "";
        }
    }

    public final void V()
    {
        boolean v1_0;
        this.a = (this.a ^ 1);
        boolean v0_9 = this.getVb();
        int v2 = 8;
        if (this.a) {
            v1_0 = 0;
        } else {
            v1_0 = 8;
        }
        boolean v1_2;
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) v0_9).clTopSetting.setVisibility(v1_0);
        boolean v0_2 = this.getVb();
        if (this.a) {
            v1_2 = 0;
        } else {
            v1_2 = 8;
        }
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) v0_2).clBottom.setVisibility(v1_2);
        boolean v0_5 = this.getVb();
        if (this.a) {
            v2 = 0;
        }
        ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) v0_5).ivClose.setVisibility(v2);
        if (!this.a) {
            ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.getVb()).ivContent.setEditable(0);
            return;
        } else {
            return;
        }
    }

    public final void i0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.g = p2;
        return;
    }

    public final void j0()
    {
        com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO v0_0 = this.f;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        this.b = v0_0.getFileBgPath();
        com.bumptech.glide.Glide.with(this.requireContext()).load(this.b).into(((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.getVb()).ivBgBg);
        com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO v0_2 = this.f;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
        com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO v0_3 = v0_2.getMaterialJson();
        com.yunke.home.ui.pasterbank.add.local.detail.DraggableResizableImageView v2_1 = new StringBuilder();
        v2_1.append("paster--json1");
        v2_1.append(v0_3);
        v2_1.append(" ");
        String v3_3 = new Object[0];
        timber.log.Timber.a.a(v2_1.toString(), v3_3);
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO v0_5 = new com.google.gson.Gson().fromJson(v0_3, com.yunke.home.model.vo.ShowPasterDetailsVO);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "fromJson(...)");
            com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO v0_6 = ((com.yunke.home.model.vo.ShowPasterDetailsVO) v0_5);
            v0_6.getPhotoCoordinates();
            com.yunke.home.model.vo.ShowPasterDetailsCoordinatesVO v0_7 = v0_6.getContentCoordinates();
            if (v0_7 != null) {
                com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding v1_8 = this.f;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_8);
                this.d = v1_8.getFileBgPath();
                ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.getVb()).ivContent.n(this.d, v0_7.getLeft(), v0_7.getTop(), v0_7.getRight(), v0_7.getBottom());
            }
        }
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
        this.f = v2_2;
        return;
    }

    public void onDestroyView()
    {
        super.onDestroyView();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.k0();
        this.initView();
        if (this.f != null) {
            this.j0();
        }
        return;
    }
}
