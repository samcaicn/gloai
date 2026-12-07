package com.yunke.auxiliary.broadcast;
public final class CallBroadcastReceiver extends android.content.BroadcastReceiver {
    private final String TAG;

    public CallBroadcastReceiver()
    {
        this.TAG = "CallingService:CallBroadcastReceiver";
        return;
    }

    public void onReceive(android.content.Context p8, android.content.Intent p9)
    {
        if ((p8 != null) && (!com.yunke.auxiliary.AuxiliaryUtil.isInitialized())) {
            try {
                com.yunke.auxiliary.AuxiliaryUtil.init(p8);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (String v0_0) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_0));
            }
        }
        kotlin.Result$Companion v1;
        String v0_1 = 0;
        if (p9 == null) {
            v1 = 0;
        } else {
            v1 = p9.getAction();
        }
        String v3_0 = com.yunke.auxiliary.AuxiliaryUtil.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "getContext(...)");
        if ((!com.yunke.auxiliary.util.YunkeUtil.INSTANCE.getAICallSwitch(v3_0)) || (com.yunke.auxiliary.broadcast.BroadcastManage.INSTANCE.isHangupAction(v1))) {
            if (com.yunke.auxiliary.util.AppUtil.getPhoneType() != com.yunke.auxiliary.bean.PhoneBrandEnum.MOTOROLA) {
                String v4_1;
                int v2_5 = this.TAG;
                if (p9 == null) {
                    v4_1 = 0;
                } else {
                    v4_1 = p9.getStringExtra("number");
                }
                com.yunke.auxiliary.util.LogUtil.w(v2_5, new StringBuilder("电话广播  action =").append(v1).append("    phoneNumber=").append(v4_1).toString());
                if ((com.yunke.auxiliary.AuxiliaryUtil.isAIAuxiliaryActive()) || (com.yunke.auxiliary.broadcast.BroadcastManage.INSTANCE.isHangupAction(v1))) {
                    if (v1 == null) {
                        com.yunke.auxiliary.util.LogUtil.w(this.TAG, new StringBuilder("action =").append(v1).toString());
                    } else {
                        switch (v1.hashCode()) {
                            case -1603945321:
                                if (v1.equals("com.yunke.ACTION_OUTGOING_CALL")) {
                                    if (p9 != null) {
                                        v0_1 = p9.getStringExtra("number");
                                    }
                                    com.yunke.auxiliary.broadcast.BroadcastManage.INSTANCE.outgoingCall(v0_1);
                                }
                                break;
                            case -509331610:
                                if (v1.equals("com.yunke.ACTION_CALL_REJECT")) {
                                    com.yunke.auxiliary.broadcast.BroadcastManage.INSTANCE.callDisconnected(1);
                                }
                                break;
                            case 556872898:
                                if (v1.equals("com.yunke.ACTION_CALL_DISCONNECTED")) {
                                    com.yunke.auxiliary.broadcast.BroadcastManage.INSTANCE.callDisconnected(0);
                                }
                                break;
                            case 1725843906:
                                if (v1.equals("com.yunke.ACTION_CALL_CONNECTED")) {
                                    com.yunke.auxiliary.broadcast.BroadcastManage.INSTANCE.callConnected(p8, p9.getStringExtra("number"));
                                }
                                break;
                            case 1779096605:
                                if (v1.equals("com.yunke.ACTION_INCOMING_CALL")) {
                                    com.yunke.auxiliary.broadcast.BroadcastManage.INSTANCE.incomingCall();
                                }
                                break;
                            default:
                        }
                    }
                    return;
                } else {
                    com.yunke.auxiliary.util.LogUtil.w(this.TAG, new StringBuilder("isOpenAI=false and not hangup action, skip action=").append(v1).toString());
                    return;
                }
            } else {
                com.yunke.auxiliary.util.LogUtil.w(this.TAG, new StringBuilder("收到电话广播 moto手机不处理 action =").append(v1).append(" ").toString());
                return;
            }
        } else {
            com.yunke.auxiliary.util.LogUtil.w(this.TAG, new StringBuilder("电话广播 action=").append(v1).append(", AI外呼开启，不启用AI实时辅助").toString());
            return;
        }
    }
}
