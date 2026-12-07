package com.yunke.lib_call.dialer;
public final class DialerInCallService extends android.telecom.InCallService {
    public static volatile com.yunke.lib_call.dialer.DialerInCallService b;
    public static volatile boolean c;
    public final java.util.LinkedHashMap a;

    public DialerInCallService()
    {
        this.a = new java.util.LinkedHashMap();
        return;
    }

    public static String b(int p2)
    {
        switch (p2) {
            case 0:
                return "UNKNOWN";
            case 1:
                return "ERROR";
            case 2:
                return "LOCAL";
            case 3:
                return "REMOTE";
            case 4:
                return "CANCELED";
            case 5:
                return "MISSED";
            case 6:
                return "REJECTED";
            case 7:
                return "BUSY";
            case 8:
                return "RESTRICTED";
            case 9:
                return "OTHER";
            case 10:
                return "CONNECTION_MANAGER_NOT_SUPPORTED";
            case 11:
                return "ANSWERED_ELSEWHERE";
            case 12:
                return "CALL_PULLED";
            default:
                return qq0.f(p2, "CODE(", ")");
        }
    }

    public static String c(android.telecom.Call p3)
    {
        try {
            String v3_2 = p3.getDetails();
        } catch (String v3_4) {
            ec4.n("获取电话号码失败: ", v3_4.getMessage(), "DialerInCallService");
            return 0;
        }
        if (v3_2 != null) {
            String v3_3 = v3_2.getHandle();
            if (v3_3 != null) {
                return v3_3.getSchemeSpecificPart();
            }
        }
        return 0;
    }

    public static String d(int p2)
    {
        switch (p2) {
            case -1:
                return "NONE";
            case 0:
                return "NEW";
            case 1:
                return "DIALING";
            case 2:
                return "RINGING";
            case 3:
                return "HOLDING";
            case 4:
                return "ACTIVE";
            case 5:
            case 6:
            case 11:
            default:
                return qq0.f(p2, "UNKNOWN(", ")");
            case 7:
                return "DISCONNECTED";
            case 8:
                return "SELECT_PHONE_ACCOUNT";
            case 9:
                return "CONNECTING";
            case 10:
                return "DISCONNECTING";
            case 12:
                return "AUDIO_PROCESSING";
            case 13:
                return "SIMULATED_RINGING";
        }
    }

    public static void f(android.telecom.Call p7, String p8)
    {
        try {
            String v7_4;
            String v7_2 = p7.getDetails();
        } catch (String v7_8) {
            s12.v("读取 disconnectCause 异常[", p8, "]: ", v7_8.getMessage(), "DialerInCallService");
            return;
        }
        if (v7_2 == null) {
            v7_4 = 0;
        } else {
            v7_4 = v7_2.getDisconnectCause();
        }
        if (v7_4 != null) {
            int v2_0 = v7_4.getCode();
            String v3 = com.yunke.lib_call.dialer.DialerInCallService.b(v2_0);
            String v4 = v7_4.getReason();
            CharSequence v5 = v7_4.getLabel();
            String v7_1 = v7_4.getDescription();
            StringBuilder v6_1 = new StringBuilder("DisconnectCause[");
            v6_1.append(p8);
            v6_1.append("]: code=");
            v6_1.append(v2_0);
            v6_1.append("(");
            v6_1.append(v3);
            v6_1.append("), reason=");
            v6_1.append(v4);
            v6_1.append(", label=");
            v6_1.append(v5);
            v6_1.append(", desc=");
            v6_1.append(v7_1);
            com.yunke.lib_common.util.LogUtil.w("DialerInCallService", v6_1.toString());
            return;
        } else {
            String v7_6 = new StringBuilder("DisconnectCause[");
            v7_6.append(p8);
            v7_6.append("]: null");
            com.yunke.lib_common.util.LogUtil.w("DialerInCallService", v7_6.toString());
            return;
        }
    }

    public static String g(String p2)
    {
        if ((p2 != null) && (p2.length() != 0)) {
            if (p2.length() > 7) {
                return ec4.c(p2.substring(0, 3), "****", p2.substring((p2.length() - 4)));
            } else {
                return p2;
            }
        } else {
            return "null";
        }
    }

    public final void a(android.telecom.Call p4)
    {
        String v3_1 = jb3.f(this);
        if (v3_1 != null) {
            ec4.w("InCallService 自动选卡: ", v3_1.getId(), "DialerInCallService");
            try {
                p4.phoneAccountSelected(v3_1, 0);
                return;
            } catch (String v3_2) {
                ec4.n("phoneAccountSelected 异常: ", v3_2.getMessage(), "DialerInCallService");
                return;
            }
        } else {
            com.yunke.lib_common.util.LogUtil.e("DialerInCallService", "InCallService 自动选卡失败，挂断 Call 避免卡死");
            try {
                p4.disconnect();
                return;
            } catch (String v3_5) {
                ec4.n("选卡失败后挂断异常: ", v3_5.getMessage(), "DialerInCallService");
                return;
            }
        }
    }

    public final void e(int p5, int p6, String p7)
    {
        if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isTutuMode()) {
            if (p5 != 1) {
                if (p5 == 2) {
                    com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "★ 检测到来电响铃: ".concat(com.yunke.lib_call.dialer.DialerInCallService.g(p7)));
                    com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "→ 发送 incomingCall 广播");
                    hy.k(p7);
                    return;
                } else {
                    if (p5 == 4) {
                        com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "★★★ 检测到通话接通 ★★★: ".concat(com.yunke.lib_call.dialer.DialerInCallService.g(p7)));
                        com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "→ 发送 callConnected 广播 (source=DialerInCallService)");
                        hy.c(this, p7, "DialerInCallService");
                        return;
                    } else {
                        if (p5 == 7) {
                            com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "★ 检测到通话断开: ".concat(com.yunke.lib_call.dialer.DialerInCallService.g(p7)));
                            return;
                        } else {
                            if (p5 == 8) {
                                com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "★ 等待选卡: ".concat(com.yunke.lib_call.dialer.DialerInCallService.g(p7)));
                                return;
                            } else {
                                if (p5 != 9) {
                                    ec4.t(ax3.t("★ 未适配状态码 state=", p5, " (", com.yunke.lib_call.dialer.DialerInCallService.d(p5), "): "), com.yunke.lib_call.dialer.DialerInCallService.g(p7), "DialerInCallService");
                                    return;
                                }
                            }
                        }
                    }
                }
            }
            if ((p6 != 1) && (p6 != 9)) {
                com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "★ 检测到拨号中: ".concat(com.yunke.lib_call.dialer.DialerInCallService.g(p7)));
                com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "→ 发送 outgoingCall 广播");
                hy.n(p7);
            }
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.i("DialerInCallService", "图图智控模式，跳过状态分发: ".concat(com.yunke.lib_call.dialer.DialerInCallService.d(p5)));
            return;
        }
    }

    public final void h(int p3)
    {
        String v0_1;
        if (p3 == 1) {
            v0_1 = "EARPIECE";
        } else {
            if (p3 == 2) {
                v0_1 = "BLUETOOTH";
            } else {
                if (p3 == 4) {
                    v0_1 = "WIRED_HEADSET";
                } else {
                    if (p3 == 8) {
                        v0_1 = "SPEAKER";
                    } else {
                        v0_1 = qq0.f(p3, "UNKNOWN(", ")");
                    }
                }
            }
        }
        com.yunke.lib_common.util.LogUtil.i("DialerInCallService", "设置音频路由: ".concat(v0_1));
        this.setAudioRoute(p3);
        return;
    }

    public final boolean i()
    {
        try {
            String v1_2 = new android.content.Intent(this, com.yunke.lib_call.dialer.InCallActivity);
            v1_2.addFlags(268435456);
            v1_2.addFlags(536870912);
            this.startActivity(v1_2);
            com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "已启动 InCallActivity");
            return 1;
        } catch (int v3_2) {
            ec4.n("启动 InCallActivity 失败: ", v3_2.getMessage(), "DialerInCallService");
            return 0;
        }
    }

    public final void onCallAdded(android.telecom.Call p20)
    {
        String v0_0;
        p20.getClass();
        String v0_22 = p20.getDetails();
        if (v0_22 == null) {
            v0_0 = String.valueOf(p20.hashCode());
        } else {
            String v0_23 = v0_22.getHandle();
            if (v0_23 == null) {
            } else {
                v0_0 = v0_23.toString();
                if (v0_0 == null) {
                }
            }
        }
        String v3 = com.yunke.lib_call.dialer.DialerInCallService.c(p20);
        kotlin.Result$Companion v4_1 = p20.getState();
        rt1 v5_6 = android.os.Build$VERSION.SDK_INT;
        int v8_4 = "未知";
        if (v5_6 < 29) {
            String v13_0 = p20.getState();
            if (v13_0 == 1) {
                v8_4 = "去电";
            } else {
                if (v13_0 == 2) {
                    v8_4 = "来电";
                } else {
                    if (v13_0 == 9) {
                    }
                }
            }
        } else {
            String v13_2;
            String v13_1 = p20.getDetails();
            if (v13_1 == null) {
                v13_2 = 0;
            } else {
                v13_2 = Integer.valueOf(p2.b(v13_1));
            }
            if ((v13_2 == null) || (v13_2.intValue() != 0)) {
                if ((v13_2 != null) && (v13_2.intValue() == 1)) {
                }
            }
        }
        int v11_3;
        if (v4_1 != 2) {
            v11_3 = 0;
        } else {
            v11_3 = 1;
        }
        int v18;
        if (v11_3 == 0) {
            v18 = v8_4;
        } else {
            rt1 v5_4;
            if (p20.getState() == 2) {
                int v7_9;
                if (!tm2.d0()) {
                    v18 = v8_4;
                    v7_9 = 0;
                } else {
                    boolean v14_5 = r22.G;
                    if ((v14_5) && (!v14_5.k)) {
                        v18 = v8_4;
                        if (((System.currentTimeMillis() - v14_5.g) > 60000) || ((v14_5.h.length() <= 0) && ((v14_5.e != 3) || (v14_5.i.length() != 0)))) {
                        } else {
                            v7_9 = 1;
                        }
                    }
                }
                if (v7_9 != 0) {
                    com.yunke.lib_common.util.LogUtil.w("IncomingCallGapPolicy", "双向外呼回拨期待窗口内的来电，豁免间隙策略");
                }
                rt1 v5_1;
                if (v5_6 < 29) {
                    v5_1 = 0;
                } else {
                    rt1 v5_23 = p20.getDetails();
                    if ((v5_23 == null) || (p2.b(v5_23) != 1)) {
                    } else {
                        v5_1 = 1;
                    }
                }
                if ((!g2.M()) && ((!gs1.c()) && (!gs1.b()))) {
                    int v8_3 = 0;
                } else {
                    v8_3 = 1;
                }
                rt1 v5_2;
                boolean v12_3 = tm2.n(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType()).getAllowIncomingDuringTask();
                if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isTutuMode()) {
                    if (v7_9 == 0) {
                        if (v5_1 == null) {
                            if (v8_3 != 0) {
                                if (!v12_3) {
                                    v5_2 = rt1.b;
                                } else {
                                    v5_2 = rt1.c;
                                }
                            } else {
                                v5_2 = rt1.a;
                            }
                        } else {
                            v5_2 = rt1.a;
                        }
                    } else {
                        v5_2 = rt1.a;
                    }
                } else {
                    v5_2 = rt1.a;
                }
                rt1 v5_3 = v5_2.ordinal();
                if (v5_3 == null) {
                    v5_4 = ot1.a;
                } else {
                    if (v5_3 == 1) {
                        v5_4 = ot1.b;
                    } else {
                        if (v5_3 != 2) {
                            wq1.q();
                            return;
                        } else {
                            v5_4 = ot1.c;
                        }
                    }
                }
            } else {
                v5_4 = ot1.a;
                v18 = v8_4;
            }
            rt1 v5_5 = v5_4.ordinal();
            if (v5_5 != null) {
                if (v5_5 == 1) {
                    com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "========== 间隙来电策略拒接 ========== ".concat(com.yunke.lib_call.dialer.DialerInCallService.g(v3)));
                    try {
                        p20.reject(0, 0);
                        String v0_6 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    } catch (String v0_7) {
                        v0_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_7));
                    }
                    if (!kotlin.Result.isSuccess-impl(v0_6)) {
                        com.yunke.lib_common.util.LogUtil.e("DialerInCallService", "间隙来电 Call.reject 失败，降级 telecom/企业挂断");
                        try {
                            hy.o(this, "gap_disallow_call_reject_failed");
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (String v0_13) {
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_13));
                        }
                    }
                    if ((v3 != null) && (v3.length() != 0)) {
                        hy.l = v3;
                        com.yunke.lib_common.util.LogUtil.w("BroadcastManage", "markIncomingInterferenceDuringGap phone=".concat(v3));
                    }
                    ec4.w("onRejected callId=", qt1.a(p20), "IncomingCallGapPolicy");
                    return;
                } else {
                    if (v5_5 != 2) {
                        wq1.q();
                        return;
                    } else {
                        com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "========== 间隙来电策略允许接听，暂停任务倒计时 ========== ".concat(com.yunke.lib_call.dialer.DialerInCallService.g(v3)));
                        g2.U("incoming_during_gap");
                        gs1.d();
                        qt1.b(p20);
                    }
                }
            }
        }
        void v19_1 = super.onCallAdded(p20);
        com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "========== 新通话 ==========");
        com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "电话号码: ".concat(com.yunke.lib_call.dialer.DialerInCallService.g(v3)));
        com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "通话方向: ".concat(v18));
        com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "初始状态: ".concat(com.yunke.lib_call.dialer.DialerInCallService.d(v4_1)));
        this.a.put(v0_0, Integer.valueOf(v4_1));
        com.yunke.lib_call.dialer.InCallActivity.Q = p20;
        if ((v11_3 != 0) || (!j70.n())) {
            this.i();
        } else {
            com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "后台运行，去电不拉起 InCallActivity ".concat(com.yunke.lib_call.dialer.DialerInCallService.g(v3)));
        }
        p20.registerCallback(new i51(this, v0_0, v3));
        this.e(v4_1, -1, v3);
        if (v4_1 == 8) {
            com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "★ 初始状态即 SELECT_PHONE_ACCOUNT，立即触发自动选卡兜底");
            v19_1.a(p20);
        }
        return;
    }

    public final void onCallAudioStateChanged(android.telecom.CallAudioState p4)
    {
        String v0_2;
        super.onCallAudioStateChanged(p4);
        android.telecom.Call v3_0 = 0;
        if (p4 == null) {
            v0_2 = 0;
        } else {
            v0_2 = Integer.valueOf(p4.getRoute());
        }
        if (p4 != null) {
            v3_0 = Boolean.valueOf(p4.isMuted());
        }
        StringBuilder v1_1 = new StringBuilder("音频状态变化: route=");
        v1_1.append(v0_2);
        v1_1.append(", muted=");
        v1_1.append(v3_0);
        com.yunke.lib_common.util.LogUtil.i("DialerInCallService", v1_1.toString());
        com.yunke.lib_call.dialer.InCallActivity.R = p4;
        return;
    }

    public final void onCallRemoved(android.telecom.Call p6)
    {
        bt1 v0_1;
        p6.getClass();
        super.onCallRemoved(p6);
        bt1 v0_2 = p6.getDetails();
        if (v0_2 == null) {
            v0_1 = String.valueOf(p6.hashCode());
        } else {
            bt1 v0_8 = v0_2.getHandle();
            if (v0_8 == null) {
            } else {
                v0_1 = v0_8.toString();
                if (v0_1 == null) {
                }
            }
        }
        String v1 = com.yunke.lib_call.dialer.DialerInCallService.c(p6);
        com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "========== 通话移除 ==========");
        com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "电话号码: ".concat(com.yunke.lib_call.dialer.DialerInCallService.g(v1)));
        com.yunke.lib_call.dialer.DialerInCallService.f(p6, "onCallRemoved");
        this.a.remove(v0_1);
        if (this.getCalls().isEmpty()) {
            com.yunke.lib_call.dialer.InCallActivity.Q = 0;
            android.os.Handler v5_4 = com.yunke.lib_call.dialer.InCallActivity.S;
            if (v5_4 != null) {
                android.os.Handler v5_6 = ((com.yunke.lib_call.dialer.InCallActivity) v5_4.get());
                if (v5_6 != null) {
                    v5_6.runOnUiThread(new bt1(v5_6, 1));
                }
            }
        }
        if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isTutuMode()) {
            android.os.Handler v5_9 = new android.os.Handler;
            v5_9(android.os.Looper.getMainLooper());
            v5_9.postDelayed(new h51(v1, 1), 500);
            return;
        } else {
            android.os.Handler v5_10 = new android.os.Handler;
            v5_10(android.os.Looper.getMainLooper());
            v5_10.postDelayed(new h51(v1, 0), 500);
            return;
        }
    }

    public final void onCreate()
    {
        super.onCreate();
        com.yunke.lib_call.dialer.DialerInCallService.b = this;
        com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "========== InCallService 创建 ==========");
        com.yunke.lib_call.dialer.DialerInCallService.c = 1;
        return;
    }

    public final void onDestroy()
    {
        super.onDestroy();
        com.yunke.lib_call.dialer.DialerInCallService.b = 0;
        com.yunke.lib_common.util.LogUtil.w("DialerInCallService", "========== InCallService 销毁 ==========");
        com.yunke.lib_call.dialer.DialerInCallService.c = 0;
        this.a.clear();
        return;
    }
}
