package com.yunke.helper.newScript.wechat;
public final class SyncWechatPublishVideoAccountScriptKt {

    public static final Object startSyncWechatPublishVideoAccountScript(String p10, int p11, String p12, boolean p13, com.yunke.repository.db.table.AppInstanceModel p14, kotlin.coroutines.Continuation p15)
    {
        com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScriptKt$a v0_2;
        if (!(p15 instanceof com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScriptKt$a)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScriptKt$a(p15);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScriptKt$a) p15);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScriptKt$a) p15).b;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScriptKt$a) p15).b = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.ScriptResult v15_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.b;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript v4_1 = new com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScript(p10, p11, p12, p13, p14);
            v0_2.b = 1;
            v15_1 = v4_1.n(v0_2);
            if (v15_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v15_1);
            }
        }
        return ((com.yunke.helper.newScript.core.ScriptResult) v15_1).a();
    }

    public static synthetic Object startSyncWechatPublishVideoAccountScript$default(String p2, int p3, String p4, boolean p5, com.yunke.repository.db.table.AppInstanceModel p6, kotlin.coroutines.Continuation p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p2 = "";
        }
        if ((p8 & 2) != 0) {
            p3 = 1;
        }
        if ((p8 & 4) != 0) {
            p4 = "";
        }
        if ((p8 & 8) != 0) {
            p5 = 1;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        return com.yunke.helper.newScript.wechat.SyncWechatPublishVideoAccountScriptKt.startSyncWechatPublishVideoAccountScript(p2, p3, p4, p5, p6, p7);
    }
}
