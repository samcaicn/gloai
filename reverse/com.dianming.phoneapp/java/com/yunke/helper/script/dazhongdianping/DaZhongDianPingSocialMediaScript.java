package com.yunke.helper.script.dazhongdianping;
public final class DaZhongDianPingSocialMediaScript {
    public static final com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScript a;
    public static final int b;

    static DaZhongDianPingSocialMediaScript()
    {
        com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScript.a = new com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScript();
        return;
    }

    private DaZhongDianPingSocialMediaScript()
    {
        return;
    }

    public static synthetic Object b(com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.a(p1, p2, p3);
    }

    public final Object a(String p5, com.yunke.repository.db.table.AppInstanceModel p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScript$a v0_2;
        if (!(p7 instanceof com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScript$a)) {
            v0_2 = new com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScript$a(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScript$a) p7);
            Object v1_2 = ((com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScript$a) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScript$a) p7).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.ScriptResult v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            if (!android.text.TextUtils.isEmpty(p5)) {
                com.yunke.helper.newScript.core.ScriptResult v7_4 = new com.yunke.helper.script.dazhongdianping.a(p5, p6);
                v0_2.c = 1;
                v7_1 = v7_4.n(v0_2);
                if (v7_1 == v1_1) {
                    return v1_1;
                }
            } else {
                return "失败";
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
}
