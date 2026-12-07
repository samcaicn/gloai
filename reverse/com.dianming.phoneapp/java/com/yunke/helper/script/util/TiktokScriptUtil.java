package com.yunke.helper.script.util;
public final class TiktokScriptUtil {
    public static final com.yunke.helper.script.util.TiktokScriptUtil a;
    public static final int b;

    static TiktokScriptUtil()
    {
        com.yunke.helper.script.util.TiktokScriptUtil.a = new com.yunke.helper.script.util.TiktokScriptUtil();
        return;
    }

    private TiktokScriptUtil()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.util.TiktokScriptUtil p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.k(p1, p2);
    }

    private final boolean g(String p10)
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v10_1 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").n0(p10), 0, 1, 0);
        if (v10_1 != null) {
            com.yunke.rpa.uni.UiObject v5_2 = v0_0.q("android.widget.TextView").o0("选择要使用的应用").P(1000);
            com.yunke.rpa.uni.UiObject v2_3 = v0_0.q("android.widget.TextView").o0("使用主应用打开").P(1000);
            com.yunke.rpa.uni.UiObject vtmp11 = v0_0.R0("使用主应用打开，不再询问").P(1000);
            if ((v5_2 != null) || ((v2_3 != null) || (vtmp11 != null))) {
                com.yunke.rpa.uni.UiObject.s0(v10_1, 0, 0, 2, 0);
                return 1;
            }
        }
        return 0;
    }

    private final com.yunke.rpa.uni.UiObject j(String p7)
    {
        com.yunke.util.j.c("AutoTaskQueueService", "findPopupElement---------000");
        int v2_2 = com.yunke.rpa.api.By.a;
        int v3_1 = v2_2.R0(p7).P(50);
        if (v3_1 == 0) {
            v3_1 = v2_2.z(p7).P(50);
            if (v3_1 == 0) {
                v3_1 = v2_2.q("ImageView").v(p7).P(50);
            }
        }
        com.yunke.util.j.c("AutoTaskQueueService", "findPopupElement---------0001111");
        if (v3_1 != 0) {
            com.yunke.util.j.c("AutoTaskQueueService", "findPopupElement---------111");
            if ((v3_1.l().left <= 160) || (v3_1.l().top <= 160)) {
                v3_1 = 0;
            } else {
            }
            if (v3_1 != 0) {
                return v3_1;
            } else {
            }
        }
        com.yunke.util.j.c("AutoTaskQueueService", "findPopupElement---------222");
        return 0;
    }

    private final Object k(String p11, kotlin.coroutines.Continuation p12)
    {
        int v0_3;
        if (!(p12 instanceof com.yunke.helper.script.util.TiktokScriptUtil$c)) {
            v0_3 = new com.yunke.helper.script.util.TiktokScriptUtil$c(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.util.TiktokScriptUtil$c) p12);
            Object v1_2 = ((com.yunke.helper.script.util.TiktokScriptUtil$c) p12).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.TiktokScriptUtil$c) p12).e = (v1_2 - -2147483648);
            }
        }
        int v12_7;
        com.yunke.helper.script.util.TiktokScriptUtil v2_1;
        int v12_3 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.TiktokScriptUtil v2_0 = v0_3.e;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v12_3);
                com.yunke.util.j.c("AutoTaskQueueService", "findPopupElement---------000");
                int v12_6 = com.yunke.rpa.api.By.a.R0(p11);
                v0_3.a = this;
                v0_3.b = p11;
                v0_3.e = 1;
                v12_3 = v12_6.l0(50, v0_3);
                if (v12_3 != v1_1) {
                    v2_1 = this;
                    v12_7 = ((com.yunke.rpa.uni.UiObject) v12_3);
                    if (v12_7 == 0) {
                        int v12_9 = com.yunke.rpa.api.By.a.z(p11);
                        v0_3.a = v2_1;
                        v0_3.b = p11;
                        v0_3.e = 2;
                        v12_3 = v12_9.l0(50, v0_3);
                        if (v12_3 != v1_1) {
                            v12_7 = ((com.yunke.rpa.uni.UiObject) v12_3);
                            if (v12_7 == 0) {
                                int v11_7 = com.yunke.rpa.api.By.a.q("ImageView").v(p11);
                                v0_3.a = v2_1;
                                v0_3.b = 0;
                                v0_3.e = 3;
                                v12_3 = v11_7.l0(50, v0_3);
                                if (v12_3 != v1_1) {
                                    v12_7 = ((com.yunke.rpa.uni.UiObject) v12_3);
                                } else {
                                    return v1_1;
                                }
                            }
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    return v1_1;
                }
            } else {
                if (v2_0 == 1) {
                    p11 = ((String) v0_3.b);
                    v2_1 = ((com.yunke.helper.script.util.TiktokScriptUtil) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v12_3);
                } else {
                    if (v2_0 == 2) {
                        p11 = ((String) v0_3.b);
                        v2_1 = ((com.yunke.helper.script.util.TiktokScriptUtil) v0_3.a);
                        kotlin.ResultKt.throwOnFailure(v12_3);
                    } else {
                        if (v2_0 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v12_3);
                        }
                    }
                }
            }
        } catch (int v11_1) {
            int v11_2 = v11_1.getMessage();
            int v12_2 = new StringBuilder();
            v12_2.append("findPopupElement---------333: ");
            v12_2.append(v11_2);
            com.yunke.util.j.c("AutoTaskQueueService", v12_2.toString());
            return 0;
        }
        com.yunke.util.j.c("AutoTaskQueueService", "findPopupElement---------0001111");
        if (v12_7 != 0) {
            com.yunke.util.j.c("AutoTaskQueueService", "findPopupElement---------111");
            if ((v12_7.l().left <= 160) || (v12_7.l().top <= 160)) {
                v12_7 = 0;
            } else {
            }
            if (v12_7 != 0) {
                return v12_7;
            } else {
            }
        }
        com.yunke.util.j.c("AutoTaskQueueService", "findPopupElement---------222");
        return 0;
    }

    public static synthetic boolean r(com.yunke.helper.script.util.TiktokScriptUtil p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.q(p1);
    }

    public final boolean b()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在查找抖音，部分手机会左右滑动，请勿操作");
        this.c();
        com.yunke.rpa.api.By v2 = com.yunke.rpa.api.By.a;
        v2.P0(2000);
        this.v();
        v2.P0(2000);
        if (this.t()) {
            com.yunke.util.LogUtils v11 = com.yunke.util.LogUtils.a;
            v11.c("---111---222---333");
            v2.P0(2000);
            int v1_2 = v2.R0("一键搜索").m("TextView").P(3000);
            if (v1_2 == 0) {
                int v1_5;
                v11.c("---sss----");
                com.yunke.rpa.uni.UiObject v0_3 = com.yunke.helper.accessibility.n.T("一键搜索");
                if (v0_3 == null) {
                    v1_5 = 0;
                } else {
                    v1_5 = 1;
                }
                int v3_4 = new StringBuilder();
                v3_4.append("-----findNodeInfosByText!=null--");
                v3_4.append(v1_5);
                v11.c(v3_4.toString());
                if (v0_3 == null) {
                    return 0;
                } else {
                    com.yunke.rpa.uni.UiObject v0_4 = v2.y(v0_3);
                    if (v0_4 != null) {
                        com.yunke.rpa.uni.UiObject.s0(v0_4, 0, 0, 2, 0);
                    }
                }
            } else {
                v11.c("---找到了--一键搜索");
                com.yunke.rpa.uni.UiObject v0_6 = v1_2.l();
                com.yunke.rpa.api.By.w0(v2, v0_6.centerX(), v0_6.centerY(), 300, 0, 0, 16, 0);
            }
            v11.c("---333---444---555");
            v2.P0(1000);
            return 1;
        }
        return 0;
    }

    public final void c()
    {
        android.content.Intent v0_1 = new android.content.Intent("android.intent.action.MAIN");
        v0_1.addCategory("android.intent.category.HOME");
        android.app.Application v2 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "mContext");
        com.yunke.util.ActivityUtil.a.a(v2, v0_1);
        return;
    }

    public final void d()
    {
        String v3 = "取消";
        int v5 = "使用时允许";
        String v7 = "拒绝";
        String v9 = "以后再说";
        String v11 = "知道了";
        String v13 = "暂不切换";
        String v15 = "保持";
        String v17 = "稍后";
        java.util.Iterator v0_2 = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"取消", "我已阅读并同意协议"})).iterator();
        while (v0_2.hasNext()) {
            String v1_3 = ((String) v0_2.next());
            StringBuilder v2_1 = com.yunke.helper.script.util.TiktokScriptUtil.a.j(v1_3);
            if (v2_1 != null) {
                com.yunke.rpa.uni.UiObject.u(v2_1, 0, 0, 2, 0);
                StringBuilder v2_3 = new StringBuilder();
                v2_3.append("checkPopup---------关闭弹窗");
                v2_3.append(v1_3);
                com.yunke.util.j.c("AutoTaskQueueService", v2_3.toString());
                com.yunke.rpa.api.By.a.P0(50);
            }
            StringBuilder v2_7 = new StringBuilder();
            v2_7.append("checkPopup---------查询弹窗");
            v2_7.append(v1_3);
            com.yunke.util.j.c("AutoTaskQueueService", v2_7.toString());
        }
        return;
    }

    public final Object e(kotlin.coroutines.Continuation p31)
    {
        String v1_1;
        if (!(p31 instanceof com.yunke.helper.script.util.TiktokScriptUtil$a)) {
            v1_1 = new com.yunke.helper.script.util.TiktokScriptUtil$a(this, p31);
        } else {
            v1_1 = ((com.yunke.helper.script.util.TiktokScriptUtil$a) p31);
            com.yunke.helper.script.util.TiktokScriptUtil v2_2 = ((com.yunke.helper.script.util.TiktokScriptUtil$a) p31).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.TiktokScriptUtil$a) p31).e = (v2_2 - -2147483648);
            }
        }
        String v4_2;
        Object v8_1;
        StringBuilder v0_6;
        StringBuilder v0_3 = v1_1.c;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_0 = v1_1.e;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_3);
            String v11 = "取消";
            String v13 = "使用时允许";
            String v15 = "拒绝";
            String v17 = "以后再说";
            String v19 = "知道了";
            String v21 = "暂不切换";
            String v23 = "保持";
            String v25 = "稍后";
            v0_6 = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"取消", "我已阅读并同意协议"})).iterator();
            if (!v0_6.hasNext()) {
                return kotlin.Unit.INSTANCE;
            } else {
                v4_2 = ((String) v0_6.next());
                v1_1.a = v0_6;
                v1_1.b = v4_2;
                v1_1.e = 1;
                Object v8_6 = com.yunke.helper.script.util.TiktokScriptUtil.a.k(v4_2, v1_1);
                if (v8_6 != v3_0) {
                    v8_1 = v0_6;
                    v0_3 = v8_6;
                    StringBuilder v0_10 = ((com.yunke.rpa.uni.UiObject) v0_3);
                    if (v0_10 != null) {
                        com.yunke.rpa.uni.UiObject.u(v0_10, 0, 0, 2, 0);
                        StringBuilder v0_12 = new StringBuilder();
                        v0_12.append("checkPopup---------关闭弹窗");
                        v0_12.append(v4_2);
                        com.yunke.util.j.c("AutoTaskQueueService", v0_12.toString());
                        v1_1.a = v8_1;
                        v1_1.b = v4_2;
                        v1_1.e = 2;
                        if (kotlinx.coroutines.DelayKt.delay(50, v1_1) == v3_0) {
                        }
                    } else {
                        v0_6 = v8_1;
                        Object v8_4 = new StringBuilder();
                        v8_4.append("checkPopup---------查询弹窗");
                        v8_4.append(v4_2);
                        com.yunke.util.j.c("AutoTaskQueueService", v8_4.toString());
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_2 = ((String) v1_1.b);
                v8_1 = ((java.util.Iterator) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
            } else {
                if (v4_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v4_2 = ((String) v1_1.b);
                    v8_1 = ((java.util.Iterator) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                }
            }
        }
        return v3_0;
    }

    public final boolean f(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "name");
        String v0_1 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_0 = com.yunke.rpa.uni.BySelector.Q(v0_1.q("android.widget.ImageView").v(p7), 0, 1, 0);
        if (v1_0 == null) {
            this.g(p7);
        } else {
            com.yunke.rpa.uni.UiObject v2_2 = v0_1.q("android.widget.TextView").o0("选择要使用的应用").P(1000);
            int v7_4 = v0_1.q("android.widget.TextView").o0("使用主应用打开").P(1000);
            if ((v2_2 != null) || (v7_4 != 0)) {
                v1_0.q0();
                return 1;
            }
        }
        return 0;
    }

    public final void h()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        if (v0.S0("想要打开").m("TextView").P(100) != null) {
            int v1_11 = v0.R0("允许").m("Button").P(500);
            if (v1_11 != 0) {
                com.yunke.util.j.d("-----允许");
                com.yunke.rpa.uni.UiObject.u(v1_11, 0, 0, 2, 0);
                v0.P0(2000);
            }
            int v18;
            int v1_15 = v0.R0("始终打开").P(500);
            if (v1_15 == 0) {
                v18 = "Button";
            } else {
                com.yunke.util.j.d("-----始终打开");
                int v3_1 = v1_15.l();
                v18 = "Button";
                com.yunke.rpa.api.By.t0(v0, v3_1.centerX(), v3_1.centerY(), 0, 0, 8, 0);
                v0.P0(2000);
            }
            int v2_6 = v0.R0("打开").P(500);
            if (v2_6 != 0) {
                com.yunke.util.j.d("-----打开");
                com.yunke.rpa.uni.UiObject.u(v2_6, 0, 0, 2, 0);
                v0.P0(2000);
            }
            int v2_9 = v0.R0("以后再说").P(500);
            if (v2_9 != 0) {
                com.yunke.util.j.d("-----以后再说");
                com.yunke.rpa.uni.UiObject.u(v2_9, 0, 0, 2, 0);
                v0.P0(2000);
            }
            int v1_22 = v0.S0("打开").m(v18).P(500);
            if (v1_22 != 0) {
                com.yunke.util.j.d("-----始终打开");
                int v2_10 = v1_22.l();
                com.yunke.rpa.api.By.t0(v0, v2_10.centerX(), v2_10.centerY(), 0, 0, 8, 0);
                v0.P0(2000);
            }
        }
        int v1_1 = v0.R0("以后再说").P(500);
        if (v1_1 != 0) {
            com.yunke.util.j.d("-----以后再说");
            com.yunke.rpa.uni.UiObject.u(v1_1, 0, 0, 2, 0);
            v0.P0(2000);
        }
        int v1_4 = v0.R0("始终允许").P(500);
        if (v1_4 != 0) {
            com.yunke.util.j.d("-----始终允许");
            com.yunke.rpa.uni.UiObject.u(v1_4, 0, 0, 2, 0);
            v0.P0(2000);
        }
        int v1_7 = v0.R0("关闭").P(500);
        if (v1_7 != 0) {
            com.yunke.util.j.d("-----关闭");
            com.yunke.rpa.uni.UiObject.u(v1_7, 0, 0, 2, 0);
            v0.P0(2000);
        }
        return;
    }

    public final Object i(kotlin.coroutines.Continuation p23)
    {
        String v1_1;
        if (!(p23 instanceof com.yunke.helper.script.util.TiktokScriptUtil$b)) {
            v1_1 = new com.yunke.helper.script.util.TiktokScriptUtil$b(this, p23);
        } else {
            v1_1 = ((com.yunke.helper.script.util.TiktokScriptUtil$b) p23);
            com.yunke.helper.script.util.TiktokScriptUtil v2_2 = ((com.yunke.helper.script.util.TiktokScriptUtil$b) p23).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.TiktokScriptUtil$b) p23).c = (v2_2 - -2147483648);
            }
        }
        kotlin.Unit v0_4 = v1_1.a;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_4);
                kotlin.Unit v0_41 = com.yunke.rpa.api.By.a.S0("想要打开").m("TextView");
                v1_1.c = 1;
                v0_4 = v0_41.l0(100, v1_1);
                if (v0_4 != v3_0) {
                    if (((com.yunke.rpa.uni.UiObject) v0_4) == null) {
                        kotlin.Unit v0_21 = com.yunke.rpa.api.By.a.R0("以后再说");
                        v1_1.c = 12;
                        v0_4 = v0_21.l0(500, v1_1);
                        if (v0_4 != v3_0) {
                            kotlin.Unit v0_22 = ((com.yunke.rpa.uni.UiObject) v0_4);
                            if (v0_22 == null) {
                                kotlin.Unit v0_26 = com.yunke.rpa.api.By.a.R0("始终允许");
                                v1_1.c = 14;
                                v0_4 = v0_26.l0(500, v1_1);
                                if (v0_4 != v3_0) {
                                    kotlin.Unit v0_27 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                    if (v0_27 == null) {
                                        kotlin.Unit v0_31 = com.yunke.rpa.api.By.a.R0("关闭");
                                        v1_1.c = 16;
                                        v0_4 = v0_31.l0(500, v1_1);
                                        if (v0_4 != v3_0) {
                                            kotlin.Unit v0_32 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                            if (v0_32 == null) {
                                                return kotlin.Unit.INSTANCE;
                                            } else {
                                                com.yunke.util.j.d("-----关闭");
                                                com.yunke.rpa.uni.UiObject.u(v0_32, 0, 0, 2, 0);
                                                v1_1.c = 17;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                                    return kotlin.Unit.INSTANCE;
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                        com.yunke.util.j.d("-----始终允许");
                                        com.yunke.rpa.uni.UiObject.u(v0_27, 0, 0, 2, 0);
                                        v1_1.c = 15;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                com.yunke.util.j.d("-----以后再说");
                                com.yunke.rpa.uni.UiObject.u(v0_22, 0, 0, 2, 0);
                                v1_1.c = 13;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                        kotlin.Unit v0_45 = com.yunke.rpa.api.By.a.R0("允许").m("Button");
                        v1_1.c = 2;
                        v0_4 = v0_45.l0(500, v1_1);
                        if (v0_4 != v3_0) {
                            kotlin.Unit v0_46 = ((com.yunke.rpa.uni.UiObject) v0_4);
                            if (v0_46 == null) {
                                kotlin.Unit v0_50 = com.yunke.rpa.api.By.a.R0("始终打开");
                                v1_1.c = 4;
                                v0_4 = v0_50.l0(500, v1_1);
                                if (v0_4 != v3_0) {
                                    kotlin.Unit v0_51 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                    if (v0_51 == null) {
                                        kotlin.Unit v0_3 = com.yunke.rpa.api.By.a.R0("打开");
                                        v1_1.c = 6;
                                        v0_4 = v0_3.l0(500, v1_1);
                                        if (v0_4 != v3_0) {
                                            kotlin.Unit v0_5 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                            if (v0_5 == null) {
                                                kotlin.Unit v0_9 = com.yunke.rpa.api.By.a.R0("以后再说");
                                                v1_1.c = 8;
                                                v0_4 = v0_9.l0(500, v1_1);
                                                if (v0_4 != v3_0) {
                                                    kotlin.Unit v0_10 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                                    if (v0_10 == null) {
                                                        kotlin.Unit v0_15 = com.yunke.rpa.api.By.a.S0("打开").m("Button");
                                                        v1_1.c = 10;
                                                        v0_4 = v0_15.l0(500, v1_1);
                                                        if (v0_4 != v3_0) {
                                                            kotlin.Unit v0_16 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                                            if (v0_16 == null) {
                                                            } else {
                                                                com.yunke.util.j.d("-----始终打开");
                                                                kotlin.Unit v0_17 = v0_16.l();
                                                                com.yunke.rpa.api.By.t0(com.yunke.rpa.api.By.a, v0_17.centerX(), v0_17.centerY(), 0, 0, 8, 0);
                                                                v1_1.c = 11;
                                                                if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                                                } else {
                                                                }
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        com.yunke.util.j.d("-----以后再说");
                                                        com.yunke.rpa.uni.UiObject.u(v0_10, 0, 0, 2, 0);
                                                        v1_1.c = 9;
                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            } else {
                                                com.yunke.util.j.d("-----打开");
                                                com.yunke.rpa.uni.UiObject.u(v0_5, 0, 0, 2, 0);
                                                v1_1.c = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                        com.yunke.util.j.d("-----始终打开");
                                        com.yunke.rpa.uni.UiObject.u(v0_51, 0, 0, 2, 0);
                                        v1_1.c = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                com.yunke.util.j.d("-----允许");
                                com.yunke.rpa.uni.UiObject.u(v0_46, 0, 0, 2, 0);
                                v1_1.c = 3;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v0_4);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public final void l(com.yunke.rpa.uni.UiObject p10, long p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "uiObject");
        android.graphics.Rect v10_1 = p10.l();
        com.yunke.rpa.api.By.w0(com.yunke.rpa.api.By.a, v10_1.centerX(), v10_1.centerY(), p11, 0, 0, 16, 0);
        return;
    }

    public final Object m(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.util.TiktokScriptUtil$d)) {
            v0_2 = new com.yunke.helper.script.util.TiktokScriptUtil$d(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.util.TiktokScriptUtil$d) p8);
            Object v1_2 = ((com.yunke.helper.script.util.TiktokScriptUtil$d) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.TiktokScriptUtil$d) p8).c = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            kotlin.Unit v8_4 = com.yunke.rpa.api.By.a.S0("观看时间满").w0(1);
            v0_2.c = 1;
            v8_1 = v8_4.l0(1000, v0_2);
            if (v8_1 != v1_1) {
                if (((com.yunke.rpa.uni.UiObject) v8_1) != null) {
                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                    v0_2.c = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v1_1) {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final boolean n()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_1 = com.yunke.rpa.uni.BySelector.Q(v0_0.R0("首页").d0("com.ss.android.ugc.aweme").m("TextView"), 0, 1, 0);
        int v0_4 = com.yunke.rpa.uni.BySelector.Q(v0_0.x0("com.ss.android.ugc.aweme").m("ImageView").v("拍摄，按钮"), 0, 1, 0);
        if ((v1_1 == null) || (v0_4 == 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final Object o(kotlin.coroutines.Continuation p11)
    {
        IllegalStateException v0_3;
        if (!(p11 instanceof com.yunke.helper.script.util.TiktokScriptUtil$e)) {
            v0_3 = new com.yunke.helper.script.util.TiktokScriptUtil$e(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.util.TiktokScriptUtil$e) p11);
            Object v1_5 = ((com.yunke.helper.script.util.TiktokScriptUtil$e) p11).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.TiktokScriptUtil$e) p11).d = (v1_5 - -2147483648);
            }
        }
        IllegalStateException v0_4;
        com.yunke.helper.script.util.TiktokScriptUtil$e v4 = v0_3;
        Boolean v11_1 = v4.b;
        IllegalStateException v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = v4.d;
        int v9 = 1;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            Object v1_4 = com.yunke.rpa.api.By.a.R0("首页").d0("com.ss.android.ugc.aweme").m("TextView");
            v4.d = 1;
            v11_1 = com.yunke.rpa.uni.BySelector.m0(v1_4, 0, v4, 1, 0);
            if (v11_1 != v0_1) {
                Boolean v11_5 = ((com.yunke.rpa.uni.UiObject) v11_1);
                Object v1_9 = com.yunke.rpa.api.By.a.x0("com.ss.android.ugc.aweme").m("ImageView").v("拍摄，按钮");
                v4.a = v11_5;
                v4.d = 2;
                Object v1_10 = com.yunke.rpa.uni.BySelector.m0(v1_9, 0, v4, 1, 0);
                if (v1_10 != v0_1) {
                    v0_4 = v11_5;
                    v11_1 = v1_10;
                } else {
                    return v0_1;
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_4 = ((com.yunke.rpa.uni.UiObject) v4.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                }
            }
        }
        if ((v0_4 == null) || (((com.yunke.rpa.uni.UiObject) v11_1) == null)) {
            v9 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v9);
    }

    public final boolean p()
    {
        if (!this.n()) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回抖音首页，请勿操作");
            int v3_0 = 0;
            while (v3_0 <= 15) {
                if (!com.yunke.helper.script.Script.a.h()) {
                    if (!this.n()) {
                        if ((v3_0 == 8) || (v3_0 == 13)) {
                            com.yunke.util.LogUtils.a.c("---Retry opening WeChat---");
                            com.yunke.helper.utils.AppUtils.a.n("com.ss.android.ugc.aweme");
                            com.yunke.rpa.api.By.a.P0(2000);
                            this.h();
                        } else {
                            com.yunke.util.LogUtils v4_9 = com.yunke.util.LogUtils.a;
                            v4_9.c("---开始返回首页---");
                            com.yunke.rpa.api.By v7_3 = com.yunke.rpa.api.By.a;
                            String v8_3 = v7_3.z("关闭").w0(1).P(500);
                            if (v8_3 == null) {
                                com.yunke.rpa.api.By.h(v7_3, 0, 0, 2, 0);
                            } else {
                                com.yunke.rpa.uni.UiObject.s0(v8_3, 0, 0, 2, 0);
                                v4_9.c("---点击关闭---");
                            }
                            v7_3.P0(2000);
                        }
                        v3_0++;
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

    public final boolean q(com.yunke.repository.db.table.AppInstanceModel p10)
    {
        if (!this.n()) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回抖音首页，请勿操作");
            int v3_0 = 0;
            while (v3_0 <= 15) {
                if (!com.yunke.helper.script.Script.a.h()) {
                    if (!this.n()) {
                        if ((v3_0 == 8) || (v3_0 == 13)) {
                            com.yunke.util.LogUtils.a.c("---Retry opening WeChat---");
                            com.yunke.helper.utils.AppUtils.a.n("com.ss.android.ugc.aweme");
                            if (p10 != null) {
                                com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("抖音", p10.getIndex());
                            }
                            com.yunke.rpa.api.By.a.P0(2000);
                            this.h();
                        } else {
                            com.yunke.util.LogUtils.a.c("---开始返回首页---");
                            com.yunke.rpa.api.By v4_11 = com.yunke.rpa.api.By.a;
                            com.yunke.rpa.api.By.h(v4_11, 0, 0, 2, 0);
                            v4_11.P0(2000);
                        }
                        v3_0++;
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

    public final Object s(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.script.util.TiktokScriptUtil$f)) {
            v0_3 = new com.yunke.helper.script.util.TiktokScriptUtil$f(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.util.TiktokScriptUtil$f) p13);
            Object v1_2 = ((com.yunke.helper.script.util.TiktokScriptUtil$f) p13).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.TiktokScriptUtil$f) p13).e = (v1_2 - -2147483648);
            }
        }
        int v9_1;
        int v2_0;
        int v2_3;
        Object v13_6 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_3.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_6);
                v0_3.a = this;
                v0_3.e = 1;
                v13_6 = this.o(v0_3);
                if (v13_6 != v1_1) {
                    v2_3 = this;
                    if (!((Boolean) v13_6).booleanValue()) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回抖音首页，请勿操作");
                        v9_1 = v2_3;
                        v2_0 = 0;
                        if (v2_0 > 15) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        } else {
                            if (!com.yunke.helper.script.Script.a.h()) {
                                v0_3.a = v9_1;
                                v0_3.b = v2_0;
                                v0_3.e = 2;
                                v13_6 = v9_1.o(v0_3);
                                if (v13_6 != v1_1) {
                                    if (!((Boolean) v13_6).booleanValue()) {
                                        if ((v2_0 == 8) || (v2_0 == 13)) {
                                            com.yunke.util.LogUtils.a.c("---Retry opening WeChat---");
                                            com.yunke.helper.utils.AppUtils.a.n("com.ss.android.ugc.aweme");
                                            v0_3.a = v9_1;
                                            v0_3.b = v2_0;
                                            v0_3.e = 3;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) != v1_1) {
                                                v0_3.a = v9_1;
                                                v0_3.b = v2_0;
                                                v0_3.e = 4;
                                                if (v9_1.i(v0_3) != v1_1) {
                                                    v2_0++;
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            com.yunke.util.LogUtils.a.c("---开始返回首页---");
                                            Object v13_5 = com.yunke.rpa.api.By.a.z("关闭").w0(1);
                                            v0_3.a = v9_1;
                                            v0_3.b = v2_0;
                                            v0_3.e = 5;
                                            v13_6 = v13_5.l0(500, v0_3);
                                            if (v13_6 != v1_1) {
                                                Object v13_7 = ((com.yunke.rpa.uni.UiObject) v13_6);
                                                if (v13_7 == null) {
                                                    kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0));
                                                } else {
                                                    com.yunke.rpa.uni.UiObject.s0(v13_7, 0, 0, 2, 0);
                                                    com.yunke.util.LogUtils.a.c("---点击关闭---");
                                                }
                                                v0_3.a = v9_1;
                                                v0_3.b = v2_0;
                                                v0_3.e = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) != v1_1) {
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                        com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                    }
                                } else {
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                            }
                        }
                    } else {
                        com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                }
            case 1:
                v2_3 = ((com.yunke.helper.script.util.TiktokScriptUtil) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v13_6);
                break;
            case 2:
                v2_0 = v0_3.b;
                v9_1 = ((com.yunke.helper.script.util.TiktokScriptUtil) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v13_6);
                break;
            case 3:
                v2_0 = v0_3.b;
                v9_1 = ((com.yunke.helper.script.util.TiktokScriptUtil) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v13_6);
                break;
            case 4:
            case 6:
                v2_0 = v0_3.b;
                v9_1 = ((com.yunke.helper.script.util.TiktokScriptUtil) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v13_6);
                break;
            case 5:
                v2_0 = v0_3.b;
                v9_1 = ((com.yunke.helper.script.util.TiktokScriptUtil) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v13_6);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public final boolean t()
    {
        int v1_0 = 0;
        int v2_0 = 0;
        int v3 = 0;
        while (v1_0 <= 10) {
            long v4_0 = com.yunke.util.LogUtils.a;
            android.view.accessibility.AccessibilityNodeInfo v5_1 = new StringBuilder();
            v5_1.append("---scrollRightFindTik--");
            v5_1.append(v1_0);
            v4_0.c(v5_1.toString());
            com.yunke.rpa.api.By v6_1 = com.yunke.rpa.api.By.a;
            android.view.accessibility.AccessibilityNodeInfo v5_7 = com.yunke.rpa.uni.BySelector.Q(v6_1.q("android.widget.TextView").n0("抖音").w0(1), 0, 1, 0);
            if (v5_7 == null) {
                int v7_1;
                v4_0.c("---当前页面没有抖音---");
                android.view.accessibility.AccessibilityNodeInfo v5_9 = com.yunke.helper.accessibility.n.T("抖音");
                if (v5_9 == null) {
                    v7_1 = 0;
                } else {
                    v7_1 = 1;
                }
                int v9_1 = v5_9.isVisibleToUser();
                int v10_1 = new StringBuilder();
                v10_1.append("--startWith != null--");
                v10_1.append(v7_1);
                v10_1.append("--isVisibleToUser--");
                v10_1.append(v9_1);
                v4_0.c(v10_1.toString());
                if ((v5_9.isVisibleToUser()) && (v2_0 == 0)) {
                    v3 = v1_0;
                    v2_0 = 1;
                }
                int v8_1 = (com.blankj.utilcode.util.g1.c() / 2);
                com.yunke.rpa.api.By.I0(v6_1, 100, v8_1, (com.blankj.utilcode.util.g1.d() + -300), v8_1, 300, 0, 0, 64, 0);
                v6_1.P0(1000);
                v6_1.F0();
                v1_0++;
            } else {
                boolean v0_3 = v5_7.isLongClickable();
                int v1_4 = new StringBuilder();
                v1_4.append("--it.isLongClickable--");
                v1_4.append(v0_3);
                v4_0.c(v1_4.toString());
                com.yunke.helper.script.util.TiktokScriptUtil.a.l(v5_7, 1200);
                return 1;
            }
        }
        if (v2_0 == 0) {
            return 0;
        } else {
            this.v();
            com.yunke.rpa.api.By.a.P0(2000);
            return this.u(v3);
        }
    }

    public final boolean u(int p13)
    {
        com.yunke.util.LogUtils.a.c("---scrollToPage--");
        while (p13 > 0) {
            long v3_1 = (com.blankj.utilcode.util.g1.c() / 2);
            int v1_2 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.api.By.I0(v1_2, (com.blankj.utilcode.util.g1.d() + -300), v3_1, 100, v3_1, 300, 0, 0, 64, 0);
            v1_2.P0(1000);
            p13--;
        }
        int v13_4 = com.yunke.helper.accessibility.n.T("抖音");
        if (v13_4 == 0) {
            return 0;
        } else {
            int v13_1 = com.yunke.helper.accessibility.n.j0(v13_4);
            com.yunke.rpa.api.By.w0(com.yunke.rpa.api.By.a, v13_1.centerX(), v13_1.centerY(), 1000, 0, 0, 16, 0);
            return 1;
        }
    }

    public final void v()
    {
        int v0 = 0;
        String v1_0 = "";
        while (v0 <= 10) {
            String v2_1 = com.yunke.util.LogUtils.a;
            com.yunke.rpa.uni.UiObject v3_7 = new StringBuilder();
            v3_7.append("---count--");
            v3_7.append(v0);
            v2_1.c(v3_7.toString());
            String v6_0 = (com.blankj.utilcode.util.g1.c() / 2);
            String v4_0 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.api.By.I0(v4_0, (com.blankj.utilcode.util.g1.d() + -300), v6_0, 100, v6_0, 300, 0, 0, 64, 0);
            v4_0.P0(500);
            com.yunke.rpa.uni.UiObject v3_5 = com.yunke.rpa.uni.BySelector.Q(v4_0.q("TextView"), 0, 1, 0);
            if (v3_5 != null) {
                String v4_2 = v3_5.getText();
                if ((v4_2 != null) && (v4_2.length() != 0)) {
                    String v4_5 = new StringBuilder();
                    v4_5.append("--firstText:");
                    v4_5.append(v1_0);
                    v2_1.c(v4_5.toString());
                    String v4_7 = v3_5.getText();
                    StringBuilder v5_4 = new StringBuilder();
                    v5_4.append("--第一个字体:");
                    v5_4.append(v4_7);
                    v2_1.c(v5_4.toString());
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v1_0, String.valueOf(v3_5.getText()))) {
                        break;
                    }
                    v1_0 = String.valueOf(v3_5.getText());
                }
            }
            v0++;
        }
        return;
    }

    public final boolean w()
    {
        boolean v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(1000);
        com.yunke.rpa.uni.UiObject v4_0 = v0_0.q("TextView").n0("私信").r(1).P(1000);
        if (v4_0 == null) {
            v4_0 = v0_0.q("TextView").n0("发私信").r(1).P(1000);
        }
        if (v4_0 == null) {
            v4_0 = v0_0.q("TextView").v("私信").r(1).P(1000);
        }
        com.yunke.helper.script.Script v5_0 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v5_0.n(), "没找到私信按钮");
        if (v4_0 == null) {
            com.yunke.rpa.uni.UiObject v4_13 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("android.view.ViewGroup").v("更多").r(1), 0, 1, 0);
            if (v4_13 == null) {
                v4_13 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("ImageView").v("更多").r(1), 0, 1, 0);
            }
            if (v4_13 == null) {
                v4_13 = com.yunke.rpa.uni.BySelector.Q(v0_0.z("更多").r(1), 0, 1, 0);
                if (v4_13 == null) {
                    return 0;
                }
            }
            com.yunke.util.j.a(v5_0.n(), "找到更多按钮");
            com.yunke.rpa.uni.UiObject.s0(v4_13, 0, 0, 2, 0);
            v0_0.P0(2000);
            if (v0_0.q("TextView").r0("抖音号").P(2000) != null) {
                com.yunke.util.j.a(v5_0.n(), "找到抖音号");
            }
            v4_0 = v0_0.q("TextView").n0("发私信").r(1).P(1000);
            if (v4_0 == null) {
                v4_0 = v0_0.q("android.widget.TextView").n0("发私信").P(1000);
            }
        }
        String v1_1;
        boolean v0_3 = v5_0.n();
        if (v4_0 != null) {
            v1_1 = 0;
        } else {
            v1_1 = 1;
        }
        String v2_1 = new StringBuilder();
        v2_1.append("私信按钮");
        v2_1.append(v1_1);
        com.yunke.util.j.a(v0_3, v2_1.toString());
        if (v4_0 != null) {
            if ((!v4_0.isClickable()) || (!v4_0.isEnabled())) {
                com.yunke.rpa.uni.UiObject.s0(v4_0, 0, 0, 2, 0);
            } else {
                boolean v0_6 = com.yunke.rpa.uni.UiObject.u(v4_0, 0, 0, 2, 0);
                com.yunke.util.j.a(v5_0.n(), "privateLetterNode =click");
                if (!v0_6) {
                    return 0;
                }
            }
            return 1;
        } else {
            return 0;
        }
    }

    public final Object x(kotlin.coroutines.Continuation p17)
    {
        String v1_1;
        if (!(p17 instanceof com.yunke.helper.script.util.TiktokScriptUtil$g)) {
            v1_1 = new com.yunke.helper.script.util.TiktokScriptUtil$g(this, p17);
        } else {
            v1_1 = ((com.yunke.helper.script.util.TiktokScriptUtil$g) p17);
            com.yunke.helper.script.util.TiktokScriptUtil v2_2 = ((com.yunke.helper.script.util.TiktokScriptUtil$g) p17).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.TiktokScriptUtil$g) p17).c = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.TiktokScriptUtil$g v6 = v1_1;
        String v3_16;
        String v3_3;
        String v3_13;
        String v3_4;
        String v3_9;
        String v3_23;
        Boolean v0_5;
        String v3_15;
        Boolean v0_10;
        Boolean v0_6 = v6.a;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_6);
                v6.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_2) {
                    Boolean v0_25 = com.yunke.rpa.api.By.a.q("TextView").n0("私信").r(1);
                    v6.c = 2;
                    v0_6 = v0_25.l0(1000, v6);
                    if (v0_6 != v1_2) {
                        v0_10 = ((com.yunke.rpa.uni.UiObject) v0_6);
                        if (v0_10 != null) {
                            if (v0_10 != null) {
                                long v4_0;
                                String v3_0 = com.yunke.helper.script.Script.a.n();
                                if (v0_10 != null) {
                                    v4_0 = 0;
                                } else {
                                    v4_0 = 1;
                                }
                                int v7_1 = new StringBuilder();
                                v7_1.append("私信按钮");
                                v7_1.append(v4_0);
                                com.yunke.util.j.a(v3_0, v7_1.toString());
                                if (v0_10 != null) {
                                } else {
                                    String v3_2 = com.yunke.rpa.api.By.a.q("android.view.ViewGroup").v("更多").r(1);
                                    v6.c = 5;
                                    v0_5 = "TextView";
                                    v3_3 = com.yunke.rpa.uni.BySelector.m0(v3_2, 0, v6, 1, 0);
                                    if (v3_3 != v1_2) {
                                        v3_4 = ((com.yunke.rpa.uni.UiObject) v3_3);
                                        if (v3_4 != null) {
                                            if (v3_4 != null) {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到更多按钮");
                                                com.yunke.rpa.uni.UiObject.s0(v3_4, 0, 0, 2, 0);
                                                v6.c = 8;
                                                v3_15 = 2000;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                                    StringBuilder v5_4 = com.yunke.rpa.api.By.a.q(v0_5).r0("抖音号");
                                                    v6.c = 9;
                                                    v3_16 = v5_4.l0(v3_15, v6);
                                                    if (v3_16 != v1_2) {
                                                        if (((com.yunke.rpa.uni.UiObject) v3_16) != null) {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到抖音号");
                                                        }
                                                        Boolean v0_9 = com.yunke.rpa.api.By.a.q(v0_5).n0("发私信").r(1);
                                                        v6.c = 10;
                                                        v3_23 = 1000;
                                                        v0_6 = v0_9.l0(1000, v6);
                                                        if (v0_6 != v1_2) {
                                                            v0_10 = ((com.yunke.rpa.uni.UiObject) v0_6);
                                                            if (v0_10 != null) {
                                                            } else {
                                                                Boolean v0_13 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发私信");
                                                                v6.c = 11;
                                                                v0_6 = v0_13.l0(v3_23, v6);
                                                                if (v0_6 != v1_2) {
                                                                    v0_10 = ((com.yunke.rpa.uni.UiObject) v0_6);
                                                                } else {
                                                                    return v1_2;
                                                                }
                                                            }
                                                        } else {
                                                            return v1_2;
                                                        }
                                                    } else {
                                                        return v1_2;
                                                    }
                                                } else {
                                                    return v1_2;
                                                }
                                            } else {
                                                String v3_12 = com.yunke.rpa.api.By.a.z("更多").r(1);
                                                v6.c = 7;
                                                v3_13 = com.yunke.rpa.uni.BySelector.m0(v3_12, 0, v6, 1, 0);
                                                if (v3_13 != v1_2) {
                                                    v3_4 = ((com.yunke.rpa.uni.UiObject) v3_13);
                                                    if (v3_4 != null) {
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                    }
                                                } else {
                                                    return v1_2;
                                                }
                                            }
                                        } else {
                                            String v3_8 = com.yunke.rpa.api.By.a.q("ImageView").v("更多").r(1);
                                            v6.c = 6;
                                            v3_9 = com.yunke.rpa.uni.BySelector.m0(v3_8, 0, v6, 1, 0);
                                            if (v3_9 != v1_2) {
                                                v3_4 = ((com.yunke.rpa.uni.UiObject) v3_9);
                                            } else {
                                                return v1_2;
                                            }
                                        }
                                    } else {
                                        return v1_2;
                                    }
                                }
                            } else {
                                Boolean v0_33 = com.yunke.rpa.api.By.a.q("TextView").v("私信").r(1);
                                v6.c = 4;
                                v0_6 = v0_33.l0(1000, v6);
                                if (v0_6 != v1_2) {
                                    v0_10 = ((com.yunke.rpa.uni.UiObject) v0_6);
                                } else {
                                    return v1_2;
                                }
                            }
                        } else {
                            Boolean v0_29 = com.yunke.rpa.api.By.a.q("TextView").n0("发私信").r(1);
                            v6.c = 3;
                            v0_6 = v0_29.l0(1000, v6);
                            if (v0_6 != v1_2) {
                                v0_10 = ((com.yunke.rpa.uni.UiObject) v0_6);
                            } else {
                                return v1_2;
                            }
                        }
                    } else {
                        return v1_2;
                    }
                } else {
                    return v1_2;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_6);
                v3_3 = v0_6;
                v0_5 = "TextView";
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_6);
                v3_9 = v0_6;
                v0_5 = "TextView";
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_6);
                v3_13 = v0_6;
                v0_5 = "TextView";
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_6);
                v0_5 = "TextView";
                v3_15 = 2000;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_6);
                v3_16 = v0_6;
                v0_5 = "TextView";
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_6);
                v3_23 = 1000;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_6);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        long v4_12;
        String v1_3 = com.yunke.helper.script.Script.a;
        String v3_24 = v1_3.n();
        if (v0_10 != null) {
            v4_12 = 0;
        } else {
            v4_12 = 1;
        }
        StringBuilder v5_8 = new StringBuilder();
        v5_8.append("私信按钮");
        v5_8.append(v4_12);
        com.yunke.util.j.a(v3_24, v5_8.toString());
        if (v0_10 != null) {
            if ((!v0_10.isClickable()) || (!v0_10.isEnabled())) {
                com.yunke.rpa.uni.UiObject.s0(v0_10, 0, 0, 2, 0);
            } else {
                Boolean v0_14 = v0_10.s();
                com.yunke.util.j.a(v1_3.n(), "privateLetterNode =click");
                if (v0_14 == null) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }
}
