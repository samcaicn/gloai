package com.yunke.aioutbound.view.pay;
public final class RechargeDetailActivity extends com.yunke.module_base.view.activity.BaseListActivity {
    public String id;

    public RechargeDetailActivity()
    {
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.pay.RechargeDetailActivity p0, Integer p1)
    {
        return com.yunke.aioutbound.view.pay.RechargeDetailActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.pay.RechargeDetailActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.pay.RechargeDetailActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.pay.RechargeDetailActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.pay.RechargeDetailActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.pay.RechargeDetailActivity p0, String p1)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.databinding.ActivityRechargeDetailBinding) p0.viewBinding());
        if (v0_2 != null) {
            kotlin.Unit v0_3 = v0_2.tvAmount;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.pay.RechargeDetailActivity p0, Integer p1)
    {
        p0.setStatus(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.pay.RechargeDetailActivity p0, java.util.List p1)
    {
        kotlin.Unit v0_1 = p0.getMAdapter();
        p1.getClass();
        v0_1.setList(p1);
        return kotlin.Unit.INSTANCE;
    }

    private final void setStatus(Integer p3)
    {
        String v0_3 = com.yunke.aioutbound.bean.PayStatusEnum.PAY_SUCCESS.getType();
        if ((p3 == 0) || (p3.intValue() != v0_3)) {
            String v0_5 = com.yunke.aioutbound.bean.PayStatusEnum.PAY_FAILED.getType();
            if ((p3 == 0) || (p3.intValue() != v0_5)) {
                String v0_9 = com.yunke.aioutbound.bean.PayStatusEnum.CLOSED.getType();
                if ((p3 == 0) || (p3.intValue() != v0_9)) {
                    int v3_14 = ((com.yunke.aioutbound.databinding.ActivityRechargeDetailBinding) this.viewBinding());
                    if (v3_14 != 0) {
                        int v3_15 = v3_14.tvStatus;
                        if (v3_15 != 0) {
                            v3_15.setText(this.getString(com.yunke.lib_common.R$string.call_recharge_in_processing));
                        }
                    }
                    android.widget.ImageView v2_11 = ((com.yunke.aioutbound.databinding.ActivityRechargeDetailBinding) this.viewBinding());
                    if (v2_11 != null) {
                        android.widget.ImageView v2_12 = v2_11.ivStatus;
                        if (v2_12 != null) {
                            v2_12.setImageResource(ep3.ic_recharge_in_processing);
                        }
                    }
                } else {
                    int v3_9 = ((com.yunke.aioutbound.databinding.ActivityRechargeDetailBinding) this.viewBinding());
                    if (v3_9 != 0) {
                        int v3_10 = v3_9.tvStatus;
                        if (v3_10 != 0) {
                            v3_10.setText(this.getString(com.yunke.lib_common.R$string.call_recharge_closed));
                        }
                    }
                    android.widget.ImageView v2_8 = ((com.yunke.aioutbound.databinding.ActivityRechargeDetailBinding) this.viewBinding());
                    if (v2_8 != null) {
                        android.widget.ImageView v2_9 = v2_8.ivStatus;
                        if (v2_9 != null) {
                            v2_9.setImageResource(ep3.ic_recharge_failure);
                            return;
                        }
                    }
                }
            } else {
                int v3_4 = ((com.yunke.aioutbound.databinding.ActivityRechargeDetailBinding) this.viewBinding());
                if (v3_4 != 0) {
                    int v3_5 = v3_4.tvStatus;
                    if (v3_5 != 0) {
                        v3_5.setText(this.getString(com.yunke.lib_common.R$string.call_recharge_failure));
                    }
                }
                android.widget.ImageView v2_5 = ((com.yunke.aioutbound.databinding.ActivityRechargeDetailBinding) this.viewBinding());
                if (v2_5 != null) {
                    android.widget.ImageView v2_6 = v2_5.ivStatus;
                    if (v2_6 != null) {
                        v2_6.setImageResource(ep3.ic_recharge_failure);
                        return;
                    }
                }
            }
        } else {
            int v3_16 = ((com.yunke.aioutbound.databinding.ActivityRechargeDetailBinding) this.viewBinding());
            if (v3_16 != 0) {
                int v3_1 = v3_16.tvStatus;
                if (v3_1 != 0) {
                    v3_1.setText(this.getString(com.yunke.lib_common.R$string.call_recharge_successful));
                }
            }
            android.widget.ImageView v2_2 = ((com.yunke.aioutbound.databinding.ActivityRechargeDetailBinding) this.viewBinding());
            if (v2_2 != null) {
                android.widget.ImageView v2_3 = v2_2.ivStatus;
                if (v2_3 != null) {
                    v2_3.setImageResource(ep3.ic_recharge_success);
                    return;
                }
            }
        }
        return;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        this = new com.yunke.aioutbound.view.pay.RechargeDetailAdapter;
        this();
        return this;
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityRechargeDetailBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        android.content.Context v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            com.yunke.aioutbound.view.pay.RechargeDetailViewModel v1_4 = this.getString(com.yunke.lib_common.R$string.recharge_details);
            v1_4.getClass();
            v0_2.setTitleText(v1_4);
        }
        android.content.Context v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.pay.RechargeDetailViewModel v1_2 = ((com.yunke.aioutbound.view.pay.RechargeDetailViewModel) this.viewModel());
        if (v1_2 != null) {
            android.content.Context v0_3 = this.getContext();
            int v11_1 = this.id;
            v0_3.getClass();
            v1_2.setContext(v0_3);
            if ((v11_1 == 0) || (v11_1.length() > 0)) {
                com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v1_2, new kr3(v11_1, 0), new u(19, v1_2, v0_3), new m63(3), 1, 0, 0, 1, 48, 0);
            }
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.pay.RechargeDetailViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_8 = v0_6.b;
            if (v0_8 != null) {
                v0_8.observe(this, new l32(24, new ir3(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.pay.RechargeDetailViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.c;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(24, new ir3(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.pay.RechargeDetailViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.a;
            if (v0_7 != null) {
                v0_7.observe(this, new l32(24, new ir3(this, 2)));
            }
        }
        return;
    }
}
