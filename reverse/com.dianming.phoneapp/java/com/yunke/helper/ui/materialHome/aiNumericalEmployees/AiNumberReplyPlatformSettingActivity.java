package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumberReplyPlatformSettingActivity extends com.yunke.view.YunkeBaseActivity {
    private static final int A = 1;
    private static final int B = 0;
    private static final int C = 0;
    private static final int D = 100;
    private static final int E = 10;
    private static final int F = 0;
    public static final String G = "position";
    public static final String H = "data";
    public static final String I = "isMotoType";
    public static final String J = "platformType";
    public static final String K = "msgReplyConfigs";
    public static final com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$Companion u = None;
    public static final int v = 0;
    private static final int w = 1000;
    private static final int x = 0;
    private static final int y = 1000;
    private static final int z = 100;
    private com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding a;
    private int b;
    private com.yunke.repository.model.GetNumberChooseReplyModel c;
    private boolean d;
    private String e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private int q;
    private int r;
    private int s;
    private java.util.List t;

    static AiNumberReplyPlatformSettingActivity()
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.u = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$Companion(0);
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.v = 8;
        return;
    }

    public AiNumberReplyPlatformSettingActivity()
    {
        this.b = -1;
        this.e = "";
        this.f = 1;
        this.i = 1;
        this.l = 1;
        this.q = 1;
        this.s = 1000;
        this.t = new java.util.ArrayList();
        return;
    }

    private final void A0()
    {
        int v0_0 = this.a;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiChatSplitSettingView v1_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v3_2;
        int v4 = 2131232435;
        if (!this.f) {
            v3_2 = 2131232435;
        } else {
            v3_2 = 2131232433;
        }
        v0_0.ivSingleChoose.setImageResource(v3_2);
        int v0_5 = this.a;
        if (v0_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v3_13;
        if (!this.g) {
            v3_13 = 2131232435;
        } else {
            v3_13 = 2131232433;
        }
        v0_5.ivGroupChoose.setImageResource(v3_13);
        int v0_7 = this.a;
        if (v0_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v3_15;
        if (!this.h) {
            v3_15 = 2131232435;
        } else {
            v3_15 = 2131232433;
        }
        v0_7.ivGroupAllChoose.setImageResource(v3_15);
        int v0_9 = this.a;
        if (v0_9 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v3_17;
        if (!this.i) {
            v3_17 = 2131232435;
        } else {
            v3_17 = 2131232433;
        }
        v0_9.ivGroupAtChoose.setImageResource(v3_17);
        int v0_11 = this.a;
        if (v0_11 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v3_19;
        if (!this.j) {
            v3_19 = 2131232435;
        } else {
            v3_19 = 2131232433;
        }
        v0_11.ivGroupQuoteReplyChoose.setImageResource(v3_19);
        int v0_13 = this.a;
        if (v0_13 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v3_21;
        if (!this.k) {
            v3_21 = 2131232435;
        } else {
            v3_21 = 2131232433;
        }
        v0_13.ivGroupQuoteAtReplyChoose.setImageResource(v3_21);
        int v0_16 = this.a;
        if (v0_16 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v3_24;
        if (!this.l) {
            v3_24 = 2131232435;
        } else {
            v3_24 = 2131232433;
        }
        v0_16.ivReceiveTextChoose.setImageResource(v3_24);
        int v0_18 = this.a;
        if (v0_18 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_18 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v3_26;
        if (!this.m) {
            v3_26 = 2131232435;
        } else {
            v3_26 = 2131232433;
        }
        v0_18.ivReceiveImageChoose.setImageResource(v3_26);
        int v0_20 = this.a;
        if (v0_20 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v3_28;
        if (!this.n) {
            v3_28 = 2131232435;
        } else {
            v3_28 = 2131232433;
        }
        v0_20.ivReceiveVideoChoose.setImageResource(v3_28);
        int v0_22 = this.a;
        if (v0_22 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v3_0;
        if (!this.o) {
            v3_0 = 2131232435;
        } else {
            v3_0 = 2131232433;
        }
        v0_22.ivReceiveFileChoose.setImageResource(v3_0);
        int v0_1 = this.a;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        if (this.p) {
            v4 = 2131232433;
        }
        int v0_4;
        v0_1.ivReceiveVoiceTextChoose.setImageResource(v4);
        if (!this.g) {
            v0_4 = 8;
        } else {
            v0_4 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v3_3 = this.a;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        v3_3.tvGroupSettingTitle.setVisibility(v0_4);
        com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v3_5 = this.a;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.tvGroupSettingTip.setVisibility(v0_4);
        com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v3_7 = this.a;
        if (v3_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_7 = 0;
        }
        v3_7.layoutGroupSetting.setVisibility(v0_4);
        com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v3_9 = this.a;
        if (v3_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_9 = 0;
        }
        v3_9.tvSplitSettingTitle.setVisibility(v0_4);
        com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v3_11 = this.a;
        if (v3_11 != null) {
            v1_0 = v3_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.viewChatSplit.setVisibility(v0_4);
        return;
    }

    private final void B0()
    {
        android.widget.TextView v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvContextCountValue.setText(String.valueOf(this.r));
        return;
    }

    private final void C0()
    {
        android.widget.TextView v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvIntervalValue.setText(String.valueOf(this.s));
        return;
    }

    private final void D0()
    {
        if ((this.f) || (this.g)) {
            if (this.g) {
                if (this.d) {
                    if ((this.h) || (this.i)) {
                        if (this.d0() != 0) {
                            kotlin.Pair[] v1_22 = this.a;
                            if (v1_22 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_22 = 0;
                            }
                            kotlin.Pair v2_0 = 1;
                            this.q = (v1_22.viewChatSplit.getSelectedIndex() + 1);
                            kotlin.Pair v3_5 = new java.util.ArrayList();
                            if (this.f) {
                                v3_5.add("1");
                            }
                            if (this.g) {
                                v3_5.add("2");
                            }
                            java.util.ArrayList v6_3 = new java.util.ArrayList();
                            if (this.h) {
                                v6_3.add("1");
                            }
                            if (this.i) {
                                v6_3.add("2");
                            }
                            if (this.j) {
                                v6_3.add("3");
                            }
                            if (this.k) {
                                v6_3.add("4");
                            }
                            String v18 = kotlin.collections.CollectionsKt.joinToString$default(v6_3, ",", 0, 0, 0, 0, 0, 62, 0);
                            kotlin.Pair[] v1_38 = new java.util.ArrayList();
                            if (this.l) {
                                v1_38.add("1");
                            }
                            if (this.m) {
                                v1_38.add("3");
                            }
                            if (this.p) {
                                v1_38.add("34");
                            }
                            if (this.n) {
                                v1_38.add("43");
                            }
                            if (this.o) {
                                v1_38.add("49");
                            }
                            String v4_13 = this.c;
                            int v27 = 0;
                            if (v4_13 != null) {
                                if ((!this.f) && (!this.g)) {
                                    v2_0 = 0;
                                }
                                v4_13.setChoose(v2_0);
                            }
                            com.yunke.repository.model.MsgReplyConfigsEntity v15_1 = new com.yunke.repository.model.MsgReplyConfigsEntity(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.u.a(this.e), kotlin.collections.CollectionsKt.joinToString$default(v3_5, ",", 0, 0, 0, 0, 0, 62, 0), v18, kotlin.collections.CollectionsKt.joinToString$default(v1_38, ",", 0, 0, 0, 0, 0, 62, 0), 0, String.valueOf(this.s), "0", String.valueOf(this.q), String.valueOf(this.r), 16, 0);
                            kotlin.Pair[] v1_6 = this.c;
                            if (v1_6 != null) {
                                v1_6.setReplySetting(v15_1);
                            }
                            kotlin.Pair[] v1_8 = this.t.iterator();
                            while (v1_8.hasNext()) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.MsgReplyConfigsEntity) v1_8.next()).getPlatform(), v15_1.getPlatform())) {
                                    v27++;
                                }
                                kotlin.Pair[] v1_10 = v27;
                                if (v1_10 < null) {
                                    this.t.add(v15_1);
                                } else {
                                    this.t.set(v1_10, v15_1);
                                }
                                kotlin.Pair v2_9 = com.yunke.util.GsonUtils.a;
                                com.demon.corektx.ActivityResultApiKt.finishResult(this, new kotlin.Pair[] {kotlin.TuplesKt.to("position", Integer.valueOf(this.b)), kotlin.TuplesKt.to("data", v2_9.d(this.c)), kotlin.TuplesKt.to("msgReplyConfigs", v2_9.d(this.t))}));
                                return;
                            }
                            v27 = -1;
                        } else {
                            com.yunke.common.util.a.b(this, "请至少选择一种接收类型");
                            return;
                        }
                    }
                } else {
                    if ((this.h) || ((this.i) || ((this.j) || (this.k)))) {
                    }
                }
                com.yunke.common.util.a.b(this, "请至少选择一种群聊设置");
                return;
            }
        } else {
            com.yunke.common.util.a.b(this, "请至少选择一种消息类型");
            return;
        }
    }

    private final void E0(android.widget.TextView p6, String p7, String p8)
    {
        android.text.SpannableString v0_1 = new StringBuilder();
        v0_1.append(p7);
        v0_1.append(p8);
        int v8_2 = v0_1.toString();
        android.text.SpannableString v0_3 = new android.text.SpannableString(v8_2);
        int v7_1 = p7.length();
        int v8_1 = v8_2.length();
        v0_3.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#8C96A8")), v7_1, v8_1, 33);
        v0_3.setSpan(new android.text.style.AbsoluteSizeSpan(12, 1), v7_1, v8_1, 33);
        p6.setText(v0_3);
        return;
    }

    private final void F0(android.view.View p3)
    {
        new com.lxj.xpopup.XPopup$Builder(this).F(p3).S(Boolean.FALSE).Z(1).q0(j2.d.d).m0(p3.getWidth()).r(new com.yunke.helper.dialog.MaterialAtViewDialog(this, "只选择单聊 / 群聊其中一类，\n会造成另一类会话未读标识消失。\n例如：仅勾选单聊，在获取的时候\n群聊的未读消息也会被点击，\n导致未读标识消失")).P();
        return;
    }

    private final void G0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$GroupMode p3)
    {
        String v3_10 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$WhenMappings.b[p3.ordinal()];
        if (v3_10 == 1) {
            this.h = (this.h ^ 1);
        } else {
            if (v3_10 == 2) {
                this.i = (this.i ^ 1);
            } else {
                if (v3_10 == 3) {
                    this.j = (this.j ^ 1);
                } else {
                    if (v3_10 == 4) {
                        String v3_6 = this.k;
                        this.k = (v3_6 ^ 1);
                        if (v3_6 == null) {
                            com.yunke.common.util.a.b(this, "回复引用消息，操作时间较长，请谨慎使用");
                        }
                    }
                }
            }
        }
        if (this.d) {
            this.j = 0;
            this.k = 0;
        }
        this.A0();
        return;
    }

    private final void H0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$ReceiveOption p3)
    {
        if ((this.d0() != 1) || (!this.z0(p3))) {
            int v3_1 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$WhenMappings.a[p3.ordinal()];
            if (v3_1 == 1) {
                this.l = (this.l ^ 1);
            } else {
                if (v3_1 == 2) {
                    this.m = (this.m ^ 1);
                } else {
                    if (v3_1 == 3) {
                        this.n = (this.n ^ 1);
                    } else {
                        if (v3_1 == 4) {
                            this.o = (this.o ^ 1);
                        } else {
                            if (v3_1 == 5) {
                                this.p = (this.p ^ 1);
                            }
                        }
                    }
                }
            }
            this.A0();
            return;
        } else {
            com.yunke.common.util.a.b(this, "请至少选择一种内容类型");
            return;
        }
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.u0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.o0(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.v0(p0, p1);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.h0(p0, p1);
        return;
    }

    public static synthetic void N(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.n0(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.g0(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.j0(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.i0(p0, p1);
        return;
    }

    public static synthetic void R(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.s0(p0, p1);
        return;
    }

    public static synthetic void S(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.f0(p0, p1);
        return;
    }

    public static synthetic void T(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.x0(p0, p1);
        return;
    }

    public static synthetic void U(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.l0(p0, p1);
        return;
    }

    public static synthetic void V(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.m0(p0, p1);
        return;
    }

    public static synthetic void W(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.k0(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.q0(p0, p1);
        return;
    }

    public static synthetic void Y(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.w0(p0, p1);
        return;
    }

    public static synthetic void Z(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.t0(p0, p1);
        return;
    }

    public static synthetic void a0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.r0(p0, p1);
        return;
    }

    public static synthetic void b0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.p0(p0, p1);
        return;
    }

    private final varargs void c0(android.widget.TextView[] p9)
    {
        int v0 = p9.length;
        int v2 = 0;
        while (v2 < v0) {
            android.widget.TextView v3 = p9[v2];
            android.text.style.ForegroundColorSpan v4_3 = v3.getText().toString();
            if (kotlin.text.StringsKt.startsWith$default(v4_3, "*", 0, 2, 0)) {
                android.text.SpannableString v5_3 = new android.text.SpannableString(v4_3);
                v5_3.setSpan(new android.text.style.ForegroundColorSpan(android.graphics.Color.parseColor("#FF0000")), 0, 1, 33);
                v3.setText(v5_3);
            }
            v2++;
        }
        return;
    }

    private final int d0()
    {
        int v0_2;
        int v2_0 = 0;
        if (!this.l) {
            v0_2 = 0;
        } else {
            int v0_3 = this.a;
            if (v0_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_3 = 0;
            }
            if (v0_3.clReceiveText.getVisibility() != 0) {
            } else {
                v0_2 = 1;
            }
        }
        if (this.m) {
            com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v4_1 = this.a;
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_1 = 0;
            }
            if (v4_1.clReceiveImage.getVisibility() == 0) {
                v0_2++;
            }
        }
        if (this.n) {
            com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v4_5 = this.a;
            if (v4_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_5 = 0;
            }
            if (v4_5.clReceiveVideo.getVisibility() == 0) {
                v0_2++;
            }
        }
        if (this.o) {
            com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v4_9 = this.a;
            if (v4_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_9 = 0;
            }
            if (v4_9.clReceiveFile.getVisibility() == 0) {
                v0_2++;
            }
        }
        if (this.p) {
            com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding v4_13 = this.a;
            if (v4_13 != null) {
                v2_0 = v4_13;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            if (v2_0.clReceiveVoiceText.getVisibility() == 0) {
                v0_2++;
            }
        }
        return v0_2;
    }

    private final void e0()
    {
        android.widget.TextView v0_0 = this.a;
        long v2_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.viewMask.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.l(this));
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.clClose.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.m(this));
        android.widget.TextView v0_23 = this.a;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        v0_23.tvMsgTypeTip.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.n(this));
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, "qw")) {
            android.widget.TextView v0_27 = this.a;
            if (v0_27 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_27 = 0;
            }
            v0_27.tvMsgTypeTip.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            android.widget.TextView v0_29 = this.a;
            if (v0_29 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_29 = 0;
            }
            v0_29.tvMsgTypeTip.setOnClickListener(0);
            android.widget.TextView v0_31 = this.a;
            if (v0_31 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_31 = 0;
            }
            v0_31.tvMsgTypeTip.setClickable(0);
        }
        android.widget.TextView v0_33 = this.a;
        if (v0_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_33 = 0;
        }
        v0_33.clSingle.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.o(this));
        android.widget.TextView v0_35 = this.a;
        if (v0_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_35 = 0;
        }
        v0_35.clGroup.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.p(this));
        android.widget.TextView v0_38 = this.a;
        if (v0_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_38 = 0;
        }
        v0_38.clGroupAll.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.q(this));
        android.widget.TextView v0_40 = this.a;
        if (v0_40 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_40 = 0;
        }
        v0_40.clGroupAt.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.r(this));
        android.widget.TextView v0_42 = this.a;
        if (v0_42 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_42 = 0;
        }
        v0_42.clGroupQuoteReply.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.s(this));
        android.widget.TextView v0_44 = this.a;
        if (v0_44 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_44 = 0;
        }
        v0_44.clGroupQuoteAtReply.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.t(this));
        android.widget.TextView v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.clReceiveText.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.u(this));
        android.widget.TextView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.clReceiveImage.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.v(this));
        android.widget.TextView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.clReceiveVideo.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.w(this));
        android.widget.TextView v0_8 = this.a;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.clReceiveFile.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.x(this));
        android.widget.TextView v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.clReceiveVoiceText.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.y(this));
        android.widget.TextView v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.tvIntervalMinus.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.z(this));
        android.widget.TextView v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.tvIntervalPlus.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.a0(this));
        android.widget.TextView v0_17 = this.a;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.tvContextCountMinus.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.b0(this));
        android.widget.TextView v0_19 = this.a;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.tvContextCountPlus.setOnClickListener(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.c0(this));
        android.widget.TextView v0_21 = this.a;
        if (v0_21 != null) {
            v2_0 = v0_21;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        com.blankj.utilcode.util.u.q(v2_0.btn, 3000, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.d0(this));
        return;
    }

    private static final void f0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.G0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$GroupMode.d);
        return;
    }

    private static final void g0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.H0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$ReceiveOption.a);
        return;
    }

    private static final void h0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.H0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$ReceiveOption.b);
        return;
    }

    private static final void i0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.H0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$ReceiveOption.c);
        return;
    }

    private static final void j0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.H0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$ReceiveOption.d);
        return;
    }

    private static final void k0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.H0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$ReceiveOption.e);
        return;
    }

    private static final void l0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v2_1 = p1.s;
        if (v2_1 >= 100) {
            p1.s = (v2_1 - 100);
            p1.C0();
        }
        return;
    }

    private static final void m0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v2_1 = p1.s;
        if (v2_1 < 1000) {
            p1.s = (v2_1 + 100);
            p1.C0();
        }
        return;
    }

    private static final void n0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v2_1 = p1.r;
        if (v2_1 >= 10) {
            p1.r = (v2_1 - 10);
            p1.B0();
        }
        return;
    }

    private static final void o0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v2_1 = p1.r;
        if (v2_1 < 100) {
            p1.r = (v2_1 + 10);
            p1.B0();
        }
        return;
    }

    private static final void p0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    private static final void q0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.D0();
        return;
    }

    private static final void r0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    private static final void s0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "it");
        p1.F0(p2);
        return;
    }

    private static final void t0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.f = (p0.f ^ 1);
        p0.A0();
        return;
    }

    private static final void u0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.g = (p0.g ^ 1);
        p0.A0();
        return;
    }

    private static final void v0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.G0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$GroupMode.a);
        return;
    }

    private static final void w0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.G0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$GroupMode.b);
        return;
    }

    private static final void x0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.G0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$GroupMode.c);
        return;
    }

    private final void y0()
    {
        void v0_0 = this;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiChatSplitSettingView v1_0 = this.c;
        if (v1_0 != null) {
            int v2_15 = this.a;
            boolean v4 = 0;
            if (v2_15 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_15 = 0;
            }
            int v5_9;
            int v7 = 0;
            if (this.d) {
                v5_9 = 8;
            } else {
                v5_9 = 0;
            }
            v2_15.clGroupQuoteReply.setVisibility(v5_9);
            int v2_8 = this.a;
            if (v2_8 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_8 = 0;
            }
            int v5_15;
            if (this.d) {
                v5_15 = 8;
            } else {
                v5_15 = 0;
            }
            v2_8.clGroupQuoteAtReply.setVisibility(v5_15);
            int v2_14 = this.a;
            if (v2_14 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_14 = 0;
            }
            v2_14.clReceiveImage.setVisibility(0);
            int v2_19 = this.a;
            if (v2_19 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_19 = 0;
            }
            int v5_17;
            if (!this.d) {
                v5_17 = 8;
            } else {
                v5_17 = 0;
            }
            v2_19.clReceiveVoiceText.setVisibility(v5_17);
            int v2_21 = this.a;
            if (v2_21 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_21 = 0;
            }
            int v5_19;
            if (!this.d) {
                v5_19 = 8;
            } else {
                v5_19 = 0;
            }
            v2_21.clReceiveFile.setVisibility(v5_19);
            int v2_23 = this.a;
            if (v2_23 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_23 = 0;
            }
            if ((!this.d) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.e, "qw"))) {
                int v5_23 = 8;
            } else {
                v5_23 = 0;
            }
            v2_23.clReceiveVideo.setVisibility(v5_23);
            if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, "wechat")) {
                int v2_27 = this.a;
                if (v2_27 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_27 = 0;
                }
                int v2_28 = v2_27.tvReceiveText;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_28, "binding.tvReceiveText");
                v0_0 = this.E0(v2_28, "文本", "(包含引用)");
            }
            if ((v0_0.d) && (kotlin.jvm.internal.Intrinsics.areEqual(v0_0.e, "wechat"))) {
                int v2_32 = v0_0.a;
                if (v2_32 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_32 = 0;
                }
                int v2_34 = v2_32.tvReceiveImage;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_34, "binding.tvReceiveImage");
                v0_0 = v0_0.E0(v2_34, "图片", "(包含引用)");
            }
            int v2_0;
            if (!v0_0.d) {
                v2_0 = 8;
            } else {
                v2_0 = 0;
            }
            int v5_1 = v0_0.a;
            if (v5_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_1 = 0;
            }
            v5_1.tvIntervalTitle.setVisibility(v2_0);
            int v5_3 = v0_0.a;
            if (v5_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_3 = 0;
            }
            v5_3.tvIntervalTip.setVisibility(v2_0);
            int v5_5 = v0_0.a;
            if (v5_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_5 = 0;
            }
            v5_5.clInterval.setVisibility(v2_0);
            int v2_1 = v0_0.a;
            if (v2_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_1 = 0;
            }
            v2_1.tvOcclusionTitle.setVisibility(8);
            int v2_3 = v0_0.a;
            if (v2_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_3 = 0;
            }
            v2_3.viewOcclusion.setVisibility(8);
            int v2_5 = v0_0.a;
            if (v2_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_5 = 0;
            }
            int v2_6 = v2_5.tvMsgTypeTitle;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "binding.tvMsgTypeTitle");
            int v5_8 = v0_0.a;
            if (v5_8 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_8 = 0;
            }
            int v5_10 = v5_8.tvGroupSettingTitle;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_10, "binding.tvGroupSettingTitle");
            boolean v6_2 = v0_0.a;
            if (!v6_2) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_2 = 0;
            }
            boolean v6_3 = v6_2.tvSplitSettingTitle;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "binding.tvSplitSettingTitle");
            String v8_1 = v0_0.a;
            if (v8_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_1 = 0;
            }
            String v8_2 = v8_1.tvReceiveTitle;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "binding.tvReceiveTitle");
            String v9_1 = v0_0.a;
            if (v9_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v9_1 = 0;
            }
            String v9_2 = v9_1.tvIntervalTitle;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "binding.tvIntervalTitle");
            void v0_1 = v0_0.c0(new android.widget.TextView[] {v2_6, v5_10, v6_3, v8_2, v9_2}));
            int v2_9 = v1_0.getReplySetting();
            if (v2_9 == 0) {
                int v2_11 = v0_1.t.iterator();
                while (v2_11.hasNext()) {
                    int v5_12 = v2_11.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.MsgReplyConfigsEntity) v5_12).getPlatform(), com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.u.a(v0_1.e))) {
                    }
                    v2_9 = ((com.yunke.repository.model.MsgReplyConfigsEntity) v5_12);
                }
                v5_12 = 0;
            }
            int v5_13 = 1000;
            if (v2_9 == 0) {
                v0_1.f = v1_0.isChoose();
                v0_1.g = 0;
                v0_1.h = 0;
                v0_1.i = 1;
                v0_1.j = 0;
                v0_1.k = 0;
                v0_1.s = 1000;
                v0_1.l = 1;
                v0_1.m = 0;
                v0_1.n = 0;
                v0_1.o = 0;
                v0_1.p = 0;
                v0_1.q = 1;
                v0_1.r = 0;
            } else {
                String v8_6 = kotlin.text.StringsKt.split$default(v2_9.getMsgType(), new String[] {","}), 0, 0, 6, 0);
                v0_1.f = v8_6.contains("1");
                v0_1.g = v8_6.contains("2");
                String v8_8 = kotlin.text.StringsKt.split$default(v2_9.getGroupSetting(), new String[] {","}), 0, 0, 6, 0);
                v0_1.h = v8_8.contains("1");
                v0_1.i = v8_8.contains("2");
                v0_1.j = v8_8.contains("3");
                v0_1.k = v8_8.contains("4");
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiChatSplitSettingView v1_3 = kotlin.text.StringsKt.split$default(v2_9.getReceiveContentType(), new String[] {","}), 0, 0, 6, 0);
                v0_1.l = v1_3.contains("1");
                v0_1.m = v1_3.contains("3");
                v0_1.p = v1_3.contains("34");
                v0_1.n = v1_3.contains("43");
                v0_1.o = v1_3.contains("49");
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiChatSplitSettingView v1_6 = kotlin.text.StringsKt.toIntOrNull(v2_9.getSendInterval());
                if (v1_6 != null) {
                    v5_13 = v1_6.intValue();
                }
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiChatSplitSettingView v1_9;
                v0_1.s = v5_13;
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiChatSplitSettingView v1_8 = kotlin.text.StringsKt.toIntOrNull(v2_9.getGroupMsgSplitMode());
                if (v1_8 == null) {
                    v1_9 = 1;
                } else {
                    v1_9 = v1_8.intValue();
                }
                v0_1.q = v1_9;
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiChatSplitSettingView v1_11 = kotlin.text.StringsKt.toIntOrNull(v2_9.getContextLines());
                if (v1_11 != null) {
                    v7 = v1_11.intValue();
                }
                v0_1.r = v7;
            }
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiChatSplitSettingView v1_12 = v0_1.a;
            if (v1_12 != null) {
                v4 = v1_12;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v4.viewChatSplit.setChooseNumber((v0_1.q - 1));
            v0_1.A0().C0().B0();
            return;
        } else {
            return;
        }
    }

    private final boolean z0(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$ReceiveOption p2)
    {
        kotlin.NoWhenBranchMatchedException v2_8 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$WhenMappings.a[p2.ordinal()];
        if (v2_8 == 1) {
            return this.l;
        } else {
            if (v2_8 == 2) {
                return this.m;
            } else {
                if (v2_8 == 3) {
                    return this.n;
                } else {
                    if (v2_8 == 4) {
                        return this.o;
                    } else {
                        if (v2_8 != 5) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        } else {
                            return this.p;
                        }
                    }
                }
            }
        }
    }

    protected void initView()
    {
        this.b = this.getIntent().getIntExtra("position", -1);
        this.d = this.getIntent().getBooleanExtra("isMotoType", 0);
        java.util.List v0_3 = this.getIntent().getStringExtra("platformType");
        if (v0_3 == null) {
            v0_3 = "";
        }
        this.e = v0_3;
        this.c = ((com.yunke.repository.model.GetNumberChooseReplyModel) com.yunke.util.GsonUtils.a.a(this.getIntent().getStringExtra("data"), com.yunke.repository.model.GetNumberChooseReplyModel));
        java.util.List v0_8 = this.getIntent().getStringExtra("msgReplyConfigs");
        if (v0_8 != null) {
            java.util.List v0_10 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_8, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity$initView$1$type$1().getType()));
            if ((v0_10 != null) && (!v0_10.isEmpty())) {
                this.t = kotlin.collections.CollectionsKt.toMutableList(v0_10);
            }
        }
        if ((this.b >= 0) && (this.c != null)) {
            this.y0();
            this.e0();
            return;
        } else {
            this.finish();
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiNumberReplyPlatformSettingBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…PlatformSettingActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
