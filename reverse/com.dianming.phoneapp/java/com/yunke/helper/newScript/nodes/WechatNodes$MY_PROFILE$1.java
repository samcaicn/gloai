package com.yunke.helper.newScript.nodes;
public final class WechatNodes$MY_PROFILE$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    WechatNodes$MY_PROFILE$1()
    {
        this.a = "我的页面";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1$b)) {
            v0_3 = new com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1$b(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1$b) p11);
            com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1 v1_6 = ((com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1$b) p11).d;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1$b) p11).d = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1 v9;
        com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1 v1_8;
        com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1$b v4 = v0_3;
        Object v11_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1 v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            Object v11_3 = com.yunke.rpa.api.By.a.R0("我");
            v4.a = this;
            v4.d = 1;
            v11_1 = v11_3.l0(500, v4);
            if (v11_1 != v0_1) {
                v9 = this;
                com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1 v1_7 = ((com.yunke.rpa.uni.UiObject) v11_1);
                if (v1_7 != null) {
                    v4.a = v9;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 3, 0) == v0_1) {
                        return v0_1;
                    }
                }
                v1_8 = v9;
                v4.a = v1_8;
                v4.d = 3;
                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                    v4.a = 0;
                    v4.d = 4;
                    Object v11_7 = v1_8.b(v4);
                    if (v11_7 != v0_1) {
                        return v11_7;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1 v1_4 = ((com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                v9 = v1_4;
            } else {
                if (v1_1 == 2) {
                    v1_8 = ((com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1) v4.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v1_1 == 3) {
                        v1_8 = ((com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1) v4.a);
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v11_1);
                            return v11_1;
                        }
                    }
                }
            }
        }
        return v0_1;
    }

    public Object b(kotlin.coroutines.Continuation p12)
    {
        com.yunke.rpa.uni.UiObject v0_2;
        if (!(p12 instanceof com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1$a)) {
            v0_2 = new com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1$a(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1$a) p12);
            com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1$a) p12).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.WechatNodes$MY_PROFILE$1$a) p12).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v0_4;
        com.yunke.rpa.uni.UiObject v1_3;
        com.yunke.rpa.uni.UiObject v2_8;
        Boolean v12_1 = v0_2.c;
        com.yunke.rpa.uni.UiObject v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v2_0 = v0_2.e;
        int v8 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            Boolean v12_5 = com.yunke.rpa.api.By.a.q("TextView").n0("视频号").w0(1);
            v0_2.e = 1;
            v12_1 = v12_5.l0(300, v0_2);
            if (v12_1 != v1_1) {
                Boolean v12_6 = ((com.yunke.rpa.uni.UiObject) v12_1);
                com.yunke.rpa.uni.UiObject v2_5 = com.yunke.rpa.api.By.a.q("TextView").n0("视频号和公众号").w0(1);
                v0_2.a = v12_6;
                v0_2.e = 2;
                com.yunke.rpa.uni.UiObject v2_6 = v2_5.l0(300, v0_2);
                if (v2_6 != v1_1) {
                    v2_8 = v12_6;
                    v12_1 = v2_6;
                    Boolean v12_7 = ((com.yunke.rpa.uni.UiObject) v12_1);
                    com.yunke.rpa.uni.BySelector v4_4 = com.yunke.rpa.api.By.a.q("TextView").n0("作品").w0(1);
                    v0_2.a = v2_8;
                    v0_2.b = v12_7;
                    v0_2.e = 3;
                    com.yunke.rpa.uni.UiObject v0_3 = v4_4.l0(300, v0_2);
                    if (v0_3 != v1_1) {
                        v1_3 = v12_7;
                        v12_1 = v0_3;
                        v0_4 = v2_8;
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v2_0 == 2) {
                    v2_8 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v1_3 = ((com.yunke.rpa.uni.UiObject) v0_2.b);
                        v0_4 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    }
                }
            }
        }
        if ((v0_4 == null) && ((v1_3 == null) && (((com.yunke.rpa.uni.UiObject) v12_1) == null))) {
            v8 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.newScript.nodes.WechatNodes.a.e();
    }

    public String getName()
    {
        return this.a;
    }
}
