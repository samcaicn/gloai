package com.yunke.helper.script.tiktok;
public final class TokerTiktokNodes$SEARCH_PAGE$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    TokerTiktokNodes$SEARCH_PAGE$1()
    {
        this.a = "搜索页面";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.tiktok.TokerTiktokNodes$SEARCH_PAGE$1$b)) {
            v0_2 = new com.yunke.helper.script.tiktok.TokerTiktokNodes$SEARCH_PAGE$1$b(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.tiktok.TokerTiktokNodes$SEARCH_PAGE$1$b) p8);
            Object v1_2 = ((com.yunke.helper.script.tiktok.TokerTiktokNodes$SEARCH_PAGE$1$b) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokNodes$SEARCH_PAGE$1$b) p8).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.tiktok.TokerTiktokNodes$SEARCH_PAGE$1 v2_1;
        Object v8_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.tiktok.TokerTiktokNodes$SEARCH_PAGE$1 v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            com.yunke.helper.script.util.TikTokStartUtil.d(com.yunke.helper.script.util.TikTokStartUtil.a, 0, 1, 0);
            v0_2.a = this;
            v0_2.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                v2_1 = this;
                v0_2.a = 0;
                v0_2.d = 2;
                Object v8_4 = v2_1.b(v0_2);
                if (v8_4 != v1_1) {
                    return v8_4;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.tiktok.TokerTiktokNodes$SEARCH_PAGE$1) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                    return v8_1;
                }
            }
        }
        return v1_1;
    }

    public Object b(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.tiktok.TokerTiktokNodes$SEARCH_PAGE$1$a)) {
            v0_2 = new com.yunke.helper.script.tiktok.TokerTiktokNodes$SEARCH_PAGE$1$a(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.tiktok.TokerTiktokNodes$SEARCH_PAGE$1$a) p7);
            Object v1_2 = ((com.yunke.helper.script.tiktok.TokerTiktokNodes$SEARCH_PAGE$1$a) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokNodes$SEARCH_PAGE$1$a) p7).c = (v1_2 - -2147483648);
            }
        }
        Boolean v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        int v3_0 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            Boolean v7_4 = com.yunke.rpa.api.By.a.q("EditText").r(1);
            v0_2.c = 1;
            v7_1 = v7_4.l0(1000, v0_2);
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
        if (((com.yunke.rpa.uni.UiObject) v7_1) == null) {
            v3_0 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.script.tiktok.TokerTiktokNodes.a.c();
    }

    public String getName()
    {
        return this.a;
    }
}
