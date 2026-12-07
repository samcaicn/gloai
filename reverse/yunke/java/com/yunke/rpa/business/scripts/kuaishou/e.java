package com.yunke.rpa.business.scripts.kuaishou;
public abstract class e {

    public static boolean a(int p24, j4.a p25, j4.a p26)
    {
        com.yunke.rpa.util.By v3_8;
        timber.log.Timber$a v1_0 = com.yunke.rpa.util.By.a;
        int v5_0 = 100;
        com.yunke.rpa.util.By v3_7 = v1_0.c("TextView").F("售卖商品").C(1).s(100);
        int v10 = 0;
        if (v3_7 == null) {
            v3_8 = 0;
        } else {
            com.yunke.rpa.model.UiObject v12_4 = new Object[0];
            timber.log.Timber.a.a("点击【售卖商品】", v12_4);
            v3_7.clicks();
            v1_0.v(2000);
            v3_8 = kotlin.l.a;
        }
        if (v3_8 != null) {
            int v11_6;
            com.yunke.rpa.util.By v3_17;
            com.yunke.rpa.util.By v3_16 = v1_0.c("TextView").J("小黄车商品\\(\\d+\\)").s(5000);
            if (v3_16 == null) {
                v11_6 = 0;
                v3_17 = 0;
            } else {
                int v11_7 = v3_16.text();
                if ((android.text.TextUtils.isEmpty(v11_7)) || ((!kotlin.text.StringsKt__StringsKt.K(v11_7, "(", 0, 2, 0)) || (!kotlin.text.StringsKt__StringsKt.K(v11_7, ")", 0, 2, 0)))) {
                    v3_17 = 0;
                } else {
                    com.yunke.rpa.util.By v3_26 = v11_7.substring((kotlin.text.StringsKt__StringsKt.U(v11_7, "(", 0, 0, 6, 0) + 1), kotlin.text.StringsKt__StringsKt.U(v11_7, ")", 0, 0, 6, 0));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_26, "substring(...)");
                    com.yunke.rpa.util.By v3_27 = kotlin.text.s.l(v3_26);
                    if (v3_27 == null) {
                    } else {
                        v3_17 = v3_27.intValue();
                    }
                }
                v11_6 = kotlin.l.a;
            }
            if (v11_6 != 0) {
                if ((v3_17 != null) && (v3_17 >= p24)) {
                    com.yunke.rpa.util.By v3_30 = com.yunke.rpa.business.scripts.douyin.i.a(v1_0, "TextView", "结束讲解", 2500);
                    if (v3_30 != null) {
                        v3_30.clicks();
                        v1_0.v(1500);
                        if (v1_0.c("TextView").F("确定结束当前的讲解?").s(1000) != null) {
                            com.yunke.rpa.util.By v3_2;
                            com.yunke.rpa.util.By v3_35 = com.yunke.rpa.business.scripts.douyin.i.a(v1_0, "TextView", "确定", 500);
                            if (v3_35 == null) {
                                v3_2 = 0;
                            } else {
                                com.yunke.rpa.util.By v3_1 = v3_35.parent();
                                if (v3_1 == null) {
                                } else {
                                    if (v1_0.d(v3_1.unwrap())) {
                                        v1_0.v(2000);
                                        v3_2 = kotlin.l.a;
                                    } else {
                                        Object[] v2_7 = new Object[0];
                                        timber.log.Timber.a.a("点击【确定】失败", v2_7);
                                        if (p26 != null) {
                                            p26.invoke();
                                        }
                                        v1_0.b();
                                        return 0;
                                    }
                                }
                            }
                            if (v3_2 == null) {
                                Object[] v2_6 = new Object[0];
                                timber.log.Timber.a.a("未找到【确定】", v2_6);
                                if (p26 != null) {
                                    p26.invoke();
                                }
                                v1_0.b();
                                return 0;
                            }
                        }
                    }
                    timber.log.Timber$a v1_4 = ((Number) com.yunke.rpa.business.scripts.c.b.getValue()).intValue();
                    com.yunke.rpa.util.By v3_6 = com.android.lib.base.utils.c.a.b(com.yunke.base.YKAppContext.Companion.getContext());
                    com.yunke.rpa.model.UiObject v12_0 = 0;
                    int v11_2 = 0;
                    while (v11_2 < (p24 + 20)) {
                        int v4_1 = com.yunke.rpa.util.By.a;
                        v12_0 = v4_1.c("TextView").F(String.valueOf(p24)).C(v10).c(40, v10, 200, v1_4).s(v5_0);
                        if (v12_0 != null) {
                            String v8_5;
                            long v7_3 = timber.log.Timber.a;
                            String v8_1 = new StringBuilder();
                            v8_1.append("找到第");
                            v8_1.append(p24);
                            v8_1.append(" 个商品");
                            int v15_3 = new Object[0];
                            v7_3.a(v8_1.toString(), v15_3);
                            String v8_3 = v12_0.parent();
                            if (v8_3 == null) {
                                v8_5 = 0;
                            } else {
                                String v8_4 = v8_3.parent();
                                if (v8_4 == null) {
                                } else {
                                    v8_5 = v8_4.parent();
                                }
                            }
                            if (v8_5 != null) {
                                int v5_1 = (v1_4 - 100);
                                if (v8_5.bounds().bottom <= v5_1) {
                                    break;
                                }
                                int v6_4 = Math.abs(((v8_5.bounds().bottom - v1_4) - 100));
                                String v8_7 = new StringBuilder();
                                v8_7.append("goodsExplain goodsParenNode swipe=");
                                v8_7.append(v6_4);
                                Object[] v9_3 = new Object[0];
                                v7_3.k(v8_7.toString(), v9_3);
                                int v18_0 = (v3_6 / 2);
                                v4_1.u(v18_0, v5_1, v18_0, ((v1_4 - v6_4) - 100), 300);
                                v4_1.v(500);
                            }
                        }
                        int v18_1 = (v3_6 / 2);
                        long v17_1 = v4_1;
                        int v4_6 = v17_1.u(v18_1, (v1_4 - 100), v18_1, (v1_4 + -746), 200);
                        int v5_3 = v17_1;
                        v11_2 += 2;
                        long v7_5 = new StringBuilder();
                        v7_5.append("scrollState:");
                        v7_5.append(v4_6);
                        long v7_6 = new Object[0];
                        timber.log.Timber.a.a(v7_5.toString(), v7_6);
                        v5_3.v(500);
                        v5_0 = 100;
                        Object[] v9 = 0;
                    }
                    int v4_4;
                    if (v12_0 == null) {
                        v4_4 = 0;
                    } else {
                        timber.log.Timber$a v1_5 = v12_0.parent();
                        if (v1_5 == null) {
                        } else {
                            timber.log.Timber$a v1_6 = v1_5.parent();
                            if (v1_6 == null) {
                            } else {
                                timber.log.Timber$a v1_7 = v1_6.parent();
                                if (v1_7 == null) {
                                } else {
                                    v1_7.bounds();
                                    com.yunke.rpa.util.By v3_9 = com.yunke.rpa.util.By.a;
                                    timber.log.Timber$a v1_10 = v3_9.c("TextView").F("开始讲解").d(v1_7.bounds()).s(2000);
                                    if (v1_10 == null) {
                                    } else {
                                        v1_10.clicks();
                                        Object[] v2_3 = new StringBuilder();
                                        v2_3.append("点击第");
                                        v2_3.append(p24);
                                        v2_3.append(" 个商品");
                                        Object[] v2_5 = new Object[0];
                                        timber.log.Timber.a.a(v2_3.toString(), v2_5);
                                        v3_9.v(2500);
                                        v4_4 = 1;
                                    }
                                }
                            }
                        }
                    }
                    com.yunke.rpa.util.By.a.b();
                    if (v4_4 == 0) {
                        if (p26 != null) {
                            p26.invoke();
                        }
                    } else {
                        if (p25 != null) {
                            p25.invoke();
                            return v4_4;
                        }
                    }
                    return v4_4;
                } else {
                    Object[] v2_8 = new Object[0];
                    timber.log.Timber.a.r("goodsCount < index", v2_8);
                    v1_0.b();
                    if (p26 != null) {
                        p26.invoke();
                    }
                    return 0;
                }
            } else {
                Object[] v2_9 = new Object[0];
                timber.log.Timber.a.a("未找到【小黄车商品】", v2_9);
                if (p26 != null) {
                    p26.invoke();
                }
                v1_0.b();
                return 0;
            }
        } else {
            timber.log.Timber$a v1_12 = new Object[0];
            timber.log.Timber.a.a("未找到【售卖商品】", v1_12);
            if (p26 != null) {
                p26.invoke();
            }
            return 0;
        }
    }
}
