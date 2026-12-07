package com.yunke.home.ui.interactionbank.add.remote;
public final class AddInteractionDetailsFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$Companion Companion;
    public final kotlin.c a;
    public java.util.List b;
    public String c;
    public com.yunke.api.live.model.InteractionAction d;
    public com.lxj.xpopup.core.BasePopupView e;
    public com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog f;
    public com.yunke.home.model.vo.GroupVO g;
    public kotlin.Pair h;
    public com.yunke.api.live.model.LivePlatform i;
    public final kotlin.c j;
    public final kotlin.c k;
    public final kotlin.c l;

    static AddInteractionDetailsFragment()
    {
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.Companion = new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$Companion(0);
        return;
    }

    public AddInteractionDetailsFragment()
    {
        kotlin.c v0_15 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel), new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$special$$inlined$viewModels$default$3(v0_15), new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$special$$inlined$viewModels$default$4(0, v0_15), new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$special$$inlined$viewModels$default$5(this, v0_15));
        this.b = new java.util.ArrayList();
        this.c = "";
        this.j = kotlin.d.a(new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$addInteractionCommentVoiceAdapter$2(this));
        this.k = kotlin.d.a(new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$addInteractionCommentTextAdapter$2(this));
        this.l = kotlin.d.a(new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$simpleAudioPlayer$2(this));
        return;
    }

    public static synthetic void A(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.h0(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0, android.widget.RadioGroup p1, int p2)
    {
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.g0(p0, p1, p2);
        return;
    }

    public static synthetic void C(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.e0(p0, p1);
        return;
    }

    public static synthetic void D(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.i0(p0, p1);
        return;
    }

    public static synthetic void E(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.d0(p0, p1);
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0)
    {
        p0.W();
        return;
    }

    public static final synthetic void G(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0, com.yunke.api.live.model.InteractionReplyDetail p1, int p2)
    {
        p0.Y(p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentTextAdapter H(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0)
    {
        return p0.Z();
    }

    public static final synthetic com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter I(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0)
    {
        return p0.a0();
    }

    public static final synthetic com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog J(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.api.live.model.InteractionAction K(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0)
    {
        return p0.d;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView L(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0)
    {
        return p0.e;
    }

    public static final synthetic java.util.List M(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.home.ui.voicebank.player.SimpleAudioPlayer N(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0)
    {
        return p0.b0();
    }

    public static final synthetic com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel O(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0)
    {
        return p0.c0();
    }

    public static final synthetic void P(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0)
    {
        p0.j0();
        return;
    }

    public static final synthetic void Q(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0)
    {
        p0.k0();
        return;
    }

    public static final synthetic void R(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0, int p1)
    {
        p0.l0(p1);
        return;
    }

    public static final synthetic void S(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0, kotlin.Pair p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void T(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0, com.yunke.api.live.model.LivePlatform p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void U(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0, com.lxj.xpopup.core.BasePopupView p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void V(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0)
    {
        p0.m0();
        return;
    }

    private final void W()
    {
        int v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        String v2_2 = this.getString(com.yunke.home.R$string.dialog_back_page_title);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getString(...)");
        String v4_1 = this.getString(com.yunke.home.R$string.dialog_content_no_save);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getString(...)");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_3, v2_2, v4_1);
        v0_1.S(new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$a(this));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final com.yunke.home.ui.interactionbank.add.AddInteractionCommentTextAdapter Z()
    {
        return ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentTextAdapter) this.k.getValue());
    }

    private final com.yunke.home.ui.voicebank.player.SimpleAudioPlayer b0()
    {
        return ((com.yunke.home.ui.voicebank.player.SimpleAudioPlayer) this.l.getValue());
    }

    public static final void d0(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel.n(p1.c0(), 0, 1, 0);
        return;
    }

    public static final void e0(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p20, android.view.View p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "this$0");
        if (p20.i != null) {
            String v5 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) p20.getVb()).etVoiceName.getText().toString();
            if (v5.length() != 0) {
                java.util.Iterator v6;
                String v1_19 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) p20.getVb()).rgTypeGroup.getCheckedRadioButtonId();
                if (v1_19 != ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) p20.getVb()).tvTypeComment.getId()) {
                    String v1_21;
                    if (v1_19 != ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) p20.getVb()).tvTypeLike.getId()) {
                        if (v1_19 != ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) p20.getVb()).tvTypeDuration.getId()) {
                            if (v1_19 != ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) p20.getVb()).tvTypeFollow.getId()) {
                                if (v1_19 != ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) p20.getVb()).tvTypeStop.getId()) {
                                    if (v1_19 != ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) p20.getVb()).tvTypeEnter.getId()) {
                                        v6 = "danmu";
                                        if ((!p20.b.isEmpty()) || (!kotlin.jvm.internal.Intrinsics.areEqual(v6, "danmu"))) {
                                            java.util.ArrayList v9_1 = new java.util.ArrayList();
                                            String v1_29 = p20.Z().g().iterator();
                                            while (v1_29.hasNext()) {
                                                com.yunke.api.live.model.InteractionAction v3_4 = ((com.yunke.home.ui.interactionbank.add.m) v1_29.next());
                                                if (v3_4.a().length() > 0) {
                                                    v9_1.add(new com.yunke.api.live.model.InteractionReplyDetail(v3_4.a(), "text", 0, 0, 12, 0));
                                                }
                                            }
                                            com.yunke.api.live.model.InteractionReplyDetail v10_2 = p20.a0().g();
                                            if ((!v10_2.isEmpty()) || (!v9_1.isEmpty())) {
                                                String v7;
                                                kotlin.l v2_0 = 0;
                                                if (!p20.b.isEmpty()) {
                                                    v7 = kotlin.collections.CollectionsKt___CollectionsKt.k0(p20.b, ",", 0, 0, 0, 0, com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$initView$7$keyword$1.INSTANCE, 30, 0);
                                                } else {
                                                    v7 = 0;
                                                }
                                                String v1_6;
                                                String v1_5 = p20.d;
                                                if (v1_5 == null) {
                                                    v1_6 = 0;
                                                } else {
                                                    String v4_1;
                                                    v1_5.setName(v5);
                                                    v1_5.setAction(v6);
                                                    v1_5.setValue(v7);
                                                    v1_5.setTextDetails(v9_1);
                                                    String v4_0 = p20.i;
                                                    if (v4_0 == null) {
                                                        v4_1 = v1_5.getPlatform();
                                                    } else {
                                                        v4_1 = v4_0.getNameStr();
                                                        if (v4_1 == null) {
                                                        }
                                                    }
                                                    v1_5.setPlatform(v4_1);
                                                    v1_5.setVoiceDetails(v10_2);
                                                    String v4_2 = p20.g;
                                                    if (v4_2 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
                                                        v4_2 = 0;
                                                    }
                                                    v1_5.setGroupId(v4_2.getGroupId());
                                                    p20.c0().q(v1_5);
                                                    v1_6 = kotlin.l.a;
                                                }
                                                if (v1_6 == null) {
                                                    String v1_7 = p20.g;
                                                    if (v1_7 != null) {
                                                        v2_0 = v1_7;
                                                    } else {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
                                                    }
                                                    String v1_10;
                                                    String v11_1 = v2_0.getGroupId();
                                                    String v1_9 = p20.i;
                                                    if (v1_9 == null) {
                                                        v1_10 = com.yunke.api.live.model.LivePlatform.DY.getNameStr();
                                                    } else {
                                                        v1_10 = v1_9.getNameStr();
                                                        if (v1_10 == null) {
                                                        }
                                                    }
                                                    p20.c0().q(new com.yunke.api.live.model.InteractionAction("", v5, v6, v7, v1_10, v9_1, v10_2, v11_1));
                                                }
                                                return;
                                            } else {
                                                com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel v0_2 = p20.requireContext();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
                                                com.android.lib.base.utils.l.a.d(v0_2, "请添加语音文件或输入文字回复");
                                                return;
                                            }
                                        } else {
                                            com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel v0_3 = p20.requireContext();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "requireContext(...)");
                                            com.android.lib.base.utils.l.a.d(v0_3, "请创建关键词");
                                            return;
                                        }
                                    } else {
                                        v1_21 = "incre_user";
                                    }
                                } else {
                                    v1_21 = "incre_before_close";
                                }
                            } else {
                                v1_21 = "incre_follow";
                            }
                        } else {
                            v1_21 = "incre_duration";
                        }
                    } else {
                        v1_21 = "incre_like";
                    }
                    v6 = v1_21;
                }
            } else {
                com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel v0_4 = p20.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v0_4, "请输入素材名称");
                return;
            }
        } else {
            com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel v0_5 = p20.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v0_5, "请选择直播平台");
            return;
        }
    }

    public static final void f0(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.n0();
        return;
    }

    public static final void g0(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p1, android.widget.RadioGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        if (p3 != com.yunke.home.R$id.tv_type_comment) {
            com.lihang.ShadowLayout v1_1 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) p1.getVb()).clWords;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "clWords");
            x.c.e(v1_1);
            return;
        } else {
            com.lihang.ShadowLayout v1_4 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) p1.getVb()).clWords;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "clWords");
            x.c.r(v1_4);
            return;
        }
    }

    public static final void h0(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.Z().add(new com.yunke.home.ui.interactionbank.add.m(""));
        p2.j0();
        return;
    }

    public static final void i0(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.l v1_3 = Boolean.FALSE;
        com.lxj.xpopup.core.BasePopupView v4_3 = new y1.a$a(p3.requireContext()).m(1).j(v1_3).n(1).l(v1_3);
        kotlin.l v1_0 = p3.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
        com.yunke.home.ui.dialog.AddInteractionVoiceDialog v0_1 = new com.yunke.home.ui.dialog.AddInteractionVoiceDialog(v1_0);
        v0_1.T(new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$d(p3));
        com.lxj.xpopup.core.BasePopupView v4_5 = v4_3.d(v0_1);
        p3.e = v4_5;
        if (v4_5 != null) {
            v4_5.J();
        }
        return;
    }

    private final void initView()
    {
        ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$c(this));
        ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).titleBar.H(this.c);
        ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).rgTypeGroup.setOnCheckedChangeListener(new com.yunke.home.ui.interactionbank.add.remote.a(this));
        ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).rvReplyVoice.setAdapter(this.a0());
        android.widget.RadioButton v0_35 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).rvReplyVoice;
        String v2_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
        v0_35.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_1, 5)));
        ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).rvReplyText.setAdapter(this.Z());
        android.widget.RadioButton v0_41 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).rvReplyText;
        String v2_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "requireContext(...)");
        v0_41.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_3, 5)));
        ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).llAddText.setOnClickListener(new com.yunke.home.ui.interactionbank.add.remote.b(this));
        ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).llAddVoiceFile.setOnClickListener(new com.yunke.home.ui.interactionbank.add.remote.c(this));
        ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).llChooseLabel.setOnClickListener(new com.yunke.home.ui.interactionbank.add.remote.d(this));
        ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvCommentWords.setAdapter(new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$e(this, this.b));
        ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvAdd.setOnClickListener(new com.yunke.home.ui.interactionbank.add.remote.e(this));
        ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvChoosePlatform.setOnClickListener(new com.yunke.home.ui.interactionbank.add.remote.f(this));
        if (!com.yunke.base.YKAppContext.Companion.getContext().getLiveService().useNewInteractionService()) {
            android.widget.RadioButton v0_9 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvTypeEnter;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "tvTypeEnter");
            x.c.r(v0_9);
            android.widget.RadioButton v0_12 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvTypeLike;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "tvTypeLike");
            x.c.r(v0_12);
            android.widget.RadioButton v0_15 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvTypeFollow;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "tvTypeFollow");
            x.c.r(v0_15);
            android.widget.RadioButton v6_3 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvTypeStop;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "tvTypeStop");
            x.c.r(v6_3);
            return;
        } else {
            android.widget.RadioButton v0_19 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvTypeEnter;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_19, "tvTypeEnter");
            x.c.e(v0_19);
            android.widget.RadioButton v0_23 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvTypeLike;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_23, "tvTypeLike");
            x.c.e(v0_23);
            android.widget.RadioButton v0_26 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvTypeFollow;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_26, "tvTypeFollow");
            x.c.e(v0_26);
            android.widget.RadioButton v6_6 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvTypeStop;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "tvTypeStop");
            x.c.e(v6_6);
            return;
        }
    }

    private final void j0()
    {
        if (!this.Z().isEmpty()) {
            ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvAddText.setText("继续添加");
            return;
        } else {
            ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvAddText.setText("添加文字");
            return;
        }
    }

    private final void k0()
    {
        if (!this.a0().isEmpty()) {
            ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvAddVoiceFile.setText("继续添加");
            return;
        } else {
            ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvAddVoiceFile.setText("添加语音文件");
            return;
        }
    }

    private final void l0(int p1)
    {
        this.Z().removeAt(p1);
        return;
    }

    private final void m0()
    {
        int v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        y1.a$a v0_8 = new com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog(v1_2);
        v0_8.W(new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$g(this));
        int v1_8 = this.h;
        if (v1_8 != 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_8);
            int v1_1 = ((java.util.List) v1_8.getFirst());
            java.util.List v2_0 = this.h;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
            v0_8.V(v1_1, ((java.util.List) v2_0.getSecond()));
        }
        this.f = v0_8;
        int v1_4 = Boolean.FALSE;
        new y1.a$a(this.requireContext()).i(v1_4).p(v1_4).h(0).k(0).o(0).d(this.f).J();
        return;
    }

    private final void n0()
    {
        int v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        com.yunke.home.ui.dialog.ChooseSinglePlatformDialog v0_1 = new com.yunke.home.ui.dialog.ChooseSinglePlatformDialog(v1_3);
        com.yunke.api.live.model.LivePlatform v5 = com.yunke.api.live.model.LivePlatform.XHS;
        com.yunke.api.live.model.LivePlatform v7 = com.yunke.api.live.model.LivePlatform.PDD;
        com.yunke.api.live.model.LivePlatform v9 = com.yunke.api.live.model.LivePlatform.MT;
        v0_1.setData(kotlin.collections.o.m(new com.yunke.api.live.model.LivePlatform[] {com.yunke.api.live.model.LivePlatform.DY, com.yunke.api.live.model.LivePlatform.TIKTOK})));
        v0_1.R(new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$h(this));
        new y1.a$a(this.requireContext()).i(Boolean.TRUE).p(Boolean.FALSE).h(0).k(0).o(0).d(v0_1).J();
        return;
    }

    private final void o0()
    {
        this.c0().k().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$f(new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$subscribeData$1(this)));
        this.c0().l().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$f(new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$subscribeData$2(this)));
        this.c0().i().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$f(new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$subscribeData$3(this)));
        androidx.lifecycle.LiveData v0_7 = this.c0().j();
        androidx.lifecycle.LifecycleOwner v1_2 = this.getViewLifecycleOwner();
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$f v4_1 = new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$f;
        v4_1(new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$subscribeData$4(this));
        v0_7.observe(v1_2, v4_1);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.f0(p0, p1);
        return;
    }

    public final void X()
    {
        java.util.List v0_0 = this.d;
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter v1_0 = 0;
        if (v0_0 != null) {
            this.i = v0_0.getLivePlatform();
            this.c = v0_0.getName();
            java.util.ArrayList v3_0 = v0_0.getValue();
            if (v3_0 != null) {
                java.util.Iterator v2_15 = kotlin.text.StringsKt__StringsKt.z0(v3_0, new String[] {","}), 0, 0, 6, 0);
                if (v2_15 != null) {
                    java.util.Iterator v2_16 = v2_15.iterator();
                    java.util.ArrayList v3_10 = 0;
                    while (v2_16.hasNext()) {
                        String v4_5 = v2_16.next();
                        com.yunke.home.ui.interactionbank.add.m v5_5 = (v3_10 + 1);
                        if (v3_10 < null) {
                            kotlin.collections.o.s();
                        }
                        this.b.add(new com.yunke.home.model.vo.ChooseLabelVO(((String) v4_5), 1, 0, 0, 12, 0));
                        v3_10 = v5_5;
                    }
                }
            }
            java.util.Iterator v2_2;
            java.util.Iterator v2_19 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).clWords;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_19, "clWords");
            x.c.s(v2_19, kotlin.jvm.internal.Intrinsics.areEqual(v0_0.getAction(), "danmu"));
            java.util.Iterator v2_21 = v0_0.getAction();
            switch (v2_21.hashCode()) {
                case -224019169:
                    if (v2_21.equals("incre_follow")) {
                        v2_2 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvTypeFollow.getId();
                    } else {
                        v2_2 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvTypeComment.getId();
                    }
                    break;
                case 95351033:
                    if (v2_21.equals("danmu")) {
                        v2_2 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvTypeComment.getId();
                    }
                    break;
                case 1058659366:
                    if (v2_21.equals("incre_before_close")) {
                        v2_2 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvTypeStop.getId();
                    }
                    break;
                case 1407759493:
                    if (v2_21.equals("incre_like")) {
                        v2_2 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvTypeLike.getId();
                    }
                    break;
                case 1408037049:
                    if (v2_21.equals("incre_user")) {
                        v2_2 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvTypeEnter.getId();
                    }
                    break;
                case 1467100034:
                    if (v2_21.equals("incre_duration")) {
                        v2_2 = ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvTypeDuration.getId();
                    }
                    break;
                default:
            }
            ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).rgTypeGroup.check(v2_2);
            ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).etVoiceName.setText(v0_0.getName());
            ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.getVb()).tvChoosePlatform.setText(com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(v0_0.getLivePlatform()));
            java.util.Iterator v2_13 = v0_0.getTextDetails();
            if (v2_13 != null) {
                java.util.ArrayList v3_8 = new java.util.ArrayList();
                java.util.Iterator v2_14 = v2_13.iterator();
                while (v2_14.hasNext()) {
                    com.yunke.home.ui.interactionbank.add.m v5_4;
                    String v4_3 = ((com.yunke.api.live.model.InteractionReplyDetail) v2_14.next());
                    com.yunke.home.ui.interactionbank.add.m v5_0 = v4_3.getReply();
                    if ((v5_0 != null) && (v5_0.length() != 0)) {
                        String v4_4 = v4_3.getReply();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_4);
                        v5_4 = new com.yunke.home.ui.interactionbank.add.m(v4_4);
                    } else {
                        v5_4 = 0;
                    }
                    if (v5_4 != null) {
                        v3_8.add(v5_4);
                    }
                }
                this.Z().b(v3_8);
            }
            com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter v1_2 = v0_0.getVoiceDetails();
            if ((v1_2 != null) && (!v1_2.isEmpty())) {
                com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter v1_4 = this.a0();
                java.util.List v0_1 = v0_0.getVoiceDetails();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                v1_4.b(v0_1);
            }
            v1_0 = kotlin.l.a;
        }
        if (v1_0 == null) {
            this.c = "添加素材";
        }
        return;
    }

    public final void Y(com.yunke.api.live.model.InteractionReplyDetail p5, int p6)
    {
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$b v0_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
        String v1_2 = this.getString(com.yunke.home.R$string.dialog_del_reply_voice_title);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getString(...)");
        String v3_1 = this.getString(com.yunke.home.R$string.dialog_del_voice_msg);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getString(...)");
        com.yunke.home.ui.dialog.DelDialog v5_1 = new com.yunke.home.ui.dialog.DelDialog(v0_2, v1_2, v3_1);
        v5_1.S(new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$b(this, p6));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v5_1).J();
        return;
    }

    public final com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter a0()
    {
        return ((com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter) this.j.getValue());
    }

    public final com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel c0()
    {
        return ((com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel) this.a.getValue());
    }

    public void onCreate(android.os.Bundle p3)
    {
        int v3_6;
        super.onCreate(p3);
        int v3_4 = this.getArguments();
        if (v3_4 == 0) {
            v3_6 = 0;
        } else {
            v3_6 = ((com.yunke.api.live.model.InteractionAction) v3_4.getParcelable("DATA"));
        }
        int v3_2;
        this.d = v3_6;
        int v3_1 = this.getArguments();
        if (v3_1 == 0) {
            v3_2 = 0;
        } else {
            v3_2 = ((com.yunke.home.model.vo.GroupVO) v3_1.getParcelable("group_vo"));
        }
        if (v3_2 != 0) {
            this.g = v3_2;
            return;
        } else {
            com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
            return;
        }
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
        this.X();
        this.initView();
        this.o0();
        return;
    }
}
