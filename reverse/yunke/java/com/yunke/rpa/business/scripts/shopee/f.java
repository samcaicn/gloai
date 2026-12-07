package com.yunke.rpa.business.scripts.shopee;
public final class f {
    public static final com.yunke.rpa.business.scripts.shopee.f a = None;
    public static String b = "com.shopee.th";
    public static volatile boolean c;
    public static boolean d;
    public static com.yunke.rpa.business.scripts.shopee.a e;
    public static com.yunke.rpa.business.scripts.shopee.d f;
    public static Long g;
    public static String h;
    public static boolean i;
    public static final kotlin.collections.ArrayDeque j;

    static f()
    {
        com.yunke.rpa.business.scripts.shopee.f.a = new com.yunke.rpa.business.scripts.shopee.f();
        com.yunke.rpa.business.scripts.shopee.f.j = new kotlin.collections.ArrayDeque();
        return;
    }

    public f()
    {
        return;
    }

    public static void b()
    {
        com.yunke.rpa.business.scripts.shopee.f.f = 0;
        com.yunke.rpa.business.scripts.shopee.f.d = 0;
        com.yunke.rpa.business.scripts.shopee.f.g = 0;
        com.yunke.rpa.business.scripts.shopee.f.h = 0;
        com.yunke.rpa.business.scripts.shopee.f.j.clear();
        com.yunke.rpa.business.scripts.shopee.f.c = 0;
        com.yunke.rpa.business.scripts.shopee.f.g();
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
        return;
    }

    public static void c(android.view.accessibility.AccessibilityNodeInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "node");
        if ((!com.yunke.rpa.business.scripts.shopee.f.d) && (com.yunke.rpa.business.scripts.shopee.f.c)) {
            if (p3.getChildCount() > 0) {
                com.yunke.rpa.business.scripts.shopee.c.b(p3);
                return;
            } else {
                Object[] v0_1 = new Object[0];
                timber.log.Timber.a.v("shopee").p("评论节点为空，跳过处理", v0_1);
                return;
            }
        } else {
            Object[] v0_3 = new Object[0];
            timber.log.Timber.a.v("shopee").a("直播已停止或未开始，跳过消息处理", v0_3);
            return;
        }
    }

    public static void d(j4.a p11, j4.a p12, j4.p p13)
    {
        int v1_0 = com.yunke.rpa.business.scripts.shopee.f.d;
        if (v1_0 == 0) {
            v1_0 = com.yunke.rpa.business.scripts.shopee.f.c;
            if (v1_0 != 0) {
                com.yunke.rpa.business.scripts.shopee.f.d = 1;
                com.yunke.rpa.business.d.a();
                v1_0 = 0;
                String v3_1 = com.yunke.rpa.util.d.c(com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.b);
                java.util.List v4_3 = new StringBuilder();
                v4_3.append("stopLive------- AccessibilityService state=");
                v4_3.append(v3_1);
                java.util.List v4_4 = new Object[0];
                timber.log.Timber.a.k(v4_3.toString(), v4_4);
                Object[] v2_4 = com.yunke.base.YKAppContext.Companion.getContext().getResources();
                String v3_3 = 5;
                while ((v3_3 > null) && (com.yunke.rpa.business.scripts.shopee.f.c)) {
                    java.util.List v4_8 = com.yunke.rpa.util.By.a.p(":id/iv_page_close").s(3000);
                    if (v4_8 != null) {
                        v4_8.clicks();
                        com.yunke.rpa.model.UiObject v8_1 = new Object[0];
                        timber.log.Timber.a.v("shopee").a("点击 关播按钮", v8_1);
                        Thread.sleep(2500);
                        java.util.List v4_14 = kotlin.collections.o.o(new String[] {v2_4.getString(com.yunke.live.R$string.shopee_end_now), v2_4.getString(com.yunke.live.R$string.shopee_end_now_en)}));
                        int v5_6 = v4_14.size();
                        int v6 = 0;
                        while (v6 < v5_6) {
                            com.yunke.rpa.util.By v7_3 = com.yunke.rpa.util.By.a;
                            com.yunke.rpa.model.UiObject v8_2 = v4_14.get(v6);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "get(...)");
                            com.yunke.rpa.model.UiObject v8_4 = com.yunke.rpa.util.By.k(v7_3, ((String) v8_2), 0, 2, 0);
                            if (v8_4 == null) {
                                v6++;
                            } else {
                                v8_4.click();
                                timber.log.Timber$a v11_4 = timber.log.Timber.a;
                                String v13_5 = v4_14.get(v6);
                                Object[] v2_7 = new StringBuilder();
                                v2_7.append("点击【");
                                v2_7.append(v13_5);
                                v2_7.append("】");
                                Object[] v2_8 = new Object[0];
                                v11_4.a(v2_7.toString(), v2_8);
                                v7_3.v(2000);
                                com.yunke.rpa.business.scripts.shopee.f.c = 0;
                                com.yunke.rpa.business.d.h();
                                com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                                Object[] v2_1 = new Object[0];
                                v11_4.k("stopLive", v2_1);
                                if (p12 != null) {
                                    p12.invoke();
                                }
                            }
                        }
                        v3_3--;
                        if (p11 != null) {
                            p11.invoke();
                        }
                    } else {
                        com.yunke.rpa.model.UiObject v8_0 = new Object[0];
                        timber.log.Timber.a.v("shopee").a("未找到 关播按钮", v8_0);
                        Thread.sleep(2500);
                    }
                }
                com.yunke.rpa.business.d.h();
                Object[] v12_2 = new Object[0];
                timber.log.Timber.a.r("关播失败", v12_2);
                p13.invoke(com.yunke.rpa.business.scripts.shopee.f.b, "关播失败");
                return;
            }
        }
        return;
    }

    public static boolean e(String p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "content");
        if (!com.yunke.rpa.business.scripts.shopee.f.d) {
            Object[] v2_3;
            String v0_5 = com.yunke.rpa.util.By.a;
            Object[] v2_2 = v0_5.c("TextView").F("Comment").L(1).s(1000);
            kotlin.l v6 = 0;
            if (v2_2 == null) {
                v2_3 = 0;
            } else {
                StringBuilder v8_1 = timber.log.Timber.a.v("shopee");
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
                    Object[] v13_8 = timber.log.Timber.a.v("shopee");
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
                    timber.log.Timber.a.v("shopee").a("未找到 EditText", v13_2);
                    return 0;
                }
            } else {
                Object[] v13_3 = new Object[0];
                timber.log.Timber.a.v("shopee").a("未找到 Comment", v13_3);
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean f(String p16, boolean p17, j4.l p18, j4.a p19, com.yunke.rpa.business.scripts.shopee.a p20)
    {
        Object[] v7_9;
        com.yunke.rpa.business.scripts.c.c(com.yunke.rpa.business.scripts.shopee.f.b);
        String v2_9 = com.yunke.rpa.util.By.a;
        v2_9.v(2000);
        p20.start();
        v2_9.v(6000);
        String v5_1 = com.yunke.rpa.windows.a1.a;
        ((com.yunke.rpa.windows.a1) v5_1.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("准备进入开播页");
        Object[] v7_7 = v2_9.c("android.widget.ImageView").i("tab_bar_button_me").s(3000);
        if (v7_7 == null) {
            v7_9 = 0;
        } else {
            timber.log.Timber$a v15_2 = new Object[0];
            timber.log.Timber.a.v("shopee").a("点击 Me", v15_2);
            v7_7.clicks();
            v2_9.v(2000);
            v7_9 = kotlin.l.a;
        }
        if (v7_9 == null) {
            Object[] v7_12;
            Object[] v7_11 = com.yunke.rpa.business.scripts.douyin.i.a(v2_9, "android.widget.TextView", "Me", 3000);
            if (v7_11 == null) {
                v7_12 = 0;
            } else {
                int v11_1 = new Object[0];
                timber.log.Timber.a.v("shopee").a("点击 Me", v11_1);
                v7_11.clicks();
                v2_9.v(2000);
                v7_12 = kotlin.l.a;
            }
            if (v7_12 == null) {
                if (p18 != null) {
                    p18.invoke("未找到 Me");
                }
                String v2_8 = new Object[0];
                timber.log.Timber.a.v("shopee").a("未找到 Me", v2_8);
                return 0;
            }
        }
        com.yunke.rpa.model.UiObject v3_38;
        com.yunke.rpa.business.scripts.shopee.c.d();
        long v6_11 = v2_9.c("android.widget.ImageView").i("tab_bar_button_video_and_live").s(3000);
        if (v6_11 == 0) {
            v3_38 = 0;
        } else {
            timber.log.Timber$a v15_5 = new Object[0];
            timber.log.Timber.a.v("shopee").a("点击 Live & Video", v15_5);
            v6_11.clicks();
            v2_9.v(5000);
            v3_38 = kotlin.l.a;
        }
        if (v3_38 != null) {
            com.yunke.rpa.model.UiObject v3_46;
            ((com.yunke.rpa.windows.a1) v5_1.getValue()).getClass();
            com.yunke.rpa.windows.a1.a("准备创建直播");
            com.yunke.rpa.model.UiObject v3_45 = v2_9.f("click top right create icon").s(5000);
            if (v3_45 == null) {
                v3_46 = 0;
            } else {
                String v5_5 = new Object[0];
                timber.log.Timber.a.v("shopee").a("点击 create", v5_5);
                v3_45.clicks();
                v2_9.v(5000);
                v3_46 = kotlin.l.a;
            }
            if (v3_46 != null) {
                com.yunke.rpa.model.UiObject v3_3;
                com.yunke.rpa.business.scripts.shopee.f.g();
                com.yunke.rpa.model.UiObject v3_2 = v2_9.c("android.widget.TextView").F("Live").s(2500);
                if (v3_2 == null) {
                    v3_3 = 0;
                } else {
                    timber.log.Timber$a v15_0 = new Object[0];
                    timber.log.Timber.a.v("shopee").a("点击 Create Stream", v15_0);
                    v3_2.clicks();
                    v2_9.v(3000);
                    v3_3 = kotlin.l.a;
                }
                if (v3_3 != null) {
                    if (p17) {
                        com.yunke.rpa.business.scripts.shopee.c.a();
                    }
                    if (p16.length() > 0) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "title");
                        com.yunke.rpa.model.UiObject v3_8 = v2_9.p("title_edit").s(2500);
                        if (v3_8 == null) {
                            com.yunke.rpa.model.UiObject v3_9 = new Object[0];
                            timber.log.Timber.a.a("未找到 title_edit", v3_9);
                        } else {
                            String v8_1 = new Object[0];
                            timber.log.Timber.a.a("点击 title_edit", v8_1);
                            v3_8.setText(p16);
                            v2_9.v(1500);
                        }
                    }
                    int v0_3 = com.yunke.rpa.business.scripts.douyin.i.a(v2_9, "android.widget.Button", "NEXT", 1500);
                    if (v0_3 != 0) {
                        String v8_2 = new Object[0];
                        timber.log.Timber.a.v("shopee").a("点击 NEXT", v8_2);
                        v0_3.clicks();
                        v2_9.v(5000);
                    }
                    com.yunke.rpa.model.UiObject v3_14;
                    com.yunke.rpa.model.UiObject v3_13 = com.yunke.rpa.business.scripts.douyin.i.a(v2_9, "TextView", "Live", 1500);
                    if (v3_13 == null) {
                        v3_14 = 0;
                    } else {
                        String v8_4 = new Object[0];
                        timber.log.Timber.a.v("shopee").a("点击 Live", v8_4);
                        v3_13.clicks();
                        v2_9.v(2000);
                        v3_14 = kotlin.l.a;
                    }
                    if (v3_14 != null) {
                        if (com.yunke.api.live.CameraStateManager.a.f()) {
                            com.yunke.rpa.model.UiObject v3_19 = com.yunke.rpa.business.scripts.douyin.i.a(v2_9, "android.widget.TextView", "Camera", 2500);
                            if (v3_19 != null) {
                                String v5_2 = new Object[0];
                                timber.log.Timber.a.a("点击 翻转", v5_2);
                                v3_19.clicks();
                                v2_9.v(1500);
                            }
                        }
                        int v11_0;
                        int v0_7 = v2_9.c("TextView").I(kotlin.collections.o.m(new String[] {"Go Live", "Go live"}))).s(1500);
                        if (v0_7 == 0) {
                            v11_0 = 0;
                        } else {
                            long v4_5 = new Object[0];
                            timber.log.Timber.a.v("shopee").a("点击 Go live", v4_5);
                            v0_7.clicks();
                            v2_9.v(10000);
                            v11_0 = kotlin.l.a;
                        }
                        if (v11_0 != 0) {
                            int v0_8 = 3;
                            while (v0_8 > 0) {
                                String v2_1 = com.yunke.rpa.util.By.a;
                                if (v2_1.p("id/iv_page_close").s(2000) == null) {
                                    com.yunke.rpa.model.UiObject v3_31 = v2_1.y("Live streaming failed, please try again").s(3000);
                                    if (v3_31 != null) {
                                        long v6_6 = timber.log.Timber.a;
                                        Object[] v7_5 = v6_6.v("shopee");
                                        com.yunke.rpa.model.UiObject v3_32 = v3_31.text();
                                        String v8_8 = new StringBuilder();
                                        v8_8.append("found:");
                                        v8_8.append(v3_32);
                                        String v8_9 = new Object[0];
                                        v7_5.a(v8_8.toString(), v8_9);
                                        com.yunke.rpa.model.UiObject v3_36 = v2_1.x("Retry").s(1000);
                                        if (v3_36 != null) {
                                            Object[] v7_8 = new Object[0];
                                            v6_6.v("shopee").a("点击 Retry", v7_8);
                                            v3_36.clicks();
                                            v2_1.v(3000);
                                        }
                                    }
                                    v0_8--;
                                } else {
                                    com.yunke.rpa.YKRpaService v1_3 = com.yunke.rpa.business.scripts.shopee.f.h;
                                    if (v1_3 == null) {
                                        v1_3 = "";
                                    }
                                    com.yunke.rpa.business.scripts.shopee.f.f = new com.yunke.rpa.business.scripts.shopee.d(v1_3);
                                    int v0_12 = com.yunke.rpa.business.scripts.shopee.f.b;
                                    com.yunke.rpa.YKRpaService v1_4 = com.yunke.rpa.business.scripts.shopee.f.f;
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_12, "packageName");
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_4, "delegate");
                                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v1_4;
                                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = v0_12;
                                    com.yunke.rpa.business.scripts.shopee.f.c = 1;
                                    com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
                                    p19.invoke();
                                    return 1;
                                }
                            }
                            if (p18 != null) {
                                p18.invoke("开播失败");
                            }
                            String v2_0 = new Object[0];
                            timber.log.Timber.a.v("shopee").a("开播失败", v2_0);
                            return 0;
                        } else {
                            if (p18 != null) {
                                p18.invoke("未找到 Go live");
                            }
                            String v2_5 = new Object[0];
                            timber.log.Timber.a.v("shopee").a("未找到 Go live", v2_5);
                            return 0;
                        }
                    } else {
                        if (p18 != null) {
                            p18.invoke("未找到 Live");
                        }
                        com.yunke.rpa.YKRpaService v1_9 = new Object[0];
                        timber.log.Timber.a.v("shopee").a("未找到 Live", v1_9);
                        return 0;
                    }
                } else {
                    if (p18 != null) {
                        p18.invoke("未找到 Live");
                    }
                    com.yunke.rpa.YKRpaService v1_10 = new Object[0];
                    timber.log.Timber.a.v("shopee").a("未找到 Live", v1_10);
                    return 0;
                }
            } else {
                if (p18 != null) {
                    p18.invoke("未找到 create");
                }
                String v2_6 = new Object[0];
                timber.log.Timber.a.v("shopee").a("未找到 create", v2_6);
                return 0;
            }
        } else {
            if (p18 != null) {
                p18.invoke("未找到 Live & Video");
            }
            String v2_7 = new Object[0];
            timber.log.Timber.a.v("shopee").a("未找到 Live & Video", v2_7);
            return 0;
        }
    }

    public static void g()
    {
        int v0_0 = com.yunke.rpa.business.scripts.shopee.f.e;
        if (v0_0 != 0) {
            v0_0.b = 1;
            if (!v0_0.isInterrupted()) {
                Thread.interrupted();
            }
        }
        com.yunke.rpa.business.scripts.shopee.f.e = 0;
        return;
    }

    public final Object a(kotlin.coroutines.jvm.internal.ContinuationImpl p7)
    {
        com.yunke.rpa.business.scripts.shopee.ShopeeScript$captureLiveData$1 v0_2;
        if (!(p7 instanceof com.yunke.rpa.business.scripts.shopee.ShopeeScript$captureLiveData$1)) {
            v0_2 = new com.yunke.rpa.business.scripts.shopee.ShopeeScript$captureLiveData$1(this, p7);
        } else {
            v0_2 = ((com.yunke.rpa.business.scripts.shopee.ShopeeScript$captureLiveData$1) p7);
            Object v1_2 = ((com.yunke.rpa.business.scripts.shopee.ShopeeScript$captureLiveData$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.shopee.ShopeeScript$captureLiveData$1) p7).label = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.h0 v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.scripts.shopee.ShopeeScript$captureLiveData$4 v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v7_1);
            if (!com.yunke.rpa.business.scripts.shopee.f.i) {
                kotlinx.coroutines.h0 v7_5 = com.yunke.rpa.util.ByKt.a.a("android.widget.TextView").F("Live Ended");
                v0_2.L$0 = this;
                v0_2.label = 1;
                v7_1 = v7_5.v(2000, v0_2);
                if (v7_1 != v1_1) {
                    kotlinx.coroutines.h0 v7_7;
                    if (((com.yunke.rpa.model.UiObject) v7_1) == null) {
                        v7_7 = 0;
                    } else {
                        com.yunke.rpa.business.scripts.shopee.ShopeeScript$captureLiveData$4 v2_6 = new Object[0];
                        timber.log.Timber.a.v("shopee").a("触发关播页面", v2_6);
                        v7_7 = kotlin.l.a;
                    }
                    if (v7_7 != null) {
                        kotlinx.coroutines.h0 v7_10 = kotlinx.coroutines.x0.b();
                        com.yunke.rpa.business.scripts.shopee.ShopeeScript$captureLiveData$4 v2_8 = new com.yunke.rpa.business.scripts.shopee.ShopeeScript$captureLiveData$4(0);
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
