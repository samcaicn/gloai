package com.yunke.helper.ui.followersWork.tiktok;
public final class TiktokFollowersHistoryActivity extends com.yunke.helper.ui.base.BaseActivity implements android.view.View$OnClickListener {
    public static final int k = 8;
    private com.yunke.helper.ui.databinding.ActivityTiktokFollowersHistoryPageBinding a;
    private final kotlin.Lazy b;
    private final kotlin.Lazy c;
    private com.yunke.helper.ui.tiktok.adapter.TiktokFollowerHistoryAdapter d;
    private final String e;
    private com.yunke.repository.model.TiktokFollowersTaskModel f;
    private boolean g;
    private String h;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener i;
    private long j;

    static TiktokFollowersHistoryActivity()
    {
        return;
    }

    public TiktokFollowersHistoryActivity()
    {
        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity v0_1 = ;
v0_1.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM), new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$special$$inlined$viewModels$default$2(v0_1), new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$special$$inlined$viewModels$default$1(v0_1), new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$special$$inlined$viewModels$default$3(0, v0_1));
        v0_1.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM), new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$special$$inlined$viewModels$default$5(v0_1), new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$special$$inlined$viewModels$default$4(v0_1), new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$special$$inlined$viewModels$default$6(0, v0_1));
        v0_1.e = "tiktok";
        v0_1.f = new com.yunke.repository.model.TiktokFollowersTaskModel("tiktok", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 262142, 0);
        v0_1.h = "1";
        v0_1.i = new com.yunke.helper.ui.followersWork.tiktok.d(v0_1);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p0)
    {
        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.Z(p0);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.a0(p0, p1, p2, p3);
        return;
    }

    public static final synthetic String L(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p0, String p1)
    {
        return p0.W(p1);
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityTiktokFollowersHistoryPageBinding M(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.repository.model.TiktokFollowersTaskModel N(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.helper.ui.tiktok.adapter.TiktokFollowerHistoryAdapter O(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p0)
    {
        return p0.d;
    }

    public static final synthetic String P(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM Q(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p0)
    {
        return p0.X();
    }

    public static final synthetic void R(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p0, com.yunke.repository.model.TiktokFollowersTaskModel p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p0, boolean p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void T(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p0)
    {
        p0.d0();
        return;
    }

    private final void U()
    {
        com.hjq.bar.TitleBar v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$bindListener$1(this));
        return;
    }

    private final void V()
    {
        this.X().e().observeStatus(this, new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$bindLiveData$1(this));
        this.X().e().observe(this, new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$bindLiveData$2(this)));
        this.X().d().observe(this, new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$bindLiveData$3(this)));
        this.X().b().observe(this, new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$bindLiveData$4(this)));
        return;
    }

    private final String W(String p4)
    {
        try {
            String v0_2 = String.format("%.2f", java.util.Arrays.copyOf(new Object[] {Double.valueOf(Double.parseDouble(p4))}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "format(format, *args)");
            return v0_2;
        } catch (NumberFormatException) {
            return p4;
        }
    }

    private final com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM X()
    {
        return ((com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM) this.b.getValue());
    }

    private final com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM Y()
    {
        return ((com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM) this.c.getValue());
    }

    private static final void Z(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        p3.X().f(p3.e, 0, 1);
        return;
    }

    private static final void a0(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p5, com.chad.library.adapter.base.BaseQuickAdapter p6, android.view.View p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "v");
        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$2 v6_1 = p5.d;
        if (v6_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v6_1 = 0;
        }
        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$2 v6_19 = ((com.yunke.repository.model.TiktokFollowersPushTaskModel) v6_1.getData().get(p8));
        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$1 v4 = "";
        switch (p7.getId()) {
            case 2131362552:
                if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                    com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$2 v6_9 = v6_19.getFollower();
                    if (v6_9 != null) {
                        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$2 v6_10 = v6_9.getThirdUserId();
                        if (v6_10 != null) {
                            v4 = v6_10;
                        }
                    }
                    com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$2 v6_12 = new StringBuilder();
                    v6_12.append("-----thirdUserId=");
                    v6_12.append(v4);
                    com.yunke.util.j.a("----", v6_12.toString());
                    if (v4.length() != 0) {
                        com.yunke.helper.script.Script.a.D(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$1(v4), "抖音私信");
                        return;
                    } else {
                        com.yunke.helper.utils.AiDialogUtil.a.a(p5, "未能找到用户ID");
                        return;
                    }
                } else {
                    String v7_9 = Boolean.FALSE;
                    new com.lxj.xpopup.XPopup$Builder(p5).M(v7_9).N(v7_9).Z(1).r(new com.yunke.helper.dialog.PermissionDialog(p5)).P();
                    return;
                }
            case 2131365375:
                if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                    com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$2 v6_45 = v6_19.getVideo();
                    if (v6_45 != null) {
                        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$2 v6_46 = v6_45.getUrl();
                        if (v6_46 != null) {
                            v4 = v6_46;
                        }
                    }
                    if (v4.length() != 0) {
                        com.yunke.helper.script.Script.a.H(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$2(v4), "抖音查看视频");
                        return;
                    } else {
                        com.yunke.helper.utils.AiDialogUtil.a.a(p5, "未能找到视频链接");
                        return;
                    }
                } else {
                    String v7_2 = Boolean.FALSE;
                    new com.lxj.xpopup.XPopup$Builder(p5).M(v7_2).N(v7_2).Z(1).r(new com.yunke.helper.dialog.PermissionDialog(p5)).P();
                    return;
                }
            case 2131365718:
                com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$2 v6_35 = v6_19.getFollower();
                if (v6_35 != null) {
                    com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$2 v6_36 = v6_35.getThirdUserId();
                    if (v6_36 != null) {
                        v4 = v6_36;
                    }
                }
                com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$2 v6_38 = new StringBuilder();
                v6_38.append("-----thirdUserId=");
                v6_38.append(v4);
                com.yunke.util.j.a("----", v6_38.toString());
                if (v4.length() > 0) {
                    com.blankj.utilcode.util.v.b(v4);
                    com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$2 v6_42 = new StringBuilder();
                    v6_42.append("抖音号：");
                    v6_42.append(v4);
                    v6_42.append(" 已复制");
                    com.yunke.common.util.a.b(p5, v6_42.toString());
                }
                return;
            case 2131365719:
                com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$2 v6_25 = v6_19.getFollower();
                if (v6_25 != null) {
                    com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$2 v6_26 = v6_25.getThirdUserId();
                    if (v6_26 != null) {
                        v4 = v6_26;
                    }
                }
                com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$2 v6_28 = new StringBuilder();
                v6_28.append("-----thirdUserId=");
                v6_28.append(v4);
                com.yunke.util.j.a("----", v6_28.toString());
                if (v4.length() > 0) {
                    com.blankj.utilcode.util.v.b(v4);
                    com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$onItemChildListener$1$2 v6_33 = new StringBuilder();
                    v6_33.append("抖音号：");
                    v6_33.append(v4);
                    v6_33.append(" 已复制");
                    com.yunke.common.util.a.b(p5, v6_33.toString());
                }
                return;
            default:
                return;
        }
    }

    private final void d0()
    {
        this.startActivity(new android.content.Intent(this, com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity));
        return;
    }

    private final void initView()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = new com.yunke.helper.ui.tiktok.adapter.TiktokFollowerHistoryAdapter();
        this.d = v0_1;
        v0_1.setAnimationEnable(1);
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = this.d;
        com.yunke.helper.ui.databinding.ActivityTiktokFollowersHistoryPageBinding v2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.addChildClickViewIds(new int[] {2131365718, 2131365719, 2131362552, 2131365375}));
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.d;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setOnItemChildClickListener(this.i);
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rvTokerRecord.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_7 = v0_6.rvTokerRecord;
        int v4_3 = this.d;
        if (v4_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v4_3 = 0;
        }
        v0_7.setAdapter(v4_3);
        androidx.constraintlayout.widget.ConstraintLayout v0_8 = this.a;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.srlTokerRecord.setOnRefreshListener(new com.yunke.helper.ui.followersWork.tiktok.e(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.ivStart.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.clLeft.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_14 = this.a;
        if (v0_14 != null) {
            v2 = v0_14;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.clRight.setOnClickListener(this);
        return;
    }

    public final void b0(int p4)
    {
        new com.lxj.xpopup.XPopup$Builder(this).r(new com.yunke.helper.dialog.AiPointReminderDialog(this, p4).a0(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$showAiDialog$1(p4, this))).P();
        return;
    }

    public final void c0()
    {
        com.yunke.helper.script.Script v0_0 = System.currentTimeMillis();
        if ((v0_0 - this.j) >= 1500) {
            com.yunke.util.j.a("任务启动", "防止重复点击");
            this.j = v0_0;
            if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                if (this.f.getTarget().length() != 0) {
                    com.yunke.helper.script.Script v0_6 = this.f;
                    com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$startTask$1 v1_1 = new StringBuilder();
                    v1_1.append("configModel=");
                    v1_1.append(v0_6);
                    com.yunke.util.j.a("抖音吸粉", v1_1.toString());
                    com.yunke.helper.script.Script.a.A(new com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$startTask$1(this), "AI账号运营");
                    return;
                } else {
                    com.yunke.common.util.a.b(this, "请先输入设置");
                    this.d0();
                    return;
                }
            } else {
                com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$startTask$1 v1_5 = Boolean.FALSE;
                new com.lxj.xpopup.XPopup$Builder(this).M(v1_5).N(v1_5).Z(1).r(new com.yunke.helper.dialog.PermissionDialog(this)).P();
                return;
            }
        } else {
            return;
        }
    }

    public void onClick(android.view.View p9)
    {
        com.hjq.bar.TitleBar v9_20;
        String v0_0 = 0;
        if (p9 == null) {
            v9_20 = 0;
        } else {
            v9_20 = Integer.valueOf(p9.getId());
        }
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        int v1_3 = v1_0.clLeft.getId();
        if ((v9_20 == null) || (v9_20.intValue() != v1_3)) {
            int v1_5 = this.a;
            if (v1_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_5 = 0;
            }
            int v1_7 = v1_5.clRight.getId();
            if ((v9_20 == null) || (v9_20.intValue() != v1_7)) {
                int v1_2 = this.a;
                if (v1_2 != 0) {
                    v0_0 = v1_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                String v0_2 = v0_0.ivStart.getId();
                if ((v9_20 != null) && (v9_20.intValue() == v0_2)) {
                    if (this.g) {
                        if (this.f.getPmMethod() != 1) {
                            com.hjq.bar.TitleBar v9_17 = this.Y().c();
                            if (v9_17 <= null) {
                                if (v9_17 == -1) {
                                    com.yunke.helper.utils.AiDialogUtil.a.a(this, this.Y().b());
                                    return;
                                }
                            } else {
                                this.b0(v9_17);
                                return;
                            }
                        }
                        this.c0();
                    } else {
                        this.d0();
                        return;
                    }
                }
                return;
            } else {
                com.hjq.bar.TitleBar v9_38 = this.a;
                if (v9_38 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_38 = 0;
                }
                v9_38.ivL.setSelected(0);
                com.hjq.bar.TitleBar v9_40 = this.a;
                if (v9_40 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_40 = 0;
                }
                v9_40.tvL.setSelected(0);
                com.hjq.bar.TitleBar v9_42 = this.a;
                if (v9_42 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_42 = 0;
                }
                v9_42.ivR.setSelected(1);
                com.hjq.bar.TitleBar v9_2 = this.a;
                if (v9_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_2 = 0;
                }
                v9_2.tvR.setSelected(1);
                com.hjq.bar.TitleBar v9_4 = this.a;
                if (v9_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_4 = 0;
                }
                v9_4.clData.setVisibility(8);
                com.hjq.bar.TitleBar v9_6 = this.a;
                if (v9_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_6 = 0;
                }
                v9_6.clTutorial.setVisibility(0);
                com.hjq.bar.TitleBar v9_8 = this.a;
                if (v9_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_8 = 0;
                }
                v9_8.titleBar.J(0);
                com.hjq.bar.TitleBar v9_10 = this.a;
                if (v9_10 != null) {
                    v0_0 = v9_10;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.titleBar.P("");
                return;
            }
        } else {
            com.hjq.bar.TitleBar v9_21 = this.a;
            if (v9_21 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v9_21 = 0;
            }
            v9_21.ivL.setSelected(1);
            com.hjq.bar.TitleBar v9_23 = this.a;
            if (v9_23 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v9_23 = 0;
            }
            v9_23.tvL.setSelected(1);
            com.hjq.bar.TitleBar v9_25 = this.a;
            if (v9_25 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v9_25 = 0;
            }
            v9_25.ivR.setSelected(0);
            com.hjq.bar.TitleBar v9_28 = this.a;
            if (v9_28 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v9_28 = 0;
            }
            v9_28.tvR.setSelected(0);
            com.hjq.bar.TitleBar v9_30 = this.a;
            if (v9_30 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v9_30 = 0;
            }
            v9_30.clData.setVisibility(0);
            com.hjq.bar.TitleBar v9_32 = this.a;
            if (v9_32 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v9_32 = 0;
            }
            v9_32.clTutorial.setVisibility(8);
            com.hjq.bar.TitleBar v9_34 = this.a;
            if (v9_34 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v9_34 = 0;
            }
            v9_34.titleBar.I(2131231929);
            com.hjq.bar.TitleBar v9_36 = this.a;
            if (v9_36 != null) {
                v0_0 = v9_36;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.titleBar.P("");
            return;
        }
    }

    protected void onCreate(android.os.Bundle p7)
    {
        super.onCreate(p7);
        com.yunke.view.PTRefresh v7_3 = this.getWindow();
        v7_3.clearFlags(67108864);
        v7_3.getDecorView().setSystemUiVisibility(9472);
        v7_3.addFlags(-2147483648);
        int v0_0 = 0;
        v7_3.setStatusBarColor(0);
        com.yunke.view.PTRefresh v7_2 = com.yunke.helper.ui.databinding.ActivityTiktokFollowersHistoryPageBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "inflate(LayoutInflater.from(this))");
        this.a = v7_2;
        com.yunke.helper.ui.databinding.ActivityTiktokFollowersHistoryPageBinding v2 = 0;
        if (v7_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_2 = 0;
        }
        com.yunke.view.PTRefresh v7_6;
        this.setContentView(v7_2.getRoot());
        com.yunke.view.PTRefresh v7_5 = this.getIntent();
        if (v7_5 == null) {
            v7_6 = 0;
        } else {
            v7_6 = v7_5.getStringExtra("type");
        }
        if (!android.text.TextUtils.isEmpty(v7_6)) {
            this.h = String.valueOf(v7_6);
        }
        com.yunke.view.PTRefresh v7_8 = this.a;
        if (v7_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_8 = 0;
        }
        boolean v3_4;
        com.yunke.view.PTRefresh v7_10 = v7_8.titleBar.getRightView();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.h, "1")) {
            v3_4 = 8;
        } else {
            v3_4 = 0;
        }
        v7_10.setVisibility(v3_4);
        com.yunke.view.PTRefresh v7_11 = this.a;
        if (v7_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_11 = 0;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.h, "1")) {
            v0_0 = 8;
        }
        v7_11.clBottom.setVisibility(v0_0);
        com.yunke.view.PTRefresh v7_13 = this.a;
        if (v7_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_13 = 0;
        }
        v7_13.ivL.setSelected(1);
        com.yunke.view.PTRefresh v7_15 = this.a;
        if (v7_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_15 = 0;
        }
        v7_15.tvL.setSelected(1);
        com.yunke.view.PTRefresh v7_17 = this.a;
        if (v7_17 != null) {
            v2 = v7_17;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.srlTokerRecord.setRefreshing(1);
        this.initView();
        this.V();
        this.U();
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.X().h(this.e);
        this.X().a(this.e);
        this.Y().e();
        this.X().f(this.e, 0, 1);
        return;
    }
}
