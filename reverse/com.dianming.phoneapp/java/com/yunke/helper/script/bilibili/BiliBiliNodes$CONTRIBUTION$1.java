package com.yunke.helper.script.bilibili;
public final class BiliBiliNodes$CONTRIBUTION$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    BiliBiliNodes$CONTRIBUTION$1()
    {
        this.a = "哔哩哔哩投稿页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p12)
    {
        String v0_2;
        if (!(p12 instanceof com.yunke.helper.script.bilibili.BiliBiliNodes$CONTRIBUTION$1$a)) {
            v0_2 = new com.yunke.helper.script.bilibili.BiliBiliNodes$CONTRIBUTION$1$a(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.bilibili.BiliBiliNodes$CONTRIBUTION$1$a) p12);
            Object v1_2 = ((com.yunke.helper.script.bilibili.BiliBiliNodes$CONTRIBUTION$1$a) p12).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.bilibili.BiliBiliNodes$CONTRIBUTION$1$a) p12).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.bilibili.BiliBiliNodes$CONTRIBUTION$1 v2_1;
        Object v12_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.bilibili.BiliBiliNodes$CONTRIBUTION$1 v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v0_2.a = this;
            v0_2.d = 1;
            v12_1 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.m(v0_2);
            if (v12_1 != v1_1) {
                v2_1 = this;
                if (v12_1 == null) {
                    v0_2.a = v2_1;
                    v0_2.d = 2;
                    if (com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.w(1000, v0_2) != v1_1) {
                        v0_2.a = v2_1;
                        v0_2.d = 3;
                        v12_1 = com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.x(v0_2);
                        if (v12_1 != v1_1) {
                            if (v12_1 == null) {
                                v0_2.a = v2_1;
                                v0_2.d = 4;
                                if (com.yunke.helper.script.bilibili.BiliBiliBaseUtilScript.a.w(1000, v0_2) != v1_1) {
                                    v0_2.a = 0;
                                    v0_2.d = 5;
                                    Object v12_11 = v2_1.b(v0_2);
                                    if (v12_11 != v1_1) {
                                        return v12_11;
                                    }
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.bilibili.BiliBiliNodes$CONTRIBUTION$1) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.script.bilibili.BiliBiliNodes$CONTRIBUTION$1) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v2_0 == 3) {
                        v2_1 = ((com.yunke.helper.script.bilibili.BiliBiliNodes$CONTRIBUTION$1) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    } else {
                        if (v2_0 == 4) {
                            v2_1 = ((com.yunke.helper.script.bilibili.BiliBiliNodes$CONTRIBUTION$1) v0_2.a);
                            kotlin.ResultKt.throwOnFailure(v12_1);
                        } else {
                            if (v2_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v12_1);
                                return v12_1;
                            }
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    public Object b(kotlin.coroutines.Continuation p1)
    {
        return com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt.access$hasContentTypeTab(p1);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.script.bilibili.BiliBiliNodes.a.g();
    }

    public String getName()
    {
        return this.a;
    }
}
