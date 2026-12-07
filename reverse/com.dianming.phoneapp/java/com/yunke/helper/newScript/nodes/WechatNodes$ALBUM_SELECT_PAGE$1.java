package com.yunke.helper.newScript.nodes;
public final class WechatNodes$ALBUM_SELECT_PAGE$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    WechatNodes$ALBUM_SELECT_PAGE$1()
    {
        this.a = "相册选择页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p9)
    {
        String v0_4;
        if (!(p9 instanceof com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1$b)) {
            v0_4 = new com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1$b(this, p9);
        } else {
            v0_4 = ((com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1$b) p9);
            com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1 v1_9 = ((com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1$b) p9).d;
            if ((v1_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1$b) p9).d = (v1_9 - -2147483648);
            }
        }
        com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1$b v4 = v0_4;
        com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1 v7;
        com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1 v1_3;
        Object v9_5 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v9_5);
                Object v9_8 = com.yunke.rpa.api.By.a.q("TextView").n0("从相册选择");
                v4.a = this;
                v4.d = 1;
                v9_5 = v9_8.l0(500, v4);
                if (v9_5 != v0_2) {
                    v7 = this;
                    Object v9_9 = ((com.yunke.rpa.uni.UiObject) v9_5);
                    if (v9_9 != null) {
                        com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1 v1_12 = v9_9.u0();
                        if (v1_12 != null) {
                            v4.a = v7;
                            v4.d = 2;
                            if (com.yunke.rpa.uni.UiObject.B(v1_12, 0, 0, v4, 3, 0) != v0_2) {
                                v1_3 = v7;
                                v4.a = v1_3;
                                v4.d = 5;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_2) {
                                    v4.a = 0;
                                    v4.d = 6;
                                    Object v9_2 = v1_3.b(v4);
                                    if (v9_2 != v0_2) {
                                        return v9_2;
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        }
                    }
                    Object v9_12 = com.yunke.rpa.api.By.a.q("TextView").n0("相册");
                    v4.a = v7;
                    v4.d = 3;
                    v9_5 = v9_12.l0(500, v4);
                    if (v9_5 != v0_2) {
                        com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1 v1_16 = ((com.yunke.rpa.uni.UiObject) v9_5);
                        if (v1_16 == null) {
                        } else {
                            v4.a = v7;
                            v4.d = 4;
                            if (com.yunke.rpa.uni.UiObject.B(v1_16, 0, 0, v4, 3, 0) != v0_2) {
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1 v1_8 = ((com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v9_5);
                v7 = v1_8;
                break;
            case 2:
            case 4:
                v1_3 = ((com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v9_5);
                break;
            case 3:
                com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1 v1_5 = ((com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v9_5);
                v7 = v1_5;
                break;
            case 5:
                v1_3 = ((com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v9_5);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v9_5);
                return v9_5;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    public Object b(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1$a)) {
            v0_2 = new com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1$a(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1$a) p7);
            Object v1_2 = ((com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1$a) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.WechatNodes$ALBUM_SELECT_PAGE$1$a) p7).c = (v1_2 - -2147483648);
            }
        }
        Boolean v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        int v3_0 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            Boolean v7_3 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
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
        return com.yunke.helper.newScript.nodes.WechatNodes.a.k();
    }

    public String getName()
    {
        return this.a;
    }
}
