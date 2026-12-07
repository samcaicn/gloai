package com.yunke.helper.ui.tiktok;
public final class TokerRecordCityActivity extends com.yunke.helper.ui.base.BaseActivity implements android.view.View$OnClickListener {
    public static final int k = 8;
    private com.yunke.helper.ui.databinding.ActivityTiktokTokerCityRecordBinding a;
    private final kotlin.Lazy b;
    private final kotlin.Lazy c;
    private com.yunke.helper.ui.tiktok.adapter.TokerRecordCityAdapter d;
    private int e;
    private com.yunke.repository.model.TiktokTaskConfigModel f;
    private boolean g;
    private String h;
    private long i;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener j;

    static TokerRecordCityActivity()
    {
        return;
    }

    public TokerRecordCityActivity()
    {
        com.yunke.helper.ui.tiktok.TokerRecordCityActivity v0_1 = ;
v0_1.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.tiktok.viewmodel.TokerRecordVM), new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$special$$inlined$viewModels$default$2(v0_1), new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$special$$inlined$viewModels$default$1(v0_1), new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$special$$inlined$viewModels$default$3(0, v0_1));
        v0_1.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM), new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$special$$inlined$viewModels$default$5(v0_1), new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$special$$inlined$viewModels$default$4(v0_1), new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$special$$inlined$viewModels$default$6(0, v0_1));
        v0_1.e = 3;
        v0_1.f = new com.yunke.repository.model.TiktokTaskConfigModel(0, 0, 0, 0, 0, 0, 0, 0, "3", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -257, 262143, 0);
        v0_1.h = "1";
        v0_1.j = new com.yunke.helper.ui.tiktok.y0(v0_1);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.tiktok.TokerRecordCityActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.tiktok.TokerRecordCityActivity.a0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.tiktok.TokerRecordCityActivity p0)
    {
        com.yunke.helper.ui.tiktok.TokerRecordCityActivity.Z(p0);
        return;
    }

    private final void L()
    {
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityTiktokTokerCityRecordBinding M(com.yunke.helper.ui.tiktok.TokerRecordCityActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.repository.model.TiktokTaskConfigModel N(com.yunke.helper.ui.tiktok.TokerRecordCityActivity p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.helper.ui.tiktok.adapter.TokerRecordCityAdapter O(com.yunke.helper.ui.tiktok.TokerRecordCityActivity p0)
    {
        return p0.d;
    }

    public static final synthetic int P(com.yunke.helper.ui.tiktok.TokerRecordCityActivity p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.helper.ui.tiktok.viewmodel.TokerRecordVM Q(com.yunke.helper.ui.tiktok.TokerRecordCityActivity p0)
    {
        return p0.X();
    }

    public static final synthetic void R(com.yunke.helper.ui.tiktok.TokerRecordCityActivity p0)
    {
        p0.b0();
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.tiktok.TokerRecordCityActivity p0, com.yunke.repository.model.TiktokTaskConfigModel p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void T(com.yunke.helper.ui.tiktok.TokerRecordCityActivity p0, boolean p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void U(com.yunke.helper.ui.tiktok.TokerRecordCityActivity p0)
    {
        p0.e0();
        return;
    }

    private final void V()
    {
        com.hjq.bar.TitleBar v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$bindListener$1(this));
        return;
    }

    private final void W()
    {
        this.Y().m().observe(this, new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$bindLiveData$1(this)));
        this.X().d().observeStatus(this, new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$bindLiveData$2(this));
        this.X().d().observe(this, new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$bindLiveData$3(this)));
        this.Y().l().observe(this, new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$bindLiveData$4(this)));
        this.Y().i().observe(this, new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$bindLiveData$5(this)));
        this.Y().h().observe(this, new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$bindLiveData$6(this)));
        return;
    }

    private final com.yunke.helper.ui.tiktok.viewmodel.TokerRecordVM X()
    {
        return ((com.yunke.helper.ui.tiktok.viewmodel.TokerRecordVM) this.b.getValue());
    }

    private final com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM Y()
    {
        return ((com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM) this.c.getValue());
    }

    private static final void Z(com.yunke.helper.ui.tiktok.TokerRecordCityActivity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        p3.X().e(p3.e, 0, 1);
        return;
    }

    private static final void a0(com.yunke.helper.ui.tiktok.TokerRecordCityActivity p4, com.chad.library.adapter.base.BaseQuickAdapter p5, android.view.View p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "v");
        com.yunke.helper.ui.tiktok.TokerRecordCityActivity$onItemChildListener$1$2 v5_1 = p4.d;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v5_1 = 0;
        }
        com.yunke.helper.ui.tiktok.TokerRecordCityActivity$onItemChildListener$1$2 v5_16 = ((com.yunke.repository.model.TokerRecordModel) v5_1.getData().get(p7));
        String v6_6 = p6.getId();
        String v3 = "";
        if (v6_6 == 2131362552) {
            if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                com.yunke.helper.ui.tiktok.TokerRecordCityActivity$onItemChildListener$1$2 v5_17 = v5_16.getCustomer();
                if (v5_17 != null) {
                    com.yunke.helper.ui.tiktok.TokerRecordCityActivity$onItemChildListener$1$2 v5_18 = v5_17.getThirdUserId();
                    if (v5_18 != null) {
                        v3 = v5_18;
                    }
                }
                com.yunke.helper.ui.tiktok.TokerRecordCityActivity$onItemChildListener$1$2 v5_20 = new StringBuilder();
                v5_20.append("-----thirdUserId=");
                v5_20.append(v3);
                com.yunke.util.j.a("----", v5_20.toString());
                if (v3.length() != 0) {
                    com.yunke.helper.script.Script.a.D(new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$onItemChildListener$1$1(v3), "抖音私信");
                    return;
                } else {
                    com.yunke.helper.utils.AiDialogUtil.a.a(p4, "未能找到用户ID");
                    return;
                }
            } else {
                String v6_11 = Boolean.FALSE;
                new com.lxj.xpopup.XPopup$Builder(p4).M(v6_11).N(v6_11).Z(1).r(new com.yunke.helper.dialog.PermissionDialog(p4)).P();
                return;
            }
        } else {
            if (v6_6 == 2131365375) {
                if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                    com.yunke.helper.ui.tiktok.TokerRecordCityActivity$onItemChildListener$1$2 v5_32 = v5_16.getVideo();
                    if (v5_32 != null) {
                        com.yunke.helper.ui.tiktok.TokerRecordCityActivity$onItemChildListener$1$2 v5_34 = v5_32.getUrl();
                        if (v5_34 != null) {
                            v3 = v5_34;
                        }
                    }
                    if (v3.length() != 0) {
                        com.yunke.helper.script.Script.a.H(new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$onItemChildListener$1$2(v3), "抖音查看视频");
                        return;
                    } else {
                        com.yunke.helper.utils.AiDialogUtil.a.a(p4, "未能找到视频链接");
                        return;
                    }
                } else {
                    String v6_1 = Boolean.FALSE;
                    new com.lxj.xpopup.XPopup$Builder(p4).M(v6_1).N(v6_1).Z(1).r(new com.yunke.helper.dialog.PermissionDialog(p4)).P();
                    return;
                }
            } else {
                if (v6_6 == 2131365718) {
                    com.yunke.helper.ui.tiktok.TokerRecordCityActivity$onItemChildListener$1$2 v5_5 = v5_16.getCustomer();
                    if (v5_5 != null) {
                        com.yunke.helper.ui.tiktok.TokerRecordCityActivity$onItemChildListener$1$2 v5_6 = v5_5.getThirdUserId();
                        if (v5_6 != null) {
                            v3 = v5_6;
                        }
                    }
                    com.yunke.helper.ui.tiktok.TokerRecordCityActivity$onItemChildListener$1$2 v5_9 = new StringBuilder();
                    v5_9.append("-----thirdUserId=");
                    v5_9.append(v3);
                    com.yunke.util.j.a("----", v5_9.toString());
                    if (v3.length() > 0) {
                        com.blankj.utilcode.util.v.b(v3);
                        com.yunke.helper.ui.tiktok.TokerRecordCityActivity$onItemChildListener$1$2 v5_13 = new StringBuilder();
                        v5_13.append("抖音号：");
                        v5_13.append(v3);
                        v5_13.append(" 已复制");
                        com.yunke.common.util.a.b(p4, v5_13.toString());
                    }
                    return;
                } else {
                    return;
                }
            }
        }
    }

    private final void b0()
    {
        com.yunke.helper.script.Script v0_0 = System.currentTimeMillis();
        if ((v0_0 - this.i) >= 1000) {
            this.i = v0_0;
            com.yunke.helper.script.Script.a.B(new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$runJs$1(this), "同城运营");
            return;
        } else {
            return;
        }
    }

    private final void e0()
    {
        com.yunke.util.j.a("抖音拓客", "-----进入设置");
        this.startActivity(new android.content.Intent(this, com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity));
        return;
    }

    private final void initView()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = new com.yunke.helper.ui.tiktok.adapter.TokerRecordCityAdapter();
        this.d = v0_1;
        v0_1.setAnimationEnable(1);
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = this.d;
        com.yunke.helper.ui.databinding.ActivityTiktokTokerCityRecordBinding v2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.addChildClickViewIds(new int[] {2131365718, 2131362552, 2131365375}));
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.d;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setOnItemChildClickListener(this.j);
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
        v0_8.srlTokerRecord.setOnRefreshListener(new com.yunke.helper.ui.tiktok.z0(this));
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

    public final void c0(int p4)
    {
        new com.lxj.xpopup.XPopup$Builder(this).r(new com.yunke.helper.dialog.AiPointReminderDialog(this, p4).a0(new com.yunke.helper.ui.tiktok.TokerRecordCityActivity$showAiDialog$1(p4, this))).P();
        return;
    }

    public final void d0()
    {
        if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            if ((this.f.getIndustry().length() != 0) && (this.f.getKeywords().size() != 0)) {
                if (!android.text.TextUtils.isEmpty(this.f.getPosition())) {
                    if ((this.f.getCommentSwitch() != 1) || ((this.f.getCommentAiSwitch() == 2) || (!this.f.getComments().isEmpty()))) {
                        if ((this.f.getDirectMsgSwitch() != 1) || ((this.f.getDirectMsgAiSwitch() == 2) || (!this.f.getDirectMsgs().isEmpty()))) {
                            boolean v0_23 = this.f;
                            com.yunke.repository.model.TiktokTaskConfigModel v1_2 = new StringBuilder();
                            v1_2.append("configModel=");
                            v1_2.append(v0_23);
                            com.yunke.util.j.a("抖音拓客", v1_2.toString());
                            this.Y().j(this.f);
                            return;
                        } else {
                            com.yunke.common.util.a.b(this, "请先输入设置");
                            this.e0();
                            return;
                        }
                    } else {
                        com.yunke.common.util.a.b(this, "请先输入设置");
                        this.e0();
                        return;
                    }
                } else {
                    com.yunke.common.util.a.b(this, "请先输入位置");
                    this.e0();
                    return;
                }
            } else {
                com.yunke.common.util.a.b(this, "请先输入设置");
                this.e0();
                return;
            }
        } else {
            String v2_2 = Boolean.FALSE;
            new com.lxj.xpopup.XPopup$Builder(this).M(v2_2).N(v2_2).Z(1).r(new com.yunke.helper.dialog.PermissionDialog(this)).P();
            return;
        }
    }

    public void onClick(android.view.View p8)
    {
        com.hjq.bar.TitleBar v8_26;
        String v0_0 = 0;
        if (p8 == null) {
            v8_26 = 0;
        } else {
            v8_26 = Integer.valueOf(p8.getId());
        }
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        int v1_3 = v1_0.clLeft.getId();
        if ((v8_26 == null) || (v8_26.intValue() != v1_3)) {
            int v1_5 = this.a;
            if (v1_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_5 = 0;
            }
            int v1_7 = v1_5.clRight.getId();
            if ((v8_26 == null) || (v8_26.intValue() != v1_7)) {
                int v1_2 = this.a;
                if (v1_2 != 0) {
                    v0_0 = v1_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                String v0_3 = v0_0.ivStart.getId();
                if ((v8_26 != null) && (v8_26.intValue() == v0_3)) {
                    if (this.g) {
                        if (((this.f.getDirectMsgSwitch() == 1) && (this.f.getDirectMsgAiSwitch() != 0)) || ((this.f.getCommentSwitch() == 1) && (this.f.getCommentAiSwitch() != 0))) {
                            com.hjq.bar.TitleBar v8_23 = this.Y().c();
                            if (v8_23 <= null) {
                                if (v8_23 == -1) {
                                    com.yunke.helper.utils.AiDialogUtil.a.a(this, this.Y().b());
                                    return;
                                }
                            } else {
                                this.c0(v8_23);
                                return;
                            }
                        }
                        this.d0();
                    } else {
                        this.e0();
                        return;
                    }
                }
                return;
            } else {
                com.hjq.bar.TitleBar v8_44 = this.a;
                if (v8_44 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_44 = 0;
                }
                v8_44.ivL.setSelected(0);
                com.hjq.bar.TitleBar v8_46 = this.a;
                if (v8_46 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_46 = 0;
                }
                v8_46.tvL.setSelected(0);
                com.hjq.bar.TitleBar v8_48 = this.a;
                if (v8_48 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_48 = 0;
                }
                v8_48.ivR.setSelected(1);
                com.hjq.bar.TitleBar v8_2 = this.a;
                if (v8_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_2 = 0;
                }
                v8_2.tvR.setSelected(1);
                com.hjq.bar.TitleBar v8_4 = this.a;
                if (v8_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_4 = 0;
                }
                v8_4.clData.setVisibility(8);
                com.hjq.bar.TitleBar v8_6 = this.a;
                if (v8_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_6 = 0;
                }
                v8_6.clTutorial.setVisibility(0);
                com.hjq.bar.TitleBar v8_8 = this.a;
                if (v8_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_8 = 0;
                }
                v8_8.titleBar.J(0);
                com.hjq.bar.TitleBar v8_10 = this.a;
                if (v8_10 != null) {
                    v0_0 = v8_10;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.titleBar.P("视频教程");
                return;
            }
        } else {
            com.hjq.bar.TitleBar v8_27 = this.a;
            if (v8_27 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_27 = 0;
            }
            v8_27.ivL.setSelected(1);
            com.hjq.bar.TitleBar v8_29 = this.a;
            if (v8_29 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_29 = 0;
            }
            v8_29.tvL.setSelected(1);
            com.hjq.bar.TitleBar v8_31 = this.a;
            if (v8_31 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_31 = 0;
            }
            v8_31.ivR.setSelected(0);
            com.hjq.bar.TitleBar v8_34 = this.a;
            if (v8_34 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_34 = 0;
            }
            v8_34.tvR.setSelected(0);
            com.hjq.bar.TitleBar v8_36 = this.a;
            if (v8_36 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_36 = 0;
            }
            v8_36.clData.setVisibility(0);
            com.hjq.bar.TitleBar v8_38 = this.a;
            if (v8_38 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_38 = 0;
            }
            v8_38.clTutorial.setVisibility(8);
            com.hjq.bar.TitleBar v8_40 = this.a;
            if (v8_40 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_40 = 0;
            }
            v8_40.titleBar.I(2131231929);
            com.hjq.bar.TitleBar v8_42 = this.a;
            if (v8_42 != null) {
                v0_0 = v8_42;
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
        com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM v7_3 = this.getWindow();
        v7_3.clearFlags(67108864);
        v7_3.getDecorView().setSystemUiVisibility(9472);
        v7_3.addFlags(-2147483648);
        int v0_0 = 0;
        v7_3.setStatusBarColor(0);
        com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM v7_2 = com.yunke.helper.ui.databinding.ActivityTiktokTokerCityRecordBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "inflate(LayoutInflater.from(this))");
        this.a = v7_2;
        com.yunke.helper.ui.databinding.ActivityTiktokTokerCityRecordBinding v2 = 0;
        if (v7_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_2 = 0;
        }
        com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM v7_6;
        this.setContentView(v7_2.getRoot());
        com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM v7_5 = this.getIntent();
        if (v7_5 == null) {
            v7_6 = 0;
        } else {
            v7_6 = v7_5.getStringExtra("type");
        }
        if (!android.text.TextUtils.isEmpty(v7_6)) {
            this.h = String.valueOf(v7_6);
        }
        com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM v7_8 = this.a;
        if (v7_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_8 = 0;
        }
        boolean v3_4;
        com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM v7_10 = v7_8.titleBar.getRightView();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.h, "1")) {
            v3_4 = 8;
        } else {
            v3_4 = 0;
        }
        v7_10.setVisibility(v3_4);
        com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM v7_11 = this.a;
        if (v7_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_11 = 0;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.h, "1")) {
            v0_0 = 8;
        }
        v7_11.clBottom.setVisibility(v0_0);
        com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM v7_13 = this.a;
        if (v7_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_13 = 0;
        }
        v7_13.tvTitle.setText("同城运营");
        com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM v7_15 = this.a;
        if (v7_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_15 = 0;
        }
        v7_15.ivL.setSelected(1);
        com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM v7_17 = this.a;
        if (v7_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_17 = 0;
        }
        v7_17.tvL.setSelected(1);
        com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM v7_19 = this.a;
        if (v7_19 != null) {
            v2 = v7_19;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.srlTokerRecord.setRefreshing(1);
        this.initView();
        this.W();
        this.V();
        this.Y().n(5);
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.Y().o(this.e);
        this.Y().e();
        this.X().e(this.e, 0, 1);
        return;
    }
}
