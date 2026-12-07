package com.yunke.helper.newScript.nodes;
public final class WechatNodes$VIDEO_ACCOUNT_HOME$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    WechatNodes$VIDEO_ACCOUNT_HOME$1()
    {
        this.a = "视频号主页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p15)
    {
        String v0_4;
        if (!(p15 instanceof com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1$b)) {
            v0_4 = new com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1$b(this, p15);
        } else {
            v0_4 = ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1$b) p15);
            com.yunke.rpa.uni.UiObject v1_19 = ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1$b) p15).d;
            if ((v1_19 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1$b) p15).d = (v1_19 - -2147483648);
            }
        }
        com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1$b v4 = v0_4;
        com.yunke.rpa.uni.UiObject v1_11;
        com.yunke.rpa.uni.UiObject v1_7;
        com.yunke.rpa.uni.UiObject v1_12;
        com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1 v13;
        com.yunke.rpa.uni.UiObject v1_13;
        Object v15_5 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_5);
                Object v15_39 = com.yunke.rpa.api.By.a.q("TextView").n0("视频号").w0(1);
                v4.a = this;
                v4.d = 1;
                v15_5 = v15_39.l0(1000, v4);
                if (v15_5 != v0_1) {
                    v13 = this;
                    com.yunke.rpa.uni.UiObject v1_31 = ((com.yunke.rpa.uni.UiObject) v15_5);
                    if (v1_31 == null) {
                        Object v15_43 = com.yunke.rpa.api.By.a.q("TextView").n0("视频号和公众号").w0(1);
                        v4.a = v13;
                        v4.d = 5;
                        v15_5 = v15_43.l0(1000, v4);
                        if (v15_5 != v0_1) {
                            com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.rpa.uni.UiObject) v15_5);
                            if (v1_2 == null) {
                                Object v15_4 = com.yunke.rpa.api.By.a.q("TextView").n0("作品").w0(1);
                                v4.a = v13;
                                v4.d = 9;
                                v15_5 = v15_4.l0(1000, v4);
                                if (v15_5 != v0_1) {
                                    com.yunke.rpa.uni.UiObject v1_6 = ((com.yunke.rpa.uni.UiObject) v15_5);
                                    if (v1_6 == null) {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    } else {
                                        v4.a = v13;
                                        v4.d = 10;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_6, 0, 0, v4, 3, 0) != v0_1) {
                                            v1_7 = v13;
                                            v4.a = v1_7;
                                            v4.d = 11;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                                Object v15_15 = com.yunke.rpa.api.By.a.q("TextView").n0("视频号").w0(1);
                                                v4.a = v1_7;
                                                v4.d = 12;
                                                v15_5 = v15_15.l0(2000, v4);
                                                if (v15_5 != v0_1) {
                                                    com.yunke.rpa.uni.UiObject v7_0 = v1_7;
                                                    com.yunke.rpa.uni.UiObject v1_9 = ((com.yunke.rpa.uni.UiObject) v15_5);
                                                    if (v1_9 != null) {
                                                        v4.a = v7_0;
                                                        v4.d = 13;
                                                        if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v4, 3, 0) == v0_1) {
                                                        }
                                                    }
                                                    v1_11 = v7_0;
                                                    v4.a = v1_11;
                                                    v4.d = 14;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                                        v4.a = 0;
                                                        v4.d = 15;
                                                        Object v15_21 = v1_11.b(v4);
                                                        if (v15_21 != v0_1) {
                                                            return v15_21;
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
                            } else {
                                v4.a = v13;
                                v4.d = 6;
                                if (com.yunke.rpa.uni.UiObject.B(v1_2, 0, 0, v4, 3, 0) != v0_1) {
                                    v1_12 = v13;
                                    v4.a = v1_12;
                                    v4.d = 7;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                        v4.a = 0;
                                        v4.d = 8;
                                        Object v15_27 = v1_12.b(v4);
                                        if (v15_27 != v0_1) {
                                            return v15_27;
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                        v4.a = v13;
                        v4.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_31, 0, 0, v4, 3, 0) != v0_1) {
                            v1_13 = v13;
                            v4.a = v1_13;
                            v4.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                v4.a = 0;
                                v4.d = 4;
                                Object v15_33 = v1_13.b(v4);
                                if (v15_33 != v0_1) {
                                    return v15_33;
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
                com.yunke.rpa.uni.UiObject v1_29 = ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_5);
                v13 = v1_29;
                break;
            case 2:
                v1_13 = ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 3:
                v1_13 = ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v15_5);
                return v15_5;
            case 5:
                com.yunke.rpa.uni.UiObject v1_25 = ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_5);
                v13 = v1_25;
                break;
            case 6:
                v1_12 = ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 7:
                v1_12 = ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_5);
                return v15_5;
            case 9:
                com.yunke.rpa.uni.UiObject v1_21 = ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_5);
                v13 = v1_21;
                break;
            case 10:
                v1_7 = ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 11:
                v1_7 = ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 12:
                v1_7 = ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 13:
                v1_11 = ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 14:
                v1_11 = ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_5);
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v15_5);
                return v15_5;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public Object b(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1$a)) {
            v0_2 = new com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1$a(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1$a) p7);
            Object v1_2 = ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1$a) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.nodes.WechatNodes$VIDEO_ACCOUNT_HOME$1$a) p7).c = (v1_2 - -2147483648);
            }
        }
        Boolean v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        int v3_0 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            Boolean v7_4 = com.yunke.rpa.api.By.a.q("TextView").n0("发表视频");
            v0_2.c = 1;
            v7_1 = v7_4.l0(300, v0_2);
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
        return com.yunke.helper.newScript.nodes.WechatNodes.a.g();
    }

    public String getName()
    {
        return this.a;
    }
}
