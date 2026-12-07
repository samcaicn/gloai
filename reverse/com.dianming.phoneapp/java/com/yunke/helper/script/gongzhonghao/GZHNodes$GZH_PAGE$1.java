package com.yunke.helper.script.gongzhonghao;
public final class GZHNodes$GZH_PAGE$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    GZHNodes$GZH_PAGE$1()
    {
        this.a = "公众号页面";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.gongzhonghao.GZHNodes$GZH_PAGE$1$b)) {
            v0_2 = new com.yunke.helper.script.gongzhonghao.GZHNodes$GZH_PAGE$1$b(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.gongzhonghao.GZHNodes$GZH_PAGE$1$b) p7);
            Object v1_2 = ((com.yunke.helper.script.gongzhonghao.GZHNodes$GZH_PAGE$1$b) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHNodes$GZH_PAGE$1$b) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.gongzhonghao.GZHNodes$GZH_PAGE$1 v2_1;
        Object v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.gongzhonghao.GZHNodes$GZH_PAGE$1 v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = this;
            v0_2.d = 1;
            v7_1 = com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.t(v0_2);
            if (v7_1 != v1_1) {
                v2_1 = this;
                if (v7_1 == null) {
                    v0_2.a = v2_1;
                    v0_2.d = 2;
                    if (com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.p(1000, v0_2) != v1_1) {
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
                v2_1 = ((com.yunke.helper.script.gongzhonghao.GZHNodes$GZH_PAGE$1) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.script.gongzhonghao.GZHNodes$GZH_PAGE$1) v0_2.a);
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

    public Object b(kotlin.coroutines.Continuation p5)
    {
        String v0_3;
        if (!(p5 instanceof com.yunke.helper.script.gongzhonghao.GZHNodes$GZH_PAGE$1$a)) {
            v0_3 = new com.yunke.helper.script.gongzhonghao.GZHNodes$GZH_PAGE$1$a(this, p5);
        } else {
            v0_3 = ((com.yunke.helper.script.gongzhonghao.GZHNodes$GZH_PAGE$1$a) p5);
            Object v1_2 = ((com.yunke.helper.script.gongzhonghao.GZHNodes$GZH_PAGE$1$a) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.gongzhonghao.GZHNodes$GZH_PAGE$1$a) p5).c = (v1_2 - -2147483648);
            }
        }
        Boolean v5_1 = v0_3.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        int v3_0 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_3.c = 1;
            v5_1 = com.yunke.helper.script.gongzhonghao.GZHBaseUtilScript.a.c(v0_3);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        if (v5_1 != null) {
            v3_0 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.script.gongzhonghao.GZHNodes.a.g();
    }

    public String getName()
    {
        return this.a;
    }
}
