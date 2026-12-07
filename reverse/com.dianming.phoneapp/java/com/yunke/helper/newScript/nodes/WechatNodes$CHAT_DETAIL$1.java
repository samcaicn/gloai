package com.yunke.helper.newScript.nodes;
public final class WechatNodes$CHAT_DETAIL$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    WechatNodes$CHAT_DETAIL$1()
    {
        this.a = "聊天详情页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p9)
    {
        String v0_4;
        if (!(p9 instanceof com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1$b)) {
            v0_4 = new com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1$b(this, p9);
        } else {
            v0_4 = ((com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1$b) p9);
            com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1 v1_10 = ((com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1$b) p9).d;
            if ((v1_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1$b) p9).d = (v1_10 - -2147483648);
            }
        }
        com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1$b v4 = v0_4;
        com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1 v7;
        com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1 v1_3;
        Object v9_3 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v9_3);
                Object v9_5 = com.yunke.rpa.api.By.a.z("聊天信息");
                v4.a = this;
                v4.d = 1;
                v9_3 = v9_5.l0(500, v4);
                if (v9_3 != v0_2) {
                    v7 = this;
                    com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1 v1_13 = ((com.yunke.rpa.uni.UiObject) v9_3);
                    if (v1_13 == null) {
                        com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1 v1_14 = com.yunke.helper.util.WechatUI.ID_CHATTING_MORE;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14, "ID_CHATTING_MORE");
                        Object v9_7 = com.yunke.rpa.api.By.a.X(v1_14);
                        v4.a = v7;
                        v4.d = 3;
                        v9_3 = v9_7.l0(500, v4);
                        if (v9_3 != v0_2) {
                            com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1 v1_17 = ((com.yunke.rpa.uni.UiObject) v9_3);
                            if (v1_17 == null) {
                                v1_3 = v7;
                                v4.a = v1_3;
                                v4.d = 5;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                                    v4.a = 0;
                                    v4.d = 6;
                                    Object v9_16 = v1_3.b(v4);
                                    if (v9_16 != v0_2) {
                                        return v9_16;
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                                v4.a = v7;
                                v4.d = 4;
                                if (com.yunke.rpa.uni.UiObject.B(v1_17, 0, 0, v4, 3, 0) != v0_2) {
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                        v4.a = v7;
                        v4.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_13, 0, 0, v4, 3, 0) != v0_2) {
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1 v1_8 = ((com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v9_3);
                v7 = v1_8;
                break;
            case 2:
            case 4:
                v1_3 = ((com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v9_3);
                break;
            case 3:
                com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1 v1_5 = ((com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v9_3);
                v7 = v1_5;
                break;
            case 5:
                v1_3 = ((com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v9_3);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v9_3);
                return v9_3;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    public Object b(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1$a)) {
            v0_2 = new com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1$a(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1$a) p7);
            Object v1_2 = ((com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1$a) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.WechatNodes$CHAT_DETAIL$1$a) p7).c = (v1_2 - -2147483648);
            }
        }
        Boolean v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        int v3_0 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            String v2_1 = com.yunke.helper.util.WechatUI.ID_GROUP_ITEM_IMAGE;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "ID_GROUP_ITEM_IMAGE");
            Boolean v7_3 = com.yunke.rpa.api.By.a.X(v2_1);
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
        if (((com.yunke.rpa.uni.UiObject) v7_1) == null) {
            v3_0 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.newScript.nodes.WechatNodes.a.c();
    }

    public String getName()
    {
        return this.a;
    }
}
