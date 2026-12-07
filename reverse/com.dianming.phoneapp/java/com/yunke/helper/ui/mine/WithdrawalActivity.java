package com.yunke.helper.ui.mine;
public final class WithdrawalActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int j = 8;
    private com.yunke.common.net.entity.WxUserInfoEntity a;
    private final float b;
    private int c;
    private int d;
    private int e;
    private int f;
    private com.yunke.helper.ui.databinding.ActivityWithdrawalBinding g;
    private final android.view.View$OnClickListener h;
    private android.text.TextWatcher i;

    static WithdrawalActivity()
    {
        return;
    }

    public WithdrawalActivity()
    {
        this.d = 50000;
        this.h = new com.yunke.helper.ui.mine.g(this);
        this.i = new com.yunke.helper.ui.mine.WithdrawalActivity$onTextWatcher$1(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.mine.WithdrawalActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.mine.WithdrawalActivity.S(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityWithdrawalBinding K(com.yunke.helper.ui.mine.WithdrawalActivity p0)
    {
        return p0.g;
    }

    public static final synthetic String L(com.yunke.helper.ui.mine.WithdrawalActivity p0, double p1)
    {
        return p0.Q(p1);
    }

    public static final synthetic void M(com.yunke.helper.ui.mine.WithdrawalActivity p0, int p1)
    {
        p0.f = p1;
        return;
    }

    private final void N()
    {
        com.yunke.common.net.d.witchNewWxz().Z1().enqueue(new com.yunke.helper.ui.mine.WithdrawalActivity$getAmountOfMoney$1(this));
        return;
    }

    private final String O()
    {
        return com.yunke.common.i.c().o();
    }

    private final void P(long p4)
    {
        int v2_0;
        com.yunke.common.net.r v0 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.common.net.request.ObtainCashBody v1_3 = new com.yunke.common.net.request.ObtainCashBody().appId(this.O());
        int v2_2 = this.a;
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.getOpenid();
        }
        v0.L0(v1_3.openId(v2_0).amount(p4)).enqueue(new com.yunke.helper.ui.mine.WithdrawalActivity$getMoney$1(this));
        return;
    }

    private final String Q(double p3)
    {
        return new java.text.DecimalFormat("0.00").format(p3);
    }

    private final void R()
    {
        com.yunke.common.net.d.witchNewWxz().X2().enqueue(new com.yunke.helper.ui.mine.WithdrawalActivity$getRedEnvelopeMoney$1(this));
        return;
    }

    private static final void S(com.yunke.helper.ui.mine.WithdrawalActivity p5, android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        int v6_9 = p6.getId();
        if (v6_9 == 2131362024) {
            if (com.yunke.helper.f0.b(2000)) {
                if (p5.a != null) {
                    int v6_4;
                    int v6_2 = p5.g;
                    if (v6_2 == 0) {
                        v6_4 = 0;
                    } else {
                        int v6_3 = v6_2.etMoney;
                        if (v6_3 == 0) {
                        } else {
                            v6_4 = v6_3.getText();
                        }
                    }
                    long v0_3 = ((long) (Float.parseFloat(String.valueOf(v6_4)) * ((float) 100)));
                    if (v0_3 >= 0) {
                        if (v0_3 >= ((long) p5.c)) {
                            if (v0_3 <= ((long) p5.d)) {
                                if (v0_3 <= ((long) p5.f)) {
                                    int v6_16 = p5.e;
                                    if (v6_16 == 1) {
                                        com.yunke.common.utils.f.c(p5);
                                        p5.P(v0_3);
                                    } else {
                                        if (v6_16 == 2) {
                                            com.yunke.common.utils.f.c(p5);
                                            p5.T(v0_3);
                                            return;
                                        } else {
                                            com.yunke.common.utils.f.c(p5);
                                            p5.V(v0_3);
                                            return;
                                        }
                                    }
                                } else {
                                    com.yunke.helper.util.f.a("超过可提现金额");
                                    return;
                                }
                            } else {
                                com.yunke.helper.util.f.a("单笔最多可提现500元");
                                return;
                            }
                        } else {
                            if (p5.e != 1) {
                                com.yunke.helper.util.f.a("满0.3元才可提现哦");
                                return;
                            } else {
                                com.yunke.helper.util.f.a("满30元才可提现哦");
                                return;
                            }
                        }
                    } else {
                        com.yunke.helper.util.f.a("请输入金额");
                        return;
                    }
                } else {
                    com.yunke.helper.util.f.a("请先绑定微信");
                    return;
                }
            }
        } else {
            if (v6_9 == 2131362201) {
                com.yunke.helper.vip.c.h(p5);
                return;
            } else {
                if (v6_9 == 2131365041) {
                    int v6_19 = p5.g;
                    if (v6_19 != 0) {
                        int v6_20 = v6_19.etMoney;
                        if (v6_20 != 0) {
                            v6_20.setText(p5.Q((((double) p5.f) / 4636737291354636288)));
                            return;
                        }
                    }
                }
            }
        }
        return;
    }

    private final void T(long p4)
    {
        int v2_0;
        com.yunke.common.net.r v0 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.common.net.request.redenvelopes.RedEnvelopeBalanceWithdrawalBody v1_3 = new com.yunke.common.net.request.redenvelopes.RedEnvelopeBalanceWithdrawalBody().setSource("1");
        int v2_2 = this.a;
        if (v2_2 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_2.getOpenid();
        }
        v0.b2(v1_3.setOpenId(v2_0).setAmount(p4)).enqueue(new com.yunke.helper.ui.mine.WithdrawalActivity$redEnvelope$1(this));
        return;
    }

    private final void U(int p4)
    {
        String v0_3 = com.yunke.common.utils.b0.h("key_wechat_auth_user_info", "");
        if (android.text.TextUtils.isEmpty(v0_3)) {
            if (p4 == 1) {
                com.yunke.helper.util.f.a("绑定微信失败");
            }
        } else {
            String v4_4 = ((com.yunke.common.net.entity.WxUserInfoEntity) new com.google.gson.Gson().fromJson(v0_3, com.yunke.common.net.entity.WxUserInfoEntity));
            this.a = v4_4;
            if (v4_4 != null) {
                int v1_3;
                String v4_5 = com.yunke.common.h.a();
                String v0_1 = this.a;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                String v0_2 = v0_1.getHeadimgurl();
                int v1_2 = this.g;
                android.widget.TextView v2 = 0;
                if (v1_2 == 0) {
                    v1_3 = 0;
                } else {
                    v1_3 = v1_2.ivHeader;
                }
                v4_5.i(this, v0_2, v1_3);
                String v4_6 = this.g;
                if (v4_6 != null) {
                    v2 = v4_6.tvAccountName;
                }
                if (v2 != null) {
                    String v4_7 = this.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_7);
                    v2.setText(v4_7.getNickname());
                    return;
                }
            }
        }
        return;
    }

    private final void V(long p4)
    {
        int v2_1;
        com.yunke.common.net.r v0 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.common.net.request.ObtainCashBody v1_2 = new com.yunke.common.net.request.ObtainCashBody();
        int v2_0 = this.a;
        if (v2_0 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = v2_0.getOpenid();
        }
        v0.f1(v1_2.openId(v2_1).amount(p4)).enqueue(new com.yunke.helper.ui.mine.WithdrawalActivity$taskMoney$1(this));
        return;
    }

    private final void W()
    {
        com.yunke.common.net.d.witchNewWxz().H1().enqueue(new com.yunke.helper.ui.mine.WithdrawalActivity$taskTotalReward$1(this));
        return;
    }

    protected void initView()
    {
        this.e = this.getIntent().getIntExtra("type", 0);
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        android.widget.Button v0_1 = this.g;
        if (v0_1 != null) {
            android.widget.Button v0_2 = v0_1.titlebar;
            if (v0_2 != null) {
                v0_2.a(this, "提现");
            }
        }
        android.widget.Button v0_3 = this.g;
        if (v0_3 != null) {
            android.widget.Button v0_4 = v0_3.etMoney;
            if (v0_4 != null) {
                v0_4.addTextChangedListener(this.i);
            }
        }
        android.widget.Button v0_5 = this.g;
        if (v0_5 != null) {
            android.widget.Button v0_6 = v0_5.clAccount;
            if (v0_6 != null) {
                v0_6.setOnClickListener(this.h);
            }
        }
        android.widget.Button v0_7 = this.g;
        if (v0_7 != null) {
            android.widget.Button v0_8 = v0_7.tvAllWithdrawal;
            if (v0_8 != null) {
                v0_8.setOnClickListener(this.h);
            }
        }
        android.widget.Button v0_9 = this.g;
        if (v0_9 != null) {
            android.widget.Button v0_10 = v0_9.btnWithdrawal;
            if (v0_10 != null) {
                v0_10.setOnClickListener(this.h);
            }
        }
        this.U(0);
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    public final void onWechatAuthSuccess(com.yunke.helper.event.OnObtainWechatUserSuccessEvent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "event");
        this.U(1);
        return;
    }

    protected void refresh()
    {
        android.widget.TextView v2 = 0;
        if (this.e != 1) {
            int v0_6 = this.g;
            if (v0_6 != 0) {
                v2 = v0_6.tvWithdrawalLimit;
            }
            if (v2 != null) {
                v2.setText("单笔提现金额区间0.3-500元");
            }
            this.c = 30;
            if (this.e != 2) {
                this.W();
                return;
            } else {
                this.R();
                return;
            }
        } else {
            this.c = 3000;
            int v0_4 = this.g;
            if (v0_4 != 0) {
                v2 = v0_4.tvWithdrawalLimit;
            }
            if (v2 != null) {
                v2.setText("单笔提现金额区间30-500元");
            }
            this.N();
            return;
        }
    }

    protected int setContentId()
    {
        int v0_3;
        int v0_2 = com.yunke.helper.ui.databinding.ActivityWithdrawalBinding.inflate(android.view.LayoutInflater.from(this));
        this.g = v0_2;
        if (v0_2 == 0) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.getRoot();
        }
        this.setRootView(v0_3);
        return 0;
    }
}
