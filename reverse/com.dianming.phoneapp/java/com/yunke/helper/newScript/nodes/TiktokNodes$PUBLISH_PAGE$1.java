package com.yunke.helper.newScript.nodes;
public final class TiktokNodes$PUBLISH_PAGE$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    TiktokNodes$PUBLISH_PAGE$1()
    {
        this.a = "发布页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.newScript.nodes.TiktokNodes$PUBLISH_PAGE$1$b)) {
            v0_2 = new com.yunke.helper.newScript.nodes.TiktokNodes$PUBLISH_PAGE$1$b(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.newScript.nodes.TiktokNodes$PUBLISH_PAGE$1$b) p10);
            Object v1_2 = ((com.yunke.helper.newScript.nodes.TiktokNodes$PUBLISH_PAGE$1$b) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokNodes$PUBLISH_PAGE$1$b) p10).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.nodes.TiktokNodes$PUBLISH_PAGE$1 v2_4;
        boolean v10_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.nodes.TiktokNodes$PUBLISH_PAGE$1 v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            boolean v10_5 = com.yunke.rpa.api.By.a.x0("com.ss.android.ugc.aweme").m("ImageView").v("拍摄，按钮");
            v0_2.a = this;
            v0_2.d = 1;
            v10_1 = v10_5.l0(2000, v0_2);
            if (v10_1 != v1_1) {
                v2_4 = this;
                boolean v10_6 = ((com.yunke.rpa.uni.UiObject) v10_1);
                if (v10_6) {
                    boolean v10_7 = v10_6.u0();
                    if (v10_7) {
                        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.u(v10_7, 0, 0, 2, 0));
                    }
                }
                v0_2.a = v2_4;
                v0_2.d = 2;
                if (kotlinx.coroutines.DelayKt.delay(2500, v0_2) != v1_1) {
                    v0_2.a = 0;
                    v0_2.d = 3;
                    boolean v10_10 = v2_4.b(v0_2);
                    if (v10_10 != v1_1) {
                        return v10_10;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_4 = ((com.yunke.helper.newScript.nodes.TiktokNodes$PUBLISH_PAGE$1) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 == 2) {
                    v2_4 = ((com.yunke.helper.newScript.nodes.TiktokNodes$PUBLISH_PAGE$1) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v10_1);
                        return v10_1;
                    }
                }
            }
        }
        return v1_1;
    }

    public Object b(kotlin.coroutines.Continuation p10)
    {
        IllegalStateException v0_2;
        if (!(p10 instanceof com.yunke.helper.newScript.nodes.TiktokNodes$PUBLISH_PAGE$1$a)) {
            v0_2 = new com.yunke.helper.newScript.nodes.TiktokNodes$PUBLISH_PAGE$1$a(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.newScript.nodes.TiktokNodes$PUBLISH_PAGE$1$a) p10);
            Object v1_2 = ((com.yunke.helper.newScript.nodes.TiktokNodes$PUBLISH_PAGE$1$a) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.TiktokNodes$PUBLISH_PAGE$1$a) p10).d = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v0_4;
        Boolean v10_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v2_0 = v0_2.d;
        int v6 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            Boolean v10_4 = com.yunke.rpa.api.By.a.q("Button").n0("视频");
            v0_2.d = 1;
            v10_1 = v10_4.l0(300, v0_2);
            if (v10_1 != v1_1) {
                Boolean v10_5 = ((com.yunke.rpa.uni.UiObject) v10_1);
                com.yunke.rpa.uni.BySelector v2_6 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("相册").w0(1);
                v0_2.a = v10_5;
                v0_2.d = 2;
                IllegalStateException v0_3 = v2_6.l0(300, v0_2);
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
        return com.yunke.helper.newScript.nodes.TiktokNodes.a.e();
    }

    public String getName()
    {
        return this.a;
    }
}
