package com.yunke.rpa.business.scripts.xhs;
public abstract class f {
    public static boolean a;
    public static boolean b;
    public static boolean c;
    public static boolean d;
    public static String e;
    public static com.yunke.rpa.business.scripts.xhs.c f;
    public static com.yunke.rpa.business.scripts.xhs.e g;
    public static String h;
    public static final kotlin.collections.ArrayDeque i;
    public static boolean j;

    static f()
    {
        com.yunke.rpa.business.scripts.xhs.f.i = new kotlin.collections.ArrayDeque();
        return;
    }

    public static kotlin.Pair a(android.view.accessibility.AccessibilityNodeInfo p4)
    {
        if (p4.getChildCount() != 1) {
            if (p4.getChildCount() > 0) {
                kotlin.Pair v4_1 = p4.getChild((p4.getChildCount() - 1));
                if (v4_1 != null) {
                    if (v4_1.getChildCount() > 1) {
                        String v0_6;
                        String v0_4 = v4_1.getChild(0);
                        if (v0_4 == null) {
                            v0_6 = 0;
                        } else {
                            String v0_5 = v0_4.getText();
                            if (v0_5 == null) {
                            } else {
                                v0_6 = v0_5.toString();
                            }
                        }
                        kotlin.Pair v4_4;
                        kotlin.Pair v4_2 = v4_1.getChild(1);
                        if (v4_2 == null) {
                            v4_4 = 0;
                        } else {
                            kotlin.Pair v4_3 = v4_2.getText();
                            if (v4_3 == null) {
                            } else {
                                v4_4 = v4_3.toString();
                            }
                        }
                        if ((v0_6 != null) && ((v0_6.length() != 0) && ((v4_4 != null) && (v4_4.length() != 0)))) {
                            return kotlin.f.a(v0_6, v4_4);
                        }
                    }
                } else {
                    return 0;
                }
            }
            return 0;
        } else {
            String v0_9 = new com.yunke.rpa.model.UiObject(p4, 0, 2, 0).desc();
            if ((v0_9 == null) || (v0_9.length() == 0)) {
                if (p4.getChildCount() > 0) {
                    kotlin.Pair v4_7;
                    kotlin.Pair v4_6 = p4.getChild(0);
                    if (v4_6 == null) {
                        v4_7 = 0;
                    } else {
                        v4_7 = v4_6.getText();
                    }
                    if (v4_7 != null) {
                        v0_9 = kotlin.text.StringsKt__StringsKt.U0(v4_7.toString()).toString();
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            }
            if (v0_9.length() != 0) {
                return com.yunke.rpa.business.scripts.xhs.b.a(v0_9);
            } else {
                return 0;
            }
        }
    }

    public static void b(j4.a p12, j4.a p13)
    {
        Object[] v1_0 = com.yunke.rpa.business.scripts.xhs.f.b;
        if (v1_0 == null) {
            v1_0 = com.yunke.rpa.business.scripts.xhs.f.a;
            if (v1_0 != null) {
                com.yunke.rpa.business.scripts.xhs.f.b = 1;
                com.yunke.rpa.business.d.a();
                v1_0 = 0;
                com.yunke.rpa.util.By v3_1 = com.yunke.rpa.util.d.c(com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.b);
                String v4_1 = new StringBuilder();
                v4_1.append("stopLive------- AccessibilityService state=");
                v4_1.append(v3_1);
                String v4_2 = new Object[0];
                timber.log.Timber.a.k(v4_1.toString(), v4_2);
                int v2_0 = 5;
                while ((v2_0 > 0) && (com.yunke.rpa.business.scripts.xhs.f.a)) {
                    com.yunke.rpa.util.By v3_4 = com.yunke.rpa.util.By.a;
                    String v4_5 = v3_4.x("知道了").s(2000);
                    if (v4_5 != null) {
                        timber.log.Timber$a v9_0 = new Object[0];
                        timber.log.Timber.a.a("点击 【知道了】", v9_0);
                        v4_5.clicks();
                        v3_4.v(2500);
                    }
                    String v4_9 = v3_4.c("Button").i("退出开播").s(10000);
                    if (v4_9 == null) {
                        Object[] v8_1 = new Object[0];
                        timber.log.Timber.a.r("未找到 【退出开播】", v8_1);
                        com.yunke.rpa.business.d.h();
                        v3_4.v(2500);
                        v2_0--;
                        if (p12 != null) {
                            p12.invoke();
                        }
                    } else {
                        timber.log.Timber$a v9_1 = timber.log.Timber.a;
                        Object[] v11 = new Object[0];
                        v9_1.a("点击 【退出开播】", v11);
                        v4_9.click();
                        v3_4.v(1000);
                        String v4_13 = v3_4.x("确定关播").s(10000);
                        if (v4_13 == null) {
                            Object[] v7_4 = new Object[0];
                            v9_1.r("未找到 【确定关播】", v7_4);
                            String v4_17 = v3_4.x("结束直播").s(1500);
                            if (v4_17 == null) {
                                Object[] v7_6 = new Object[0];
                                v9_1.r("未找到 【结束直播】", v7_6);
                                com.yunke.rpa.business.d.h();
                                v3_4.v(2500);
                                v2_0--;
                            } else {
                                int v2_2 = new Object[0];
                                v9_1.a("点击 【结束直播】", v2_2);
                                v4_17.click();
                            }
                        } else {
                            int v2_3 = new Object[0];
                            v9_1.a("点击 【确定关播】", v2_3);
                            v4_13.click();
                        }
                        com.yunke.rpa.business.scripts.xhs.f.a = 0;
                        com.yunke.rpa.business.d.h();
                        com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                        if (p13 != null) {
                            p13.invoke();
                        }
                    }
                }
                com.yunke.rpa.business.d.h();
                Object[] v13_2 = new Object[0];
                timber.log.Timber.a.r("关播失败", v13_2);
                return;
            }
        }
        return;
    }

    public static boolean c()
    {
        com.yunke.rpa.util.By v0_0 = com.yunke.rpa.util.By.a;
        int v2_1 = 1;
        if (com.yunke.rpa.business.scripts.douyin.l.a(v0_0, "TextView", "已选", 2000) == null) {
            com.yunke.rpa.model.UiObject v1_6;
            com.yunke.rpa.model.UiObject v1_1 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "商品", 2000);
            int v8_1 = 0;
            if (v1_1 == null) {
                v1_6 = 0;
            } else {
                boolean v10_8 = new Object[0];
                timber.log.Timber.a.a("点击 商品", v10_8);
                v1_1.clicks();
                v0_0.v(3000);
                v1_6 = kotlin.l.a;
            }
            if (v1_6 != null) {
                boolean v10_13;
                boolean v10_12 = v0_0.x("我已知晓").s(2000);
                if (!v10_12) {
                    v10_13 = 0;
                } else {
                    long v13_4 = new Object[0];
                    timber.log.Timber.a.a("点击 我已知晓", v13_4);
                    v10_12.clicks();
                    v0_0.v(3000);
                    v10_13 = kotlin.l.a;
                }
                if (!v10_13) {
                    String v12_1 = new Object[0];
                    timber.log.Timber.a.r("未找到 商品", v12_1);
                }
                com.yunke.rpa.model.UiObject v1_13;
                com.yunke.rpa.model.UiObject v1_12 = v0_0.f("我已知晓").s(2000);
                if (v1_12 == null) {
                    v1_13 = 0;
                } else {
                    String v12_2 = new Object[0];
                    timber.log.Timber.a.a("点击 我已知晓", v12_2);
                    v1_12.clicks();
                    v0_0.v(3000);
                    v1_13 = kotlin.l.a;
                }
                if (v1_13 == null) {
                    boolean v10_16 = new Object[0];
                    timber.log.Timber.a.r("未找到 商品", v10_16);
                }
                boolean v10_18;
                boolean v10_17 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.Button", "添加商品", 2000);
                if (!v10_17) {
                    v10_18 = 0;
                } else {
                    long v13_5 = new Object[0];
                    timber.log.Timber.a.a("点击 添加商品", v13_5);
                    v10_17.click();
                    v0_0.v(2000);
                    v10_18 = kotlin.l.a;
                }
                if (v10_18) {
                    Integer v9_0;
                    Integer v9_4 = com.yunke.rpa.business.scripts.douyin.l.a(v0_0, "android.widget.Button", "添加商品", 1000);
                    if (v9_4 == null) {
                        v9_0 = 0;
                    } else {
                        Integer v9_5 = v9_4.bounds();
                        if (v9_5 == null) {
                        } else {
                            v9_0 = Integer.valueOf(v9_5.top);
                        }
                    }
                    int v6_16 = v0_0.c("androidx.recyclerview.widget.RecyclerView").L(1).s(3000);
                    if (v6_16 == 0) {
                        int v7_7 = new Object[0];
                        timber.log.Timber.a.r("未找到 RecyclerView", v7_7);
                        v0_0.b();
                        v0_0.v(2000);
                    } else {
                        com.yunke.rpa.util.By v0_1 = v6_16.bounds();
                        int v6_1 = 10;
                        if (v9_0 == null) {
                            v9_0 = Integer.valueOf((v0_1.bottom - 10));
                        }
                        boolean v10_0 = 1;
                        int v7_2 = 0;
                        while ((v7_2 < v6_1) && (v10_0)) {
                            boolean v10_6 = com.yunke.rpa.util.BySelector.o(com.yunke.rpa.util.By.a.c("android.widget.CheckedTextView").f(0).c(0, (v0_1.top - 1), ((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue(), v9_0.intValue()).L(v2_1), 0, v2_1, v8_1);
                            if ((v10_6) && (!v10_6.isEmpty())) {
                                boolean v10_7 = v10_6.iterator();
                                while (v10_7.hasNext()) {
                                    ((com.yunke.rpa.model.UiObject) v10_7.next()).clicks();
                                    int v6_10 = new Object[0];
                                    timber.log.Timber.a.a("选中 商品", v6_10);
                                    com.yunke.rpa.util.By.a.v(500);
                                    int v8 = 0;
                                }
                            } else {
                                int v8_3 = new Object[0];
                                timber.log.Timber.a.a("未找到可选商品", v8_3);
                            }
                            com.yunke.rpa.util.By v16 = com.yunke.rpa.util.By.a;
                            v10_0 = v16.u(v0_1.centerX(), (v0_1.bottom + -200), v0_1.centerX(), kotlin.ranges.a.h((v0_1.bottom + -800), v0_1.top), 300);
                            v7_2++;
                            v16.v(500);
                            v6_1 = 10;
                            v8_1 = 0;
                        }
                        com.yunke.rpa.util.By v0_2 = com.yunke.rpa.util.By.a;
                        int v6_5 = v0_2.c("android.widget.Button").K("添加商品·").h(1).s(2000);
                        if (v6_5 == 0) {
                            int v7_4 = new Object[0];
                            timber.log.Timber.a.r("未找到 添加商品", v7_4);
                            v0_2.b();
                        } else {
                            int v8_0 = new Object[0];
                            timber.log.Timber.a.a("点击 添加商品", v8_0);
                            v6_5.click();
                            v0_2.v(2000);
                        }
                    }
                    com.yunke.rpa.util.By v0_3 = com.yunke.rpa.util.By.a;
                    com.yunke.rpa.model.UiObject v1_5 = v0_3.c("android.widget.Button").F("完成").h(1).s(2000);
                    if (v1_5 != null) {
                        Object[] v5_0 = new Object[0];
                        timber.log.Timber.a.a("点击 完成", v5_0);
                        v1_5.click();
                        v0_3.v(2000);
                    }
                    return 1;
                } else {
                    com.yunke.rpa.model.UiObject v1_7 = new Object[0];
                    timber.log.Timber.a.r("未找到 添加商品", v1_7);
                    return 0;
                }
            } else {
                com.yunke.rpa.model.UiObject v1_8 = new Object[0];
                timber.log.Timber.a.r("未找到 商品", v1_8);
                return 0;
            }
        } else {
            com.yunke.rpa.model.UiObject v1_9 = new Object[0];
            timber.log.Timber.a.a("已选 商品", v1_9);
            return 1;
        }
    }

    public static boolean d(int p18)
    {
        String v2_5;
        Object[] v1_0 = com.yunke.rpa.util.By.a;
        String v2_0 = v1_0.c("Button").i("购物").s(2000);
        int v5_0 = 0;
        if (v2_0 == null) {
            v2_5 = 0;
        } else {
            long v8_0 = new Object[0];
            timber.log.Timber.a.a("点击 购物", v8_0);
            String v2_13 = v2_0.parent();
            if (v2_13 != null) {
                v2_13.click();
            }
            v1_0.v(2000);
            v2_5 = kotlin.l.a;
        }
        if (v2_5 != null) {
            String v2_19 = com.yunke.rpa.business.scripts.douyin.l.a(v1_0, "android.widget.TextView", "本场成交", 2000);
            if (v2_19 != null) {
                Object[] v1_12 = v2_19.bounds();
                String v2_1 = 0;
                while (v2_1 < (p18 + 9)) {
                    int v10_2 = com.yunke.rpa.util.By.a;
                    int v11_4 = com.yunke.rpa.business.scripts.c.b;
                    v5_0 = v10_2.c("android.widget.TextView").F(String.valueOf(p18)).c(0, v1_12.bottom, 150, ((Number) v11_4.getValue()).intValue()).s(100);
                    if (v5_0 == 0) {
                        int v12_7 = timber.log.Timber.a;
                        int v13_3 = v12_7.v("XHS");
                        int v14_3 = new StringBuilder();
                        v14_3.append("还未找到第");
                        v14_3.append(p18);
                        v14_3.append(" 个商品");
                        int v14_4 = new Object[0];
                        v13_3.a(v14_3.toString(), v14_4);
                        Object[] v3_24 = com.yunke.rpa.business.scripts.c.c;
                        Object[] v3_0 = v12_7;
                        int v11_1 = v10_2.u((((Number) v3_24.getValue()).intValue() / 2), (((Number) v11_4.getValue()).intValue() - 100), (((Number) v3_24.getValue()).intValue() / 2), (((Number) v11_4.getValue()).intValue() + -1060), 300);
                        v2_1 += 3;
                        Object[] v3_1 = v3_0.v("XHS");
                        String v4_1 = new StringBuilder();
                        v4_1.append("scrollState:");
                        v4_1.append(v11_1);
                        int v11_2 = new Object[0];
                        v3_1.a(v4_1.toString(), v11_2);
                        v10_2.v(200);
                    } else {
                        Object[] v1_2 = timber.log.Timber.a.v("XHS");
                        String v2_3 = new StringBuilder();
                        v2_3.append("找到第");
                        v2_3.append(p18);
                        v2_3.append(" 个商品");
                        String v2_4 = new Object[0];
                        v1_2.a(v2_3.toString(), v2_4);
                        break;
                    }
                }
                if (v5_0 != 0) {
                    timber.log.Timber$b v0_2 = v5_0.parent();
                    if (v0_2 != null) {
                        timber.log.Timber$b v0_3 = v0_2.parent();
                        if (v0_3 != null) {
                            timber.log.Timber$b v0_4 = v0_3.parent();
                            if (v0_4 != null) {
                                Object[] v1_4;
                                timber.log.Timber$b v0_5 = v0_4.bounds();
                                String v2_6 = com.yunke.rpa.business.scripts.c.b;
                                if (v0_5.bottom <= ((Number) v2_6.getValue()).intValue()) {
                                    v1_4 = 0;
                                } else {
                                    v1_4 = Math.abs((v0_5.bottom - ((Number) v2_6.getValue()).intValue()));
                                    int v10_0 = com.yunke.rpa.util.By.a;
                                    Object[] v3_8 = com.yunke.rpa.business.scripts.c.c;
                                    v10_0.u((((Number) v3_8.getValue()).intValue() / 2), (((Number) v2_6.getValue()).intValue() - 100), (((Number) v3_8.getValue()).intValue() / 2), ((((Number) v2_6.getValue()).intValue() - v1_4) + -200), 300);
                                    v10_0.v(200);
                                }
                                String v2_11 = com.yunke.rpa.util.By.a;
                                timber.log.Timber$b v0_9 = v2_11.c("TextView").F("弹卡").c(v0_5.left, (v0_5.top - v1_4), v0_5.right, (v0_5.bottom + v1_4)).s(200);
                                if (v0_9 == null) {
                                    Object[] v1_7 = new Object[0];
                                    timber.log.Timber.a.v("XHS").r("未找到 弹卡", v1_7);
                                    return 0;
                                } else {
                                    Object[] v3_15 = new Object[0];
                                    timber.log.Timber.a.v("XHS").a("点击弹卡", v3_15);
                                    v0_9.clicks();
                                    v2_11.v(1500);
                                    v2_11.b();
                                    v2_11.v(1500);
                                    return 1;
                                }
                            }
                        }
                    }
                    Object[] v1_10 = new Object[0];
                    timber.log.Timber.a.r("未找到 商品ViewGroup", v1_10);
                    com.yunke.rpa.util.By.a.b();
                }
                return 0;
            } else {
                String v2_16 = new Object[0];
                timber.log.Timber.a.r("未找到 本场成交", v2_16);
                v1_0.b();
                return 0;
            }
        } else {
            Object[] v1_11 = new Object[0];
            timber.log.Timber.a.r("未找到 购物", v1_11);
            return 0;
        }
    }

    public static boolean e(int p7, int p8)
    {
        int v0_3 = timber.log.Timber.a.v("XHS");
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("isStopping：");
        v5_1.append(com.yunke.rpa.business.scripts.xhs.f.b);
        v5_1.append(", isStartLive:");
        v5_1.append(com.yunke.rpa.business.scripts.xhs.f.a);
        v5_1.append(", isReplayCommon:");
        v5_1.append(com.yunke.rpa.business.scripts.xhs.f.c);
        v5_1.append(",  isChangedGood:");
        v5_1.append(com.yunke.rpa.business.scripts.xhs.f.d);
        Object[] v3_0 = new Object[0];
        v0_3.a(v5_1.toString(), v3_0);
        if ((!com.yunke.rpa.business.scripts.xhs.f.b) && ((com.yunke.rpa.business.scripts.xhs.f.a) && ((!com.yunke.rpa.business.scripts.xhs.f.c) && (!com.yunke.rpa.business.scripts.xhs.f.d)))) {
            int v7_1;
            com.yunke.rpa.business.scripts.xhs.f.d = 1;
            if (p7 != 0) {
                v7_1 = 0;
            } else {
                v7_1 = com.yunke.rpa.business.scripts.xhs.f.d(p8);
            }
            com.yunke.rpa.business.scripts.xhs.f.d = 0;
            return v7_1;
        } else {
            return 0;
        }
    }

    public static boolean f(long p17, String p19, String p20, boolean p21, int p22, j4.l p23, j4.a p24, com.yunke.rpa.business.scripts.xhs.e p25)
    {
        timber.log.Timber$a v8 = timber.log.Timber.a;
        com.yunke.rpa.util.By v9_2 = com.android.lib.base.utils.a.e("com.xingin.xhs");
        int v10_1 = new StringBuilder();
        v10_1.append("小红书版本：");
        v10_1.append(v9_2);
        long v11_1 = new Object[0];
        v8.k(v10_1.toString(), v11_1);
        com.yunke.rpa.business.scripts.c.c("com.xingin.xhs");
        com.yunke.rpa.util.By v9_1 = com.yunke.rpa.util.By.a;
        long v11_4 = v9_1.A("跳过").s(500);
        if (v11_4 != 0) {
            v11_4.click();
        }
        Object[] v7_1;
        v9_1.v(5000);
        com.yunke.rpa.business.scripts.xhs.f.l();
        kotlin.c v13 = com.yunke.rpa.windows.a1.a;
        ((com.yunke.rpa.windows.a1) v13.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("准备进入发布页");
        int v15_2 = new Object[0];
        v8.a("查找 发布", v15_2);
        long v14_8 = v9_1.c("RelativeLayout").i("发布").s(5000);
        if (v14_8 == 0) {
            v7_1 = 0;
        } else {
            Object[] v7_2 = new Object[0];
            v8.a("点击 发布", v7_2);
            v14_8.click();
            v9_1.v(1500);
            v7_1 = kotlin.l.a;
        }
        if (v7_1 != null) {
            int v4_12 = v9_1.c("TextView").F("拍摄与直播").s(5000);
            if (v4_12 != 0) {
                long v14_10 = new Object[0];
                v8.a("点击 拍摄与直播", v14_10);
                v4_12.clicks();
                v9_1.v(2000);
            }
            int v4_17;
            ((com.yunke.rpa.windows.a1) v13.getValue()).getClass();
            com.yunke.rpa.windows.a1.a("准备进入开播页");
            v9_1.v(2000);
            int v4_16 = v9_1.j("TextView", "直播", 5);
            if (v4_16 == 0) {
                v4_17 = 0;
            } else {
                int v4_19;
                int v15_5 = new Object[0];
                v8.a("点击 直播", v15_5);
                int v4_18 = v4_16.parent();
                if (v4_18 == 0) {
                    v4_19 = 0;
                } else {
                    v4_19 = v4_18.unwrap();
                }
                v9_1.d(v4_19);
                v9_1.v(2000);
                v4_17 = kotlin.l.a;
            }
            if (v4_17 != 0) {
                String v3_1 = v9_1.j("TextView", "开直播", 5);
                if (v3_1 != null) {
                    int v15_0;
                    Object[] v7_0 = new Object[0];
                    v8.a("点击 开直播", v7_0);
                    String v3_2 = v3_1.parent();
                    if (v3_2 == null) {
                        v15_0 = 0;
                    } else {
                        v15_0 = v3_2.unwrap();
                    }
                    v9_1.d(v15_0);
                    v9_1.v(2500);
                }
                p25.a = 1;
                if (!p25.isInterrupted()) {
                    p25.interrupt();
                }
                ((com.yunke.rpa.windows.a1) v13.getValue()).getClass();
                com.yunke.rpa.windows.a1.a("准备设置封面");
                if ((!p21) || (com.yunke.rpa.business.scripts.xhs.f.i())) {
                    ((com.yunke.rpa.windows.a1) v13.getValue()).getClass();
                    com.yunke.rpa.windows.a1.a("准备设置标题");
                    String v3_12 = v9_1.c("android.widget.EditText").s(3000);
                    if (v3_12 != null) {
                        v3_12.click();
                        v9_1.v(1000);
                        v3_12.setText(p20);
                        v9_1.v(1000);
                        v9_1.b();
                    }
                    v9_1.v(4000);
                    if (p22 == 0) {
                        ((com.yunke.rpa.windows.a1) v13.getValue()).getClass();
                        com.yunke.rpa.windows.a1.a("准备添加商品");
                        int v4_7 = new Object[0];
                        v8.a("添加商品", v4_7);
                        if (!com.yunke.rpa.business.scripts.xhs.f.c()) {
                            String v1_4 = new Object[0];
                            v8.r("添加商品失败", v1_4);
                            if (p23 != null) {
                                p23.invoke("添加商品失败");
                            }
                            return 0;
                        }
                    }
                    ((com.yunke.rpa.windows.a1) v13.getValue()).getClass();
                    com.yunke.rpa.windows.a1.a("准备开始直播");
                    Object[] v2_4 = v9_1.c("TextView").F("开始直播").s(2000);
                    if (v2_4 == null) {
                        Object[] v2_5 = new Object[0];
                        v8.r("未找到 开始直播", v2_5);
                        if (p23 != null) {
                            p23.invoke("未找到 开始直播");
                        }
                        return 0;
                    } else {
                        v9_1.d(v2_4.unwrap());
                        com.yunke.rpa.business.scripts.xhs.f.a = 1;
                        com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
                        com.yunke.rpa.business.scripts.xhs.f.f = new com.yunke.rpa.business.scripts.xhs.c(p17, p19);
                        com.yunke.rpa.business.scripts.xhs.c v0_6 = com.yunke.rpa.business.scripts.xhs.f.f;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6);
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.xingin.xhs", "packageName");
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_6, "delegate");
                        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v0_6;
                        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.xingin.xhs";
                        p24.invoke();
                        return 1;
                    }
                } else {
                    if (p23 != null) {
                        p23.invoke("设置封面失败");
                    }
                    return 0;
                }
            } else {
                String v1_6 = new Object[0];
                v8.r("未找到 直播", v1_6);
                if (p23 != null) {
                    p23.invoke("未找到 直播");
                }
                return 0;
            }
        } else {
            String v1_7 = new Object[0];
            v8.r("未找到 发布按钮", v1_7);
            if (p23 != null) {
                p23.invoke("未找到 发布按钮");
            }
            return 0;
        }
    }

    public static boolean g(String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "content");
        if (!com.yunke.rpa.business.scripts.xhs.f.b) {
            com.yunke.rpa.business.scripts.xhs.f.c = 1;
            com.yunke.rpa.util.By v2 = com.yunke.rpa.util.By.a;
            com.yunke.rpa.model.UiObject v4_2 = v2.c("Button").i("连主播").s(1000);
            if (v4_2 == null) {
                com.yunke.rpa.model.UiObject v4_3 = timber.log.Timber.a;
                int v8_0 = new Object[0];
                v4_3.r("未找到 【连主播】", v8_0);
                int v8_2 = com.yunke.rpa.business.scripts.douyin.i.a(v2, "TextView", "更多", 1000);
                if (v8_2 != 0) {
                    int v8_4;
                    int v8_3 = v8_2.parent();
                    if (v8_3 == 0) {
                        v8_4 = 0;
                    } else {
                        v8_4 = Boolean.valueOf(v8_3.click());
                    }
                    if (v8_4 != 0) {
                        v2.v(1500);
                        com.yunke.rpa.model.UiObject v4_6 = v2.c("TextView").F("评论").s(500);
                        if (v4_6 == null) {
                            Object[] v12_5 = new Object[0];
                            timber.log.Timber.a.r("未找到 【评论】", v12_5);
                            com.yunke.rpa.business.scripts.xhs.f.c = 0;
                            return 0;
                        } else {
                            v4_6.click();
                            com.yunke.rpa.model.UiObject v4_10 = v2.c("EditText").m("说点什么").s(500);
                            if (v4_10 == null) {
                                Object[] v12_6 = new Object[0];
                                timber.log.Timber.a.r("未找到 【说点什么】", v12_6);
                                com.yunke.rpa.business.scripts.xhs.f.c = 0;
                                return 0;
                            } else {
                                v4_10.click();
                                if ((p12 != null) && ((p12.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(p12, "null")))) {
                                    StringBuilder v9_6 = new StringBuilder();
                                    v9_6.append("@");
                                    v9_6.append(p12);
                                    v9_6.append(" ");
                                    v9_6.append(p11);
                                    p11 = v9_6.toString();
                                }
                                if (p11.length() > 40) {
                                    p11 = p11.substring(0, 40);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p11, "substring(...)");
                                }
                                v4_10.setText(p11);
                                v2.v(1000);
                                timber.log.Timber$a v11_3 = v2.c("Button").F("发送").s(500);
                                if (v11_3 == null) {
                                    Object[] v12_3 = new Object[0];
                                    timber.log.Timber.a.r("未找到 【发送】", v12_3);
                                    com.yunke.rpa.business.scripts.xhs.f.c = 0;
                                    return 0;
                                } else {
                                    v11_3.click();
                                    com.yunke.rpa.business.scripts.xhs.f.c = 0;
                                    return 1;
                                }
                            }
                        }
                    }
                }
                timber.log.Timber$a v11_5 = new Object[0];
                v4_3.r("未找到 【更多】", v11_5);
                com.yunke.rpa.business.scripts.xhs.f.c = 0;
                return 0;
            } else {
                v4_2.click();
            }
        } else {
            return 0;
        }
    }

    public static void h(android.view.accessibility.AccessibilityNodeInfo p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "node");
        try {
            if ((!com.yunke.rpa.business.scripts.xhs.f.b) && ((com.yunke.rpa.business.scripts.xhs.f.a) && ((!com.yunke.rpa.business.scripts.xhs.f.c) && (p10.getChildCount() > 0)))) {
                int v0_2 = new java.util.ArrayList();
                int v1_0 = (p10.getChildCount() - 1);
                while ((-1 < v1_0) && (v0_2.size() < 10)) {
                    kotlin.Pair v2_0 = p10.getChild(v1_0);
                    if (v2_0 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
                        kotlin.Pair v2_1 = com.yunke.rpa.business.scripts.xhs.f.a(v2_0);
                        if (v2_1 != null) {
                            v0_2.add(v2_1);
                        }
                    } else {
                    }
                    v1_0--;
                }
                kotlin.collections.v.Q(v0_2);
                java.util.ArrayList v10_3 = new java.util.ArrayList();
                int v1_2 = v0_2.size();
                kotlinx.coroutines.flow.q v3_0 = 0;
                while (v3_0 < v1_2) {
                    String v5_6 = v0_2.get(v3_0);
                    v3_0++;
                    Object[] v6_1 = ((kotlin.Pair) v5_6);
                    Object v8 = v6_1.getFirst();
                    Object[] v6_2 = v6_1.getSecond();
                    StringBuilder v9_1 = new StringBuilder();
                    v9_1.append(v8);
                    v9_1.append(":");
                    v9_1.append(v6_2);
                    if (!com.yunke.rpa.business.scripts.xhs.f.i.contains(v9_1.toString())) {
                        v10_3.add(v5_6);
                    }
                }
                int v0_5 = v10_3.size();
                int v1_3 = 0;
                while (v1_3 < v0_5) {
                    kotlinx.coroutines.flow.q v3_9 = v10_3.get(v1_3);
                    v1_3++;
                    kotlinx.coroutines.flow.q v3_10 = ((kotlin.Pair) v3_9);
                    String v5_5 = com.yunke.rpa.business.scripts.xhs.f.i;
                    if (v5_5.size() >= 50) {
                        v5_5.removeFirst();
                    }
                    Object[] v6_6 = v3_10.getFirst();
                    kotlinx.coroutines.flow.q v3_11 = v3_10.getSecond();
                    StringBuilder v7_3 = new StringBuilder();
                    v7_3.append(v6_6);
                    v7_3.append(":");
                    v7_3.append(v3_11);
                    v5_5.addLast(v7_3.toString());
                }
                int v0_6 = v10_3.size();
                int v1_4 = 0;
                while (v1_4 < v0_6) {
                    kotlinx.coroutines.flow.q v3_2 = v10_3.get(v1_4);
                    v1_4++;
                    kotlinx.coroutines.flow.q v3_3 = ((kotlin.Pair) v3_2);
                    kotlin.Pair v4_4 = timber.log.Timber.a.v("XHS");
                    String v5_2 = new StringBuilder();
                    v5_2.append("收到新评论：");
                    v5_2.append(v3_3);
                    Object[] v6_4 = new Object[0];
                    v4_4.k(v5_2.toString(), v6_4);
                    kotlin.Pair v4_6 = ((String) v3_3.getFirst());
                    String v5_4 = "";
                    if (v4_6 == null) {
                        v4_6 = "";
                    }
                    kotlinx.coroutines.flow.q v3_5 = ((String) v3_3.getSecond());
                    if (v3_5 != null) {
                        v5_4 = v3_5;
                    } else {
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v4_6, "sender");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_4, "content");
                    com.yunke.rpa.business.scripts.xhs.d.a.setValue(kotlin.f.a(v4_6, v5_4));
                }
            }
        } catch (java.util.ArrayList v10_1) {
            timber.log.Timber.a.s(v10_1);
        }
        return;
    }

    public static boolean i()
    {
        timber.log.Timber$a v1_1;
        Object[] v0_0 = com.yunke.rpa.util.By.a;
        timber.log.Timber$a v1_27 = v0_0.c("TextView").G("封面").s(8000);
        if (v1_27 == null) {
            v1_1 = 0;
        } else {
            StringBuilder v8_6 = v1_27.parent();
            if (v8_6 != null) {
                v8_6.clicks();
            }
            Object[] v9_0 = v1_27.text();
            timber.log.Timber$a v1_17 = v1_27.bounds();
            long v10_1 = new StringBuilder();
            v10_1.append("点击  text=");
            v10_1.append(v9_0);
            v10_1.append(" bounds=");
            v10_1.append(v1_17);
            Object[] v9_1 = new Object[0];
            timber.log.Timber.a.a(v10_1.toString(), v9_1);
            v0_0.v(2500);
            v1_1 = kotlin.l.a;
        }
        if (v1_1 == null) {
            timber.log.Timber$a v1_23;
            timber.log.Timber$a v1_22 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "换封面", 15000);
            if (v1_22 == null) {
                v1_23 = 0;
            } else {
                String v15 = v1_22.text();
                StringBuilder v8_10 = v1_22.bounds();
                Object[] v9_3 = new StringBuilder();
                v9_3.append("点击  text=");
                v9_3.append(v15);
                v9_3.append(" bounds=");
                v9_3.append(v8_10);
                Object[] v9_4 = new Object[0];
                timber.log.Timber.a.a(v9_3.toString(), v9_4);
                v0_0.v(1000);
                v0_0.d(v1_22.unwrap());
                v0_0.v(3000);
                v1_23 = kotlin.l.a;
            }
            if (v1_23 == null) {
                String v2_3;
                timber.log.Timber$a v1_26 = timber.log.Timber.a;
                android.graphics.Rect v6_5 = new Object[0];
                v1_26.r("未找到 换封面", v6_5);
                String v2_25 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "封面设置", 8000);
                if (v2_25 == null) {
                    v2_3 = 0;
                } else {
                    String v3_9 = v2_25.text();
                    android.graphics.Rect v6_7 = v2_25.bounds();
                    StringBuilder v8_14 = new StringBuilder();
                    v8_14.append("点击  text=");
                    v8_14.append(v3_9);
                    v8_14.append(" bounds=");
                    v8_14.append(v6_7);
                    android.graphics.Rect v6_8 = new Object[0];
                    v1_26.a(v8_14.toString(), v6_8);
                    v0_0.v(1000);
                    v0_0.e(((float) (v2_25.bounds().right - 10)), ((float) (v2_25.bounds().bottom - 10)));
                    v0_0.v(3000);
                    v2_3 = kotlin.l.a;
                }
                if (v2_3 == null) {
                    String v2_7;
                    String v2_4 = new Object[0];
                    v1_26.r("未找到 封面设置", v2_4);
                    String v2_6 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "更换封面", 15000);
                    if (v2_6 == null) {
                        v2_7 = 0;
                    } else {
                        String v3_1 = v2_6.text();
                        android.graphics.Rect v6_0 = v2_6.bounds();
                        StringBuilder v8_2 = new StringBuilder();
                        v8_2.append("点击  text=");
                        v8_2.append(v3_1);
                        v8_2.append(" bounds=");
                        v8_2.append(v6_0);
                        android.graphics.Rect v6_1 = new Object[0];
                        v1_26.a(v8_2.toString(), v6_1);
                        v0_0.v(1000);
                        v0_0.e(((float) (v2_6.bounds().right - 10)), ((float) (v2_6.bounds().bottom - 10)));
                        v0_0.v(3000);
                        v2_7 = kotlin.l.a;
                    }
                    if (v2_7 == null) {
                        Object[] v0_4 = new Object[0];
                        v1_26.r("未找到 更换封面", v0_4);
                        return 0;
                    }
                }
                String v2_15;
                String v2_14 = v0_0.x("传封面").s(5000);
                if (v2_14 == null) {
                    v2_15 = 0;
                } else {
                    String v3_7 = v2_14.text();
                    android.graphics.Rect v6_2 = v2_14.bounds();
                    StringBuilder v8_5 = new StringBuilder();
                    v8_5.append("点击  text=");
                    v8_5.append(v3_7);
                    v8_5.append(" bounds=");
                    v8_5.append(v6_2);
                    Object[] v4_1 = new Object[0];
                    v1_26.a(v8_5.toString(), v4_1);
                    v0_0.d(v2_14.unwrap());
                    v0_0.v(1500);
                    v2_15 = kotlin.l.a;
                }
                if (v2_15 == null) {
                    Object[] v0_3 = new Object[0];
                    v1_26.r("未找到 传封面", v0_3);
                    return 0;
                }
            }
        }
        if (v0_0.c("android.widget.TextView").G("访问照片、视频").s(2000) != null) {
            timber.log.Timber$a v1_7 = v0_0.c("android.widget.TextView").G("允许").s(1500);
            if (v1_7 != null) {
                v0_0.d(v1_7.unwrap());
                v0_0.v(1000);
            }
        }
        timber.log.Timber$a v1_11 = v0_0.c("androidx.recyclerview.widget.RecyclerView").s(2000);
        if (v1_11 != null) {
            if (v1_11.childCount() >= 3) {
                android.graphics.Rect v6_3;
                timber.log.Timber$a v1_12 = v1_11.child(2);
                if (v1_12 == null) {
                    v6_3 = 0;
                } else {
                    v0_0.d(v1_12.unwrap());
                    v0_0.v(3000);
                    v6_3 = kotlin.l.a;
                }
                if (v6_3 != null) {
                    timber.log.Timber$a v1_15 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "完成", 2000);
                    if (v1_15 == null) {
                        return 0;
                    } else {
                        v1_15.clicks();
                        Object[] v4_6 = new Object[0];
                        timber.log.Timber.a.k("点击 完成", v4_6);
                        v0_0.v(2000);
                        return 1;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            timber.log.Timber$a v1_18 = new Object[0];
            timber.log.Timber.a.r("未找到 相册列表", v1_18);
            return 0;
        }
    }

    public static kotlin.l j(android.view.accessibility.AccessibilityNodeInfo p6)
    {
        if (p6 != null) {
            if ((!com.yunke.rpa.business.scripts.xhs.f.b) && ((com.yunke.rpa.business.scripts.xhs.f.a) && (!com.yunke.rpa.business.scripts.xhs.f.c))) {
                try {
                    kotlin.Pair v6_9 = p6.getParent();
                } catch (String v0_14) {
                    timber.log.Timber.a.s(v0_14);
                    return kotlin.l.a;
                }
                if (v6_9 == null) {
                    return kotlin.l.a;
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_9);
                    if (v6_9.getChildCount() <= 1) {
                        return kotlin.l.a;
                    } else {
                        kotlin.Pair v6_1 = v6_9.getChild((v6_9.getChildCount() - 1));
                        if (v6_1 != null) {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1);
                            if (v6_1.getChildCount() <= 1) {
                                return kotlin.l.a;
                            } else {
                                String v0_8 = v6_1.getChild((v6_1.getChildCount() - 1)).getText();
                                if (v0_8 != null) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_8);
                                    kotlin.Pair v6_4 = kotlin.text.StringsKt__StringsKt.z0(v0_8, new String[] {" "}), 0, 0, 6, 0);
                                    if (v6_4.size() == 2) {
                                        kotlin.Pair v6_6 = ((String) v6_4.get(0));
                                        if ((v6_6.length() <= 0) || (kotlin.jvm.internal.Intrinsics.areEqual(v6_6, com.yunke.rpa.business.scripts.xhs.f.h))) {
                                            return kotlin.l.a;
                                        } else {
                                            com.yunke.rpa.business.scripts.xhs.f.h = v6_6;
                                            String v2_2 = new StringBuilder();
                                            v2_2.append("进入的观众：");
                                            v2_2.append(v6_6);
                                            String v0_12 = new Object[0];
                                            timber.log.Timber.a.a(v2_2.toString(), v0_12);
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v6_6, "sender");
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter("来了", "content");
                                            com.yunke.rpa.business.scripts.xhs.d.a.setValue(kotlin.f.a(v6_6, "来了"));
                                            return kotlin.l.a;
                                        }
                                    } else {
                                        return kotlin.l.a;
                                    }
                                } else {
                                    return kotlin.l.a;
                                }
                            }
                        } else {
                            return kotlin.l.a;
                        }
                    }
                }
            } else {
                return kotlin.l.a;
            }
        } else {
            return kotlin.l.a;
        }
    }

    public static void k()
    {
        com.yunke.rpa.business.scripts.xhs.d.a.setValue(0);
        com.yunke.rpa.business.scripts.xhs.f.f = 0;
        com.yunke.rpa.business.scripts.xhs.f.a = 0;
        com.yunke.rpa.business.scripts.xhs.f.b = 0;
        com.yunke.rpa.business.scripts.xhs.f.c = 0;
        com.yunke.rpa.business.scripts.xhs.f.d = 0;
        com.yunke.rpa.business.scripts.xhs.f.e = 0;
        com.yunke.rpa.business.scripts.xhs.f.h = 0;
        com.yunke.rpa.business.scripts.xhs.f.i.clear();
        com.yunke.rpa.business.scripts.xhs.f.l();
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
        return;
    }

    public static void l()
    {
        int v0_0 = com.yunke.rpa.business.scripts.xhs.f.g;
        if (v0_0 != 0) {
            v0_0.a = 1;
            if (!v0_0.isInterrupted()) {
                Thread.interrupted();
            }
        }
        com.yunke.rpa.business.scripts.xhs.f.g = 0;
        return;
    }
}
