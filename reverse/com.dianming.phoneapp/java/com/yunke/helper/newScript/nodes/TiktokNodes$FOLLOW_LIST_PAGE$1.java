package com.yunke.helper.newScript.nodes;
public final class TiktokNodes$FOLLOW_LIST_PAGE$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    TiktokNodes$FOLLOW_LIST_PAGE$1()
    {
        this.a = "关注列表页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1$b)) {
            v0_3 = new com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1$b(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1$b) p14);
            com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1 v1_4 = ((com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1$b) p14).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1$b) p14).d = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1 v12;
        com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1 v1_9;
        com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1$b v4 = v0_3;
        Object v14_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1 v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            Object v14_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("关注").w0(1);
            v4.a = this;
            v4.d = 1;
            v14_1 = v14_5.l0(2000, v4);
            if (v14_1 != v0_1) {
                v12 = this;
                Object v14_6 = ((com.yunke.rpa.uni.UiObject) v14_1);
                if (v14_6 == null) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                } else {
                    int v3_1 = v14_6.u0();
                    if (v3_1 == 0) {
                        v3_1 = v14_6;
                    }
                    if ((!v3_1.isClickable()) || (!v3_1.isEnabled())) {
                        com.yunke.rpa.uni.UiObject.s0(v14_6, 0, 0, 2, 0);
                    } else {
                        v4.a = v12;
                        v4.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v3_1, 0, 0, v4, 2, 0) == v0_1) {
                            return v0_1;
                        }
                    }
                    v1_9 = v12;
                    v4.a = v1_9;
                    v4.d = 3;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                        v4.a = 0;
                        v4.d = 4;
                        Object v14_10 = v1_9.b(v4);
                        if (v14_10 != v0_1) {
                            return v14_10;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1 v1_6 = ((com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                v12 = v1_6;
            } else {
                if (v1_1 == 2) {
                    v1_9 = ((com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1) v4.a);
                    kotlin.ResultKt.throwOnFailure(v14_1);
                } else {
                    if (v1_1 == 3) {
                        v1_9 = ((com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1) v4.a);
                        kotlin.ResultKt.throwOnFailure(v14_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v14_1);
                            return v14_1;
                        }
                    }
                }
            }
        }
        return v0_1;
    }

    public Object b(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1$a)) {
            v0_3 = new com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1$a(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1$a) p12);
            Object v1_2 = ((com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1$a) p12).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokNodes$FOLLOW_LIST_PAGE$1$a) p12).d = (v1_2 - -2147483648);
            }
        }
        int v2_5;
        Boolean v12_15;
        Boolean v12_1 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v7 = 0;
        switch (v0_3.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_1);
                Boolean v12_14 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("已关注").w0(1);
                v0_3.d = 1;
                v12_1 = v12_14.l0(300, v0_3);
                if (v12_1 != v1_1) {
                    v12_15 = ((com.yunke.rpa.uni.UiObject) v12_1);
                    if (v12_15 != null) {
                        v2_5 = v12_15;
                        Boolean v12_23 = com.yunke.rpa.api.By.a.q("android.widget.TextView").o0("我的关注").w0(1);
                        v0_3.a = v2_5;
                        v0_3.d = 3;
                        v12_1 = v12_23.l0(300, v0_3);
                        if (v12_1 != v1_1) {
                            if ((v2_5 != 0) || (((com.yunke.rpa.uni.UiObject) v12_1) != null)) {
                                Boolean v12_28 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("抖音号：").w0(1);
                                v0_3.a = 0;
                                v0_3.d = 4;
                                v12_1 = v12_28.l0(100, v0_3);
                                if (v12_1 != v1_1) {
                                    if (v12_1 == null) {
                                        Boolean v12_31 = com.yunke.rpa.api.By.a.A("评论").w0(1);
                                        v0_3.d = 5;
                                        v12_1 = v12_31.l0(100, v0_3);
                                        if (v12_1 != v1_1) {
                                            if (v12_1 == null) {
                                                Boolean v12_4 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                                                v0_3.d = 6;
                                                v12_1 = v12_4.l0(300, v0_3);
                                                if (v12_1 != v1_1) {
                                                    if (v12_1 != null) {
                                                        v7 = 1;
                                                    }
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7);
                                                } else {
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            }
                                        } else {
                                        }
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                } else {
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        } else {
                        }
                    } else {
                        Boolean v12_19 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("互相关注").w0(1);
                        v0_3.d = 2;
                        v12_1 = v12_19.l0(300, v0_3);
                        if (v12_1 != v1_1) {
                            v12_15 = ((com.yunke.rpa.uni.UiObject) v12_1);
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 3:
                v2_5 = ((com.yunke.rpa.uni.UiObject) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.newScript.nodes.TiktokNodes.a.f();
    }

    public String getName()
    {
        return this.a;
    }
}
