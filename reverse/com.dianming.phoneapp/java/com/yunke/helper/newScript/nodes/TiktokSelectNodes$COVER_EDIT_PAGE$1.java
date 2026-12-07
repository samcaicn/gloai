package com.yunke.helper.newScript.nodes;
public final class TiktokSelectNodes$COVER_EDIT_PAGE$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    TiktokSelectNodes$COVER_EDIT_PAGE$1()
    {
        this.a = "封面编辑页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p13)
    {
        String v0_4;
        if (!(p13 instanceof com.yunke.helper.newScript.nodes.TiktokSelectNodes$COVER_EDIT_PAGE$1$b)) {
            v0_4 = new com.yunke.helper.newScript.nodes.TiktokSelectNodes$COVER_EDIT_PAGE$1$b(this, p13);
        } else {
            v0_4 = ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$COVER_EDIT_PAGE$1$b) p13);
            Object v1_5 = ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$COVER_EDIT_PAGE$1$b) p13).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$COVER_EDIT_PAGE$1$b) p13).d = (v1_5 - -2147483648);
            }
        }
        Object v13_8;
        Object v1_3;
        Object v1_9;
        com.yunke.helper.newScript.nodes.TiktokSelectNodes$COVER_EDIT_PAGE$1$b v4 = v0_4;
        Object v13_4 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_4);
            Object v13_7 = com.yunke.rpa.api.By.a.z("选封面，按钮").d0("com.ss.android.yumme.video");
            v4.a = this;
            v4.d = 1;
            v13_4 = v13_7.l0(2000, v4);
            if (v13_4 != v0_2) {
                v1_3 = this;
                v13_8 = ((com.yunke.rpa.uni.UiObject) v13_4);
                if (v13_8 != null) {
                    Object v1_7 = v13_8;
                    Object v13_13 = v1_3;
                    if (v1_7 != null) {
                        v4.a = v13_13;
                        v4.d = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 2, 0) != v0_2) {
                            v1_9 = v13_13;
                            v4.a = v1_9;
                            v4.d = 4;
                            if (kotlinx.coroutines.DelayKt.delay(2500, v4) != v0_2) {
                                v4.a = 0;
                                v4.d = 5;
                                Object v13_1 = v1_9.b(v4);
                                if (v13_1 != v0_2) {
                                    return v13_1;
                                }
                            }
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    Object v13_12 = com.yunke.rpa.api.By.a.S0("封面").d0("com.ss.android.yumme.video").m("android.widget.TextView");
                    v4.a = v1_3;
                    v4.d = 2;
                    v13_4 = v13_12.l0(1000, v4);
                    if (v13_4 != v0_2) {
                        v13_8 = ((com.yunke.rpa.uni.UiObject) v13_4);
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_3 = ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$COVER_EDIT_PAGE$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
            } else {
                if (v1_1 == 2) {
                    v1_3 = ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$COVER_EDIT_PAGE$1) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_4);
                } else {
                    if (v1_1 == 3) {
                        v1_9 = ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$COVER_EDIT_PAGE$1) v4.a);
                        kotlin.ResultKt.throwOnFailure(v13_4);
                    } else {
                        if (v1_1 == 4) {
                            v1_9 = ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$COVER_EDIT_PAGE$1) v4.a);
                            kotlin.ResultKt.throwOnFailure(v13_4);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v13_4);
                                return v13_4;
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
        IllegalStateException v0_2;
        if (!(p11 instanceof com.yunke.helper.newScript.nodes.TiktokSelectNodes$COVER_EDIT_PAGE$1$a)) {
            v0_2 = new com.yunke.helper.newScript.nodes.TiktokSelectNodes$COVER_EDIT_PAGE$1$a(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$COVER_EDIT_PAGE$1$a) p11);
            Object v1_2 = ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$COVER_EDIT_PAGE$1$a) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokSelectNodes$COVER_EDIT_PAGE$1$a) p11).d = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v0_4;
        Boolean v11_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v2_0 = v0_2.d;
        int v7 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            Boolean v11_4 = com.yunke.rpa.api.By.a.R0("保存").d0("com.ss.android.yumme.video");
            v0_2.d = 1;
            v11_1 = v11_4.l0(300, v0_2);
            if (v11_1 != v1_1) {
                Boolean v11_5 = ((com.yunke.rpa.uni.UiObject) v11_1);
                com.yunke.rpa.uni.BySelector v2_4 = com.yunke.rpa.api.By.a.R0("封面模板").d0("com.ss.android.yumme.video");
                v0_2.a = v11_5;
                v0_2.d = 2;
                IllegalStateException v0_3 = v2_4.l0(300, v0_2);
                if (v0_3 != v1_1) {
                    v0_4 = v11_5;
                    v11_1 = v0_3;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_4 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                }
            }
        }
        if ((v0_4 == null) || (((com.yunke.rpa.uni.UiObject) v11_1) == null)) {
            v7 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.newScript.nodes.TiktokSelectNodes.a.e();
    }

    public String getName()
    {
        return this.a;
    }
}
