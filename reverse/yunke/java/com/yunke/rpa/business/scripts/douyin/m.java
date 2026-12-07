package com.yunke.rpa.business.scripts.douyin;
public abstract class m {
    public static volatile boolean a;
    public static boolean b;
    public static boolean c;
    public static boolean d;
    public static com.yunke.rpa.business.scripts.douyin.a e;
    public static int f;
    public static com.yunke.rpa.business.scripts.douyin.h g;
    public static Long h;
    public static String i;
    public static boolean j;
    public static final kotlin.collections.ArrayDeque k;

    static m()
    {
        com.yunke.rpa.business.scripts.douyin.m.k = new kotlin.collections.ArrayDeque();
        return;
    }

    public static void a()
    {
        com.yunke.rpa.util.By v0 = com.yunke.rpa.util.By.a;
        long v1_6 = v0.c("android.widget.Button").i("关闭").s(200);
        if (v1_6 != 0) {
            v1_6.click();
            Object[] v2_2 = new Object[0];
            timber.log.Timber.a.v("DY").a("点击[关闭]，退出弹框", v2_2);
            v0.v(1000);
        }
        return;
    }

    public static void b(int p16)
    {
        String v2_10;
        timber.log.Timber$b v0_0 = com.yunke.rpa.util.By.a;
        String v2_22 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "添加封面", 3000);
        kotlin.l v9 = 0;
        if (v2_22 == null) {
            v2_10 = 0;
        } else {
            String v12_2 = timber.log.Timber.a.v("DY");
            String v13_0 = v2_22.text();
            android.graphics.Rect v14_0 = v2_22.bounds();
            StringBuilder v15_1 = new StringBuilder();
            v15_1.append("点击  text=");
            v15_1.append(v13_0);
            v15_1.append(" bounds=");
            v15_1.append(v14_0);
            android.graphics.Rect v14_1 = new Object[0];
            v12_2.a(v15_1.toString(), v14_1);
            v0_0.d(v2_22.unwrap());
            v0_0.v(1500);
            v2_10 = kotlin.l.a;
        }
        if (v2_10 == null) {
            String v2_21;
            String v2_20 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "更换封面", 3000);
            if (v2_20 == null) {
                v2_21 = 0;
            } else {
                String v12_4 = timber.log.Timber.a.v("DY");
                String v13_2 = v2_20.text();
                android.graphics.Rect v14_2 = v2_20.bounds();
                StringBuilder v15_3 = new StringBuilder();
                v15_3.append("点击  text=");
                v15_3.append(v13_2);
                v15_3.append(" bounds=");
                v15_3.append(v14_2);
                android.graphics.Rect v14_3 = new Object[0];
                v12_4.a(v15_3.toString(), v14_3);
                v0_0.d(v2_20.unwrap());
                v0_0.v(1500);
                v2_21 = kotlin.l.a;
            }
            if (v2_21 == null) {
                Object[] v1_4 = new Object[0];
                timber.log.Timber.a.v("DY").r("未找到 更换封面", v1_4);
                return;
            }
        }
        String v2_0;
        ((com.yunke.rpa.windows.a1) com.yunke.rpa.windows.a1.a.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("准备进入封面选择页");
        String v2_30 = v0_0.c("android.widget.TextView").F("从手机相册选择").s(3000);
        if (v2_30 == null) {
            v2_0 = 0;
        } else {
            String v12_7 = timber.log.Timber.a.v("DY");
            String v13_4 = v2_30.text();
            android.graphics.Rect v14_4 = v2_30.bounds();
            StringBuilder v15_5 = new StringBuilder();
            v15_5.append("点击  text=");
            v15_5.append(v13_4);
            v15_5.append(" bounds=");
            v15_5.append(v14_4);
            String v6_4 = new Object[0];
            v12_7.a(v15_5.toString(), v6_4);
            v0_0.d(v2_30.unwrap());
            v0_0.v(1500);
            v2_0 = kotlin.l.a;
        }
        if (v2_0 != null) {
            if (v0_0.c("android.widget.TextView").G("访问照片、视频").s(2000) != null) {
                String v2_6 = v0_0.c("android.widget.TextView").G("允许").s(1500);
                if (v2_6 != null) {
                    v2_6.clicks();
                    v0_0.v(1000);
                }
            }
            String v2_9 = v0_0.c("android.widget.GridView").s(2000);
            if (v2_9 != null) {
                long v5_5;
                long v5_2 = v2_9.child(0);
                if ((v5_2 == 0) || ((v5_2.text().length() <= 0) || (!kotlin.jvm.internal.Intrinsics.areEqual("最近", v5_2.text())))) {
                    v5_5 = p16;
                } else {
                    v5_5 = (p16 + 1);
                }
                String v2_12;
                String v2_11 = v2_9.child(v5_5);
                if (v2_11 == null) {
                    v2_12 = 0;
                } else {
                    v2_11.clicks();
                    v0_0.v(3000);
                    v2_12 = kotlin.l.a;
                }
                if (v2_12 != null) {
                    Object[] v1_1 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "确定", 5000);
                    if (v1_1 != null) {
                        v1_1.clicks();
                        v0_0.v(3000);
                        v9 = kotlin.l.a;
                    }
                    if (v9 == null) {
                        Object[] v1_2 = new Object[0];
                        timber.log.Timber.a.v("DY").r("未找到 确定", v1_2);
                    }
                }
            }
            return;
        } else {
            Object[] v1_3 = new Object[0];
            timber.log.Timber.a.v("DY").r("未找到 从手机相册选择", v1_3);
            return;
        }
    }

    public static void c(long p25, String p27, boolean p28)
    {
        String v1_5 = "送礼人数";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "liveTaskId");
        com.yunke.rpa.business.scripts.douyin.DyScript$captureLiveData$2$1$1 v5_7 = timber.log.Timber.a;
        int v7_0 = v5_7.v("DY");
        com.yunke.rpa.model.UiObject v9_1 = new StringBuilder();
        v9_1.append("hasCapturedEndLiveData:");
        v9_1.append(com.yunke.rpa.business.scripts.douyin.m.j);
        int v10_6 = new Object[0];
        v7_0.a(v9_1.toString(), v10_6);
        if (!com.yunke.rpa.business.scripts.douyin.m.j) {
            try {
                int v7_7 = com.yunke.rpa.util.By.a;
                int v10_18 = 2000;
                v7_7.v(2000);
                com.yunke.rpa.util.BySelector vtmp8 = v7_7.c("TextView").I(kotlin.collections.o.m(new String[] {"直播已结束", "试播已结束"})));
            } catch (com.yunke.rpa.model.db.EndLiveEntity v0_5) {
                timber.log.Timber.a.s(v0_5);
                return;
            }
            if (p28) {
                v10_18 = 15000;
            }
            kotlinx.coroutines.m0 v2_9;
            String v8_10 = vtmp8.s(v10_18);
            if (v8_10 == null) {
                v2_9 = 0;
            } else {
                if (!kotlin.text.StringsKt__StringsKt.K(v8_10.text(), "试播已结束", 0, 2, 0)) {
                    v2_9 = kotlin.l.a;
                } else {
                    com.yunke.rpa.business.scripts.douyin.m.j = 1;
                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DyScript$captureLiveData$1$1(p25, p27, 0), 3, 0);
                    return;
                }
            }
            if (v2_9 != null) {
                String v12_6;
                kotlinx.coroutines.m0 v2_13 = v7_7.c("TextView").F("送礼人数").s(15000);
                String v8_12 = v5_7.v("DY");
                if (v2_13 == null) {
                    v12_6 = 0;
                } else {
                    v12_6 = v2_13.bounds();
                }
                String v13_3 = new StringBuilder();
                v13_3.append("ylNode=");
                v13_3.append(v12_6);
                String v13_4 = new Object[0];
                v8_12.a(v13_3.toString(), v13_4);
                if (v2_13 != null) {
                    kotlinx.coroutines.m0 v2_14 = v2_13.parent();
                    if (v2_14 != null) {
                        String v8_13 = v5_7.v("DY");
                        String v13_6 = new StringBuilder();
                        v13_6.append("ylNode=");
                        v13_6.append((com.yunke.rpa.business.scripts.douyin.m.a ^ 1));
                        String v12_10 = new Object[0];
                        v8_13.a(v13_6.toString(), v12_10);
                        v7_7.v(3000);
                        com.yunke.rpa.model.db.EndLiveEntity v0_10 = v2_14.find(v7_7.a("DFS").g("TextView"));
                        if (v0_10 != null) {
                            if (!v0_10.isEmpty()) {
                                if (v0_10.size() >= 11) {
                                    com.yunke.rpa.business.scripts.douyin.DyScript$captureLiveData$2$1$1 v5_0 = new Object[0];
                                    v5_7.v("DY").a("触发直播结束页面", v5_0);
                                    com.yunke.rpa.business.scripts.douyin.m.a = 0;
                                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
                                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
                                    com.yunke.live.YKLiveService.Companion.getInstance().stopCurrentLive();
                                    kotlinx.coroutines.m0 v2_6 = new kotlin.jvm.internal.Ref$ObjectRef();
                                    int v4_3 = new kotlin.jvm.internal.Ref$ObjectRef();
                                    com.yunke.rpa.business.scripts.douyin.DyScript$captureLiveData$2$1$1 v5_2 = new kotlin.jvm.internal.Ref$ObjectRef();
                                    int v6_0 = v0_10.size();
                                    int v7_1 = 0;
                                    String v8_1 = 0;
                                    String v12_0 = 0;
                                    String v13_0 = 0;
                                    String v16_0 = 0;
                                    String v17_0 = 0;
                                    String v19_0 = 0;
                                    while (v7_1 < v6_0) {
                                        String v20_3;
                                        com.yunke.rpa.model.UiObject v9_3 = ((com.yunke.rpa.model.UiObject) v0_10.get(v7_1)).text();
                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_3, "收获音浪")) || ((v7_1 <= 0) || (v12_0 != null))) {
                                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_3, "新增粉丝")) || ((v7_1 <= 0) || (v8_1 != null))) {
                                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_3, "观众人数")) || ((v7_1 <= 0) || (v16_0 != null))) {
                                                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_3, v1_5)) || ((v7_1 <= 0) || (v13_0 != null))) {
                                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_3, "点赞次数")) || ((v7_1 <= 0) || (v17_0 != null))) {
                                                            v20_3 = v1_5;
                                                            if (((!kotlin.text.t.F(v9_3, "成交金额", 0, 2, 0)) && (!kotlin.text.t.F(v9_3, "用户支付金额", 0, 2, 0))) || ((v7_1 <= 0) || (v2_6.element != null))) {
                                                                if ((!kotlin.text.t.F(v9_3, "订单数", 0, 2, 0)) || ((v7_1 <= 0) || (v19_0 != null))) {
                                                                    if ((!kotlin.text.StringsKt__StringsKt.K(v9_3, "商品曝光次数", 0, 2, 0)) || ((v7_1 <= 0) || (v4_3.element != null))) {
                                                                        if ((kotlin.text.StringsKt__StringsKt.K(v9_3, "曝光成交率", 0, 2, 0)) && ((v7_1 > 0) && (v5_2.element == null))) {
                                                                            v5_2.element = ((com.yunke.rpa.model.UiObject) v0_10.get((v7_1 - 1))).text();
                                                                        }
                                                                    } else {
                                                                        v4_3.element = ((com.yunke.rpa.model.UiObject) v0_10.get((v7_1 - 1))).text();
                                                                    }
                                                                } else {
                                                                    v19_0 = ((com.yunke.rpa.model.UiObject) v0_10.get((v7_1 - 1))).text();
                                                                }
                                                            } else {
                                                                v2_6.element = ((com.yunke.rpa.model.UiObject) v0_10.get((v7_1 - 1))).text();
                                                            }
                                                        } else {
                                                            v17_0 = ((com.yunke.rpa.model.UiObject) v0_10.get((v7_1 - 1))).text();
                                                            v20_3 = v1_5;
                                                        }
                                                    } else {
                                                        v13_0 = ((com.yunke.rpa.model.UiObject) v0_10.get((v7_1 - 1))).text();
                                                    }
                                                } else {
                                                    v16_0 = ((com.yunke.rpa.model.UiObject) v0_10.get((v7_1 - 1))).text();
                                                }
                                            } else {
                                                v8_1 = ((com.yunke.rpa.model.UiObject) v0_10.get((v7_1 - 1))).text();
                                            }
                                        } else {
                                            v12_0 = ((com.yunke.rpa.model.UiObject) v0_10.get((v7_1 - 1))).text();
                                        }
                                        v7_1++;
                                        v1_5 = v20_3;
                                        int v3 = p27;
                                    }
                                    String v20_0 = v4_3;
                                    kotlin.jvm.internal.Ref$ObjectRef v21_0 = v5_2;
                                    String v19_1 = v2_6;
                                    com.yunke.rpa.model.db.EndLiveEntity v0_2 = new com.yunke.rpa.model.db.EndLiveEntity(p25, p27, v8_1, 0, v13_0, v12_0, v16_0, v17_0, v19_0, ((String) v2_6.element), ((String) v4_3.element), ((String) v5_2.element), 0, 0, 12288, 0);
                                    com.yunke.rpa.business.scripts.douyin.m.j = 1;
                                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DyScript$captureLiveData$2$1$1(v0_2, v19_1, v20_0, v21_0, 0), 3, 0);
                                    com.yunke.rpa.business.scripts.douyin.e.a(com.yunke.rpa.business.scripts.douyin.m.i);
                                }
                            } else {
                            }
                        }
                    }
                }
            } else {
            }
        }
        return;
    }

    public static void d(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "node");
        if ((!com.yunke.rpa.business.scripts.douyin.m.b) && (com.yunke.rpa.business.scripts.douyin.m.a)) {
            try {
                com.yunke.rpa.business.scripts.douyin.m.n(p2);
                return;
            } catch (Throwable v2_3) {
                timber.log.Timber.a.s(v2_3);
                return;
            }
        } else {
            timber.log.Timber$a v0_3 = new Object[0];
            timber.log.Timber.a.v("DY").a("直播已停止或未开始，跳过消息处理", v0_3);
            return;
        }
    }

    public static void e(com.yunke.api.live.model.RatioType p14)
    {
        Object[] v1_6;
        com.yunke.rpa.util.By v0 = com.yunke.rpa.util.By.a;
        Object[] v1_21 = v0.c("android.view.ViewGroup").i("更多功能").s(3000);
        kotlin.l v4 = 0;
        if (v1_21 == null) {
            v1_6 = 0;
        } else {
            String v10_1 = timber.log.Timber.a.v("DY");
            timber.log.Timber$b v11_0 = v1_21.text();
            String v12_1 = new StringBuilder();
            v12_1.append("点击  text=");
            v12_1.append(v11_0);
            String v12_2 = new Object[0];
            v10_1.a(v12_1.toString(), v12_2);
            v1_21.clicks();
            v0.v(1500);
            v1_6 = kotlin.l.a;
        }
        if (v1_6 != null) {
            Object[] v1_12;
            Object[] v1_11 = com.yunke.rpa.business.scripts.douyin.i.a(v0, "android.widget.TextView", "横屏开播", 3000);
            if (v1_11 == null) {
                v1_12 = 0;
            } else {
                timber.log.Timber$b v11_3 = timber.log.Timber.a.v("DY");
                String v12_3 = v1_11.text();
                Object[] v13_1 = new StringBuilder();
                v13_1.append("点击  text=");
                v13_1.append(v12_3);
                Object[] v13_2 = new Object[0];
                v11_3.a(v13_1.toString(), v13_2);
                v1_11.clicks();
                v0.v(1500);
                v1_12 = kotlin.l.a;
            }
            if (v1_12 != null) {
                Object[] v1_16;
                Object[] v1_14 = com.yunke.rpa.business.scripts.douyin.i.a(v0, "android.widget.TextView", "原始", 3000);
                if (v1_14 == null) {
                    v1_16 = 0;
                } else {
                    timber.log.Timber$b v11_5 = timber.log.Timber.a.v("DY");
                    String v12_5 = v1_14.text();
                    Object[] v13_4 = new StringBuilder();
                    v13_4.append("点击  text=");
                    v13_4.append(v12_5);
                    Object[] v13_5 = new Object[0];
                    v11_5.a(v13_4.toString(), v13_5);
                    v1_14.clicks();
                    v0.v(1500);
                    v1_16 = kotlin.l.a;
                }
                if (v1_16 != null) {
                    if (p14 != com.yunke.api.live.model.RatioType.RATIO_4_3) {
                        if (p14 == com.yunke.api.live.model.RatioType.RATIO_16_9) {
                            timber.log.Timber$b v14_16 = com.yunke.rpa.business.scripts.douyin.i.a(v0, "android.widget.TextView", "16:9", 3000);
                            if (v14_16 != null) {
                                Object[] v1_20 = timber.log.Timber.a.v("DY");
                                String v2_9 = v14_16.text();
                                Object[] v3_4 = new StringBuilder();
                                v3_4.append("点击  text=");
                                v3_4.append(v2_9);
                                Object[] v3_5 = new Object[0];
                                v1_20.a(v3_4.toString(), v3_5);
                                timber.log.Timber$b v14_1 = v14_16.parent();
                                if (v14_1 != null) {
                                    v14_1.click();
                                }
                                v0.v(1500);
                                v4 = kotlin.l.a;
                            }
                            if (v4 == null) {
                                Object[] v1_1 = new Object[0];
                                timber.log.Timber.a.v("DY").r("未找到 16:9", v1_1);
                                v0.b();
                                return;
                            }
                        }
                    } else {
                        timber.log.Timber$b v14_5 = com.yunke.rpa.business.scripts.douyin.i.a(v0, "android.widget.TextView", "4:3", 3000);
                        if (v14_5 != null) {
                            Object[] v1_3 = timber.log.Timber.a.v("DY");
                            String v2_1 = v14_5.text();
                            Object[] v3_1 = new StringBuilder();
                            v3_1.append("点击  text=");
                            v3_1.append(v2_1);
                            Object[] v3_2 = new Object[0];
                            v1_3.a(v3_1.toString(), v3_2);
                            timber.log.Timber$b v14_6 = v14_5.parent();
                            if (v14_6 != null) {
                                v14_6.click();
                            }
                            v0.v(1500);
                            v4 = kotlin.l.a;
                        }
                        if (v4 == null) {
                            Object[] v1_4 = new Object[0];
                            timber.log.Timber.a.v("DY").r("未找到 4:3", v1_4);
                            v0.b();
                            return;
                        }
                    }
                    v0.v(1500);
                    v0.b();
                    return;
                } else {
                    Object[] v1_5 = new Object[0];
                    timber.log.Timber.a.v("DY").r("未找到 原始", v1_5);
                    v0.b();
                    return;
                }
            } else {
                Object[] v1_7 = new Object[0];
                timber.log.Timber.a.v("DY").r("未找到 横屏画面开播", v1_7);
                v0.b();
                return;
            }
        } else {
            Object[] v1_8 = new Object[0];
            timber.log.Timber.a.v("DY").r("未找到 更多功能", v1_8);
            v0.b();
            return;
        }
    }

    public static void f(Long p16, j4.a p17, j4.a p18, j4.p p19)
    {
        if ((!com.yunke.rpa.business.scripts.douyin.m.b) && (com.yunke.rpa.business.scripts.douyin.m.a)) {
            com.yunke.rpa.business.scripts.douyin.m.b = 1;
            com.yunke.rpa.business.d.a();
            long v5_2 = timber.log.Timber.a.v("DY");
            Object[] v6_12 = com.yunke.rpa.util.d.c(com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.b);
            Object[] v7_5 = new StringBuilder();
            v7_5.append("stopLive------- AccessibilityService state=");
            v7_5.append(v6_12);
            Object[] v7_6 = new Object[0];
            v5_2.k(v7_5.toString(), v7_6);
            com.yunke.rpa.business.scripts.douyin.n.j();
            com.yunke.rpa.business.scripts.douyin.n.h();
            com.yunke.rpa.business.scripts.douyin.m.a();
            com.yunke.rpa.business.scripts.douyin.m.p();
            long v5_1 = 5;
            while ((v5_1 > 0) && (com.yunke.rpa.business.scripts.douyin.m.a)) {
                if ((p16 == null) || (kotlin.jvm.internal.Intrinsics.areEqual(p16, com.yunke.rpa.business.scripts.douyin.m.h))) {
                    Object[] v6_22;
                    Object[] v6_21 = com.yunke.rpa.business.scripts.douyin.m.g;
                    if (v6_21 == null) {
                        v6_22 = 0;
                    } else {
                        v6_22 = v6_21.g;
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v6_22, "com.bytedance.android.annie.dialog.NoMarginSheetBaseDialog")) {
                        Object[] v6_27 = com.yunke.rpa.util.By.a;
                        v6_27.b();
                        v6_27.v(1000);
                    } else {
                        Object[] v6_25;
                        Object[] v6_24 = com.yunke.rpa.business.scripts.douyin.m.g;
                        if (v6_24 == null) {
                            v6_25 = 0;
                        } else {
                            v6_25 = v6_24.g;
                        }
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v6_25, "com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AnchorToolbarButtonMoreDialog")) {
                        }
                    }
                    com.yunke.rpa.util.By v10_3 = com.yunke.rpa.util.By.a;
                    Object[] v6_28 = com.yunke.rpa.util.By.l(v10_3, "ImageView", "关闭", 0, 4, 0);
                    if (v6_28 == null) {
                        v6_28 = v10_3.c("ImageView").i("关闭").s(500);
                    }
                    if (v6_28 == null) {
                        Object[] v13_0 = new Object[0];
                        timber.log.Timber.a.v("DY").r("未找到【关闭】", v13_0);
                        Object[] v6_3 = v10_3.x("我知道了").s(1000);
                        if (v6_3 != null) {
                            v10_3.d(v6_3.unwrap());
                            v10_3.v(1000);
                        }
                        if (com.yunke.rpa.business.scripts.douyin.m.a) {
                            com.yunke.rpa.business.scripts.douyin.m.a();
                        } else {
                        }
                        Thread.sleep(2500);
                        v5_1--;
                    } else {
                        v6_28.click();
                        int v9_0 = new Object[0];
                        timber.log.Timber.a.v("DY").a("点击【关闭】", v9_0);
                        Thread.sleep(2500);
                        Object[] v6_10 = kotlin.collections.o.m(new String[] {"确定", "继续关播", "结束直播", "结束试播"}));
                        String v8_2 = v6_10.size();
                        int v9_2 = 0;
                        while (v9_2 < v8_2) {
                            com.yunke.rpa.util.By v10_1 = com.yunke.rpa.util.By.a;
                            com.yunke.rpa.model.UiObject v11_2 = com.yunke.rpa.util.By.k(v10_1, ((String) v6_10.get(v9_2)), 0, 2, 0);
                            if ((v11_2 == null) || (!v11_2.clickable())) {
                                v9_2++;
                            } else {
                                v11_2.click();
                                String v0_1 = timber.log.Timber.a;
                                long v5_3 = v0_1.v("DY");
                                Object[] v6_13 = v6_10.get(v9_2);
                                Object[] v7_2 = new StringBuilder();
                                v7_2.append("点击【");
                                v7_2.append(v6_13);
                                v7_2.append("】");
                                Object[] v7_4 = new Object[0];
                                v5_3.a(v7_2.toString(), v7_4);
                                v10_1.v(2000);
                                com.yunke.rpa.business.scripts.douyin.m.a = 0;
                                com.yunke.rpa.business.d.h();
                                com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                                Object[] v6_16 = new Object[0];
                                v0_1.v("DY").k("stopLive", v6_16);
                                if (p18 != null) {
                                    p18.invoke();
                                }
                                com.yunke.rpa.business.scripts.douyin.m.b = 0;
                                String v0_3 = com.yunke.rpa.business.scripts.douyin.m.h;
                                if ((v0_3 != null) && (com.yunke.rpa.business.scripts.douyin.m.i != null)) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
                                    long v5_9 = v0_3.longValue();
                                    String v0_4 = com.yunke.rpa.business.scripts.douyin.m.i;
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
                                    com.yunke.rpa.business.scripts.douyin.m.c(v5_9, v0_4, 1);
                                    return;
                                }
                            }
                        }
                        v5_1--;
                        if (p17 != null) {
                            p17.invoke();
                        }
                    }
                } else {
                }
            }
            if (com.yunke.rpa.business.scripts.douyin.m.a) {
                j4.p v3_3 = new Object[0];
                timber.log.Timber.a.v("DY").r("关播失败", v3_3);
                com.yunke.rpa.business.d.h();
                com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                p19.invoke(com.yunke.rpa.business.scripts.douyin.m.r(), "关播失败");
                com.yunke.rpa.business.scripts.douyin.m.a = 0;
                com.yunke.rpa.business.scripts.douyin.m.b = 0;
                return;
            }
        }
        return;
    }

    public static void g(String p4)
    {
        if (p4.length() != 0) {
            timber.log.Timber$b v4_1;
            Object[] v0_4 = com.yunke.rpa.util.By.a;
            String v1_4 = v0_4.c("android.widget.EditText").s(3000);
            if (v1_4 == null) {
                v4_1 = 0;
            } else {
                v1_4.setText(p4);
                v0_4.v(1500);
                v4_1 = kotlin.l.a;
            }
            if (v4_1 == null) {
                Object[] v0_3 = new Object[0];
                timber.log.Timber.a.v("DY").r("未找到 标题", v0_3);
            }
        }
        return;
    }

    public static void h(java.util.ArrayList p7)
    {
        timber.log.Timber$b v0_0 = p7.size();
        StringBuilder v2_2 = 0;
        while (v2_2 < v0_0) {
            String v3_1 = p7.get(v2_2);
            v2_2++;
            String v3_2 = ((String) v3_1);
            kotlin.collections.ArrayDeque v4 = com.yunke.rpa.business.scripts.douyin.m.k;
            if (v4.size() >= 50) {
                v4.removeFirst();
            }
            v4.addLast(v3_2);
            com.yunke.rpa.business.scripts.douyin.m.o(v3_2);
        }
        timber.log.Timber$b v0_2 = timber.log.Timber.a.v("DY");
        String v7_1 = p7.size();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("处理了 ");
        v2_1.append(v7_1);
        v2_1.append(" 条新评论");
        Object[] v1_1 = new Object[0];
        v0_2.k(v2_1.toString(), v1_1);
        return;
    }

    public static boolean i(int p12, int p13, j4.a p14, j4.a p15)
    {
        String v1_6 = 1;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.rpa.business.scripts.douyin.m.r(), "com.ss.android.ugc.livepro")) {
            Object[] v0_11 = timber.log.Timber.a;
            com.yunke.rpa.model.UiObject v3_0 = v0_11.v("DY");
            StringBuilder v8_1 = new StringBuilder();
            v8_1.append("isStopping：");
            v8_1.append(com.yunke.rpa.business.scripts.douyin.m.b);
            v8_1.append(", isStartLive:");
            v8_1.append(com.yunke.rpa.business.scripts.douyin.m.a);
            v8_1.append(", isReplayCommon:");
            v8_1.append(com.yunke.rpa.business.scripts.douyin.m.d);
            v8_1.append(",  isChangedGood:");
            v8_1.append(com.yunke.rpa.business.scripts.douyin.m.c);
            kotlin.l v6_2 = new Object[0];
            v3_0.a(v8_1.toString(), v6_2);
            if ((!com.yunke.rpa.business.scripts.douyin.m.b) && ((com.yunke.rpa.business.scripts.douyin.m.a) && ((!com.yunke.rpa.business.scripts.douyin.m.d) && (!com.yunke.rpa.business.scripts.douyin.m.c)))) {
                Exception v12_1;
                com.yunke.rpa.business.scripts.douyin.m.c = 1;
                com.yunke.rpa.business.scripts.douyin.m.a();
                com.yunke.rpa.business.scripts.douyin.m.p();
                com.yunke.rpa.business.scripts.douyin.n.h();
                com.yunke.rpa.business.scripts.douyin.n.j();
                com.yunke.rpa.business.scripts.douyin.n.l();
                kotlin.l v6_1 = 0;
                if (p12 == null) {
                    if (com.android.lib.base.utils.a.c("com.ss.android.ugc.aweme") < 360201) {
                        v12_1 = com.yunke.rpa.business.scripts.douyin.n.b(p13);
                    } else {
                        Exception v12_8 = com.yunke.rpa.util.By.a;
                        if (v12_8.f("讲解卡").s(1000) == null) {
                            v1_6 = 0;
                        }
                        long v9_15 = v12_8.c("Button").i("商品列表").s(1000);
                        if (v9_15 != 0) {
                            if (!v9_15.click()) {
                                Object[] v4_5 = new Object[0];
                                v0_11.v("DY").r("点击：【商品列表】失败", v4_5);
                            } else {
                                long v9_16 = new Object[0];
                                v0_11.v("DY").a("点击：【商品列表】", v9_16);
                                v12_8.v(3000);
                            }
                            v6_1 = kotlin.l.a;
                        }
                        if (v6_1 != null) {
                            com.yunke.rpa.model.UiObject v3_9 = v12_8.c("androidx.recyclerview.widget.RecyclerView").s(10000);
                            if (v3_9 != null) {
                                try {
                                    v12_1 = com.yunke.rpa.business.scripts.douyin.n.d(p13, v3_9, v1_6);
                                } catch (Exception v12_2) {
                                    Object[] v0_1 = new Object[0];
                                    timber.log.Timber.a.t(v12_2, "切换失败", v0_1);
                                    v12_1 = 0;
                                }
                            } else {
                                Object[] v0_2 = new Object[0];
                                v0_11.v("DY").r("未找到：【RecyclerView】", v0_2);
                                v12_8.b();
                                v12_8.v(1000);
                            }
                        } else {
                            timber.log.Timber$a v13_3 = new Object[0];
                            v0_11.v("DY").r("未找到：【商品列表】", v13_3);
                        }
                    }
                } else {
                    if (p12 == 1) {
                        long v9_2;
                        Exception v12_4 = com.yunke.rpa.util.By.a;
                        long v9_1 = com.yunke.rpa.business.scripts.douyin.i.a(v12_4, "TextView", "团购", 1000);
                        if (v9_1 == 0) {
                            v9_2 = 0;
                        } else {
                            v9_1.clicks();
                            String v10_1 = new Object[0];
                            v0_11.v("DY").a("点击团购", v10_1);
                            v12_4.v(7000);
                            v9_2 = kotlin.l.a;
                        }
                        if (v9_2 != 0) {
                            if (v12_4.c("android.webkit.WebView").E(1).s(3000) != null) {
                                String v1_4 = new Object[0];
                                v0_11.v("DY").a("找到WebView", v1_4);
                                v12_4.v(1000);
                            }
                            timber.log.Timber$a v13_4 = com.yunke.rpa.business.scripts.douyin.n.i(p13);
                            Object[] v0_5 = com.yunke.rpa.business.scripts.douyin.m.g;
                            if (v0_5 != null) {
                                v6_1 = v0_5.f;
                            }
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "com.ss.android.ugc.aweme.live.LiveBroadcastActivity")) {
                                v12_4.b();
                            }
                            v12_1 = v13_4;
                        } else {
                            timber.log.Timber$a v13_5 = new Object[0];
                            v0_11.v("DY").r("未找到：【团购】", v13_5);
                        }
                    } else {
                        if (p12 == 2) {
                            v12_1 = com.yunke.rpa.business.scripts.douyin.n.k(p13);
                        }
                    }
                }
                com.yunke.rpa.business.scripts.douyin.m.c = 0;
                if (v12_1 == null) {
                    if (p15 != null) {
                        p15.invoke();
                    }
                } else {
                    if (p14 != null) {
                        p14.invoke();
                    }
                }
                return v12_1;
            } else {
                if (p15 != null) {
                    p15.invoke();
                }
                return 0;
            }
        } else {
            com.yunke.rpa.business.scripts.b.a(p12, p13, p14, p15);
            return 1;
        }
    }

    public static boolean j(long p19, String p21, boolean p22, int p23, com.yunke.api.live.model.RatioType p24, j4.l p25, j4.a p26, com.yunke.rpa.business.scripts.douyin.a p27)
    {
        String v5 = "";
        try {
            long v14_9;
            com.yunke.rpa.business.scripts.c.c(com.yunke.rpa.business.scripts.douyin.m.r());
            String v7_0 = com.yunke.rpa.util.By.a;
            v7_0.v(2000);
            p27.start();
            v7_0.v(5000);
            String v12_1 = new kotlin.jvm.internal.Ref$BooleanRef();
            int v13_9 = new kotlin.jvm.internal.Ref$ObjectRef();
            v13_9.element = "";
            long v14_3 = new com.yunke.rpa.business.scripts.douyin.DyScript$startLiveBegin$1(v13_9, v12_1);
            Object[] v15_0 = com.yunke.live.YKLiveService.Companion;
            kotlin.l v17 = 0;
        } catch (Exception) {
            return int v16_2;
        }
        if (v15_0.getInstance().isLiving()) {
            v14_3.invoke();
            v14_9 = Boolean.TRUE;
        } else {
            v14_9 = 0;
        }
        if (v14_9 == 0) {
            if (p25 != null) {
                p25.invoke("已关播");
            }
            v16_2 = 0;
            return v16_2;
        } else {
            if (!v12_1.element) {
                long v14_15;
                String v9_4 = com.yunke.rpa.windows.a1.a;
                ((com.yunke.rpa.windows.a1) v9_4.getValue()).getClass();
                com.yunke.rpa.windows.a1.a("准备进入开播页");
                long v14_14 = new com.yunke.rpa.business.scripts.douyin.DyScript$startLiveBegin$3(v13_9, v12_1);
                if (v15_0.getInstance().isLiving()) {
                    v14_14.invoke();
                    v14_15 = Boolean.TRUE;
                } else {
                    v14_15 = 0;
                }
                if (v14_15 == 0) {
                    if (p25 != null) {
                        p25.invoke("已关播");
                    }
                    return 0;
                } else {
                    if (!v12_1.element) {
                        v7_0.v(3000);
                        v16_2 = 0;
                        com.yunke.rpa.model.UiObject v6_37;
                        com.yunke.rpa.model.UiObject v6_36 = new com.yunke.rpa.business.scripts.douyin.DyScript$startLiveBegin$5(v12_1);
                        if (v15_0.getInstance().isLiving()) {
                            v6_36.invoke();
                            v6_37 = Boolean.TRUE;
                        } else {
                            v6_37 = 0;
                        }
                        if (v6_37 == null) {
                            if (p25 != null) {
                                p25.invoke("已关播");
                            }
                            return 0;
                        } else {
                            if (!v12_1.element) {
                                v7_0.v(5000);
                                if (v15_0.getInstance().isLiving()) {
                                    com.yunke.rpa.business.scripts.douyin.m.v();
                                    if (v7_0.y("直播意外中断了, 是否继续直播").s(3000) != null) {
                                        com.yunke.rpa.model.UiObject v6_0 = v7_0.x("取消").s(300);
                                        if (v6_0 != null) {
                                            v7_0.d(v6_0.unwrap());
                                            v7_0.v(500);
                                        }
                                    }
                                    if (p24 != com.yunke.api.live.model.RatioType.RATIO_SOURCE) {
                                        ((com.yunke.rpa.windows.a1) v9_4.getValue()).getClass();
                                        com.yunke.rpa.windows.a1.a("准备设置播放比例");
                                        com.yunke.rpa.business.scripts.douyin.m.e(p24);
                                    }
                                    if (p21.length() > 0) {
                                        ((com.yunke.rpa.windows.a1) v9_4.getValue()).getClass();
                                        com.yunke.rpa.windows.a1.a("准备添加标题");
                                        com.yunke.rpa.business.scripts.douyin.m.g(p21);
                                    }
                                    if (p22) {
                                        ((com.yunke.rpa.windows.a1) v9_4.getValue()).getClass();
                                        com.yunke.rpa.windows.a1.a("准备添加封面");
                                        com.yunke.rpa.business.scripts.douyin.m.b(com.yunke.rpa.business.scripts.douyin.m.f);
                                    }
                                    int v13_5;
                                    if (com.yunke.api.live.CameraStateManager.a.f()) {
                                        com.yunke.rpa.model.UiObject v6_16 = v7_0.c("android.widget.TextView").F("翻转").s(2500);
                                        if (v6_16 != null) {
                                            v13_5 = 0;
                                            long v14_1 = new Object[0];
                                            timber.log.Timber.a.a("点击 翻转", v14_1);
                                            v6_16.clicks();
                                            v7_0.v(1500);
                                        }
                                    }
                                    ((com.yunke.rpa.windows.a1) v9_4.getValue()).getClass();
                                    com.yunke.rpa.windows.a1.a("准备开始直播");
                                    if (com.yunke.api.live.LiveConfig.a.k()) {
                                        com.yunke.rpa.model.UiObject v6_23 = v7_0.c("TextView").F("所有人可见").s(1000);
                                        if (v6_23 != null) {
                                            com.yunke.rpa.model.UiObject v6_24 = v6_23.parent();
                                            if (v6_24 != null) {
                                                v6_24.click();
                                            }
                                            v7_0.v(2000);
                                            com.yunke.rpa.model.UiObject v6_27 = v7_0.c("TextView").K("试播").s(1000);
                                            if (v6_27 != null) {
                                                com.yunke.rpa.model.UiObject v6_28 = v6_27.parent();
                                                if (v6_28 != null) {
                                                    com.yunke.rpa.model.UiObject v6_29 = v6_28.parent();
                                                    if (v6_29 != null) {
                                                        v6_29.click();
                                                    }
                                                }
                                                v7_0.v(1500);
                                                com.yunke.rpa.model.UiObject v6_32 = v7_0.c("TextView").K("完成").s(1000);
                                                if (v6_32 != null) {
                                                    v6_32.click();
                                                    v7_0.v(1500);
                                                }
                                            }
                                        }
                                    }
                                    com.yunke.rpa.business.scripts.douyin.h v2_5;
                                    if (p23 == 1) {
                                        ((com.yunke.rpa.windows.a1) v9_4.getValue()).getClass();
                                        com.yunke.rpa.windows.a1.a("准备添加团购");
                                        com.yunke.rpa.business.scripts.douyin.n.a();
                                        v2_5 = 0;
                                    } else {
                                        if (p23 == 2) {
                                            ((com.yunke.rpa.windows.a1) v9_4.getValue()).getClass();
                                            com.yunke.rpa.windows.a1.a("准备添加转化组件");
                                            v2_5 = com.yunke.rpa.business.scripts.douyin.n.f();
                                        } else {
                                        }
                                    }
                                    if (v2_5 == null) {
                                        com.yunke.live.YKLiveService$Companion v27_1 = v15_0;
                                        if (v7_0.y("拍摄一段全新视频").s(1000) != null) {
                                            com.yunke.rpa.business.scripts.douyin.h v2_10 = v7_0.x("取消").s(1000);
                                            if (v2_10 != null) {
                                                v7_0.d(v2_10.unwrap());
                                            }
                                        }
                                        v7_0.v(3000);
                                        com.yunke.rpa.business.scripts.douyin.h v2_14 = v7_0.c("TextView").I(kotlin.collections.o.m(new String[] {"开始视频直播", "开启聊天室直播"}))).s(10000);
                                        if (v2_14 != null) {
                                            if (!v2_14.clickable()) {
                                                v7_0.d(v2_14.unwrap());
                                            } else {
                                                v2_14.click();
                                            }
                                            v7_0.d(v2_14.unwrap());
                                            Object[] v15_1 = new Object[0];
                                            timber.log.Timber.a.v("DY").a("点击【开始视频直播】", v15_1);
                                            v7_0.v(5000);
                                            if (v27_1.getInstance().isLiving()) {
                                                String v7_1 = com.yunke.rpa.business.scripts.douyin.m.i;
                                                if (v7_1 != null) {
                                                    v5 = v7_1;
                                                } else {
                                                }
                                                com.yunke.rpa.business.scripts.douyin.m.g = new com.yunke.rpa.business.scripts.douyin.h(p19, v5);
                                                com.yunke.rpa.YKRpaService v0_1 = com.yunke.rpa.business.scripts.douyin.m.g;
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.ss.android.ugc.aweme", "packageName");
                                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_1, "delegate");
                                                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v0_1;
                                                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.ss.android.ugc.aweme";
                                                com.yunke.rpa.business.scripts.douyin.m.a = 1;
                                                com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
                                                p26.invoke();
                                                v17 = kotlin.l.a;
                                            } else {
                                                if (p25 != null) {
                                                    p25.invoke("已关播");
                                                }
                                                return 0;
                                            }
                                        }
                                        if (v17 != null) {
                                            return 1;
                                        } else {
                                            v13_5 = 0;
                                            Object[] v1 = new Object[0];
                                            timber.log.Timber.a.v("DY").a("【开始视频直播】未找到", v1);
                                            if (p25 != null) {
                                                p25.invoke("【开始视频直播】未找到");
                                            }
                                            return 0;
                                        }
                                    } else {
                                        com.yunke.live.YKLiveService$Companion v27_2 = v15_0;
                                        v7_0.v(5000);
                                        if (v27_2.getInstance().isLiving()) {
                                            String v3_1 = com.yunke.rpa.business.scripts.douyin.m.i;
                                            if (v3_1 != null) {
                                                v5 = v3_1;
                                            } else {
                                            }
                                            com.yunke.rpa.business.scripts.douyin.m.g = new com.yunke.rpa.business.scripts.douyin.h(p19, v5);
                                            com.yunke.rpa.YKRpaService v0_6 = com.yunke.rpa.business.scripts.douyin.m.g;
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6);
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.ss.android.ugc.aweme", "packageName");
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_6, "delegate");
                                            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v0_6;
                                            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.ss.android.ugc.aweme";
                                            com.yunke.rpa.business.scripts.douyin.m.a = 1;
                                            com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
                                            p26.invoke();
                                            return 1;
                                        } else {
                                            if (p25 != null) {
                                                p25.invoke("已关播");
                                            }
                                            return 0;
                                        }
                                    }
                                } else {
                                    if (p25 != null) {
                                        p25.invoke("已关播");
                                    }
                                    return 0;
                                }
                            } else {
                                if (p25 != null) {
                                    p25.invoke("【开直播】未找到");
                                }
                                return 0;
                            }
                        }
                    } else {
                        if (p25 != null) {
                            p25.invoke(v13_9.element);
                        }
                        return 0;
                    }
                }
            } else {
                if (p25 != null) {
                    p25.invoke(v13_9.element);
                }
                return 0;
            }
        }
    }

    public static boolean k(long p18, String p20, boolean p21, j4.l p22, j4.a p23, com.yunke.rpa.business.scripts.douyin.a p24)
    {
        long v4_15 = 0;
        com.yunke.rpa.business.scripts.c.c(com.yunke.rpa.business.scripts.douyin.m.r());
        int v5_6 = com.yunke.rpa.util.By.a;
        v5_6.v(2000);
        p24.start();
        v5_6.v(6000);
        long v6_10 = com.yunke.rpa.windows.a1.a;
        ((com.yunke.rpa.windows.a1) v6_10.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("获取当前登录信息");
        if (!com.yunke.rpa.business.scripts.douyin.j.c()) {
            String v9_0 = new Object[0];
            timber.log.Timber.a.v("DY").a("获取登录信息失败（直播伴侣不阻断开播）", v9_0);
        }
        String v7_18 = com.yunke.live.YKLiveService.Companion;
        if (v7_18.getInstance().isLiving()) {
            ((com.yunke.rpa.windows.a1) v6_10.getValue()).getClass();
            com.yunke.rpa.windows.a1.a("准备进入开播页");
            com.yunke.rpa.business.scripts.douyin.m.m();
            if (com.yunke.rpa.business.scripts.douyin.j.b()) {
                if (v7_18.getInstance().isLiving()) {
                    com.yunke.rpa.business.scripts.douyin.m.v();
                    if (v5_6.y("直播意外中断了, 是否继续直播").s(3000) != null) {
                        String v7_25 = v5_6.x("取消").s(300);
                        if (v7_25 != null) {
                            v5_6.d(v7_25.unwrap());
                            v5_6.v(500);
                        }
                    }
                    if (p20.length() > 0) {
                        ((com.yunke.rpa.windows.a1) v6_10.getValue()).getClass();
                        com.yunke.rpa.windows.a1.a("准备添加标题");
                        com.yunke.rpa.business.scripts.douyin.m.g(p20);
                    }
                    if (p21) {
                        ((com.yunke.rpa.windows.a1) v6_10.getValue()).getClass();
                        com.yunke.rpa.windows.a1.a("准备添加封面");
                        com.yunke.rpa.business.scripts.douyin.m.b(com.yunke.rpa.business.scripts.douyin.m.f);
                    }
                    if (com.yunke.api.live.CameraStateManager.a.f()) {
                        String v7_0 = v5_6.g("切换到前置摄像头").s(2500);
                        if (v7_0 == null) {
                            String v7_4 = v5_6.c("android.widget.TextView").F("翻转").s(2500);
                            if (v7_4 != null) {
                                String v12_1 = new Object[0];
                                timber.log.Timber.a.v("DY").a("点击 翻转", v12_1);
                                v7_4.clicks();
                                v5_6.v(1500);
                            }
                        } else {
                            String v12_2 = new Object[0];
                            timber.log.Timber.a.v("DY").a("点击 翻转摄像头", v12_2);
                            v7_0.clicks();
                            v5_6.v(1500);
                        }
                    }
                    ((com.yunke.rpa.windows.a1) v6_10.getValue()).getClass();
                    com.yunke.rpa.windows.a1.a("准备开始直播");
                    com.yunke.rpa.business.scripts.douyin.m.q();
                    if (v5_6.y("拍摄一段全新视频").s(1000) != null) {
                        long v6_8 = v5_6.x("取消").s(1000);
                        if (v6_8 != 0) {
                            v5_6.d(v6_8.unwrap());
                        }
                    }
                    int v5_0;
                    v5_6.v(1500);
                    long v6_13 = v5_6.c("TextView").I(kotlin.collections.o.m(new String[] {"开始视频直播", "开启聊天室直播"}))).s(10000);
                    if (v6_13 == 0) {
                        v5_0 = 0;
                    } else {
                        if (!v6_13.clickable()) {
                            v5_6.d(v6_13.unwrap());
                        } else {
                            v6_13.click();
                        }
                        String v8_0 = new Object[0];
                        timber.log.Timber.a.v("DY").a("点击 开始视频直播", v8_0);
                        v5_6.v(5000);
                        v5_0 = kotlin.l.a;
                    }
                    if (v5_0 != 0) {
                        int v5_1 = 8;
                        while (v5_1 > 0) {
                            com.yunke.rpa.util.By v15 = com.yunke.rpa.util.By.a;
                            String v16 = v4_15;
                            if (v15.c("TextView").I(kotlin.collections.o.m(new String[] {"直播已结束", "试播已结束"}))).s(300) == null) {
                                if (v15.c("TextView").F("开始视频直播").s(300) == null) {
                                    if (v15.c("ImageView").i("关闭").s(500) == null) {
                                        if (v15.g("在线观众").s(300) == null) {
                                            if (v15.x("试播中").s(300) != null) {
                                                long v4_13 = com.yunke.rpa.util.By.a;
                                                if (v4_13.c("TextView").I(kotlin.collections.o.m(new String[] {"直播已结束", "试播已结束"}))).s(300) == null) {
                                                    if (v4_13.c("TextView").F("开始视频直播").s(300) == null) {
                                                        if (v4_13.c("ImageView").i("关闭").s(500) == null) {
                                                            if (v4_13.g("在线观众").s(300) == null) {
                                                                if (v4_13.x("试播中").s(300) == null) {
                                                                    if (p22 != null) {
                                                                        p22.invoke("未进入直播间");
                                                                    }
                                                                    return v16;
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                        if (com.yunke.live.YKLiveService.Companion.getInstance().isLiving()) {
                                                            com.yunke.rpa.YKRpaService v1_13 = com.yunke.rpa.business.scripts.douyin.m.i;
                                                            if (v1_13 == null) {
                                                                v1_13 = "";
                                                            }
                                                            com.yunke.rpa.business.scripts.douyin.m.g = new com.yunke.rpa.business.scripts.douyin.h(p18, v1_13);
                                                            int v0_3 = com.yunke.rpa.business.scripts.douyin.m.r();
                                                            com.yunke.rpa.YKRpaService v1_14 = com.yunke.rpa.business.scripts.douyin.m.g;
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_14);
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_3, "packageName");
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_14, "delegate");
                                                            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v1_14;
                                                            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = v0_3;
                                                            com.yunke.rpa.business.scripts.douyin.m.a = 1;
                                                            com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
                                                            p23.invoke();
                                                            return 1;
                                                        } else {
                                                            if (p22 != null) {
                                                                p22.invoke("已关播");
                                                            }
                                                            return v16;
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            }
                            v15.v(1000);
                            v5_1--;
                            v4_15 = v16;
                        }
                        v16 = v4_15;
                    } else {
                        if (p22 != null) {
                            p22.invoke("【开始视频直播】未找到");
                        }
                        return 0;
                    }
                } else {
                    if (p22 != null) {
                        p22.invoke("已关播");
                    }
                    return 0;
                }
            } else {
                if (p22 != null) {
                    p22.invoke("【开直播】未找到");
                }
                return 0;
            }
        } else {
            if (p22 != null) {
                p22.invoke("已关播");
            }
            return 0;
        }
    }

    public static boolean l(String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "content");
        if (!com.yunke.rpa.business.scripts.douyin.m.b) {
            if (!com.yunke.rpa.business.scripts.douyin.m.c) {
                com.yunke.rpa.business.scripts.douyin.m.d = 1;
                com.yunke.rpa.business.scripts.douyin.m.a();
                com.yunke.rpa.business.scripts.douyin.m.p();
                com.yunke.rpa.business.scripts.douyin.n.h();
                com.yunke.rpa.business.scripts.douyin.n.j();
                com.yunke.rpa.util.By v2 = com.yunke.rpa.util.By.a;
                boolean v3_5 = v2.g("更多 按钮").s(500);
                if (!v3_5) {
                    boolean v3_9 = v2.h("更多").j("按钮").s(500);
                    if (!v3_9) {
                        boolean v3_16;
                        boolean v3_10 = com.yunke.rpa.business.scripts.douyin.m.r();
                        String v7_2 = new StringBuilder();
                        v7_2.append(v3_10);
                        v7_2.append(":id/zdl");
                        boolean v3_15 = v2.o(v7_2.toString()).g("RelativeLayout").s(500);
                        Boolean v8 = 0;
                        if (!v3_15) {
                            v3_16 = 0;
                        } else {
                            v3_16 = Boolean.valueOf(v3_15.click());
                        }
                        if (!v3_16) {
                            boolean v3_21 = v2.o("com.ss.android.ugc.aweme:id/zdl").g("RelativeLayout").s(500);
                            if (v3_21) {
                                v8 = Boolean.valueOf(v3_21.click());
                            }
                            if (v8 == null) {
                                String v12_5 = new Object[0];
                                timber.log.Timber.a.v("DY").r("未找到：【更多 按钮】", v12_5);
                                com.yunke.rpa.business.scripts.douyin.m.a();
                                com.yunke.rpa.business.scripts.douyin.m.d = 0;
                                return 0;
                            }
                        }
                    } else {
                        v3_9.click();
                    }
                } else {
                    v3_5.click();
                }
                v2.v(1000);
                boolean v3_25 = v2.x("评论").s(500);
                if (v3_25) {
                    boolean v3_26 = v3_25.parent();
                    if (v3_26) {
                        boolean v3_27 = v3_26.parent();
                        if (v3_27) {
                            v3_27.click();
                            v2.v(1200);
                            boolean v3_2 = v2.c("EditText").s(500);
                            if (!v3_2) {
                                String v12_1 = new Object[0];
                                timber.log.Timber.a.v("DY").r("未找到 【输入框】", v12_1);
                                com.yunke.rpa.business.scripts.douyin.m.d = 0;
                                return 0;
                            } else {
                                v3_2.click();
                                if ((p12 != null) && ((p12.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(p12, "null")))) {
                                    StringBuilder v9_5 = new StringBuilder();
                                    v9_5.append("@");
                                    v9_5.append(p12);
                                    v9_5.append(" ");
                                    v9_5.append(p11);
                                    p11 = v9_5.toString();
                                }
                                v3_2.setText(p11);
                                v2.v(1000);
                                String v11_6 = v2.c("Button").F("发送").s(500);
                                if (v11_6 == null) {
                                    String v12_4 = new Object[0];
                                    timber.log.Timber.a.v("DY").r("未找到 【发送】", v12_4);
                                    com.yunke.rpa.business.scripts.douyin.m.d = 0;
                                    return 0;
                                } else {
                                    v11_6.click();
                                    com.yunke.rpa.business.scripts.douyin.m.d = 0;
                                    return 1;
                                }
                            }
                        }
                    }
                }
                String v12_6 = new Object[0];
                timber.log.Timber.a.v("DY").r("未找到：【评论】", v12_6);
                com.yunke.rpa.business.scripts.douyin.m.d = 0;
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static void m()
    {
        com.yunke.rpa.util.By v0 = com.yunke.rpa.util.By.a;
        if (v0.x("长按可以发布图片啦").L(1).s(1000) != null) {
            long v7_0 = new Object[0];
            timber.log.Timber.a.v("DY").a("点击 返回", v7_0);
            v0.b();
            v0.v(1000);
        }
        com.yunke.rpa.model.UiObject v1_6 = v0.x("不再提醒").L(1).s(200);
        if (v1_6 != null) {
            Object[] v5_1 = new Object[0];
            timber.log.Timber.a.v("DY").a("点击 不再提醒", v5_1);
            v1_6.clicks();
            v0.v(1000);
        }
        return;
    }

    public static void n(android.view.accessibility.AccessibilityNodeInfo p10)
    {
        if (p10.getChildCount() > 0) {
            java.util.ArrayList v0_7 = new java.util.ArrayList();
            kotlin.collections.ArrayDeque v3_0 = (p10.getChildCount() - 1);
            while ((-1 < v3_0) && (v0_7.size() < 10)) {
                CharSequence v5_4 = p10.getChild(v3_0);
                if (v5_4 != null) {
                    String v6_0 = 0;
                    CharSequence v5_6;
                    if (v5_4.getChildCount() <= 0) {
                        CharSequence v5_5 = v5_4.getText();
                        if (v5_5 == null) {
                            v5_6 = 0;
                        } else {
                            v5_6 = v5_5.toString();
                        }
                    } else {
                        CharSequence v5_7 = v5_4.getChild(0);
                        if (v5_7 != null) {
                            if (v5_7.getChildCount() <= 0) {
                                CharSequence v5_8 = v5_7.getText();
                                if (v5_8 == null) {
                                } else {
                                    v5_6 = v5_8.toString();
                                }
                            } else {
                                CharSequence v5_9 = v5_7.getChild(0);
                                if (v5_9 == null) {
                                } else {
                                    CharSequence v5_10 = v5_9.getText();
                                    if (v5_10 == null) {
                                    } else {
                                        v5_6 = v5_10.toString();
                                    }
                                }
                            }
                        } else {
                        }
                    }
                    if ((v5_6 != null) && ((v5_6.length() != 0) && (kotlin.text.StringsKt__StringsKt.T0(v5_6).toString().length() != 0))) {
                        int v7_2;
                        int v7_0 = com.yunke.rpa.business.scripts.douyin.c.a;
                        if ((v7_0 == 0) || (!v7_0.isEmpty())) {
                            int v7_1 = v7_0.iterator();
                            while (v7_1.hasNext()) {
                                if (kotlin.text.StringsKt__StringsKt.K(v5_6, ((String) v7_1.next()), 0, 2, 0)) {
                                    v7_2 = 1;
                                }
                            }
                            v7_2 = 0;
                        }
                        int v7_3 = (v7_2 ^ 1);
                    } else {
                        v7_3 = 0;
                    }
                    if (v7_3 != 0) {
                        if (v5_6 != null) {
                            int v7_5 = new char[3];
                            v7_5 = {8206, 42, 32};
                            CharSequence v5_1 = kotlin.text.StringsKt__StringsKt.W0(v5_6, v7_5);
                            if (v5_1 != null) {
                                v6_0 = kotlin.text.StringsKt__StringsKt.U0(v5_1).toString();
                            }
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_0);
                        v0_7.add(v6_0);
                    }
                }
                v3_0--;
            }
            boolean v10_3 = kotlin.collections.CollectionsKt___CollectionsKt.u0(v0_7);
            if (!v10_3.isEmpty()) {
                java.util.ArrayList v0_4 = new java.util.ArrayList();
                boolean v10_4 = v10_3.iterator();
                while (v10_4.hasNext()) {
                    Object v1_3 = v10_4.next();
                    if (!com.yunke.rpa.business.scripts.douyin.m.k.contains(((String) v1_3))) {
                        v0_4.add(v1_3);
                    }
                }
                if (!v0_4.isEmpty()) {
                    com.yunke.rpa.business.scripts.douyin.m.h(v0_4);
                }
                return;
            } else {
                java.util.ArrayList v0_5 = new Object[0];
                timber.log.Timber.a.v("DY").p("未提取到有效评论", v0_5);
                return;
            }
        } else {
            java.util.ArrayList v0_1 = new Object[0];
            timber.log.Timber.a.v("DY").p("评论节点为空，跳过处理", v0_1);
            return;
        }
    }

    public static void o(String p3)
    {
        com.yunke.rpa.business.interaction.dataengine.g0 v0_5 = timber.log.Timber.a.v("DY");
        String v1_4 = new StringBuilder();
        v1_4.append("收到新评论：");
        v1_4.append(p3);
        Object[] v2_1 = new Object[0];
        v0_5.k(v1_4.toString(), v2_1);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.rpa.business.scripts.douyin.k.b, p3)) {
            com.yunke.rpa.business.scripts.douyin.k.b = p3;
            com.yunke.rpa.business.interaction.dataengine.g0 v0_4 = com.yunke.rpa.business.scripts.douyin.k.a;
            if (v0_4 != null) {
                com.android.lib.base.utils.g v3_1 = com.android.lib.base.utils.g.c(p3);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "of(...)");
                v0_4.c(v3_1);
            }
        }
        return;
    }

    public static void p()
    {
        try {
            Throwable v0_0 = com.yunke.rpa.util.By.a;
            long v1_5 = v0_0.x("我知道了").s(200);
        } catch (Throwable v0_1) {
            timber.log.Timber.a.s(v0_1);
            return;
        }
        if (v1_5 != 0) {
            v0_0.d(v1_5.unwrap());
            Object[] v3_1 = new Object[0];
            timber.log.Timber.a.a("点击 我知道了", v3_1);
            v0_0.v(1000);
        }
        return;
    }

    public static void q()
    {
        if (com.yunke.api.live.LiveConfig.a.k()) {
            timber.log.Timber$b v0_2 = com.yunke.rpa.util.By.a;
            android.view.accessibility.AccessibilityNodeInfo v2_1 = v0_2.c("TextView").I(kotlin.collections.o.m(new String[] {"所有人可见", "试播"}))).s(1500);
            if (v2_1 != null) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_1.text(), "试播")) {
                    long v3_4 = v2_1.parent();
                    if (v3_4 == 0) {
                        v2_1.clicks();
                    } else {
                        v3_4.click();
                    }
                    v0_2.v(1500);
                    android.view.accessibility.AccessibilityNodeInfo v2_4 = v0_2.c("TextView").F("试播").s(2000);
                    if (v2_4 != null) {
                        com.yunke.rpa.model.UiObject v7 = v2_4.parent();
                        if (v7 == null) {
                            v0_2.d(v2_4.unwrap());
                        } else {
                            v7.click();
                        }
                        v0_2.v(1500);
                    }
                    com.yunke.rpa.model.UiObject v1_0 = com.yunke.rpa.business.scripts.douyin.l.a(v0_2, "TextView", "完成", 2000);
                    if (v1_0 != null) {
                        v1_0.clicks();
                        v0_2.v(1500);
                    }
                } else {
                    com.yunke.rpa.model.UiObject v1_4 = new Object[0];
                    timber.log.Timber.a.v("DY").a("已是试播模式", v1_4);
                    return;
                }
            }
        }
        return;
    }

    public static String r()
    {
        if (!com.yunke.api.live.LiveConfig.a.B()) {
            return "com.ss.android.ugc.aweme";
        } else {
            return "com.ss.android.ugc.livepro";
        }
    }

    public static boolean s()
    {
        com.yunke.rpa.business.scripts.douyin.m.m();
        String v0_0 = com.yunke.rpa.util.By.a;
        Object[] v2_0 = v0_0.c("TextView").i("我，按钮").s(1500);
        if (v2_0 == null) {
            v2_0 = v0_0.x("我").i("我，按钮").s(2000);
        }
        if (v2_0 != null) {
            v2_0.clicks();
            v0_0.v(2000);
            com.yunke.api.live.model.LiveLoginInfo v9_1 = new com.yunke.api.live.model.LiveLoginInfo(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
            Object[] v2_18 = com.yunke.rpa.business.scripts.douyin.f.b("获赞");
            Object[] v10_29 = com.yunke.rpa.business.scripts.douyin.f.b("互关");
            boolean v11_11 = com.yunke.rpa.business.scripts.douyin.f.b("关注");
            int v12_2 = com.yunke.rpa.business.scripts.douyin.f.b("粉丝");
            v9_1.setBeLikeCount(v2_18);
            v9_1.setFollowEachCount(v10_29);
            v9_1.setFollowOtherCount(v11_11);
            v9_1.setBeFollowCount(v12_2);
            boolean v11_12 = new Object[0];
            timber.log.Timber.a.a(v9_1.toString(), v11_12);
            String v0_4 = com.yunke.rpa.business.scripts.douyin.l.a(v0_0, "TextView", "抖音号", 3000);
            if (v0_4 == null) {
                String v0_31 = 0;
                do {
                    long v13_7 = com.yunke.live.YKLiveService.Companion;
                    if (!v13_7.getInstance().isLiving()) {
                        break;
                    }
                    v0_31++;
                    if (v13_7.getInstance().isLiving()) {
                        long v13_16 = ((int) (((double) ((Number) com.yunke.rpa.business.scripts.c.b.getValue()).intValue()) * 4605380978949069210));
                        kotlin.c v14_6 = com.yunke.rpa.business.scripts.c.c;
                        com.yunke.rpa.util.By.a.u((((Number) v14_6.getValue()).intValue() / 2), ((int) (((double) v13_16) * 4596373779694328218)), (((Number) v14_6.getValue()).intValue() / 2), v13_16, 500);
                        boolean v11_3 = new Object[0];
                        timber.log.Timber.a.v("DY").a("向上滚动", v11_3);
                    }
                    com.yunke.rpa.util.By.a.v(700);
                } while(v0_31 < 5);
                String v0_1 = com.yunke.rpa.util.By.a;
                if ((v0_1.c("android.widget.SeekBar").L(1).s(2000) != null) && (v0_1.x("更换背景").L(1).s(1500) != null)) {
                    Object[] v10_15 = v0_1.f("关闭").L(1).s(1500);
                    if (v10_15 != null) {
                        if ((!v10_15.isEnabled()) || (!v10_15.isClickable())) {
                            v10_15.clicks();
                        } else {
                            v10_15.click();
                        }
                        v0_1.v(1500);
                    }
                }
                v0_1.v(2000);
                v0_4 = v0_1.c("TextView").K("抖音号").s(3000);
            }
            if ((v0_4 == null) || (android.text.TextUtils.isEmpty(v0_4.getText()))) {
                return 0;
            } else {
                Object[] v2_8 = String.valueOf(v0_4.getText()).substring(4);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_8, "substring(...)");
                String v4_3 = timber.log.Timber.a;
                timber.log.Timber$b v5_0 = v4_3.v("DY");
                Object[] v10_17 = new StringBuilder();
                v10_17.append("抖音号：");
                v10_17.append(v2_8);
                boolean v11_7 = new Object[0];
                v5_0.k(v10_17.toString(), v11_7);
                v9_1.setId(v2_8);
                timber.log.Timber$b v5_1 = v0_4.bounds();
                Object[] v10_22 = ((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue();
                boolean v11_8 = com.yunke.rpa.util.By.a;
                long v13_5 = v11_8.f("用户头像").g("android.widget.ImageView").s(3000);
                String v15_0 = 0;
                if (v13_5 == 0) {
                    String v0_5 = v0_4.parent();
                    if (v0_5 != null) {
                        String v0_6 = v0_5.parent();
                        if (v0_6 != null) {
                            String v0_7 = v0_6.parent();
                            if (v0_7 != null) {
                                String v0_8 = v0_7.parent();
                                if ((v0_8 != null) && (v0_8.childCount() > 0)) {
                                    String v0_9 = v0_8.child(0);
                                    if ((v0_9 != null) && (v0_9.childCount() > 0)) {
                                        String v0_10 = v0_9.child(0);
                                        if (v0_10 != null) {
                                            v15_0 = v0_10.text();
                                        }
                                        String v0_11 = String.valueOf(v15_0);
                                        v9_1.setName(v0_11);
                                        timber.log.Timber$b v1_3 = v4_3.v("DY");
                                        Object[] v2_10 = new StringBuilder();
                                        v2_10.append("抖音昵称：");
                                        v2_10.append(v0_11);
                                        Object[] v2_11 = new Object[0];
                                        v1_3.k(v2_10.toString(), v2_11);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    String v0_16 = com.yunke.rpa.util.BySelector.o(v11_8.c("TextView").c(v5_1.left, v13_5.bounds().top, v10_22, v5_1.bottom), 0, 1, 0);
                    timber.log.Timber$b v1_5 = "";
                    if (v0_16 != null) {
                        String v0_17 = v0_16.iterator();
                        while (v0_17.hasNext()) {
                            String v4_8 = ((com.yunke.rpa.model.UiObject) v0_17.next());
                            if ((android.text.TextUtils.equals(v4_8.getText(), v4_8.desc())) && (String.valueOf(v4_8.getText()).length() > 0)) {
                                v1_5 = String.valueOf(v4_8.getText());
                                v9_1.setName(v1_5);
                                timber.log.Timber$b v5_9 = timber.log.Timber.a.v("DY");
                                String v4_9 = v4_8.getText();
                                Object[] v10_26 = new StringBuilder();
                                v10_26.append("抖音昵称：");
                                v10_26.append(v4_9);
                                Object[] v10_27 = new Object[0];
                                v5_9.k(v10_26.toString(), v10_27);
                            }
                        }
                    }
                    if ((!android.text.TextUtils.isEmpty(v1_5)) && (!android.text.TextUtils.isEmpty(v2_8))) {
                        v13_5.clicks();
                        String v0_20 = com.yunke.rpa.util.By.a;
                        v0_20.v(3000);
                        timber.log.Timber$b v1_8 = v0_20.x("保存头像").s(3000);
                        if (v1_8 != null) {
                            v1_8.clicks();
                        }
                        com.yunke.rpa.business.scripts.douyin.m.f = (com.yunke.rpa.business.scripts.douyin.m.f + 1);
                        v0_20.v(2000);
                        v0_20.b();
                        v0_20.v(1000);
                        String v0_23 = i.e.a(com.yunke.api.live.model.LivePlatform.DY.getNameStr());
                        if (v0_23 != null) {
                            v9_1.setHeadUrl(v0_23.getAbsolutePath());
                        }
                    }
                }
                String v0_28 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
                timber.log.Timber$b v1_13 = com.yunke.api.live.model.LivePlatform.DY.getValue();
                Object[] v2_13 = new StringBuilder();
                v2_13.append("home_platform_login_info");
                v2_13.append(v1_13);
                v0_28.putString(v2_13.toString(), com.yunke.base.utils.JsonUtils.a.d(v9_1));
                return 1;
            }
        } else {
            timber.log.Timber$b v1_16 = new Object[0];
            timber.log.Timber.a.v("DY").k("获取昵称失败，未找到我按钮", v1_16);
            return 0;
        }
    }

    public static void t()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DyScript$refreshChangeGroupPurchasePrompt$1(0), 3, 0);
        return;
    }

    public static void u()
    {
        com.yunke.rpa.business.scripts.douyin.m.g = 0;
        com.yunke.rpa.business.scripts.douyin.m.f = 0;
        com.yunke.rpa.business.scripts.douyin.m.c = 0;
        com.yunke.rpa.business.scripts.douyin.m.b = 0;
        com.yunke.rpa.business.scripts.douyin.m.d = 0;
        com.yunke.rpa.business.scripts.douyin.m.h = 0;
        com.yunke.rpa.business.scripts.douyin.m.i = 0;
        com.yunke.rpa.business.scripts.douyin.m.k.clear();
        com.yunke.rpa.business.scripts.douyin.m.a = 0;
        com.yunke.rpa.business.scripts.douyin.m.v();
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
        return;
    }

    public static void v()
    {
        int v0_0 = com.yunke.rpa.business.scripts.douyin.m.e;
        if (v0_0 != 0) {
            v0_0.b = 1;
            if (!v0_0.isInterrupted()) {
                Thread.interrupted();
            }
        }
        com.yunke.rpa.business.scripts.douyin.m.e = 0;
        return;
    }
}
