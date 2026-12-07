package com.yunke.helper.newScript.nodes;
public final class TiktokNodes$EDIT_PUBLISH_PAGE$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    TiktokNodes$EDIT_PUBLISH_PAGE$1()
    {
        this.a = "编辑发布页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p12)
    {
        String v0_4;
        if (!(p12 instanceof com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1$b)) {
            v0_4 = new com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1$b(this, p12);
        } else {
            v0_4 = ((com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1$b) p12);
            com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1 v1_12 = ((com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1$b) p12).d;
            if ((v1_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1$b) p12).d = (v1_12 - -2147483648);
            }
        }
        com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1$b v4 = v0_4;
        com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1 v1_8;
        Object v9_1;
        com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1 v10;
        com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1 v1_1;
        com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1 v12_9 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_9);
                com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1 v12_11 = com.yunke.rpa.api.By.a.R0("下一步");
                v4.a = this;
                v4.d = 1;
                v12_9 = v12_11.l0(60000, v4);
                if (v12_9 != v0_2) {
                    v10 = this;
                    com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1 v1_16 = ((com.yunke.rpa.uni.UiObject) v12_9);
                    if (v1_16 == null) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                        v4.a = v10;
                        v4.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_16, 0, 0, v4, 2, 0) != v0_2) {
                            v1_8 = v10;
                            v4.a = v1_8;
                            v4.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_2) {
                                com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1 v12_18 = v1_8;
                                com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1 v1_18 = com.yunke.rpa.api.By.a.R0("下一步");
                                v4.a = v12_18;
                                v4.d = 4;
                                com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1 v1_19 = com.yunke.rpa.uni.BySelector.m0(v1_18, 0, v4, 1, 0);
                                if (v1_19 != v0_2) {
                                    v9_1 = v12_18;
                                    v12_9 = v1_19;
                                    com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1 v1_21 = ((com.yunke.rpa.uni.UiObject) v12_9);
                                    if (v1_21 != null) {
                                        v4.a = v9_1;
                                        v4.d = 5;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_21, 0, 0, v4, 2, 0) == v0_2) {
                                        }
                                    }
                                    v1_1 = v9_1;
                                    v4.a = v1_1;
                                    v4.d = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_2) {
                                        v4.a = 0;
                                        v4.d = 7;
                                        com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1 v12_6 = v1_1.b(v4);
                                        if (v12_6 != v0_2) {
                                            return v12_6;
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1 v1_11 = ((com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_9);
                v10 = v1_11;
                break;
            case 2:
                v1_8 = ((com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_9);
                break;
            case 3:
                v1_8 = ((com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_9);
                break;
            case 4:
                com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1 v1_6 = ((com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_9);
                v9_1 = v1_6;
                break;
            case 5:
                v1_1 = ((com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_9);
                break;
            case 6:
                v1_1 = ((com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_9);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v12_9);
                return v12_9;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    public Object b(kotlin.coroutines.Continuation p10)
    {
        IllegalStateException v0_2;
        if (!(p10 instanceof com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1$a)) {
            v0_2 = new com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1$a(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1$a) p10);
            Object v1_2 = ((com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1$a) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokNodes$EDIT_PUBLISH_PAGE$1$a) p10).d = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v0_4;
        Boolean v10_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v2_0 = v0_2.d;
        int v6 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            Boolean v10_4 = com.yunke.rpa.api.By.a.q("TextView").n0("发布");
            v0_2.d = 1;
            v10_1 = v10_4.l0(300, v0_2);
            if (v10_1 != v1_1) {
                Boolean v10_5 = ((com.yunke.rpa.uni.UiObject) v10_1);
                com.yunke.rpa.uni.BySelector v2_4 = com.yunke.rpa.api.By.a.q("EditText");
                v0_2.a = v10_5;
                v0_2.d = 2;
                IllegalStateException v0_3 = v2_4.l0(300, v0_2);
                if (v0_3 != v1_1) {
                    v0_4 = v10_5;
                    v10_1 = v0_3;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_4 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        }
        if ((v0_4 == null) && (((com.yunke.rpa.uni.UiObject) v10_1) == null)) {
            v6 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v6);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.newScript.nodes.TiktokNodes.a.i();
    }

    public String getName()
    {
        return this.a;
    }
}
