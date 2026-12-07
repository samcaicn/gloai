package com.yunke.helper.newScript.nodes;
public final class TiktokNodes$MINE_PAGE$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    TiktokNodes$MINE_PAGE$1()
    {
        this.a = "我页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1$b)) {
            v0_3 = new com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1$b(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1$b) p13);
            com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1 v1_5 = ((com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1$b) p13).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1$b) p13).d = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1 v1_9;
        com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1 v11;
        com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1$b v4 = v0_3;
        Object v13_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1 v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            Object v13_6 = com.yunke.rpa.api.By.a.R0("我").v("我，按钮").d0("com.ss.android.ugc.aweme").w0(1);
            v4.a = this;
            v4.d = 1;
            v13_1 = v13_6.l0(2000, v4);
            if (v13_1 != v0_1) {
                v11 = this;
                Object v13_7 = ((com.yunke.rpa.uni.UiObject) v13_1);
                if (v13_7 == null) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                } else {
                    com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1 v1_8 = v13_7.u0();
                    if (v1_8 != null) {
                        v4.a = v11;
                        v4.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 2, 0) == v0_1) {
                            return v0_1;
                        }
                    }
                    v1_9 = v11;
                    v4.a = v1_9;
                    v4.d = 3;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                        v4.a = 0;
                        v4.d = 4;
                        Object v13_13 = v1_9.b(v4);
                        if (v13_13 != v0_1) {
                            return v13_13;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1 v1_7 = ((com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                v11 = v1_7;
            } else {
                if (v1_1 == 2) {
                    v1_9 = ((com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v1_1 == 3) {
                        v1_9 = ((com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1) v4.a);
                        kotlin.ResultKt.throwOnFailure(v13_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v13_1);
                            return v13_1;
                        }
                    }
                }
            }
        }
        return v0_1;
    }

    public Object b(kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1$a)) {
            v0_2 = new com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1$a(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1$a) p10);
            Object v1_2 = ((com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1$a) p10).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokNodes$MINE_PAGE$1$a) p10).c = (v1_2 - -2147483648);
            }
        }
        Boolean v10_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        int v3_0 = 0;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            Boolean v10_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("抖音号：").w0(1);
            v0_2.c = 1;
            v10_1 = v10_5.l0(300, v0_2);
            if (v10_1 != v1_1) {
                if (v10_1 != null) {
                    Boolean v10_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").x("复制名字和修改备注").w0(1);
                    v0_2.c = 2;
                    v10_1 = v10_9.l0(100, v0_2);
                    if (v10_1 == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        }
        if (v10_1 == null) {
            v3_0 = 1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.newScript.nodes.TiktokNodes.a.e();
    }

    public String getName()
    {
        return this.a;
    }
}
