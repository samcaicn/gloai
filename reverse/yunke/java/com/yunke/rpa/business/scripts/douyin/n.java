package com.yunke.rpa.business.scripts.douyin;
public abstract class n {

    public static void a()
    {
        timber.log.Timber$a v0_0 = com.yunke.rpa.util.By.a;
        com.yunke.rpa.model.UiObject v1_16 = v0_0.c("android.view.ViewGroup").i("团购").s(4000);
        if (v1_16 == null) {
            com.yunke.rpa.model.UiObject v1_1 = new Object[0];
            timber.log.Timber.a.a("未找到 团购", v1_1);
            return;
        } else {
            if (v1_16.childCount() <= 2) {
                v1_16.clicks();
                v0_0.v(5000);
                com.yunke.rpa.model.UiObject v1_4 = v0_0.x("复用上场商品").s(3000);
                if (v1_4 == null) {
                    com.yunke.rpa.model.UiObject v1_10;
                    com.yunke.rpa.model.UiObject v1_9 = v0_0.c("android.widget.Button").G("添加商品").s(5000);
                    if (v1_9 == null) {
                        v1_10 = 0;
                    } else {
                        Object[] v9 = new Object[0];
                        timber.log.Timber.a.a("点击 添加商品", v9);
                        v1_9.clicks();
                        v0_0.v(3000);
                        v1_10 = kotlin.l.a;
                    }
                    if (v1_10 != null) {
                        com.yunke.rpa.model.UiObject v1_12 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "全部添加", 5000);
                        if (v1_12 == null) {
                            com.yunke.rpa.model.UiObject v1_14 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "添加", 5000);
                            if (v1_14 != null) {
                                Object[] v2_3 = new Object[0];
                                timber.log.Timber.a.a("点击其中一个 添加", v2_3);
                                v1_14.clicks();
                                v0_0.v(2000);
                            }
                            v0_0.b();
                            v0_0.v(2000);
                            v0_0.b();
                            v0_0.v(2000);
                            return;
                        } else {
                            Object[] v2_5 = new Object[0];
                            timber.log.Timber.a.a("点击 添加商品", v2_5);
                            v1_12.click();
                            v0_0.v(2000);
                            v0_0.b();
                            v0_0.v(2000);
                            v0_0.b();
                            v0_0.v(2000);
                            return;
                        }
                    } else {
                        v0_0.b();
                        v0_0.v(2000);
                        return;
                    }
                } else {
                    Object[] v2_6 = new Object[0];
                    timber.log.Timber.a.a("点击 复用上场商品", v2_6);
                    v1_4.clicks();
                    v0_0.v(3000);
                    v0_0.b();
                    v0_0.v(2500);
                    return;
                }
            } else {
                com.yunke.rpa.model.UiObject v1_18 = new Object[0];
                timber.log.Timber.a.a("已添加团购，不需要添加", v1_18);
                return;
            }
        }
    }

    public static boolean b(int p11)
    {
        int v1_4;
        int v0_0 = com.yunke.rpa.util.By.a;
        int v1_24 = v0_0.c("Button").i("商品列表").s(1000);
        if (v1_24 == 0) {
            v1_4 = 0;
        } else {
            if (!v1_24.click()) {
                timber.log.Timber$b v5_0 = new Object[0];
                timber.log.Timber.a.v("DY").r("点击：【商品列表】失败", v5_0);
            } else {
                timber.log.Timber$b v5_1 = new Object[0];
                timber.log.Timber.a.v("DY").a("点击：【商品列表】", v5_1);
                v0_0.v(3000);
            }
            v1_4 = kotlin.l.a;
        }
        if (v1_4 != 0) {
            int v0_6 = v0_0.c("com.lynx.tasm.behavior.ui.LynxFlattenUI").m("直播商品").s(5000);
            if (v0_6 != 0) {
                int v1_23;
                timber.log.Timber$b v5_4 = v0_6.text();
                if ((android.text.TextUtils.isEmpty(v5_4)) || ((!kotlin.text.StringsKt__StringsKt.K(v5_4, "(", 0, 2, 0)) || (!kotlin.text.StringsKt__StringsKt.K(v5_4, ")", 0, 2, 0)))) {
                    v1_23 = 0;
                } else {
                    int v1_21 = v5_4.substring((kotlin.text.StringsKt__StringsKt.U(v5_4, "(", 0, 0, 6, 0) + 1), kotlin.text.StringsKt__StringsKt.U(v5_4, ")", 0, 0, 6, 0));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_21, "substring(...)");
                    int v1_22 = kotlin.text.s.l(v1_21);
                    if (v1_22 == 0) {
                    } else {
                        v1_23 = v1_22.intValue();
                    }
                }
                String v2_5 = timber.log.Timber.a;
                timber.log.Timber$b v5_5 = v2_5.v("DY");
                String v6_6 = new StringBuilder();
                v6_6.append("goodsCount:");
                v6_6.append(v1_23);
                int v7_2 = new Object[0];
                v5_5.a(v6_6.toString(), v7_2);
                if ((v1_23 != 0) && (v1_23 >= p11)) {
                    boolean v11_6 = com.yunke.rpa.business.scripts.douyin.n.c(p11, v0_6.bounds().bottom);
                    com.yunke.rpa.business.scripts.douyin.n.h();
                    return v11_6;
                } else {
                    int v0_1 = new Object[0];
                    v2_5.v("DY").r("goodsCount < index", v0_1);
                    com.yunke.rpa.business.scripts.douyin.n.h();
                    return 0;
                }
            } else {
                int v0_2 = new Object[0];
                timber.log.Timber.a.v("DY").r("未找到：【直播商品】", v0_2);
                com.yunke.rpa.business.scripts.douyin.n.h();
                return 0;
            }
        } else {
            int v0_3 = new Object[0];
            timber.log.Timber.a.v("DY").r("未找到：【商品列表】", v0_3);
            return 0;
        }
    }

    public static boolean c(int p21, int p22)
    {
        Object[] v1_0 = com.yunke.rpa.util.By.a;
        Object[] v4_13 = 100;
        String v3_0 = v1_0.c("com.lynx.tasm.behavior.ui.LynxFlattenUI").i("取消").s(100);
        if (v3_0 != null) {
            v1_0.d(v3_0.unwrap());
            int v8_0 = new Object[0];
            timber.log.Timber.a.v("DY").a("点击 取消", v8_0);
            v1_0.v(1000);
        }
        Object[] v1_10 = com.android.lib.base.utils.c.a;
        String v3_12 = com.yunke.base.YKAppContext.Companion;
        int v8_3 = v1_10.b(v3_12.getContext());
        Object[] v1_11 = v1_10.a(v3_12.getContext());
        String v3_14 = 0;
        Object[] v9_3 = 0;
        while (v9_3 < (p21 + 9)) {
            com.yunke.rpa.util.By v14_1 = com.yunke.rpa.util.By.a;
            v3_14 = v14_1.c("com.lynx.tasm.behavior.ui.LynxFlattenUI").i(String.valueOf(p21)).c(0, p22, 200, v1_11).s(v4_13);
            if (v3_14 == null) {
                timber.log.Timber$a v13_1 = timber.log.Timber.a;
                Object[] v4_10 = v13_1.v("DY");
                String v5_6 = new StringBuilder();
                v5_6.append("还未找到第");
                v5_6.append(p21);
                v5_6.append(" 个商品");
                Object[] v11_1 = new Object[0];
                v4_10.a(v5_6.toString(), v11_1);
                int v15_2 = (v8_3 / 2);
                Object[] v4_12 = v14_1.u(v15_2, (v1_11 - 100), v15_2, (v1_11 + -1135), 300);
                v9_3 += 3;
                String v5_8 = v13_1.v("DY");
                Object[] v11_3 = new StringBuilder();
                v11_3.append("scrollState:");
                v11_3.append(v4_12);
                Object[] v11_4 = new Object[0];
                v5_8.a(v11_3.toString(), v11_4);
                v14_1.v(200);
                v4_13 = 100;
            } else {
                Object[] v9_5 = timber.log.Timber.a.v("DY");
                Object[] v10_5 = new StringBuilder();
                v10_5.append("找到第");
                v10_5.append(p21);
                v10_5.append(" 个商品");
                Object[] v10_0 = new Object[0];
                v9_5.a(v10_5.toString(), v10_0);
                break;
            }
        }
        if (v3_14 != null) {
            com.yunke.rpa.util.By v14_0 = com.yunke.rpa.util.By.a;
            timber.log.Timber$b v0_5 = v14_0.c("com.lynx.tasm.behavior.ui.view.UIView").b(v3_14.bounds()).s(100);
            if (v0_5 != null) {
                timber.log.Timber$b v0_6;
                String v3_3 = v0_5.bounds();
                if (v3_3.bottom <= v1_11) {
                    v0_6 = 0;
                } else {
                    v0_6 = Math.abs((v0_5.bounds().bottom - v1_11));
                    Object[] v4_2 = timber.log.Timber.a.v("DY");
                    String v5_1 = new StringBuilder();
                    v5_1.append("goodsExplain goodsParenNode swipe=");
                    v5_1.append(v0_6);
                    Object[] v9_1 = new Object[0];
                    v4_2.k(v5_1.toString(), v9_1);
                    int v15_0 = (v8_3 / 2);
                    v14_0.u(v15_0, (v1_11 - 100), v15_0, ((v1_11 - v0_6) - 200), 300);
                    v14_0.v(200);
                }
                timber.log.Timber$b v0_11 = v14_0.c("com.lynx.tasm.behavior.ui.LynxFlattenUI").i("讲解").c(v3_3.left, (v3_3.top - v0_6), v3_3.right, (v3_3.bottom + v0_6)).s(500);
                if (v0_11 == null) {
                    Object[] v1_6 = new Object[0];
                    timber.log.Timber.a.v("DY").r("未找到讲解", v1_6);
                } else {
                    Object[] v1_7 = timber.log.Timber.a;
                    String v2_3 = v1_7.v("DY");
                    String v3_8 = v0_11.indexInParent();
                    Object[] v4_7 = new StringBuilder();
                    v4_7.append("indexInParent:");
                    v4_7.append(v3_8);
                    Object[] v4_8 = new Object[0];
                    v2_3.a(v4_7.toString(), v4_8);
                    String v2_4 = new Object[0];
                    v1_7.v("DY").a("点击讲解", v2_4);
                    v14_0.d(v0_11.unwrap());
                    v14_0.v(1500);
                    return 1;
                }
            } else {
                Object[] v1_9 = new Object[0];
                timber.log.Timber.a.v("DY").r("未找到 UIView", v1_9);
                return 0;
            }
        }
        return 0;
    }

    public static boolean d(int p10, com.yunke.rpa.model.UiObject p11, boolean p12)
    {
        com.yunke.rpa.util.By v0_0 = com.android.lib.base.utils.c.a;
        com.yunke.base.YKAppContext$Companion v1 = com.yunke.base.YKAppContext.Companion;
        v0_0.b(v1.getContext());
        v0_0.a(v1.getContext());
        com.yunke.rpa.util.By v0_6 = p11.childCount();
        long v2_0 = timber.log.Timber.a;
        com.yunke.rpa.model.UiObject v4_0 = v2_0.v("DY");
        int v5_1 = new StringBuilder();
        v5_1.append("RecyclerView childCount: ");
        v5_1.append(v0_6);
        long v7_0 = new Object[0];
        v4_0.a(v5_1.toString(), v7_0);
        if (v0_6 != null) {
            com.yunke.rpa.model.UiObject v4_1 = p11.child(0);
            if (v4_1 != null) {
                v4_1.bounds();
                v4_1.bounds();
                if (p10 > 3) {
                    return com.yunke.rpa.business.scripts.douyin.n.g(p10);
                } else {
                    if (p12 != 0) {
                        long v2_2 = new Object[0];
                        v2_0.v("DY").a("点击第一个item: 取消", v2_2);
                        int v12_4 = v4_1.bounds();
                        com.yunke.rpa.util.By v3_6 = com.yunke.rpa.util.By.a;
                        v3_6.e(((float) (v12_4.right - com.android.lib.base.utils.j.b(v1.getContext(), 46))), ((float) (v12_4.bottom - com.android.lib.base.utils.j.b(v1.getContext(), 22))));
                        v3_6.v(2500);
                    }
                    if (v0_6 >= p10) {
                        float v10_6 = p11.child((p10 - 1));
                        if (v10_6 != 0) {
                            float v10_7 = v10_6.bounds();
                            com.yunke.rpa.util.By v0_5 = com.yunke.rpa.util.By.a;
                            v0_5.e(((float) (v10_7.right - com.android.lib.base.utils.j.b(v1.getContext(), 46))), ((float) (v10_7.bottom - com.android.lib.base.utils.j.b(v1.getContext(), 22))));
                            v0_5.v(2500);
                            v0_5.b();
                            v0_5.v(1000);
                            return 1;
                        } else {
                            float v10_11 = com.yunke.rpa.util.By.a;
                            v10_11.b();
                            v10_11.v(1000);
                            return 0;
                        }
                    } else {
                        float v10_1 = com.yunke.rpa.util.By.a;
                        v10_1.b();
                        v10_1.v(1000);
                        return 0;
                    }
                }
            } else {
                float v11_1 = new Object[0];
                v2_0.v("DY").r("无法获取第一个item", v11_1);
                return 0;
            }
        } else {
            float v11_2 = new Object[0];
            v2_0.v("DY").r("RecyclerView没有子项", v11_2);
            return 0;
        }
    }

    public static void e(int p4, int p5)
    {
        com.yunke.rpa.util.By v0 = com.yunke.rpa.util.By.a;
        v0.e((((float) ((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue()) - com.android.lib.base.utils.j.a(com.yunke.base.YKAppContext.Companion.getContext(), 1099431936)), (((float) p5) - (((float) (p5 - p4)) / 1073741824)));
        v0.v(1000);
        return;
    }

    public static boolean f()
    {
        long v1_5;
        com.yunke.rpa.business.scripts.douyin.n.l();
        int v0_0 = com.yunke.rpa.util.By.a;
        long v1_0 = v0_0.c("android.view.ViewGroup").i("转化组件").s(1500);
        if (v1_0 == 0) {
            v1_5 = 0;
        } else {
            v1_0.clicks();
            String v9_0 = new Object[0];
            timber.log.Timber.a.v("DY").a("点击 转化组件", v9_0);
            v0_0.v(8000);
            v1_5 = kotlin.l.a;
        }
        if (v1_5 != 0) {
            com.yunke.rpa.business.scripts.douyin.n.l();
            if (v0_0.c("TextView").F("选择转化组件").s(1500) != null) {
                String v9_26;
                String v9_21 = com.yunke.rpa.business.scripts.douyin.l.a(v0_0, "TextView", "企业号线索服务", 1500);
                if (v9_21 == null) {
                    v9_26 = 0;
                } else {
                    v9_21.clicks();
                    v0_0.v(4000);
                    v9_26 = kotlin.l.a;
                }
                if (v9_26 == null) {
                    String v9_32;
                    String v9_28 = com.yunke.rpa.business.scripts.douyin.l.a(v0_0, "TextView", "企业号品牌推广", 1500);
                    if (v9_28 == null) {
                        v9_32 = 0;
                    } else {
                        v9_28.clicks();
                        v0_0.v(4000);
                        v9_32 = kotlin.l.a;
                    }
                    if (v9_32 == null) {
                        String v9_34;
                        String v9_33 = com.yunke.rpa.business.scripts.douyin.l.a(v0_0, "TextView", "企业号留资获客", 1500);
                        if (v9_33 == null) {
                            v9_34 = 0;
                        } else {
                            v9_33.clicks();
                            v0_0.v(4000);
                            v9_34 = kotlin.l.a;
                        }
                        if (v9_34 == null) {
                            Object[] v4_21 = new Object[0];
                            timber.log.Timber.a.v("DY").a("未找到 任何转化组件", v4_21);
                            v0_0.b();
                            v0_0.v(1500);
                            return 0;
                        }
                    }
                }
            }
            com.yunke.rpa.business.scripts.douyin.n.l();
            Object[] v4_22 = v0_0.c("TextView").F("企业号线索服务").s(8000);
            Object[] v12_6 = 2000;
            Object[] v14_1 = 5000;
            if (v4_22 == null) {
                Object[] v2_51 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "TextView", "企业号品牌推广", 5000);
                if (v2_51 == null) {
                    long v1_44 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "TextView", "企业号留资获客", 5000);
                    if (v1_44 == 0) {
                        long v1_47 = v0_0.c("android.webkit.WebView").s(2000);
                        if (v1_47 == 0) {
                            v0_0.b();
                        } else {
                            String v3_0 = com.yunke.base.YKAppContext.Companion;
                            v0_0.e((((float) ((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue()) - com.android.lib.base.utils.j.a(v3_0.getContext(), 1099431936)), (com.android.lib.base.utils.j.a(v3_0.getContext(), 1096810496) + ((float) v1_47.bounds().top)));
                        }
                        v0_0.v(1500);
                        return 0;
                    } else {
                        long v1_4 = v1_44.bounds();
                        Object[] v4_4 = com.yunke.base.YKAppContext.Companion;
                        v0_0.e((((float) ((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue()) - com.android.lib.base.utils.j.a(v4_4.getContext(), 1120403456)), (com.android.lib.base.utils.j.a(v4_4.getContext(), 1130430464) + ((float) v1_4.bottom)));
                        v0_0.v(1500);
                        Object[] v4_10 = v0_0.x("去开播").s(2000);
                        if (v4_10 == null) {
                            com.yunke.rpa.business.scripts.douyin.n.e(v1_4.top, v1_4.bottom);
                            return 0;
                        } else {
                            v4_10.clicks();
                            v0_0.v(1500);
                            return 1;
                        }
                    }
                } else {
                    long v1_7 = v2_51.bounds();
                    Object[] v4_11 = com.yunke.base.YKAppContext.Companion;
                    v0_0.e((((float) ((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue()) - com.android.lib.base.utils.j.a(v4_11.getContext(), 1120403456)), (com.android.lib.base.utils.j.a(v4_11.getContext(), 1130430464) + ((float) v1_7.bottom)));
                    v0_0.v(1500);
                    Object[] v4_17 = v0_0.x("去开播").s(2000);
                    if (v4_17 == null) {
                        com.yunke.rpa.business.scripts.douyin.n.e(v1_7.top, v1_7.bottom);
                        return 0;
                    } else {
                        v4_17.clicks();
                        v0_0.v(1500);
                        return 1;
                    }
                }
            } else {
                Object[] v4_18 = v4_22.bounds();
                String v9_1 = timber.log.Timber.a;
                String v11_0 = new Object[0];
                v9_1.v("DY").a("找到企业号线索服务", v11_0);
                com.yunke.rpa.business.scripts.douyin.n.l();
                v0_0.v(3000);
                if (v0_0.A("挂载并开播（0").s(15000) == null) {
                    String v3_10 = new Object[0];
                    v9_1.v("DY").a("未找到 挂载并开播（0）", v3_10);
                } else {
                    int v0_6 = 0;
                    while (v0_6 < 3) {
                        String v3_12 = com.yunke.rpa.util.By.a;
                        if (v3_12.A("挂载并开播（0").s(v12_6) != null) {
                            String v3_13;
                            String v9_4 = com.yunke.rpa.business.scripts.douyin.i.a(v3_12, "TextView", "全选", v14_1);
                            if (v9_4 == null) {
                                v3_13 = 0;
                            } else {
                                Object[] v6_0 = v9_4.parent();
                                if ((v6_0 == null) || (v6_0.childCount() <= 0)) {
                                    Object[] v6_1 = v9_4.bounds();
                                    v3_12.e(((float) v6_1.centerX()), ((float) v6_1.centerY()));
                                    v0_6++;
                                    Object[] v6_5 = timber.log.Timber.a.v("DY");
                                    String v9_8 = new StringBuilder();
                                    v9_8.append("全选父控件为空或没有子控件，改为点击【全选】坐标，第 ");
                                    v9_8.append(v0_6);
                                    v9_8.append(" 次重试");
                                    Object[] v12_1 = new Object[0];
                                    v6_5.a(v9_8.toString(), v12_1);
                                    v3_12.v(3000);
                                } else {
                                    Object[] v6_7;
                                    Object[] v6_6 = v6_0.child(0);
                                    if (v6_6 == null) {
                                        v6_7 = 0;
                                    } else {
                                        Object[] v6_8 = v6_6.bounds();
                                        v3_12.e(((float) v6_8.centerX()), ((float) v6_8.centerY()));
                                        v0_6++;
                                        Object[] v6_12 = timber.log.Timber.a.v("DY");
                                        StringBuilder v15_4 = new StringBuilder();
                                        v15_4.append("点击【全选】父控件第一个子控件坐标，第 ");
                                        v15_4.append(v0_6);
                                        v15_4.append(" 次重试");
                                        String v13_0 = new Object[0];
                                        v6_12.a(v15_4.toString(), v13_0);
                                        v3_12.v(3000);
                                        v6_7 = kotlin.l.a;
                                    }
                                    if (v6_7 == null) {
                                        Object[] v6_13 = v9_4.bounds();
                                        v3_12.e(((float) v6_13.centerX()), ((float) v6_13.centerY()));
                                        v0_6++;
                                        Object[] v6_17 = timber.log.Timber.a.v("DY");
                                        String v9_14 = new StringBuilder();
                                        v9_14.append("未找到 全选父控件的第一个子控件，改为点击【全选】坐标，第 ");
                                        v9_14.append(v0_6);
                                        v9_14.append(" 次重试");
                                        Object[] v12_5 = new Object[0];
                                        v6_17.a(v9_14.toString(), v12_5);
                                        v3_12.v(3000);
                                    }
                                }
                                v3_13 = kotlin.l.a;
                            }
                            if (v3_13 != null) {
                                v12_6 = 2000;
                                v14_1 = 5000;
                            } else {
                                long v1_13 = new Object[0];
                                timber.log.Timber.a.v("DY").a("未找到 全选", v1_13);
                                com.yunke.rpa.business.scripts.douyin.n.e(v4_18.top, v4_18.bottom);
                                return 0;
                            }
                        } else {
                            String v3_14 = new Object[0];
                            timber.log.Timber.a.v("DY").a("全选生效，已不再显示 挂载并开播（0）", v3_14);
                            break;
                        }
                    }
                    if (com.yunke.rpa.util.By.a.A("挂载并开播（0").s(2000) != null) {
                        String v3_15 = new Object[0];
                        timber.log.Timber.a.v("DY").a("重试 3 次后仍显示 挂载并开播（0）", v3_15);
                    }
                }
                int v0_17 = com.yunke.rpa.util.By.a;
                String v5_13 = v0_17.A("挂载并开播").s(5000);
                if (v5_13 == null) {
                    Object[] v6_20;
                    String v5_14 = timber.log.Timber.a;
                    String v11_2 = new Object[0];
                    v5_14.v("DY").a("未找到 挂载并开播", v11_2);
                    long v1_15 = com.yunke.rpa.business.scripts.douyin.i.a(v0_17, "TextView", "全选", 5000);
                    if (v1_15 == 0) {
                        v6_20 = 0;
                    } else {
                        Object[] v2_19 = v1_15.parent();
                        if ((v2_19 == null) || (v2_19.childCount() <= 0)) {
                            long v1_16 = v1_15.bounds();
                            v0_17.e(((float) v1_16.centerX()), ((float) v1_16.centerY()));
                            Object[] v2_22 = new Object[0];
                            v5_14.v("DY").a("全选父控件为空或没有子控件2，改为点击【全选】坐标", v2_22);
                            v0_17.v(2500);
                            long v1_22 = v0_17.A("挂载并开播").s(5000);
                            if (v1_22 == 0) {
                            } else {
                                Object[] v2_23 = v5_14.v("DY");
                                String v3_17 = v1_22.getText();
                                String v9_24 = new StringBuilder();
                                v9_24.append("找到 ");
                                v9_24.append(v3_17);
                                String v9_25 = new Object[0];
                                v2_23.a(v9_24.toString(), v9_25);
                                if (!v1_22.clickable()) {
                                    v6_20 = kotlin.l.a;
                                } else {
                                    v1_22.clicks();
                                    Object[] v2_25 = new Object[0];
                                    v5_14.v("DY").a("点击 挂载并开播", v2_25);
                                    v0_17.v(1500);
                                    return 1;
                                }
                            }
                        } else {
                            Object[] v2_26 = v2_19.child(0);
                            if (v2_26 != null) {
                                Object[] v2_33;
                                Object[] v2_27 = v2_26.bounds();
                                v0_17.e(((float) v2_27.centerX()), ((float) v2_27.centerY()));
                                Object[] v12_13 = new Object[0];
                                v5_14.v("DY").a("点击【全选】父控件第一个子控件坐标", v12_13);
                                v0_17.v(2500);
                                Object[] v2_32 = v0_17.A("挂载并开播").s(5000);
                                if (v2_32 == null) {
                                    v2_33 = 0;
                                } else {
                                    Object[] v12_15 = v5_14.v("DY");
                                    String v13_3 = v2_32.getText();
                                    Object[] v14_3 = new StringBuilder();
                                    v14_3.append("找到 ");
                                    v14_3.append(v13_3);
                                    Object[] v14_4 = new Object[0];
                                    v12_15.a(v14_3.toString(), v14_4);
                                    if (!v2_32.clickable()) {
                                        v2_33 = kotlin.l.a;
                                    } else {
                                        v2_32.clicks();
                                        Object[] v2_42 = new Object[0];
                                        v5_14.v("DY").a("点击 挂载并开播", v2_42);
                                        v0_17.v(1500);
                                        return 1;
                                    }
                                }
                                if (v2_33 != null) {
                                    v6_20 = v2_33;
                                    if (v6_20 != null) {
                                        com.yunke.rpa.business.scripts.douyin.n.e(v4_18.top, v4_18.bottom);
                                        return 0;
                                    } else {
                                        long v1_32 = new Object[0];
                                        v5_14.v("DY").a("未找到 全选2", v1_32);
                                        com.yunke.rpa.business.scripts.douyin.n.e(v4_18.top, v4_18.bottom);
                                        return 0;
                                    }
                                }
                            }
                            long v1_25 = v1_15.bounds();
                            v0_17.e(((float) v1_25.centerX()), ((float) v1_25.centerY()));
                            Object[] v2_36 = new Object[0];
                            v5_14.v("DY").a("未找到 全选父控件的第一个子控件2，改为点击【全选】坐标", v2_36);
                            v0_17.v(2500);
                            long v1_30 = v0_17.A("挂载并开播").s(5000);
                            if (v1_30 == 0) {
                            } else {
                                Object[] v2_37 = v5_14.v("DY");
                                String v3_19 = v1_30.getText();
                                String v9_30 = new StringBuilder();
                                v9_30.append("找到 ");
                                v9_30.append(v3_19);
                                String v9_31 = new Object[0];
                                v2_37.a(v9_30.toString(), v9_31);
                                if (!v1_30.clickable()) {
                                    v6_20 = kotlin.l.a;
                                } else {
                                    v1_30.clicks();
                                    Object[] v2_41 = new Object[0];
                                    v5_14.v("DY").a("点击 挂载并开播", v2_41);
                                    v0_17.v(1500);
                                    return 1;
                                }
                            }
                        }
                    }
                } else {
                    long v1_38 = timber.log.Timber.a;
                    String v3_21 = new Object[0];
                    v1_38.v("DY").a("找到 挂载并开播", v3_21);
                    Object[] v2_44 = v5_13.bounds();
                    v0_17.e(((float) v2_44.centerX()), ((float) v2_44.centerY()));
                    long v1_39 = v1_38.v("DY");
                    Object[] v2_47 = v5_13.text();
                    String v3_25 = new StringBuilder();
                    v3_25.append("点击 ");
                    v3_25.append(v2_47);
                    v3_25.append(" 坐标");
                    String v3_26 = new Object[0];
                    v1_39.a(v3_25.toString(), v3_26);
                    v0_17.v(2500);
                    return 1;
                }
            }
        } else {
            long v1_42 = new Object[0];
            timber.log.Timber.a.v("DY").a("未找到 转化组件", v1_42);
            return 0;
        }
    }

    public static boolean g(int p11)
    {
        timber.log.Timber$a v0_1 = new StringBuilder();
        int v1_8 = new StringBuilder();
        v1_8.append("现在已经在商品弹框中，需要切换序号为");
        v1_8.append(p11);
        v1_8.append("的商品讲解。");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, v1_8.toString(), "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "执行步骤：", "append(...)", 10, "append(...)");
        int v1_3 = new StringBuilder();
        v1_3.append("1. 先通过标题查看直播商品数量，例如:直播商品(5)，表示商品数量为5。若直播商品数量小于");
        v1_3.append(p11);
        v1_3.append(", 则直接按失败处理，关闭弹框");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, v1_3.toString(), "append(...)", 10, "append(...)");
        int v1_7 = new StringBuilder();
        v1_7.append("2. 若序号为");
        v1_7.append(p11);
        v1_7.append("商品正在讲解中，则先取消讲解");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, v1_7.toString(), "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "3. 点击讲解按钮讲解", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "4. 完成后点击弹框外部关闭弹框", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "注意：", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 不要返回桌面", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 若无法找到，按失败处理，关闭弹框。", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 不要点击多次，例如点击了讲解再点击取消再点击讲解", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 现在已经在商品弹框中，在该页面查找即可，不要到其他页面", "append(...)", 10, "append(...)");
        com.yunke.rpa.business.newinteraction.producer.a.a(v0_1, "- 可能需要滑动查找", "append(...)", 10, "append(...)");
        v0_1.append("- 如果找不到，按失败处理，结束任务");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        v0_1.append(10);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
        String v5 = v0_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "toString(...)");
        long v9 = ((long) ((p11 * 8000) + 20000));
        int v8 = kotlin.ranges.a.h(((p11 * 3) + 20), 60);
        com.yunke.live.business.guitask.TaskExecutor v4_4 = com.yunke.live.business.guitask.TaskExecutor.Companion.getInstance();
        timber.log.Timber$a v0_9 = new StringBuilder();
        v0_9.append("讲解第");
        v0_9.append(p11);
        v0_9.append("个商品");
        com.yunke.rpa.util.By v11_2 = v4_4.d(v5, v0_9.toString(), 1, v8, v9);
        if (!v11_2.b()) {
            long v2_3 = new Object[0];
            timber.log.Timber.a.a(String.valueOf(v11_2), v2_3);
            com.yunke.rpa.util.By v11_4 = com.yunke.rpa.util.By.a;
            v11_4.b();
            v11_4.v(1000);
            return 0;
        } else {
            return 1;
        }
    }

    public static void h()
    {
        com.yunke.rpa.util.By v0 = com.yunke.rpa.util.By.a;
        timber.log.Timber$b v1_1 = v0.c("android.view.View").i("关闭").h(1).s(200);
        if (v1_1 == null) {
            if (v0.c("com.lynx.tasm.behavior.ui.LynxFlattenUI").m("直播商品").s(200) != null) {
                Object[] v2_1 = new Object[0];
                timber.log.Timber.a.v("DY").a("点击返回 关闭商品弹框", v2_1);
                v0.b();
                v0.v(1000);
            }
            return;
        } else {
            v1_1.click();
            Object[] v2_2 = new Object[0];
            timber.log.Timber.a.v("DY").a("点击 关闭商品弹框", v2_2);
            v0.v(1000);
            return;
        }
    }

    public static boolean i(int p10)
    {
        timber.log.Timber$a v0_0 = com.yunke.rpa.business.scripts.douyin.d.b;
        if (v0_0 == null) {
            v0_0 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().b("app_dy_change_group_purchase_prompt");
            if ((v0_0 == null) || (kotlin.text.StringsKt__StringsKt.W(v0_0))) {
                v0_0 = 0;
            }
            com.yunke.rpa.business.scripts.douyin.d.b = v0_0;
        }
        if ((v0_0 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_0))) {
            timber.log.Timber$a v0_1 = com.yunke.rpa.business.scripts.douyin.d.c(v0_0, p10);
        } else {
            v0_1 = com.yunke.rpa.business.scripts.douyin.d.b(p10);
        }
        Object[] v2_0 = v0_1;
        int v1_3 = com.yunke.live.business.guitask.TaskExecutor.Companion.getInstance();
        timber.log.Timber$a v0_5 = new StringBuilder();
        v0_5.append("讲解第");
        v0_5.append(p10);
        v0_5.append("个团购商品");
        String v10_2 = com.yunke.live.business.guitask.TaskExecutor.e(v1_3, v2_0, v0_5.toString(), 1, 0, 60000, 8, 0);
        if (!v10_2.b()) {
            Object[] v2_1 = new Object[0];
            timber.log.Timber.a.a(String.valueOf(v10_2), v2_1);
            return 0;
        } else {
            return 1;
        }
    }

    public static void j()
    {
        com.yunke.rpa.util.By v0 = com.yunke.rpa.util.By.a;
        timber.log.Timber$b v1_1 = v0.c("android.view.View").i("关闭").h(1).s(200);
        if (v1_1 == null) {
            if (com.yunke.rpa.business.scripts.douyin.i.a(v0, "android.widget.TextView", "线索服务", 200) != null) {
                Object[] v2_1 = new Object[0];
                timber.log.Timber.a.v("DY").a("点击返回 关闭服务弹框", v2_1);
                v0.b();
                v0.v(1000);
            }
            return;
        } else {
            v1_1.click();
            Object[] v2_2 = new Object[0];
            timber.log.Timber.a.v("DY").a("点击 关闭服务商品弹框", v2_2);
            v0.v(1000);
            return;
        }
    }

    public static boolean k(int p25)
    {
        Object[] v3_4;
        Object[] v1_0 = com.yunke.rpa.util.By.a;
        Object[] v3_14 = com.yunke.rpa.business.scripts.douyin.i.a(v1_0, "TextView", "服务", 1000);
        if (v3_14 == null) {
            v3_4 = 0;
        } else {
            Object[] v3_0 = v3_14.parent();
            if (v3_0 != null) {
                v3_0.click();
            }
            v1_0.v(5000);
            v3_4 = kotlin.l.a;
        }
        if (v3_4 != null) {
            if (com.yunke.rpa.business.scripts.douyin.i.a(v1_0, "TextView", "企业号品牌推广", 1000) == null) {
                if (com.yunke.rpa.business.scripts.douyin.i.a(v1_0, "TextView", "企业号留资获客", 1000) == null) {
                    String v2_23;
                    String v2_22 = com.yunke.rpa.business.scripts.douyin.i.a(v1_0, "android.widget.TextView", "点击讲解后直播间将出现卡片，取消后可通过小风车查看", 5000);
                    if (v2_22 == null) {
                        v2_23 = 1044;
                    } else {
                        v2_23 = v2_22.bounds().bottom;
                    }
                    int v11_5 = v1_0.c("android.widget.Button").I(kotlin.collections.o.m(new String[] {"取 消", "取消", "取消讲解"}))).s(1500);
                    if (v11_5 != 0) {
                        v11_5.click();
                        v1_0.v(2500);
                    }
                    Object[] v1_9 = com.android.lib.base.utils.c.a;
                    int v11_6 = com.yunke.base.YKAppContext.Companion;
                    int v12_6 = v1_9.b(v11_6.getContext());
                    Object[] v1_10 = v1_9.a(v11_6.getContext());
                    int v11_0 = 0;
                    com.yunke.rpa.model.UiObject v16 = 0;
                    while (v11_0 < (p25 + 9)) {
                        com.yunke.rpa.util.By v13_3 = com.yunke.rpa.util.By.a;
                        v16 = v13_3.c("android.widget.TextView").F(String.valueOf(p25)).c(0, v2_23, 200, v1_10).s(100);
                        if (v16 == null) {
                            int v5_8 = timber.log.Timber.a.v("DY");
                            int v6_9 = new StringBuilder();
                            v6_9.append("还未找到第");
                            v6_9.append(p25);
                            v6_9.append(" 个服务");
                            int v6_0 = new Object[0];
                            v5_8.a(v6_9.toString(), v6_0);
                            int v19_0 = (v12_6 / 2);
                            com.yunke.rpa.util.By v18_0 = v13_3;
                            v18_0.u(v19_0, (v1_10 - 100), v19_0, (v1_10 + -868), 300);
                            v11_0 += 2;
                            v18_0.v(300);
                            int v6 = 2500;
                        } else {
                            String v2_1 = timber.log.Timber.a.v("DY");
                            Object[] v3_2 = new StringBuilder();
                            v3_2.append("找到第");
                            v3_2.append(p25);
                            v3_2.append(" 个服务");
                            Object[] v3_3 = new Object[0];
                            v2_1.a(v3_2.toString(), v3_3);
                            break;
                        }
                    }
                    if (v16 == null) {
                        Object[] v1_1 = com.yunke.rpa.util.By.a;
                        timber.log.Timber$b v0_6 = v1_1.c("android.widget.Button").I(kotlin.collections.o.m(new String[] {"讲 解", "讲解"}))).s(2000);
                        if (v0_6 != null) {
                            v0_6.clicks();
                            v1_1.v(2500);
                            com.yunke.rpa.business.scripts.douyin.n.j();
                            return 1;
                        }
                    } else {
                        String v2_5 = v16.parent();
                        if (v2_5 != null) {
                            String v2_6 = v2_5.parent();
                            if (v2_6 != null) {
                                String v2_7;
                                Object[] v3_5 = v2_6.bounds();
                                if (v3_5.bottom <= v1_10) {
                                    v2_7 = 0;
                                } else {
                                    v2_7 = Math.abs((v2_6.bounds().bottom - v1_10));
                                    String v4_5 = timber.log.Timber.a.v("DY");
                                    int v5_3 = new StringBuilder();
                                    v5_3.append("goodsExplain goodsParenNode swipe=");
                                    v5_3.append(v2_7);
                                    int v6_2 = new Object[0];
                                    v4_5.k(v5_3.toString(), v6_2);
                                    com.yunke.rpa.util.By v18_1 = com.yunke.rpa.util.By.a;
                                    int v19_1 = (v12_6 / 2);
                                    v18_1.u(v19_1, (v1_10 + -200), v19_1, ((v1_10 - v2_7) - 200), 300);
                                    v18_1.v(500);
                                }
                                Object[] v1_5 = com.yunke.rpa.util.By.a;
                                timber.log.Timber$b v0_11 = v1_5.c("android.widget.Button").I(kotlin.collections.o.m(new String[] {"讲 解", "讲解"}))).c(v3_5.left, (v3_5.top - v2_7), v3_5.right, (v3_5.bottom - v2_7)).s(200);
                                if (v0_11 == null) {
                                    Object[] v1_6 = new Object[0];
                                    timber.log.Timber.a.v("DY").r("未找到 讲解按钮", v1_6);
                                    com.yunke.rpa.business.scripts.douyin.n.j();
                                    return 0;
                                } else {
                                    Object[] v3_10 = new Object[0];
                                    timber.log.Timber.a.v("DY").a("点击讲解", v3_10);
                                    v0_11.clicks();
                                    v1_5.v(1500);
                                    com.yunke.rpa.business.scripts.douyin.n.j();
                                    return 1;
                                }
                            }
                        }
                        Object[] v1_7 = new Object[0];
                        timber.log.Timber.a.v("DY").r("未找到父节点", v1_7);
                        return 0;
                    }
                    com.yunke.rpa.business.scripts.douyin.n.j();
                    return 0;
                } else {
                    timber.log.Timber$b v0_16 = com.yunke.rpa.business.scripts.douyin.i.a(v1_0, "android.widget.Button", "取消讲解", 500);
                    if (v0_16 != null) {
                        v0_16.clicks();
                        v1_0.v(2500);
                    }
                    timber.log.Timber$b v0_17 = com.yunke.rpa.business.scripts.douyin.i.a(v1_0, "android.widget.Button", "讲解", 500);
                    if (v0_17 == null) {
                        v1_0.b();
                        return 0;
                    } else {
                        v0_17.clicks();
                        v1_0.v(1500);
                        com.yunke.rpa.business.scripts.douyin.n.j();
                        return 1;
                    }
                }
            } else {
                timber.log.Timber$b v0_18 = com.yunke.rpa.business.scripts.douyin.i.a(v1_0, "android.widget.Button", "取消讲解", 500);
                if (v0_18 != null) {
                    v0_18.click();
                    v1_0.v(2500);
                }
                timber.log.Timber$b v0_19 = com.yunke.rpa.business.scripts.douyin.i.a(v1_0, "android.widget.Button", "讲解", 500);
                if (v0_19 == null) {
                    v1_0.b();
                    return 0;
                } else {
                    v0_19.click();
                    v1_0.v(1500);
                    com.yunke.rpa.business.scripts.douyin.n.j();
                    return 1;
                }
            }
        } else {
            Object[] v1_8 = new Object[0];
            timber.log.Timber.a.v("DY").r("未找到：【服务】", v1_8);
            return 0;
        }
    }

    public static void l()
    {
        com.yunke.base.utils.MDMUtils v0 = com.yunke.base.utils.MDMUtils.a;
        com.yunke.base.YKAppContext v1_0 = com.yunke.base.YKAppContext.Companion;
        v0.b(v1_0.getContext(), new android.content.ComponentName("com.ss.android.ugc.aweme", "com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity"), 1);
        v0.b(v1_0.getContext(), new android.content.ComponentName("com.ss.android.ugc.aweme", "com.ss.android.ugc.aweme.app.TransDeepLinkHandlerActivity"), 1);
        return;
    }
}
