package com.yunke.helper.newScript.wechat;
public final class SyncTiktokSendScriptKt {

    public static final Object startSyncTiktokSendScript(String p12, int p13, String p14, com.yunke.repository.db.table.AppInstanceModel p15, boolean p16, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p17, kotlin.coroutines.Continuation p18)
    {
        com.yunke.helper.newScript.wechat.SyncTiktokSendScriptKt$a v1_1;
        if (!(p18 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScriptKt$a)) {
            v1_1 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScriptKt$a(p18);
        } else {
            v1_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScriptKt$a) p18);
            Object v2_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScriptKt$a) p18).b;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScriptKt$a) p18).b = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.ScriptResult v0_1 = v1_1.a;
        Object v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v3_0 = v1_1.b;
        if (v3_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            com.yunke.helper.newScript.wechat.SyncTiktokSendScript v5_1 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript(p12, p13, p14, p15, p16, p17);
            v1_1.b = 1;
            v0_1 = v5_1.n(v1_1);
            if (v0_1 == v2_1) {
                return v2_1;
            }
        } else {
            if (v3_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v0_1);
            }
        }
        return ((com.yunke.helper.newScript.core.ScriptResult) v0_1).a();
    }

    public static synthetic Object startSyncTiktokSendScript$default(String p7, int p8, String p9, com.yunke.repository.db.table.AppInstanceModel p10, boolean p11, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p12, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if ((p14 & 4) != 0) {
            p9 = "";
        }
        com.yunke.repository.db.table.AppInstanceModel v3;
        if ((p14 & 8) == 0) {
            v3 = p10;
        } else {
            v3 = 0;
        }
        if ((p14 & 16) != 0) {
            p11 = 0;
        }
        com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback v5;
        if ((p14 & 32) == 0) {
            v5 = p12;
        } else {
            v5 = 0;
        }
        return com.yunke.helper.newScript.wechat.SyncTiktokSendScriptKt.startSyncTiktokSendScript(p7, p8, p9, v3, p11, v5, p13);
    }
}
