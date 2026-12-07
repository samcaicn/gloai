package com.yunke.helper.script.dazhongdianping;
public final class DaZhongDianPingSocialMediaScriptKt {

    public static final synthetic Object access$isMerchantDetailPage(kotlin.coroutines.Continuation p0)
    {
        return com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt.isMerchantDetailPage(p0);
    }

    public static final synthetic Object access$isMinePage(kotlin.coroutines.Continuation p0)
    {
        return com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt.isMinePage(p0);
    }

    public static final synthetic Object access$isSearchPage(kotlin.coroutines.Continuation p0)
    {
        return com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt.isSearchPage(p0);
    }

    private static final Object isMerchantDetailPage(kotlin.coroutines.Continuation p13)
    {
        com.yunke.rpa.uni.UiObject v0_6;
        if (!(p13 instanceof com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt$a)) {
            v0_6 = new com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt$a(p13);
        } else {
            v0_6 = ((com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt$a) p13);
            com.yunke.rpa.uni.UiObject v1_4 = ((com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt$a) p13).f;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt$a) p13).f = (v1_4 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v0_2;
        com.yunke.rpa.uni.UiObject v2_11;
        com.yunke.rpa.uni.UiObject v1_1;
        com.yunke.rpa.uni.UiObject v5_1;
        com.yunke.rpa.uni.UiObject v2_13;
        com.yunke.rpa.uni.UiObject v2_0;
        com.yunke.rpa.uni.UiObject v4_0;
        com.yunke.rpa.uni.UiObject v3_0;
        Boolean v13_1 = v0_6.e;
        com.yunke.rpa.uni.UiObject v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v2_3 = v0_6.f;
        int v10 = 1;
        if (v2_3 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            Boolean v13_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").z("收藏").w0(1);
            v0_6.f = 1;
            v13_1 = v13_10.l0(300, v0_6);
            if (v13_1 != v1_2) {
                Boolean v13_11 = ((com.yunke.rpa.uni.UiObject) v13_1);
                com.yunke.rpa.uni.UiObject v2_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").z("已收藏").w0(1);
                v0_6.a = v13_11;
                v0_6.f = 2;
                com.yunke.rpa.uni.UiObject v2_10 = v2_8.l0(300, v0_6);
                if (v2_10 != v1_2) {
                    v2_11 = v13_11;
                    v13_1 = v2_10;
                    Boolean v13_12 = ((com.yunke.rpa.uni.UiObject) v13_1);
                    com.yunke.rpa.uni.BySelector v6_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").z("打卡").w0(1);
                    v0_6.a = v2_11;
                    v0_6.b = v13_12;
                    v0_6.f = 3;
                    com.yunke.rpa.uni.UiObject v5_3 = v6_8.l0(300, v0_6);
                    if (v5_3 != v1_2) {
                        v2_13 = v13_12;
                        v13_1 = v5_3;
                        v5_1 = v2_11;
                        Boolean v13_13 = ((com.yunke.rpa.uni.UiObject) v13_1);
                        com.yunke.rpa.uni.BySelector v6_12 = com.yunke.rpa.api.By.a.q("android.widget.TextView").z("已打卡").w0(1);
                        v0_6.a = v5_1;
                        v0_6.b = v2_13;
                        v0_6.c = v13_13;
                        v0_6.f = 4;
                        com.yunke.rpa.uni.UiObject v4_3 = v6_12.l0(300, v0_6);
                        if (v4_3 != v1_2) {
                            v2_0 = v13_13;
                            v13_1 = v4_3;
                            v4_0 = v2_13;
                            Boolean v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                            com.yunke.rpa.uni.BySelector v6_3 = com.yunke.rpa.api.By.a.q("android.widget.TextView").z("写评价").w0(1);
                            v0_6.a = v5_1;
                            v0_6.b = v4_0;
                            v0_6.c = v2_0;
                            v0_6.d = v13_2;
                            v0_6.f = 5;
                            com.yunke.rpa.uni.UiObject v0_1 = v6_3.l0(300, v0_6);
                            if (v0_1 != v1_2) {
                                v1_1 = v13_2;
                                v13_1 = v0_1;
                                v3_0 = v4_0;
                                v0_2 = v5_1;
                            } else {
                                return v1_2;
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_3 == 1) {
                kotlin.ResultKt.throwOnFailure(v13_1);
            } else {
                if (v2_3 == 2) {
                    v2_11 = ((com.yunke.rpa.uni.UiObject) v0_6.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v2_3 == 3) {
                        v2_13 = ((com.yunke.rpa.uni.UiObject) v0_6.b);
                        v5_1 = ((com.yunke.rpa.uni.UiObject) v0_6.a);
                        kotlin.ResultKt.throwOnFailure(v13_1);
                    } else {
                        if (v2_3 == 4) {
                            v2_0 = ((com.yunke.rpa.uni.UiObject) v0_6.c);
                            v4_0 = ((com.yunke.rpa.uni.UiObject) v0_6.b);
                            v5_1 = ((com.yunke.rpa.uni.UiObject) v0_6.a);
                            kotlin.ResultKt.throwOnFailure(v13_1);
                        } else {
                            if (v2_3 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v1_1 = ((com.yunke.rpa.uni.UiObject) v0_6.d);
                                v2_0 = ((com.yunke.rpa.uni.UiObject) v0_6.c);
                                v3_0 = ((com.yunke.rpa.uni.UiObject) v0_6.b);
                                v0_2 = ((com.yunke.rpa.uni.UiObject) v0_6.a);
                                kotlin.ResultKt.throwOnFailure(v13_1);
                            }
                        }
                    }
                }
            }
        }
        if ((v0_2 == null) && ((v3_0 == null) && ((v2_0 == null) && ((((com.yunke.rpa.uni.UiObject) v13_1) == null) && (v1_1 == null))))) {
            v10 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10);
    }

    private static final Object isMinePage(kotlin.coroutines.Continuation p11)
    {
        com.yunke.rpa.uni.UiObject v0_2;
        if (!(p11 instanceof com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt$b)) {
            v0_2 = new com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt$b(p11);
        } else {
            v0_2 = ((com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt$b) p11);
            com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt$b) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt$b) p11).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v0_4;
        com.yunke.rpa.uni.UiObject v1_3;
        com.yunke.rpa.uni.UiObject v2_8;
        Boolean v11_1 = v0_2.c;
        com.yunke.rpa.uni.UiObject v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v2_0 = v0_2.d;
        int v8 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            Boolean v11_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("手机号登录/注册").w0(1);
            v0_2.d = 1;
            v11_1 = v11_5.l0(300, v0_2);
            if (v11_1 != v1_1) {
                Boolean v11_6 = ((com.yunke.rpa.uni.UiObject) v11_1);
                com.yunke.rpa.uni.UiObject v2_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("个人主页").w0(1);
                v0_2.a = v11_6;
                v0_2.d = 2;
                com.yunke.rpa.uni.UiObject v2_6 = v2_5.l0(300, v0_2);
                if (v2_6 != v1_1) {
                    v2_8 = v11_6;
                    v11_1 = v2_6;
                    Boolean v11_7 = ((com.yunke.rpa.uni.UiObject) v11_1);
                    com.yunke.rpa.uni.BySelector v4_4 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("点击设置昵称").w0(1);
                    v0_2.a = v2_8;
                    v0_2.b = v11_7;
                    v0_2.d = 3;
                    com.yunke.rpa.uni.UiObject v0_3 = v4_4.l0(300, v0_2);
                    if (v0_3 != v1_1) {
                        v1_3 = v11_7;
                        v11_1 = v0_3;
                        v0_4 = v2_8;
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 == 2) {
                    v2_8 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v1_3 = ((com.yunke.rpa.uni.UiObject) v0_2.b);
                        v0_4 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    }
                }
            }
        }
        if ((v0_4 == null) && ((v1_3 == null) && (((com.yunke.rpa.uni.UiObject) v11_1) == null))) {
            v8 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8);
    }

    private static final Object isSearchPage(kotlin.coroutines.Continuation p10)
    {
        com.yunke.rpa.uni.UiObject v0_2;
        if (!(p10 instanceof com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt$c)) {
            v0_2 = new com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt$c(p10);
        } else {
            v0_2 = ((com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt$c) p10);
            com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt$c) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt$c) p10).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v2_6;
        com.yunke.rpa.uni.UiObject v0_4;
        com.yunke.rpa.uni.UiObject v1_3;
        Boolean v10_1 = v0_2.c;
        com.yunke.rpa.uni.UiObject v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v2_0 = v0_2.d;
        int v7 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            Boolean v10_4 = com.yunke.rpa.api.By.a.X("com.dianping.v1:id/search_keyword").w0(1);
            v0_2.d = 1;
            v10_1 = v10_4.l0(300, v0_2);
            if (v10_1 != v1_1) {
                Boolean v10_5 = ((com.yunke.rpa.uni.UiObject) v10_1);
                com.yunke.rpa.uni.UiObject v2_4 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                v0_2.a = v10_5;
                v0_2.d = 2;
                com.yunke.rpa.uni.UiObject v2_5 = v2_4.l0(300, v0_2);
                if (v2_5 != v1_1) {
                    v2_6 = v10_5;
                    v10_1 = v2_5;
                    Boolean v10_6 = ((com.yunke.rpa.uni.UiObject) v10_1);
                    com.yunke.rpa.uni.BySelector v4_3 = com.yunke.rpa.api.By.a.X("com.dianping.v1:id/search_content").w0(1);
                    v0_2.a = v2_6;
                    v0_2.b = v10_6;
                    v0_2.d = 3;
                    com.yunke.rpa.uni.UiObject v0_3 = v4_3.l0(300, v0_2);
                    if (v0_3 != v1_1) {
                        v1_3 = v10_6;
                        v10_1 = v0_3;
                        v0_4 = v2_6;
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 == 2) {
                    v2_6 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v1_3 = ((com.yunke.rpa.uni.UiObject) v0_2.b);
                        v0_4 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    }
                }
            }
        }
        if ((v0_4 == null) && ((v1_3 == null) && (((com.yunke.rpa.uni.UiObject) v10_1) == null))) {
            v7 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7);
    }

    public static final Object startDaZhongDianPingSocialMediaScript(String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3)
    {
        return com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScript.a.a(p1, p2, p3);
    }

    public static synthetic Object startDaZhongDianPingSocialMediaScript$default(String p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p1 = 0;
        }
        return com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt.startDaZhongDianPingSocialMediaScript(p0, p1, p2);
    }
}
