package com.yunke.helper.newScript.dy;
public final class TiktokReplyCommentScriptKt {

    public static final Object startTiktokReplyCommentScript(java.util.List p12, String p13, int p14, int p15, int p16, boolean p17, kotlin.coroutines.Continuation p18)
    {
        com.yunke.helper.newScript.dy.TiktokReplyCommentScriptKt$a v1_1;
        if (!(p18 instanceof com.yunke.helper.newScript.dy.TiktokReplyCommentScriptKt$a)) {
            v1_1 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScriptKt$a(p18);
        } else {
            v1_1 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScriptKt$a) p18);
            Object v2_2 = ((com.yunke.helper.newScript.dy.TiktokReplyCommentScriptKt$a) p18).b;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.dy.TiktokReplyCommentScriptKt$a) p18).b = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.ScriptResult v0_1 = v1_1.a;
        Object v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v3_0 = v1_1.b;
        if (v3_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v5_1 = new com.yunke.helper.newScript.dy.TiktokReplyCommentScript(p12, p13, p14, p15, p16, p17);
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

    public static synthetic Object startTiktokReplyCommentScript$default(java.util.List p1, String p2, int p3, int p4, int p5, boolean p6, kotlin.coroutines.Continuation p7, int p8, Object p9)
    {
        if ((p8 & 2) != 0) {
            p2 = "";
        }
        if ((p8 & 4) != 0) {
            p3 = 0;
        }
        if ((p8 & 8) != 0) {
            p4 = 3;
        }
        if ((p8 & 16) != 0) {
            p5 = 20;
        }
        int v8_2;
        String v6_1;
        int v7_1;
        int v9_2;
        String v4_1;
        if ((p8 & 32) == 0) {
            v8_2 = p6;
            v9_2 = p7;
            v6_1 = p4;
            v7_1 = p5;
            v4_1 = p2;
        } else {
            v8_2 = 0;
            v6_1 = p4;
            v9_2 = p7;
            v4_1 = p2;
            v7_1 = p5;
        }
        return com.yunke.helper.newScript.dy.TiktokReplyCommentScriptKt.startTiktokReplyCommentScript(p1, v4_1, p3, v6_1, v7_1, v8_2, v9_2);
    }
}
