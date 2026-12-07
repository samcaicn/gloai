package com.yunke.helper.newScript.wechat;
public final class SyncXhsHomeBrowseScriptKt {

    public static final Object startSyncXhsHomeBrowseScript(int p4, long p5, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScriptKt$a v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScriptKt$a)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScriptKt$a(p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScriptKt$a) p7);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScriptKt$a) p7).b;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScriptKt$a) p7).b = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.ScriptResult v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.b;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.helper.newScript.core.ScriptResult v7_3 = new com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScript(p4, p5);
            v0_2.b = 1;
            v7_1 = v7_3.n(v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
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

    public static synthetic Object startSyncXhsHomeBrowseScript$default(int p1, long p2, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = 2;
        }
        if ((p5 & 2) != 0) {
            p2 = 4000;
        }
        return com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScriptKt.startSyncXhsHomeBrowseScript(p1, p2, p4);
    }
}
