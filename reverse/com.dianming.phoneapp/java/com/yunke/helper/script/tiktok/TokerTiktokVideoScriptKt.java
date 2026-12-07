package com.yunke.helper.script.tiktok;
public final class TokerTiktokVideoScriptKt {

    public static final Object startTokerTiktokVideoScript(com.yunke.repository.model.TiktokTaskConfigModel p10, String p11, boolean p12, boolean p13, com.yunke.repository.db.table.AppInstanceModel p14, kotlin.coroutines.Continuation p15)
    {
        com.yunke.helper.script.tiktok.TokerTiktokVideoScriptKt$a v0_2;
        if (!(p15 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScriptKt$a)) {
            v0_2 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScriptKt$a(p15);
        } else {
            v0_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptKt$a) p15);
            Object v1_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptKt$a) p15).b;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScriptKt$a) p15).b = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.ScriptResult v15_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.b;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            com.yunke.helper.script.tiktok.TokerTiktokVideoScript v4_1 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript(p10, p11, p12, p13, p14);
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

    public static synthetic Object startTokerTiktokVideoScript$default(com.yunke.repository.model.TiktokTaskConfigModel p1, String p2, boolean p3, boolean p4, com.yunke.repository.db.table.AppInstanceModel p5, kotlin.coroutines.Continuation p6, int p7, Object p8)
    {
        if ((p7 & 2) != 0) {
            p2 = "";
        }
        if ((p7 & 4) != 0) {
            p3 = 0;
        }
        if ((p7 & 8) != 0) {
            p4 = 0;
        }
        if ((p7 & 16) != 0) {
            p5 = 0;
        }
        return com.yunke.helper.script.tiktok.TokerTiktokVideoScriptKt.startTokerTiktokVideoScript(p1, p2, p3, p4, p5, p6);
    }
}
