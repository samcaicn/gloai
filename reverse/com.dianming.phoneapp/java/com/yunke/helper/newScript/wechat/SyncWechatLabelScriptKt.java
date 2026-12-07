package com.yunke.helper.newScript.wechat;
public final class SyncWechatLabelScriptKt {

    public static final Object startSyncWechatLabelScript(com.yunke.common.net.entity.TaskEntity p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.newScript.wechat.SyncWechatLabelScriptKt$a v0_2;
        if (!(p5 instanceof com.yunke.helper.newScript.wechat.SyncWechatLabelScriptKt$a)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncWechatLabelScriptKt$a(p5);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncWechatLabelScriptKt$a) p5);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncWechatLabelScriptKt$a) p5).b;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatLabelScriptKt$a) p5).b = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.ScriptResult v5_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.b;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            com.yunke.helper.newScript.core.ScriptResult v5_3 = new com.yunke.helper.newScript.wechat.SyncWechatLabelScript(p4);
            v0_2.b = 1;
            v5_1 = v5_3.n(v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        return ((com.yunke.helper.newScript.core.ScriptResult) v5_1).a();
    }
}
