package com.yunke.helper.newScript.nodes;
public final class XhsNodes$NOTE_DETAIL_PAGE$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    XhsNodes$NOTE_DETAIL_PAGE$1()
    {
        this.a = "笔记详情页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p13)
    {
        String v0_4;
        if (!(p13 instanceof com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1$b)) {
            v0_4 = new com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1$b(this, p13);
        } else {
            v0_4 = ((com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1$b) p13);
            com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1 v1_6 = ((com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1$b) p13).d;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1$b) p13).d = (v1_6 - -2147483648);
            }
        }
        Object v13_11;
        com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1 v1_5;
        com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1 v1_2;
        com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1$b v6 = v0_4;
        Object v13_6 = v6.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1 v1_3 = v6.d;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(v13_6);
            Object v13_10 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").z("笔记").w0(1);
            v6.a = this;
            v6.d = 1;
            v13_6 = v13_10.l0(2000, v6);
            if (v13_6 != v0_2) {
                v1_5 = this;
                v13_11 = ((com.yunke.rpa.uni.UiObject) v13_6);
                if (v13_11 != null) {
                    com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1 v11 = v1_5;
                    Object v13_16 = v13_11.l();
                    long v2_5 = ((v13_16.left + v13_16.right) / 2);
                    int v3_2 = ((v13_16.top + v13_16.bottom) / 2);
                    v6.a = v11;
                    v6.d = 3;
                    if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v2_5, v3_2, 0, 0, v6, 8, 0) != v0_2) {
                        v1_2 = v11;
                        v6.a = v1_2;
                        v6.d = 4;
                        if (kotlinx.coroutines.DelayKt.delay(2500, v6) != v0_2) {
                            v6.a = 0;
                            v6.d = 5;
                            Object v13_3 = v1_2.b(v6);
                            if (v13_3 != v0_2) {
                                return v13_3;
                            }
                        }
                    }
                } else {
                    Object v13_15 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").z("视频").w0(1);
                    v6.a = v1_5;
                    v6.d = 2;
                    v13_6 = v13_15.l0(1000, v6);
                    if (v13_6 != v0_2) {
                        v13_11 = ((com.yunke.rpa.uni.UiObject) v13_6);
                        if (v13_11 != null) {
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                }
            }
        } else {
            if (v1_3 == 1) {
                v1_5 = ((com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1) v6.a);
                kotlin.ResultKt.throwOnFailure(v13_6);
            } else {
                if (v1_3 == 2) {
                    v1_5 = ((com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1) v6.a);
                    kotlin.ResultKt.throwOnFailure(v13_6);
                } else {
                    if (v1_3 == 3) {
                        v1_2 = ((com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1) v6.a);
                        kotlin.ResultKt.throwOnFailure(v13_6);
                    } else {
                        if (v1_3 == 4) {
                            v1_2 = ((com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1) v6.a);
                            kotlin.ResultKt.throwOnFailure(v13_6);
                        } else {
                            if (v1_3 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v13_6);
                                return v13_6;
                            }
                        }
                    }
                }
            }
        }
        return v0_2;
    }

    public Object b(kotlin.coroutines.Continuation p11)
    {
        com.yunke.rpa.uni.UiObject v0_2;
        if (!(p11 instanceof com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1$a)) {
            v0_2 = new com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1$a(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1$a) p11);
            Object v1_2 = ((com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1$a) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.XhsNodes$NOTE_DETAIL_PAGE$1$a) p11).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v0_4;
        Boolean v11_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v2_0 = v0_2.d;
        int v8 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            Boolean v11_4 = com.yunke.rpa.api.By.a.z("评论框").w0(1);
            v0_2.d = 1;
            v11_1 = v11_4.l0(300, v0_2);
            if (v11_1 != v1_1) {
                if (((com.yunke.rpa.uni.UiObject) v11_1) == null) {
                    Boolean v11_8 = com.yunke.rpa.api.By.a.q("android.widget.Button").z("点赞");
                    v0_2.d = 2;
                    v11_1 = v11_8.l0(300, v0_2);
                    if (v11_1 != v1_1) {
                        Boolean v11_10 = ((com.yunke.rpa.uni.UiObject) v11_1);
                        com.yunke.rpa.uni.BySelector v2_6 = com.yunke.rpa.api.By.a.q("android.widget.Button").z("收藏");
                        v0_2.a = v11_10;
                        v0_2.d = 3;
                        com.yunke.rpa.uni.UiObject v0_3 = v2_6.l0(300, v0_2);
                        if (v0_3 != v1_1) {
                            v0_4 = v11_10;
                            v11_1 = v0_3;
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_4 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    }
                }
            }
        }
        if ((v0_4 == null) || (((com.yunke.rpa.uni.UiObject) v11_1) == null)) {
            v8 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.newScript.nodes.XhsNodes.a.d();
    }

    public String getName()
    {
        return this.a;
    }
}
