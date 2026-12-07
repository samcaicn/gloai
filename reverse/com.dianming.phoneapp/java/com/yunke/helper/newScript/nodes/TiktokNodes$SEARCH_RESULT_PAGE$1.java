package com.yunke.helper.newScript.nodes;
public final class TiktokNodes$SEARCH_RESULT_PAGE$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    TiktokNodes$SEARCH_RESULT_PAGE$1()
    {
        this.a = "搜索结果页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1$b)) {
            v0_3 = new com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1$b(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1$b) p12);
            com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1 v1_5 = ((com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1$b) p12).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1$b) p12).d = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1 v10;
        com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1 v1_9;
        Object v12_5;
        com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1$b v4 = v0_3;
        Object v12_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1 v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            Object v12_4 = com.yunke.rpa.api.By.a.q("android.widget.TextView").v("搜索");
            v4.a = this;
            v4.d = 1;
            v12_1 = v12_4.l0(2000, v4);
            if (v12_1 != v0_1) {
                v10 = this;
                com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1 v1_8 = ((com.yunke.rpa.uni.UiObject) v12_1);
                if (v1_8 == null) {
                    v12_5 = 0;
                    v1_9 = v10;
                    if (v12_5 != null) {
                        v4.a = v1_9;
                        v4.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2500, v4) != v0_1) {
                            v4.a = 0;
                            v4.d = 4;
                            Object v12_10 = v1_9.b(v4);
                            if (v12_10 != v0_1) {
                                return v12_10;
                            }
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    v4.a = v10;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 2, 0) != v0_1) {
                        v1_9 = v10;
                        v12_5 = kotlin.Unit.INSTANCE;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1 v1_6 = ((com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                v10 = v1_6;
            } else {
                if (v1_1 == 2) {
                    v1_9 = ((com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1) v4.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v1_1 == 3) {
                        v1_9 = ((com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1) v4.a);
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v12_1);
                            return v12_1;
                        }
                    }
                }
            }
        }
        return v0_1;
    }

    public Object b(kotlin.coroutines.Continuation p7)
    {
        int v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1$a)) {
            v0_2 = new com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1$a(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1$a) p7);
            com.yunke.rpa.uni.BySelector v1_3 = ((com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1$a) p7).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokNodes$SEARCH_RESULT_PAGE$1$a) p7).c = (v1_3 - -2147483648);
            }
        }
        Boolean v7_1 = v0_2.a;
        com.yunke.rpa.uni.BySelector v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        int v3_0 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            Boolean v7_3 = com.yunke.rpa.api.By.a.q("android.widget.HorizontalScrollView");
            v0_2.c = 1;
            v7_1 = v7_3.l0(300, v0_2);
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
        Boolean v7_6 = ((com.yunke.rpa.uni.UiObject) v7_1);
        if (v7_6 != null) {
            if (v7_6.N(com.yunke.rpa.api.By.a.R0("综合")) == null) {
                v3_0 = 0;
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.newScript.nodes.TiktokNodes.a.k();
    }

    public String getName()
    {
        return this.a;
    }
}
