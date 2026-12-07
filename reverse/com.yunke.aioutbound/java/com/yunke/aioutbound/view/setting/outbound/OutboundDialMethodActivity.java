package com.yunke.aioutbound.view.setting.outbound;
public final class OutboundDialMethodActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private final u7 khbScanLauncher;

    public OutboundDialMethodActivity()
    {
        u7 v0_2 = this.registerForActivityResult(new t7(4), new de(this, 19));
        v0_2.getClass();
        this.khbScanLauncher = v0_2;
        return;
    }

    public static synthetic kotlin.Unit A(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.initData$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit B(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, int p1)
    {
        return com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.onOutboundSimSelected$lambda$0(p0, p1);
    }

    public static synthetic void C(android.widget.TextView p0, com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.applySectionTitleGradient$lambda$0(p0, p1);
        return;
    }

    public static synthetic void D(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.setListener$lambda$0$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit E(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, int p1)
    {
        return com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.onOutboundSimSelected$lambda$1(p0, p1);
    }

    public static synthetic void F(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.setListener$lambda$0$7(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit G(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, kotlin.Unit p1)
    {
        return com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.initData$lambda$0(p0, p1);
    }

    public static synthetic void H(android.app.AlertDialog p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.showAxbModifyPhoneDialog$lambda$0(p0, p1);
        return;
    }

    public static synthetic void I(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.setListener$lambda$0$1(p0, p1);
        return;
    }

    public static final synthetic void access$confirmKhbUnbind(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0)
    {
        p0.confirmKhbUnbind();
        return;
    }

    public static final synthetic void access$doKhbUnbind(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0)
    {
        p0.doKhbUnbind();
        return;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic void access$launchKhbScan(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0)
    {
        p0.launchKhbScan();
        return;
    }

    public static final synthetic void access$onOutboundSimSelected(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, int p1)
    {
        p0.onOutboundSimSelected(p1);
        return;
    }

    public static final synthetic void access$promptOutbotBtDefaultDialerIfNeeded(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0)
    {
        p0.promptOutbotBtDefaultDialerIfNeeded();
        return;
    }

    public static final synthetic void access$refreshRows(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0)
    {
        p0.refreshRows();
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.setting.outbound.OutboundAssistantViewModel access$viewModel(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0)
    {
        return ((com.yunke.aioutbound.view.setting.outbound.OutboundAssistantViewModel) p0.viewModel());
    }

    private final void applyOutboundSimCard(int p7)
    {
        kotlinx.coroutines.CoroutineScope v0_0 = tm2.b;
        if (v0_0 != null) {
            kotlinx.coroutines.CoroutineScope v0_2 = v0_0.getDirectionConfig();
            if (v0_2 != null) {
                v0_2.setSimStrategy(p7);
            }
        }
        this.refreshRows();
        com.yunke.aioutbound.view.setting.outbound.OutboundAssistantViewModel v7_1 = ((com.yunke.aioutbound.view.setting.outbound.OutboundAssistantViewModel) this.viewModel());
        if (v7_1 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v7_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new y63(v7_1, 0), 2, 0);
        }
        this.promptOutbotBtDefaultDialerIfNeeded();
        return;
    }

    private final void applySectionTitleGradient(android.widget.TextView p3)
    {
        if (p3 != null) {
            p3.post(new fb0(18, p3, this));
        }
        return;
    }

    private static final void applySectionTitleGradient$lambda$0(android.widget.TextView p10, com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p11)
    {
        float v5 = p10.getPaint().measureText(p10.getText().toString());
        if (v5 > 0) {
            p10.getPaint().setShader(new android.graphics.LinearGradient(0, 0, v5, 0, new int[] {p11.getColor(un3.color_1677FF), p11.getColor(un3.color_9452FF)}), 0, android.graphics.Shader$TileMode.CLAMP));
            p10.invalidate();
            return;
        } else {
            return;
        }
    }

    private final void applySelection(com.yunke.module_api.bean.DialModeEnum p8)
    {
        r94.a.c();
        if (!r94.b.a) {
            boolean v0_11 = g73.$EnumSwitchMapping$0[p8.ordinal()];
            if (v0_11 == 1) {
                if (!com.yunke.lib_common.util.SharedManage.INSTANCE.getBoolean("key_call_proxy_double_way", 0)) {
                    com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.dial_method_need_bind_first), 0, 4, 0);
                    this.showTwoWayBindDialog();
                    return;
                }
            } else {
                if (v0_11 == 2) {
                    if (!com.yunke.lib_common.util.SharedManage.INSTANCE.getBoolean("key_call_proxy_axb", 0)) {
                        com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.dial_method_need_bind_first), 0, 4, 0);
                        this.showFirstBindAxbDialog();
                        return;
                    }
                } else {
                    if (v0_11 == 3) {
                        if (!rw3.a()) {
                            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.default_outbound_sip), 0, 4, 0);
                            return;
                        }
                    } else {
                        if (v0_11 == 4) {
                            if (!c32.a()) {
                                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.dial_method_khb_need_bind), 0, 4, 0);
                                this.launchKhbScan();
                                return;
                            }
                        } else {
                            if (v0_11 != 5) {
                                wq1.q();
                                return;
                            }
                        }
                    }
                }
            }
            tm2.A0(p8);
            this.refreshRows();
            if (p8 == com.yunke.module_api.bean.DialModeEnum.SIM) {
                this.promptOutbotBtDefaultDialerIfNeeded();
            }
            return;
        } else {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.sip_bridge_config_locked), 0, 4, 0);
            return;
        }
    }

    private final void confirmKhbUnbind()
    {
        com.yunke.module_base.view.dialog.MessageDialog v0_6 = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow();
        h73 v1_10 = this.getString(com.yunke.lib_common.R$string.khb_unbind);
        v1_10.getClass();
        v0_6.setTitle(v1_10).setContent(this.getString(com.yunke.lib_common.R$string.khb_unbind_confirm, new Object[] {c32.b}))).setCancel(this.getString(com.yunke.lib_common.R$string.cancel)).setConfirm(this.getString(com.yunke.lib_common.R$string.confirm)).setOnClickListener(new h73(this));
        return;
    }

    private final void doKhbBind(String p14)
    {
        if (b32.c(p14) != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new i73(this, p14, 0), 3, 0);
            return;
        } else {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.khb_code_invalid), 0, 4, 0);
            this.showKhbManualCodeDialog();
            return;
        }
    }

    private final void doKhbUnbind()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new j73(this, 0), 3, 0);
        return;
    }

    private static final kotlin.Unit initData$lambda$0(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, kotlin.Unit p1)
    {
        p0.refreshRows();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$1(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p6, String p7)
    {
        p7.getClass();
        com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, p6.getContext(), p7, 0, 4, 0);
        p6.refreshRows();
        return kotlin.Unit.INSTANCE;
    }

    private final boolean isValidMobile(String p2)
    {
        boolean v1_0 = new kotlin.text.Regex;
        v1_0("^1\\d{10}$");
        return v1_0.matches(p2);
    }

    private static final void khbScanLauncher$lambda$0(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p1, dx3 p2)
    {
        String v2_1 = p2.a;
        if ((v2_1 != null) && (!kotlin.text.StringsKt.isBlank(v2_1))) {
            p1.doKhbBind(v2_1);
        }
        return;
    }

    public static synthetic void l(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.setListener$lambda$0$5(p0, p1);
        return;
    }

    private final void launchKhbScan()
    {
        ex3 v0_1 = new ex3();
        v0_1.b = ((java.util.List) java.util.Arrays.asList(new String[] {"QR_CODE"})));
        Class v1_0 = this.getString(com.yunke.lib_common.R$string.khb_scan_prompt);
        java.util.HashMap v2 = v0_1.a;
        if (v1_0 != null) {
            v2.put("PROMPT_MESSAGE", v1_0);
        }
        v2.put("BEEP_ENABLED", Boolean.FALSE);
        v2.put("SCAN_ORIENTATION_LOCKED", Boolean.TRUE);
        v0_1.c = com.yunke.aioutbound.view.setting.outbound.KhbScanActivity;
        this.khbScanLauncher.a(v0_1);
        return;
    }

    public static synthetic void m(android.app.AlertDialog p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.showFirstBindAxbDialog$lambda$0(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.setListener$lambda$0$3(p0, p1);
        return;
    }

    public static synthetic void o(android.app.AlertDialog p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.showTwoWayBindDialog$lambda$0(p0, p1);
        return;
    }

    private final void onOutboundSimSelected(int p8)
    {
        if (p8 != q73.e.b()) {
            int v0_2 = q73.c;
            if ((p8 != v0_2.b()) && (p8 != q73.d.b())) {
                this.applyOutboundSimCard(p8);
                return;
            } else {
                int v1_1 = this.getContext();
                v1_1.getClass();
                Integer v5 = 0;
                if (af2.m(v1_1, "android.permission.READ_PHONE_STATE") == 0) {
                    Integer v3_2 = android.telephony.SubscriptionManager.getDefaultDataSubscriptionId();
                    if (v3_2 != -1) {
                        int v1_3;
                        int v1_2 = v1_1.getSystemService("telephony_subscription_service");
                        if (!(v1_2 instanceof android.telephony.SubscriptionManager)) {
                            v1_3 = 0;
                        } else {
                            v1_3 = ((android.telephony.SubscriptionManager) v1_2);
                        }
                        if (v1_3 != 0) {
                            int v1_4 = v1_3.getActiveSubscriptionInfo(v3_2);
                            if (v1_4 != 0) {
                                int v1_5 = v1_4.getSimSlotIndex();
                                if (v1_5 == 0) {
                                    v5 = Integer.valueOf(v0_2.b());
                                } else {
                                    if (v1_5 == 1) {
                                        v5 = Integer.valueOf(q73.d.b());
                                    } else {
                                    }
                                }
                            }
                        } else {
                        }
                    } else {
                    }
                }
                if ((v5 == null) || (v5.intValue() == p8)) {
                    this.applyOutboundSimCard(p8);
                } else {
                    int v0_12 = this.getString(com.yunke.lib_common.R$string.outbound_sim_data_mismatch_warning, new Object[] {Integer.valueOf(this.simSlotDisplayNumber(v5.intValue())), Integer.valueOf(this.simSlotDisplayNumber(p8)), Integer.valueOf(this.simSlotDisplayNumber(p8))}));
                    v0_12.getClass();
                    this.showSimWarningDialog(v0_12, new b73(this, p8, 1));
                }
                return;
            }
        } else {
            int v0_14 = this.getString(com.yunke.lib_common.R$string.outbound_sim_dual_wheel_warning);
            v0_14.getClass();
            this.showSimWarningDialog(v0_14, new b73(this, p8, 0));
            return;
        }
    }

    private static final kotlin.Unit onOutboundSimSelected$lambda$0(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, int p1)
    {
        p0.applyOutboundSimCard(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit onOutboundSimSelected$lambda$1(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, int p1)
    {
        p0.applyOutboundSimCard(p1);
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic void p(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.setListener$lambda$0$8(p0, p1);
        return;
    }

    private final void promptOutbotBtDefaultDialerIfNeeded()
    {
        android.view.View v0_0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        if ((v0_0.isNormalAppMode()) && ((!v0_0.isPhoneBridgeMode()) && ((v0_0.isOutbotBtMode()) && ((!af2.T(this)) && ((!this.isFinishing()) && (!this.isDestroyed())))))) {
            android.view.View v0_4 = this.getWindow();
            if (v0_4 != null) {
                android.view.View v0_5 = v0_4.getDecorView();
                if (v0_5 != null) {
                    v0_5.post(new pe1(this, 21));
                }
            }
        }
        return;
    }

    private static final void promptOutbotBtDefaultDialerIfNeeded$lambda$0(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p2)
    {
        if ((!p2.isFinishing()) && ((!p2.isDestroyed()) && (!af2.T(p2)))) {
            com.yunke.module_base.view.dialog.MessageDialog v0_2 = new com.yunke.module_base.view.dialog.MessageDialog(p2).onShow();
            k73 v1_1 = p2.getString(com.yunke.lib_common.R$string.tip_title);
            v1_1.getClass();
            v0_2.setTitle(v1_1).setContent(p2.getString(com.yunke.lib_common.R$string.dial_method_outbot_bt_need_default_dialer)).setCancel(p2.getString(com.yunke.lib_common.R$string.cancel)).setConfirm(p2.getString(com.yunke.lib_common.R$string.ble_login_go_settings)).setOnClickListener(new k73(p2));
        }
        return;
    }

    public static synthetic void q(com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding p0, com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p1, android.app.AlertDialog p2, android.view.View p3)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.showFirstBindAxbDialog$lambda$1(p0, p1, p2, p3);
        return;
    }

    public static synthetic void r(android.app.AlertDialog p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.showKhbManualCodeDialog$lambda$0(p0, p1);
        return;
    }

    private final void refreshRows()
    {
        android.widget.ImageView v0_2 = ((com.yunke.aioutbound.databinding.ActivityOutboundDialMethodBinding) this.viewBinding());
        if (v0_2 != null) {
            int v8_2;
            com.yunke.module_api.bean.DialModeEnum v1_2 = this.getContext();
            android.widget.TextView v2_10 = a75.m();
            q73 v3_25 = a75.k();
            android.widget.TextView v4_0 = rw3.a();
            tg1 v5_3 = a75.d();
            int v6 = 1;
            if (v5_3 == null) {
                v8_2 = 0;
            } else {
                int v8_0 = v5_3.getKHB_CALL_HIDDEN();
                if ((v8_0 == 0) || (v8_0.intValue() != 1)) {
                } else {
                    v8_2 = 1;
                }
            }
            tg1 v5_6;
            if (v5_3 == null) {
                v5_6 = 0;
            } else {
                v5_6 = v5_3.getKHB_CALL_HIDDEN();
            }
            String v10_3;
            String v9_2 = new StringBuilder("是否隐藏卡呼宝外呼  KHB_CALL_HIDDEN=");
            v9_2.append(v5_6);
            com.yunke.lib_common.util.LogUtil.w("YunkeUtil", v9_2.toString());
            String v9_4 = 8;
            if (v2_10 != null) {
                v10_3 = 8;
            } else {
                v10_3 = 0;
            }
            android.widget.TextView v2_4;
            v0_2.sectionDouble.setVisibility(v10_3);
            if (v2_10 != null) {
                v2_4 = 8;
            } else {
                v2_4 = 0;
            }
            tg1 v5_10;
            v0_2.cardDouble.setVisibility(v2_4);
            if (v3_25 != null) {
                v5_10 = 8;
            } else {
                v5_10 = 0;
            }
            q73 v3_20;
            v0_2.sectionAxb.setVisibility(v5_10);
            if (v3_25 != null) {
                v3_20 = 8;
            } else {
                v3_20 = 0;
            }
            q73 v3_21;
            v0_2.cardAxb.setVisibility(v3_20);
            if (v4_0 == null) {
                v3_21 = 8;
            } else {
                v3_21 = 0;
            }
            q73 v3_22;
            v0_2.sectionSip.setVisibility(v3_21);
            if (v4_0 == null) {
                v3_22 = 8;
            } else {
                v3_22 = 0;
            }
            q73 v3_23;
            v0_2.cardSip.setVisibility(v3_22);
            if (v8_2 != 0) {
                v3_23 = 8;
            } else {
                v3_23 = 0;
            }
            v0_2.sectionKhb.setVisibility(v3_23);
            if (v8_2 == 0) {
                v9_4 = 0;
            }
            tg1 v5_14;
            v0_2.cardKhb.setVisibility(v9_4);
            android.widget.TextView v2_12 = v0_2.tvDoubleHint;
            q73 v3_24 = com.yunke.lib_common.util.SharedManage.INSTANCE;
            if (!v3_24.getBoolean("key_call_proxy_double_way", 0)) {
                v5_14 = v1_2.getString(com.yunke.lib_common.R$string.dial_method_double_unbound);
            } else {
                v5_14 = v1_2.getString(com.yunke.lib_common.R$string.dial_method_double_hint, new Object[] {v3_24.getString("key_call_proxy_double_way_phone", "")}));
            }
            q73 v3_1;
            v2_12.setText(v5_14);
            android.widget.TextView v2_13 = v0_2.tvAxbHint;
            if (!v3_24.getBoolean("key_call_proxy_axb", 0)) {
                v3_1 = v1_2.getString(com.yunke.lib_common.R$string.dial_method_axb_unbound);
            } else {
                v3_1 = v1_2.getString(com.yunke.lib_common.R$string.dial_method_axb_hint, new Object[] {v3_24.getString("key_call_proxy_axb_phone", "")}));
            }
            v2_13.setText(v3_1);
            if (v4_0 != null) {
                v0_2.tvSipHint.setText(v1_2.getString(com.yunke.lib_common.R$string.dial_method_sip_hint, new Object[] {rw3.c, ec4.c(rw3.a, ":", rw3.b)})));
            }
            if (v8_2 == 0) {
                q73 v3_8;
                android.widget.TextView v2_1 = v0_2.tvKhbHint;
                if (!c32.a()) {
                    v3_8 = v1_2.getString(com.yunke.lib_common.R$string.dial_method_khb_unbound);
                } else {
                    v3_8 = v1_2.getString(com.yunke.lib_common.R$string.dial_method_khb_hint, new Object[] {c32.b, c32.c}));
                }
                q73 v3_11;
                v2_1.setText(v3_8);
                if (!c32.a()) {
                    v3_11 = com.yunke.lib_common.R$string.dial_method_khb_scan;
                } else {
                    v3_11 = com.yunke.lib_common.R$string.dial_method_khb_rescan;
                }
                v0_2.tvKhbSettingLabel.setText(v1_2.getString(v3_11));
            }
            android.widget.TextView v4_6;
            android.widget.TextView v2_3 = this.resolveCurrentKind();
            q73 v3_13 = v0_2.ivSimRadio;
            v3_13.getClass();
            if (v2_3 != com.yunke.module_api.bean.DialModeEnum.SIM) {
                v4_6 = 0;
            } else {
                v4_6 = 1;
            }
            android.widget.TextView v4_8;
            this.updateRadio(v3_13, v4_6);
            q73 v3_14 = v0_2.ivDoubleRadio;
            v3_14.getClass();
            if (v2_3 != com.yunke.module_api.bean.DialModeEnum.RELAY) {
                v4_8 = 0;
            } else {
                v4_8 = 1;
            }
            android.widget.TextView v4_10;
            this.updateRadio(v3_14, v4_8);
            q73 v3_15 = v0_2.ivAxbRadio;
            v3_15.getClass();
            if (v2_3 != com.yunke.module_api.bean.DialModeEnum.AXB) {
                v4_10 = 0;
            } else {
                v4_10 = 1;
            }
            android.widget.TextView v4_12;
            this.updateRadio(v3_15, v4_10);
            q73 v3_16 = v0_2.ivSipRadio;
            v3_16.getClass();
            if (v2_3 != com.yunke.module_api.bean.DialModeEnum.SIP) {
                v4_12 = 0;
            } else {
                v4_12 = 1;
            }
            this.updateRadio(v3_16, v4_12);
            q73 v3_18 = jb3.d(tm2.w(), v1_2);
            android.widget.TextView v4_13 = v0_2.tvSimCardSettingValue;
            q73.a.getClass();
            v4_13.setText(tg1.h(v3_18).a(v1_2));
            android.widget.ImageView v0_1 = v0_2.ivKhbRadio;
            v0_1.getClass();
            if (v2_3 != com.yunke.module_api.bean.DialModeEnum.KHB) {
                v6 = 0;
            }
            this.updateRadio(v0_1, v6);
            return;
        } else {
            return;
        }
    }

    private final com.yunke.module_api.bean.DialModeEnum resolveCurrentKind()
    {
        com.yunke.module_api.bean.DialModeEnum v4_0 = a75.m();
        boolean v0 = a75.k();
        if ((!tm2.e0()) || (!c32.a())) {
            if ((!tm2.f0()) || (!rw3.a())) {
                if ((!tm2.d0()) || ((!com.yunke.lib_common.util.SharedManage.INSTANCE.getBoolean("key_call_proxy_double_way", 0)) || (v4_0 != null))) {
                    com.yunke.module_api.bean.DialModeEnum v1_5 = com.yunke.module_api.bean.DialModeEnum.AXB;
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(tm2.l(), v1_5.getCode())) || ((!com.yunke.lib_common.util.SharedManage.INSTANCE.getBoolean("key_call_proxy_axb", 0)) || (v0))) {
                        return com.yunke.module_api.bean.DialModeEnum.SIM;
                    } else {
                        return v1_5;
                    }
                } else {
                    return com.yunke.module_api.bean.DialModeEnum.RELAY;
                }
            } else {
                return com.yunke.module_api.bean.DialModeEnum.SIP;
            }
        } else {
            return com.yunke.module_api.bean.DialModeEnum.KHB;
        }
    }

    public static synthetic void s(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.promptOutbotBtDefaultDialerIfNeeded$lambda$0(p0);
        return;
    }

    private static final void setListener$lambda$0$0(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, android.view.View p1)
    {
        p0.applySelection(com.yunke.module_api.bean.DialModeEnum.SIM);
        return;
    }

    private static final void setListener$lambda$0$1(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, android.view.View p1)
    {
        p0.applySelection(com.yunke.module_api.bean.DialModeEnum.RELAY);
        return;
    }

    private static final void setListener$lambda$0$2(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, android.view.View p1)
    {
        p0.applySelection(com.yunke.module_api.bean.DialModeEnum.AXB);
        return;
    }

    private static final void setListener$lambda$0$3(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, android.view.View p1)
    {
        p0.applySelection(com.yunke.module_api.bean.DialModeEnum.SIP);
        return;
    }

    private static final void setListener$lambda$0$4(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, android.view.View p1)
    {
        p0.applySelection(com.yunke.module_api.bean.DialModeEnum.KHB);
        return;
    }

    private static final void setListener$lambda$0$5(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, android.view.View p1)
    {
        if (!c32.a()) {
            p0.launchKhbScan();
            return;
        } else {
            p0.showKhbBoundDialog();
            return;
        }
    }

    private static final void setListener$lambda$0$6(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, android.view.View p1)
    {
        p0.showTwoWayBindDialog();
        return;
    }

    private static final void setListener$lambda$0$7(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, android.view.View p1)
    {
        p0.showOutboundSimPicker();
        return;
    }

    private static final void setListener$lambda$0$8(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p2, android.view.View p3)
    {
        if (!com.yunke.lib_common.util.SharedManage.INSTANCE.getBoolean("key_call_proxy_axb", 0)) {
            p2.showFirstBindAxbDialog();
            return;
        } else {
            p2.showAxbModifyPhoneDialog();
            return;
        }
    }

    private final void showAxbModifyPhoneDialog()
    {
        com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding v2 = com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding.inflate(android.view.LayoutInflater.from(this.getContext()));
        v2.getClass();
        v2.tvTitle.setText(com.yunke.lib_common.R$string.axb_change_bind_dialog_title);
        v2.tvTip.setText(com.yunke.lib_common.R$string.axb_change_bind_dialog_tip);
        String v4 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("key_call_proxy_axb_phone", "");
        if (v4.length() > 0) {
            v2.etPhone.setText(v4);
            v2.etPhone.setSelection(v4.length());
        }
        v2.etPhone.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(11)})));
        android.app.AlertDialog v5 = new android.app.AlertDialog$Builder(this.getContext(), com.yunke.module_base.R$style.transparentDialog).setView(v2.getRoot()).create();
        v5.setCanceledOnTouchOutside(0);
        v2.tvCancel.setOnClickListener(new yj(v5, 2));
        v2.tvConfirm.setOnClickListener(new d73(v2, this, v4, v5, 0));
        androidx.constraintlayout.widget.ConstraintLayout v7_1 = v2.getRoot();
        v7_1.getClass();
        this.showBindPhoneDialog(v5, v7_1);
        return;
    }

    private static final void showAxbModifyPhoneDialog$lambda$0(android.app.AlertDialog p0, android.view.View p1)
    {
        p0.dismiss();
        return;
    }

    private static final void showAxbModifyPhoneDialog$lambda$1(com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding p9, com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p10, String p11, android.app.AlertDialog p12, android.view.View p13)
    {
        int v13_1;
        int v13_3 = p9.etPhone.getText();
        if (v13_3 == 0) {
            v13_1 = 0;
        } else {
            int v13_5 = v13_3.toString();
            if (v13_5 == 0) {
            } else {
                v13_1 = kotlin.text.StringsKt.trim(v13_5).toString();
            }
        }
        if (v13_1 == 0) {
            v13_1 = "";
        }
        String v2 = v13_1;
        if (p10.isValidMobile(v2)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2, p11)) {
                p9.tvConfirm.setEnabled(0);
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(p10), 0, 0, new l73(p10, v2, p12, p9, 0), 3, 0);
                return;
            } else {
                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, p10.getContext(), p10.getString(com.yunke.lib_common.R$string.axb_change_bind_same_phone), 0, 4, 0);
                return;
            }
        } else {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, p10.getContext(), p10.getString(com.yunke.lib_common.R$string.two_way_phone_invalid_tip), 0, 4, 0);
            return;
        }
    }

    private final void showBindPhoneDialog(android.app.AlertDialog p3, android.view.View p4)
    {
        p3.show();
        int v4_0 = p3.getWindow();
        if (v4_0 != 0) {
            v4_0.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        }
        int v4_2 = p3.getWindow();
        if (v4_2 != 0) {
            v4_2.setLayout(((int) (((float) com.yunke.lib_common.util.DisplayUtil.getWidth(this.getContext())) * 1064011039)), -2);
        }
        android.view.Window v2_6 = p3.getWindow();
        if (v2_6 != null) {
            v2_6.addFlags(2);
        }
        android.view.Window v2_7 = p3.getWindow();
        if (v2_7 != null) {
            v2_7.setDimAmount(1055286886);
        }
        return;
    }

    private final void showFirstBindAxbDialog()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding.inflate(android.view.LayoutInflater.from(this.getContext()));
        v0_2.getClass();
        v0_2.tvTitle.setText(com.yunke.lib_common.R$string.axb_first_bind_dialog_title);
        v0_2.tvTip.setText(com.yunke.lib_common.R$string.axb_first_bind_dialog_tip);
        android.app.AlertDialog v1_2 = v0_2.etPhone.getText();
        if (v1_2 != null) {
            v1_2.clear();
        }
        v0_2.etPhone.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(11)})));
        android.app.AlertDialog v1_7 = new android.app.AlertDialog$Builder(this.getContext(), com.yunke.module_base.R$style.transparentDialog).setView(v0_2.getRoot()).create();
        v1_7.setCanceledOnTouchOutside(0);
        v0_2.tvCancel.setOnClickListener(new yj(v1_7, 4));
        v0_2.tvConfirm.setOnClickListener(new e73(v0_2, this, v1_7, 1));
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = v0_2.getRoot();
        v0_3.getClass();
        this.showBindPhoneDialog(v1_7, v0_3);
        return;
    }

    private static final void showFirstBindAxbDialog$lambda$0(android.app.AlertDialog p0, android.view.View p1)
    {
        p0.dismiss();
        return;
    }

    private static final void showFirstBindAxbDialog$lambda$1(com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding p9, com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p10, android.app.AlertDialog p11, android.view.View p12)
    {
        androidx.lifecycle.LifecycleCoroutineScope v12_1;
        androidx.lifecycle.LifecycleCoroutineScope v12_4 = p9.etPhone.getText();
        if (v12_4 == null) {
            v12_1 = 0;
        } else {
            androidx.lifecycle.LifecycleCoroutineScope v12_6 = v12_4.toString();
            if (v12_6 == null) {
            } else {
                v12_1 = kotlin.text.StringsKt.trim(v12_6).toString();
            }
        }
        if (v12_1 == null) {
            v12_1 = "";
        }
        String v2 = v12_1;
        if (p10.isValidMobile(v2)) {
            p9.tvConfirm.setEnabled(0);
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(p10), 0, 0, new m73(p10, v2, p11, p9, 0), 3, 0);
            return;
        } else {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, p10.getContext(), p10.getString(com.yunke.lib_common.R$string.two_way_phone_invalid_tip), 0, 4, 0);
            return;
        }
    }

    private final void showKhbBoundDialog()
    {
        com.yunke.module_base.view.dialog.MessageDialog v0_6 = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow();
        n73 v1_10 = this.getString(com.yunke.lib_common.R$string.dial_method_khb_title);
        v1_10.getClass();
        v0_6.setTitle(v1_10).setContent(this.getString(com.yunke.lib_common.R$string.khb_bound_dialog_content, new Object[] {c32.b}))).setCancel(this.getString(com.yunke.lib_common.R$string.khb_unbind)).setConfirm(this.getString(com.yunke.lib_common.R$string.khb_rescan)).setOnClickListener(new n73(this));
        return;
    }

    private final void showKhbManualCodeDialog()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding.inflate(android.view.LayoutInflater.from(this.getContext()));
        v0_2.getClass();
        v0_2.tvTitle.setText(com.yunke.lib_common.R$string.khb_manual_code_title);
        v0_2.tvTip.setText(com.yunke.lib_common.R$string.khb_manual_code_tip);
        android.app.AlertDialog v1_2 = v0_2.etPhone.getText();
        if (v1_2 != null) {
            v1_2.clear();
        }
        v0_2.etPhone.setHint(this.getString(com.yunke.lib_common.R$string.khb_manual_code_hint));
        v0_2.etPhone.setInputType(1);
        android.app.AlertDialog v1_5 = v0_2.etPhone;
        e73 v3_1 = new android.text.InputFilter$LengthFilter(8);
        int v4_2 = new android.text.InputFilter$AllCaps();
        android.text.InputFilter[] v5_1 = new android.text.InputFilter[2];
        v5_1[0] = v3_1;
        v5_1[1] = v4_2;
        v1_5.setFilters(v5_1);
        android.app.AlertDialog v1_9 = new android.app.AlertDialog$Builder(this.getContext(), com.yunke.module_base.R$style.transparentDialog).setView(v0_2.getRoot()).create();
        v1_9.setCanceledOnTouchOutside(0);
        v0_2.tvCancel.setOnClickListener(new yj(v1_9, 3));
        v0_2.tvConfirm.setOnClickListener(new e73(v0_2, this, v1_9, 0));
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = v0_2.getRoot();
        v0_3.getClass();
        this.showBindPhoneDialog(v1_9, v0_3);
        return;
    }

    private static final void showKhbManualCodeDialog$lambda$0(android.app.AlertDialog p0, android.view.View p1)
    {
        p0.dismiss();
        return;
    }

    private static final void showKhbManualCodeDialog$lambda$1(com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding p6, com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p7, android.app.AlertDialog p8, android.view.View p9)
    {
        int v6_2;
        int v6_4 = p6.etPhone.getText();
        if (v6_4 == 0) {
            v6_2 = 0;
        } else {
            int v6_6 = v6_4.toString();
            if (v6_6 == 0) {
            } else {
                v6_2 = kotlin.text.StringsKt.trim(v6_6).toString();
            }
        }
        if (v6_2 == 0) {
            v6_2 = "";
        }
        int v6_3 = v6_2.toUpperCase(java.util.Locale.ROOT);
        v6_3.getClass();
        if (b32.c(v6_3) != null) {
            p8.dismiss();
            p7.doKhbBind(v6_3);
            return;
        } else {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, p7.getContext(), p7.getString(com.yunke.lib_common.R$string.khb_code_invalid), 0, 4, 0);
            return;
        }
    }

    private final void showOutboundSimPicker()
    {
        java.util.List v0_1 = jb3.a(this.getContext());
        fj2 v1_5 = ((Iterable) v0_1);
        int v2_7 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_5));
        fj2 v1_0 = v1_5.iterator();
        while (v1_0.hasNext()) {
            com.yunke.aioutbound.dialog.DataWheelDialog v3_7 = ((Number) v1_0.next()).intValue();
            q73.a.getClass();
            v2_7.add(tg1.h(v3_7).a(this.getContext()));
        }
        fj2 v1_1 = kotlin.collections.CollectionsKt.toMutableList(v2_7);
        int v2_4 = kotlin.ranges.RangesKt.coerceAtLeast(v0_1.indexOf(Integer.valueOf(jb3.d(tm2.w(), this.getContext()))), 0);
        com.yunke.aioutbound.dialog.DataWheelDialog v3_4 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
        v3_4.show();
        v3_4.c(v1_1, v2_4);
        v3_4.b = new fj2(9, v0_1, this);
        return;
    }

    private final void showSimWarningDialog(String p3, kotlin.jvm.functions.Function0 p4)
    {
        int v0_5 = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow();
        String v1_2 = this.getString(com.yunke.lib_common.R$string.tip_title);
        v1_2.getClass();
        v0_5.setTitle(v1_2).setContent(p3).setCancel(0).setConfirm(this.getString(com.yunke.lib_common.R$string.ble_auth_failed_confirm)).setOnClickListener(new o73(p4));
        return;
    }

    private final void showTwoWayBindDialog()
    {
        com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding v2 = com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding.inflate(android.view.LayoutInflater.from(this.getContext()));
        v2.getClass();
        String v4 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("key_call_proxy_double_way_phone", "");
        if (v4.length() > 0) {
            v2.etPhone.setText(v4);
            v2.etPhone.setSelection(v4.length());
        }
        v2.etPhone.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(11)})));
        android.app.AlertDialog v5 = new android.app.AlertDialog$Builder(this.getContext(), com.yunke.module_base.R$style.transparentDialog).setView(v2.getRoot()).create();
        v5.setCanceledOnTouchOutside(0);
        v2.tvCancel.setOnClickListener(new yj(v5, 5));
        v2.tvConfirm.setOnClickListener(new d73(v2, this, v4, v5, 1));
        androidx.constraintlayout.widget.ConstraintLayout v7_1 = v2.getRoot();
        v7_1.getClass();
        this.showBindPhoneDialog(v5, v7_1);
        return;
    }

    private static final void showTwoWayBindDialog$lambda$0(android.app.AlertDialog p0, android.view.View p1)
    {
        p0.dismiss();
        return;
    }

    private static final void showTwoWayBindDialog$lambda$1(com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding p9, com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p10, String p11, android.app.AlertDialog p12, android.view.View p13)
    {
        int v13_1;
        int v13_3 = p9.etPhone.getText();
        if (v13_3 == 0) {
            v13_1 = 0;
        } else {
            int v13_5 = v13_3.toString();
            if (v13_5 == 0) {
            } else {
                v13_1 = kotlin.text.StringsKt.trim(v13_5).toString();
            }
        }
        if (v13_1 == 0) {
            v13_1 = "";
        }
        String v2 = v13_1;
        if (p10.isValidMobile(v2)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2, p11)) {
                p9.tvConfirm.setEnabled(0);
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(p10), 0, 0, new p73(p10, v2, p12, p9, 0), 3, 0);
                return;
            } else {
                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, p10.getContext(), p10.getString(com.yunke.lib_common.R$string.axb_change_bind_same_phone), 0, 4, 0);
                return;
            }
        } else {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, p10.getContext(), p10.getString(com.yunke.lib_common.R$string.two_way_phone_invalid_tip), 0, 4, 0);
            return;
        }
    }

    private final int simSlotDisplayNumber(int p2)
    {
        if (p2 != q73.c.b()) {
            if (p2 != q73.d.b()) {
                return 1;
            } else {
                return 2;
            }
        } else {
            return 1;
        }
    }

    public static synthetic void t(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, dx3 p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.khbScanLauncher$lambda$0(p0, p1);
        return;
    }

    public static synthetic void u(com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding p0, com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p1, String p2, android.app.AlertDialog p3, android.view.View p4)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.showAxbModifyPhoneDialog$lambda$1(p0, p1, p2, p3, p4);
        return;
    }

    private final void updateRadio(android.widget.ImageView p1, boolean p2)
    {
        if (!p2) {
            this = co3.ic_dial_radio_off;
        } else {
            this = co3.ic_dial_radio_on;
        }
        p1.setImageResource(this);
        return;
    }

    public static synthetic void v(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.setListener$lambda$0$2(p0, p1);
        return;
    }

    public static synthetic void w(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.setListener$lambda$0$6(p0, p1);
        return;
    }

    public static synthetic void x(com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding p0, com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p1, android.app.AlertDialog p2, android.view.View p3)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.showKhbManualCodeDialog$lambda$1(p0, p1, p2, p3);
        return;
    }

    public static synthetic void y(com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.setListener$lambda$0$4(p0, p1);
        return;
    }

    public static synthetic void z(com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding p0, com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity p1, String p2, android.app.AlertDialog p3, android.view.View p4)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundDialMethodActivity.showTwoWayBindDialog$lambda$1(p0, p1, p2, p3, p4);
        return;
    }

    public void initData()
    {
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            f73 v1_3 = this.getString(com.yunke.lib_common.R$string.sip_test_mode);
            v1_3.getClass();
            v0_0.setTitleText(v1_3);
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_23 = this.getToolBarView();
        if (v0_23 != null) {
            v0_23.setMenuLayoutVisibility(8);
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_3;
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_2 = ((com.yunke.aioutbound.databinding.ActivityOutboundDialMethodBinding) this.viewBinding());
        if (v0_2 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.tvSimSectionTitle;
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_6;
        this.applySectionTitleGradient(v0_3);
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_5 = ((com.yunke.aioutbound.databinding.ActivityOutboundDialMethodBinding) this.viewBinding());
        if (v0_5 == null) {
            v0_6 = 0;
        } else {
            v0_6 = v0_5.tvDoubleSectionTitle;
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_9;
        this.applySectionTitleGradient(v0_6);
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_8 = ((com.yunke.aioutbound.databinding.ActivityOutboundDialMethodBinding) this.viewBinding());
        if (v0_8 == null) {
            v0_9 = 0;
        } else {
            v0_9 = v0_8.tvAxbSectionTitle;
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_12;
        this.applySectionTitleGradient(v0_9);
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_11 = ((com.yunke.aioutbound.databinding.ActivityOutboundDialMethodBinding) this.viewBinding());
        if (v0_11 == null) {
            v0_12 = 0;
        } else {
            v0_12 = v0_11.tvSipTitle;
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_15;
        this.applySectionTitleGradient(v0_12);
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_14 = ((com.yunke.aioutbound.databinding.ActivityOutboundDialMethodBinding) this.viewBinding());
        if (v0_14 == null) {
            v0_15 = 0;
        } else {
            v0_15 = v0_14.tvKhbTitle;
        }
        this.applySectionTitleGradient(v0_15);
        this.refreshRows();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_17 = ((com.yunke.aioutbound.view.setting.outbound.OutboundAssistantViewModel) this.viewModel());
        if (v0_17 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_18 = v0_17.a;
            if (v0_18 != null) {
                v0_18.observe(this, new l32(14, new f73(this, 0)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_20 = ((com.yunke.aioutbound.view.setting.outbound.OutboundAssistantViewModel) this.viewModel());
        if (v0_20 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_20), kotlinx.coroutines.Dispatchers.getIO(), 0, new w63(v0_20, 0), 2, 0);
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_22 = ((com.yunke.aioutbound.view.setting.outbound.OutboundAssistantViewModel) this.viewModel());
        if (v0_22 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_22), kotlinx.coroutines.Dispatchers.getIO(), 0, new x63(v0_22, 0), 2, 0);
        }
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_khb_bind_invalid").observe(this, new l32(14, new f73(this, 1)));
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onResume()
    {
        super.onResume();
        this.refreshRows();
        return;
    }

    public void setListener()
    {
        android.view.View v0_1 = ((com.yunke.aioutbound.databinding.ActivityOutboundDialMethodBinding) this.viewBinding());
        if (v0_1 != null) {
            v0_1.llSimSetCurrent.setOnClickListener(new c73(this, 8));
            v0_1.llDoubleSetCurrent.setOnClickListener(new c73(this, 0));
            v0_1.llAxbSetCurrent.setOnClickListener(new c73(this, 1));
            v0_1.llSipSetCurrent.setOnClickListener(new c73(this, 2));
            v0_1.llKhbSetCurrent.setOnClickListener(new c73(this, 3));
            v0_1.rowKhbSetting.setOnClickListener(new c73(this, 4));
            v0_1.rowDoubleSetting.setOnClickListener(new c73(this, 5));
            v0_1.rowSimCardSetting.setOnClickListener(new c73(this, 6));
            v0_1.rowAxbSetting.setOnClickListener(new c73(this, 7));
        }
        return;
    }
}
