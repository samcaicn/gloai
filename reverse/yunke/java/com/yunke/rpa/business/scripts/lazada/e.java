package com.yunke.rpa.business.scripts.lazada;
public final class e {
    public static final com.yunke.rpa.business.scripts.lazada.e a;
    public static volatile boolean b;
    public static boolean c;
    public static com.yunke.rpa.business.scripts.lazada.a d;
    public static com.yunke.rpa.business.scripts.lazada.c e;
    public static Long f;
    public static String g;
    public static kotlinx.coroutines.u1 h;
    public static final kotlin.collections.ArrayDeque i;
    public static boolean j;

    static e()
    {
        com.yunke.rpa.business.scripts.lazada.e.a = new com.yunke.rpa.business.scripts.lazada.e();
        com.yunke.rpa.business.scripts.lazada.e.i = new kotlin.collections.ArrayDeque();
        return;
    }

    public e()
    {
        return;
    }

    public static void b()
    {
        com.yunke.rpa.business.scripts.lazada.e.e = 0;
        com.yunke.rpa.business.scripts.lazada.e.c = 0;
        com.yunke.rpa.business.scripts.lazada.e.f = 0;
        com.yunke.rpa.business.scripts.lazada.e.g = 0;
        com.yunke.rpa.business.scripts.lazada.e.i.clear();
        com.yunke.rpa.business.scripts.lazada.e.b = 0;
        kotlinx.coroutines.u1 v1_1 = com.yunke.rpa.business.scripts.lazada.e.h;
        if (v1_1 != null) {
            kotlinx.coroutines.u1$a.b(v1_1, 0, 1, 0);
        }
        com.yunke.rpa.business.scripts.lazada.e.h = 0;
        com.yunke.rpa.business.scripts.lazada.e.g();
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
        return;
    }

    public static void c(j4.a p10, j4.a p11)
    {
        Object[] v1_0 = com.yunke.rpa.business.scripts.lazada.e.c;
        if (v1_0 == null) {
            v1_0 = com.yunke.rpa.business.scripts.lazada.e.b;
            if (v1_0 != null) {
                com.yunke.rpa.business.scripts.lazada.e.c = 1;
                com.yunke.rpa.business.d.a();
                String v2_5 = com.yunke.rpa.business.scripts.lazada.e.h;
                if (v2_5 != null) {
                    kotlinx.coroutines.u1$a.b(v2_5, 0, 1, 0);
                }
                com.yunke.rpa.business.scripts.lazada.e.h = 0;
                v1_0 = 0;
                String v4_3 = com.yunke.rpa.util.d.c(com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.b);
                int v5_1 = new StringBuilder();
                v5_1.append("stopLive------- AccessibilityService state=");
                v5_1.append(v4_3);
                int v5_2 = new Object[0];
                timber.log.Timber.a.k(v5_1.toString(), v5_2);
                com.yunke.base.YKAppContext.Companion.getContext().getResources();
                String v2_4 = 5;
                while ((v2_4 > null) && (com.yunke.rpa.business.scripts.lazada.e.b)) {
                    String v4_8 = com.yunke.rpa.util.By.a.p(":id/anchor_room_end").s(3000);
                    if (v4_8 != null) {
                        v4_8.clicks();
                        com.yunke.rpa.model.UiObject v8_1 = new Object[0];
                        timber.log.Timber.a.v("lazada").a("点击 关播按钮", v8_1);
                        Thread.sleep(2500);
                        String v4_12 = kotlin.collections.n.e("END");
                        int v5_6 = v4_12.size();
                        int v6_1 = 0;
                        while (v6_1 < v5_6) {
                            com.yunke.rpa.util.By v7_3 = com.yunke.rpa.util.By.a;
                            com.yunke.rpa.model.UiObject v8_4 = com.yunke.rpa.util.By.k(v7_3, ((String) v4_12.get(v6_1)), 0, 2, 0);
                            if (v8_4 == null) {
                                v6_1++;
                            } else {
                                v8_4.click();
                                timber.log.Timber$a v10_3 = timber.log.Timber.a;
                                String v2_6 = v4_12.get(v6_1);
                                Object[] v3_2 = new StringBuilder();
                                v3_2.append("点击【");
                                v3_2.append(v2_6);
                                v3_2.append("】");
                                Object[] v3_4 = new Object[0];
                                v10_3.a(v3_2.toString(), v3_4);
                                v7_3.v(2000);
                                com.yunke.rpa.business.scripts.lazada.e.b = 0;
                                com.yunke.rpa.business.d.h();
                                com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                                Object[] v3_0 = new Object[0];
                                v10_3.k("stopLive", v3_0);
                                if (p11 != null) {
                                    p11.invoke();
                                }
                            }
                        }
                        v2_4--;
                        if (p10 != null) {
                            p10.invoke();
                        }
                    } else {
                        com.yunke.rpa.model.UiObject v8_0 = new Object[0];
                        timber.log.Timber.a.v("lazada").a("未找到 关播按钮", v8_0);
                        Thread.sleep(2500);
                    }
                }
                com.yunke.rpa.business.d.h();
                Object[] v11_2 = new Object[0];
                timber.log.Timber.a.r("关播失败", v11_2);
                return;
            }
        }
        return;
    }

    public static boolean d(j4.l p23, j4.a p24, com.yunke.rpa.business.scripts.lazada.a p25)
    {
        String v2_1;
        com.yunke.rpa.business.scripts.c.c("com.lazada.android");
        String v2_4 = com.yunke.rpa.util.By.a;
        v2_4.v(2000);
        p25.start();
        v2_4.v(6000);
        ((com.yunke.rpa.windows.a1) com.yunke.rpa.windows.a1.a.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("准备进入开播页");
        com.yunke.rpa.util.By v5_7 = v2_4.p(":id/title").F("Account").s(3000);
        if (v5_7 == null) {
            v2_1 = 0;
        } else {
            long v14_6 = new Object[0];
            timber.log.Timber.a.v("lazada").a("点击 Account", v14_6);
            v5_7.clicks();
            v2_4.v(1500);
            v2_1 = kotlin.l.a;
        }
        if (v2_1 != null) {
            String v2_11 = 3;
            com.yunke.rpa.util.By v5_8 = 0;
            while (v2_11 > null) {
                int v16_0 = com.yunke.rpa.util.By.a;
                com.yunke.rpa.util.By v5_9 = com.yunke.rpa.business.scripts.c.c;
                int v18_0 = com.yunke.rpa.business.scripts.c.b;
                v16_0.u((((Number) v5_9.getValue()).intValue() / 2), ((((Number) v18_0.getValue()).intValue() / 2) + 300), (((Number) v5_9.getValue()).intValue() / 2), ((((Number) v18_0.getValue()).intValue() / 2) + -300), 300);
                v5_8 = v16_0.c("android.widget.TextView").L(1).F("LazLive Center").s(1500);
                if (v5_8 != null) {
                    break;
                }
                int v13_5 = new Object[0];
                timber.log.Timber.a.v("lazada").a("未找到 LazLive Center", v13_5);
                v2_11--;
            }
            if (v5_8 != null) {
                kotlin.l v8_7;
                com.yunke.rpa.business.scripts.lazada.b.c();
                String v2_13 = timber.log.Timber.a;
                long v14_8 = new Object[0];
                v2_13.v("lazada").a("点击 LazLive Center", v14_8);
                v5_8.clicks();
                com.yunke.rpa.util.By v5_0 = com.yunke.rpa.util.By.a;
                v5_0.v(5000);
                com.yunke.rpa.business.scripts.lazada.e.g();
                ((com.yunke.rpa.windows.a1) com.yunke.rpa.windows.a1.a.getValue()).getClass();
                com.yunke.rpa.windows.a1.a("准备创建直播");
                kotlin.l v8_6 = v5_0.c("android.widget.TextView").F("Schedule Live").s(2000);
                if (v8_6 == null) {
                    v8_7 = 0;
                } else {
                    long v14_1 = new Object[0];
                    v2_13.v("lazada").a("点击 Schedule Live", v14_1);
                    v8_6.clicks();
                    v5_0.v(3000);
                    v8_7 = kotlin.l.a;
                }
                int v19_0;
                if (v8_7 != null) {
                    v19_0 = 1073741824;
                } else {
                    Object[] v3_0;
                    if (v5_0.p("id/lazada_content").s(2000) == null) {
                        v19_0 = 1073741824;
                        v3_0 = 0;
                    } else {
                        v19_0 = 1073741824;
                        long v14_2 = new Object[0];
                        v2_13.v("lazada").a("点击 Schedule Live坐标", v14_2);
                        v5_0.e((((float) ((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue()) / 1073741824), (((float) ((Number) com.yunke.rpa.business.scripts.c.b.getValue()).intValue()) - com.android.lib.base.utils.j.a(com.yunke.base.YKAppContext.Companion.getContext(), 1110179840)));
                        v5_0.v(3000);
                        v3_0 = kotlin.l.a;
                    }
                    if (v3_0 == null) {
                        if (p23 != null) {
                            p23.invoke("未找到 Schedule Live");
                        }
                        String v2_10 = new Object[0];
                        v2_13.v("lazada").a("未找到 Schedule Live", v2_10);
                        return 0;
                    }
                }
                Object[] v3_11;
                Object[] v3_10 = v5_0.p("start_live_submit").s(1500);
                if (v3_10 == null) {
                    v3_11 = 0;
                } else {
                    kotlin.l v8_14 = new Object[0];
                    v2_13.v("lazada").a("点击 Go Live", v8_14);
                    v3_10.clicks();
                    v5_0.v(7000);
                    v3_11 = kotlin.l.a;
                }
                if (v3_11 == null) {
                    Object[] v3_15;
                    if (v5_0.p("id/lazada_content").s(2000) == null) {
                        v3_15 = 0;
                    } else {
                        String v4_7 = new Object[0];
                        v2_13.v("lazada").a("点击 Go Live坐标", v4_7);
                        v5_0.e((((float) ((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue()) / v19_0), (((float) ((Number) com.yunke.rpa.business.scripts.c.b.getValue()).intValue()) - com.android.lib.base.utils.j.a(com.yunke.base.YKAppContext.Companion.getContext(), 1110179840)));
                        v5_0.v(3000);
                        v3_15 = kotlin.l.a;
                    }
                    if (v3_15 == null) {
                        if (p23 != null) {
                            p23.invoke("未找到 Go Live");
                        }
                        String v2_9 = new Object[0];
                        v2_13.v("lazada").a("未找到 Go Live", v2_9);
                        return 0;
                    }
                }
                Object[] v3_26;
                Object[] v3_25 = v5_0.p("anchor_room_panel").s(1500);
                if (v3_25 == null) {
                    v3_26 = 0;
                } else {
                    float v6_2 = new Object[0];
                    v2_13.v("lazada").a("点击 anchor_room_panel", v6_2);
                    v3_25.clicks();
                    v5_0.v(2500);
                    v3_26 = kotlin.l.a;
                }
                if (v3_26 != null) {
                    kotlin.l v8_19;
                    Object[] v3_30 = v5_0.x("Swap Camera").s(1500);
                    if (v3_30 == null) {
                        v8_19 = 0;
                    } else {
                        float v6_3 = new Object[0];
                        v2_13.v("lazada").a("点击 Swap Camera", v6_3);
                        v3_30.clicks();
                        v5_0.v(2000);
                        Object[] v3_33 = v5_0.x("Livestream Functions").s(1500);
                        if (v3_33 == null) {
                        } else {
                            Object[] v3_34 = v3_33.bounds();
                            v5_0.e(v3_34.exactCenterX(), (((float) v3_34.top) - com.android.lib.base.utils.j.a(com.yunke.base.YKAppContext.Companion.getContext(), 1120403456)));
                            v5_0.v(1500);
                            v8_19 = kotlin.l.a;
                        }
                    }
                    if (v8_19 != null) {
                        com.yunke.rpa.YKRpaService v0_3 = v5_0.p("anchor_room_start").s(1500);
                        if (v0_3 != null) {
                            Object[] v3_38 = new Object[0];
                            v2_13.v("lazada").a("点击 Start", v3_38);
                            v0_3.clicks();
                            v5_0.v(5000);
                        }
                        String v2_3 = com.yunke.rpa.business.scripts.lazada.e.g;
                        if (v2_3 == null) {
                            v2_3 = "";
                        }
                        com.yunke.rpa.business.scripts.lazada.e.e = new com.yunke.rpa.business.scripts.lazada.c(v2_3);
                        com.yunke.rpa.YKRpaService v0_6 = com.yunke.rpa.business.scripts.lazada.e.e;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6);
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.lazada.android", "packageName");
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_6, "delegate");
                        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v0_6;
                        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.lazada.android";
                        com.yunke.rpa.business.scripts.lazada.e.b = 1;
                        com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
                        p24.invoke();
                        com.yunke.rpa.business.scripts.lazada.e.f();
                        return 1;
                    } else {
                        if (p23 != null) {
                            p23.invoke("未找到 Swap Camera");
                        }
                        String v2_7 = new Object[0];
                        v2_13.v("lazada").a("未找到 Swap Camera", v2_7);
                        return 0;
                    }
                } else {
                    if (p23 != null) {
                        p23.invoke("未找到 切换摄像头");
                    }
                    String v2_8 = new Object[0];
                    v2_13.v("lazada").a("未找到 切换摄像头", v2_8);
                    return 0;
                }
            } else {
                if (p23 != null) {
                    p23.invoke("未找到 LazLive Center");
                }
                int v1_6 = new Object[0];
                timber.log.Timber.a.v("lazada").a("未找到 LazLive Center", v1_6);
                return 0;
            }
        } else {
            if (p23 != null) {
                p23.invoke("未找到 Account");
            }
            String v2_12 = new Object[0];
            timber.log.Timber.a.v("lazada").a("未找到 Account", v2_12);
            return 0;
        }
    }

    public static boolean e(String p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "content");
        if (!com.yunke.rpa.business.scripts.lazada.e.c) {
            Object[] v2_3;
            String v0_5 = com.yunke.rpa.util.By.a;
            Object[] v2_2 = v0_5.c("TextView").F("Comment").L(1).s(1000);
            kotlin.l v6 = 0;
            if (v2_2 == null) {
                v2_3 = 0;
            } else {
                StringBuilder v8_1 = timber.log.Timber.a.v("lazada");
                String v9_0 = v2_2.text();
                Object[] v10_1 = new StringBuilder();
                v10_1.append("点击 ");
                v10_1.append(v9_0);
                Object[] v10_2 = new Object[0];
                v8_1.a(v10_1.toString(), v10_2);
                v2_2.clicks();
                v0_5.v(1000);
                v2_3 = kotlin.l.a;
            }
            if (v2_3 != null) {
                timber.log.Timber$a v12_6;
                Object[] v2_7 = v0_5.c("EditText").L(1).s(1000);
                if (v2_7 == null) {
                    v12_6 = 0;
                } else {
                    v2_7.click();
                    if ((p13 != null) && ((p13.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(p13, "null")))) {
                        StringBuilder v8_6 = new StringBuilder();
                        v8_6.append("@");
                        v8_6.append(p13);
                        v8_6.append(" ");
                        v8_6.append(p12);
                        p12 = v8_6.toString();
                    }
                    if (p12.length() > 60) {
                        p12 = p12.substring(0, 60);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p12, "substring(...)");
                    }
                    v2_7.setText(p12);
                    Object[] v13_8 = timber.log.Timber.a.v("lazada");
                    Object[] v2_11 = new StringBuilder();
                    v2_11.append("输入回复");
                    v2_11.append(p12);
                    Object[] v2_12 = new Object[0];
                    v13_8.a(v2_11.toString(), v2_12);
                    v0_5.v(1000);
                    v12_6 = kotlin.l.a;
                }
                if (v12_6 != null) {
                    timber.log.Timber$a v12_10 = v0_5.p(":id/confrim_btn").s(500);
                    if (v12_10 != null) {
                        v12_10.clicks();
                        v6 = kotlin.l.a;
                    }
                    if (v6 != null) {
                        return 1;
                    } else {
                        Object[] v13_1 = new Object[0];
                        timber.log.Timber.a.r("未找到 【发送】", v13_1);
                        return 0;
                    }
                } else {
                    Object[] v13_2 = new Object[0];
                    timber.log.Timber.a.v("lazada").a("未找到 EditText", v13_2);
                    return 0;
                }
            } else {
                Object[] v13_3 = new Object[0];
                timber.log.Timber.a.v("lazada").a("未找到 Comment", v13_3);
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static void f()
    {
        com.yunke.rpa.business.scripts.lazada.e.h = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.lazada.LazadaScript$startFindMessage$1(0), 3, 0);
        return;
    }

    public static void g()
    {
        int v0_0 = com.yunke.rpa.business.scripts.lazada.e.d;
        if (v0_0 != 0) {
            v0_0.b = 1;
            if (!v0_0.isInterrupted()) {
                Thread.interrupted();
            }
        }
        com.yunke.rpa.business.scripts.lazada.e.d = 0;
        return;
    }

    public final Object a(kotlin.coroutines.jvm.internal.ContinuationImpl p7)
    {
        com.yunke.rpa.business.scripts.lazada.LazadaScript$captureLiveData$1 v0_2;
        if (!(p7 instanceof com.yunke.rpa.business.scripts.lazada.LazadaScript$captureLiveData$1)) {
            v0_2 = new com.yunke.rpa.business.scripts.lazada.LazadaScript$captureLiveData$1(this, p7);
        } else {
            v0_2 = ((com.yunke.rpa.business.scripts.lazada.LazadaScript$captureLiveData$1) p7);
            Object v1_2 = ((com.yunke.rpa.business.scripts.lazada.LazadaScript$captureLiveData$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.lazada.LazadaScript$captureLiveData$1) p7).label = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.h0 v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.scripts.lazada.LazadaScript$captureLiveData$4 v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v7_1);
            if (!com.yunke.rpa.business.scripts.lazada.e.j) {
                kotlinx.coroutines.h0 v7_5 = com.yunke.rpa.util.ByKt.a.a("android.widget.TextView").F("Livestream Ended");
                v0_2.L$0 = this;
                v0_2.label = 1;
                v7_1 = v7_5.v(5000, v0_2);
                if (v7_1 != v1_1) {
                    kotlinx.coroutines.h0 v7_7;
                    if (((com.yunke.rpa.model.UiObject) v7_1) == null) {
                        v7_7 = 0;
                    } else {
                        com.yunke.rpa.business.scripts.lazada.LazadaScript$captureLiveData$4 v2_6 = new Object[0];
                        timber.log.Timber.a.v("lazada").a("触发关播页面", v2_6);
                        v7_7 = kotlin.l.a;
                    }
                    if (v7_7 != null) {
                        kotlinx.coroutines.h0 v7_10 = kotlinx.coroutines.x0.b();
                        com.yunke.rpa.business.scripts.lazada.LazadaScript$captureLiveData$4 v2_8 = new com.yunke.rpa.business.scripts.lazada.LazadaScript$captureLiveData$4(0);
                        v0_2.L$0 = 0;
                        v0_2.label = 2;
                        if (kotlinx.coroutines.g.e(v7_10, v2_8, v0_2) == v1_1) {
                            return v1_1;
                        }
                    } else {
                        return kotlin.l.a;
                    }
                }
            } else {
                return kotlin.l.a;
            }
        } else {
            if (v2_0 == 1) {
                kotlin.e.b(v7_1);
            } else {
                if (v2_0 != 2) {
                    Object v6_6 = new IllegalStateException;
                    v6_6("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_6;
                } else {
                    kotlin.e.b(v7_1);
                }
            }
        }
        return kotlin.l.a;
    }
}
