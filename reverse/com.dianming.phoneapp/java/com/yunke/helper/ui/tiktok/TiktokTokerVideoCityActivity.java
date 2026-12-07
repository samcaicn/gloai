package com.yunke.helper.ui.tiktok;
public final class TiktokTokerVideoCityActivity extends com.yunke.helper.ui.base.BaseActivity {
    public static final int n = 8;
    private final String a;
    private com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding b;
    private final kotlin.Lazy c;
    private com.yunke.repository.model.TiktokTaskConfigModel d;
    private final int e;
    private final java.util.List f;
    private final java.util.List g;
    private int h;
    private int i;
    private boolean j;
    private com.yunke.helper.citypicker.a k;
    private final android.view.View$OnClickListener l;
    private final android.view.View$OnClickListener m;

    static TiktokTokerVideoCityActivity()
    {
        return;
    }

    public TiktokTokerVideoCityActivity()
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity v0_1 = ;
v0_1.a = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.getSimpleName();
        v0_1.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM), new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$special$$inlined$viewModels$default$2(v0_1), new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$special$$inlined$viewModels$default$1(v0_1), new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$special$$inlined$viewModels$default$3(0, v0_1));
        v0_1.d = new com.yunke.repository.model.TiktokTaskConfigModel(0, 0, 0, 0, 0, 0, 0, 0, "3", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -257, 262143, 0);
        v0_1.e = 3;
        v0_1.f = new java.util.ArrayList();
        v0_1.g = new java.util.ArrayList();
        v0_1.h = -1;
        v0_1.i = -1;
        v0_1.j = 1;
        v0_1.l = new com.yunke.helper.ui.tiktok.z(v0_1);
        v0_1.m = new com.yunke.helper.ui.tiktok.j0(v0_1);
        return;
    }

    private static final void A0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p4 != null) {
            int v3_2 = p2.b;
            com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding v4_1 = 0;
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

    private static final void B0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p4 != null) {
            int v3_2 = p2.b;
            com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding v4_1 = 0;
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

    private static final void C0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p3, android.widget.CompoundButton p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding v0 = 0;
        if (p5 == null) {
            p3.d.setFollowerMinSwitch(0);
            com.yunke.helper.ui.materialHome.view.TiktokChooseFansNumberView v3_4 = p3.b;
            if (v3_4 != null) {
                v0 = v3_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0.chooseFansView.setVisibility(8);
            return;
        } else {
            p3.d.setFollowerMinSwitch(1);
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

    private static final void D0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p3, android.widget.CompoundButton p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding v0 = 0;
        if (p5 == null) {
            p3.d.setAgeGroupSwitch(0);
            com.yunke.helper.ui.materialHome.view.TiktokChooseAgeView v3_4 = p3.b;
            if (v3_4 != null) {
                v0 = v3_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0.ageView.setVisibility(8);
            return;
        } else {
            p3.d.setAgeGroupSwitch(1);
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

    private static final void E0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.X0();
        return;
    }

    private static final void F0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        String v2_2 = p1.b;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        p1.K0("1", v2_2.etStatusIndustry.getText().toString());
        return;
    }

    private static final void G0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        String v2_2 = p1.b;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        p1.K0("2", v2_2.etCommunicationStyleIndustry.getText().toString());
        return;
    }

    private static final void H0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.citypicker.a v0_0 = 0;
        com.yunke.helper.citypicker.a v3_1 = com.yunke.helper.citypicker.a.c(p2).a(1).g(0).h(new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$bindListener$3$1(p2));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "@SuppressLint(\"ResourceA…   save()\n        }\n    }");
        p2.k = v3_1;
        if (v3_1 != null) {
            v0_0 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("city");
        }
        v0_0.i();
        return;
    }

    private static final void I0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        new com.lxj.xpopup.XPopup$Builder(p2).r(new com.yunke.helper.dialog.TiktokKjDialog(p2).a0(new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$bindListener$4$1(p2))).P();
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.T0(p0, p1);
        return;
    }

    private final void J0()
    {
        this.Q0().l().observe(this, new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$bindLiveData$1(this)));
        this.Q0().k().observe(this, new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$bindLiveData$2(this)));
        this.Q0().h().observe(this, new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$bindLiveData$3(this)));
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.u0(p0);
        return;
    }

    private final void K0(String p3, String p4)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog v1_0 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(this).M(v1_0).N(v1_0).r(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog(this, p3, p4).d0(new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$chooseDialog$1(this))).P();
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.z0(p0, p1);
        return;
    }

    private final void L0()
    {
        java.util.List v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tflCommentFilterWords.getAdapter().e();
        java.util.List v0_8 = this.f;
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
        this.d.setKeywords(kotlin.collections.CollectionsKt.toMutableList(v0_4));
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.x0(p0, p1, p2);
        return;
    }

    private static final void M0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.Z0(p2.getId());
        return;
    }

    public static synthetic void N(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.y0(p0, p1);
        return;
    }

    private final void N0()
    {
        if (this.k == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("city");
        }
        int v0_1 = this.k;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("city");
            v0_1 = 0;
        }
        v0_1.d(new y2.d("", "", ""), 321);
        return;
    }

    public static synthetic void O(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.G0(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.E0(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.W0(p0, p1);
        return;
    }

    private final com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM Q0()
    {
        return ((com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM) this.c.getValue());
    }

    public static synthetic void R(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.I0(p0, p1);
        return;
    }

    private final void R0()
    {
        com.lxj.xpopup.core.BasePopupView v0_1 = new com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment(this);
        v0_1.e0("3");
        v0_1.a0(this.f);
        v0_1.k0(new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$initDialog$1(this));
        int v2_0 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(this).M(v2_0).j0(v2_0).H(0).d0(0).r(v0_1).P();
        return;
    }

    public static synthetic void S(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.v0(p0, p1);
        return;
    }

    private final void S0()
    {
        com.lxj.xpopup.core.BasePopupView v0_1 = new com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment(this);
        v0_1.g0(String.valueOf(this.e), this);
        v0_1.c0(this.g);
        v0_1.l0(new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$initPositionDialog$1(this));
        int v2_0 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(this).M(v2_0).j0(v2_0).H(0).d0(0).r(v0_1).P();
        return;
    }

    public static synthetic void T(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.B0(p0, p1, p2);
        return;
    }

    private static final void T0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.S0();
        return;
    }

    public static synthetic void U(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.D0(p0, p1, p2);
        return;
    }

    private final void U0()
    {
        java.util.List v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tflPositionFilterWords.getAdapter().e();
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
        this.d.setLocations(kotlin.collections.CollectionsKt.toMutableList(v0_4));
        return;
    }

    public static synthetic void V(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.A0(p0, p1, p2);
        return;
    }

    private final void V0()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.b;
        com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.graphics.drawable.Drawable v3_0;
        if (this.j) {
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
        if (!this.j) {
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
        if (this.j) {
            v1_2 = 0;
        } else {
            v1_2 = 8;
        }
        v2.clSettingContent.setVisibility(v1_2);
        return;
    }

    public static synthetic void W(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.w0(p0, p1, p2);
        return;
    }

    private static final void W0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.a1(p2.getId());
        return;
    }

    public static synthetic void X(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.H0(p0, p1);
        return;
    }

    private final boolean X0()
    {
        com.yunke.repository.model.TiktokTaskConfigModel v0_0 = this.d;
        int v1_0 = this.b;
        com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding v2_0 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        v0_0.setCommentSwitch(v1_0.sendCommentTypeRadio.isChecked());
        com.yunke.repository.model.TiktokTaskConfigModel v0_1 = this.d;
        int v1_2 = this.b;
        if (v1_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        v0_1.setDirectMsgSwitch(v1_2.sendPrivateMsgTypeRadio.isChecked());
        com.yunke.repository.model.TiktokTaskConfigModel v0_16 = this.b;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        com.yunke.repository.model.TiktokTaskConfigModel v0_25 = v0_16.typeChooseCommentView.getContentList();
        int v1_42 = new java.util.ArrayList();
        if (this.d.getCommentSwitch() != 1) {
            if (this.d.getDirectMsgSwitch() == 1) {
                this.d.setCommentAiSwitch(0);
                int v4_25 = this.d;
                Object v9_7 = this.b;
                if (v9_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_7 = 0;
                }
                v4_25.setDirectMsgAiSwitch(v9_7.typeChooseCommentView.getChooseId());
                if ((this.d.getDirectMsgAiSwitch() == 2) || (!v0_25.isEmpty())) {
                    v1_42.addAll(v0_25);
                    this.d.setDirectMsgs(v1_42);
                } else {
                    com.yunke.helper.utils.AiDialogUtil.a.a(this, "请输入发送内容");
                    return 0;
                }
            }
        } else {
            int v4_29 = this.d;
            Object v9_16 = this.b;
            if (v9_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v9_16 = 0;
            }
            v4_29.setCommentAiSwitch(v9_16.typeChooseCommentView.getChooseId());
            this.d.setDirectMsgAiSwitch(0);
            if ((this.d.getCommentAiSwitch() == 2) || (!v0_25.isEmpty())) {
                v1_42.addAll(v0_25);
                this.d.setComments(v1_42);
            } else {
                com.yunke.helper.utils.AiDialogUtil.a.a(this, "请输入发送内容");
                return 0;
            }
        }
        com.yunke.repository.model.TiktokTaskConfigModel v0_69 = this.b;
        if (v0_69 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_69 = 0;
        }
        com.yunke.repository.model.TiktokTaskConfigModel v0_72 = v0_69.etIndustry.getText().toString();
        if (v0_72.length() != 0) {
            int v1_89 = this.d;
            int v4_0 = this.b;
            if (v4_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_0 = 0;
            }
            v1_89.setIdentity(v4_0.etStatusIndustry.getText().toString());
            int v1_1 = this.d;
            int v4_4 = this.b;
            if (v4_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_4 = 0;
            }
            v1_1.setStyle(v4_4.etCommunicationStyleIndustry.getText().toString());
            if ((this.d.getCommentSwitch() != 0) || (this.d.getDirectMsgSwitch() != 0)) {
                this.d.setIndustry(v0_72);
                com.yunke.repository.model.TiktokTaskConfigModel v0_2 = this.b;
                if (v0_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_2 = 0;
                }
                com.yunke.repository.model.TiktokTaskConfigModel v0_5 = v0_2.tvPostion.getText().toString();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_5, "城市")) {
                    this.d.setPosition(v0_5);
                    this.d.setPublicationDay(this.h);
                    com.yunke.repository.model.TiktokTaskConfigModel v0_7 = this.f;
                    if ((v0_7 == null) || (!v0_7.isEmpty())) {
                        com.yunke.repository.model.TiktokTaskConfigModel v0_8 = v0_7.iterator();
                        while (v0_8.hasNext()) {
                            int v1_16 = ((com.yunke.repository.db.table.TokerTiktokLabelModel) v0_8.next());
                            if ((v1_16.isChoose()) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_16.getName(), "add"))) {
                                com.yunke.repository.model.TiktokTaskConfigModel v0_9 = this.f;
                                int v1_20 = new java.util.ArrayList();
                                com.yunke.repository.model.TiktokTaskConfigModel v0_10 = v0_9.iterator();
                                while (v0_10.hasNext()) {
                                    int v5_3 = v0_10.next();
                                    Object v9_11 = ((com.yunke.repository.db.table.TokerTiktokLabelModel) v5_3);
                                    if ((v9_11.isChoose()) && (!kotlin.jvm.internal.Intrinsics.areEqual(v9_11.getName(), "add"))) {
                                        v1_20.add(v5_3);
                                    }
                                }
                                com.yunke.repository.model.TiktokTaskConfigModel v0_12 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_20, 10));
                                int v1_22 = v1_20.iterator();
                                while (v1_22.hasNext()) {
                                    v0_12.add(((com.yunke.repository.db.table.TokerTiktokLabelModel) v1_22.next()).getName());
                                }
                                this.d.setKeywords(kotlin.collections.CollectionsKt.toMutableList(v0_12));
                                this.d.setCommentDay(this.i);
                                com.yunke.repository.model.TiktokTaskConfigModel v0_15 = this.g;
                                if ((v0_15 == null) || (!v0_15.isEmpty())) {
                                    com.yunke.repository.model.TiktokTaskConfigModel v0_17 = v0_15.iterator();
                                    while (v0_17.hasNext()) {
                                        int v1_28 = ((com.yunke.repository.db.table.TokerTiktokLabelModel) v0_17.next());
                                        if ((v1_28.isChoose()) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_28.getName(), "add"))) {
                                            com.yunke.repository.model.TiktokTaskConfigModel v0_18 = this.g;
                                            int v1_32 = new java.util.ArrayList();
                                            com.yunke.repository.model.TiktokTaskConfigModel v0_19 = v0_18.iterator();
                                            while (v0_19.hasNext()) {
                                                Object v9_4 = v0_19.next();
                                                boolean v10_1 = ((com.yunke.repository.db.table.TokerTiktokLabelModel) v9_4);
                                                if ((v10_1.isChoose()) && (!kotlin.jvm.internal.Intrinsics.areEqual(v10_1.getName(), "add"))) {
                                                    v1_32.add(v9_4);
                                                }
                                            }
                                            com.yunke.repository.model.TiktokTaskConfigModel v0_21 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_32, 10));
                                            int v1_33 = v1_32.iterator();
                                            while (v1_33.hasNext()) {
                                                v0_21.add(((com.yunke.repository.db.table.TokerTiktokLabelModel) v1_33.next()).getName());
                                            }
                                            this.d.setLocations(kotlin.collections.CollectionsKt.toMutableList(v0_21));
                                        }
                                    }
                                    this.d.setLocations(new java.util.ArrayList());
                                }
                                com.yunke.repository.model.TiktokTaskConfigModel v0_26 = this.b;
                                if (v0_26 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v0_26 = 0;
                                }
                                com.yunke.repository.model.TiktokTaskConfigModel v0_29 = v0_26.etLookTime1.getText().toString();
                                int v1_37 = this.b;
                                if (v1_37 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_37 = 0;
                                }
                                com.yunke.repository.model.TiktokTaskConfigModel v0_30;
                                int v1_41 = v1_37.etLookTime2.getText().toString();
                                int v4_15 = this.d;
                                if (!android.text.TextUtils.isEmpty(v0_29)) {
                                    v0_30 = Integer.parseInt(v0_29);
                                } else {
                                    v0_30 = 1;
                                }
                                int v1_43;
                                v4_15.setExecuteFrequencyMin(v0_30);
                                com.yunke.repository.model.TiktokTaskConfigModel v0_31 = this.d;
                                if (!android.text.TextUtils.isEmpty(v1_41)) {
                                    v1_43 = Integer.parseInt(v1_41);
                                } else {
                                    v1_43 = 2;
                                }
                                v0_31.setExecuteFrequencyMax(v1_43);
                                if (this.d.getExecuteFrequencyMin() <= 9) {
                                    if (this.d.getExecuteFrequencyMax() <= 10) {
                                        if (this.d.getExecuteFrequencyMax() > this.d.getExecuteFrequencyMin()) {
                                            com.yunke.repository.model.TiktokTaskConfigModel v0_38 = this.d;
                                            int v1_47 = this.b;
                                            if (v1_47 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_47 = 0;
                                            }
                                            v0_38.setSex(v1_47.clAddWomanOrMan.e(0));
                                            com.yunke.repository.model.TiktokTaskConfigModel v0_39 = this.d;
                                            int v1_50 = this.b;
                                            if (v1_50 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_50 = 0;
                                            }
                                            v0_39.setLikeFrequency(v1_50.clClickFrequency.e(1));
                                            com.yunke.repository.model.TiktokTaskConfigModel v0_40 = this.d;
                                            int v1_53 = this.b;
                                            if (v1_53 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_53 = 0;
                                            }
                                            v0_40.setReplyFrequency(v1_53.clReplyFrequency.e(2));
                                            com.yunke.repository.model.TiktokTaskConfigModel v0_41 = this.d;
                                            int v1_56 = this.b;
                                            if (v1_56 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_56 = 0;
                                            }
                                            v0_41.setMessageFrequency(v1_56.clPrivateLetterFrequency.e(3));
                                            com.yunke.repository.model.TiktokTaskConfigModel v0_42 = this.d;
                                            int v1_59 = this.b;
                                            if (v1_59 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_59 = 0;
                                            }
                                            v0_42.setFollowFrequency(v1_59.clFollowFrequency.e(4));
                                            com.yunke.repository.model.TiktokTaskConfigModel v0_43 = this.d;
                                            int v1_62 = this.b;
                                            if (v1_62 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_62 = 0;
                                            }
                                            v0_43.setFollowMax(v1_62.viewSettingOneNumber.getChooseId());
                                            if (this.d.getFollowerMinSwitch() != 0) {
                                                com.yunke.repository.model.TiktokTaskConfigModel v0_46 = this.d;
                                                int v1_65 = this.b;
                                                if (v1_65 == 0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v1_65 = 0;
                                                }
                                                v0_46.setFollowerMin(v1_65.chooseFansView.getChooseId());
                                            } else {
                                                this.d.setFollowerMin(0);
                                            }
                                            if (this.d.getAgeGroupSwitch() != 0) {
                                                com.yunke.repository.model.TiktokTaskConfigModel v0_50 = this.d;
                                                int v1_68 = this.b;
                                                if (v1_68 == 0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v1_68 = 0;
                                                }
                                                v0_50.setAgeGroupMin(v1_68.ageView.getMinAge());
                                                com.yunke.repository.model.TiktokTaskConfigModel v0_51 = this.d;
                                                int v1_71 = this.b;
                                                if (v1_71 != 0) {
                                                    v2_0 = v1_71;
                                                } else {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                }
                                                v0_51.setAgeGroupMax(v2_0.ageView.getMaxAge());
                                            } else {
                                                this.d.setAgeGroupMin(18);
                                                this.d.setAgeGroupMax(60);
                                            }
                                            this.d.setType("3");
                                            this.Q0().p(this.d);
                                            com.yunke.repository.model.TiktokTaskConfigModel v0_56 = this.d;
                                            int v1_79 = new StringBuilder();
                                            v1_79.append("configModel=");
                                            v1_79.append(v0_56);
                                            com.yunke.util.j.a("抖音拓客", v1_79.toString());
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
                    com.yunke.helper.utils.AiDialogUtil.a.a(this, "请输获客城市");
                    return 0;
                }
            } else {
                com.yunke.helper.utils.AiDialogUtil.a.a(this, "请选择发送私信或评论");
                return 0;
            }
        } else {
            com.yunke.helper.utils.AiDialogUtil.a.a(this, "请输获客行业");
            return 0;
        }
    }

    public static synthetic void Y(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.M0(p0, p1);
        return;
    }

    private final void Y0(int p3, android.widget.RadioButton p4)
    {
        android.graphics.drawable.Drawable v3_1 = this.getResources().getDrawable(p3);
        v3_1.setBounds(0, 0, 50, 50);
        p4.setCompoundDrawables(v3_1, 0, 0, 0);
        return;
    }

    public static synthetic void Z(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.t0(p0, p1);
        return;
    }

    private final void Z0(int p10)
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
        com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding v8 = this.b;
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
                this.i = v6_3;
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
        this.d.setCommentDay(this.i);
        return;
    }

    public static synthetic void a0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.F0(p0, p1);
        return;
    }

    private final void a1(int p10)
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
        com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding v8 = this.b;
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
                this.h = v6_4;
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
        this.d.setPublicationDay(this.h);
        com.yunke.util.j.a("抖音拓客", String.valueOf(this.h));
        return;
    }

    public static synthetic void b0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.C0(p0, p1, p2);
        return;
    }

    public static final synthetic void c0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0)
    {
        p0.q0();
        return;
    }

    public static final synthetic void d0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0)
    {
        p0.r0();
        return;
    }

    public static final synthetic void e0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0)
    {
        p0.L0();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding f0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0)
    {
        return p0.b;
    }

    public static final synthetic java.util.List g0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.repository.model.TiktokTaskConfigModel h0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0)
    {
        return p0.d;
    }

    public static final synthetic void i0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0)
    {
        p0.N0();
        return;
    }

    private final void initView()
    {
        com.zhy.view.flowlayout.TagFlowLayout v0_0 = this.b;
        java.util.List v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.zhy.view.flowlayout.TagFlowLayout v0_15 = v0_0.sendCommentTypeRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "binding.sendCommentTypeRadio");
        this.Y0(2131232853, v0_15);
        com.zhy.view.flowlayout.TagFlowLayout v0_2 = this.b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.zhy.view.flowlayout.TagFlowLayout v0_3 = v0_2.sendPrivateMsgTypeRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "binding.sendPrivateMsgTypeRadio");
        this.Y0(2131232853, v0_3);
        com.zhy.view.flowlayout.TagFlowLayout v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.clAddWomanOrMan.l(0, 0, 1, "拓客性别");
        com.zhy.view.flowlayout.TagFlowLayout v0_6 = this.b;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.clClickFrequency.l(1, 1, 1, "点赞频率");
        com.zhy.view.flowlayout.TagFlowLayout v0_8 = this.b;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.clReplyFrequency.l(2, 2, 1, "回复频率");
        com.zhy.view.flowlayout.TagFlowLayout v0_10 = this.b;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.clPrivateLetterFrequency.l(3, 0, 1, "私信频率");
        com.zhy.view.flowlayout.TagFlowLayout v0_12 = this.b;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.clFollowFrequency.l(4, 0, 1, "关注频率");
        com.zhy.view.flowlayout.TagFlowLayout v0_14 = this.b;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.viewSettingOneNumber.t(500, 1);
        com.zhy.view.flowlayout.TagFlowLayout v0_17 = this.b;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        this.a1(v0_17.clNoLimit.getId());
        com.zhy.view.flowlayout.TagFlowLayout v0_20 = this.b;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        this.Z0(v0_20.clCommentTimeNoLimit.getId());
        com.zhy.view.flowlayout.TagFlowLayout v0_23 = this.b;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        v0_23.cbPositionFilterWordsTiwtle.setOnClickListener(new com.yunke.helper.ui.tiktok.i0(this));
        com.zhy.view.flowlayout.TagFlowLayout v0_25 = this.b;
        if (v0_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_25 = 0;
        }
        v0_25.tflCommentFilterWords.setAdapter(new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$initView$2(this, this.f));
        com.zhy.view.flowlayout.TagFlowLayout v0_27 = this.b;
        if (v0_27 != null) {
            v1_0 = v0_27;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tflPositionFilterWords.setAdapter(new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$initView$3(this, this.g));
        return;
    }

    public static final synthetic java.util.List j0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0)
    {
        return p0.g;
    }

    public static final synthetic android.view.View$OnClickListener k0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0)
    {
        return p0.l;
    }

    public static final synthetic com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM l0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0)
    {
        return p0.Q0();
    }

    public static final synthetic void m0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0)
    {
        p0.U0();
        return;
    }

    public static final synthetic void n0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, int p1)
    {
        p0.Z0(p1);
        return;
    }

    public static final synthetic void o0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, com.yunke.repository.model.TiktokTaskConfigModel p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void p0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, int p1)
    {
        p0.a1(p1);
        return;
    }

    private final void q0()
    {
        android.content.pm.ShortcutManager v0_2 = ((android.content.pm.ShortcutManager) this.getSystemService(android.content.pm.ShortcutManager));
        if ((v0_2 != null) && (v0_2.isRequestPinShortcutSupported() == 1)) {
            android.content.pm.ShortcutInfo v1_1 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("myapp://tiktoktokercity")).setClass(this, com.yunke.helper.ui.tiktok.TokerRecordCityActivity);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "Intent(Intent.ACTION_VIE…CityActivity::class.java)");
            android.content.pm.ShortcutInfo v1_3 = new android.content.pm.ShortcutInfo$Builder(this, "dytctk").setShortLabel("同城运营").setLongLabel("同城运营").setIcon(android.graphics.drawable.Icon.createWithResource(this, 2131233240)).setIntent(v1_1).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "Builder(this, \"dytctk\")\n…                 .build()");
            v0_2.requestPinShortcut(v1_3, android.app.PendingIntent.getBroadcast(this, 0, v0_2.createShortcutResultIntent(v1_3), 67108864).getIntentSender());
        }
        return;
    }

    private final void r0()
    {
        new com.lxj.xpopup.XPopup$Builder(this).r(new com.yunke.helper.dialog.BackToastDialog(this, "").a0(new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$backDialog$1(this))).P();
        return;
    }

    private final void s0()
    {
        android.widget.TextView v0_0 = this.b;
        com.yunke.helper.ui.tiktok.q0 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.etStatusIndustry.setOnClickListener(new com.yunke.helper.ui.tiktok.l0(this));
        android.widget.TextView v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.etCommunicationStyleIndustry.setOnClickListener(new com.yunke.helper.ui.tiktok.r0(this));
        android.widget.TextView v0_24 = this.b;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.tvPostion.setOnClickListener(new com.yunke.helper.ui.tiktok.a0(this));
        android.widget.TextView v0_33 = this.b;
        if (v0_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_33 = 0;
        }
        v0_33.tvAddKj.setOnClickListener(new com.yunke.helper.ui.tiktok.b0(this));
        android.widget.TextView v0_35 = this.b;
        if (v0_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_35 = 0;
        }
        v0_35.tvSettingBtn.setOnClickListener(new com.yunke.helper.ui.tiktok.c0(this));
        android.widget.TextView v0_37 = this.b;
        if (v0_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_37 = 0;
        }
        v0_37.titleBar.D(new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$bindListener$6(this));
        android.widget.TextView v0_39 = this.b;
        if (v0_39 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_39 = 0;
        }
        v0_39.etIndustry.addTextChangedListener(new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$bindListener$7(this));
        android.widget.TextView v0_41 = this.b;
        if (v0_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_41 = 0;
        }
        v0_41.clToday.setOnClickListener(this.l);
        android.widget.TextView v0_44 = this.b;
        if (v0_44 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_44 = 0;
        }
        v0_44.cl3Day.setOnClickListener(this.l);
        android.widget.TextView v0_46 = this.b;
        if (v0_46 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_46 = 0;
        }
        v0_46.cl7Day.setOnClickListener(this.l);
        android.widget.TextView v0_48 = this.b;
        if (v0_48 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_48 = 0;
        }
        v0_48.cl15Day.setOnClickListener(this.l);
        android.widget.TextView v0_50 = this.b;
        if (v0_50 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_50 = 0;
        }
        v0_50.clNoLimit.setOnClickListener(this.l);
        android.widget.TextView v0_52 = this.b;
        if (v0_52 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_52 = 0;
        }
        v0_52.cbCommentFilterWordsTiwtle.setOnClickListener(new com.yunke.helper.ui.tiktok.d0(this));
        android.widget.TextView v0_2 = this.b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.clCommentTimeToday.setOnClickListener(this.m);
        android.widget.TextView v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.clCommentTime3Day.setOnClickListener(this.m);
        android.widget.TextView v0_6 = this.b;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.clCommentTime7Day.setOnClickListener(this.m);
        android.widget.TextView v0_8 = this.b;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.clCommentTime15Day.setOnClickListener(this.m);
        android.widget.TextView v0_10 = this.b;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.clCommentTimeNoLimit.setOnClickListener(this.m);
        android.widget.TextView v0_12 = this.b;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.sbSkipAuthor.setOnCheckedChangeListener(new com.yunke.helper.ui.tiktok.e0(this));
        android.widget.TextView v0_15 = this.b;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.sbTaskOtherBtn.setOnCheckedChangeListener(new com.yunke.helper.ui.tiktok.f0(this));
        android.widget.TextView v0_17 = this.b;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.slAiPrivateMsgType.setOnClickListener(new com.yunke.helper.ui.tiktok.g0(this));
        android.widget.TextView v0_19 = this.b;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.slLoCommentType.setOnClickListener(new com.yunke.helper.ui.tiktok.h0(this));
        android.widget.TextView v0_21 = this.b;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        v0_21.sendCommentTypeRadio.setOnCheckedChangeListener(new com.yunke.helper.ui.tiktok.m0(this));
        android.widget.TextView v0_23 = this.b;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        v0_23.sendPrivateMsgTypeRadio.setOnCheckedChangeListener(new com.yunke.helper.ui.tiktok.n0(this));
        android.widget.TextView v0_26 = this.b;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.sbChooseFansBtn.setOnCheckedChangeListener(new com.yunke.helper.ui.tiktok.o0(this));
        android.widget.TextView v0_28 = this.b;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.sbAgeBtn.setOnCheckedChangeListener(new com.yunke.helper.ui.tiktok.p0(this));
        android.widget.TextView v0_30 = this.b;
        if (v0_30 != null) {
            v1_0 = v0_30;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvStartToker.setOnClickListener(new com.yunke.helper.ui.tiktok.q0(this));
        return;
    }

    private static final void t0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.j = (p2.j ^ 1);
        void v2_1 = p2.V0();
        if (v2_1.j) {
            Thread.sleep(200);
            androidx.core.widget.NestedScrollView v3_1 = v2_1.b;
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_1 = 0;
            }
            v3_1.nsvToker.post(new com.yunke.helper.ui.tiktok.k0(v2_1));
        }
        return;
    }

    private static final void u0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        try {
            int v0_3 = new int[2];
            int v1_3 = p4.b;
            com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding v2 = 0;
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

    private static final void v0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.R0();
        return;
    }

    private static final void w0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d.setSkipAuthorSwitch(p2);
        return;
    }

    private static final void x0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d.setFilterExecutedSwitch(p2);
        return;
    }

    private static final void y0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        int v4_2 = p3.b;
        com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding v0 = 0;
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

    private static final void z0(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        int v4_2 = p3.b;
        com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding v0 = 0;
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

    public final String O0()
    {
        return this.a;
    }

    public final int P0()
    {
        return this.e;
    }

    public final void b1(int p4)
    {
        new com.lxj.xpopup.XPopup$Builder(this).r(new com.yunke.helper.dialog.AiPointReminderDialog(this, p4).a0(new com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$showAiDialog$1(p4, this))).P();
        return;
    }

    public void onBackPressed()
    {
        com.yunke.util.j.a(this.a, "onBackPressed");
        this.r0();
        return;
    }

    protected void onCreate(android.os.Bundle p5)
    {
        super.onCreate(p5);
        String v5_3 = this.getWindow();
        v5_3.clearFlags(67108864);
        v5_3.getDecorView().setSystemUiVisibility(9472);
        v5_3.addFlags(-2147483648);
        v5_3.setStatusBarColor(0);
        String v5_2 = com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "inflate(LayoutInflater.from(this))");
        this.b = v5_2;
        StringBuilder v1_1 = 0;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        this.setContentView(v5_2.getRoot());
        String v5_5 = this.b;
        if (v5_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_5 = 0;
        }
        v5_5.typeChooseCommentView.m(0, 1);
        this.initView();
        String v5_7 = this.b;
        if (v5_7 != null) {
            v1_1 = v5_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_1.titleBar.Y("同城运营");
        this.J0();
        this.s0();
        this.V0();
        this.Q0().o(this.e);
        String v5_10 = this.a;
        String v0_5 = this.f.size();
        StringBuilder v1_3 = new StringBuilder();
        v1_3.append("commentFilterWords size=");
        v1_3.append(v0_5);
        com.yunke.util.j.a(v5_10, v1_3.toString());
        return;
    }

    protected void onResume()
    {
        super.onResume();
        return;
    }
}
