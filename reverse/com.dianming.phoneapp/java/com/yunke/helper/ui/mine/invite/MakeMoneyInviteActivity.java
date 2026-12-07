package com.yunke.helper.ui.mine.invite;
public final class MakeMoneyInviteActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityMakeMoneyInviteBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.mine.adapter.InvitationRecordAdapter c;
    private com.yunke.helper.ui.mine.adapter.InvitationRankAdapter d;

    static MakeMoneyInviteActivity()
    {
        return;
    }

    public MakeMoneyInviteActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel), new com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityMakeMoneyInviteBinding J(com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.mine.adapter.InvitationRecordAdapter K(com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.mine.adapter.InvitationRankAdapter L(com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel M(com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity p0)
    {
        return p0.N();
    }

    private final com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel N()
    {
        return ((com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel) this.b.getValue());
    }

    private final void initLiveData()
    {
        this.N().e(1);
        this.N().c();
        this.N().d().observe(this, new com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity$initLiveData$1(this)));
        this.N().b().observe(this, new com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity$initLiveData$2(this)));
        this.N().h().observe(this, new com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity$initLiveData$3(this)));
        return;
    }

    private final void initRv()
    {
        this.c = new com.yunke.helper.ui.mine.adapter.InvitationRecordAdapter();
        androidx.recyclerview.widget.RecyclerView v0_7 = this.a;
        String v2 = 0;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.rvInvitation.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_3 = v0_2.rvInvitation;
        androidx.recyclerview.widget.RecyclerView v3_2 = this.c;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mInvitationAdapter");
            v3_2 = 0;
        }
        v0_3.setAdapter(v3_2);
        this.d = new com.yunke.helper.ui.mine.adapter.InvitationRankAdapter();
        androidx.recyclerview.widget.RecyclerView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.rvRank.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.recyclerview.widget.RecyclerView v0_10 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        androidx.recyclerview.widget.RecyclerView v3_7 = androidx.core.content.ContextCompat.getDrawable(this, 2131232654);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_7);
        v0_10.setDrawable(v3_7);
        androidx.recyclerview.widget.RecyclerView v3_8 = this.a;
        if (v3_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_8 = 0;
        }
        v3_8.rvRank.addItemDecoration(v0_10);
        androidx.recyclerview.widget.RecyclerView v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_12 = v0_11.rvRank;
        String v1_1 = this.d;
        if (v1_1 != null) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mRankAdapter");
        }
        v0_12.setAdapter(v2);
        return;
    }

    public final void O(com.yunke.common.net.entity.InviteRankEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "entity");
        com.yunke.view.YunkeNumberTextView v0_5 = com.yunke.common.h.a();
        double v1_4 = p7.getUserAvatar();
        com.yunke.common.widget.CircleImageView v2_0 = this.a;
        String v3_0 = 0;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        v0_5.j(this, v1_4, v2_0.ivChampion, 2131232044);
        com.yunke.view.YunkeNumberTextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.championName.setText(p7.getUserName());
        com.yunke.view.YunkeNumberTextView v0_3 = this.a;
        if (v0_3 != null) {
            v3_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        com.yunke.view.YunkeNumberTextView v0_4 = v3_0.tvChampionMoney;
        double v1_3 = (((double) p7.getAmount()) / 4636737291354636288);
        String v7_2 = new StringBuilder();
        v7_2.append("¥");
        v7_2.append(v1_3);
        v0_4.setText(v7_2.toString());
        return;
    }

    public final void P(com.yunke.common.net.entity.InviteRankEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "entity");
        com.yunke.view.YunkeNumberTextView v0_5 = com.yunke.common.h.a();
        double v1_4 = p7.getUserAvatar();
        com.yunke.common.widget.CircleImageView v2_0 = this.a;
        String v3_0 = 0;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        v0_5.j(this, v1_4, v2_0.ivRunnerUp, 2131232044);
        com.yunke.view.YunkeNumberTextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.runnerUpName.setText(p7.getUserName());
        com.yunke.view.YunkeNumberTextView v0_3 = this.a;
        if (v0_3 != null) {
            v3_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        com.yunke.view.YunkeNumberTextView v0_4 = v3_0.tvRunnerUpMoney;
        double v1_3 = (((double) p7.getAmount()) / 4636737291354636288);
        String v7_2 = new StringBuilder();
        v7_2.append("¥");
        v7_2.append(v1_3);
        v0_4.setText(v7_2.toString());
        return;
    }

    public final void Q(com.yunke.common.net.entity.InviteRankEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "entity");
        com.yunke.view.YunkeNumberTextView v0_5 = com.yunke.common.h.a();
        double v1_4 = p7.getUserAvatar();
        com.yunke.common.widget.CircleImageView v2_0 = this.a;
        String v3_0 = 0;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        v0_5.j(this, v1_4, v2_0.ivThirdPlace, 2131232044);
        com.yunke.view.YunkeNumberTextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.thirdPlaceName.setText(p7.getUserName());
        com.yunke.view.YunkeNumberTextView v0_3 = this.a;
        if (v0_3 != null) {
            v3_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        com.yunke.view.YunkeNumberTextView v0_4 = v3_0.tvThirdPlaceMoney;
        double v1_3 = (((double) p7.getAmount()) / 4636737291354636288);
        String v7_2 = new StringBuilder();
        v7_2.append("¥");
        v7_2.append(v1_3);
        v0_4.setText(v7_2.toString());
        return;
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityMakeMoneyInviteBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.setBackground(android.graphics.Color.parseColor("#00000000"));
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titleBar.a(this, "");
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvInvitationLeft.setSelected(1);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvInvitationRight.setSelected(0);
        android.widget.TextView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvInvitationAll.setOnClickListener(this);
        android.widget.TextView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.ivInvite.setOnClickListener(this);
        android.widget.TextView v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvWithdrawalRecords.setOnClickListener(this);
        android.widget.TextView v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.ivWithdrawal.setOnClickListener(this);
        android.widget.TextView v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.tvInvitationLeft.setOnClickListener(this);
        android.widget.TextView v0_18 = this.a;
        if (v0_18 != null) {
            v1 = v0_18;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvInvitationRight.setOnClickListener(this);
        this.initRv();
        this.initLiveData();
        return;
    }

    public void onClick(android.view.View p8)
    {
        com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel v8_19;
        if (p8 == null) {
            v8_19 = 0;
        } else {
            v8_19 = Integer.valueOf(p8.getId());
        }
        String v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        String v1_7 = v1_3.tvInvitationAll.getId();
        if ((v8_19 == null) || (v8_19.intValue() != v1_7)) {
            String v1_11 = this.a;
            if (v1_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_11 = 0;
            }
            String v1_13 = v1_11.ivWithdrawal.getId();
            if ((v8_19 == null) || (v8_19.intValue() != v1_13)) {
                String v1_14 = this.a;
                if (v1_14 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_14 = 0;
                }
                String v1_16 = v1_14.tvWithdrawalRecords.getId();
                if ((v8_19 == null) || (v8_19.intValue() != v1_16)) {
                    String v1_17 = this.a;
                    if (v1_17 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_17 = 0;
                    }
                    String v1_19 = v1_17.ivInvite.getId();
                    if ((v8_19 == null) || (v8_19.intValue() != v1_19)) {
                        String v1_0 = this.a;
                        if (v1_0 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_0 = 0;
                        }
                        String v1_2 = v1_0.tvInvitationLeft.getId();
                        if ((v8_19 == null) || (v8_19.intValue() != v1_2)) {
                            String v1_6 = this.a;
                            if (v1_6 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_6 = 0;
                            }
                            String v1_9 = v1_6.tvInvitationRight.getId();
                            if ((v8_19 != null) && (v8_19.intValue() == v1_9)) {
                                com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel v8_10 = this.a;
                                if (v8_10 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v8_10 = 0;
                                }
                                v8_10.tvInvitationLeft.setSelected(0);
                                com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel v8_12 = this.a;
                                if (v8_12 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v8_12 = 0;
                                }
                                v8_12.tvInvitationRight.setSelected(1);
                                com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel v8_14 = this.a;
                                if (v8_14 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v8_14 = 0;
                                }
                                v8_14.tvInvitationTitle.setText("注册时间");
                                com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel v8_16 = this.c;
                                if (v8_16 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mInvitationAdapter");
                                    v8_16 = 0;
                                }
                                v8_16.setNewInstance(0);
                                this.N().e(0);
                            }
                            return;
                        } else {
                            com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel v8_1 = this.a;
                            if (v8_1 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_1 = 0;
                            }
                            v8_1.tvInvitationLeft.setSelected(1);
                            com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel v8_3 = this.a;
                            if (v8_3 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_3 = 0;
                            }
                            v8_3.tvInvitationRight.setSelected(0);
                            com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel v8_5 = this.a;
                            if (v8_5 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_5 = 0;
                            }
                            v8_5.tvInvitationTitle.setText("下单时间");
                            com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel v8_7 = this.c;
                            if (v8_7 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mInvitationAdapter");
                                v8_7 = 0;
                            }
                            v8_7.setNewInstance(0);
                            this.N().e(1);
                            return;
                        }
                    } else {
                        com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel v8_28 = new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE);
                        String v1_21 = this.N().f();
                        String v2_4 = ((String) this.N().a().getValue());
                        if (v2_4 == null) {
                            v2_4 = "";
                        }
                        v8_28.r(new com.yunke.helper.dialog.MakeMoneyInviteShareDialog(this, v1_21, v2_4).k0(new com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity$onClick$1(this))).P();
                        return;
                    }
                } else {
                    this.startActivity(new android.content.Intent(this, com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity));
                    return;
                }
            } else {
                com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel v8_22 = new android.content.Intent(this, com.yunke.helper.ui.mine.WithdrawalActivity);
                v8_22.putExtra("type", 1);
                this.startActivity(v8_22);
                return;
            }
        } else {
            this.startActivity(new android.content.Intent(this, com.yunke.helper.ui.mine.invite.InvitationRecordActivity));
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityMakeMoneyInviteBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…MakeMoneyInviteActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
