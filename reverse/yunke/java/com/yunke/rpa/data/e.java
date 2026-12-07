package com.yunke.rpa.data;
public final class e {

    public e()
    {
        return;
    }

    public static Object a(long p3, String p5, kotlin.coroutines.jvm.internal.ContinuationImpl p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.MatchRuleDataRepository$getLastActionResult$2(p3, p5, 0), p6);
    }

    public static Object b(com.yunke.api.live.model.LivePlatform p8, long p9, java.util.Date p11, java.util.Date p12, kotlin.coroutines.jvm.internal.ContinuationImpl p13)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.MatchRuleDataRepository$queryAudienceCount$2(p8, p9, p11, p12, 0), p13);
    }

    public static Object c(com.yunke.rpa.model.db.MatchingRuleRecordEntity p3, kotlin.coroutines.jvm.internal.ContinuationImpl p4)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.MatchRuleDataRepository$saveMatchRecord$2(p3, 0), p4);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }
}
