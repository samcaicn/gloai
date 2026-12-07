package com.yunke.auxiliary.broadcast;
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
    public static final com.yunke.auxiliary.broadcast.BroadcastManage INSTANCE;
    private static final String TAG;
    private static boolean isOnThePhone;

    static BroadcastManage()
    {
        com.yunke.auxiliary.broadcast.BroadcastManage.INSTANCE = new com.yunke.auxiliary.broadcast.BroadcastManage();
        com.yunke.auxiliary.broadcast.BroadcastManage.TAG = "BroadcastManage";
        return;
    }

    private BroadcastManage()
    {
        return;
    }

    private final void startCallingService(String p5, String p6)
    {
        android.content.Intent v0_0 = com.yunke.auxiliary.broadcast.BroadcastManage.TAG;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "TAG");
        com.yunke.auxiliary.util.LogUtil.w(v0_0, new StringBuilder("startCallingService mAction:").append(p5).toString());
        try {
            android.content.Context v2_0 = com.yunke.auxiliary.AuxiliaryUtil.getContextNullable();
        } catch (Class v5_4) {
            String v6_1 = com.yunke.auxiliary.broadcast.BroadcastManage.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "TAG");
            com.yunke.auxiliary.util.LogUtil.w(v6_1, new StringBuilder("startCallingService failed: ").append(v5_4.getMessage()).toString());
            return;
        }
        if (v2_0 != null) {
            android.content.Intent v0_2 = new android.content.Intent();
            v0_2.setAction(p5);
            v0_2.putExtra("intent_number", p6);
            v0_2.setClass(v2_0, com.yunke.auxiliary.service.CallingService);
            v2_0.startForegroundService(v0_2);
            return;
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "TAG");
            com.yunke.auxiliary.util.LogUtil.w(v0_0, "startCallingService skipped: AuxiliaryUtil not initialized");
            return;
        }
    }

    public final void callConnected(android.content.Context p1, String p2)
    {
        com.yunke.auxiliary.broadcast.BroadcastManage.isOnThePhone = 1;
        this.startCallingService("action_call_connected", p2);
        return;
    }

    public final void callDisconnected(boolean p6)
    {
        String v0 = com.yunke.auxiliary.broadcast.BroadcastManage.TAG;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "TAG");
        com.yunke.auxiliary.util.LogUtil.w(v0, new StringBuilder("广播挂断 isOnThePhone=").append(com.yunke.auxiliary.broadcast.BroadcastManage.isOnThePhone).append(" ").toString());
        com.yunke.auxiliary.broadcast.BroadcastManage.isOnThePhone = 0;
        if (p6 == null) {
            this.startCallingService("action_call_disconnected", "");
        } else {
            this.startCallingService("action_call_reject", "");
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "TAG");
        com.yunke.auxiliary.util.LogUtil.w(v0, "广播挂断完成，状态已重置");
        return;
    }

    public final void incomingCall()
    {
        if (!com.yunke.auxiliary.broadcast.BroadcastManage.isOnThePhone) {
            this.startCallingService("action_incoming_call", "");
            return;
        } else {
            String v0_2 = com.yunke.auxiliary.broadcast.BroadcastManage.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "TAG");
            com.yunke.auxiliary.util.LogUtil.w(v0_2, "正在通话，不处理来电 ");
            return;
        }
    }

    public final boolean isHangupAction(String p2)
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p2, "com.yunke.ACTION_CALL_DISCONNECTED")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p2, "com.yunke.ACTION_CALL_REJECT"))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isOnThePhone()
    {
        return com.yunke.auxiliary.broadcast.BroadcastManage.isOnThePhone;
    }

    public final void outgoingCall(String p2)
    {
        if (!com.yunke.auxiliary.broadcast.BroadcastManage.isOnThePhone) {
            this.startCallingService("action_outgoing_call", p2);
            return;
        } else {
            String v2_1 = com.yunke.auxiliary.broadcast.BroadcastManage.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "TAG");
            com.yunke.auxiliary.util.LogUtil.w(v2_1, "正在通话，不处理来电 ");
            return;
        }
    }
}
