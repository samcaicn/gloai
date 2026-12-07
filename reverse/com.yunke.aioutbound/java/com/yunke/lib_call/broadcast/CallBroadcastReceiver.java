package com.yunke.lib_call.broadcast;
public final class CallBroadcastReceiver extends android.content.BroadcastReceiver {

    public CallBroadcastReceiver()
    {
        return;
    }

    public final void onReceive(android.content.Context p9, android.content.Intent p10)
    {
        String v0_1;
        String v8_0 = 0;
        if (p10 == null) {
            v0_1 = 0;
        } else {
            v0_1 = p10.getStringExtra("source");
        }
        String v0_3 = kotlin.jvm.internal.Intrinsics.areEqual("sip", v0_1);
        if ((v0_3 != null) || (!com.yunke.lib_call.dialer.DialerInCallService.c)) {
            if ((v0_3 == null) || ((com.yunke.lib_http.account.AccountManage.INSTANCE.isNormalAppMode()) || (tm2.g0()))) {
                if ((v0_3 != null) || ((com.yunke.lib_common.util.AppUtil.getPhoneType() != com.yunke.lib_common.bean.PhoneBrandEnum.MOTOROLA) && ((com.yunke.lib_common.util.AppUtil.getPhoneType() != com.yunke.lib_common.bean.PhoneBrandEnum.MEIZU) && (com.yunke.lib_common.util.AppUtil.getPhoneType() != com.yunke.lib_common.bean.PhoneBrandEnum.LENOVO)))) {
                    boolean v2_7;
                    if (p10 == null) {
                        v2_7 = 0;
                    } else {
                        v2_7 = p10.getAction();
                    }
                    String v4_0;
                    if (p10 == null) {
                        v4_0 = 0;
                    } else {
                        v4_0 = p10.getStringExtra("number");
                    }
                    ec4.v(qq0.m("电话广播  action =", v2_7, "    phoneNumber=", v4_0, "  isSipCall="), v0_3, "CallBroadcastReceiver");
                    if (v0_3 != null) {
                        boolean v5_1;
                        if (p10 == null) {
                            v5_1 = 0;
                        } else {
                            v5_1 = p10.getAction();
                        }
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_1, "com.yunke.ACTION_OUTGOING_CALL")) {
                            boolean v5_3;
                            if (p10 == null) {
                                v5_3 = 0;
                            } else {
                                v5_3 = p10.getAction();
                            }
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_3, "com.yunke.ACTION_INCOMING_CALL")) {
                                boolean v5_5;
                                if (p10 == null) {
                                    v5_5 = 0;
                                } else {
                                    v5_5 = p10.getAction();
                                }
                                if (v5_5) {
                                    switch (v5_5.hashCode()) {
                                        case -1603945321:
                                            if (v5_5.equals("com.yunke.ACTION_OUTGOING_CALL")) {
                                                if (v0_3 != null) {
                                                    ec4.w("★ SIP去电广播: ", p10.getStringExtra("number"), "CallBroadcastReceiver");
                                                }
                                                if (p10 != null) {
                                                    v8_0 = p10.getStringExtra("number");
                                                }
                                                hy.n(v8_0);
                                                return;
                                            }
                                        case 556872898:
                                            if (v5_5.equals("com.yunke.ACTION_CALL_DISCONNECTED")) {
                                                if (v0_3 != null) {
                                                    ec4.w("★ SIP挂断广播: ", p10.getStringExtra("number"), "CallBroadcastReceiver");
                                                }
                                                hy.d(p10.getStringExtra("number"));
                                                return;
                                            }
                                        case 1725843906:
                                            if (v5_5.equals("com.yunke.ACTION_CALL_CONNECTED")) {
                                                if (v0_3 != null) {
                                                    ec4.w("★ SIP接通广播: ", p10.getStringExtra("number"), "CallBroadcastReceiver");
                                                }
                                                hy.b(p9, p10.getStringExtra("number"));
                                                return;
                                            }
                                        case 1779096605:
                                            if (v5_5.equals("com.yunke.ACTION_INCOMING_CALL")) {
                                                if (v0_3 != null) {
                                                    ec4.w("★ SIP来电广播: ", p10.getStringExtra("number"), "CallBroadcastReceiver");
                                                }
                                                if (p10 != null) {
                                                    v8_0 = p10.getStringExtra("number");
                                                }
                                                hy.k(v8_0);
                                                return;
                                            }
                                        default:
                                    }
                                }
                                if (p10 != null) {
                                    v8_0 = p10.getAction();
                                }
                                ec4.w("action =", v8_0, "CallBroadcastReceiver");
                                return;
                            }
                        }
                        hy.t();
                    }
                } else {
                    if (p10 != null) {
                        v8_0 = p10.getAction();
                    }
                    ec4.o("收到电话广播 moto手机不处理 action =", v8_0, " ", "CallBroadcastReceiver");
                    return;
                }
            } else {
                if (p10 != null) {
                    v8_0 = p10.getAction();
                }
                ec4.w("收到SIP广播，但当前非普通APP/SIP模式，跳过处理 action=", v8_0, "CallBroadcastReceiver");
                return;
            }
        } else {
            if (p10 != null) {
                v8_0 = p10.getAction();
            }
            ec4.w("DialerInCallService 已绑定，跳过企业广播 action=", v8_0, "CallBroadcastReceiver");
            return;
        }
    }
}
