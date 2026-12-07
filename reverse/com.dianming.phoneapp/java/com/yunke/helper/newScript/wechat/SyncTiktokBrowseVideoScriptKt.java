package com.yunke.helper.newScript.wechat;
public final class SyncTiktokBrowseVideoScriptKt {

    public static final Object startSyncTiktokBrowseVideoScript(String p4, int p5, long p6, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScriptKt$a v0_2;
        if (!(p8 instanceof com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScriptKt$a)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScriptKt$a(p8);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScriptKt$a) p8);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScriptKt$a) p8).b;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScriptKt$a) p8).b = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.ScriptResult v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.b;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            com.yunke.helper.newScript.core.ScriptResult v8_3 = new com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript(p4, p5, p6);
            v0_2.b = 1;
            v8_1 = v8_3.n(v0_2);
            if (v8_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        return ((com.yunke.helper.newScript.core.ScriptResult) v8_1).a();
    }

    public static synthetic Object startSyncTiktokBrowseVideoScript$default(String p0, int p1, long p2, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p1 = 3;
        }
        if ((p5 & 4) != 0) {
            p2 = 10000;
        }
        return com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScriptKt.startSyncTiktokBrowseVideoScript(p0, p1, p2, p4);
    }
}
