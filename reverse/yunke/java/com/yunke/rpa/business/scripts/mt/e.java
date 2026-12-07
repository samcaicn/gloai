package com.yunke.rpa.business.scripts.mt;
public abstract class e {

    public static boolean a()
    {
        String v2_14;
        timber.log.Timber$a v0_0 = com.yunke.rpa.util.By.a;
        String v2_28 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "商品", 2000);
        String v5_0 = 0;
        if (v2_28 == null) {
            v2_14 = 0;
        } else {
            Object[] v8 = new Object[0];
            timber.log.Timber.a.a("点击 商品", v8);
            v0_0.d(v2_28.unwrap());
            v0_0.v(2000);
            v2_14 = kotlin.l.a;
        }
        if (v2_14 != null) {
            String v2_22;
            String v2_21 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "添加直播商品", 3000);
            if (v2_21 == null) {
                v2_22 = 0;
            } else {
                int v10_1 = new Object[0];
                timber.log.Timber.a.a("点击 添加", v10_1);
                String v2_23 = v2_21.parent();
                if (v2_23 != null) {
                    v2_23.click();
                }
                v0_0.v(2500);
                v2_22 = kotlin.l.a;
            }
            if (v2_22 != null) {
                String v2_26;
                String v2_25 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "多选", 3000);
                if (v2_25 == null) {
                    v2_26 = 0;
                } else {
                    int v12_1 = new Object[0];
                    timber.log.Timber.a.a("点击 多选", v12_1);
                    String v2_27 = v2_25.parent();
                    if (v2_27 != null) {
                        v2_27.click();
                    }
                    v0_0.v(1000);
                    v2_26 = kotlin.l.a;
                }
                if (v2_26 != null) {
                    String v2_4 = 1;
                    timber.log.Timber$a v0_8 = v0_0.c("android.widget.ScrollView").L(1).s(3000);
                    if (v0_8 != null) {
                        timber.log.Timber$a v0_9 = v0_8.bounds();
                        java.util.HashSet v11_3 = new java.util.HashSet();
                        int v12_0 = 0;
                        while(true) {
                            String v16;
                            com.yunke.rpa.model.UiObject v13_8 = com.yunke.rpa.util.BySelector.o(com.yunke.rpa.util.By.a.c("android.widget.TextView").K("商品ID：").L(v2_4), 0, v2_4, v5_0);
                            if ((v13_8 == null) || (v13_8.isEmpty())) {
                                break;
                            }
                            int v15 = v13_8.size();
                            v16 = v2_4;
                            String v2_31 = new StringBuilder();
                            v2_31.append("找到商品数：");
                            v2_31.append(v15);
                            String v5_6 = new Object[0];
                            timber.log.Timber.a.a(v2_31.toString(), v5_6);
                            String v2_33 = v13_8.iterator();
                            String v5_2 = 0;
                            while (v2_33.hasNext()) {
                                com.yunke.rpa.model.UiObject v13_2 = ((com.yunke.rpa.model.UiObject) v2_33.next());
                                if (v11_3.add(v13_2.text())) {
                                    com.yunke.rpa.model.UiObject v9_3 = v13_2.parent();
                                    if ((v9_3 != null) && (v9_3.childCount() != 0)) {
                                        com.yunke.rpa.model.UiObject v9_4 = v9_3.child(0);
                                        if (v9_4 != null) {
                                            v9_4.click();
                                            v12_0++;
                                            com.yunke.rpa.util.By.a.v(500);
                                            v5_2 = v16;
                                        }
                                    }
                                }
                                String v5_4;
                                timber.log.Timber$a v0_1 = timber.log.Timber.a;
                                Object[] v1_2 = new StringBuilder();
                                v1_2.append("选中商品数：");
                                v1_2.append(v12_0);
                                String v2_7 = new Object[0];
                                v0_1.a(v1_2.toString(), v2_7);
                                Object[] v1_4 = com.yunke.rpa.util.By.a;
                                String v2_9 = com.yunke.rpa.business.scripts.douyin.i.a(v1_4, "TextView", "添加到货架", 2000);
                                if (v2_9 == null) {
                                    v5_4 = 0;
                                } else {
                                    String v2_10 = v2_9.parent();
                                    if (v2_10 != null) {
                                        v2_10.click();
                                    }
                                    String v2_11 = new Object[0];
                                    v0_1.a("点击 添加到货架", v2_11);
                                    v1_4.v(3000);
                                    com.yunke.rpa.business.scripts.mt.e.c();
                                    v1_4.v(1000);
                                    v5_4 = kotlin.l.a;
                                }
                                if (v5_4 != null) {
                                    return v16;
                                } else {
                                    Object[] v1_5 = new Object[0];
                                    v0_1.r("未找到 添加到货架", v1_5);
                                    com.yunke.rpa.business.scripts.mt.e.c();
                                    return 0;
                                }
                            }
                            if (v5_2 != null) {
                                com.yunke.rpa.util.By v17 = com.yunke.rpa.util.By.a;
                                v17.u(v0_9.centerX(), (v0_9.bottom - 50), v0_9.centerX(), (v0_9.bottom + -1000), 700);
                                v17.v(500);
                                v2_4 = v16;
                                v5_0 = 0;
                            }
                        }
                        v16 = v2_4;
                    } else {
                        Object[] v1_6 = new Object[0];
                        timber.log.Timber.a.r("未找到 ScrollView", v1_6);
                        com.yunke.rpa.business.scripts.mt.e.c();
                        return 0;
                    }
                } else {
                    Object[] v1_7 = new Object[0];
                    timber.log.Timber.a.a("未找到 多选", v1_7);
                    com.yunke.rpa.business.scripts.mt.e.c();
                    return 0;
                }
            } else {
                Object[] v1_8 = new Object[0];
                timber.log.Timber.a.a("未找到 添加", v1_8);
                return 0;
            }
        } else {
            Object[] v1_9 = new Object[0];
            timber.log.Timber.a.a("未找到商品", v1_9);
            return 0;
        }
    }

    public static boolean b(int p17)
    {
        String v3_12;
        Object[] v1_0 = com.yunke.rpa.util.By.a;
        String v3_2 = v1_0.c("android.widget.TextView").F("更多").L(1).s(5000);
        int v8_2 = 0;
        if (v3_2 == null) {
            v3_12 = 0;
        } else {
            String v3_13 = v3_2.parent();
            if (v3_13 != null) {
                String v3_16 = v3_13.parent();
                if (v3_16 != null) {
                    String v3_18 = v3_16.child((v3_16.childCount() - 1));
                    if (v3_18 != null) {
                        v3_18.clicks();
                    }
                    int v10_14 = new Object[0];
                    timber.log.Timber.a.a("点击 购物车", v10_14);
                    v1_0.v(5000);
                    v3_12 = kotlin.l.a;
                    if (v3_12 != null) {
                        Object[] v2_13 = com.yunke.rpa.business.scripts.douyin.l.a(v1_0, "android.widget.TextView", "直播商品", 5000);
                        if (v2_13 != null) {
                            Object[] v2_23;
                            int v10_15 = v2_13.text();
                            if ((android.text.TextUtils.isEmpty(v10_15)) || ((!kotlin.text.StringsKt__StringsKt.K(v10_15, "(", 0, 2, 0)) || (!kotlin.text.StringsKt__StringsKt.K(v10_15, ")", 0, 2, 0)))) {
                                v2_23 = 0;
                            } else {
                                Object[] v2_21 = v10_15.substring((kotlin.text.StringsKt__StringsKt.U(v10_15, "(", 0, 0, 6, 0) + 1), kotlin.text.StringsKt__StringsKt.U(v10_15, ")", 0, 0, 6, 0));
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_21, "substring(...)");
                                Object[] v2_22 = kotlin.text.s.l(v2_21);
                                if (v2_22 == null) {
                                } else {
                                    v2_23 = v2_22.intValue();
                                }
                            }
                            String v3_26 = timber.log.Timber.a;
                            int v5_4 = new StringBuilder();
                            v5_4.append("goodsCount:");
                            v5_4.append(v2_23);
                            long v6_1 = new Object[0];
                            v3_26.a(v5_4.toString(), v6_1);
                            if ((v2_23 != null) && (v2_23 >= p17)) {
                                Object[] v2_25 = com.yunke.rpa.business.scripts.douyin.i.a(v1_0, "TextView", "取消", 500);
                                if (v2_25 != null) {
                                    Object[] v2_26 = v2_25.parent();
                                    if (v2_26 != null) {
                                        v2_26.click();
                                    }
                                    Object[] v2_0 = new Object[0];
                                    v3_26.a("点击 取消", v2_0);
                                    v1_0.v(2000);
                                }
                                Object[] v1_3 = v1_0.c("android.widget.ScrollView").L(1).s(3000);
                                if (v1_3 != null) {
                                    Object[] v1_4 = v1_3.bounds();
                                    Object[] v2_2 = v1_4.top;
                                    int v10_4 = new StringBuilder();
                                    v10_4.append("scrollViewNodeBounds: ");
                                    v10_4.append(v2_2);
                                    int v10_5 = new Object[0];
                                    v3_26.a(v10_4.toString(), v10_5);
                                    Object[] v2_4 = 0;
                                    while (v2_4 < (p17 + 9)) {
                                        int v10_6 = com.yunke.rpa.util.By.a;
                                        v8_2 = v10_6.s("com.meituan.mliveanchor").g("TextView").F(String.valueOf(p17)).L(1).c(0, 1357, 145, 2364).s(300);
                                        if (v8_2 == 0) {
                                            String v11_3 = timber.log.Timber.a;
                                            long v12_2 = new StringBuilder();
                                            v12_2.append("还未找到第");
                                            v12_2.append(p17);
                                            v12_2.append(" 个商品");
                                            long v12_3 = new Object[0];
                                            v11_3.a(v12_2.toString(), v12_3);
                                            String v3_11 = v11_3;
                                            v10_6.u(v1_4.centerX(), 2314, v1_4.centerX(), 1770, 400);
                                            v2_4++;
                                            v10_6.v(200);
                                            if (v10_6.c("TextView").F("已经到底啦").s(100) != null) {
                                                long v0_1 = new Object[0];
                                                v3_11.a("已经到底啦", v0_1);
                                                break;
                                            }
                                        } else {
                                            Object[] v2_6 = new StringBuilder();
                                            v2_6.append("找到第");
                                            v2_6.append(p17);
                                            v2_6.append(" 个商品");
                                            Object[] v2_7 = new Object[0];
                                            timber.log.Timber.a.a(v2_6.toString(), v2_7);
                                            break;
                                        }
                                    }
                                    if (v8_2 == 0) {
                                        com.yunke.rpa.business.scripts.mt.e.d();
                                        return 0;
                                    } else {
                                        long v0_3 = v8_2.parent();
                                        if (v0_3 != 0) {
                                            long v0_4 = v0_3.parent();
                                            if (v0_4 != 0) {
                                                long v0_5 = v0_4.parent();
                                                if (v0_5 != 0) {
                                                    long v0_6 = v0_5.parent();
                                                    if (v0_6 != 0) {
                                                        long v0_7 = v0_6.bounds();
                                                        Object[] v2_9 = com.yunke.rpa.util.By.a;
                                                        long v0_10 = v2_9.c("TextView").F("讲解").c(v0_7.left, v0_7.top, v0_7.right, v0_7.bottom).s(500);
                                                        if (v0_10 == 0) {
                                                            Object[] v2_10 = new Object[0];
                                                            timber.log.Timber.a.r("未找到 讲解", v2_10);
                                                            com.yunke.rpa.business.scripts.mt.e.d();
                                                            return 0;
                                                        } else {
                                                            long v0_12 = v0_10.parent();
                                                            if (v0_12 != 0) {
                                                                v0_12.click();
                                                            }
                                                            Object[] v1_7 = new Object[0];
                                                            timber.log.Timber.a.a("点击 讲解", v1_7);
                                                            v2_9.v(1500);
                                                            com.yunke.rpa.business.scripts.mt.e.d();
                                                            return 1;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        Object[] v2_11 = new Object[0];
                                        timber.log.Timber.a.r("未找到 讲解", v2_11);
                                        com.yunke.rpa.business.scripts.mt.e.d();
                                        return 1;
                                    }
                                } else {
                                    long v0_16 = new Object[0];
                                    v3_26.r("未找到 ScrollView", v0_16);
                                    com.yunke.rpa.business.scripts.mt.e.d();
                                    return 0;
                                }
                            } else {
                                long v0_17 = new Object[0];
                                v3_26.r("goodsCount < index", v0_17);
                                com.yunke.rpa.business.scripts.mt.e.d();
                                return 0;
                            }
                        } else {
                            Object[] v1_10 = new Object[0];
                            timber.log.Timber.a.r("未找到 直播商品", v1_10);
                            return 0;
                        }
                    } else {
                        Object[] v1_11 = new Object[0];
                        timber.log.Timber.a.r("未找到 更多", v1_11);
                        return 0;
                    }
                }
            }
            Object[] v1_12 = new Object[0];
            timber.log.Timber.a.r("未找到 更多", v1_12);
            return 0;
        }
    }

    public static void c()
    {
        com.yunke.rpa.util.By v0 = com.yunke.rpa.util.By.a;
        if (v0.c("android.widget.TextView").F("添加直播商品").c(0, 0, ((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue(), 300).s(500) != null) {
            v0.b();
            v0.v(1500);
        }
        com.yunke.rpa.business.scripts.mt.e.d();
        return;
    }

    public static void d()
    {
        com.yunke.rpa.util.By v0 = com.yunke.rpa.util.By.a;
        if (com.yunke.rpa.business.scripts.douyin.l.a(v0, "android.widget.TextView", "直播商品(", 500) != null) {
            v0.b();
        }
        return;
    }
}
