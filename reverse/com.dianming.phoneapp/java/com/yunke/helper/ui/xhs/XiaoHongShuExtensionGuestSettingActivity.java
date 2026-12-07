package com.yunke.helper.ui.xhs;
public final class XiaoHongShuExtensionGuestSettingActivity extends com.yunke.helper.ui.base.BaseActivity {
    public static final int q = 8;
    private final String a;
    private com.yunke.helper.ui.databinding.ActivityXhsSettingExtensionGuestBinding b;
    private final kotlin.Lazy c;
    private final kotlin.Lazy d;
    private com.yunke.repository.model.TiktokTaskConfigModel e;
    private final int f;
    private final java.util.List g;
    private final java.util.List h;
    private int i;
    private int j;
    private boolean k;
    private boolean l;
    private String m;
    private java.util.ArrayList n;
    private final android.view.View$OnClickListener o;
    private final android.view.View$OnClickListener p;

    static XiaoHongShuExtensionGuestSettingActivity()
    {
        return;
    }

    public XiaoHongShuExtensionGuestSettingActivity()
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity v0_1 = ;
v0_1.a = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.getSimpleName();
        v0_1.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM), new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$special$$inlined$viewModels$default$2(v0_1), new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$special$$inlined$viewModels$default$1(v0_1), new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$special$$inlined$viewModels$default$3(0, v0_1));
        v0_1.d = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel), new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$special$$inlined$viewModels$default$5(v0_1), new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$special$$inlined$viewModels$default$4(v0_1), new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$special$$inlined$viewModels$default$6(0, v0_1));
        v0_1.e = new com.yunke.repository.model.TiktokTaskConfigModel(0, 0, 0, 0, 0, 0, 0, 0, "4", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -257, 262143, 0);
        v0_1.f = 4;
        v0_1.g = new java.util.ArrayList();
        v0_1.h = new java.util.ArrayList();
        v0_1.i = -1;
        v0_1.j = -1;
        v0_1.k = 1;
        v0_1.m = com.yunke.login.l0.C().userType;
        v0_1.o = new com.yunke.helper.ui.xhs.w(v0_1);
        v0_1.p = new com.yunke.helper.ui.xhs.x(v0_1);
        return;
    }

    private static final void A0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.T0();
        return;
    }

    private static final void B0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.U0();
        return;
    }

    private static final void C0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.e.setSkipAuthorSwitch(p2);
        return;
    }

    private static final void D0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.e.setFilterExecutedSwitch(p2);
        return;
    }

    private static final void E0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.e.setFilterAdsSponsor(p2);
        return;
    }

    private static final void F0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p3, android.widget.CompoundButton p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.helper.ui.databinding.ActivityXhsSettingExtensionGuestBinding v0 = 0;
        if (p5 == null) {
            p3.e.setFollowerMinSwitch(0);
            com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView v3_4 = p3.b;
            if (v3_4 != null) {
                v0 = v3_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0.chooseFansView.setVisibility(8);
            return;
        } else {
            p3.e.setFollowerMinSwitch(1);
            com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView v3_2 = p3.b;
            if (v3_2 != null) {
                v0 = v3_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0.chooseFansView.setVisibility(0);
            return;
        }
    }

    private static final void G0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p3, android.widget.CompoundButton p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.helper.ui.databinding.ActivityXhsSettingExtensionGuestBinding v0 = 0;
        if (p5 == null) {
            p3.e.setAgeGroupSwitch(0);
            com.yunke.helper.ui.materialHome.view.TiktokChooseAgeView v3_4 = p3.b;
            if (v3_4 != null) {
                v0 = v3_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0.ageView.setVisibility(8);
            return;
        } else {
            p3.e.setAgeGroupSwitch(1);
            com.yunke.helper.ui.materialHome.view.TiktokChooseAgeView v3_2 = p3.b;
            if (v3_2 != null) {
                v0 = v3_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0.ageView.setVisibility(0);
            return;
        }
    }

    private static final void H0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.c1();
        return;
    }

    private static final void I0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.h1();
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.I0(p0, p1);
        return;
    }

    private static final void J0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        String v2_2 = p1.b;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        p1.L0("1", v2_2.etStatusIndustry.getText().toString());
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.X0(p0, p1, p2);
        return;
    }

    private final void K0()
    {
        this.S0().l().observe(this, new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$bindLiveData$1(this)));
        this.S0().k().observe(this, new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$bindLiveData$2(this)));
        this.S0().h().observe(this, new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$bindLiveData$3(this)));
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.b1(p0, p1);
        return;
    }

    private final void L0(String p3, String p4)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog v1_0 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(this).M(v1_0).N(v1_0).r(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog(this, p3, p4).d0(new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$chooseDialog$1(this))).P();
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.w0(p0, p1);
        return;
    }

    private final void M0()
    {
        java.util.List v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tflCommentFilterWords.getAdapter().e();
        java.util.List v0_8 = this.g;
        com.yunke.repository.model.TiktokTaskConfigModel v1_1 = new java.util.ArrayList();
        java.util.List v0_1 = v0_8.iterator();
        while (v0_1.hasNext()) {
            String v2_7 = v0_1.next();
            boolean v3_1 = ((com.yunke.repository.db.table.TokerTiktokLabelModel) v2_7);
            if ((v3_1.isChoose()) && (!kotlin.jvm.internal.Intrinsics.areEqual(v3_1.getName(), "add"))) {
                v1_1.add(v2_7);
            }
        }
        java.util.List v0_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_1, 10));
        com.yunke.repository.model.TiktokTaskConfigModel v1_2 = v1_1.iterator();
        while (v1_2.hasNext()) {
            v0_4.add(((com.yunke.repository.db.table.TokerTiktokLabelModel) v1_2.next()).getName());
        }
        this.e.setKeywords(kotlin.collections.CollectionsKt.toMutableList(v0_4));
        return;
    }

    public static synthetic void N(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.A0(p0, p1);
        return;
    }

    private static final void N0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.e1(p2.getId());
        return;
    }

    public static synthetic void O(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.F0(p0, p1, p2);
        return;
    }

    private final com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel O0()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel) this.d.getValue());
    }

    public static synthetic void P(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.x0(p0, p1);
        return;
    }

    private final java.util.ArrayList P0(java.util.ArrayList p5)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            boolean v1_0 = ((com.yunke.common.net.entity.WxzTreeEntity) v5_1.next());
            com.yunke.common.net.request.DoMansElementBody v2_1 = new com.yunke.common.net.request.DoMansElementBody();
            v2_1.setId(v1_0.getId());
            v2_1.setPid(v1_0.getPid());
            v2_1.setName(v1_0.getName());
            v2_1.setDept(v1_0.isDept());
            v0_1.add(v2_1);
        }
        return v0_1;
    }

    public static synthetic void Q(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.N0(p0, p1);
        return;
    }

    public static synthetic void R(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.H0(p0, p1);
        return;
    }

    public static synthetic void S(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.V0(p0, p1);
        return;
    }

    private final com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM S0()
    {
        return ((com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM) this.c.getValue());
    }

    public static synthetic void T(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.z0(p0);
        return;
    }

    private final void T0()
    {
        com.lxj.xpopup.core.BasePopupView v0_1 = new com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment(this);
        v0_1.e0(String.valueOf(this.f));
        v0_1.a0(this.g);
        v0_1.k0(new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$initDialog$1(this));
        int v2_0 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(this).M(v2_0).j0(v2_0).H(0).d0(0).r(v0_1).P();
        return;
    }

    public static synthetic void U(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.B0(p0, p1);
        return;
    }

    private final void U0()
    {
        com.lxj.xpopup.core.BasePopupView v0_1 = new com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment(this);
        v0_1.g0(String.valueOf(this.f), this);
        v0_1.c0(this.h);
        v0_1.l0(new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$initPositionDialog$1(this));
        int v2_0 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(this).M(v2_0).j0(v2_0).H(0).d0(0).r(v0_1).P();
        return;
    }

    public static synthetic void V(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.y0(p0, p1);
        return;
    }

    private static final void V0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        int v4_2 = p3.b;
        com.yunke.helper.ui.databinding.ActivityXhsSettingExtensionGuestBinding v0 = 0;
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        v4_2.sendPrivateMsgTypeRadio.setChecked(1);
        android.widget.RadioButton v3_1 = p3.b;
        if (v3_1 != null) {
            v0 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0.sendCommentTypeRadio.setChecked(0);
        return;
    }

    public static synthetic void W(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.G0(p0, p1, p2);
        return;
    }

    private static final void W0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        int v4_2 = p3.b;
        com.yunke.helper.ui.databinding.ActivityXhsSettingExtensionGuestBinding v0 = 0;
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        v4_2.sendCommentTypeRadio.setChecked(1);
        android.widget.RadioButton v3_1 = p3.b;
        if (v3_1 != null) {
            v0 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0.sendPrivateMsgTypeRadio.setChecked(0);
        return;
    }

    public static synthetic void X(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.C0(p0, p1, p2);
        return;
    }

    private static final void X0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p4 != null) {
            int v3_2 = p2.b;
            com.yunke.helper.ui.databinding.ActivityXhsSettingExtensionGuestBinding v4_1 = 0;
            if (v3_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_2 = 0;
            }
            v3_2.sendCommentTypeRadio.setChecked(1);
            android.widget.RadioButton v2_1 = p2.b;
            if (v2_1 != null) {
                v4_1 = v2_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v4_1.sendPrivateMsgTypeRadio.setChecked(0);
        }
        return;
    }

    public static synthetic void Y(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.Y0(p0, p1, p2);
        return;
    }

    private static final void Y0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p4 != null) {
            int v3_2 = p2.b;
            com.yunke.helper.ui.databinding.ActivityXhsSettingExtensionGuestBinding v4_1 = 0;
            if (v3_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_2 = 0;
            }
            v3_2.sendPrivateMsgTypeRadio.setChecked(1);
            android.widget.RadioButton v2_1 = p2.b;
            if (v2_1 != null) {
                v4_1 = v2_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v4_1.sendCommentTypeRadio.setChecked(0);
        }
        return;
    }

    public static synthetic void Z(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.J0(p0, p1);
        return;
    }

    private final void Z0()
    {
        java.util.List v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tflPositionFilterWords.getAdapter().e();
        java.util.List v0_8 = this.h;
        com.yunke.repository.model.TiktokTaskConfigModel v1_1 = new java.util.ArrayList();
        java.util.List v0_1 = v0_8.iterator();
        while (v0_1.hasNext()) {
            String v2_7 = v0_1.next();
            boolean v3_1 = ((com.yunke.repository.db.table.TokerTiktokLabelModel) v2_7);
            if ((v3_1.isChoose()) && (!kotlin.jvm.internal.Intrinsics.areEqual(v3_1.getName(), "add"))) {
                v1_1.add(v2_7);
            }
        }
        java.util.List v0_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_1, 10));
        com.yunke.repository.model.TiktokTaskConfigModel v1_2 = v1_1.iterator();
        while (v1_2.hasNext()) {
            v0_4.add(((com.yunke.repository.db.table.TokerTiktokLabelModel) v1_2.next()).getName());
        }
        this.e.setLocations(kotlin.collections.CollectionsKt.toMutableList(v0_4));
        return;
    }

    public static synthetic void a0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.E0(p0, p1, p2);
        return;
    }

    private final void a1()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.b;
        com.yunke.helper.ui.databinding.ActivityXhsSettingExtensionGuestBinding v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.graphics.drawable.Drawable v3_0;
        if (this.k) {
            v3_0 = "收起";
        } else {
            v3_0 = "展开";
        }
        v0_0.tvSettingBtn.setText(v3_0);
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        android.graphics.drawable.Drawable v3_2;
        if (!this.k) {
            v3_2 = 2131232523;
        } else {
            v3_2 = 2131232525;
        }
        v0_1.tvSettingBtn.setCompoundDrawablesWithIntrinsicBounds(0, 0, androidx.core.content.ContextCompat.getDrawable(this, v3_2), 0);
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.b;
        if (v0_3 != null) {
            v2 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v1_2;
        if (this.k) {
            v1_2 = 0;
        } else {
            v1_2 = 8;
        }
        v2.clSettingContent.setVisibility(v1_2);
        return;
    }

    public static synthetic void b0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.D0(p0, p1, p2);
        return;
    }

    private static final void b1(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.f1(p2.getId());
        return;
    }

    public static synthetic void c0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.W0(p0, p1);
        return;
    }

    private final boolean c1()
    {
        String v0_0 = this.e;
        int v1_0 = this.b;
        String v2_0 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        v0_0.setCommentSwitch(v1_0.sendCommentTypeRadio.isChecked());
        String v0_4 = this.e;
        int v1_7 = this.b;
        if (v1_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_7 = 0;
        }
        v0_4.setDirectMsgSwitch(v1_7.sendPrivateMsgTypeRadio.isChecked());
        String v0_19 = this.b;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        String v0_32 = v0_19.typeChooseCommentView.getContentList();
        int v1_23 = new java.util.ArrayList();
        if (this.e.getCommentSwitch() != 1) {
            if (this.e.getDirectMsgSwitch() == 1) {
                this.e.setCommentAiSwitch(0);
                int v4_19 = this.e;
                boolean v9_10 = this.b;
                if (!v9_10) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_10 = 0;
                }
                v4_19.setDirectMsgAiSwitch(v9_10.typeChooseCommentView.getChooseId());
                if ((this.e.getDirectMsgAiSwitch() == 2) || (!v0_32.isEmpty())) {
                    v1_23.addAll(v0_32);
                    this.e.setDirectMsgs(v1_23);
                } else {
                    com.yunke.helper.utils.AiDialogUtil.a.a(this, "请输入发送内容");
                    return 0;
                }
            }
        } else {
            int v4_23 = this.e;
            boolean v9_14 = this.b;
            if (!v9_14) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v9_14 = 0;
            }
            v4_23.setCommentAiSwitch(v9_14.typeChooseCommentView.getChooseId());
            this.e.setDirectMsgAiSwitch(0);
            if ((this.e.getCommentAiSwitch() == 2) || (!v0_32.isEmpty())) {
                v1_23.addAll(v0_32);
                this.e.setComments(v1_23);
            } else {
                com.yunke.helper.utils.AiDialogUtil.a.a(this, "请输入发送内容");
                return 0;
            }
        }
        if ((this.e.getCommentSwitch() != 0) || (this.e.getDirectMsgSwitch() != 0)) {
            String v0_87 = this.b;
            if (v0_87 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_87 = 0;
            }
            String v0_2 = v0_87.etIndustry.getText().toString();
            if (v0_2.length() != 0) {
                this.e.setIndustry(v0_2);
                this.e.setPublicationDay(this.i);
                String v0_5 = this.e;
                int v1_4 = this.b;
                if (v1_4 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_4 = 0;
                }
                v0_5.setIdentity(v1_4.etStatusIndustry.getText().toString());
                String v0_6 = this.e;
                int v1_9 = this.b;
                if (v1_9 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_9 = 0;
                }
                v0_6.setStyle(v1_9.etCommunicationStyleIndustry.getText().toString());
                if ((this.e.getCommentSwitch() != 0) || (this.e.getDirectMsgSwitch() != 0)) {
                    String v0_11 = this.g;
                    if ((v0_11 == null) || (!v0_11.isEmpty())) {
                        String v0_12 = v0_11.iterator();
                        while (v0_12.hasNext()) {
                            int v1_16 = ((com.yunke.repository.db.table.TokerTiktokLabelModel) v0_12.next());
                            if ((v1_16.isChoose()) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_16.getName(), "add"))) {
                                String v0_13 = this.h;
                                if ((v0_13 == null) || (!v0_13.isEmpty())) {
                                    String v0_14 = v0_13.iterator();
                                    while (v0_14.hasNext()) {
                                        String v5_3 = ((com.yunke.repository.db.table.TokerTiktokLabelModel) v0_14.next());
                                        if ((v5_3.isChoose()) && (!kotlin.jvm.internal.Intrinsics.areEqual(v5_3.getName(), "add"))) {
                                            String v0_15 = this.h;
                                            String v5_7 = new java.util.ArrayList();
                                            String v0_16 = v0_15.iterator();
                                            while (v0_16.hasNext()) {
                                                boolean v9_7 = v0_16.next();
                                                boolean v10_1 = ((com.yunke.repository.db.table.TokerTiktokLabelModel) v9_7);
                                                if ((v10_1.isChoose()) && (!kotlin.jvm.internal.Intrinsics.areEqual(v10_1.getName(), "add"))) {
                                                    v5_7.add(v9_7);
                                                }
                                            }
                                            String v0_18 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v5_7, 10));
                                            String v5_8 = v5_7.iterator();
                                            while (v5_8.hasNext()) {
                                                v0_18.add(((com.yunke.repository.db.table.TokerTiktokLabelModel) v5_8.next()).getName());
                                            }
                                            this.e.setLocations(kotlin.collections.CollectionsKt.toMutableList(v0_18));
                                        }
                                    }
                                    this.e.setLocations(new java.util.ArrayList());
                                }
                                String v0_22 = this.g;
                                String v5_13 = new java.util.ArrayList();
                                String v0_23 = v0_22.iterator();
                                while (v0_23.hasNext()) {
                                    boolean v9_11 = v0_23.next();
                                    boolean v10_5 = ((com.yunke.repository.db.table.TokerTiktokLabelModel) v9_11);
                                    if ((v10_5.isChoose()) && (!kotlin.jvm.internal.Intrinsics.areEqual(v10_5.getName(), "add"))) {
                                        v5_13.add(v9_11);
                                    }
                                }
                                String v0_26 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v5_13, 10));
                                int v4_3 = v5_13.iterator();
                                while (v4_3.hasNext()) {
                                    v0_26.add(((com.yunke.repository.db.table.TokerTiktokLabelModel) v4_3.next()).getName());
                                }
                                this.e.setKeywords(kotlin.collections.CollectionsKt.toMutableList(v0_26));
                                this.e.setCommentDay(this.j);
                                String v0_29 = this.b;
                                if (v0_29 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v0_29 = 0;
                                }
                                String v0_33 = v0_29.etLookTime1.getText().toString();
                                int v4_6 = this.b;
                                if (v4_6 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v4_6 = 0;
                                }
                                String v0_34;
                                int v4_9 = v4_6.etLookTime2.getText().toString();
                                String v5_15 = this.e;
                                if (!android.text.TextUtils.isEmpty(v0_33)) {
                                    v0_34 = Integer.parseInt(v0_33);
                                } else {
                                    v0_34 = 1;
                                }
                                int v4_10;
                                v5_15.setExecuteFrequencyMin(v0_34);
                                String v0_35 = this.e;
                                if (!android.text.TextUtils.isEmpty(v4_9)) {
                                    v4_10 = Integer.parseInt(v4_9);
                                } else {
                                    v4_10 = 2;
                                }
                                v0_35.setExecuteFrequencyMax(v4_10);
                                if (this.e.getExecuteFrequencyMin() <= 9) {
                                    if (this.e.getExecuteFrequencyMax() <= 10) {
                                        if (this.e.getExecuteFrequencyMax() > this.e.getExecuteFrequencyMin()) {
                                            String v0_42 = this.e;
                                            int v1_26 = this.b;
                                            if (v1_26 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_26 = 0;
                                            }
                                            v0_42.setSex(v1_26.clAddWomanOrMan.e(0));
                                            String v0_43 = this.e;
                                            int v1_29 = this.b;
                                            if (v1_29 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_29 = 0;
                                            }
                                            v0_43.setSearchContentType(v1_29.clAddTypeSearch.getChooseId());
                                            String v0_44 = this.e;
                                            int v1_32 = this.b;
                                            if (v1_32 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_32 = 0;
                                            }
                                            v0_44.setLikeFrequency(v1_32.clClickFrequency.e(1));
                                            String v0_45 = this.e;
                                            int v1_35 = this.b;
                                            if (v1_35 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_35 = 0;
                                            }
                                            v0_45.setReplyFrequency(v1_35.clReplyFrequency.e(2));
                                            String v0_46 = this.e;
                                            int v1_38 = this.b;
                                            if (v1_38 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_38 = 0;
                                            }
                                            v0_46.setMessageFrequency(v1_38.clPrivateLetterFrequency.e(3));
                                            String v0_47 = this.e;
                                            int v1_41 = this.b;
                                            if (v1_41 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_41 = 0;
                                            }
                                            v0_47.setFollowFrequency(v1_41.clFollowFrequency.e(4));
                                            String v0_48 = this.e;
                                            int v1_44 = this.b;
                                            if (v1_44 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_44 = 0;
                                            }
                                            v0_48.setFollowMax(v1_44.viewSettingOneNumber.getChooseId());
                                            if (this.e.getFollowerMinSwitch() != 0) {
                                                String v0_51 = this.e;
                                                int v1_47 = this.b;
                                                if (v1_47 == 0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v1_47 = 0;
                                                }
                                                v0_51.setFollowerMin(v1_47.chooseFansView.getChooseId());
                                            } else {
                                                this.e.setFollowerMin(0);
                                            }
                                            if (this.e.getAgeGroupSwitch() != 0) {
                                                String v0_55 = this.e;
                                                int v1_50 = this.b;
                                                if (v1_50 == 0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v1_50 = 0;
                                                }
                                                v0_55.setAgeGroupMin(v1_50.ageView.getMinAge());
                                                String v0_56 = this.e;
                                                int v1_53 = this.b;
                                                if (v1_53 != 0) {
                                                    v2_0 = v1_53;
                                                } else {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                }
                                                v0_56.setAgeGroupMax(v2_0.ageView.getMaxAge());
                                            } else {
                                                this.e.setAgeGroupMin(18);
                                                this.e.setAgeGroupMax(60);
                                            }
                                            this.e.setType("4");
                                            if (this.l) {
                                                if ((kotlin.jvm.internal.Intrinsics.areEqual(this.m, "1")) || (kotlin.jvm.internal.Intrinsics.areEqual(this.m, "2"))) {
                                                    String v0_65 = this.n;
                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_65);
                                                    if (v0_65.isEmpty()) {
                                                        com.yunke.helper.util.f.a("执行人员不能为空");
                                                        return 0;
                                                    }
                                                }
                                                this.t0(this.e);
                                            } else {
                                                this.S0().p(this.e);
                                            }
                                            String v0_70 = this.e;
                                            int v1_63 = new StringBuilder();
                                            v1_63.append("configModel=");
                                            v1_63.append(v0_70);
                                            com.yunke.util.j.a("小红书拓客", v1_63.toString());
                                            return 1;
                                        } else {
                                            com.yunke.helper.utils.AiDialogUtil.a.a(this, "设置小于10分钟内的时间");
                                            return 0;
                                        }
                                    } else {
                                        com.yunke.helper.utils.AiDialogUtil.a.a(this, "请设置小于10分钟内的时间");
                                        return 0;
                                    }
                                } else {
                                    com.yunke.helper.utils.AiDialogUtil.a.a(this, "请设置小于10分钟内的时间");
                                    return 0;
                                }
                            }
                        }
                    }
                    com.yunke.helper.utils.AiDialogUtil.a.a(this, "请选择筛选词");
                    return 0;
                } else {
                    com.yunke.helper.utils.AiDialogUtil.a.a(this, "请选择回复形式");
                    return 0;
                }
            } else {
                com.yunke.helper.utils.AiDialogUtil.a.a(this, "请输获客行业");
                return 0;
            }
        } else {
            com.yunke.helper.utils.AiDialogUtil.a.a(this, "请选择发送私信或评论");
            return 0;
        }
    }

    public static final synthetic void d0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0)
    {
        p0.s0();
        return;
    }

    private final void d1(int p3, android.widget.RadioButton p4)
    {
        android.graphics.drawable.Drawable v3_1 = this.getResources().getDrawable(p3);
        v3_1.setBounds(0, 0, 50, 50);
        p4.setCompoundDrawables(v3_1, 0, 0, 0);
        return;
    }

    public static final synthetic void e0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0)
    {
        p0.u0();
        return;
    }

    private final void e1(int p10)
    {
        int v0_0 = this.b;
        java.util.List v1_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v0_3 = v0_0.clCommentTimeNoLimit;
        java.util.List v3_0 = this.b;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        java.util.List v3_1 = v3_0.clCommentTimeToday;
        int v4_0 = this.b;
        if (v4_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        int v4_1 = v4_0.clCommentTime3Day;
        int v5_1 = this.b;
        if (v5_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        int v5_2 = v5_1.clCommentTime7Day;
        int v6_5 = this.b;
        if (v6_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_5 = 0;
        }
        int v0_2 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v0_3, v3_1, v4_1, v5_2, v6_5.clCommentTime15Day}));
        java.util.List v3_2 = this.b;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        java.util.List v3_3 = v3_2.tvCommentTimeNoLimit;
        int v4_2 = this.b;
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        int v4_3 = v4_2.tvCommentTimeToday;
        int v5_3 = this.b;
        if (v5_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_3 = 0;
        }
        int v5_4 = v5_3.tvCommentTime3Day;
        int v6_7 = this.b;
        if (v6_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_7 = 0;
        }
        int v6_8 = v6_7.tvCommentTime7Day;
        android.widget.ImageView v7_6 = this.b;
        if (v7_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_6 = 0;
        }
        java.util.List v3_5 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v3_3, v4_3, v5_4, v6_8, v7_6.tvCommentTime15Day}));
        int v4_4 = this.b;
        if (v4_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        int v4_5 = v4_4.ivCommentTimeNoLimit;
        int v5_5 = this.b;
        if (v5_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_5 = 0;
        }
        int v5_6 = v5_5.ivCommentTimeToday;
        int v6_9 = this.b;
        if (v6_9 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_9 = 0;
        }
        int v6_10 = v6_9.ivCommentTime3Day;
        android.widget.ImageView v7_8 = this.b;
        if (v7_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_8 = 0;
        }
        android.widget.ImageView v7_9 = v7_8.ivCommentTime7Day;
        com.yunke.helper.ui.databinding.ActivityXhsSettingExtensionGuestBinding v8 = this.b;
        if (v8 != null) {
            v1_0 = v8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.List v1_3 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v4_5, v5_6, v6_10, v7_9, v1_0.ivCommentTime15Day}));
        int v2_1 = v0_2.size();
        int v5_0 = 0;
        while (v5_0 < v2_1) {
            int v6_2;
            if (((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v5_0)).getId() != p10) {
                v6_2 = 0;
            } else {
                int v6_3;
                if (v5_0 != 0) {
                    v6_3 = (v5_0 - 1);
                } else {
                    v6_3 = -1;
                }
                this.j = v6_3;
                v6_2 = 1;
            }
            int v6_4;
            ((androidx.constraintlayout.widget.ConstraintLayout) v0_2.get(v5_0)).setSelected(v6_2);
            ((android.widget.TextView) v3_5.get(v5_0)).setSelected(v6_2);
            android.widget.ImageView v7_4 = v1_3.get(v5_0);
            if (v6_2 == 0) {
                v6_4 = 8;
            } else {
                v6_4 = 0;
            }
            ((android.widget.ImageView) v7_4).setVisibility(v6_4);
            v5_0++;
        }
        this.e.setCommentDay(this.j);
        return;
    }

    public static final synthetic void f0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0)
    {
        p0.M0();
        return;
    }

    private final void f1(int p10)
    {
        String v0_0 = this.b;
        java.util.List v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v0_4 = v0_0.clNoLimit;
        java.util.List v3_0 = this.b;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        java.util.List v3_1 = v3_0.clToday;
        int v4_0 = this.b;
        if (v4_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        int v4_1 = v4_0.cl3Day;
        int v5_1 = this.b;
        if (v5_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        int v5_2 = v5_1.cl7Day;
        int v6_6 = this.b;
        if (v6_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_6 = 0;
        }
        String v0_3 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v0_4, v3_1, v4_1, v5_2, v6_6.cl15Day}));
        java.util.List v3_2 = this.b;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        java.util.List v3_3 = v3_2.tvNoLimit;
        int v4_2 = this.b;
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        int v4_3 = v4_2.tvToday;
        int v5_3 = this.b;
        if (v5_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_3 = 0;
        }
        int v5_4 = v5_3.tv3Day;
        int v6_8 = this.b;
        if (v6_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_8 = 0;
        }
        int v6_9 = v6_8.tv7Day;
        android.widget.ImageView v7_6 = this.b;
        if (v7_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_6 = 0;
        }
        java.util.List v3_5 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v3_3, v4_3, v5_4, v6_9, v7_6.tv15Day}));
        int v4_4 = this.b;
        if (v4_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        int v4_5 = v4_4.ivNoLimit;
        int v5_5 = this.b;
        if (v5_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_5 = 0;
        }
        int v5_6 = v5_5.ivToday;
        int v6_10 = this.b;
        if (v6_10 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_10 = 0;
        }
        int v6_11 = v6_10.iv3Day;
        android.widget.ImageView v7_8 = this.b;
        if (v7_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_8 = 0;
        }
        android.widget.ImageView v7_9 = v7_8.iv7Day;
        com.yunke.helper.ui.databinding.ActivityXhsSettingExtensionGuestBinding v8 = this.b;
        if (v8 != null) {
            v1_0 = v8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.List v1_3 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v4_5, v5_6, v6_11, v7_9, v1_0.iv15Day}));
        int v2_1 = v0_3.size();
        int v5_0 = 0;
        while (v5_0 < v2_1) {
            int v6_3;
            if (((androidx.constraintlayout.widget.ConstraintLayout) v0_3.get(v5_0)).getId() != p10) {
                v6_3 = 0;
            } else {
                int v6_4;
                if (v5_0 != 0) {
                    v6_4 = (v5_0 - 1);
                } else {
                    v6_4 = -1;
                }
                this.i = v6_4;
                v6_3 = 1;
            }
            int v6_5;
            ((androidx.constraintlayout.widget.ConstraintLayout) v0_3.get(v5_0)).setSelected(v6_3);
            ((android.widget.TextView) v3_5.get(v5_0)).setSelected(v6_3);
            android.widget.ImageView v7_4 = v1_3.get(v5_0);
            if (v6_3 == 0) {
                v6_5 = 8;
            } else {
                v6_5 = 0;
            }
            ((android.widget.ImageView) v7_4).setVisibility(v6_5);
            v5_0++;
        }
        this.e.setPublicationDay(this.i);
        com.yunke.util.j.a("小红书拓客", String.valueOf(this.i));
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityXhsSettingExtensionGuestBinding g0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0)
    {
        return p0.b;
    }

    public static final synthetic java.util.List h0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0)
    {
        return p0.g;
    }

    private final void h1()
    {
        android.content.Intent v0_1 = new android.content.Intent(this, com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity);
        v0_1.putExtra("showUser", 1);
        String v1_5 = this.n;
        if ((v1_5 != null) && (!v1_5.isEmpty())) {
            v0_1.putExtra("data", com.yunke.util.GsonUtils.a.d(this.n));
        }
        String v1_3 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
        if (v1_3 != null) {
            v1_3.c(v0_1, 0, new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$showTaskPeople$$inlined$forActivityResult$default$1(this));
            return;
        } else {
            return;
        }
    }

    public static final synthetic com.yunke.repository.model.TiktokTaskConfigModel i0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0)
    {
        return p0.e;
    }

    private final void initView()
    {
        com.zhy.view.flowlayout.TagFlowLayout v0_0 = this.b;
        java.util.List v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.slAiPrivateMsgType.setOnClickListener(new com.yunke.helper.ui.xhs.s(this));
        com.zhy.view.flowlayout.TagFlowLayout v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.slLoCommentType.setOnClickListener(new com.yunke.helper.ui.xhs.t(this));
        com.zhy.view.flowlayout.TagFlowLayout v0_15 = this.b;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.sendCommentTypeRadio.setOnCheckedChangeListener(new com.yunke.helper.ui.xhs.u(this));
        com.zhy.view.flowlayout.TagFlowLayout v0_17 = this.b;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.sendPrivateMsgTypeRadio.setOnCheckedChangeListener(new com.yunke.helper.ui.xhs.v(this));
        com.zhy.view.flowlayout.TagFlowLayout v0_19 = this.b;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        com.zhy.view.flowlayout.TagFlowLayout v0_20 = v0_19.sendCommentTypeRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_20, "binding.sendCommentTypeRadio");
        this.d1(2131232853, v0_20);
        com.zhy.view.flowlayout.TagFlowLayout v0_21 = this.b;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        com.zhy.view.flowlayout.TagFlowLayout v0_22 = v0_21.sendPrivateMsgTypeRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_22, "binding.sendPrivateMsgTypeRadio");
        this.d1(2131232853, v0_22);
        com.zhy.view.flowlayout.TagFlowLayout v0_23 = this.b;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        v0_23.clAddWomanOrMan.l(0, 0, 1, "拓客性别");
        com.zhy.view.flowlayout.TagFlowLayout v0_26 = this.b;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.clAddTypeSearch.i(0, 1);
        com.zhy.view.flowlayout.TagFlowLayout v0_28 = this.b;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.clClickFrequency.l(1, 1, 1, "点赞频率");
        com.zhy.view.flowlayout.TagFlowLayout v0_30 = this.b;
        if (v0_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_30 = 0;
        }
        v0_30.clReplyFrequency.l(2, 2, 1, "回复频率");
        com.zhy.view.flowlayout.TagFlowLayout v0_32 = this.b;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        v0_32.clPrivateLetterFrequency.l(3, 0, 1, "私信频率");
        com.zhy.view.flowlayout.TagFlowLayout v0_34 = this.b;
        if (v0_34 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_34 = 0;
        }
        v0_34.clFollowFrequency.l(4, 0, 1, "关注频率");
        com.zhy.view.flowlayout.TagFlowLayout v0_2 = this.b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.viewSettingOneNumber.t(500, 1);
        com.zhy.view.flowlayout.TagFlowLayout v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        this.f1(v0_4.clNoLimit.getId());
        com.zhy.view.flowlayout.TagFlowLayout v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        this.e1(v0_7.clCommentTimeNoLimit.getId());
        com.zhy.view.flowlayout.TagFlowLayout v0_10 = this.b;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.tflCommentFilterWords.setAdapter(new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$initView$5(this, this.g));
        com.zhy.view.flowlayout.TagFlowLayout v0_12 = this.b;
        if (v0_12 != null) {
            v1_0 = v0_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tflPositionFilterWords.setAdapter(new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$initView$6(this, this.h));
        return;
    }

    public static final synthetic java.util.ArrayList j0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0)
    {
        return p0.n;
    }

    public static final synthetic java.util.List k0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0)
    {
        return p0.h;
    }

    public static final synthetic android.view.View$OnClickListener l0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0)
    {
        return p0.o;
    }

    public static final synthetic com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM m0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0)
    {
        return p0.S0();
    }

    public static final synthetic void n0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0)
    {
        p0.Z0();
        return;
    }

    public static final synthetic void o0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, int p1)
    {
        p0.e1(p1);
        return;
    }

    public static final synthetic void p0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, com.yunke.repository.model.TiktokTaskConfigModel p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void q0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, java.util.ArrayList p1)
    {
        p0.n = p1;
        return;
    }

    public static final synthetic void r0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0, int p1)
    {
        p0.f1(p1);
        return;
    }

    private final void s0()
    {
        android.content.pm.ShortcutManager v0_2 = ((android.content.pm.ShortcutManager) this.getSystemService(android.content.pm.ShortcutManager));
        if ((v0_2 != null) && (v0_2.isRequestPinShortcutSupported() == 1)) {
            android.content.pm.ShortcutInfo v1_1 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("myapp://xiaohongshu")).setClass(this, com.yunke.helper.ui.xhs.XiaoHongShuRecordActivity);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "Intent(Intent.ACTION_VIE…cordActivity::class.java)");
            android.content.pm.ShortcutInfo v1_3 = new android.content.pm.ShortcutInfo$Builder(this, "xhstk").setShortLabel("小红书运营").setLongLabel("小红书运营").setIcon(android.graphics.drawable.Icon.createWithResource(this, 2131233240)).setIntent(v1_1).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "Builder(this, \"xhstk\")\n …                 .build()");
            v0_2.requestPinShortcut(v1_3, android.app.PendingIntent.getBroadcast(this, 0, v0_2.createShortcutResultIntent(v1_3), 67108864).getIntentSender());
        }
        return;
    }

    private final void t0(com.yunke.repository.model.TiktokTaskConfigModel p5)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$addTask$1 v0_5 = com.blankj.utilcode.util.p1.b(com.blankj.utilcode.util.p1.K());
        com.yunke.common.net.request.TaskAddSnsNewsBody v1_1 = new com.yunke.common.net.request.TaskAddSnsNewsBody();
        v1_1.setTaskType(16);
        v1_1.setTaskTypeQ("5");
        v1_1.setAddType(1);
        String v2_2 = new StringBuilder();
        v2_2.append("任务");
        v2_2.append(v0_5);
        v1_1.setTaskName(v2_2.toString());
        v1_1.setAddScene("APP");
        v1_1.setMaterialSource("0");
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$addTask$1 v0_4 = this.b;
        String v2_3 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v1_1.setStartTime(v0_4.timeRangeChooseView.getStartTime());
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$addTask$1 v0_8 = this.b;
        if (v0_8 != null) {
            v2_3 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_1.setEndTime(v2_3.timeRangeChooseView.getEndTime());
        if ((kotlin.jvm.internal.Intrinsics.areEqual(this.m, "1")) || (kotlin.jvm.internal.Intrinsics.areEqual(this.m, "2"))) {
            com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$addTask$1 v0_15 = this.n;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_15);
            v1_1.setDoMansElement(this.P0(v0_15));
        }
        v1_1.setExpansionConfig(p5);
        retrofit2.Call v5_2 = com.yunke.util.GsonUtils.a.d(v1_1);
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$addTask$1 v0_18 = new StringBuilder();
        v0_18.append("本地创建任务=");
        v0_18.append(v5_2);
        com.yunke.util.j.a("小红书拓客", v0_18.toString());
        com.yunke.common.net.d.D().b(v1_1).enqueue(new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$addTask$1(this));
        return;
    }

    private final void u0()
    {
        if (!this.l) {
            new com.lxj.xpopup.XPopup$Builder(this).r(new com.yunke.helper.dialog.BackToastDialog(this, "").a0(new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$backDialog$1(this))).P();
            return;
        } else {
            this.finish();
            return;
        }
    }

    private final void v0()
    {
        android.widget.TextView v0_0 = this.b;
        com.yunke.helper.ui.xhs.i v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.etStatusIndustry.setOnClickListener(new com.yunke.helper.ui.xhs.y(this));
        android.widget.TextView v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.etCommunicationStyleIndustry.setOnClickListener(new com.yunke.helper.ui.xhs.j(this));
        android.widget.TextView v0_24 = this.b;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.tvAddKj.setOnClickListener(new com.yunke.helper.ui.xhs.k(this));
        android.widget.TextView v0_29 = this.b;
        if (v0_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_29 = 0;
        }
        v0_29.tvSettingBtn.setOnClickListener(new com.yunke.helper.ui.xhs.l(this));
        android.widget.TextView v0_31 = this.b;
        if (v0_31 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_31 = 0;
        }
        v0_31.titleBar.D(new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$bindListener$5(this));
        android.widget.TextView v0_33 = this.b;
        if (v0_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_33 = 0;
        }
        v0_33.etIndustry.addTextChangedListener(new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$bindListener$6(this));
        android.widget.TextView v0_35 = this.b;
        if (v0_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_35 = 0;
        }
        v0_35.clToday.setOnClickListener(this.o);
        android.widget.TextView v0_37 = this.b;
        if (v0_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_37 = 0;
        }
        v0_37.cl3Day.setOnClickListener(this.o);
        android.widget.TextView v0_40 = this.b;
        if (v0_40 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_40 = 0;
        }
        v0_40.cl7Day.setOnClickListener(this.o);
        android.widget.TextView v0_42 = this.b;
        if (v0_42 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_42 = 0;
        }
        v0_42.cl15Day.setOnClickListener(this.o);
        android.widget.TextView v0_44 = this.b;
        if (v0_44 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_44 = 0;
        }
        v0_44.clNoLimit.setOnClickListener(this.o);
        android.widget.TextView v0_46 = this.b;
        if (v0_46 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_46 = 0;
        }
        v0_46.cbCommentFilterWordsTiwtle.setOnClickListener(new com.yunke.helper.ui.xhs.m(this));
        android.widget.TextView v0_48 = this.b;
        if (v0_48 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_48 = 0;
        }
        v0_48.cbPositionFilterWordsTiwtle.setOnClickListener(new com.yunke.helper.ui.xhs.n(this));
        android.widget.TextView v0_2 = this.b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.clCommentTimeToday.setOnClickListener(this.p);
        android.widget.TextView v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.clCommentTime3Day.setOnClickListener(this.p);
        android.widget.TextView v0_6 = this.b;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.clCommentTime7Day.setOnClickListener(this.p);
        android.widget.TextView v0_8 = this.b;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.clCommentTime15Day.setOnClickListener(this.p);
        android.widget.TextView v0_10 = this.b;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.clCommentTimeNoLimit.setOnClickListener(this.p);
        android.widget.TextView v0_12 = this.b;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.sbSkipAuthor.setOnCheckedChangeListener(new com.yunke.helper.ui.xhs.o(this));
        android.widget.TextView v0_15 = this.b;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.sbTaskOtherBtn.setOnCheckedChangeListener(new com.yunke.helper.ui.xhs.p(this));
        android.widget.TextView v0_17 = this.b;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.sbTaskAdBtn.setOnCheckedChangeListener(new com.yunke.helper.ui.xhs.q(this));
        android.widget.TextView v0_19 = this.b;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.sbChooseFansBtn.setOnCheckedChangeListener(new com.yunke.helper.ui.xhs.r(this));
        android.widget.TextView v0_21 = this.b;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        v0_21.sbAgeBtn.setOnCheckedChangeListener(new com.yunke.helper.ui.xhs.z(this));
        android.widget.TextView v0_23 = this.b;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        v0_23.tvStartToker.setOnClickListener(new com.yunke.helper.ui.xhs.a0(this));
        android.widget.TextView v0_26 = this.b;
        if (v0_26 != null) {
            v1_0 = v0_26;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvPersonnel.setOnClickListener(new com.yunke.helper.ui.xhs.i(this));
        return;
    }

    private static final void w0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        String v2_2 = p1.b;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        p1.L0("2", v2_2.etCommunicationStyleIndustry.getText().toString());
        return;
    }

    private static final void x0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        new com.lxj.xpopup.XPopup$Builder(p2).r(new com.yunke.helper.dialog.TiktokKjDialog(p2).a0(new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$bindListener$3$1(p2))).P();
        return;
    }

    private static final void y0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.k = (p2.k ^ 1);
        void v2_1 = p2.a1();
        if (v2_1.k) {
            Thread.sleep(200);
            androidx.core.widget.NestedScrollView v3_1 = v2_1.b;
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_1 = 0;
            }
            v3_1.nsvToker.post(new com.yunke.helper.ui.xhs.h(v2_1));
        }
        return;
    }

    private static final void z0(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        try {
            int v0_3 = new int[2];
            int v1_3 = p4.b;
            com.yunke.helper.ui.databinding.ActivityXhsSettingExtensionGuestBinding v2 = 0;
        } catch (Exception) {
            return;
        }
        if (v1_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.tvSettingBtn.getLocationOnScreen(v0_3);
        int v0_1 = v0_3[1];
        androidx.core.widget.NestedScrollView v4_1 = p4.b;
        if (v4_1 != null) {
            v2 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.nsvToker.smoothScrollTo(0, v0_1);
        return;
    }

    public final String Q0()
    {
        return this.a;
    }

    public final int R0()
    {
        return this.f;
    }

    public final void g1(int p4)
    {
        new com.lxj.xpopup.XPopup$Builder(this).r(new com.yunke.helper.dialog.AiPointReminderDialog(this, p4).a0(new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$showAiDialog$1(p4, this))).P();
        return;
    }

    public void onBackPressed()
    {
        com.yunke.util.j.a(this.a, "onBackPressed");
        this.u0();
        return;
    }

    protected void onCreate(android.os.Bundle p7)
    {
        super.onCreate(p7);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v7_12 = this.getWindow();
        v7_12.clearFlags(67108864);
        v7_12.getDecorView().setSystemUiVisibility(9472);
        v7_12.addFlags(-2147483648);
        v7_12.setStatusBarColor(0);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v7_11 = com.yunke.helper.ui.databinding.ActivityXhsSettingExtensionGuestBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_11, "inflate(LayoutInflater.from(this))");
        this.b = v7_11;
        com.yunke.helper.ui.databinding.ActivityXhsSettingExtensionGuestBinding v1_0 = 0;
        if (v7_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_11 = 0;
        }
        this.setContentView(v7_11.getRoot());
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v7_14 = this.getIntent();
        if (v7_14 != null) {
            this.l = v7_14.getBooleanExtra("fromLocalityPage", 0);
        }
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v7_16 = this.b;
        if (v7_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_16 = 0;
        }
        v7_16.typeChooseCommentView.m(0, 1);
        this.initView();
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v7_18 = this.b;
        if (v7_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_18 = 0;
        }
        String v3_0 = 8;
        v7_18.tvPostion.setVisibility(8);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v7_20 = this.b;
        if (v7_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_20 = 0;
        }
        v7_20.vLineEdit.setVisibility(8);
        this.K0();
        this.v0();
        this.a1();
        if (this.l) {
            if ((kotlin.jvm.internal.Intrinsics.areEqual(this.m, "1")) || (kotlin.jvm.internal.Intrinsics.areEqual(this.m, "2"))) {
                this.O0().d();
            }
        } else {
            this.S0().o(this.f);
        }
        this.n = new java.util.ArrayList();
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v7_31 = this.b;
        if (v7_31 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_31 = 0;
        }
        if ((!this.l) || (kotlin.jvm.internal.Intrinsics.areEqual(this.m, "0"))) {
            String v4_10 = 8;
        } else {
            v4_10 = 0;
        }
        v7_31.clPersonnel.setVisibility(v4_10);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v7_33 = this.b;
        if (v7_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_33 = 0;
        }
        String v4_1;
        if (!this.l) {
            v4_1 = 0;
        } else {
            v4_1 = 8;
        }
        v7_33.clShortcuts.setVisibility(v4_1);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v7_2 = this.b;
        if (v7_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_2 = 0;
        }
        if (this.l) {
            v3_0 = 0;
        }
        v7_2.clTimeRangeContainer.setVisibility(v3_0);
        if (this.l) {
            com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v7_5 = this.b;
            if (v7_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_5 = 0;
            }
            v7_5.timeRangeChooseView.i("开始时间", "结束时间");
            com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v7_7 = this.b;
            if (v7_7 != null) {
                v1_0 = v7_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_0.timeRangeChooseView.setEndTimeLineVisible(0);
        }
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v7_9 = this.a;
        String v0_2 = this.g.size();
        com.yunke.helper.ui.databinding.ActivityXhsSettingExtensionGuestBinding v1_2 = this.h.size();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("commentFilterWords size=");
        v2_1.append(v0_2);
        v2_1.append("-----positionFilterWords size=");
        v2_1.append(v1_2);
        com.yunke.util.j.a(v7_9, v2_1.toString());
        return;
    }

    protected void onResume()
    {
        super.onResume();
        return;
    }
}
