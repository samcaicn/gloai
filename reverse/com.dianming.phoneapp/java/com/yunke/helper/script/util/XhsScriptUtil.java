package com.yunke.helper.script.util;
public final class XhsScriptUtil {
    public static final com.yunke.helper.script.util.XhsScriptUtil a = None;
    public static final String b = "com.xingin.xhs";
    public static final int c;

    static XhsScriptUtil()
    {
        com.yunke.helper.script.util.XhsScriptUtil.a = new com.yunke.helper.script.util.XhsScriptUtil();
        return;
    }

    private XhsScriptUtil()
    {
        return;
    }

    public final void a()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        if (v0.q("TextView").n0("个人信息保护提示").P(1000) != null) {
            long v1_4 = v0.q("Button").n0("同意").P(10);
            if (v1_4 != 0) {
                com.yunke.rpa.uni.UiObject.u(v1_4, 0, 0, 2, 0);
            }
            v0.P0(2000);
        }
        return;
    }

    public final Object b(kotlin.coroutines.Continuation p9)
    {
        String v0_2;
        if (!(p9 instanceof com.yunke.helper.script.util.XhsScriptUtil$a)) {
            v0_2 = new com.yunke.helper.script.util.XhsScriptUtil$a(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.util.XhsScriptUtil$a) p9);
            Object v1_2 = ((com.yunke.helper.script.util.XhsScriptUtil$a) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.XhsScriptUtil$a) p9).c = (v1_2 - -2147483648);
            }
        }
        Object v9_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Object v9_4 = com.yunke.rpa.api.By.a.q("TextView").n0("个人信息保护提示");
            v0_2.c = 1;
            v9_1 = v9_4.l0(1000, v0_2);
            if (v9_1 != v1_1) {
                if (((com.yunke.rpa.uni.UiObject) v9_1) != null) {
                    Object v9_8 = com.yunke.rpa.api.By.a.q("Button").n0("同意");
                    v0_2.c = 2;
                    v9_1 = v9_8.l0(10, v0_2);
                    if (v9_1 != v1_1) {
                        Object v9_9 = ((com.yunke.rpa.uni.UiObject) v9_1);
                        if (v9_9 != null) {
                            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.u(v9_9, 0, 0, 2, 0));
                        }
                        v0_2.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) == v1_1) {
                            return v1_1;
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final com.yunke.rpa.uni.UiObject c()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        int v4 = 1;
        com.yunke.rpa.uni.UiObject v2_1 = v0_0.q("android.widget.Button").n0("发私信").r(1).w0(1).P(5000);
        if (v2_1 == null) {
            v2_1 = v0_0.q("ImageView").v("发消息").r(1).w0(1).P(1000);
        }
        if (v2_1 == null) {
            v2_1 = v0_0.q("android.widget.Button").n0("发消息").r(v4).w0(v4).P(1000);
        }
        if (v2_1 == null) {
            v2_1 = v0_0.q("android.widget.TextView").w0(1).n0("私信").P(1000);
        }
        if (v2_1 == null) {
            v2_1 = v0_0.R0("发私信").w0(1).P(1000);
        }
        if (v2_1 == null) {
            v2_1 = v0_0.z("发私信").w0(1).P(1000);
        }
        String v0_4 = com.yunke.helper.script.Script.a.n();
        if (v2_1 != null) {
            v4 = 0;
        }
        String v1_12 = new StringBuilder();
        v1_12.append("发送私信");
        v1_12.append(v4);
        com.yunke.util.j.a(v0_4, v1_12.toString());
        return v2_1;
    }

    public final Object d(kotlin.coroutines.Continuation p12)
    {
        String v0_5;
        if (!(p12 instanceof com.yunke.helper.script.util.XhsScriptUtil$b)) {
            v0_5 = new com.yunke.helper.script.util.XhsScriptUtil$b(this, p12);
        } else {
            v0_5 = ((com.yunke.helper.script.util.XhsScriptUtil$b) p12);
            String v1_5 = ((com.yunke.helper.script.util.XhsScriptUtil$b) p12).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.XhsScriptUtil$b) p12).c = (v1_5 - -2147483648);
            }
        }
        Object v12_2;
        Object v12_1 = v0_5.a;
        String v1_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v8 = 1;
        switch (v0_5.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_1);
                Object v12_12 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发私信").r(1).w0(1);
                v0_5.c = 1;
                v12_1 = v12_12.l0(5000, v0_5);
                if (v12_1 != v1_4) {
                    v12_2 = ((com.yunke.rpa.uni.UiObject) v12_1);
                    if (v12_2 != null) {
                        if (v12_2 != null) {
                            if (v12_2 != null) {
                                if (v12_2 != null) {
                                    if (v12_2 != null) {
                                    } else {
                                        Object v12_5 = com.yunke.rpa.api.By.a.z("发私信").w0(1);
                                        v0_5.c = 6;
                                        v12_1 = v12_5.l0(1000, v0_5);
                                        if (v12_1 != v1_4) {
                                            v12_2 = ((com.yunke.rpa.uni.UiObject) v12_1);
                                        } else {
                                            return v1_4;
                                        }
                                    }
                                } else {
                                    Object v12_28 = com.yunke.rpa.api.By.a.R0("发私信").w0(1);
                                    v0_5.c = 5;
                                    v12_1 = v12_28.l0(1000, v0_5);
                                    if (v12_1 != v1_4) {
                                        v12_2 = ((com.yunke.rpa.uni.UiObject) v12_1);
                                    } else {
                                        return v1_4;
                                    }
                                }
                            } else {
                                Object v12_25 = com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1).n0("私信");
                                v0_5.c = 4;
                                v12_1 = v12_25.l0(1000, v0_5);
                                if (v12_1 != v1_4) {
                                    v12_2 = ((com.yunke.rpa.uni.UiObject) v12_1);
                                } else {
                                    return v1_4;
                                }
                            }
                        } else {
                            Object v12_21 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发消息").r(1);
                            v0_5.c = 3;
                            v12_1 = v12_21.l0(1000, v0_5);
                            if (v12_1 != v1_4) {
                                v12_2 = ((com.yunke.rpa.uni.UiObject) v12_1);
                            } else {
                                return v1_4;
                            }
                        }
                    } else {
                        Object v12_17 = com.yunke.rpa.api.By.a.q("ImageView").v("发消息").r(1).w0(1);
                        v0_5.c = 2;
                        v12_1 = v12_17.l0(1000, v0_5);
                        if (v12_1 != v1_4) {
                            v12_2 = ((com.yunke.rpa.uni.UiObject) v12_1);
                        } else {
                            return v1_4;
                        }
                    }
                } else {
                    return v1_4;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        String v0_2 = com.yunke.helper.script.Script.a.n();
        if (v12_2 != null) {
            v8 = 0;
        }
        String v1_2 = new StringBuilder();
        v1_2.append("发送私信");
        v1_2.append(v8);
        com.yunke.util.j.a(v0_2, v1_2.toString());
        return v12_2;
    }

    public final boolean e()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_5 = v0_0.q("android.widget.TextView").n0("首页").P(10);
        String v5_2 = v0_0.q("android.widget.TextView").n0("购物").P(10);
        if (v5_2 == null) {
            v5_2 = v0_0.q("android.widget.TextView").n0("市集").P(10);
        }
        if ((v2_5 == null) && (v5_2 == null)) {
            return 0;
        } else {
            com.yunke.rpa.uni.UiObject v2_3 = v0_0.q("android.widget.TextView").n0("消息").P(10);
            int v0_3 = v0_0.q("android.widget.TextView").n0("我").P(10);
            if ((v2_3 == null) || (v0_3 == 0)) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    public final Object f(kotlin.coroutines.Continuation p14)
    {
        com.yunke.rpa.uni.UiObject v0_2;
        if (!(p14 instanceof com.yunke.helper.script.util.XhsScriptUtil$c)) {
            v0_2 = new com.yunke.helper.script.util.XhsScriptUtil$c(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.script.util.XhsScriptUtil$c) p14);
            Object v1_2 = ((com.yunke.helper.script.util.XhsScriptUtil$c) p14).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.XhsScriptUtil$c) p14).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.BySelector v2_3;
        com.yunke.rpa.uni.UiObject v0_5;
        Boolean v14_2 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v2_0 = v0_2.d;
        int v3_0 = 0;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_2);
            Boolean v14_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("首页");
            v0_2.d = 1;
            v14_2 = v14_5.l0(10, v0_2);
            if (v14_2 != v1_1) {
                v2_3 = ((com.yunke.rpa.uni.UiObject) v14_2);
                Boolean v14_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("购物");
                v0_2.a = v2_3;
                v0_2.d = 2;
                v14_2 = v14_8.l0(10, v0_2);
                if (v14_2 != v1_1) {
                    if ((v2_3 == null) && (((com.yunke.rpa.uni.UiObject) v14_2) == null)) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                        Boolean v14_13 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("消息");
                        v0_2.a = 0;
                        v0_2.d = 3;
                        v14_2 = v14_13.l0(10, v0_2);
                        if (v14_2 != v1_1) {
                            Boolean v14_14 = ((com.yunke.rpa.uni.UiObject) v14_2);
                            com.yunke.rpa.uni.BySelector v2_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("我");
                            v0_2.a = v14_14;
                            v0_2.d = 4;
                            com.yunke.rpa.uni.UiObject v0_4 = v2_10.l0(10, v0_2);
                            if (v0_4 != v1_1) {
                                v0_5 = v14_14;
                                v14_2 = v0_4;
                            } else {
                                return v1_1;
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v14_2);
            } else {
                if (v2_0 == 2) {
                    v2_3 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v14_2);
                } else {
                    if (v2_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v14_2);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_5 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                            kotlin.ResultKt.throwOnFailure(v14_2);
                        }
                    }
                }
            }
        }
        if ((v0_5 != null) && (((com.yunke.rpa.uni.UiObject) v14_2) != null)) {
            v3_0 = 1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
    }

    public final boolean g()
    {
        if (!this.e()) {
            int v3 = 0;
            while (v3 <= 15) {
                if (!com.yunke.helper.script.Script.a.h()) {
                    if (!this.e()) {
                        com.yunke.util.LogUtils.a.c("---开始返回首页---");
                        com.yunke.helper.script.XhsExtensionGuestScript.a.k();
                        com.yunke.rpa.api.By.a.P0(2000);
                        v3++;
                    } else {
                        com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                        return 1;
                    }
                } else {
                    return 1;
                }
            }
            return 0;
        } else {
            com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
            return 1;
        }
    }

    public final Object h(kotlin.coroutines.Continuation p13)
    {
        String v0_2;
        if (!(p13 instanceof com.yunke.helper.script.util.XhsScriptUtil$d)) {
            v0_2 = new com.yunke.helper.script.util.XhsScriptUtil$d(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.util.XhsScriptUtil$d) p13);
            Object v1_2 = ((com.yunke.helper.script.util.XhsScriptUtil$d) p13).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.XhsScriptUtil$d) p13).e = (v1_2 - -2147483648);
            }
        }
        Boolean v2_1;
        com.yunke.helper.script.util.XhsScriptUtil v8_1;
        Boolean v2_3;
        Object v13_5;
        Object v13_2 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Boolean v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_2);
            v0_2.a = this;
            v0_2.e = 1;
            v13_2 = this.f(v0_2);
            if (v13_2 != v1_1) {
                v2_1 = this;
                if (!((Boolean) v13_2).booleanValue()) {
                    v13_5 = 0;
                    if (v13_5 > 15) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                        if (!com.yunke.helper.script.Script.a.h()) {
                            v0_2.a = v2_1;
                            v0_2.b = v13_5;
                            v0_2.e = 2;
                            com.yunke.helper.script.util.XhsScriptUtil v8_6 = v2_1.f(v0_2);
                            if (v8_6 != v1_1) {
                                v2_3 = v13_5;
                                v13_2 = v8_6;
                                v8_1 = v2_1;
                                if (!((Boolean) v13_2).booleanValue()) {
                                    com.yunke.util.LogUtils.a.c("---开始返回首页---");
                                    com.yunke.helper.script.XhsExtensionGuestScript.a.k();
                                    v0_2.a = v8_1;
                                    v0_2.b = v2_3;
                                    v0_2.e = 3;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) == v1_1) {
                                    }
                                } else {
                                    com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                }
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    }
                } else {
                    com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.util.XhsScriptUtil) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_2);
            } else {
                if (v2_0 == 2) {
                    v2_3 = v0_2.b;
                    v8_1 = ((com.yunke.helper.script.util.XhsScriptUtil) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v13_2);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_3 = v0_2.b;
                        v8_1 = ((com.yunke.helper.script.util.XhsScriptUtil) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v13_2);
                        v13_5 = (v2_3 + 1);
                        v2_1 = v8_1;
                    }
                }
            }
        }
        return v1_1;
    }

    public final void i(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        com.yunke.util.ActivityUtil.a.a(p4, new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("xhsdiscover://home")));
        return;
    }

    public final void j(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        com.yunke.util.ActivityUtil.a.a(p4, new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("xhsdiscover://profile")));
        return;
    }

    public final void k(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        com.yunke.util.ActivityUtil.a.a(p4, new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("xhsdiscover://post")));
        return;
    }

    public final void l(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        com.yunke.util.ActivityUtil.a.a(p4, new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("xhsdiscover://search/result")));
        return;
    }

    public final boolean m()
    {
        int v0_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("我").P(1000);
        if (v0_5 != 0) {
            com.yunke.rpa.uni.UiObject v1_1 = v0_5.u0();
            if ((v1_1 == null) || ((!v1_1.isClickable()) || (!v1_1.isEnabled()))) {
                v0_5.q0();
            } else {
                v1_1.s();
            }
            return 1;
        } else {
            return 0;
        }
    }

    public final Object n(kotlin.coroutines.Continuation p9)
    {
        int v0_3;
        if (!(p9 instanceof com.yunke.helper.script.util.XhsScriptUtil$e)) {
            v0_3 = new com.yunke.helper.script.util.XhsScriptUtil$e(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.script.util.XhsScriptUtil$e) p9);
            com.yunke.rpa.uni.UiObject v1_6 = ((com.yunke.helper.script.util.XhsScriptUtil$e) p9).c;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.XhsScriptUtil$e) p9).c = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.util.XhsScriptUtil$e v4 = v0_3;
        Object v9_1 = v4.a;
        int v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Object v9_4 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("我");
            v4.c = 1;
            v9_1 = v9_4.l0(1000, v4);
            if (v9_1 != v0_1) {
                com.yunke.rpa.uni.UiObject v1_5 = ((com.yunke.rpa.uni.UiObject) v9_1);
                if (v1_5 != null) {
                    int v3_0 = v1_5.u0();
                    if ((v3_0 == 0) || ((!v3_0.isClickable()) || (!v3_0.isEnabled()))) {
                        v4.c = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 2, 0) == v0_1) {
                            return v0_1;
                        }
                    } else {
                        com.yunke.rpa.uni.UiObject.u(v3_0, 0, 0, 2, 0);
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }
}
