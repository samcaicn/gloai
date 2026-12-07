package com.yunke.helper.ui.redenvelopes;
public final class GiveRedEnvelopesActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int o = 8;
    private com.yunke.helper.ui.databinding.ActivityGiveRedEnvelopesBinding a;
    private com.yunke.common.net.entity.WxUserInfoEntity b;
    private int c;
    private String d;
    private com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity e;
    private String f;
    private boolean g;
    private String h;
    private String i;
    private final android.os.Handler j;
    private android.text.TextWatcher k;
    private android.text.TextWatcher l;
    private android.view.View$OnClickListener m;
    private boolean n;

    static GiveRedEnvelopesActivity()
    {
        return;
    }

    public GiveRedEnvelopesActivity()
    {
        this.c = 1;
        this.e = new com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity();
        this.g = 1;
        this.h = "";
        this.i = "";
        this.j = new com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity$mHandler$1(this);
        this.k = new com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity$moneyTextWatcher$1(this);
        this.l = new com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity$redEnvelopesTextWatcher$1(this);
        this.m = new com.yunke.helper.ui.redenvelopes.c(this);
        this.n = 1;
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p0)
    {
        com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.g0(p0);
        return;
    }

    public static synthetic void K(String p0, com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p1, float p2)
    {
        com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.o0(p0, p1, p2);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.f0(p0, p1);
        return;
    }

    public static synthetic void M(String p0, com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p1, String p2)
    {
        com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.n0(p0, p1, p2);
        return;
    }

    public static final synthetic void N(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p0)
    {
        p0.Y();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityGiveRedEnvelopesBinding O(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p0)
    {
        return p0.a;
    }

    public static final synthetic int P(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p0, java.io.File p1)
    {
        return p0.a0(p1);
    }

    public static final synthetic boolean Q(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p0)
    {
        return p0.g;
    }

    public static final synthetic void R(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p0, com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody p1)
    {
        p0.h0(p1);
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p0, com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void T(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p0, boolean p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void U(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p0, String p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void V(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p0)
    {
        p0.k0();
        return;
    }

    public static final synthetic void W(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p0, String p1, com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody p2)
    {
        p0.l0(p1, p2);
        return;
    }

    public static final synthetic void X(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p0, String p1)
    {
        p0.m0(p1);
        return;
    }

    private final void Y()
    {
        android.widget.TextView v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        android.widget.TextView v1_11;
        if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v1_0.etMoney.getText().toString()).toString())) {
            android.widget.TextView v1_5 = this.a;
            if (v1_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_5 = 0;
            }
            v1_11 = kotlin.text.StringsKt.trim(v1_5.etMoney.getText().toString()).toString();
        } else {
            v1_11 = "0.00";
        }
        String v4_24 = this.a;
        if (v4_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_24 = 0;
        }
        String v4_36;
        if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v4_24.etRedEnvelopesCount.getText().toString()).toString())) {
            String v4_31 = this.a;
            if (v4_31 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_31 = 0;
            }
            v4_36 = kotlin.text.StringsKt.trim(v4_31.etRedEnvelopesCount.getText().toString()).toString();
        } else {
            v4_36 = "1.00";
        }
        String v16;
        long v9_3;
        String v5_6 = Double.parseDouble(v1_11);
        double v7 = Double.parseDouble(v4_36);
        int v12_0 = 4591870180066957722;
        if (this.c != 1) {
            v16 = "binding";
            v5_6 *= v7;
            v9_3 = (Math.ceil(((4581421828931458171 * v5_6) * ((double) 100))) / ((double) 100));
            StringBuilder v3_10 = new StringBuilder();
            v3_10.append("----手续费22 =");
            v3_10.append(v9_3);
            com.yunke.util.LogUtils.a.c(v3_10.toString());
            if (v9_3 < 4591870180066957722) {
                String v2_26 = this.a;
                if (v2_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_26 = 0;
                }
                if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v2_26.etMoney.getText().toString()).toString())) {
                    v9_3 = v12_0;
                } else {
                    v12_0 = 0;
                }
            }
        } else {
            v16 = "binding";
            v9_3 = (Math.ceil(((4581421828931458171 * v5_6) * ((double) 100))) / ((double) 100));
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("----手续费1 =");
            v3_1.append(v9_3);
            com.yunke.util.LogUtils.a.c(v3_1.toString());
            if (v9_3 < 4591870180066957722) {
                String v2_7 = this.a;
                if (v2_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_7 = 0;
                }
                if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v2_7.etMoney.getText().toString()).toString())) {
                } else {
                    v12_0 = 0;
                }
            }
        }
        String v2_14 = (v5_6 + v9_3);
        int v12_1 = 0;
        if ((v5_6 > 0) || (v7 > 0)) {
            double v17 = (v5_6 / v7);
            if (v5_6 <= 4671226772094713856) {
                if (v17 <= 4641240890982006784) {
                    if (v17 >= 4602678819172646912) {
                        if (v7 <= 4661014508095930368) {
                            this.n = 1;
                        } else {
                            this.n = 0;
                            String v4_10 = this.a;
                            if (v4_10 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v16);
                                v4_10 = 0;
                            }
                            v4_10.tvHintMessage.setText("红包个数最多4000人");
                        }
                    } else {
                        this.n = 0;
                        String v4_12 = this.a;
                        if (v4_12 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v16);
                            v4_12 = 0;
                        }
                        v4_12.tvHintMessage.setText("单个红包金额不得低于0.5元");
                    }
                } else {
                    this.n = 0;
                    String v4_14 = this.a;
                    if (v4_14 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v16);
                        v4_14 = 0;
                    }
                    v4_14.tvHintMessage.setText("单个红包金额不得超过200元");
                }
            } else {
                this.n = 0;
                String v4_16 = this.a;
                if (v4_16 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v16);
                    v4_16 = 0;
                }
                v4_16.tvHintMessage.setText("单笔金额不得大于2万元");
            }
        }
        String v4_18 = this.a;
        if (v4_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v16);
            v4_18 = 0;
        }
        if (this.n) {
            v12_1 = 8;
        }
        v4_18.clHint.setVisibility(v12_1);
        if (v2_14 >= 0) {
            String v4_21 = this.a;
            if (v4_21 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v16);
                v4_21 = 0;
            }
            String v4_22 = v4_21.btnSendRedEnvelopes;
            String v2_15 = this.c0(v2_14);
            StringBuilder v3_5 = new StringBuilder();
            v3_5.append("¥");
            v3_5.append(v2_15);
            v3_5.append("  塞钱进红包去发送");
            v4_22.setText(v3_5.toString());
        } else {
            String v2_18 = this.a;
            if (v2_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v16);
                v2_18 = 0;
            }
            v2_18.btnSendRedEnvelopes.setText("塞钱进红包去发送");
        }
        String v2_20 = this.a;
        if (v2_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v16);
            v2_20 = 0;
        }
        android.widget.TextView v1_7 = v2_20.tvRedEnvelopesHandlingFee;
        String v2_21 = this.c0(v9_3);
        StringBuilder v3_8 = new StringBuilder();
        v3_8.append("需支付服务费¥");
        v3_8.append(v2_21);
        v1_7.setText(v3_8.toString());
        return;
    }

    private final boolean Z()
    {
        this.b = ((com.yunke.common.net.entity.WxUserInfoEntity) new com.google.gson.Gson().fromJson(com.yunke.common.utils.b0.h("key_wechat_auth_user_info", ""), com.yunke.common.net.entity.WxUserInfoEntity));
        int v0_1 = this.a;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v1_2;
        if (this.b == null) {
            v1_2 = 8;
        } else {
            v1_2 = 0;
        }
        v0_1.clWechatInfo.setVisibility(v1_2);
        if (this.b == null) {
            return 0;
        } else {
            return 1;
        }
    }

    private final int a0(java.io.File p2)
    {
        if (!p2.exists()) {
            com.yunke.helper.util.f.a("文件不存在！");
            return 0;
        } else {
            return new java.io.FileInputStream(p2).available();
        }
    }

    private final String c0(double p3)
    {
        return new java.text.DecimalFormat("0.00").format(p3);
    }

    private final void d0()
    {
        com.yunke.common.net.d.witchNewWxz().w1().enqueue(new com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity$getRedEnvelopesDefault$1(this));
        return;
    }

    private final boolean e0()
    {
        this.b = ((com.yunke.common.net.entity.WxUserInfoEntity) new com.google.gson.Gson().fromJson(com.yunke.common.utils.b0.h("key_wechat_auth_user_info", ""), com.yunke.common.net.entity.WxUserInfoEntity));
        int v0_1 = this.a;
        int v2_0 = 0;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        com.yunke.common.widget.CircleImageView v3_1;
        int v0_2 = v0_1.etName;
        com.yunke.common.widget.CircleImageView v3_0 = this.b;
        if (v3_0 == null) {
            v3_1 = 0;
        } else {
            v3_1 = v3_0.getNickname();
        }
        com.yunke.common.widget.CircleImageView v3_4;
        v0_2.setText(String.valueOf(v3_1));
        int v0_3 = com.bumptech.glide.b.I(this);
        com.yunke.common.widget.CircleImageView v3_3 = this.b;
        if (v3_3 == null) {
            v3_4 = 0;
        } else {
            v3_4 = v3_3.getHeadimgurl();
        }
        int v0_5 = v0_3.O(v3_4);
        com.yunke.common.widget.CircleImageView v3_5 = this.a;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        int v0_7;
        v0_5.p1(v3_5.civAvatar);
        int v0_6 = this.b;
        if (v0_6 == 0) {
            v0_7 = 0;
        } else {
            v0_7 = v0_6.getHeadimgurl();
        }
        this.h = String.valueOf(v0_7);
        int v0_9 = this.a;
        if (v0_9 != 0) {
            v2_0 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v1_5;
        if (this.b == null) {
            v1_5 = 8;
        } else {
            v1_5 = 0;
        }
        v2_0.clWechatInfo.setVisibility(v1_5);
        if (this.b == null) {
            return 0;
        } else {
            return 1;
        }
    }

    private static final void f0(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p16, android.view.View p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "this$0");
        com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_55 = p17.getId();
        String v2_73 = p16.a;
        if (v2_73 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_73 = 0;
        }
        if (v1_55 != v2_73.tvRedEnvelopesChange.getId()) {
            String v2_4 = p16.a;
            if (v2_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_4 = 0;
            }
            if (v1_55 != v2_4.clCover.getId()) {
                String v2_19 = p16.a;
                if (v2_19 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_19 = 0;
                }
                if (v1_55 != v2_19.ivMediaContainer.getId()) {
                    String v2_37 = p16.a;
                    if (v2_37 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_37 = 0;
                    }
                    if (v1_55 != v2_37.tvReadGz.getId()) {
                        String v2_61 = p16.a;
                        if (v2_61 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_61 = 0;
                        }
                        if (v1_55 != v2_61.tvChangeWechat.getId()) {
                            String v2_72 = p16.a;
                            if (v2_72 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_72 = 0;
                            }
                            if (v1_55 == v2_72.btnSendRedEnvelopes.getId()) {
                                if (p16.Z()) {
                                    com.yunke.util.GsonUtils.a.d(p16.e);
                                    if (com.yunke.helper.f0.b(5000)) {
                                        com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_75 = p16.a;
                                        if (v1_75 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v1_75 = 0;
                                        }
                                        if (!android.text.TextUtils.isEmpty(v1_75.etMoney.getText().toString())) {
                                            com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_80 = p16.a;
                                            if (v1_80 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v1_80 = 0;
                                            }
                                            long v8 = 0;
                                            if (Double.parseDouble(v1_80.etMoney.getText().toString()) > 0) {
                                                com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_85 = p16.a;
                                                if (v1_85 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v1_85 = 0;
                                                }
                                                if (!android.text.TextUtils.isEmpty(v1_85.etRedEnvelopesCount.getText().toString())) {
                                                    com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_3 = p16.a;
                                                    if (v1_3 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v1_3 = 0;
                                                    }
                                                    if (Double.parseDouble(v1_3.etMoney.getText().toString()) > 0) {
                                                        com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_8 = p16.a;
                                                        if (v1_8 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v1_8 = 0;
                                                        }
                                                        com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_20;
                                                        if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v1_8.etMoney.getText().toString()).toString())) {
                                                            com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_15 = p16.a;
                                                            if (v1_15 == null) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                v1_15 = 0;
                                                            }
                                                            v1_20 = kotlin.text.StringsKt.trim(v1_15.etMoney.getText().toString()).toString();
                                                        } else {
                                                            v1_20 = "0.00";
                                                        }
                                                        String v2_3 = p16.a;
                                                        if (v2_3 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v2_3 = 0;
                                                        }
                                                        String v2_16;
                                                        if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v2_3.etRedEnvelopesCount.getText().toString()).toString())) {
                                                            String v2_11 = p16.a;
                                                            if (v2_11 == null) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                v2_11 = 0;
                                                            }
                                                            v2_16 = kotlin.text.StringsKt.trim(v2_11.etRedEnvelopesCount.getText().toString()).toString();
                                                        } else {
                                                            v2_16 = "1.00";
                                                        }
                                                        com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_22;
                                                        long v10_2;
                                                        Integer v5_1;
                                                        double v6_1 = Double.parseDouble(v1_20);
                                                        com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_21 = Double.parseDouble(v2_16);
                                                        if (p16.c != 1) {
                                                            v1_22 = (v1_21 * v6_1);
                                                            v5_1 = "binding";
                                                            v10_2 = (Math.ceil(((4581421828931458171 * v1_22) * ((double) 100))) / ((double) 100));
                                                            if (v10_2 < 4591870180066957722) {
                                                                String v3_2 = p16.a;
                                                                if (v3_2 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    v3_2 = 0;
                                                                }
                                                                if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v3_2.etMoney.getText().toString()).toString())) {
                                                                    v8 = 4591870180066957722;
                                                                    v10_2 = v8;
                                                                }
                                                            }
                                                        } else {
                                                            v10_2 = (Math.ceil(((4581421828931458171 * v6_1) * ((double) 100))) / ((double) 100));
                                                            if (v10_2 >= 4591870180066957722) {
                                                                v5_1 = "binding";
                                                                v1_22 = v6_1;
                                                            } else {
                                                                com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_25 = p16.a;
                                                                if (v1_25 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    v1_25 = 0;
                                                                }
                                                                if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v1_25.etMoney.getText().toString()).toString())) {
                                                                    v8 = 4591870180066957722;
                                                                }
                                                                v5_1 = "binding";
                                                                v1_22 = v6_1;
                                                            }
                                                        }
                                                        long v10_4 = (v10_2 * ((double) 100));
                                                        com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_36 = new com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody().setType(Integer.valueOf(p16.c)).setAmount(Integer.valueOf(((int) (v6_1 * ((double) 100))))).setHandlingFee(Integer.valueOf(((int) v10_4))).setPayAmount(Integer.valueOf(((int) ((v1_22 * ((double) 100)) + v10_4))));
                                                        String v2_21 = p16.a;
                                                        if (v2_21 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v5_1);
                                                            v2_21 = 0;
                                                        }
                                                        com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_38 = v1_36.setPeopleNum(Integer.valueOf(Integer.parseInt(v2_21.etRedEnvelopesCount.getText().toString()))).setCoverId(p16.e.getId());
                                                        String v2_30 = p16.a;
                                                        if (v2_30 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v5_1);
                                                            v2_30 = 0;
                                                        }
                                                        String v3_15;
                                                        com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_39 = v1_38.setRemark(v2_30.etNote.getText().toString());
                                                        String v2_34 = p16.a;
                                                        if (v2_34 != null) {
                                                            v3_15 = v2_34;
                                                        } else {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v5_1);
                                                            v3_15 = 0;
                                                        }
                                                        com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_42 = v1_39.setSenderName(v3_15.etName.getText().toString()).setExpandUrl(p16.f).setSenderHeadUrl(p16.h);
                                                        if (android.text.TextUtils.isEmpty(p16.i)) {
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_42, "redEnvelopesPayBody");
                                                            p16.h0(v1_42);
                                                        } else {
                                                            if (android.text.TextUtils.isEmpty(p16.f)) {
                                                                p16.l0(p16.i, v1_42);
                                                                return;
                                                            } else {
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_42, "redEnvelopesPayBody");
                                                                p16.h0(v1_42);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        com.yunke.helper.util.f.a("请输入红包个数");
                                                        return;
                                                    }
                                                } else {
                                                    com.yunke.helper.util.f.a("请输入红包个数");
                                                    return;
                                                }
                                            } else {
                                                com.yunke.helper.util.f.a("请输入红包金额");
                                                return;
                                            }
                                        } else {
                                            com.yunke.helper.util.f.a("请输入红包金额");
                                            return;
                                        }
                                    }
                                } else {
                                    new com.yunke.view.dialog.SelectOpenServiceDialog(p16, "微信授权", "请完成微信授权来帮您快速群发", "去授权").e(new com.yunke.helper.ui.redenvelopes.d(p16)).show();
                                    return;
                                }
                            }
                            return;
                        } else {
                            com.yunke.helper.vip.c.h(p16);
                            return;
                        }
                    } else {
                        p16.startActivity(new android.content.Intent(p16, com.yunke.helper.ui.web.WebActivity).putExtra("url", "https://letssell.yunkecn.com/qxx/#/pages/red-envelope/protocol/index"));
                        return;
                    }
                } else {
                    com.hjq.permissions.g0.a0(p16).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})).s(new com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity$onClickListener$1$1(p16));
                    return;
                }
            } else {
                com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_51 = new android.content.Intent(p16, com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity);
                v1_51.putExtra("type", 1);
                v1_51.putExtra("coverId", p16.e.getId());
                p16.startActivity(v1_51);
                return;
            }
        } else {
            if (p16.c != 1) {
                com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_53 = p16.a;
                if (v1_53 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_53 = 0;
                }
                v1_53.ivCurrentRedEnvelopes.setVisibility(0);
                com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_56 = p16.a;
                if (v1_56 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_56 = 0;
                }
                v1_56.tvMoneySize.setText("总金额");
                com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_58 = p16.a;
                if (v1_58 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_58 = 0;
                }
                String v3_21;
                v1_58.tvCurrentRedEnvelopes.setText("当前为拼手气红包，改为");
                com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_60 = p16.a;
                if (v1_60 != null) {
                    v3_21 = v1_60;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_21 = 0;
                }
                v3_21.tvRedEnvelopesChange.setText("普通红包");
                p16.c = 1;
            } else {
                com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_62 = p16.a;
                if (v1_62 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_62 = 0;
                }
                v1_62.ivCurrentRedEnvelopes.setVisibility(8);
                com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_64 = p16.a;
                if (v1_64 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_64 = 0;
                }
                v1_64.tvMoneySize.setText("单个金额");
                com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_66 = p16.a;
                if (v1_66 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_66 = 0;
                }
                String v3_22;
                v1_66.tvCurrentRedEnvelopes.setText("当前为普通红包，改为");
                com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v1_68 = p16.a;
                if (v1_68 != null) {
                    v3_22 = v1_68;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_22 = 0;
                }
                v3_22.tvRedEnvelopesChange.setText("拼手气红包");
                p16.c = 2;
            }
            p16.Y();
            return;
        }
    }

    private static final void g0(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.vip.c.h(p1);
        return;
    }

    private final void h0(com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody p2)
    {
        com.yunke.common.net.d.witchNewWxz().V0(p2).enqueue(new com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity$redEnvelopesPay$1(this));
        return;
    }

    private final void i0()
    {
        android.widget.TextView v0_0 = this.a;
        android.view.View$OnClickListener v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.etMoney.addTextChangedListener(this.k);
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.etRedEnvelopesCount.addTextChangedListener(this.l);
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvRedEnvelopesChange.setOnClickListener(this.m);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.clCover.setOnClickListener(this.m);
        android.widget.TextView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.ivMediaContainer.setOnClickListener(this.m);
        android.widget.TextView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvReadGz.setOnClickListener(this.m);
        android.widget.TextView v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvChangeWechat.setOnClickListener(this.m);
        android.widget.TextView v0_13 = this.a;
        if (v0_13 != null) {
            v1_0 = v0_13;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.btnSendRedEnvelopes.setOnClickListener(this.m);
        return;
    }

    private final void k0()
    {
        com.luck.picture.lib.PictureSelector.create(this).openGallery(com.luck.picture.lib.config.PictureMimeType.ofAll()).imageEngine(com.yunke.common.g.a()).isCamera(1).selectionMode(1).maxVideoSelectNum(1).previewVideo(1).enableCrop(1).cutOutQuality(100).compress(1).videoQuality(1).synOrAsy(1).isReturnEmpty(1).isWithVideoImage(1).isAutomaticTitleRecyclerTop(1).minimumCompressSize(100).forResult(new com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity$showPicture$1(this));
        return;
    }

    private final void l0(String p11, com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody p12)
    {
        this.i = p11;
        com.yunke.common.utils.f.b();
        String v1_0 = com.yunke.common.i.d().getUserId();
        String v2_1 = com.yunke.common.i.d().getToken();
        retrofit2.Call v11_3 = p11.substring((kotlin.text.StringsKt.lastIndexOf$default(p11, "/", 0, 0, 6, 0) + 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_3, "this as java.lang.String).substring(startIndex)");
        ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).Y(v1_0, v2_1, okhttp3.MultipartBody$Part.Companion.createFormData("file", v11_3, okhttp3.RequestBody.Companion.create(new java.io.File(p11), okhttp3.MediaType.Companion.parse("file/*")))).enqueue(new com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity$uploadImageAndVideo$1(this, p12));
        return;
    }

    private final void m0(String p4)
    {
        this.a0(new java.io.File(p4));
        String v0_3 = this.getExternalCacheDir();
        Thread v1_5 = new StringBuilder();
        v1_5.append(v0_3);
        v1_5.append("/Video.mp4");
        String v0_2 = v1_5.toString();
        Thread v1_1 = new java.io.File(v0_2);
        if (v1_1.exists()) {
            v1_1.delete();
        }
        new Thread(new com.yunke.helper.ui.redenvelopes.b(p4, this, v0_2)).start();
        return;
    }

    private static final void n0(String p4, com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p5, String p6)
    {
        int v1_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "$filePath");
        com.yunke.helper.ui.redenvelopes.a v0_13 = new android.media.MediaMetadataRetriever();
        v0_13.setDataSource(p4);
        int v1_0 = v0_13.extractMetadata(18);
        Integer v2_0 = 0;
        if (v1_0 == 0) {
            v1_1 = 0;
        } else {
            v1_1 = Integer.valueOf(Integer.parseInt(v1_0));
        }
        int v3_1 = v0_13.extractMetadata(19);
        if (v3_1 != 0) {
            v2_0 = Integer.valueOf(Integer.parseInt(v3_1));
        }
        com.yunke.helper.ui.redenvelopes.a v0_2 = v0_13.extractMetadata(20);
        if (v0_2 != null) {
            Integer.parseInt(v0_2);
        }
        if ((v1_1 != 0) && (v2_0 != null)) {
            com.hw.videoprocessor.VideoProcessor.f(p5).x(p4).z((v1_1.intValue() / 3)).y((v2_0.intValue() / 3)).A(p6).p(1200000).C(new com.yunke.helper.ui.redenvelopes.a(p6, p5)).B();
        }
        return;
    }

    private static final void o0(String p3, com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p4, float p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$filePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        if (((int) (p5 * ((float) 100))) == 100) {
            java.io.File v5_1 = new android.os.Message();
            v5_1.arg1 = 1;
            v5_1.getData().putString("filePath", p3);
            p4.j.sendMessageDelayed(v5_1, 1000);
            p4.a0(new java.io.File(p3));
        }
        return;
    }

    public final boolean b0()
    {
        return this.n;
    }

    protected void initView()
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        com.yunke.view.TitlebarUI v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titlebar.a(this, "发红包");
        this.i0();
        return;
    }

    public final void j0(boolean p1)
    {
        this.n = p1;
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    public final void onPayOver(com.yunke.helper.event.OnPayOverEvent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "event");
        if (p2.isSuccess()) {
            this.setResult(-1);
            this.finish();
        }
        return;
    }

    public final void onWechatAuthSuccess(com.yunke.helper.event.OnObtainWechatUserSuccessEvent p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "event");
        if (this.Z()) {
            String v4_1 = this.a;
            String v1 = 0;
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_1 = 0;
            }
            if (android.text.TextUtils.isEmpty(v4_1.etName.getText().toString())) {
                String v4_6 = this.a;
                if (v4_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_6 = 0;
                }
                int v2_1;
                String v4_7 = v4_6.etName;
                int v2_0 = this.b;
                if (v2_0 == 0) {
                    v2_1 = 0;
                } else {
                    v2_1 = v2_0.getNickname();
                }
                v4_7.setText(String.valueOf(v2_1));
            }
            int v2_4;
            String v4_9 = com.bumptech.glide.b.I(this);
            int v2_3 = this.b;
            if (v2_3 == 0) {
                v2_4 = 0;
            } else {
                v2_4 = v2_3.getHeadimgurl();
            }
            String v4_10 = v4_9.O(v2_4);
            int v2_5 = this.a;
            if (v2_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_5 = 0;
            }
            v4_10.p1(v2_5.civAvatar);
            String v4_11 = this.b;
            if (v4_11 != null) {
                v1 = v4_11.getHeadimgurl();
            }
            this.h = String.valueOf(v1);
        }
        return;
    }

    protected void refresh()
    {
        this.d0();
        this.e0();
        return;
    }

    public final void refreshCover(com.yunke.common.event.RedEnvelopesConverEvent p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "event");
        com.yunke.util.GsonUtils.a.d(p4);
        if (1 == p4.getType()) {
            this.g = 0;
            if (!android.text.TextUtils.isEmpty(p4.getCover().getId())) {
                this.e.setId(p4.getCover().getId());
            }
            if (!android.text.TextUtils.isEmpty(p4.getCover().getUrl())) {
                p4.getCover().getUrl();
                this.e.setUrl(p4.getCover().getUrl());
                com.bumptech.glide.l v4_8 = ((com.bumptech.glide.l) com.bumptech.glide.b.I(this).X(((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().w0(com.yunke.helper.ui.DpUtil.a(this, 30), com.yunke.helper.ui.DpUtil.a(this, 42)))).O(this.e.getUrl()).i()).V0(com.bumptech.glide.request.i.U0(new com.bumptech.glide.load.resource.bitmap.g0(20)));
                com.yunke.helper.widget.RoundCornerImageView v0_21 = this.a;
                if (v0_21 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_21 = 0;
                }
                v4_8.p1(v0_21.ivCover);
            }
        }
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityGiveRedEnvelopesBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…iveRedEnvelopesActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
