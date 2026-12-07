package com.yunke.helper.newScript.wechat;
public final class SyncTiktokSendPrivateMsgScriptKt {

    public static final Object startSyncTiktokSendPrivateMsgScript(String p4, com.yunke.repository.db.table.AggregateChatModel p5, com.yunke.repository.db.table.AppInstanceModel p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScriptKt$a v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScriptKt$a)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScriptKt$a(p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScriptKt$a) p7);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScriptKt$a) p7).b;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScriptKt$a) p7).b = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.ScriptResult v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.b;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            if (p5 != null) {
                com.yunke.helper.newScript.core.ScriptResult v7_3 = new com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScript(p4, p5, p6);
                v0_2.b = 1;
                v7_1 = v7_3.n(v0_2);
                if (v7_1 == v1_1) {
                    return v1_1;
                }
            } else {
                return "消息模型为空";
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        return ((com.yunke.helper.newScript.core.ScriptResult) v7_1).a();
    }

    public static synthetic Object startSyncTiktokSendPrivateMsgScript$default(String p0, com.yunke.repository.db.table.AggregateChatModel p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p2 = 0;
        }
        return com.yunke.helper.newScript.wechat.SyncTiktokSendPrivateMsgScriptKt.startSyncTiktokSendPrivateMsgScript(p0, p1, p2, p3);
    }
}
