package com.yunke.home.ui.interactionbank.add;
public final class AddInteractionCommentDetailsFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$Companion Companion;
    public final kotlin.c a;
    public java.util.List b;
    public String c;
    public com.yunke.home.model.db.table.InteractionMaterialEntity d;
    public com.lxj.xpopup.core.BasePopupView e;
    public com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog f;
    public com.yunke.home.model.vo.GroupVO g;
    public com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment h;
    public kotlin.Pair i;
    public final java.util.List j;
    public final java.util.List k;
    public com.yunke.api.live.model.LivePlatform l;
    public final kotlin.c m;
    public final kotlin.c n;
    public final kotlin.c o;
    public final kotlin.c p;

    static AddInteractionCommentDetailsFragment()
    {
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.Companion = new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$Companion(0);
        return;
    }

    public AddInteractionCommentDetailsFragment()
    {
        kotlin.c v0_22 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel), new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$special$$inlined$viewModels$default$3(v0_22), new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$special$$inlined$viewModels$default$4(0, v0_22), new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$special$$inlined$viewModels$default$5(this, v0_22));
        this.b = new java.util.ArrayList();
        this.c = "";
        this.j = new java.util.ArrayList();
        this.k = new java.util.ArrayList();
        this.m = kotlin.d.a(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$addInteractionCommentVoiceAdapter$2(this));
        this.n = kotlin.d.a(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$addInteractionCommentTextAdapter$2(this));
        this.o = kotlin.d.a(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$simpleAudioPlayer$2(this));
        this.p = kotlin.d.a(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$groupObserver$2(this));
        return;
    }

    public static synthetic void A(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.m0(p0, p1);
        return;
    }

    private final void A0()
    {
        this.j0().o().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$f(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$subscribeData$1(this)));
        this.j0().p().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$f(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$subscribeData$2(this)));
        this.j0().m().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$f(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$subscribeData$3(this)));
        androidx.lifecycle.LiveData v0_7 = this.j0().v();
        androidx.lifecycle.LifecycleOwner v1_2 = this.getViewLifecycleOwner();
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$f v4_1 = new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$f;
        v4_1(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$subscribeData$4(this));
        v0_7.observe(v1_2, v4_1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.l0(p0, p1);
        return;
    }

    public static synthetic void C(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.n0(p0, p1);
        return;
    }

    public static synthetic void D(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.r0(p0, p1);
        return;
    }

    public static synthetic void E(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.o0(p0, p1);
        return;
    }

    public static synthetic void F(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0, android.widget.RadioGroup p1, int p2)
    {
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.q0(p0, p1, p2);
        return;
    }

    public static final synthetic void G(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0)
    {
        p0.d0();
        return;
    }

    public static final synthetic void H(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0, com.yunke.home.model.db.table.InteractionMaterialVoiceEntity p1, int p2)
    {
        p0.e0(p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentTextAdapter I(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0)
    {
        return p0.f0();
    }

    public static final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentVoiceAdapter J(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0)
    {
        return p0.g0();
    }

    public static final synthetic com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog K(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment L(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0)
    {
        return p0.h;
    }

    public static final synthetic com.yunke.home.model.db.table.InteractionMaterialEntity M(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.Observer N(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0)
    {
        return p0.h0();
    }

    public static final synthetic com.yunke.home.model.vo.GroupVO O(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0)
    {
        return p0.g;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView P(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0)
    {
        return p0.e;
    }

    public static final synthetic java.util.List Q(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.home.ui.voicebank.player.SimpleAudioPlayer R(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0)
    {
        return p0.i0();
    }

    public static final synthetic java.util.List S(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0)
    {
        return p0.k;
    }

    public static final synthetic java.util.List T(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0)
    {
        return p0.j;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel U(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0)
    {
        return p0.j0();
    }

    public static final synthetic void V(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0)
    {
        p0.t0();
        return;
    }

    public static final synthetic void W(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0)
    {
        p0.u0();
        return;
    }

    public static final synthetic void X(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0, int p1)
    {
        p0.w0(p1);
        return;
    }

    public static final synthetic void Y(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0, com.yunke.home.model.vo.GroupVO p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void Z(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0, kotlin.Pair p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void a0(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0, com.yunke.api.live.model.LivePlatform p1)
    {
        p0.l = p1;
        return;
    }

    public static final synthetic void b0(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0, com.lxj.xpopup.core.BasePopupView p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void c0(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0)
    {
        p0.y0();
        return;
    }

    private final void initView()
    {
        android.widget.RadioButton v0_22;
        ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$c(this));
        ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).titleBar.H(this.c);
        android.widget.RadioButton v0_14 = this.g;
        if (v0_14 == null) {
            v0_22 = 0;
        } else {
            v0_22 = v0_14.getGroupId();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_22, "-1")) {
            String v1_12;
            android.widget.RadioButton v0_42 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).etGroupName;
            String v1_11 = this.g;
            if (v1_11 == null) {
                v1_12 = "";
            } else {
                v1_12 = v1_11.getName();
                if (v1_12 == null) {
                }
            }
            v0_42.setText(v1_12);
        }
        ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).etGroupName.setOnClickListener(new com.yunke.home.ui.interactionbank.add.a(this));
        ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).rgTypeGroup.setOnCheckedChangeListener(new com.yunke.home.ui.interactionbank.add.b(this));
        ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).rvReplyVoice.setAdapter(this.g0());
        android.widget.RadioButton v0_55 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).rvReplyVoice;
        String v2_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "requireContext(...)");
        v0_55.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_3, 5)));
        ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).rvReplyText.setAdapter(this.f0());
        android.widget.RadioButton v0_61 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).rvReplyText;
        String v2_5 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "requireContext(...)");
        v0_61.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_5, 5)));
        ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).llAddText.setOnClickListener(new com.yunke.home.ui.interactionbank.add.c(this));
        ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).llAddVoiceFile.setOnClickListener(new com.yunke.home.ui.interactionbank.add.d(this));
        ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).llChooseLabel.setOnClickListener(new com.yunke.home.ui.interactionbank.add.e(this));
        ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvCommentWords.setAdapter(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$e(this, this.b));
        ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvAdd.setOnClickListener(new com.yunke.home.ui.interactionbank.add.f(this));
        ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvChoosePlatform.setOnClickListener(new com.yunke.home.ui.interactionbank.add.g(this));
        if (!com.yunke.base.YKAppContext.Companion.getContext().getLiveService().useNewInteractionService()) {
            android.widget.RadioButton v0_21 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvTypeEnter;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_21, "tvTypeEnter");
            x.c.r(v0_21);
            android.widget.RadioButton v0_25 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvTypeLike;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_25, "tvTypeLike");
            x.c.r(v0_25);
            android.widget.RadioButton v0_28 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvTypeFollow;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_28, "tvTypeFollow");
            x.c.r(v0_28);
            android.widget.RadioButton v6_3 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvTypeStop;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "tvTypeStop");
            x.c.r(v6_3);
            return;
        } else {
            android.widget.RadioButton v0_31 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvTypeEnter;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_31, "tvTypeEnter");
            x.c.e(v0_31);
            android.widget.RadioButton v0_34 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvTypeLike;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_34, "tvTypeLike");
            x.c.e(v0_34);
            android.widget.RadioButton v0_37 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvTypeFollow;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_37, "tvTypeFollow");
            x.c.e(v0_37);
            android.widget.RadioButton v6_6 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvTypeStop;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "tvTypeStop");
            x.c.e(v6_6);
            return;
        }
    }

    public static final void l0(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.l v1_3 = Boolean.FALSE;
        com.lxj.xpopup.core.BasePopupView v4_3 = new y1.a$a(p3.requireContext()).m(1).j(v1_3).n(1).l(v1_3);
        kotlin.l v1_0 = p3.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
        com.yunke.home.ui.dialog.AddInteractionVoiceDialog v0_1 = new com.yunke.home.ui.dialog.AddInteractionVoiceDialog(v1_0);
        v0_1.T(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$d(p3));
        com.lxj.xpopup.core.BasePopupView v4_5 = v4_3.d(v0_1);
        p3.e = v4_5;
        if (v4_5 != null) {
            v4_5.J();
        }
        return;
    }

    public static final void m0(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel.r(p1.j0(), 0, 1, 0);
        return;
    }

    public static final void n0(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p24, android.view.View p25)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "this$0");
        if (p24.l != null) {
            kotlin.l v1_18 = p24.g;
            if (v1_18 != null) {
                kotlin.l v1_1;
                int v3_7 = 0;
                if (v1_18 == null) {
                    v1_1 = 0;
                } else {
                    v1_1 = v1_18.getGroupId();
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_1, "-1")) {
                    String v9 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) p24.getVb()).etVoiceName.getText().toString();
                    if (v9.length() != 0) {
                        java.util.List v8_2;
                        kotlin.l v1_20;
                        kotlin.l v1_17 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) p24.getVb()).rgTypeGroup.getCheckedRadioButtonId();
                        androidx.fragment.app.FragmentActivity v5_0 = 0;
                        android.content.Intent v6_8 = "评论";
                        if (v1_17 != ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) p24.getVb()).tvTypeComment.getId()) {
                            kotlin.l v1_19;
                            if (v1_17 != ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) p24.getVb()).tvTypeLike.getId()) {
                                if (v1_17 != ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) p24.getVb()).tvTypeDuration.getId()) {
                                    if (v1_17 != ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) p24.getVb()).tvTypeFollow.getId()) {
                                        if (v1_17 != ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) p24.getVb()).tvTypeStop.getId()) {
                                            if (v1_17 != ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) p24.getVb()).tvTypeEnter.getId()) {
                                                v6_8 = "";
                                                v1_20 = v6_8;
                                                v8_2 = 3;
                                                if ((!p24.b.isEmpty()) || (v8_2 != 3)) {
                                                    com.yunke.home.model.db.table.InteractionMaterialEntity v4_35 = new StringBuilder();
                                                    android.content.Intent v6_2 = p24.f0().g().iterator();
                                                    while (v6_2.hasNext()) {
                                                        com.yunke.home.model.vo.InteractionDetailVO v7_9 = ((com.yunke.home.ui.interactionbank.add.m) v6_2.next());
                                                        if (v7_9.a().length() > 0) {
                                                            v4_35.append(v7_9.a());
                                                            v4_35.append("###");
                                                        }
                                                    }
                                                    String v14 = kotlin.text.StringsKt__StringsKt.n0(v4_35, "###").toString();
                                                    if ((!p24.g0().isEmpty()) || (v14.length() != 0)) {
                                                        String v12;
                                                        if (!p24.b.isEmpty()) {
                                                            v12 = kotlin.collections.CollectionsKt___CollectionsKt.k0(p24.b, ",", 0, 0, 0, 0, com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$initView$8$keyword$1.INSTANCE, 30, 0);
                                                        } else {
                                                            v12 = 0;
                                                        }
                                                        com.yunke.api.live.model.LivePlatform v2_3 = p24.d;
                                                        if (v2_3 != null) {
                                                            int v3_2;
                                                            v2_3.setName(v9);
                                                            v2_3.setType(v8_2);
                                                            v2_3.setKeyword(v12);
                                                            int v3_0 = p24.g;
                                                            if (v3_0 == 0) {
                                                                v3_2 = v2_3.getGroupId();
                                                            } else {
                                                                int v3_1 = v3_0.getGroupId();
                                                                if (v3_1 == 0) {
                                                                } else {
                                                                    v3_2 = Integer.parseInt(v3_1);
                                                                }
                                                            }
                                                            int v3_4;
                                                            v2_3.setGroupId(v3_2);
                                                            v2_3.setReply(v14);
                                                            int v3_3 = p24.l;
                                                            if (v3_3 == 0) {
                                                                v3_4 = v2_3.getLivePlatform();
                                                            } else {
                                                                v3_4 = v3_3.getValue();
                                                            }
                                                            v2_3.setLivePlatform(v3_4);
                                                            int v3_5 = p24.requireActivity();
                                                            com.yunke.home.model.vo.InteractionDetailVO v7_2 = new android.content.Intent();
                                                            v7_2.putExtra("RETURN_DATA", new com.yunke.home.model.vo.InteractionDetailVO(v1_20, v2_3, p24.g0().g()));
                                                            v3_5.setResult(-1, v7_2);
                                                            p24.j0().x(v2_3, v1_20, p24.g0().g());
                                                            v3_7 = kotlin.l.a;
                                                        }
                                                        if (v3_7 == 0) {
                                                            com.yunke.api.live.model.LivePlatform v2_4 = p24.g;
                                                            if (v2_4 != null) {
                                                                com.yunke.api.live.model.LivePlatform v2_5 = v2_4.getGroupId();
                                                                if (v2_5 != null) {
                                                                    v5_0 = Integer.parseInt(v2_5);
                                                                }
                                                            }
                                                            com.yunke.home.model.vo.InteractionDetailVO v7_5 = v5_0;
                                                            java.util.List v11_3 = new java.util.Date();
                                                            kotlin.l v10_4 = new java.util.Date();
                                                            com.yunke.api.live.model.LivePlatform v2_6 = p24.l;
                                                            if (v2_6 == null) {
                                                                v2_6 = com.yunke.api.live.model.LivePlatform.DY;
                                                            }
                                                            com.yunke.home.model.db.table.InteractionMaterialEntity v4_7 = new com.yunke.home.model.db.table.InteractionMaterialEntity(0, v7_5, v8_2, v9, v10_4, v11_3, v12, 0, v14, v2_6.getValue(), 128, 0);
                                                            p24.j0().x(v4_7, v1_20, p24.g0().g());
                                                            androidx.fragment.app.FragmentActivity v5_3 = p24.requireActivity();
                                                            android.content.Intent v6_7 = new android.content.Intent();
                                                            v6_7.putExtra("RETURN_DATA", new com.yunke.home.model.vo.InteractionDetailVO(v1_20, v4_7, p24.g0().g()));
                                                            v5_3.setResult(-1, v6_7);
                                                        }
                                                        p24.requireActivity().finish();
                                                        return;
                                                    } else {
                                                        androidx.fragment.app.FragmentActivity v0_2 = p24.requireContext();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
                                                        com.android.lib.base.utils.l.a.d(v0_2, "请添加语音文件或输入文字回复");
                                                        return;
                                                    }
                                                } else {
                                                    androidx.fragment.app.FragmentActivity v0_3 = p24.requireContext();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "requireContext(...)");
                                                    com.android.lib.base.utils.l.a.d(v0_3, "请创建关键词");
                                                    return;
                                                }
                                                androidx.fragment.app.FragmentActivity v0_5 = p24.requireContext();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "requireContext(...)");
                                                com.android.lib.base.utils.l.a.d(v0_5, "请选择分组");
                                                return;
                                            } else {
                                                v8_2 = 0;
                                            }
                                        } else {
                                            v1_19 = 5;
                                            v6_8 = "直播前互动";
                                            v8_2 = v1_19;
                                        }
                                    } else {
                                        v1_19 = 2;
                                        v6_8 = "关注";
                                    }
                                } else {
                                    v1_19 = 4;
                                    v6_8 = "定时互动";
                                }
                            } else {
                                v1_19 = 1;
                                v6_8 = "点赞";
                            }
                            v1_20 = v6_8;
                        }
                    } else {
                        androidx.fragment.app.FragmentActivity v0_4 = p24.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v0_4, "请输入素材名称");
                        return;
                    }
                }
            }
            v0_5 = p24.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v0_5, "请选择分组");
            return;
        } else {
            androidx.fragment.app.FragmentActivity v0_6 = p24.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v0_6, "请选择直播平台");
            return;
        }
    }

    public static final void o0(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.z0();
        return;
    }

    public static final void p0(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.x0();
        return;
    }

    public static final void q0(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p1, android.widget.RadioGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        if (p3 != com.yunke.home.R$id.tv_type_comment) {
            com.lihang.ShadowLayout v1_1 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) p1.getVb()).clWords;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "clWords");
            x.c.e(v1_1);
            return;
        } else {
            com.lihang.ShadowLayout v1_4 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) p1.getVb()).clWords;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "clWords");
            x.c.r(v1_4);
            return;
        }
    }

    public static final void r0(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.f0().add(new com.yunke.home.ui.interactionbank.add.m(""));
        p2.t0();
        return;
    }

    public static synthetic void z(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.p0(p0, p1);
        return;
    }

    public final void d0()
    {
        int v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        String v2_2 = this.getString(com.yunke.home.R$string.dialog_back_page_title);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getString(...)");
        String v4_1 = this.getString(com.yunke.home.R$string.dialog_content_no_save);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getString(...)");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_3, v2_2, v4_1);
        v0_1.S(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$a(this));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    public final void e0(com.yunke.home.model.db.table.InteractionMaterialVoiceEntity p6, int p7)
    {
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$b v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        String v2_2 = this.getString(com.yunke.home.R$string.dialog_del_reply_voice_title);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getString(...)");
        String v4_1 = this.getString(com.yunke.home.R$string.dialog_del_voice_msg);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getString(...)");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_2, v2_2, v4_1);
        v0_1.S(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$b(this, p6, p7));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    public final com.yunke.home.ui.interactionbank.add.AddInteractionCommentTextAdapter f0()
    {
        return ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentTextAdapter) this.n.getValue());
    }

    public final com.yunke.home.ui.interactionbank.add.AddInteractionCommentVoiceAdapter g0()
    {
        return ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentVoiceAdapter) this.m.getValue());
    }

    public final androidx.lifecycle.Observer h0()
    {
        return ((androidx.lifecycle.Observer) this.p.getValue());
    }

    public final com.yunke.home.ui.voicebank.player.SimpleAudioPlayer i0()
    {
        return ((com.yunke.home.ui.voicebank.player.SimpleAudioPlayer) this.o.getValue());
    }

    public final com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel j0()
    {
        return ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel) this.a.getValue());
    }

    public final void k0()
    {
        java.util.Iterator v0_0 = this.d;
        if (v0_0 != null) {
            java.util.ArrayList v1_2 = v0_0.getReply();
            if (v1_2 != null) {
                java.util.Iterator v0_1 = kotlin.text.StringsKt__StringsKt.z0(v1_2, new String[] {"###"}), 0, 0, 6, 0);
                java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.p.t(v0_1, 10));
                java.util.Iterator v0_2 = v0_1.iterator();
                while (v0_2.hasNext()) {
                    v1_1.add(new com.yunke.home.ui.interactionbank.add.m(((String) v0_2.next())));
                }
                this.f0().b(v1_1);
            }
        }
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        android.os.Parcelable v3_4;
        super.onCreate(p3);
        android.os.Parcelable v3_3 = this.getArguments();
        com.yunke.home.model.vo.GroupVO v0_2 = 0;
        if (v3_3 == null) {
            v3_4 = 0;
        } else {
            v3_4 = ((com.yunke.home.model.db.table.InteractionMaterialEntity) v3_3.getParcelable("DATA"));
        }
        this.d = v3_4;
        android.os.Parcelable v3_1 = this.getArguments();
        if (v3_1 != null) {
            v0_2 = ((com.yunke.home.model.vo.GroupVO) v3_1.getParcelable("group_vo"));
        }
        this.g = v0_2;
        return;
    }

    public void onDestroyView()
    {
        com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog v0_0 = this.e;
        if (v0_0 != null) {
            v0_0.p();
        }
        com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog v0_1 = this.f;
        if (v0_1 != null) {
            v0_1.p();
        }
        super.onDestroyView();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.v0();
        this.initView();
        this.s0();
        this.k0();
        this.A0();
        return;
    }

    public final void s0()
    {
        long v0_0 = this.d;
        if (v0_0 != 0) {
            this.j0().w(v0_0.getId());
        }
        return;
    }

    public final void t0()
    {
        if (!this.f0().isEmpty()) {
            ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvAddText.setText("继续添加");
            return;
        } else {
            ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvAddText.setText("添加文字");
            return;
        }
    }

    public final void u0()
    {
        if (!this.g0().isEmpty()) {
            ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvAddVoiceFile.setText("继续添加");
            return;
        } else {
            ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvAddVoiceFile.setText("添加语音文件");
            return;
        }
    }

    public final void v0()
    {
        kotlin.l v0_4;
        kotlin.l v0_0 = this.d;
        if (v0_0 == null) {
            v0_4 = 0;
        } else {
            this.l = com.yunke.api.live.model.LivePlatformKt.intToLivePlatform(v0_0.getLivePlatform());
            this.c = v0_0.getName();
            int v2_2 = v0_0.getKeyword();
            int v1_6 = 0;
            if (v2_2 != 0) {
                int v2_3 = kotlin.text.StringsKt__StringsKt.z0(v2_2, new String[] {","}), 0, 0, 6, 0);
                if (v2_3 != 0) {
                    int v2_4 = v2_3.iterator();
                    int v3_1 = 0;
                    while (v2_4.hasNext()) {
                        Object v4_0 = v2_4.next();
                        int v5_0 = (v3_1 + 1);
                        if (v3_1 < 0) {
                            kotlin.collections.o.s();
                        }
                        this.b.add(new com.yunke.home.model.vo.ChooseLabelVO(((String) v4_0), 1, 0, 0, 12, 0));
                        v3_1 = v5_0;
                    }
                }
            }
            int v2_7 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).clWords;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "clWords");
            if (v0_0.getType() == 3) {
                v1_6 = 1;
            }
            int v1_12;
            x.c.s(v2_7, v1_6);
            int v1_8 = v0_0.getType();
            if (v1_8 == 0) {
                v1_12 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvTypeEnter.getId();
            } else {
                if (v1_8 == 1) {
                    v1_12 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvTypeLike.getId();
                } else {
                    if (v1_8 == 2) {
                        v1_12 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvTypeFollow.getId();
                    } else {
                        if (v1_8 == 3) {
                            v1_12 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvTypeComment.getId();
                        } else {
                            if (v1_8 == 4) {
                                v1_12 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvTypeDuration.getId();
                            } else {
                                if (v1_8 == 5) {
                                    v1_12 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvTypeStop.getId();
                                } else {
                                    v1_12 = ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvTypeComment.getId();
                                }
                            }
                        }
                    }
                }
            }
            ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).rgTypeGroup.check(v1_12);
            ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).etVoiceName.setText(v0_0.getName());
            ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.getVb()).tvChoosePlatform.setText(com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(com.yunke.api.live.model.LivePlatformKt.intToLivePlatform(v0_0.getLivePlatform())));
            v0_4 = kotlin.l.a;
        }
        if (v0_4 == null) {
            this.c = "添加素材";
        }
        return;
    }

    public final void w0(int p1)
    {
        this.f0().removeAt(p1);
        return;
    }

    public final void x0()
    {
        this.j0().n();
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$h v1_9 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "requireContext(...)");
        y1.a$a v0_14 = new com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment(v1_9);
        this.h = v0_14;
        v0_14.T(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$g(this));
        this.j0().s().removeObserver(this.h0());
        this.j0().s().observeForever(this.h0());
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$h v1_5 = Boolean.FALSE;
        new y1.a$a(this.requireContext()).i(v1_5).p(v1_5).h(0).o(0).k(0).s(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$h(this)).d(this.h).J();
        return;
    }

    public final void y0()
    {
        int v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        y1.a$a v0_8 = new com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog(v1_2);
        v0_8.W(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$i(this));
        int v1_8 = this.i;
        if (v1_8 != 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_8);
            int v1_1 = ((java.util.List) v1_8.getFirst());
            java.util.List v2_0 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
            v0_8.V(v1_1, ((java.util.List) v2_0.getSecond()));
        }
        this.f = v0_8;
        int v1_4 = Boolean.FALSE;
        new y1.a$a(this.requireContext()).i(v1_4).p(v1_4).h(0).k(0).o(0).d(this.f).J();
        return;
    }

    public final void z0()
    {
        int v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        com.yunke.home.ui.dialog.ChooseSinglePlatformDialog v0_1 = new com.yunke.home.ui.dialog.ChooseSinglePlatformDialog(v1_2);
        com.yunke.api.live.model.LivePlatform v5 = com.yunke.api.live.model.LivePlatform.XHS;
        com.yunke.api.live.model.LivePlatform v7 = com.yunke.api.live.model.LivePlatform.PDD;
        com.yunke.api.live.model.LivePlatform v9 = com.yunke.api.live.model.LivePlatform.MT;
        com.yunke.api.live.model.LivePlatform v11 = com.yunke.api.live.model.LivePlatform.SHOPEE;
        v0_1.setData(kotlin.collections.o.m(new com.yunke.api.live.model.LivePlatform[] {com.yunke.api.live.model.LivePlatform.DY, com.yunke.api.live.model.LivePlatform.LAZADA})));
        v0_1.R(new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$j(this));
        new y1.a$a(this.requireContext()).i(Boolean.TRUE).p(Boolean.FALSE).h(0).k(0).o(0).d(v0_1).J();
        return;
    }
}
