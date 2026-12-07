package com.yunke.module_auxiliary.broadcast;
public final class CallBroadcastReceiver extends android.content.BroadcastReceiver {
    private final String ACTION_SHOW_WINDOW;
    private final String TAG;

    public CallBroadcastReceiver()
    {
        this.TAG = "CallingService:CallBroadcastReceiver";
        this.ACTION_SHOW_WINDOW = "com.yunke.auxiliary.showWindow";
        return;
    }

    public void onReceive(android.content.Context p8, android.content.Intent p9)
    {
        String v2 = 0;
        if (com.yunke.module_auxiliary.util.AppUtil.getPhoneType() != com.yunke.module_auxiliary.bean.PhoneBrandEnum.MOTOROLA) {
            boolean v1_9;
            String v0_4 = this.TAG;
            if (p9 == null) {
                v1_9 = 0;
            } else {
                v1_9 = p9.getAction();
            }
            String v4;
            if (p9 == null) {
                v4 = 0;
            } else {
                v4 = p9.getStringExtra("number");
            }
            StringBuilder v5_1 = new StringBuilder("电话广播  action =");
            v5_1.append(v1_9);
            v5_1.append("    phoneNumber=");
            v5_1.append(v4);
            com.yunke.module_auxiliary.util.LogUtil.w(v0_4, v5_1.toString());
            if (com.yunke.module_auxiliary.AuxiliaryUtil.isOpenAuxiliary()) {
                String v0_3;
                if (p9 == null) {
                    v0_3 = 0;
                } else {
                    v0_3 = p9.getAction();
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, "com.yunke.ACTION_OUTGOING_CALL")) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, "com.yunke.ACTION_INCOMING_CALL")) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, "com.yunke.ACTION_CALL_CONNECTED")) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, "com.yunke.ACTION_CALL_DISCONNECTED")) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, "com.yunke.ACTION_CALL_REJECT")) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_3, this.ACTION_SHOW_WINDOW)) {
                                        String v8_7 = this.TAG;
                                        if (p9 != null) {
                                            v2 = p9.getAction();
                                        }
                                        String v9_3 = new StringBuilder("action =");
                                        v9_3.append(v2);
                                        com.yunke.module_auxiliary.util.LogUtil.w(v8_7, v9_3.toString());
                                    } else {
                                        com.yunke.module_auxiliary.util.WindowManage.showAuxiliaryWindow(com.yunke.module_auxiliary.AuxiliaryUtil.getContext());
                                    }
                                } else {
                                    com.yunke.module_auxiliary.broadcast.BroadcastManage.INSTANCE.callDisconnected(1);
                                }
                            } else {
                                com.yunke.module_auxiliary.broadcast.BroadcastManage.INSTANCE.callDisconnected(0);
                            }
                        } else {
                            com.yunke.module_auxiliary.broadcast.BroadcastManage.INSTANCE.callConnected(p8, p9.getStringExtra("number"));
                        }
                    } else {
                        if (p9 != null) {
                            v2 = p9.getStringExtra("number");
                        }
                        com.yunke.module_auxiliary.broadcast.BroadcastManage.INSTANCE.incomingCall(v2);
                    }
                } else {
                    if (p9 != null) {
                        v2 = p9.getStringExtra("number");
                    }
                    com.yunke.module_auxiliary.broadcast.BroadcastManage.INSTANCE.outgoingCall(v2);
                }
                return;
            } else {
                return;
            }
        } else {
            String v8_13 = this.TAG;
            if (p9 != null) {
                v2 = p9.getAction();
            }
            String v9_9 = new StringBuilder("收到电话广播 moto手机不处理 action =");
            v9_9.append(v2);
            v9_9.append(" ");
            com.yunke.module_auxiliary.util.LogUtil.w(v8_13, v9_9.toString());
            return;
        }
    }
}
