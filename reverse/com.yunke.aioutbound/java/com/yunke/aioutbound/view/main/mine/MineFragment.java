package com.yunke.aioutbound.view.main.mine;
public final class MineFragment extends com.yunke.module_base.view.fragment.BaseListFragment implements com.yunke.lib_common.listener.OnItemClickListener {
    public com.yunke.module_base.view.dialog.MessageDialog a;

    public MineFragment()
    {
        return;
    }

    public final com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        this = new com.yunke.aioutbound.view.main.mine.MineAdapter;
        this();
        return this;
    }

    public final androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public final com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public final void initData()
    {
        com.yunke.aioutbound.view.main.mine.MineFragment v0 = this;
        super.initData();
        android.widget.ImageView v1_10 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v1_10 != null) {
            android.widget.ImageView v1_15 = v1_10.tvSwitch;
            if (v1_15 != null) {
                int v3_2;
                if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isNormalAppMode()) {
                    v3_2 = 8;
                } else {
                    v3_2 = 0;
                }
                v1_15.setVisibility(v3_2);
            }
        }
        android.widget.ImageView v1_4 = this.getRefreshLayout();
        if (v1_4 != null) {
            v1_4.setEnableLoadMore(0);
        }
        android.widget.ImageView v1_5 = this.getRecyclerView();
        if (v1_5 != null) {
            v1_5.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.getMContext(), 4));
        }
        android.widget.ImageView v1_8 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v1_8 != null) {
            android.widget.ImageView v1_9 = v1_8.infoRv;
            if (v1_9 != null) {
                v1_9.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.getMContext(), 2));
            }
        }
        android.widget.ImageView v1_12 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getMContext(), 1084227584);
        t01 v2_8 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v2_8 != null) {
            t01 v2_10 = v2_8.infoRv;
            if (v2_10 != null) {
                v2_10.addItemDecoration(new com.yunke.lib_common.recycler.SpaceItemDecoration(v1_12));
            }
        }
        android.widget.ImageView v1_14 = new java.util.ArrayList();
        int v3_8 = this.getString(com.yunke.lib_common.R$string.mine_statistics);
        v3_8.getClass();
        v1_14.add(new com.yunke.aioutbound.bean.MineOptionData(v3_8, ep3.ic_mine_statistics));
        int v3_10 = this.getString(com.yunke.lib_common.R$string.mine_character_designpng);
        v3_10.getClass();
        v1_14.add(new com.yunke.aioutbound.bean.MineOptionData(v3_10, ep3.ic_mine_character_designpng));
        int v3_12 = this.getString(com.yunke.lib_common.R$string.common_setting);
        v3_12.getClass();
        v1_14.add(new com.yunke.aioutbound.bean.MineOptionData(v3_12, ep3.ic_mine_record_noisn));
        int v3_14 = this.getString(com.yunke.lib_common.R$string.mine_knowledge_base);
        v3_14.getClass();
        v1_14.add(new com.yunke.aioutbound.bean.MineOptionData(v3_14, ep3.ic_mine_knowledge_base));
        t01 v2_20 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v2_20 != null) {
            t01 v2_21 = v2_20.infoRv;
            if (v2_21 != null) {
                int v3_17 = new com.yunke.aioutbound.view.main.mine.MineInfoAdapter(new ml2(this));
                v3_17.setList(v1_14);
                v2_21.setAdapter(v3_17);
            }
        }
        this.n();
        this.loadData();
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new ol2(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(v0), 0, 0, new pl2(v0, 0), 3, 0);
        android.widget.ImageView v1_2 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v1_2 != null) {
            android.widget.ImageView v1_3 = v1_2.ivNetworkStatus;
            if (v1_3 != null) {
                v1_3.setOnClickListener(new t01(this, 12));
            }
        }
        return;
    }

    public final void loadData()
    {
        android.widget.TextView v0_0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        if (v0_0.isNormalAppMode()) {
            int v1_10 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
            if (v1_10 != 0) {
                int v1_11 = v1_10.tvSwitch;
                if (v1_11 != 0) {
                    v1_11.setVisibility(0);
                }
            }
            int v1_1 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
            if (v1_1 != 0) {
                int v1_2 = v1_1.ivIdentityIcon;
                if (v1_2 != 0) {
                    v1_2.setVisibility(0);
                }
            }
            if (!v0_0.isPersonal()) {
                android.widget.TextView v0_3 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
                if (v0_3 != null) {
                    android.widget.TextView v0_4 = v0_3.ivIdentityIcon;
                    if (v0_4 != null) {
                        v0_4.setImageResource(ep3.ic_mine_name_icon_p);
                    }
                }
                android.widget.TextView v0_6 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
                if (v0_6 != null) {
                    android.widget.TextView v0_7 = v0_6.tvSwitch;
                    if (v0_7 != null) {
                        v0_7.setText(com.yunke.lib_common.R$string.switch_to_corporate);
                    }
                }
            } else {
                android.widget.TextView v0_9 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
                if (v0_9 != null) {
                    android.widget.TextView v0_10 = v0_9.ivIdentityIcon;
                    if (v0_10 != null) {
                        v0_10.setImageResource(ep3.ic_mine_name_icon);
                    }
                }
                android.widget.TextView v0_12 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
                if (v0_12 != null) {
                    android.widget.TextView v0_13 = v0_12.tvSwitch;
                    if (v0_13 != null) {
                        v0_13.setText(com.yunke.lib_common.R$string.switch_to_personal);
                    }
                }
            }
        } else {
            android.widget.TextView v0_15 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
            if (v0_15 != null) {
                android.widget.TextView v0_16 = v0_15.tvSwitch;
                if (v0_16 != null) {
                    v0_16.setVisibility(8);
                }
            }
            android.widget.TextView v0_18 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
            if (v0_18 != null) {
                android.widget.TextView v0_19 = v0_18.ivIdentityIcon;
                if (v0_19 != null) {
                    v0_19.setVisibility(8);
                }
            }
        }
        android.widget.TextView v0_21 = ((com.yunke.aioutbound.view.main.mine.MineViewModel) this.viewModel());
        if (v0_21 != null) {
            v0_21.loadData(this.getMContext());
        }
        return;
    }

    public final void n()
    {
        int v0_4 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v0_4 != 0) {
            int v0_7 = v0_4.tvName;
            if (v0_7 != 0) {
                v0_7.setText(com.yunke.lib_http.account.AccountManage.INSTANCE.getUserName());
            }
        }
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        com.yunke.lib_common.view.CircleImageView v1_0 = 0;
        if (v0_2 != 0) {
            int v0_3 = v0_2.tvCompany;
            if (v0_3 != 0) {
                com.yunke.lib_common.util.GlideUtil v2_0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
                android.content.Context v3_0 = v2_0.getCompanyName();
                if (v3_0 == null) {
                    v3_0 = 0;
                } else {
                    if (v3_0.length() == 0) {
                        v3_0 = v2_0.getPhone();
                    }
                }
                v0_3.setText(v3_0);
            }
        }
        int v0_6 = com.yunke.lib_http.account.AccountManage.INSTANCE.getAvatarUrl();
        com.yunke.lib_common.util.GlideUtil v2_2 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v2_2 != null) {
            v1_0 = v2_2.ivAvatar;
        }
        if ((v0_6 == 0) || ((v0_6.length() == 0) || (v1_0 == null))) {
            if (v1_0 != null) {
                v1_0.setImageResource(ep3.ic_mine_avatar);
            }
            android.widget.FrameLayout v5_5 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
            if (v5_5 != null) {
                android.widget.FrameLayout v5_6 = v5_5.avatarLayout;
                if (v5_6 != null) {
                    v5_6.setBackgroundResource(0);
                }
            }
        } else {
            com.yunke.lib_common.util.GlideUtil.INSTANCE.loadCircleImage(this.getMContext(), v0_6, v1_0);
            android.widget.FrameLayout v5_2 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
            if (v5_2 != null) {
                android.widget.FrameLayout v5_3 = v5_2.avatarLayout;
                if (v5_3 != null) {
                    v5_3.setBackgroundResource(co3.shape_avatar_bg);
                    return;
                }
            }
        }
        return;
    }

    public final void onItemClick(android.view.View p1, int p2, Object p3)
    {
        p1.getClass();
        ((u34) p3).getClass();
        String v1_3 = ((u34) p3).h();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_3, this.getString(com.yunke.lib_common.R$string.recharge_duration))) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_3, this.getString(com.yunke.lib_common.R$string.consumption_details))) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_3, this.getString(com.yunke.lib_common.R$string.online_customer_service))) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_3, this.getString(com.yunke.lib_common.R$string.feedback))) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_3, this.getString(com.yunke.lib_common.R$string.help_center))) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_3, this.getString(com.yunke.lib_common.R$string.browser_assistant))) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_3, this.getString(com.yunke.lib_common.R$string.about_us))) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_3, this.getString(com.yunke.lib_common.R$string.prov_assistant))) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_3, this.getString(com.yunke.lib_common.R$string.setup_wizard))) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(v1_3, this.getString(com.yunke.lib_common.R$string.setting_value_edit))) {
                                                ee.z(this.getMContext(), "/App/SettingActivity", 0, this.getMContext());
                                            }
                                        } else {
                                            ee.z(this.getMContext(), "/App/SetupWizardActivity", 0, this.getMContext());
                                            return;
                                        }
                                    } else {
                                        ee.z(this.getMContext(), "/App/ProvisioningActivity", 0, this.getMContext());
                                        return;
                                    }
                                } else {
                                    ee.z(this.getMContext(), "/App/AboutUsActivity", 0, this.getMContext());
                                    return;
                                }
                            } else {
                                ee.z(this.getMContext(), "/App/BrowserActivity", 0, this.getMContext());
                                return;
                            }
                        } else {
                            ee.z(this.getMContext(), "/App/HelpCenterActivity", 0, this.getMContext());
                            return;
                        }
                    } else {
                        ee.z(this.getMContext(), "/App/FeedbackActivity", 0, this.getMContext());
                        return;
                    }
                }
                return;
            } else {
                ee.z(this.getMContext(), "/App/ConsumptionDetailsActivity", 0, this.getMContext());
                return;
            }
        } else {
            ee.z(this.getMContext(), "/App/RechargeActivity", 0, this.getMContext());
            return;
        }
    }

    public final void onResume()
    {
        super.onResume();
        int v0_0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        android.widget.ImageView v3 = 0;
        if (!v0_0.isLogin()) {
            android.widget.TextView v1_17 = this.getTAG();
            v1_17.getClass();
            com.yunke.lib_common.util.LogUtil.w(v1_17, "onResume  没有登录，退回到登录页面");
            android.widget.TextView v1_5 = this.getMContext();
            v1_5.getClass();
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/LoginByCodeActivity").with(0).navigation(v1_5);
        } else {
            kl2 v4_6 = ((com.yunke.aioutbound.view.main.mine.MineViewModel) this.viewModel());
            if (v4_6 != null) {
                com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v4_6, new am2(2, 0), new ul2(v4_6, 0), new ul2(v4_6, 1), 0, 0, 0, 0, 120, 0);
            }
            android.widget.TextView v1_12 = ((com.yunke.aioutbound.view.main.mine.MineViewModel) this.viewModel());
            if (v1_12 != null) {
                v1_12.c();
            }
        }
        kl2 v4_7;
        android.widget.TextView v1_13 = v0_0.isNormalAppMode();
        if (v1_13 == null) {
            v4_7 = 8;
        } else {
            v4_7 = 0;
        }
        int v5_4 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v5_4 != 0) {
            int v5_5 = v5_4.deviceCard;
            if (v5_5 != 0) {
                v5_5.setVisibility(v4_7);
            }
        }
        int v5_7 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v5_7 != 0) {
            int v5_8 = v5_7.deviceTitleRow;
            if (v5_8 != 0) {
                v5_8.setVisibility(v4_7);
            }
        }
        if (v1_13 != null) {
            android.widget.TextView v1_15 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
            if (v1_15 != null) {
                android.widget.TextView v1_16 = v1_15.tvDeviceTag;
                if (v1_16 != null) {
                    kl2 v4_10;
                    if (!v0_0.isOutbotEarphoneMode()) {
                        v4_10 = this.getString(com.yunke.lib_common.R$string.device_name_outbot);
                    } else {
                        v4_10 = "AI工作耳机";
                    }
                    v1_16.setText(v4_10);
                }
            }
            kl2 v4_13;
            android.widget.TextView v1_18 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
            kl2 v4_12 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
            if (v4_12 == null) {
                v4_13 = 0;
            } else {
                v4_13 = v4_12.btnConnectDevice;
            }
            v1_18.setOnTouchListener(v4_13, new kl2(this, 6));
            kl2 v4_15 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
            if (v4_15 != null) {
                v3 = v4_15.ivDeviceHelp;
            }
            v1_18.setOnTouchListener(v3, new kl2(this, 9));
        }
        try {
            boolean v2_0;
            if (!v0_0.isOutbotEarphoneMode()) {
                if (v0_0.isBleOutbotAudioMode()) {
                    v2_0 = pq.o.l(this.getMContext()).a.Q();
                    if (!v2_0) {
                        int v0_8 = com.yunke.lib_common.R$string.connect_device_now;
                    } else {
                        v0_8 = com.yunke.lib_common.R$string.device_connected;
                    }
                    android.widget.TextView v1_4 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
                    if (v1_4 != null) {
                        android.widget.TextView v1_6 = v1_4.btnConnectDevice;
                        if (v1_6 != null) {
                            v1_6.setText(v0_8);
                        }
                    }
                }
            } else {
                v2_0 = fc1.O.o(this.getMContext()).c.i();
            }
        } catch (Exception) {
        }
        com.yunke.aioutbound.view.main.mine.MineViewModel v14_2 = ((com.yunke.aioutbound.view.main.mine.MineViewModel) this.viewModel());
        if (v14_2 != null) {
            v14_2.e();
        }
        return;
    }

    public final void setListener()
    {
        kl2 v1_0;
        super.setListener();
        this.getMAdapter().setOnItemAnimListener(this);
        com.yunke.lib_common.listener.ViewClick v0_1 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        kl2 v1_19 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        android.widget.LinearLayout v2 = 0;
        if (v1_19 == null) {
            v1_0 = 0;
        } else {
            v1_0 = v1_19.avatarLayout;
        }
        kl2 v1_3;
        v0_1.setOnTouchListener(v1_0, new kl2(this, 0));
        kl2 v1_2 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v1_2 == null) {
            v1_3 = 0;
        } else {
            v1_3 = v1_2.tvSwitch;
        }
        kl2 v1_6;
        v0_1.setOnTouchListener(v1_3, new kl2(this, 1));
        kl2 v1_5 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v1_5 == null) {
            v1_6 = 0;
        } else {
            v1_6 = v1_5.btnRecharge;
        }
        kl2 v1_9;
        v0_1.setOnTouchListener(v1_6, new kl2(this, 2));
        kl2 v1_8 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v1_8 == null) {
            v1_9 = 0;
        } else {
            v1_9 = v1_8.layoutMonthlyMinutes;
        }
        kl2 v1_12;
        v0_1.setOnTouchListener(v1_9, new kl2(this, 3));
        kl2 v1_11 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v1_11 == null) {
            v1_12 = 0;
        } else {
            v1_12 = v1_11.itemAddWechat;
        }
        kl2 v1_16;
        v0_1.setOnTouchListener(v1_12, new kl2(this, 4));
        kl2 v1_14 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v1_14 == null) {
            v1_16 = 0;
        } else {
            v1_16 = v1_14.itemAddQyWechat;
        }
        kl2 v1_20;
        v0_1.setOnTouchListener(v1_16, new kl2(this, 5));
        kl2 v1_18 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v1_18 == null) {
            v1_20 = 0;
        } else {
            v1_20 = v1_18.itemAiAnalysis;
        }
        v0_1.setOnTouchListener(v1_20, new kl2(this, 7));
        kl2 v1_22 = ((com.yunke.aioutbound.databinding.FragmentMineBinding) this.viewBinding());
        if (v1_22 != null) {
            v2 = v1_22.itemCallSetting;
        }
        v0_1.setOnTouchListener(v2, new kl2(this, 8));
        return;
    }

    public final void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_11 = ((com.yunke.aioutbound.view.main.mine.MineViewModel) this.viewModel());
        if (v0_11 != null) {
            androidx.lifecycle.MutableLiveData v0_18 = v0_11.a;
            if (v0_18 != null) {
                v0_18.observe(this, new l32(6, new jl2(this, 4)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.main.mine.MineViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_6 = v0_5.f;
            if (v0_6 != null) {
                v0_6.observe(this, new l32(6, new jl2(this, 6)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.main.mine.MineViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.b;
            if (v0_10 != null) {
                v0_10.observe(this, new l32(6, new jl2(this, 7)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_13 = ((com.yunke.aioutbound.view.main.mine.MineViewModel) this.viewModel());
        if (v0_13 != null) {
            androidx.lifecycle.MutableLiveData v0_14 = v0_13.c;
            if (v0_14 != null) {
                v0_14.observe(this, new l32(6, new jl2(this, 8)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_16 = ((com.yunke.aioutbound.view.main.mine.MineViewModel) this.viewModel());
        if (v0_16 != null) {
            androidx.lifecycle.MutableLiveData v0_17 = v0_16.d;
            if (v0_17 != null) {
                v0_17.observe(this, new l32(6, new jl2(this, 9)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_20 = ((com.yunke.aioutbound.view.main.mine.MineViewModel) this.viewModel());
        if (v0_20 != null) {
            androidx.lifecycle.MutableLiveData v0_21 = v0_20.e;
            if (v0_21 != null) {
                v0_21.observe(this, new l32(6, new jl2(this, 10)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_22 = com.yunke.lib_common.livedata.KLiveData.INSTANCE;
        v0_22.with("event_check_account").observe(this, new l32(6, new jl2(this, 0)));
        v0_22.with("event_pay_success").observe(this, new l32(6, new jl2(this, 1)));
        v0_22.with("event_sip_account_changed").observe(this, new l32(6, new jl2(this, 2)));
        v0_22.with("event_sip_mode_changed").observe(this, new l32(6, new jl2(this, 3)));
        androidx.lifecycle.MutableLiveData v0_2 = ((com.yunke.aioutbound.view.main.mine.MineViewModel) this.viewModel());
        if (v0_2 != null) {
            androidx.lifecycle.MutableLiveData v0_3 = v0_2.g;
            if (v0_3 != null) {
                v0_3.observe(this, new l32(6, new jl2(this, 5)));
            }
        }
        return;
    }
}
