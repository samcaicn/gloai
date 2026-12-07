package com.yunke.aioutbound.view.main.mine.provisioning;
public final class ProvisioningDetailActivity extends com.yunke.module_base.view.activity.ViewModelActivity implements lw {
    public static final tm3 Companion = None;
    private static final int MAX_LOG_LINES = 400;
    private mr2 lastIpcfg;
    private final kotlin.collections.ArrayDeque logLines;
    private ww manager;
    private final um3 wifiAdapter;
    private boolean wifiConnected;
    private com.google.android.material.bottomsheet.BottomSheetDialog wifiSheet;
    private com.yunke.aioutbound.databinding.DialogProvWifiListBinding wifiSheetBinding;

    static ProvisioningDetailActivity()
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.Companion = new tm3();
        return;
    }

    public ProvisioningDetailActivity()
    {
        this.logLines = new kotlin.collections.ArrayDeque();
        this.wifiAdapter = new um3(new pm3(this, 0));
        return;
    }

    public static synthetic void A(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.setListener$lambda$4(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit B(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.setListener$lambda$12$0(p0);
    }

    public static synthetic void C(com.yunke.aioutbound.databinding.ActivityProvisioningDetailBinding p0)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.renderLog$lambda$0(p0);
        return;
    }

    public static synthetic void D(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.setListener$lambda$7(p0, p1);
        return;
    }

    public static synthetic void E(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.setListener$lambda$2(p0, p1);
        return;
    }

    public static synthetic void F(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, String[] p1, android.content.DialogInterface p2, int p3)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showLangDialog$lambda$0(p0, p1, p2, p3);
        return;
    }

    public static synthetic kotlin.Unit G(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.setListener$lambda$4$0(p0);
    }

    public static synthetic void H(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.setListener$lambda$6(p0, p1);
        return;
    }

    public static synthetic void I(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showWifiSheet$lambda$0(p0, p1);
        return;
    }

    public static synthetic void J(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.setListener$lambda$10(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.setListener$lambda$9(p0, p1);
        return;
    }

    public static synthetic void L(android.widget.EditText p0, com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p1, uw p2, android.content.DialogInterface p3, int p4)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.promptWifiPassword$lambda$2(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic void M(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.content.DialogInterface p1)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showWifiSheet$lambda$1(p0, p1);
        return;
    }

    public static synthetic void N(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, mw p1, android.view.View p2)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.onSavedList$lambda$0(p0, p1, p2);
        return;
    }

    public static synthetic void P(kotlin.jvm.functions.Function0 p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.confirm$lambda$0(p0, p1, p2);
        return;
    }

    private final String authModeName(int p2)
    {
        switch (p2) {
            case 0:
                return "OPEN";
            case 1:
                return "WEP";
            case 2:
                return "WPA";
            case 3:
                return "WPA2";
            case 4:
                return "WPA/WPA2";
            case 5:
                return "WPA2-EAP";
            case 6:
                return "WPA3";
            case 7:
                return "WPA2/WPA3";
            default:
                return qq0.f(p2, "AUTH(", ")");
        }
    }

    private final String causeName(int p2)
    {
        int v2_1;
        if (p2 == 1) {
            v2_1 = com.yunke.lib_common.R$string.prov_cause_wrong_password;
        } else {
            if (p2 == 2) {
                v2_1 = com.yunke.lib_common.R$string.prov_cause_ap_not_found;
            } else {
                if (p2 == 3) {
                    v2_1 = com.yunke.lib_common.R$string.prov_cause_ap_rejected;
                } else {
                    if (p2 == 4) {
                        v2_1 = com.yunke.lib_common.R$string.prov_cause_dhcp_fail;
                    } else {
                        if (p2 == 5) {
                            v2_1 = com.yunke.lib_common.R$string.prov_cause_weak_signal;
                        } else {
                            v2_1 = com.yunke.lib_common.R$string.prov_cause_unknown;
                        }
                    }
                }
            }
        }
        String v1_1 = this.getString(v2_1);
        v1_1.getClass();
        return v1_1;
    }

    private final String codecName(int p1)
    {
        if (p1 == 0) {
            return "PCMA";
        } else {
            if (p1 == 1) {
                return "Opus";
            } else {
                return "-";
            }
        }
    }

    private final void confirm(String p3, kotlin.jvm.functions.Function0 p4)
    {
        na v0_1 = new na(this.getContext());
        v0_1.setMessage(p3);
        v0_1.setPositiveButton(com.yunke.lib_common.R$string.confirm, new n10(p4, 2));
        v0_1.setNegativeButton(com.yunke.lib_common.R$string.cancel, 0);
        v0_1.show();
        return;
    }

    private static final void confirm$lambda$0(kotlin.jvm.functions.Function0 p0, android.content.DialogInterface p1, int p2)
    {
        p0.invoke();
        return;
    }

    private final String diagEvtName(int p2)
    {
        int v2_1;
        if (p2 == 0) {
            v2_1 = com.yunke.lib_common.R$string.prov_diag_evt_no_match;
        } else {
            if (p2 == 1) {
                v2_1 = com.yunke.lib_common.R$string.prov_diag_evt_assoc_fail;
            } else {
                if (p2 == 2) {
                    v2_1 = com.yunke.lib_common.R$string.prov_diag_evt_dhcp_timeout;
                } else {
                    if (p2 == 3) {
                        v2_1 = com.yunke.lib_common.R$string.prov_diag_evt_got_ip;
                    } else {
                        if (p2 == 4) {
                            v2_1 = com.yunke.lib_common.R$string.prov_diag_evt_link_lost;
                        } else {
                            v2_1 = com.yunke.lib_common.R$string.prov_diag_evt_roam;
                        }
                    }
                }
            }
        }
        String v1_1 = this.getString(v2_1);
        v1_1.getClass();
        return v1_1;
    }

    private final String ipModeName(int p2)
    {
        int v2_1;
        if (p2 == 1) {
            v2_1 = com.yunke.lib_common.R$string.prov_ip_mode_static;
        } else {
            if (p2 == 2) {
                v2_1 = com.yunke.lib_common.R$string.prov_ip_mode_dns;
            } else {
                v2_1 = com.yunke.lib_common.R$string.prov_ip_mode_dhcp;
            }
        }
        String v1_1 = this.getString(v2_1);
        v1_1.getClass();
        return v1_1;
    }

    public static synthetic void l(com.yunke.aioutbound.databinding.DialogProvIpcfgBinding p0, com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p1, com.google.android.material.bottomsheet.BottomSheetDialog p2, android.view.View p3)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$2(p0, p1, p2, p3);
        return;
    }

    public static synthetic void m(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.setListener$lambda$12(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.aioutbound.databinding.DialogProvWifiManualBinding p0, com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p1, android.content.DialogInterface p2, int p3)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showManualInputDialog$lambda$0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void o(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.setListener$lambda$11(p0, p1);
        return;
    }

    private static final CharSequence onDiagList$lambda$0(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p7, jw p8)
    {
        String v0_1;
        p8.getClass();
        String v0_0 = p8.c;
        String v2_1 = "";
        if (v0_0 == null) {
            v0_1 = "";
        } else {
            long v3_0;
            String v0_2 = p7.causeName(v0_0);
            long v3_3 = p8.d;
            if (v3_3 == 0) {
                v3_0 = "";
            } else {
                v3_0 = qq0.f(v3_3, "(", ")");
            }
            v0_1 = ee.i(" ", v0_2, v3_0);
        }
        long v3_1 = p8.e;
        if (v3_1 != 0) {
            v2_1 = qq0.f(v3_1, " ", "dBm");
        }
        return s12.l(s12.n(p8.a, "+", "s ", p7.diagEvtName(p8.b)), v0_1, v2_1, " ", p8.f);
    }

    private static final void onSavedList$lambda$0(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, mw p1, android.view.View p2)
    {
        p0.showSavedActions(p1);
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, uw p1)
    {
        return com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.wifiAdapter$lambda$0(p0, p1);
    }

    private final String phaseName(int p2)
    {
        int v2_1;
        if (p2 == 1) {
            v2_1 = com.yunke.lib_common.R$string.prov_phase_scan;
        } else {
            if (p2 == 2) {
                v2_1 = com.yunke.lib_common.R$string.prov_phase_assoc;
            } else {
                if (p2 == 3) {
                    v2_1 = com.yunke.lib_common.R$string.prov_phase_dhcp;
                } else {
                    v2_1 = com.yunke.lib_common.R$string.prov_phase_link;
                }
            }
        }
        String v1_1 = this.getString(v2_1);
        v1_1.getClass();
        return v1_1;
    }

    private final String phyModeName(int p2)
    {
        if (p2 == 0) {
            return "LR";
        } else {
            if (p2 == 1) {
                return "802.11b (≤11Mbps)";
            } else {
                if (p2 == 2) {
                    return "802.11g (≤54Mbps)";
                } else {
                    if (p2 == 3) {
                        return "802.11a (≤54Mbps)";
                    } else {
                        if (p2 == 4) {
                            return "802.11n HT20 (≤72Mbps)";
                        } else {
                            if (p2 == 5) {
                                return "802.11n HT40 (≤150Mbps)";
                            } else {
                                return qq0.f(p2, "PHY(", ")");
                            }
                        }
                    }
                }
            }
        }
    }

    private final void promptWifiPassword(uw p7)
    {
        int v1_0 = p7.a;
        if (!p7.c) {
            android.widget.EditText v0_4 = new android.widget.EditText(this.getContext());
            v0_4.setInputType(129);
            v0_4.setHint(this.getString(com.yunke.lib_common.R$string.prov_wifi_password_hint));
            bh0 v2_2 = new android.widget.FrameLayout(this.getContext());
            v2_2.setPadding(((int) (v2_2.getResources().getDisplayMetrics().density * 1101004800)), 0, ((int) (v2_2.getResources().getDisplayMetrics().density * 1101004800)), 0);
            v2_2.addView(v0_4, new android.view.ViewGroup$LayoutParams(-1, -2));
            na v3_9 = new na(this.getContext());
            v3_9.setTitle(v1_0);
            v3_9.setView(v2_2);
            v3_9.setPositiveButton(com.yunke.lib_common.R$string.prov_wifi_send, new bh0(v0_4, this, p7, 1));
            v3_9.setNegativeButton(com.yunke.lib_common.R$string.cancel, 0);
            v3_9.show();
            return;
        } else {
            this.send(jg4.y(v1_0, ""), ee.i("WIFI_SET(", v1_0, ")"));
            return;
        }
    }

    private static final void promptWifiPassword$lambda$2(android.widget.EditText p0, com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p1, uw p2, android.content.DialogInterface p3, int p4)
    {
        byte[] v0_2;
        byte[] v0_1 = p0.getText();
        if (v0_1 == null) {
            v0_2 = "";
        } else {
            v0_2 = v0_1.toString();
            if (v0_2 == null) {
            }
        }
        p1.send(jg4.y(p2.a, v0_2), ee.i("WIFI_SET(", p2.a, ")"));
        return;
    }

    public static synthetic void q(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, String[] p1, android.content.DialogInterface p2, int p3)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showCodecDialog$lambda$0(p0, p1, p2, p3);
        return;
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.setListener$lambda$12$0$0(p0);
    }

    private final void renderAuthState(boolean p2)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityProvisioningDetailBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvAuthState;
            if (v0_2 != null) {
                int v2_1;
                if (p2 == 0) {
                    v2_1 = com.yunke.lib_common.R$string.prov_authing;
                } else {
                    v2_1 = com.yunke.lib_common.R$string.prov_auth_ok;
                }
                v0_2.setText(this.getString(v2_1));
            }
        }
        return;
    }

    private final void renderDeviceInfo(xs p4)
    {
        android.widget.TextView v3_3 = ((com.yunke.aioutbound.databinding.ActivityProvisioningDetailBinding) this.viewBinding());
        if (v3_3 != null) {
            String v4_2;
            v3_3.tvSn.setText("SN ".concat(p4.b));
            android.widget.TextView v3_2 = v3_3.tvFw;
            String v0_0 = p4.c;
            if (p4.d != 17) {
                v4_2 = "";
            } else {
                v4_2 = " · TK-LTE";
            }
            StringBuilder v1_2 = new StringBuilder("FW ");
            v1_2.append(v0_0);
            v1_2.append(v4_2);
            v3_2.setText(v1_2.toString());
            return;
        } else {
            return;
        }
    }

    private final void renderLog()
    {
        com.yunke.aioutbound.databinding.ActivityProvisioningDetailBinding v0_1 = ((com.yunke.aioutbound.databinding.ActivityProvisioningDetailBinding) this.viewBinding());
        if (v0_1 != null) {
            v0_1.tvLog.setText(kotlin.collections.CollectionsKt.o(this.logLines, "\n", 0, 0, 0, 62));
            v0_1.scrollLog.post(new pe1(v0_1, 24));
            return;
        } else {
            return;
        }
    }

    private static final void renderLog$lambda$0(com.yunke.aioutbound.databinding.ActivityProvisioningDetailBinding p1)
    {
        p1.scrollLog.fullScroll(130);
        return;
    }

    public static synthetic void s(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.setListener$lambda$1(p0, p1);
        return;
    }

    private final void send(byte[] p3, String p4)
    {
        ww v0 = this.manager;
        if (v0 != null) {
            if (v0.l) {
                v0.g(p4, p3);
                return;
            } else {
                String v3_2 = this.getString(com.yunke.lib_common.R$string.prov_need_auth);
                v3_2.getClass();
                this.toast(v3_2);
                return;
            }
        } else {
            return;
        }
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p2, android.view.View p3)
    {
        ww v2_1 = p2.manager;
        if (v2_1 != null) {
            byte[] v3_1 = new byte[1];
            v3_1[0] = -26;
            v2_1.g("QUERY", v3_1);
        }
        return;
    }

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        p0.showWifiSheet();
        return;
    }

    private static final void setListener$lambda$10(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p6, android.view.View p7)
    {
        String v7_3 = p6.getSystemService("clipboard");
        v7_3.getClass();
        ((android.content.ClipboardManager) v7_3).setPrimaryClip(android.content.ClipData.newPlainText("prov_log", kotlin.collections.CollectionsKt.o(p6.logLines, "\n", 0, 0, 0, 62)));
        String v7_2 = p6.getString(com.yunke.lib_common.R$string.prov_copied);
        v7_2.getClass();
        p6.toast(v7_2);
        return;
    }

    private static final void setListener$lambda$11(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p1, android.view.View p2)
    {
        kotlin.Unit v2_0 = p1.manager;
        if (v2_0 != null) {
            try {
                v2_0.o.clear();
            } catch (Throwable v1_1) {
                throw v1_1;
            }
        }
        p1.logLines.clear();
        p1.renderLog();
        return;
    }

    private static final void setListener$lambda$12(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p2, android.view.View p3)
    {
        String v3_1 = p2.getString(com.yunke.lib_common.R$string.prov_factory_reset_confirm);
        v3_1.getClass();
        p2.confirm(v3_1, new qm3(p2, 0));
        return;
    }

    private static final kotlin.Unit setListener$lambda$12$0(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p3)
    {
        String v0_1 = p3.getString(com.yunke.lib_common.R$string.prov_factory_reset_confirm);
        v0_1.getClass();
        p3.confirm(v0_1, new qm3(p3, 1));
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$12$0$0(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p2)
    {
        byte[] v0_1 = new byte[5];
        v0_1 = {-19, 89, 75, 82, 84};
        p2.send(v0_1, "FACTORY_RESET");
        return kotlin.Unit.INSTANCE;
    }

    private static final void setListener$lambda$2(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p1, android.view.View p2)
    {
        byte[] v2_1 = new byte[2];
        v2_1 = {-30, 1};
        p1.send(v2_1, "WIFI_CTRL(reconnect)");
        return;
    }

    private static final void setListener$lambda$3(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p1, android.view.View p2)
    {
        byte[] v2_1 = new byte[2];
        v2_1 = {-30, 0};
        p1.send(v2_1, "WIFI_CTRL(disconnect)");
        return;
    }

    private static final void setListener$lambda$4(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p2, android.view.View p3)
    {
        String v3_1 = p2.getString(com.yunke.lib_common.R$string.prov_wifi_clear_confirm);
        v3_1.getClass();
        p2.confirm(v3_1, new qm3(p2, 2));
        return;
    }

    private static final kotlin.Unit setListener$lambda$4$0(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p3)
    {
        byte[] v0_1 = new byte[1];
        v0_1[0] = -31;
        p3.send(v0_1, "WIFI_CLEAR");
        return kotlin.Unit.INSTANCE;
    }

    private static final void setListener$lambda$5(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p2, android.view.View p3)
    {
        byte[] v3_1 = new byte[1];
        v3_1[0] = -18;
        p2.send(v3_1, "WIFI_SAVED");
        return;
    }

    private static final void setListener$lambda$6(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        p0.showIpcfgSheet();
        return;
    }

    private static final void setListener$lambda$7(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        p0.showLangDialog();
        return;
    }

    private static final void setListener$lambda$8(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        p0.showCodecDialog();
        return;
    }

    private static final void setListener$lambda$9(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p2, android.view.View p3)
    {
        byte[] v3_1 = new byte[1];
        v3_1[0] = -20;
        p2.send(v3_1, "WIFI_DIAG");
        return;
    }

    private final void showCmdResult(nr2 p3)
    {
        int v0_0 = p3.b;
        if (v0_0 == 0) {
            String v3_11 = this.getString(com.yunke.lib_common.R$string.prov_cmd_ok);
            v3_11.getClass();
            this.toast(v3_11);
            return;
        } else {
            if (v0_0 == 3) {
                String v3_2 = this.getString(com.yunke.lib_common.R$string.prov_cmd_busy);
                v3_2.getClass();
                this.toast(v3_2);
                return;
            } else {
                if (v0_0 == 6) {
                    String v3_5 = this.getString(com.yunke.lib_common.R$string.prov_need_auth);
                    v3_5.getClass();
                    this.toast(v3_5);
                    return;
                } else {
                    String v3_13 = this.getString(com.yunke.lib_common.R$string.prov_cmd_rejected, new Object[] {String.format("0x%02X/%d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(p3.a), Integer.valueOf(p3.b)}), 2))}));
                    v3_13.getClass();
                    this.toast(v3_13);
                    return;
                }
            }
        }
    }

    private final void showCodecDialog()
    {
        String[] v0_1 = this.getString(com.yunke.lib_common.R$string.prov_codec_clear);
        v0_1.getClass();
        String[] v0_2 = new String[] {"PCMA", "Opus", v0_1});
        na v1_0 = new na(this.getContext());
        v1_0.setTitle(com.yunke.lib_common.R$string.prov_codec_label);
        v1_0.setItems(((CharSequence[]) v0_2), new sm3(this, v0_2, 1));
        v1_0.show();
        return;
    }

    private static final void showCodecDialog$lambda$0(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p3, String[] p4, android.content.DialogInterface p5, int p6)
    {
        String v0_1;
        if (p6 != 2) {
            v0_1 = p6;
        } else {
            v0_1 = 255;
        }
        String v0_2 = ((byte) v0_1);
        byte[] v5_1 = new byte[2];
        v5_1[0] = -24;
        v5_1[1] = v0_2;
        p3.send(v5_1, ee.i("SIP_CODEC(", p4[p6], ")"));
        return;
    }

    private final void showIpcfgSheet()
    {
        com.yunke.aioutbound.databinding.DialogProvIpcfgBinding v0_2 = com.yunke.aioutbound.databinding.DialogProvIpcfgBinding.inflate(android.view.LayoutInflater.from(this.getContext()));
        v0_2.getClass();
        com.google.android.material.bottomsheet.BottomSheetDialog v1_0 = new com.google.android.material.bottomsheet.BottomSheetDialog(this.getContext());
        v1_0.setContentView(v0_2.getRoot());
        String v2_1 = this.lastIpcfg;
        if (v2_1 != null) {
            android.widget.EditText v3_0 = v2_1.a;
            if (v3_0 == 1) {
                v0_2.rbStatic.setChecked(1);
            } else {
                if (v3_0 == 2) {
                    v0_2.rbDns.setChecked(1);
                } else {
                    v0_2.rbDhcp.setChecked(1);
                }
            }
            v0_2.etIp.setText(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$0$show(v2_1.b));
            v0_2.etMask.setText(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$0$show(v2_1.c));
            v0_2.etGw.setText(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$0$show(v2_1.d));
            v0_2.etDns1.setText(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$0$show(v2_1.e));
            v0_2.etDns2.setText(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$0$show(v2_1.f));
        }
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$updateEnabled(v0_2);
        v0_2.rgIpMode.setOnCheckedChangeListener(new ph(v0_2, 3));
        v0_2.btnIpApply.setOnClickListener(new n9(v0_2, this, v1_0, 5));
        v1_0.show();
        return;
    }

    private static final String showIpcfgSheet$lambda$0$show(String p1)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(p1, "0.0.0.0")) {
            p1 = "";
        }
        return p1;
    }

    private static final void showIpcfgSheet$lambda$1(com.yunke.aioutbound.databinding.DialogProvIpcfgBinding p0, android.widget.RadioGroup p1, int p2)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$updateEnabled(p0);
        return;
    }

    private static final void showIpcfgSheet$lambda$2(com.yunke.aioutbound.databinding.DialogProvIpcfgBinding p17, com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p18, com.google.android.material.bottomsheet.BottomSheetDialog p19, android.view.View p20)
    {
        int v2_1;
        if (!p17.rbStatic.isChecked()) {
            if (!p17.rbDns.isChecked()) {
                v2_1 = 0;
            } else {
                v2_1 = 2;
            }
        } else {
            v2_1 = 1;
        }
        byte[] v7_0;
        String v10_0;
        byte[] v3_0;
        byte[] v8_0;
        byte[] v6_0 = 0;
        if (v2_1 == 1) {
            byte[] v9_3;
            byte[] v3_2 = p17.etIp;
            v3_2.getClass();
            byte[] v3_3 = com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$2$parse(v3_2);
            byte[] v7_1 = p17.etMask;
            v7_1.getClass();
            byte[] v7_2 = com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$2$parse(v7_1);
            byte[] v8_1 = p17.etGw;
            v8_1.getClass();
            v8_0 = com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$2$parse(v8_1);
            byte[] v9_0 = p17.etDns1;
            v9_0.getClass();
            if (!com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$2$blank(v9_0)) {
                byte[] v9_2 = p17.etDns1;
                v9_2.getClass();
                v9_3 = com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$2$parse(v9_2);
            } else {
                v9_3 = 0;
            }
            String v10_1 = p17.etDns2;
            v10_1.getClass();
            if (!com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$2$blank(v10_1)) {
                byte[] v6_1 = p17.etDns2;
                v6_1.getClass();
                v6_0 = com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$2$parse(v6_1);
            }
            String v0_10;
            String v10_3 = p17.etDns1;
            v10_3.getClass();
            if ((!com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$2$blank(v10_3)) && (v9_3 == null)) {
                v0_10 = 1;
            } else {
                String v0_8 = p17.etDns2;
                v0_8.getClass();
                if ((com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$2$blank(v0_8)) || (v6_0 != null)) {
                    v0_10 = 0;
                }
            }
            if ((v3_3 != null) && ((v7_2 != null) && ((v8_0 != null) && (v0_10 == null)))) {
                v7_0 = v6_0;
                v6_0 = v7_2;
                v10_0 = v3_3;
                v3_0 = v9_3;
            } else {
                String v0_12 = p18.getString(com.yunke.lib_common.R$string.prov_bad_ip);
                v0_12.getClass();
                p18.toast(v0_12);
                return;
            }
        } else {
            if (v2_1 == 2) {
                byte[] v3_5 = p17.etDns1;
                v3_5.getClass();
                v3_0 = com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$2$parse(v3_5);
                byte[] v7_3 = p17.etDns2;
                v7_3.getClass();
                if (!com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$2$blank(v7_3)) {
                    byte[] v7_5 = p17.etDns2;
                    v7_5.getClass();
                    v7_0 = com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$2$parse(v7_5);
                } else {
                    v7_0 = 0;
                }
                if (v3_0 != null) {
                    String v0_13 = p17.etDns2;
                    v0_13.getClass();
                    if ((com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$2$blank(v0_13)) || (v7_0 != null)) {
                        v8_0 = 0;
                        v10_0 = v8_0;
                        byte[] v14_0 = new byte[22];
                        v14_0[0] = -22;
                        v14_0[1] = ((byte) v2_1);
                        if (v10_0 != null) {
                            int v13_0 = v14_0;
                            kotlin.collections.ArraysKt.n(v10_0, 2, 0, v13_0, 0, 12);
                            v14_0 = v13_0;
                        }
                        if (v6_0 != null) {
                            kotlin.collections.ArraysKt.n(v6_0, 6, 0, v14_0, 0, 12);
                        }
                        if (v8_0 != null) {
                            kotlin.collections.ArraysKt.n(v8_0, 10, 0, v14_0, 0, 12);
                        }
                        if (v3_0 != null) {
                            kotlin.collections.ArraysKt.n(v3_0, 14, 0, v14_0, 0, 12);
                        }
                        if (v7_0 != null) {
                            kotlin.collections.ArraysKt.n(v7_0, 18, 0, v14_0, 0, 12);
                        }
                        p18.send(v14_0, qq0.f(v2_1, "IPCFG_SET(mode=", ")"));
                        p19.dismiss();
                        return;
                    }
                }
                String v0_2 = p18.getString(com.yunke.lib_common.R$string.prov_bad_ip);
                v0_2.getClass();
                p18.toast(v0_2);
                return;
            } else {
                v3_0 = 0;
                v7_0 = 0;
                v8_0 = 0;
            }
        }
    }

    private static final boolean showIpcfgSheet$lambda$2$blank(android.widget.EditText p0)
    {
        int v0_2;
        int v0_1 = p0.getText();
        if (v0_1 == 0) {
            v0_2 = 0;
        } else {
            int v0_6 = v0_1.toString();
            if (v0_6 == 0) {
            } else {
                v0_2 = kotlin.text.StringsKt.trim(v0_6).toString();
            }
        }
        if ((v0_2 != 0) && (v0_2.length() != 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    private static final byte[] showIpcfgSheet$lambda$2$parse(android.widget.EditText p5)
    {
        int v5_2;
        int v5_1 = p5.getText();
        if (v5_1 == 0) {
            v5_2 = "";
        } else {
            int v5_6 = v5_1.toString();
            if (v5_6 == 0) {
            } else {
                v5_2 = kotlin.text.StringsKt.trim(v5_6).toString();
                if (v5_2 == 0) {
                }
            }
        }
        int v2 = 0;
        int v5_5 = kotlin.text.StringsKt.S(kotlin.text.StringsKt.trim(v5_2).toString(), new String[] {"."}), 0, 6);
        if (v5_5.size() == 4) {
            byte[] v0_3 = new byte[4];
            while (v2 < 4) {
                byte v3_2 = kotlin.text.StringsKt.toIntOrNull(((String) v5_5.get(v2)));
                if (v3_2 != 0) {
                    byte v3_3 = v3_2.intValue();
                    if ((v3_3 >= 0) && (v3_3 < 256)) {
                        v0_3[v2] = ((byte) v3_3);
                        v2++;
                    }
                }
            }
            return v0_3;
        }
        return 0;
    }

    private static final void showIpcfgSheet$updateEnabled(com.yunke.aioutbound.databinding.DialogProvIpcfgBinding p6)
    {
        int v5;
        boolean v0_1 = p6.rbStatic.isChecked();
        boolean v1_1 = p6.rbDns.isChecked();
        p6.etIp.setEnabled(v0_1);
        p6.etMask.setEnabled(v0_1);
        p6.etGw.setEnabled(v0_1);
        int v3 = 1;
        if ((!v0_1) && (!v1_1)) {
            v5 = 0;
        } else {
            v5 = 1;
        }
        p6.etDns1.setEnabled(v5);
        if ((!v0_1) && (!v1_1)) {
            v3 = 0;
        }
        p6.etDns2.setEnabled(v3);
        return;
    }

    private final void showJoinResult(xr2 p4)
    {
        if (p4.a != 0) {
            na v0_2 = new na(this.getContext());
            v0_2.setMessage(this.getString(com.yunke.lib_common.R$string.prov_join_fail, new Object[] {this.phaseName(p4.b), this.causeName(p4.c)})));
            v0_2.setPositiveButton(com.yunke.lib_common.R$string.confirm, 0);
            v0_2.show();
            return;
        } else {
            int v4_6 = this.getString(com.yunke.lib_common.R$string.prov_join_ok);
            v4_6.getClass();
            this.toast(v4_6);
            return;
        }
    }

    private final void showLangDialog()
    {
        String[] v0_1 = new String[] {"中文", "English"});
        na v1_2 = new na(this.getContext());
        v1_2.setTitle(com.yunke.lib_common.R$string.prov_lang_label);
        v1_2.setItems(((CharSequence[]) v0_1), new sm3(this, v0_1, 0));
        v1_2.show();
        return;
    }

    private static final void showLangDialog$lambda$0(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p3, String[] p4, android.content.DialogInterface p5, int p6)
    {
        byte[] v0_1 = new byte[2];
        v0_1[0] = -25;
        v0_1[1] = ((byte) p6);
        android.widget.TextView v3_3 = ((com.yunke.aioutbound.databinding.ActivityProvisioningDetailBinding) p3.send(v0_1, qq0.f(p6, "UI_LANG(", ")")).viewBinding());
        if (v3_3 != null) {
            android.widget.TextView v3_4 = v3_3.tvLangVal;
            if (v3_4 != null) {
                v3_4.setText(p4[p6]);
            }
        }
        return;
    }

    private final void showManualInputDialog()
    {
        int v0_3 = com.yunke.aioutbound.databinding.DialogProvWifiManualBinding.inflate(android.view.LayoutInflater.from(this.getContext()));
        v0_3.getClass();
        na v1_0 = new na(this.getContext());
        v1_0.setTitle(com.yunke.lib_common.R$string.prov_manual_input);
        v1_0.setView(v0_3.getRoot());
        v1_0.setPositiveButton(com.yunke.lib_common.R$string.prov_wifi_send, new ut1(2, v0_3, this));
        v1_0.setNegativeButton(com.yunke.lib_common.R$string.cancel, 0);
        v1_0.show();
        return;
    }

    private static final void showManualInputDialog$lambda$0(com.yunke.aioutbound.databinding.DialogProvWifiManualBinding p1, com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p2, android.content.DialogInterface p3, int p4)
    {
        String v3_1;
        String v3_2 = p1.etSsid.getText();
        String v4_0 = "";
        if (v3_2 == null) {
            v3_1 = "";
        } else {
            String v3_4 = v3_2.toString();
            if (v3_4 == null) {
            } else {
                v3_1 = kotlin.text.StringsKt.trim(v3_4).toString();
                if (v3_1 == null) {
                }
            }
        }
        byte[] v1_2 = p1.etPass.getText();
        if (v1_2 != null) {
            byte[] v1_3 = v1_2.toString();
            if (v1_3 != null) {
                v4_0 = v1_3;
            }
        }
        if (v3_1.length() != 0) {
            byte[] v1_6 = v3_1.getBytes(kotlin.text.Charsets.UTF_8);
            v1_6.getClass();
            if (v1_6.length <= 32) {
                p2.send(jg4.y(v3_1, v4_0), ee.i("WIFI_SET(", v3_1, ")"));
                return;
            }
        }
        byte[] v1_10 = p2.getString(com.yunke.lib_common.R$string.prov_ssid_hint);
        v1_10.getClass();
        p2.toast(v1_10);
        return;
    }

    private final void showSavedActions(mw p5)
    {
        CharSequence[] v0_3 = new String[] {this.getString(com.yunke.lib_common.R$string.prov_set_preferred), this.getString(com.yunke.lib_common.R$string.prov_forget)});
        na v1_0 = new na(this.getContext());
        v1_0.setTitle(p5.a);
        v1_0.setItems(((CharSequence[]) v0_3), new ut1(1, this, p5));
        v1_0.show();
        return;
    }

    private static final void showSavedActions$lambda$0(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p4, mw p5, android.content.DialogInterface p6, int p7)
    {
        if (p7 == null) {
            String v7_7 = p5.a.getBytes(kotlin.text.Charsets.UTF_8);
            v7_7.getClass();
            byte[] v0_5 = v7_7.length;
            if ((1 > v0_5) || (v0_5 >= 33)) {
                dw2.g("SSID length must be 1..32 bytes");
                return;
            } else {
                byte[] v0_2 = new byte[(v7_7.length + 3)];
                v0_2[0] = -17;
                v0_2[1] = 1;
                v0_2[2] = ((byte) v7_7.length);
                System.arraycopy(v7_7, 0, v0_2, 3, v7_7.length);
                p4.send(v0_2, ee.i("WIFI_MANAGE(prefer ", p5.a, ")"));
                return;
            }
        } else {
            if (p7 == 1) {
                String v6_6 = p4.getString(com.yunke.lib_common.R$string.prov_forget_confirm, new Object[] {p5.a}));
                v6_6.getClass();
                p4.confirm(v6_6, new l2(14, p4, p5));
                return;
            } else {
                return;
            }
        }
    }

    private static final kotlin.Unit showSavedActions$lambda$0$0(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p6, mw p7)
    {
        String v0_2 = p7.a.getBytes(kotlin.text.Charsets.UTF_8);
        v0_2.getClass();
        byte[] v1_4 = v0_2.length;
        if ((1 > v1_4) || (v1_4 >= 33)) {
            dw2.g("SSID length must be 1..32 bytes");
            return 0;
        } else {
            byte[] v1_3 = new byte[(v0_2.length + 3)];
            v1_3[0] = -17;
            v1_3[1] = 0;
            v1_3[2] = ((byte) v0_2.length);
            System.arraycopy(v0_2, 0, v1_3, 3, v0_2.length);
            p6.send(v1_3, ee.i("WIFI_MANAGE(forget ", p7.a, ")"));
            return kotlin.Unit.INSTANCE;
        }
    }

    private final void showWifiSheet()
    {
        String v0_0 = this.manager;
        if (v0_0 != null) {
            if (v0_0.l) {
                String v1_5 = com.yunke.aioutbound.databinding.DialogProvWifiListBinding.inflate(android.view.LayoutInflater.from(this.getContext()));
                v1_5.getClass();
                v1_5.rvWifiSheet.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
                v1_5.rvWifiSheet.setAdapter(this.wifiAdapter);
                com.google.android.material.bottomsheet.BottomSheetDialog v2_2 = this.wifiAdapter;
                int v3_3 = kotlin.collections.CollectionsKt.emptyList();
                v2_2.getClass();
                v3_3.getClass();
                dx v4_1 = v2_2.b;
                v4_1.clear();
                v4_1.addAll(((java.util.Collection) v3_3));
                v2_2.notifyDataSetChanged();
                v1_5.tvScanStatus.setVisibility(0);
                v1_5.tvScanStatus.setText(this.getString(com.yunke.lib_common.R$string.prov_scanning));
                v1_5.btnManual.setOnClickListener(new rm3(this, 13));
                com.google.android.material.bottomsheet.BottomSheetDialog v2_7 = new com.google.android.material.bottomsheet.BottomSheetDialog(this.getContext());
                v2_7.setContentView(v1_5.getRoot());
                v2_7.setOnDismissListener(new dx(this, 6));
                this.wifiSheet = v2_7;
                this.wifiSheetBinding = v1_5;
                v2_7.show();
                byte[] v6_2 = new byte[1];
                v6_2[0] = -23;
                v0_0.g("WIFI_SCAN", v6_2);
                return;
            } else {
                String v0_2 = this.getString(com.yunke.lib_common.R$string.prov_need_auth);
                v0_2.getClass();
                this.toast(v0_2);
                return;
            }
        } else {
            return;
        }
    }

    private static final void showWifiSheet$lambda$0(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        p1 = p0.wifiSheet;
        if (p1 != null) {
            p1.dismiss();
        }
        p0.showManualInputDialog();
        return;
    }

    private static final void showWifiSheet$lambda$1(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.content.DialogInterface p1)
    {
        p0.wifiSheet = 0;
        p0.wifiSheetBinding = 0;
        return;
    }

    private final String sipStateName(int p2)
    {
        int v2_1;
        if (p2 == 2) {
            v2_1 = com.yunke.lib_common.R$string.prov_sip_registering;
        } else {
            if (p2 == 3) {
                v2_1 = com.yunke.lib_common.R$string.prov_sip_registered;
            } else {
                if (p2 == 4) {
                    v2_1 = com.yunke.lib_common.R$string.prov_sip_failed;
                } else {
                    v2_1 = com.yunke.lib_common.R$string.prov_sip_disabled;
                }
            }
        }
        String v1_1 = this.getString(v2_1);
        v1_1.getClass();
        return v1_1;
    }

    public static synthetic void t(com.yunke.aioutbound.databinding.DialogProvIpcfgBinding p0, android.widget.RadioGroup p1, int p2)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showIpcfgSheet$lambda$1(p0, p1, p2);
        return;
    }

    private final void toast(String p2)
    {
        android.widget.Toast.makeText(this.getContext(), p2, 0).show();
        return;
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, mw p1)
    {
        return com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showSavedActions$lambda$0$0(p0, p1);
    }

    public static synthetic void v(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.setListener$lambda$8(p0, p1);
        return;
    }

    public static synthetic void w(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.setListener$lambda$3(p0, p1);
        return;
    }

    private static final kotlin.Unit wifiAdapter$lambda$0(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p1, uw p2)
    {
        p2.getClass();
        com.google.android.material.bottomsheet.BottomSheetDialog v0 = p1.wifiSheet;
        if (v0 != null) {
            v0.dismiss();
        }
        p1.promptWifiPassword(p2);
        return kotlin.Unit.INSTANCE;
    }

    private final String wifiStateName(int p2)
    {
        int v2_1;
        if (p2 == 0) {
            v2_1 = com.yunke.lib_common.R$string.prov_wifi_state_unconfigured;
        } else {
            if (p2 == 1) {
                v2_1 = com.yunke.lib_common.R$string.prov_wifi_state_configured;
            } else {
                if (p2 == 2) {
                    v2_1 = com.yunke.lib_common.R$string.prov_wifi_state_connecting;
                } else {
                    if (p2 == 3) {
                        v2_1 = com.yunke.lib_common.R$string.prov_wifi_state_connected;
                    } else {
                        v2_1 = com.yunke.lib_common.R$string.prov_wifi_state_failed;
                    }
                }
            }
        }
        String v1_1 = this.getString(v2_1);
        v1_1.getClass();
        return v1_1;
    }

    public static synthetic void x(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, mw p1, android.content.DialogInterface p2, int p3)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.showSavedActions$lambda$0(p0, p1, p2, p3);
        return;
    }

    public static synthetic CharSequence y(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, jw p1)
    {
        return com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.onDiagList$lambda$0(p0, p1);
    }

    public static synthetic void z(com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningDetailActivity.setListener$lambda$5(p0, p1);
        return;
    }

    public void initData()
    {
        java.util.Collection v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        kotlin.collections.ArrayDeque v1_10 = this.getApplicationContext();
        v1_10.getClass();
        java.util.Collection v0_1 = ww.E.n(v1_10);
        this.manager = v0_1;
        if (v0_1.n) {
            kotlin.collections.ArrayDeque v1_1 = this.getToolBarView();
            if (v1_1 != null) {
                String v2_1 = this.getString(com.yunke.lib_common.R$string.prov_assistant_detail);
                v2_1.getClass();
                v1_1.setTitleText(v2_1);
            }
            kotlin.collections.ArrayDeque v1_2 = v0_1.k;
            if (v1_2 != null) {
                this.renderDeviceInfo(v1_2);
            }
            kotlin.collections.ArrayDeque v1_4 = ((com.yunke.aioutbound.databinding.ActivityProvisioningDetailBinding) this.viewBinding());
            if (v1_4 != null) {
                kotlin.collections.ArrayDeque v1_5 = v1_4.tvDeviceName;
                if (v1_5 != null) {
                    v1_5.setText(v0_1.m);
                }
            }
            this.renderAuthState(v0_1.l);
            this.logLines.clear();
            try {
                this.logLines.addAll(((java.util.Collection) kotlin.collections.CollectionsKt.z(kotlin.collections.CollectionsKt.toList(v0_1.o))));
                this.renderLog();
                return;
            } catch (Throwable v3_1) {
                throw v3_1;
            }
        } else {
            java.util.Collection v0_8 = this.getString(com.yunke.lib_common.R$string.prov_disconnected);
            v0_8.getClass();
            this.toast(v0_8);
            this.finish();
            return;
        }
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onDestroy()
    {
        int v0_0 = this.wifiSheet;
        if (v0_0 != 0) {
            v0_0.dismiss();
        }
        this.wifiSheet = 0;
        this.wifiSheetBinding = 0;
        ww v1 = this.manager;
        if ((v1 != null) && (v1.b == this)) {
            v1.b = 0;
        }
        this.manager = 0;
        super.onDestroy();
        return;
    }

    public void onDeviceInfo(xs p1)
    {
        p1.getClass();
        this.renderDeviceInfo(p1);
        return;
    }

    public void onDiagList(java.util.List p8)
    {
        p8.getClass();
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityProvisioningDetailBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvDiag;
            if (!p8.isEmpty()) {
                v0_2.setText(kotlin.collections.CollectionsKt.o(((Iterable) p8), "\n", 0, 0, new pm3(this, 1), 30));
                return;
            } else {
                v0_2.setText(this.getString(com.yunke.lib_common.R$string.prov_diag_empty));
                return;
            }
        } else {
            return;
        }
    }

    public void onEvent(bs2 p10)
    {
        p10.getClass();
        String v0_6 = ((com.yunke.aioutbound.databinding.ActivityProvisioningDetailBinding) this.viewBinding());
        if (v0_6 != null) {
            String v3_6 = 1;
            if (!(p10 instanceof as2)) {
                if (!(p10 instanceof vr2)) {
                    if (!(p10 instanceof wr2)) {
                        if (!(p10 instanceof rr2)) {
                            if (!(p10 instanceof pr2)) {
                                if (!(p10 instanceof qr2)) {
                                    if (!(p10 instanceof mr2)) {
                                        if (!(p10 instanceof xr2)) {
                                            if ((p10 instanceof nr2)) {
                                                this.showCmdResult(((nr2) p10));
                                            }
                                        } else {
                                            this.showJoinResult(((xr2) p10));
                                            ww v9_21 = this.manager;
                                            if ((v9_21 != null) && (v9_21.l == 1)) {
                                                byte[] v10_13 = new byte[1];
                                                v10_13[0] = -18;
                                                v9_21.g("WIFI_SAVED", v10_13);
                                                return;
                                            }
                                        }
                                    } else {
                                        this.lastIpcfg = ((mr2) p10);
                                        v0_6.tvIpcfgVal.setText(this.ipModeName(((mr2) p10).a));
                                        return;
                                    }
                                } else {
                                    ww v9_23;
                                    String v0_10 = v0_6.tvCodecVal;
                                    boolean v1_13 = this.codecName(((qr2) p10).a);
                                    byte[] v10_17 = ((qr2) p10).b;
                                    if (v10_17 == 255) {
                                        v9_23 = "";
                                    } else {
                                        v9_23 = ee.i("（", this.codecName(v10_17), "）");
                                    }
                                    byte[] v10_20 = new StringBuilder();
                                    v10_20.append(v1_13);
                                    v10_20.append(v9_23);
                                    v0_10.setText(v10_20.toString());
                                    return;
                                }
                            } else {
                                ww v9_26 = ((pr2) p10).b;
                                if (v9_26.length() > 0) {
                                    byte[] v10_23 = v0_6.tvSipVal;
                                    String v0_11 = v10_23.getText();
                                    boolean v1_15 = new StringBuilder();
                                    v1_15.append(v0_11);
                                    v1_15.append("  ");
                                    v1_15.append(v9_26);
                                    v10_23.setText(v1_15.toString());
                                    return;
                                }
                            }
                        } else {
                            v0_6.tvSipVal.setText(this.sipStateName(((rr2) p10).a));
                            return;
                        }
                    } else {
                        boolean v1_16 = ((wr2) p10).i;
                        String v2_8 = ((wr2) p10).k;
                        String v3_7 = ((wr2) p10).j;
                        StringBuilder v5_0 = ((wr2) p10).l;
                        if (v5_0.length() > 0) {
                            v0_6.tvNetSsid.setText(v5_0);
                        }
                        v0_6.rowAp.setVisibility(0);
                        StringBuilder v5_2 = v0_6.tvApVal;
                        String v6_2 = ((wr2) p10).a;
                        int v7 = ((wr2) p10).b;
                        StringBuilder v8_1 = new StringBuilder();
                        v8_1.append(v6_2);
                        v8_1.append("  ch");
                        v8_1.append(v7);
                        v5_2.setText(v8_1.toString());
                        if ((v3_7 >= null) || (v2_8 >= null)) {
                            v0_6.rowSec.setVisibility(0);
                            StringBuilder v5_5 = v0_6.tvSecVal;
                            String v3_0 = this.authModeName(v3_7);
                            ww v9_1 = this.phyModeName(v2_8);
                            String v2_1 = new StringBuilder();
                            v2_1.append(v3_0);
                            v2_1.append(" · ");
                            v2_1.append(v9_1);
                            v5_5.setText(v2_1.toString());
                        }
                        v0_6.rowGw.setVisibility(0);
                        ww v9_4 = v0_6.tvGwVal;
                        String v2_2 = ((wr2) p10).f;
                        String v3_2 = ((wr2) p10).g;
                        StringBuilder v5_7 = new StringBuilder();
                        v5_7.append(v2_2);
                        v5_7.append(" / ");
                        v5_7.append(v3_2);
                        v9_4.setText(v5_7.toString());
                        v0_6.rowDns.setVisibility(0);
                        ww v9_6 = v0_6.tvDnsVal;
                        byte[] v10_1 = ((wr2) p10).h;
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_16, "0.0.0.0")) {
                            v10_1 = ec4.c(v10_1, " / ", v1_16);
                        }
                        v9_6.setText(v10_1);
                        return;
                    }
                } else {
                    this.wifiConnected = 1;
                    boolean v1_3 = v0_6.tvWifiVal;
                    ww v9_7 = this.wifiStateName(3);
                    String v2_4 = ((vr2) p10).a;
                    String v3_5 = new StringBuilder();
                    v3_5.append(v9_7);
                    v3_5.append("  ");
                    v3_5.append(v2_4);
                    v3_5.append("dBm");
                    v1_3.setText(v3_5.toString());
                    v0_6.ivWifiSignal.setVisibility(0);
                    ww v9_11 = v0_6.ivWifiSignal;
                    com.yunke.aioutbound.view.main.mine.provisioning.ProvisioningActivity.Companion.getClass();
                    v9_11.setImageLevel(nm3.a(v2_4));
                    v0_6.tvIpVal.setText("IP ".concat(((vr2) p10).b));
                    return;
                }
            } else {
                byte[] v10_6 = ((as2) p10).a;
                if (v10_6 != 3) {
                    v3_6 = 0;
                }
                this.wifiConnected = v3_6;
                v0_6.tvWifiVal.setText(this.wifiStateName(v10_6));
                if (!this.wifiConnected) {
                    v0_6.tvNetSsid.setText("-");
                    v0_6.ivWifiSignal.setVisibility(8);
                    v0_6.tvIpVal.setText("IP -");
                    v0_6.rowAp.setVisibility(8);
                    v0_6.rowSec.setVisibility(8);
                    v0_6.rowGw.setVisibility(8);
                    v0_6.rowDns.setVisibility(8);
                    return;
                }
            }
        }
        return;
    }

    public void onLog(String p2)
    {
        p2.getClass();
        this.logLines.addLast(p2);
        while (this.logLines.size() > 400) {
            this.logLines.removeFirst();
        }
        this.renderLog();
        return;
    }

    public void onResume()
    {
        super.onResume();
        String v0_0 = this.manager;
        if (v0_0 != null) {
            v0_0.b = this;
            if (v0_0.n) {
                String v1_4 = new byte[1];
                v1_4[0] = -26;
                v0_0.g("QUERY", v1_4);
                if (v0_0.l) {
                    byte[] v4_1 = new byte[1];
                    v4_1[0] = -18;
                    v0_0.g("WIFI_SAVED", v4_1);
                }
            } else {
                String v0_2 = this.getString(com.yunke.lib_common.R$string.prov_disconnected);
                v0_2.getClass();
                this.toast(v0_2);
                this.finish();
                return;
            }
        }
        return;
    }

    public void onSavedList(java.util.List p9)
    {
        p9.getClass();
        com.yunke.aioutbound.databinding.ActivityProvisioningDetailBinding v0_1 = ((com.yunke.aioutbound.databinding.ActivityProvisioningDetailBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.LinearLayout v2_0;
            v0_1.llSaved.removeAllViews();
            if (!p9.isEmpty()) {
                v2_0 = 8;
            } else {
                v2_0 = 0;
            }
            v0_1.tvSavedEmpty.setVisibility(v2_0);
            java.util.Iterator v9_1 = p9.iterator();
            while (v9_1.hasNext()) {
                dt1 v6_2;
                android.widget.LinearLayout v1_2 = ((mw) v9_1.next());
                android.widget.LinearLayout v2_3 = com.yunke.aioutbound.databinding.ItemProvSavedBinding.inflate(android.view.LayoutInflater.from(this.getContext()), v0_1.llSaved, 0);
                v2_3.getClass();
                v2_3.tvSsid.setText(v1_2.a);
                if (!v1_2.c) {
                    v6_2 = 8;
                } else {
                    v6_2 = 0;
                }
                dt1 v6_4;
                v2_3.tvBadgeCurrent.setVisibility(v6_2);
                if (!v1_2.b) {
                    v6_4 = 8;
                } else {
                    v6_4 = 0;
                }
                v2_3.tvBadgePreferred.setVisibility(v6_4);
                v2_3.getRoot().setOnClickListener(new dt1(5, this, v1_2));
                v0_1.llSaved.addView(v2_3.getRoot());
            }
        }
        return;
    }

    public void onScanResults(java.util.List p1)
    {
        p1.getClass();
        return;
    }

    public void onStateChanged(tw p2)
    {
        p2.getClass();
        if (!(p2 instanceof rw)) {
            if (!(p2 instanceof nw)) {
                if ((p2 instanceof qw)) {
                    String v2_2 = this.getString(com.yunke.lib_common.R$string.prov_state_failed, new Object[] {((qw) p2).a}));
                    v2_2.getClass();
                    this.toast(v2_2);
                }
                return;
            } else {
                this.renderAuthState(1);
                return;
            }
        } else {
            String v2_5 = this.getString(com.yunke.lib_common.R$string.prov_disconnected);
            v2_5.getClass();
            this.toast(v2_5);
            this.finish();
            return;
        }
    }

    public void onWifiList(java.util.List p4)
    {
        p4.getClass();
        int v0_0 = this.wifiAdapter;
        v0_0.getClass();
        int v1_2 = v0_0.b;
        v1_2.clear();
        v1_2.addAll(((java.util.Collection) p4));
        v0_0.notifyDataSetChanged();
        int v0_3 = this.wifiSheetBinding;
        if (v0_3 != 0) {
            int v0_1 = v0_3.tvScanStatus;
            if (v0_1 != 0) {
                int v1_1;
                if (!p4.isEmpty()) {
                    v1_1 = 8;
                } else {
                    v1_1 = 0;
                }
                v0_1.setVisibility(v1_1);
            }
        }
        if (p4.isEmpty()) {
            android.widget.TextView v4_2 = this.wifiSheetBinding;
            if (v4_2 != null) {
                android.widget.TextView v4_3 = v4_2.tvScanStatus;
                if (v4_3 != null) {
                    v4_3.setText(this.getString(com.yunke.lib_common.R$string.prov_no_wifi_found));
                }
            }
        }
        return;
    }

    public void setListener()
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityProvisioningDetailBinding) this.viewBinding());
        if (v0_1 != null) {
            v0_1.btnRefresh.setOnClickListener(new rm3(this, 0));
            v0_1.btnWifiScan.setOnClickListener(new rm3(this, 4));
            v0_1.btnWifiReconnect.setOnClickListener(new rm3(this, 5));
            v0_1.btnWifiDisconnect.setOnClickListener(new rm3(this, 6));
            v0_1.btnWifiClear.setOnClickListener(new rm3(this, 7));
            v0_1.btnRefreshSaved.setOnClickListener(new rm3(this, 8));
            v0_1.rowIpcfg.setOnClickListener(new rm3(this, 9));
            v0_1.rowLang.setOnClickListener(new rm3(this, 10));
            v0_1.rowCodec.setOnClickListener(new rm3(this, 11));
            v0_1.btnReadDiag.setOnClickListener(new rm3(this, 12));
            v0_1.btnCopyLog.setOnClickListener(new rm3(this, 1));
            v0_1.btnClearLog.setOnClickListener(new rm3(this, 2));
            v0_1.btnFactoryReset.setOnClickListener(new rm3(this, 3));
            return;
        } else {
            return;
        }
    }
}
