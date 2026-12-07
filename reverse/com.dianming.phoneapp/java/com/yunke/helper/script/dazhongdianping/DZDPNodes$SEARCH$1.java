package com.yunke.helper.script.dazhongdianping;
public final class DZDPNodes$SEARCH$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    DZDPNodes$SEARCH$1()
    {
        this.a = "大众点评搜索页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.dazhongdianping.DZDPNodes$SEARCH$1$a)) {
            v0_2 = new com.yunke.helper.script.dazhongdianping.DZDPNodes$SEARCH$1$a(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.dazhongdianping.DZDPNodes$SEARCH$1$a) p7);
            Object v1_2 = ((com.yunke.helper.script.dazhongdianping.DZDPNodes$SEARCH$1$a) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DZDPNodes$SEARCH$1$a) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.dazhongdianping.DZDPNodes$SEARCH$1 v2_1;
        Object v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.dazhongdianping.DZDPNodes$SEARCH$1 v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = this;
            v0_2.d = 1;
            v7_1 = com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.k(v0_2);
            if (v7_1 != v1_1) {
                v2_1 = this;
                if (v7_1 == null) {
                    v0_2.a = v2_1;
                    v0_2.d = 2;
                    if (com.yunke.helper.script.dazhongdianping.DZDPBaseUtilScript.a.N(1000, v0_2) != v1_1) {
                        v0_2.a = 0;
                        v0_2.d = 3;
                        Object v7_8 = v2_1.b(v0_2);
                        if (v7_8 != v1_1) {
                            return v7_8;
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.dazhongdianping.DZDPNodes$SEARCH$1) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.script.dazhongdianping.DZDPNodes$SEARCH$1) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v7_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v7_1);
                        return v7_1;
                    }
                }
            }
        }
        return v1_1;
    }

    public Object b(kotlin.coroutines.Continuation p1)
    {
        return com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt.access$isSearchPage(p1);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.script.dazhongdianping.DZDPNodes.a.b();
    }

    public String getName()
    {
        return this.a;
    }
}
