package com.yunke.helper.newScript.wechat;
public final class WechatGroupInformationChangeScriptKt {

    public static final Object startWechatGroupInformationChangeScript(com.yunke.common.net.entity.TaskEntity p4, com.yunke.repository.db.table.AppInstanceModel p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScriptKt$a v0_2;
        if (!(p6 instanceof com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScriptKt$a)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScriptKt$a(p6);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScriptKt$a) p6);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScriptKt$a) p6).b;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScriptKt$a) p6).b = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.ScriptResult v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.b;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            com.yunke.helper.newScript.core.ScriptResult v6_3 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript(p4, p5);
            v0_2.b = 1;
            v6_1 = v6_3.n(v0_2);
            if (v6_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        return ((com.yunke.helper.newScript.core.ScriptResult) v6_1).a();
    }

    public static synthetic Object startWechatGroupInformationChangeScript$default(com.yunke.common.net.entity.TaskEntity p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p1 = 0;
        }
        return com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScriptKt.startWechatGroupInformationChangeScript(p0, p1, p2);
    }
}
