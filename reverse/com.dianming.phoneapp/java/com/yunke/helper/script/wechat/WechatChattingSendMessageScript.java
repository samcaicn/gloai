package com.yunke.helper.script.wechat;
public final class WechatChattingSendMessageScript {
    public static final com.yunke.helper.script.wechat.WechatChattingSendMessageScript a;
    public static final int b;

    static WechatChattingSendMessageScript()
    {
        com.yunke.helper.script.wechat.WechatChattingSendMessageScript.a = new com.yunke.helper.script.wechat.WechatChattingSendMessageScript();
        return;
    }

    private WechatChattingSendMessageScript()
    {
        return;
    }

    public static synthetic Object b(com.yunke.helper.script.wechat.WechatChattingSendMessageScript p0, String p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.a(p1, p2, p3);
    }

    public final Object a(String p13, boolean p14, kotlin.coroutines.Continuation p15)
    {
        long v0_10;
        if (!(p15 instanceof com.yunke.helper.script.wechat.WechatChattingSendMessageScript$a)) {
            v0_10 = new com.yunke.helper.script.wechat.WechatChattingSendMessageScript$a(this, p15);
        } else {
            v0_10 = ((com.yunke.helper.script.wechat.WechatChattingSendMessageScript$a) p15);
            long v1_3 = ((com.yunke.helper.script.wechat.WechatChattingSendMessageScript$a) p15).f;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatChattingSendMessageScript$a) p15).f = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatChattingSendMessageScript$a v4 = v0_10;
        try {
            Object v13_13;
            long v0_13;
            com.yunke.helper.script.wechat.WechatChattingSendMessageScript$b v14_10;
            Object v15_8;
            Object v15_6 = v4.d;
            Object v7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (v4.f) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v15_6);
                    Object v15_20 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                    v4.a = this;
                    v4.b = p13;
                    v4.c = p14;
                    v4.f = 1;
                    v15_6 = v15_20.l0(1500, v4);
                    if (v15_6 != v7) {
                        v0_13 = this;
                        if (v15_6 != null) {
                            v14_10 = p13;
                            v13_13 = p14;
                            Object v15_5 = com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a();
                            v4.a = v14_10;
                            v4.b = 0;
                            v4.c = v13_13;
                            v4.f = 5;
                            v15_6 = v15_5.W(v4);
                            if (v15_6 != v7) {
                                v15_8 = kotlin.Result.constructor-impl(((com.yunke.helper.accessibility.chatdetect.ChatPageProbe) v15_6));
                                if (kotlin.Result.isFailure-impl(v15_8)) {
                                    v15_8 = 0;
                                }
                                Object v15_12;
                                Object v15_11 = ((com.yunke.helper.accessibility.chatdetect.ChatPageProbe) v15_8);
                                if (v15_11 == null) {
                                    v15_12 = 0;
                                } else {
                                    v15_12 = v15_11.i();
                                }
                                if (v15_12 != null) {
                                    Object v15_15 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                                    v4.a = v14_10;
                                    v4.b = 0;
                                    v4.c = v13_13;
                                    v4.f = 7;
                                    v15_6 = v15_15.l0(1000, v4);
                                    if (v15_6 != v7) {
                                        Object v15_16 = ((com.yunke.rpa.uni.UiObject) v15_6);
                                        if (v15_16 == null) {
                                            return kotlin.Unit.INSTANCE;
                                        } else {
                                            v4.a = 0;
                                            v4.c = v13_13;
                                            v4.f = 8;
                                            if (v15_16.N0(v14_10, v4) != v7) {
                                                if (v13_13 == null) {
                                                    return kotlin.Unit.INSTANCE;
                                                } else {
                                                    Object v13_4 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发送").w0(1);
                                                    v4.f = 9;
                                                    v15_6 = v13_4.l0(2500, v4);
                                                    if (v15_6 != v7) {
                                                        long v1_2 = ((com.yunke.rpa.uni.UiObject) v15_6);
                                                        if (v1_2 == 0) {
                                                            return kotlin.Unit.INSTANCE;
                                                        } else {
                                                            v4.f = 10;
                                                            if (com.yunke.rpa.uni.UiObject.B(v1_2, 0, 0, v4, 3, 0) != v7) {
                                                                return kotlin.Unit.INSTANCE;
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                    Object v13_8 = kotlinx.coroutines.Dispatchers.getMain();
                                    com.yunke.helper.script.wechat.WechatChattingSendMessageScript$b v14_7 = new com.yunke.helper.script.wechat.WechatChattingSendMessageScript$b(0);
                                    v4.a = 0;
                                    v4.b = 0;
                                    v4.f = 6;
                                    if (kotlinx.coroutines.BuildersKt.withContext(v13_8, v14_7, v4) != v7) {
                                        return kotlin.Unit.INSTANCE;
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                            Object v15_22 = com.yunke.rpa.api.By.a.z("切换到键盘");
                            v4.a = v0_13;
                            v4.b = p13;
                            v4.c = p14;
                            v4.f = 2;
                            v15_6 = v15_22.l0(500, v4);
                            if (v15_6 != v7) {
                                v14_10 = p13;
                                v13_13 = p14;
                                long v1_8 = ((com.yunke.rpa.uni.UiObject) v15_6);
                                if (v1_8 == 0) {
                                    v4.a = v0_13;
                                    v4.b = v14_10;
                                    v4.c = v13_13;
                                    v4.f = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(300, v4) != v7) {
                                    } else {
                                    }
                                } else {
                                    v4.a = v0_13;
                                    v4.b = v14_10;
                                    v4.c = v13_13;
                                    v4.f = 3;
                                    if (com.yunke.rpa.uni.UiObject.B(v1_8, 1, 0, v4, 2, 0) != v7) {
                                    } else {
                                    }
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                case 1:
                    p14 = v4.c;
                    p13 = ((String) v4.b);
                    v0_13 = ((com.yunke.helper.script.wechat.WechatChattingSendMessageScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v15_6);
                    break;
                case 2:
                    v13_13 = v4.c;
                    v14_10 = ((String) v4.b);
                    v0_13 = ((com.yunke.helper.script.wechat.WechatChattingSendMessageScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v15_6);
                    break;
                case 3:
                    v13_13 = v4.c;
                    v14_10 = ((String) v4.b);
                    v0_13 = ((com.yunke.helper.script.wechat.WechatChattingSendMessageScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v15_6);
                    break;
                case 4:
                    v13_13 = v4.c;
                    v14_10 = ((String) v4.b);
                    kotlin.ResultKt.throwOnFailure(v15_6);
                    break;
                case 5:
                    v13_13 = v4.c;
                    v14_10 = ((String) v4.a);
                    kotlin.ResultKt.throwOnFailure(v15_6);
                    break;
                case 6:
                    kotlin.ResultKt.throwOnFailure(v15_6);
                    return kotlin.Unit.INSTANCE;
                case 7:
                    v13_13 = v4.c;
                    v14_10 = ((String) v4.a);
                    kotlin.ResultKt.throwOnFailure(v15_6);
                    break;
                case 8:
                    v13_13 = v4.c;
                    kotlin.ResultKt.throwOnFailure(v15_6);
                    break;
                case 9:
                    kotlin.ResultKt.throwOnFailure(v15_6);
                    break;
                case 10:
                    kotlin.ResultKt.throwOnFailure(v15_6);
                    return kotlin.Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (long v0_3) {
            v15_8 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_3));
        }
        return v7;
    }
}
