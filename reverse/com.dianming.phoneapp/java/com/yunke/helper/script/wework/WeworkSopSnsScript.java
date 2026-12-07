package com.yunke.helper.script.wework;
public final class WeworkSopSnsScript {
    public static final com.yunke.helper.script.wework.WeworkSopSnsScript a;
    public static final int b;

    static WeworkSopSnsScript()
    {
        com.yunke.helper.script.wework.WeworkSopSnsScript.a = new com.yunke.helper.script.wework.WeworkSopSnsScript();
        return;
    }

    private WeworkSopSnsScript()
    {
        return;
    }

    public final Object a(kotlin.coroutines.Continuation p5)
    {
        String v0_3;
        if (!(p5 instanceof com.yunke.helper.script.wework.WeworkSopSnsScript$a)) {
            v0_3 = new com.yunke.helper.script.wework.WeworkSopSnsScript$a(this, p5);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.WeworkSopSnsScript$a) p5);
            Object v1_2 = ((com.yunke.helper.script.wework.WeworkSopSnsScript$a) p5).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSopSnsScript$a) p5).d = (v1_2 - -2147483648);
            }
        }
        String v0_2;
        Boolean v5_1 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_3.a = this;
            v0_3.d = 1;
            v5_1 = com.yunke.helper.script.util.WeworkScriptUtil.W(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, v0_3, 1, 0);
            if (v5_1 != v1_1) {
                v0_2 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_2 = ((com.yunke.helper.script.wework.WeworkSopSnsScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        if (((Boolean) v5_1).booleanValue()) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("返回首页成功，准备搜索好友");
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            v0_2.c("返回首页失败");
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final Object b(String p12, kotlin.coroutines.Continuation p13)
    {
        Object v0_3;
        if (!(p13 instanceof com.yunke.helper.script.wework.WeworkSopSnsScript$b)) {
            v0_3 = new com.yunke.helper.script.wework.WeworkSopSnsScript$b(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.WeworkSopSnsScript$b) p13);
            Object v1_4 = ((com.yunke.helper.script.wework.WeworkSopSnsScript$b) p13).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSopSnsScript$b) p13).d = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.WeworkSopSnsScript$b v5 = v0_3;
        Object v13_6;
        Object v12_8;
        Object v13_7 = v5.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_7);
                Object v13_12 = new StringBuilder();
                v13_12.append("----clickHomeBottom--寻找--");
                v13_12.append(p12);
                com.yunke.util.j.d(v13_12.toString());
                v13_6 = com.yunke.rpa.api.By.a.q("TextView").n0(p12).P(-1);
                if (v13_6 != null) {
                    if (v13_6 != null) {
                        if (v13_6 != null) {
                            Object v1_1 = v13_6;
                            if (v1_1 == null) {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            } else {
                                com.yunke.util.j.d("----clickHomeBottom--3333--");
                                com.yunke.util.j.d("点击工作台");
                                v5.a = v1_1;
                                v5.d = 5;
                                if (com.yunke.rpa.uni.UiObject.C(v1_1, 0, 1, 0, v5, 4, 0) != v0_1) {
                                    v12_8 = v1_1;
                                    v5.a = v12_8;
                                    v5.d = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_1) {
                                        Object v1_2 = v12_8;
                                        v5.a = 0;
                                        v5.d = 7;
                                        if (com.yunke.rpa.uni.UiObject.C(v1_2, 0, 1, 0, v5, 4, 0) != v0_1) {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            }
                        } else {
                            com.yunke.util.j.d("----clickHomeBottom--2222--");
                            v5.a = p12;
                            v5.d = 4;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v5) != v0_1) {
                                v13_6 = com.yunke.rpa.api.By.a.q("TextView").n0(p12).P(-1);
                            } else {
                            }
                        }
                    } else {
                        com.yunke.util.j.d("----clickHomeBottom--1111--");
                        v5.a = p12;
                        v5.d = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_1) {
                            com.yunke.helper.util.g.T(com.yunke.helper.a0.n().p().a());
                            v5.a = p12;
                            v5.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v5) != v0_1) {
                                v13_6 = com.yunke.rpa.api.By.a.q("TextView").n0(p12).P(-1);
                            } else {
                            }
                        } else {
                        }
                    }
                } else {
                    v5.a = p12;
                    v5.d = 1;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v5) != v0_1) {
                        v13_6 = com.yunke.rpa.api.By.a.q("TextView").n0(p12).P(-1);
                    } else {
                    }
                }
            case 1:
                p12 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_7);
                break;
            case 2:
                p12 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_7);
                break;
            case 3:
                p12 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_7);
                break;
            case 4:
                p12 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_7);
                break;
            case 5:
                v12_8 = ((com.yunke.rpa.uni.UiObject) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_7);
                break;
            case 6:
                v12_8 = ((com.yunke.rpa.uni.UiObject) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_7);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v13_7);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public final void c(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "log");
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("---WeworkAggregateChat--");
        v1_1.append(p4);
        com.yunke.util.j.c(v0_2, v1_1.toString());
        return;
    }

    public final Object d(kotlin.coroutines.Continuation p9)
    {
        String v0_2;
        if (!(p9 instanceof com.yunke.helper.script.wework.WeworkSopSnsScript$c)) {
            v0_2 = new com.yunke.helper.script.wework.WeworkSopSnsScript$c(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.WeworkSopSnsScript$c) p9);
            Object v1_2 = ((com.yunke.helper.script.wework.WeworkSopSnsScript$c) p9).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSopSnsScript$c) p9).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.WeworkSopSnsScript v2_3;
        String v9_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wework.WeworkSopSnsScript v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            String v9_2 = kotlinx.coroutines.Dispatchers.getMain();
            com.yunke.helper.script.wework.WeworkSopSnsScript v2_2 = new com.yunke.helper.script.wework.WeworkSopSnsScript$d(0);
            v0_2.a = this;
            v0_2.d = 1;
            if (kotlinx.coroutines.BuildersKt.withContext(v9_2, v2_2, v0_2) != v1_1) {
                v2_3 = this;
                v0_2.a = v2_3;
                v0_2.d = 2;
                v9_1 = v2_3.a(v0_2);
                if (v9_1 != v1_1) {
                    if (((Boolean) v9_1).booleanValue()) {
                        if (com.yunke.helper.script.util.WeworkScriptUtil.a.m0()) {
                            v0_2.a = 0;
                            v0_2.d = 4;
                            v9_1 = v2_3.b("工作台", v0_2);
                            if (v9_1 == v1_1) {
                                return v1_1;
                            }
                        } else {
                            com.yunke.helper.util.g.T(com.yunke.helper.UiApp.mContext);
                            v0_2.a = v2_3;
                            v0_2.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                            }
                        }
                    } else {
                        return "返回企业微信首页失败";
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_3 = ((com.yunke.helper.script.wework.WeworkSopSnsScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 == 2) {
                    v2_3 = ((com.yunke.helper.script.wework.WeworkSopSnsScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v2_0 == 3) {
                        v2_3 = ((com.yunke.helper.script.wework.WeworkSopSnsScript) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v9_1);
                        }
                    }
                }
            }
        }
        if (((Boolean) v9_1).booleanValue()) {
            return "";
        } else {
            return "暂未找到工作台";
        }
    }
}
