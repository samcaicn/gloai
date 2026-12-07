package com.yunke.module_auxiliary.broadcast;
public final class BroadcastManage {
    public static final String ACTION_CALL_STATE_CHANGED = "com.yunke.CALL_STATE_CHANGED";
    public static final String BROADCAST_YUNKE_CALL_CONNECTED = "com.yunke.ACTION_CALL_CONNECTED";
    public static final String BROADCAST_YUNKE_CALL_DISCONNECTED = "com.yunke.ACTION_CALL_DISCONNECTED";
    public static final String BROADCAST_YUNKE_CALL_RECORD = "com.yunke.ACTION_CALL_RECORD";
    public static final String BROADCAST_YUNKE_CALL_REJECT = "com.yunke.ACTION_CALL_REJECT";
    public static final String BROADCAST_YUNKE_INCOMING_CALL = "com.yunke.ACTION_INCOMING_CALL";
    public static final String BROADCAST_YUNKE_OUTGOING_CALL = "com.yunke.ACTION_OUTGOING_CALL";
    public static final String EXTRA_CALL_STATE = "call_state";
    public static final String EXTRA_PHONE_NUMBER = "phone_number";
    public static final com.yunke.module_auxiliary.broadcast.BroadcastManage INSTANCE;
    private static final String TAG;
    private static boolean isOnThePhone;

    public static BroadcastManage()
    {
        com.yunke.module_auxiliary.broadcast.BroadcastManage.INSTANCE = new com.yunke.module_auxiliary.broadcast.BroadcastManage();
        com.yunke.module_auxiliary.broadcast.BroadcastManage.TAG = "BroadcastManage";
        return;
    }

    private BroadcastManage()
    {
        return;
    }

    private final void startCallingService(String p5, String p6)
    {
        android.content.Context v0_0 = com.yunke.module_auxiliary.broadcast.BroadcastManage.TAG;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "TAG");
        android.content.Intent v1_4 = com.yunke.module_auxiliary.AuxiliaryUtil.isOpenAI();
        StringBuilder v2_1 = new StringBuilder("是否开启AI实时辅助  isOpenAI=");
        v2_1.append(v1_4);
        com.yunke.module_auxiliary.util.LogUtil.w(v0_0, v2_1.toString());
        android.content.Context v0_1 = com.yunke.module_auxiliary.AuxiliaryUtil.getContext();
        android.content.Intent v1_3 = new android.content.Intent();
        v1_3.setAction(p5);
        v1_3.putExtra("intent_number", p6);
        v1_3.setClass(v0_1, com.yunke.module_auxiliary.service.CallingService);
        v0_1.startForegroundService(v1_3);
        return;
    }

    public final void callConnected(android.content.Context p1, String p2)
    {
        com.yunke.module_auxiliary.broadcast.BroadcastManage.isOnThePhone = 1;
        this.startCallingService("action_call_connected", p2);
        return;
    }

    public final void callDisconnected(boolean p6)
    {
        String v0 = com.yunke.module_auxiliary.broadcast.BroadcastManage.TAG;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "TAG");
        StringBuilder v3_1 = new StringBuilder("广播挂断 isOnThePhone=");
        v3_1.append(com.yunke.module_auxiliary.broadcast.BroadcastManage.isOnThePhone);
        v3_1.append(" ");
        com.yunke.module_auxiliary.util.LogUtil.w(v0, v3_1.toString());
        com.yunke.module_auxiliary.broadcast.BroadcastManage.isOnThePhone = 0;
        if (p6 == null) {
            this.startCallingService("action_call_disconnected", "");
        } else {
            this.startCallingService("action_call_reject", "");
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "TAG");
        com.yunke.module_auxiliary.util.LogUtil.w(v0, "广播挂断完成，状态已重置");
        return;
    }

    public final void incomingCall(String p2)
    {
        if (!com.yunke.module_auxiliary.broadcast.BroadcastManage.isOnThePhone) {
            this.startCallingService("action_incoming_call", p2);
            return;
        } else {
            String v2_1 = com.yunke.module_auxiliary.broadcast.BroadcastManage.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "TAG");
            com.yunke.module_auxiliary.util.LogUtil.w(v2_1, "正在通话，不处理来电 ");
            return;
        }
    }

    public final void outgoingCall(String p2)
    {
        if (!com.yunke.module_auxiliary.broadcast.BroadcastManage.isOnThePhone) {
            this.startCallingService("action_outgoing_call", p2);
            return;
        } else {
            String v2_1 = com.yunke.module_auxiliary.broadcast.BroadcastManage.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "TAG");
            com.yunke.module_auxiliary.util.LogUtil.w(v2_1, "正在通话，不处理来电 ");
            return;
        }
    }
}
