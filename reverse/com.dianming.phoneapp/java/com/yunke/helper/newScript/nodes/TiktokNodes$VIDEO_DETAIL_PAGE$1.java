package com.yunke.helper.newScript.nodes;
public final class TiktokNodes$VIDEO_DETAIL_PAGE$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    TiktokNodes$VIDEO_DETAIL_PAGE$1()
    {
        this.a = "视频详情页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1$b)) {
            v0_3 = new com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1$b(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1$b) p13);
            com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1 v1_6 = ((com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1$b) p13).d;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1$b) p13).d = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1 v11;
        com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1 v1_8;
        com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1$b v4 = v0_3;
        Object v13_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1 v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            Object v13_3 = com.yunke.rpa.api.By.a.X("com.ss.android.ugc.aweme:id/dmx");
            v4.a = this;
            v4.d = 1;
            v13_1 = v13_3.l0(2000, v4);
            if (v13_1 != v0_1) {
                v11 = this;
                com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1 v1_7 = ((com.yunke.rpa.uni.UiObject) v13_1);
                if (v1_7 == null) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                } else {
                    v4.a = v11;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 2, 0) != v0_1) {
                        v1_8 = v11;
                        v4.a = v1_8;
                        v4.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                            v4.a = 0;
                            v4.d = 4;
                            Object v13_9 = v1_8.b(v4);
                            if (v13_9 != v0_1) {
                                return v13_9;
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1 v1_4 = ((com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                v11 = v1_4;
            } else {
                if (v1_1 == 2) {
                    v1_8 = ((com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v1_1 == 3) {
                        v1_8 = ((com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1) v4.a);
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
        IllegalStateException v0_2;
        if (!(p10 instanceof com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1$a)) {
            v0_2 = new com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1$a(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1$a) p10);
            Object v1_2 = ((com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1$a) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokNodes$VIDEO_DETAIL_PAGE$1$a) p10).d = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v0_4;
        Boolean v10_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v2_0 = v0_2.d;
        int v6 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            Boolean v10_3 = com.yunke.rpa.api.By.a.A("未点赞");
            v0_2.d = 1;
            v10_1 = v10_3.l0(300, v0_2);
            if (v10_1 != v1_1) {
                Boolean v10_4 = ((com.yunke.rpa.uni.UiObject) v10_1);
                com.yunke.rpa.uni.BySelector v2_3 = com.yunke.rpa.api.By.a.A("评论");
                v0_2.a = v10_4;
                v0_2.d = 2;
                IllegalStateException v0_3 = v2_3.l0(300, v0_2);
                if (v0_3 != v1_1) {
                    v0_4 = v10_4;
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
        if ((v0_4 == null) || (((com.yunke.rpa.uni.UiObject) v10_1) == null)) {
            v6 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v6);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.newScript.nodes.TiktokNodes.a.l();
    }

    public String getName()
    {
        return this.a;
    }
}
