package com.yunke.helper.ui.followersWork.tiktok;
public final class TiktokFollowerSettingActivity extends com.yunke.helper.ui.base.BaseActivity {
    public static final int g = 8;
    private final String a;
    private com.yunke.helper.ui.databinding.ActivityTiktokFollowersSettingBinding b;
    private final kotlin.Lazy c;
    private com.yunke.repository.model.TiktokFollowersTaskModel d;
    private final java.util.List e;
    private final String f;

    static TiktokFollowerSettingActivity()
    {
        return;
    }

    public TiktokFollowerSettingActivity()
    {
        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity v0_1 = ;
v0_1.a = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.getSimpleName();
        v0_1.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM), new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity$special$$inlined$viewModels$default$2(v0_1), new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity$special$$inlined$viewModels$default$1(v0_1), new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity$special$$inlined$viewModels$default$3(0, v0_1));
        v0_1.d = new com.yunke.repository.model.TiktokFollowersTaskModel("tiktok", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 262142, 0);
        v0_1.e = new java.util.ArrayList();
        v0_1.f = "tiktok";
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.X(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.Z(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.Y(p0, p1);
        return;
    }

    public static final synthetic void M(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p0)
    {
        p0.U();
        return;
    }

    public static final synthetic void N(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p0)
    {
        p0.V();
        return;
    }

    public static final synthetic void O(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p0)
    {
        p0.b0();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityTiktokFollowersSettingBinding P(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p0)
    {
        return p0.b;
    }

    public static final synthetic java.util.List Q(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.repository.model.TiktokFollowersTaskModel R(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p0)
    {
        return p0.d;
    }

    public static final synthetic void S(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p0, int p1)
    {
        p0.g0(p1);
        return;
    }

    public static final synthetic void T(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p0, com.yunke.repository.model.TiktokFollowersTaskModel p1)
    {
        p0.d = p1;
        return;
    }

    private final void U()
    {
        android.content.pm.ShortcutManager v0_2 = ((android.content.pm.ShortcutManager) this.getSystemService(android.content.pm.ShortcutManager));
        if ((v0_2 != null) && (v0_2.isRequestPinShortcutSupported() == 1)) {
            android.content.pm.ShortcutInfo v1_1 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("myapp://tiktoktokerfollowers")).setClass(this, com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "Intent(Intent.ACTION_VIE…toryActivity::class.java)");
            android.content.pm.ShortcutInfo v1_3 = new android.content.pm.ShortcutInfo$Builder(this, "dytkfollowers").setShortLabel("AI账号运营").setLongLabel("AI账号运营").setIcon(android.graphics.drawable.Icon.createWithResource(this, 2131233240)).setIntent(v1_1).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "Builder(this, \"dytkfollo…                 .build()");
            v0_2.requestPinShortcut(v1_3, android.app.PendingIntent.getBroadcast(this, 0, v0_2.createShortcutResultIntent(v1_3), 67108864).getIntentSender());
        }
        return;
    }

    private final void V()
    {
        new com.lxj.xpopup.XPopup$Builder(this).r(new com.yunke.helper.dialog.BackToastDialog(this, "").a0(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity$backDialog$1(this))).P();
        return;
    }

    private final void W()
    {
        android.widget.TextView v0_0 = this.b;
        com.yunke.helper.ui.followersWork.tiktok.c v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvAddKj.setOnClickListener(new com.yunke.helper.ui.followersWork.tiktok.a(this));
        android.widget.TextView v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titleBar.D(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity$bindListener$2(this));
        android.widget.TextView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.etIndustry.addTextChangedListener(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity$bindListener$3(this));
        android.widget.TextView v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.cbCommentFilterWordsTiwtle.setOnClickListener(new com.yunke.helper.ui.followersWork.tiktok.b(this));
        android.widget.TextView v0_7 = this.b;
        if (v0_7 != null) {
            v1_0 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvStartToker.setOnClickListener(new com.yunke.helper.ui.followersWork.tiktok.c(this));
        return;
    }

    private static final void X(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        new com.lxj.xpopup.XPopup$Builder(p2).r(new com.yunke.helper.dialog.TiktokKjDialog(p2).a0(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity$bindListener$1$1(p2))).P();
        return;
    }

    private static final void Y(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.f0();
        return;
    }

    private static final void Z(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.h0();
        return;
    }

    private final void a0()
    {
        this.e0().c().observe(this, new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity$bindLiveData$1(this)));
        this.e0().d().observe(this, new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity$bindLiveData$2(this)));
        return;
    }

    private final void b0()
    {
        com.zhy.view.flowlayout.b v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tflCommentFilterWords.getAdapter().e();
        return;
    }

    private final com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM e0()
    {
        return ((com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM) this.c.getValue());
    }

    private final void f0()
    {
        com.lxj.xpopup.core.BasePopupView v0_1 = new com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment(this);
        v0_1.e0("11");
        v0_1.a0(this.e);
        v0_1.k0(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity$initDialog$1(this));
        int v2_0 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(this).M(v2_0).j0(v2_0).H(0).d0(0).r(v0_1).P();
        return;
    }

    private final void g0(int p6)
    {
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseCommentGroupView v0_0 = this.b;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v4_0;
        int v3 = 1;
        if (p6 != 1) {
            v4_0 = "目标行业";
        } else {
            v4_0 = "目标账号";
        }
        v0_0.tvIndustryTitle.setText(v4_0);
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseCommentGroupView v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        String v4_1;
        if (p6 != 1) {
            v4_1 = "输入搜索的行业";
        } else {
            v4_1 = "输入对方抖音号或抖音昵称";
        }
        v0_1.etIndustry.setHint(v4_1);
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseCommentGroupView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.typeChooseFollowerFrom.l(p6);
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseCommentGroupView v0_5 = this.b;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (p6 != 2) {
            v3 = 0;
        }
        v1_0.typeChooseCommentGrow.k(v3);
        return;
    }

    private final void h0()
    {
        this.d.setPlatform(this.f);
        com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM v1_38 = this.d;
        com.yunke.repository.model.TiktokFollowersTaskModel v2_0 = this.b;
        String v4_0 = 0;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        v1_38.setType(v2_0.viewFollowChooseTask.getChooseId());
        com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM v1_12 = this.b;
        if (v1_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_12 = 0;
        }
        com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM v1_33 = v1_12.etIndustry.getText().toString();
        int v5 = 1;
        if (v1_33.length() != 0) {
            this.d.setTarget(v1_33);
            com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM v1_37 = this.d;
            com.yunke.repository.model.TiktokFollowersTaskModel v2_17 = this.b;
            if (v2_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_17 = 0;
            }
            v1_37.setFollowSource(v2_17.typeChooseFollowerFrom.g(this.d.getType()));
            if (!android.text.TextUtils.isEmpty(this.d.getFollowSource())) {
                int v7 = 2;
                if (!kotlin.text.StringsKt.contains$default(this.d.getFollowSource(), "3", 0, 2, 0)) {
                    this.d.setCommentFilterWords("");
                } else {
                    if (!this.e.isEmpty()) {
                        com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM v1_48 = this.e;
                        boolean v6_20 = new java.util.ArrayList();
                        com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM v1_49 = v1_48.iterator();
                        while (v1_49.hasNext()) {
                            String v8_3 = v1_49.next();
                            java.util.List v9_1 = ((com.yunke.repository.db.table.TokerTiktokLabelModel) v8_3);
                            if ((v9_1.isChoose()) && (!kotlin.jvm.internal.Intrinsics.areEqual(v9_1.getName(), "add"))) {
                                v6_20.add(v8_3);
                            }
                        }
                        com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM v1_51 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v6_20, 10));
                        boolean v6_21 = v6_20.iterator();
                        while (v6_21.hasNext()) {
                            v1_51.add(((com.yunke.repository.db.table.TokerTiktokLabelModel) v6_21.next()).getName());
                        }
                        this.d.setCommentFilterWords(kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.toMutableList(v1_51), ",", 0, 0, 0, 0, 0, 62, 0));
                    } else {
                        com.yunke.helper.utils.AiDialogUtil.a.a(this, "请选择关键词");
                        return;
                    }
                }
                this.d.setFollowMethod(2);
                com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM v1_54 = this.d;
                boolean v6_0 = this.b;
                if (!v6_0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_0 = 0;
                }
                v1_54.setFollowMax(v6_0.followNumberView.getMaxAge());
                com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM v1_1 = this.d;
                boolean v6_3 = this.b;
                if (!v6_3) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_3 = 0;
                }
                v1_1.setFollowMin(v6_3.followNumberView.getMinAge());
                com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM v1_2 = this.d;
                boolean v6_6 = this.b;
                if (!v6_6) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_6 = 0;
                }
                v1_2.setPmMethod(v6_6.typeChooseCommentGrow.getChooseId());
                com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM v1_3 = this.d;
                boolean v6_9 = this.b;
                if (!v6_9) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_9 = 0;
                }
                v1_3.setPmScript(v6_9.typeChooseCommentGrow.getContent());
                if ((this.d.getType() != 1) || (this.d.getPmMethod() != 3)) {
                    if ((this.d.getPmMethod() == 3) || (!android.text.TextUtils.isEmpty(this.d.getPmScript()))) {
                        com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM v1_14 = this.b;
                        if (v1_14 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_14 = 0;
                        }
                        com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM v1_17 = v1_14.etLookTime1.getText().toString();
                        boolean v6_13 = this.b;
                        if (v6_13) {
                            v4_0 = v6_13;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        int v3_2 = v4_0.etLookTime2.getText().toString();
                        String v4_1 = this.d;
                        if (!android.text.TextUtils.isEmpty(v1_17)) {
                            v5 = Integer.parseInt(v1_17);
                        }
                        v4_1.setFrequencyLeft(v5);
                        com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM v1_18 = this.d;
                        if (!android.text.TextUtils.isEmpty(v3_2)) {
                            v7 = Integer.parseInt(v3_2);
                        }
                        v1_18.setFrequencyRight(v7);
                        if (this.d.getFrequencyLeft() <= 9) {
                            if (this.d.getFrequencyRight() <= 10) {
                                if (this.d.getFrequencyRight() > this.d.getFrequencyLeft()) {
                                    this.e0().i(this.d);
                                    return;
                                } else {
                                    com.yunke.helper.utils.AiDialogUtil.a.a(this, "设置小于10分钟内的时间");
                                    return;
                                }
                            } else {
                                com.yunke.helper.utils.AiDialogUtil.a.a(this, "请设置小于10分钟内的时间");
                                return;
                            }
                        } else {
                            com.yunke.helper.utils.AiDialogUtil.a.a(this, "请设置小于10分钟内的时间");
                            return;
                        }
                    } else {
                        com.yunke.helper.utils.AiDialogUtil.a.a(this, "输入私信内容");
                        return;
                    }
                } else {
                    com.yunke.helper.utils.AiDialogUtil.a.a(this, "请选择私信内容");
                    return;
                }
            } else {
                com.yunke.helper.utils.AiDialogUtil.a.a(this, "请选择关注来源");
                return;
            }
        } else {
            com.yunke.repository.model.TiktokFollowersTaskModel v2_15;
            if (this.d.getType() != 1) {
                v2_15 = "输入搜索的行业";
            } else {
                v2_15 = "输入对方抖音号或抖音昵称";
            }
            com.yunke.helper.utils.AiDialogUtil.a.a(this, v2_15);
            return;
        }
    }

    private final void initView()
    {
        com.zhy.view.flowlayout.TagFlowLayout v0_0 = this.b;
        java.util.List v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.typeChooseFollowerFrom.setOnTaskTypeSelectedListener(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity$initView$1(this));
        com.zhy.view.flowlayout.TagFlowLayout v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.typeChooseFollowerFrom.n(1, 1);
        com.zhy.view.flowlayout.TagFlowLayout v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.typeChooseCommentGrow.m(2, 1);
        com.zhy.view.flowlayout.TagFlowLayout v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.followNumberView.d(0, 200);
        com.zhy.view.flowlayout.TagFlowLayout v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.viewFollowChooseTask.settingBean(1);
        com.zhy.view.flowlayout.TagFlowLayout v0_9 = this.b;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.viewFollowChooseTask.setOnTaskTypeSelectedListener(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity$initView$2(this));
        com.zhy.view.flowlayout.TagFlowLayout v0_11 = this.b;
        if (v0_11 != null) {
            v1_0 = v0_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tflCommentFilterWords.setAdapter(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity$initView$3(this, this.e));
        this.g0(1);
        return;
    }

    public final java.util.List c0(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "input");
        if (p8.length() != 0) {
            java.util.Iterator v8_1 = kotlin.text.StringsKt.split$default(p8, new String[] {","}), 0, 0, 6, 0);
            java.util.ArrayList v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_1, 10));
            java.util.Iterator v8_2 = v8_1.iterator();
            while (v8_2.hasNext()) {
                v0_2.add(kotlin.text.StringsKt.trim(((String) v8_2.next())).toString());
            }
            return v0_2;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public final String d0()
    {
        return this.a;
    }

    public final void i0(int p4)
    {
        new com.lxj.xpopup.XPopup$Builder(this).r(new com.yunke.helper.dialog.AiPointReminderDialog(this, p4).a0(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity$showAiDialog$1(p4, this))).P();
        return;
    }

    public void onBackPressed()
    {
        com.yunke.util.j.a(this.a, "onBackPressed");
        this.V();
        return;
    }

    protected void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM v3_3 = this.getWindow();
        v3_3.clearFlags(67108864);
        v3_3.getDecorView().setSystemUiVisibility(9472);
        v3_3.addFlags(-2147483648);
        v3_3.setStatusBarColor(0);
        com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM v3_2 = com.yunke.helper.ui.databinding.ActivityTiktokFollowersSettingBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "inflate(LayoutInflater.from(this))");
        this.b = v3_2;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        this.setContentView(v3_2.getRoot());
        this.initView();
        this.a0();
        this.W();
        this.e0().h(this.f);
        return;
    }

    protected void onResume()
    {
        super.onResume();
        return;
    }
}
