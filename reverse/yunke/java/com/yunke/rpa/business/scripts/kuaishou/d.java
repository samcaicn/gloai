package com.yunke.rpa.business.scripts.kuaishou;
public abstract class d {
    public static com.yunke.rpa.business.scripts.kuaishou.b a;
    public static String b;
    public static boolean c;
    public static boolean d;
    public static boolean e;

    public static com.yunke.rpa.model.UiObject a()
    {
        timber.log.Timber$a v0_0 = com.yunke.rpa.windows.a1.a;
        ((com.yunke.rpa.windows.a1) v0_0.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("准备添加封面");
        Thread.sleep(1000);
        com.yunke.rpa.util.By v3 = com.yunke.rpa.util.By.a;
        com.yunke.rpa.model.UiObject v4_2 = v3.x("添加封面").s(500);
        if (v4_2 == null) {
            v4_2 = v3.x("更新封面").s(500);
        }
        long v10_0;
        if (v4_2 == null) {
            v10_0 = 0;
        } else {
            long v10_1 = v4_2.click();
            timber.log.Timber$a v12_2 = v4_2.text();
            Object[] v13_4 = new StringBuilder();
            v13_4.append("点击 ");
            v13_4.append(v12_2);
            v13_4.append(" click=");
            v13_4.append(v10_1);
            v13_4.append("  ");
            Object[] v13_5 = new Object[0];
            timber.log.Timber.a.a(v13_4.toString(), v13_5);
            if (v10_1 == 0) {
                v3.d(v4_2.unwrap());
            }
            v10_0 = kotlin.l.a;
        }
        if (v10_0 != 0) {
            timber.log.Timber$a v0_19;
            ((com.yunke.rpa.windows.a1) v0_0.getValue()).getClass();
            com.yunke.rpa.windows.a1.a("准备进入封面选择页");
            Thread.sleep(1000);
            timber.log.Timber$a v0_18 = com.yunke.rpa.business.scripts.douyin.i.a(v3, "TextView", "从相册选取", 500);
            if (v0_18 == null) {
                v0_19 = 0;
            } else {
                String v2_7;
                String v2_6 = v0_18.parent();
                if (v2_6 == null) {
                    v2_7 = 0;
                } else {
                    v2_7 = Boolean.valueOf(v2_6.click());
                }
                String v11_2 = new StringBuilder();
                v11_2.append("点击 从相册选取 click=");
                v11_2.append(v2_7);
                v11_2.append("  ");
                timber.log.Timber$a v12_6 = new Object[0];
                timber.log.Timber.a.a(v11_2.toString(), v12_6);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_7, Boolean.TRUE)) {
                    v3.d(v0_18.unwrap());
                }
                v0_19 = kotlin.l.a;
            }
            if (v0_19 != null) {
                timber.log.Timber$a v0_2;
                Thread.sleep(2000);
                timber.log.Timber$a v0_1 = v3.c("ImageView").i("预览").s(5000);
                if (v0_1 == null) {
                    v0_2 = 0;
                } else {
                    String v2_0 = v0_1.click();
                    Object[] v13_1 = new StringBuilder();
                    v13_1.append("点击 预览 click=");
                    v13_1.append(v2_0);
                    v13_1.append("  ");
                    Object[] v13_2 = new Object[0];
                    timber.log.Timber.a.a(v13_1.toString(), v13_2);
                    if (v2_0 == null) {
                        v3.d(v0_1.unwrap());
                    }
                    v0_2 = kotlin.l.a;
                }
                if (v0_2 != null) {
                    Thread.sleep(2000);
                    timber.log.Timber$a v0_6 = v3.c("TextView").F("确定").s(500);
                    if (v0_6 == null) {
                        Object[] v1_0 = new Object[0];
                        timber.log.Timber.a.r("未找到确定", v1_0);
                        return 0;
                    } else {
                        v0_6.click();
                        Thread.sleep(1500);
                        timber.log.Timber$a v0_10 = v3.c("TextView").F("选取").s(500);
                        if (v0_10 != null) {
                            v0_10.click();
                        }
                        return v4_2;
                    }
                } else {
                    Object[] v1_2 = new Object[0];
                    timber.log.Timber.a.r("未找到 RecyclerView", v1_2);
                    return 0;
                }
            } else {
                Object[] v1_3 = new Object[0];
                timber.log.Timber.a.r("未找到 从相册选取", v1_3);
                return 0;
            }
        } else {
            Object[] v1_4 = new Object[0];
            timber.log.Timber.a.r("未找到 封面", v1_4);
            return 0;
        }
    }

    public static void b(long p19, String p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "liveTaskId");
        if (!com.yunke.rpa.business.scripts.kuaishou.d.c) {
            com.yunke.rpa.business.scripts.kuaishou.KSScript$captureLiveData$1$6 v5_0;
            String v0_8 = com.yunke.rpa.util.By.a;
            com.yunke.rpa.model.db.EndLiveEntity v1_0 = com.yunke.rpa.business.scripts.douyin.i.a(v0_8, "TextView", "直播已结束", 20000);
            kotlinx.coroutines.m0 v2_0 = timber.log.Timber.a;
            if (v1_0 == null) {
                v5_0 = 0;
            } else {
                v5_0 = v1_0.bounds();
            }
            Object[] v6_0;
            if (v1_0 == null) {
                v6_0 = 0;
            } else {
                v6_0 = v1_0.getText();
            }
            int v7_7 = new StringBuilder();
            v7_7.append("ylNode=");
            v7_7.append(v5_0);
            v7_7.append("--");
            v7_7.append(v6_0);
            int v7_9 = new Object[0];
            v2_0.a(v7_7.toString(), v7_9);
            if (v1_0 != null) {
                com.yunke.rpa.business.scripts.kuaishou.KSScript$captureLiveData$1$6 v5_13;
                com.yunke.rpa.business.scripts.kuaishou.d.c = 1;
                com.yunke.rpa.business.scripts.kuaishou.KSScript$captureLiveData$1$6 v5_6 = new Object[0];
                v2_0.a("触发直播结束页面", v5_6);
                com.yunke.rpa.business.scripts.kuaishou.d.d = 0;
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
                com.yunke.rpa.business.scripts.kuaishou.d.a = 0;
                com.yunke.live.YKLiveService.Companion.getInstance().stopCurrentLive();
                com.yunke.rpa.business.scripts.kuaishou.KSScript$captureLiveData$1$6 v5_11 = v0_8.A("直播时长").s(1000);
                if (v5_11 == null) {
                    v5_13 = 0;
                } else {
                    String v9_1 = v5_11.text();
                    if ((v9_1 == null) || (v9_1.length() <= 0)) {
                    } else {
                        v5_13 = kotlin.text.t.B(v9_1, "直播时长 ", "", 0, 4, 0);
                    }
                }
                String v9_0;
                String v9_4 = v0_8.x("观看人数").s(1000);
                if (v9_4 == null) {
                    v9_0 = 0;
                } else {
                    String v9_5 = v9_4.parent();
                    if (v9_5 == null) {
                    } else {
                        String v9_6 = v9_5.find(v0_8.c("android.widget.TextView"));
                        if ((v9_6 == null) || (v9_6.size() != 2)) {
                        } else {
                            int v14_19 = ((com.yunke.rpa.model.UiObject) v9_6.get(0)).getText();
                            int v15_0 = ((com.yunke.rpa.model.UiObject) v9_6.get(1)).getText();
                            int v3_1 = new StringBuilder();
                            v3_1.append("触发直播结束页面=");
                            v3_1.append(v14_19);
                            v3_1.append("----");
                            v3_1.append(v15_0);
                            int v14_0 = new Object[0];
                            v2_0.a(v3_1.toString(), v14_0);
                            v9_0 = ((com.yunke.rpa.model.UiObject) v9_6.get(1)).text();
                        }
                    }
                }
                int v3_12;
                int v3_9 = v0_8.x("新增粉丝").s(1000);
                if (v3_9 == 0) {
                    v3_12 = 0;
                } else {
                    int v3_10 = v3_9.parent();
                    if (v3_10 == 0) {
                    } else {
                        int v3_11 = v3_10.find(v0_8.c("android.widget.TextView"));
                        if ((v3_11 == 0) || (v3_11.size() != 2)) {
                        } else {
                            int v14_5 = ((com.yunke.rpa.model.UiObject) v3_11.get(0)).getText();
                            int v15_3 = ((com.yunke.rpa.model.UiObject) v3_11.get(1)).getText();
                            CharSequence v12_1 = new StringBuilder();
                            v12_1.append("触发直播结束页面=");
                            v12_1.append(v14_5);
                            v12_1.append("----");
                            v12_1.append(v15_3);
                            int v14_6 = new Object[0];
                            v2_0.a(v12_1.toString(), v14_6);
                            v3_12 = ((com.yunke.rpa.model.UiObject) v3_11.get(1)).text();
                        }
                    }
                }
                int v7_0;
                CharSequence v12_5 = v0_8.x("送礼人数").s(1000);
                if (v12_5 == null) {
                    v7_0 = 0;
                } else {
                    CharSequence v12_6 = v12_5.parent();
                    if (v12_6 == null) {
                    } else {
                        CharSequence v12_7 = v12_6.find(v0_8.c("android.widget.TextView"));
                        if ((v12_7 == null) || (v12_7.size() != 2)) {
                        } else {
                            int v14_11 = ((com.yunke.rpa.model.UiObject) v12_7.get(0)).getText();
                            int v15_7 = ((com.yunke.rpa.model.UiObject) v12_7.get(1)).getText();
                            int v7_2 = new StringBuilder();
                            v7_2.append("触发直播结束页面=");
                            v7_2.append(v14_11);
                            v7_2.append("----");
                            v7_2.append(v15_7);
                            String v8_0 = new Object[0];
                            v2_0.a(v7_2.toString(), v8_0);
                            v7_0 = ((com.yunke.rpa.model.UiObject) v12_7.get(1)).text();
                        }
                    }
                }
                String v10_0;
                String v8_3 = v0_8.x("收获点赞").s(1000);
                if (v8_3 == null) {
                    v10_0 = 0;
                } else {
                    String v8_4 = v8_3.parent();
                    if (v8_4 == null) {
                    } else {
                        String v0_2 = v8_4.find(v0_8.c("android.widget.TextView"));
                        if ((v0_2 == null) || (v0_2.size() != 2)) {
                        } else {
                            String v8_8 = ((com.yunke.rpa.model.UiObject) v0_2.get(0)).getText();
                            CharSequence v12_10 = ((com.yunke.rpa.model.UiObject) v0_2.get(1)).getText();
                            StringBuilder v13_1 = new StringBuilder();
                            v13_1.append("触发直播结束页面=");
                            v13_1.append(v8_8);
                            v13_1.append("----");
                            v13_1.append(v12_10);
                            Object[] v6_1 = new Object[0];
                            v2_0.a(v13_1.toString(), v6_1);
                            v10_0 = ((com.yunke.rpa.model.UiObject) v0_2.get(1)).text();
                        }
                    }
                }
                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.scripts.kuaishou.KSScript$captureLiveData$1$6(new com.yunke.rpa.model.db.EndLiveEntity(p19, p21, v3_12, v5_13, v7_0, 0, v9_0, v10_0, 0, 0, 0, 0, 0, 0, 16160, 0), 0), 3, 0);
            }
        }
        return;
    }

    public static void c(j4.a p10, j4.a p11, j4.p p12)
    {
        int v1_0 = com.yunke.rpa.business.scripts.kuaishou.d.e;
        if (v1_0 == 0) {
            v1_0 = com.yunke.rpa.business.scripts.kuaishou.d.d;
            if (v1_0 != 0) {
                com.yunke.rpa.business.scripts.kuaishou.d.e = 1;
                com.yunke.rpa.business.d.a();
                v1_0 = 0;
                String v3_2 = com.yunke.rpa.util.d.c(com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.b);
                boolean v4_1 = new StringBuilder();
                v4_1.append("stopLive------- AccessibilityService state=");
                v4_1.append(v3_2);
                boolean v4_2 = new Object[0];
                timber.log.Timber.a.k(v4_1.toString(), v4_2);
                Object[] v2_4 = kotlin.collections.o.o(new String[] {"我要关播", "我要关闭"}));
                String v3_1 = 5;
                while ((v3_1 > null) && (com.yunke.rpa.business.scripts.kuaishou.d.d)) {
                    int v5_1 = com.yunke.rpa.util.By.a;
                    int v6_1 = v5_1.b();
                    com.yunke.rpa.model.UiObject v7_2 = new StringBuilder();
                    v7_2.append("结束直播 返回键 click=");
                    v7_2.append(v6_1);
                    v7_2.append("  ");
                    com.yunke.rpa.model.UiObject v7_3 = new Object[0];
                    timber.log.Timber.a.a(v7_2.toString(), v7_3);
                    v5_1.v(2000);
                    boolean v4_5 = v2_4.size();
                    int v6_0 = 0;
                    com.yunke.rpa.model.UiObject v7_0 = 0;
                    while (v6_0 < v4_5) {
                        com.yunke.rpa.model.UiObject v7_4 = com.yunke.rpa.util.By.a;
                        com.yunke.rpa.model.UiObject v8_3 = com.yunke.rpa.util.By.k(v7_4, ((String) v2_4.get(v6_0)), 0, 2, 0);
                        if (v8_3 != null) {
                            if (v8_3.clickable()) {
                                v8_3.click();
                                timber.log.Timber$a v10_6 = timber.log.Timber.a;
                                String v12_5 = v2_4.get(v6_0);
                                Object[] v2_7 = new StringBuilder();
                                v2_7.append("点击【");
                                v2_7.append(v12_5);
                                v2_7.append("】");
                                Object[] v2_8 = new Object[0];
                                v10_6.a(v2_7.toString(), v2_8);
                                v7_4.v(3000);
                                com.yunke.rpa.business.scripts.kuaishou.d.d = 0;
                                com.yunke.rpa.business.d.h();
                                com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                                Object[] v2_1 = new Object[0];
                                v10_6.k("stopLive", v2_1);
                                if (p11 == null) {
                                    return;
                                } else {
                                    p11.invoke();
                                    return;
                                }
                            } else {
                            }
                        }
                        v3_1--;
                        v6_0++;
                        v7_0 = v8_3;
                    }
                    if ((v7_0 == null) || (!v7_0.clickable())) {
                        v3_1--;
                        if (p10 != null) {
                            p10.invoke();
                        }
                    }
                }
                com.yunke.rpa.business.scripts.kuaishou.d.d = 0;
                com.yunke.rpa.business.d.h();
                com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                Object[] v11_2 = new Object[0];
                timber.log.Timber.a.r("关播失败", v11_2);
                p12.invoke("com.smile.gifmaker", "关播失败");
                return;
            }
        }
        return;
    }

    public static void d(String p16, com.yunke.rpa.model.UiObject p17)
    {
        ((com.yunke.rpa.windows.a1) com.yunke.rpa.windows.a1.a.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("准备添加标题");
        com.yunke.rpa.model.UiObject v0_7 = com.yunke.rpa.util.By.a;
        v0_7.v(2000);
        com.yunke.rpa.model.UiObject v2_2 = v0_7.c("TextView").G("字主题").h(1).s(500);
        if ((v2_2 == null) && (p17 != null)) {
            String v12_0;
            int v10_4 = com.yunke.rpa.util.BySelector.t(v0_7.c("ImageView").h(1).e(p17.bounds()), 0, 1, 0);
            timber.log.Timber$a v11_1 = timber.log.Timber.a;
            if (v10_4 == 0) {
                v12_0 = 0;
            } else {
                v12_0 = 1;
            }
            int v13_0;
            if (v10_4 == 0) {
                v13_0 = 0;
            } else {
                v13_0 = v10_4.bounds();
            }
            int v14_1 = new StringBuilder();
            v14_1.append("coverImgNode ");
            v14_1.append(v12_0);
            v14_1.append(" bounds=");
            v14_1.append(v13_0);
            int v14_2 = new Object[0];
            v11_1.k(v14_1.toString(), v14_2);
            if (v10_4 != 0) {
                int v10_7;
                com.yunke.rpa.model.UiObject v2_10 = new android.graphics.Rect(v10_4.bounds().right, v10_4.bounds().top, ((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue(), v10_4.bounds().bottom);
                com.yunke.rpa.model.UiObject v1_12 = v0_7.c("TextView").d(v2_10).s(2500);
                if (v1_12 == null) {
                    v10_7 = 0;
                } else {
                    v10_7 = 1;
                }
                int v13_5;
                if (v1_12 == null) {
                    v13_5 = 0;
                } else {
                    v13_5 = v1_12.text();
                }
                int v14_5;
                if (v1_12 == null) {
                    v14_5 = 0;
                } else {
                    v14_5 = v1_12.bounds();
                }
                StringBuilder v15_6 = new StringBuilder();
                v15_6.append("rec");
                v15_6.append(v2_10);
                v15_6.append(" titleNode ");
                v15_6.append(v10_7);
                v15_6.append(" text=");
                v15_6.append(v13_5);
                v15_6.append(" bounds=");
                v15_6.append(v14_5);
                Object[] v3_0 = new Object[0];
                v11_1.k(v15_6.toString(), v3_0);
                v2_2 = v1_12;
            }
        }
        com.yunke.rpa.model.UiObject v1_1;
        if (v2_2 == null) {
            v1_1 = 0;
        } else {
            v2_2.clicks();
            v1_1 = kotlin.l.a;
        }
        if (v1_1 != null) {
            v0_7.v(1000);
            com.yunke.rpa.model.UiObject v1_5 = v0_7.c("android.widget.EditText").s(1500);
            if (v1_5 != null) {
                v1_5.clicks();
                v0_7.v(500);
                v1_5.setText(String.valueOf(p16));
                v0_7.v(500);
                com.yunke.rpa.model.UiObject v0_2 = com.yunke.rpa.util.BySelector.t(v0_7.x("完成"), 0, 1, 0);
                if (v0_2 != null) {
                    v0_2.clicks();
                }
            }
            return;
        } else {
            com.yunke.rpa.model.UiObject v1_8 = new Object[0];
            timber.log.Timber.a.r("未找到 输入框", v1_8);
            return;
        }
    }

    public static boolean e(long p19, String p21, boolean p22, String p23, boolean p24, j4.l p25, j4.a p26, com.yunke.rpa.business.scripts.kuaishou.c p27)
    {
        com.yunke.rpa.business.scripts.c.c("com.smile.gifmaker");
        timber.log.Timber$a v0_4 = com.yunke.rpa.util.By.a;
        String v3_44 = v0_4.A("跳过").s(3500);
        if (v3_44 != null) {
            v3_44.click();
        }
        p27.start();
        String v3_0 = com.yunke.rpa.windows.a1.a;
        ((com.yunke.rpa.windows.a1) v3_0.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("准备进入开播页");
        String v4_3 = timber.log.Timber.a;
        int v5_0 = 0;
        Object[] v6_8 = new Object[0];
        v4_3.a("查找 拍摄，按钮", v6_8);
        Object[] v6_12 = v0_4.o("com.smile.gifmaker:id/shoot_container").s(15000);
        if (v6_12 == null) {
            timber.log.Timber$a v0_5 = new Object[0];
            v4_3.r("未找到 拍摄，按钮", v0_5);
            if (p25 != null) {
                p25.invoke("未找到 拍摄，按钮");
            }
            return 0;
        } else {
            Object[] v6_16;
            String v7_2 = new Object[0];
            v4_3.a("点击 拍摄，按钮", v7_2);
            v6_12.click();
            v0_4.v(1500);
            String v8_14 = v0_4.x("直播").s(10000);
            if (v8_14 == null) {
                v6_16 = 0;
            } else {
                kotlin.l v13_3 = v8_14.text();
                String v9_14 = v8_14.bounds();
                String v10_6 = new StringBuilder();
                v10_6.append("点击 直播 text=");
                v10_6.append(v13_3);
                v10_6.append(" bounds=");
                v10_6.append(v9_14);
                String v7_3 = new Object[0];
                v4_3.a(v10_6.toString(), v7_3);
                v0_4.v(2500);
                v0_4.d(v8_14.unwrap());
                v0_4.v(2000);
                v6_16 = kotlin.l.a;
            }
            if (v6_16 != null) {
                Object[] v6_1;
                v0_4.v(1500);
                ((com.yunke.rpa.windows.a1) v3_0.getValue()).getClass();
                com.yunke.rpa.windows.a1.a("准备进入视频页");
                Object[] v6_28 = v0_4.x("视频").s(10000);
                if (v6_28 == null) {
                    v6_1 = 0;
                } else {
                    String v8_0;
                    String v8_15 = v6_28.parent();
                    if (v8_15 == null) {
                        v8_0 = 0;
                    } else {
                        v8_0 = Boolean.valueOf(v8_15.click());
                    }
                    String v9_0 = v6_28.text();
                    String v10_1 = new StringBuilder();
                    v10_1.append("点击 视频 ");
                    v10_1.append(v9_0);
                    v10_1.append(" click=");
                    v10_1.append(v8_0);
                    v10_1.append("  ");
                    String v10_2 = new Object[0];
                    v4_3.a(v10_1.toString(), v10_2);
                    if (v8_0 != null) {
                        v0_4.d(v6_28.unwrap());
                    }
                    v6_1 = kotlin.l.a;
                }
                if (v6_1 != null) {
                    p27.a = 1;
                    if (!p27.isInterrupted()) {
                        p27.interrupt();
                    }
                    if (com.yunke.api.live.CameraStateManager.a.f()) {
                        String v8_5 = com.yunke.rpa.business.scripts.douyin.i.a(v0_4, "android.widget.TextView", "翻转", 2500);
                        if (v8_5 != null) {
                            String v9_5 = new Object[0];
                            v4_3.a("点击 翻转", v9_5);
                            v8_5.clicks();
                            v0_4.v(1500);
                        }
                    }
                    String v8_7;
                    if (!p22) {
                        v8_7 = 0;
                    } else {
                        v8_7 = com.yunke.rpa.business.scripts.kuaishou.d.a();
                    }
                    if (p23.length() > 0) {
                        com.yunke.rpa.business.scripts.kuaishou.d.d(p23, v8_7);
                    }
                    String v8_9 = com.yunke.rpa.business.scripts.douyin.i.a(v0_4, "android.widget.Button", "完成", 500);
                    if (v8_9 != null) {
                        v8_9.click();
                    }
                    timber.log.Timber$a v18;
                    int v16_0;
                    if (!p24) {
                        v18 = "com.smile.gifmaker";
                        v16_0 = 1;
                    } else {
                        String v3_7;
                        ((com.yunke.rpa.windows.a1) v3_0.getValue()).getClass();
                        com.yunke.rpa.windows.a1.a("准备开启直播卖货");
                        v0_4.v(3000);
                        v16_0 = 1;
                        String v3_6 = v0_4.c("TextView").I(kotlin.collections.o.m(new String[] {"赚钱", "卖货", "团购"}))).s(2000);
                        if (v3_6 == null) {
                            v3_7 = 0;
                        } else {
                            Object[] v6_6 = new Object[0];
                            v4_3.a("点击 【赚钱】", v6_6);
                            String v3_8 = v3_6.parent();
                            if (v3_8 != null) {
                                v3_8.click();
                            }
                            v0_4.v(1000);
                            v3_7 = kotlin.l.a;
                        }
                        if (v3_7 != null) {
                            if (com.yunke.rpa.business.scripts.douyin.i.a(v0_4, "TextView", "直播卖货", 2000) == null) {
                                v18 = "com.smile.gifmaker";
                                if (com.yunke.rpa.business.scripts.douyin.i.a(v0_4, "TextView", "直播团购", 2000) == null) {
                                    v0_4.b();
                                    timber.log.Timber$a v0_0 = new Object[0];
                                    v4_3.r("未找到 直播卖货/直播团购", v0_0);
                                } else {
                                    String v3_12 = com.yunke.rpa.business.scripts.douyin.i.a(v0_4, "TextView", "进入团购列表", 2000);
                                    if (v3_12 == null) {
                                        String v3_13 = new Object[0];
                                        v4_3.r("未找到 进入团购列表", v3_13);
                                        Object[] v2_3 = com.yunke.rpa.business.scripts.douyin.i.a(v0_4, "TextView", "直播团购", 2000);
                                        if (v2_3 != null) {
                                            Object[] v2_4 = v2_3.parent();
                                            if (v2_4 != null) {
                                                if (v2_4.childCount() <= 3) {
                                                    v0_4.b();
                                                    Object[] v2_5 = new Object[0];
                                                    v4_3.r("未找到 直播团购", v2_5);
                                                    kotlin.l v13_4;
                                                    ((com.yunke.rpa.windows.a1) com.yunke.rpa.windows.a1.a.getValue()).getClass();
                                                    com.yunke.rpa.windows.a1.a("准备开始直播");
                                                    Thread.sleep(2000);
                                                    timber.log.Timber$a v0_25 = com.yunke.rpa.util.By.a;
                                                    Object[] v2_77 = com.yunke.rpa.business.scripts.douyin.i.a(v0_25, "TextView", "开始视频直播", 2000);
                                                    if (v2_77 == null) {
                                                        v13_4 = 0;
                                                    } else {
                                                        kotlin.l v13_5;
                                                        String v3_36 = v2_77.parent();
                                                        if (v3_36 == null) {
                                                            v13_5 = 0;
                                                        } else {
                                                            v13_5 = Boolean.valueOf(v3_36.click());
                                                        }
                                                        String v4_13 = new StringBuilder();
                                                        v4_13.append("点击 开始视频直播 click=");
                                                        v4_13.append(v13_5);
                                                        v4_13.append("  ");
                                                        Object[] v6_17 = new Object[0];
                                                        timber.log.Timber.a.a(v4_13.toString(), v6_17);
                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v13_5, Boolean.TRUE)) {
                                                            v0_25.d(v2_77.unwrap());
                                                        }
                                                        v0_25.v(5000);
                                                        com.yunke.rpa.business.scripts.kuaishou.d.d = v16_0;
                                                        com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(v16_0);
                                                        p26.invoke();
                                                        v13_4 = kotlin.l.a;
                                                    }
                                                    if (v13_4 != null) {
                                                        com.yunke.rpa.business.scripts.kuaishou.d.a = new com.yunke.rpa.business.scripts.kuaishou.b(p19, p21);
                                                        timber.log.Timber$a v0_30 = com.yunke.rpa.business.scripts.kuaishou.d.a;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_30);
                                                        Object[] v2_81 = v18;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_81, "packageName");
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_30, "delegate");
                                                        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v0_30;
                                                        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = v2_81;
                                                        return 1;
                                                    } else {
                                                        Object[] v2_82 = new Object[0];
                                                        timber.log.Timber.a.r("未找到 开始视频直播", v2_82);
                                                        if (p25 != null) {
                                                            p25.invoke("未找到 【开始视频直播】");
                                                        }
                                                        return 0;
                                                    }
                                                } else {
                                                    Object[] v11_1 = new Object[0];
                                                    v4_3.a("点击 【直播团购】", v11_1);
                                                    v0_4.d(v2_4.getChild(3).unwrap());
                                                    v0_4.v(2000);
                                                }
                                            }
                                        }
                                    } else {
                                        v3_12.clicks();
                                        Object[] v2_9 = new Object[0];
                                        v4_3.a("点击 【进入团购列表】", v2_9);
                                        v0_4.v(3000);
                                    }
                                    int v5_7;
                                    timber.log.Timber$a v0_3 = com.yunke.rpa.util.By.a;
                                    if (v0_3.x("添加团购").s(2000) == null) {
                                        v5_7 = 0;
                                    } else {
                                        Object[] v2_17;
                                        if (v0_3.x("已选0").s(2000) == null) {
                                            v2_17 = 0;
                                        } else {
                                            v2_17 = 1;
                                        }
                                        Object[] v2_18;
                                        String v3_18 = v0_3.x("全选").s(2000);
                                        if (v3_18 == null) {
                                            v5_7 = 0;
                                            v2_18 = 0;
                                        } else {
                                            if (v2_17 != null) {
                                                v5_7 = 0;
                                                String v3_19 = new Object[0];
                                                timber.log.Timber.a.a("已选商品，跳过全选", v3_19);
                                            } else {
                                                v3_18.clicks();
                                                v5_7 = 0;
                                                String v3_20 = new Object[0];
                                                timber.log.Timber.a.a("点击 【全选】", v3_20);
                                                v0_3.v(1000);
                                            }
                                            v2_18 = kotlin.l.a;
                                        }
                                        if (v2_18 != null) {
                                            Object[] v2_25;
                                            Object[] v2_24 = v0_3.x("添加至货架").s(2000);
                                            if (v2_24 == null) {
                                                v2_25 = 0;
                                            } else {
                                                v2_24.clicks();
                                                String v3_21 = new Object[v5_7];
                                                timber.log.Timber.a.a("点击 【添加至货架】", v3_21);
                                                v0_3.v(2000);
                                                v2_25 = kotlin.l.a;
                                            }
                                            if (v2_25 == null) {
                                                v0_3.b();
                                                Object[] v2_42 = new Object[v5_7];
                                                timber.log.Timber.a.r("未找到 添加至货架", v2_42);
                                            }
                                        } else {
                                            v0_3.b();
                                            Object[] v2_43 = new Object[v5_7];
                                            timber.log.Timber.a.r("未找到 全选", v2_43);
                                        }
                                    }
                                    Object[] v2_29;
                                    Object[] v2_28 = v0_3.x("全选").s(2000);
                                    if (v2_28 == null) {
                                        v2_29 = 0;
                                    } else {
                                        v2_28.clicks();
                                        String v3_22 = new Object[v5_7];
                                        timber.log.Timber.a.a("点击 【全选】", v3_22);
                                        v0_3.v(1000);
                                        v2_29 = kotlin.l.a;
                                    }
                                    if (v2_29 != null) {
                                        Object[] v2_35 = v0_3.x("去开播").s(2000);
                                        if (v2_35 == null) {
                                            if (v0_3.x("本场直播").s(2000) != null) {
                                                v0_3.b();
                                                v0_3.v(2000);
                                            }
                                            v0_3.b();
                                            v0_3.v(2000);
                                        } else {
                                            v2_35.clicks();
                                            String v3_23 = new Object[v5_7];
                                            timber.log.Timber.a.a("点击 【去开播】", v3_23);
                                            v0_3.v(2000);
                                            v0_3.b();
                                            v0_3.v(1500);
                                        }
                                    } else {
                                        v0_3.b();
                                        Object[] v2_41 = new Object[v5_7];
                                        timber.log.Timber.a.r("未找到 全选", v2_41);
                                    }
                                }
                            } else {
                                long v14_6;
                                com.yunke.rpa.model.UiObject v17 = com.yunke.rpa.business.scripts.douyin.i.a(v0_4, "TextView", "进入商品列表", 2000);
                                if (v17 == null) {
                                    v14_6 = 0;
                                } else {
                                    v17.clicks();
                                    long v14_7 = new Object[0];
                                    v4_3.a("点击 【进入商品列表】", v14_7);
                                    v0_4.v(3000);
                                    v14_6 = kotlin.l.a;
                                }
                                if (v14_6 != 0) {
                                    v18 = "com.smile.gifmaker";
                                } else {
                                    timber.log.Timber$a v0_9;
                                    String v3_25 = com.yunke.rpa.business.scripts.douyin.i.a(v0_4, "TextView", "直播卖货", 2000);
                                    if (v3_25 == null) {
                                        v18 = "com.smile.gifmaker";
                                        v0_9 = 0;
                                    } else {
                                        String v3_26 = v3_25.parent();
                                        if (v3_26 == null) {
                                            v18 = "com.smile.gifmaker";
                                            v0_9 = kotlin.l.a;
                                        } else {
                                            if (v3_26.childCount() <= 3) {
                                                v18 = "com.smile.gifmaker";
                                                v0_4.b();
                                                timber.log.Timber$a v0_11 = new Object[0];
                                                v4_3.r("未找到 直播卖货", v0_11);
                                            } else {
                                                v18 = "com.smile.gifmaker";
                                                Object[] v2_48;
                                                Object[] v2_44 = new Object[0];
                                                v4_3.a("点击 【直播卖货】", v2_44);
                                                v0_4.d(v3_26.getChild(3).unwrap());
                                                v0_4.v(2000);
                                                int v5_14 = v0_4.c("TextView").F("进入商品列表").s(2000);
                                                if (v5_14 == 0) {
                                                    v2_48 = 0;
                                                } else {
                                                    v5_14.clicks();
                                                    Object[] v2_49 = new Object[0];
                                                    v4_3.a("点击 【进入商品列表】", v2_49);
                                                    v0_4.v(3000);
                                                    v2_48 = kotlin.l.a;
                                                }
                                                if (v2_48 != null) {
                                                } else {
                                                    v0_4.b();
                                                    Object[] v2_51 = new Object[0];
                                                    v4_3.r("未找到 进入商品列表", v2_51);
                                                }
                                            }
                                        }
                                    }
                                    if (v0_9 != null) {
                                        v5_0 = 0;
                                    } else {
                                        com.yunke.rpa.util.By.a.b();
                                        Object[] v2_75 = new Object[0];
                                        timber.log.Timber.a.r("未找到 直播卖货", v2_75);
                                    }
                                }
                                Object[] v2_55;
                                timber.log.Timber$a v0_13 = com.yunke.rpa.util.By.a;
                                Object[] v2_54 = com.yunke.rpa.business.scripts.douyin.i.a(v0_13, "TextView", "立即添加", 2000);
                                if (v2_54 == null) {
                                    v2_55 = 0;
                                } else {
                                    v2_54.clicks();
                                    String v3_28 = new Object[v5_0];
                                    timber.log.Timber.a.a("点击 【立即添加】", v3_28);
                                    v0_13.v(2000);
                                    v2_55 = kotlin.l.a;
                                }
                                if (v2_55 != null) {
                                    Object[] v2_58;
                                    Object[] v2_57 = com.yunke.rpa.business.scripts.douyin.i.a(v0_13, "TextView", "全选", 2000);
                                    if (v2_57 == null) {
                                        v2_58 = 0;
                                    } else {
                                        v2_57.clicks();
                                        String v3_29 = new Object[v5_0];
                                        timber.log.Timber.a.a("点击 【全选】", v3_29);
                                        v0_13.v(1000);
                                        v2_58 = kotlin.l.a;
                                    }
                                    if (v2_58 != null) {
                                        Object[] v2_63;
                                        Object[] v2_62 = com.yunke.rpa.business.scripts.douyin.i.a(v0_13, "TextView", "确认添加", 2000);
                                        if (v2_62 == null) {
                                            v2_63 = 0;
                                        } else {
                                            v2_62.clicks();
                                            String v3_30 = new Object[v5_0];
                                            timber.log.Timber.a.a("点击 【确认添加】", v3_30);
                                            v0_13.v(2000);
                                            v2_63 = kotlin.l.a;
                                        }
                                        if (v2_63 != null) {
                                            String v4_9 = com.yunke.rpa.business.scripts.douyin.i.a(v0_13, "TextView", "完成", 1000);
                                            if (v4_9 != null) {
                                                v4_9.clicks();
                                                Object[] v6_15 = new Object[v5_0];
                                                timber.log.Timber.a.a("点击 【完成】", v6_15);
                                                v0_13.v(1000);
                                            }
                                            Object[] v2_68;
                                            Object[] v2_67 = com.yunke.rpa.business.scripts.douyin.i.a(v0_13, "TextView", "前往正式开播", 2000);
                                            if (v2_67 == null) {
                                                v2_68 = 0;
                                            } else {
                                                v2_67.clicks();
                                                String v3_31 = new Object[v5_0];
                                                timber.log.Timber.a.a("点击 【前往正式开播】", v3_31);
                                                v0_13.v(1500);
                                                v2_68 = kotlin.l.a;
                                            }
                                            if (v2_68 == null) {
                                                v0_13.b();
                                                Object[] v2_71 = new Object[v5_0];
                                                timber.log.Timber.a.r("未找到 前往正式开播", v2_71);
                                            }
                                        } else {
                                            v0_13.b();
                                            Object[] v2_72 = new Object[v5_0];
                                            timber.log.Timber.a.r("未找到 确认添加", v2_72);
                                        }
                                    } else {
                                        v0_13.b();
                                        Object[] v2_73 = new Object[v5_0];
                                        timber.log.Timber.a.r("未找到 全选", v2_73);
                                    }
                                } else {
                                    v0_13.b();
                                    Object[] v2_74 = new Object[v5_0];
                                    timber.log.Timber.a.r("未找到 立即添加", v2_74);
                                }
                            }
                        } else {
                            timber.log.Timber$a v0_20 = new Object[0];
                            v4_3.r("未找到 赚钱", v0_20);
                            v18 = "com.smile.gifmaker";
                        }
                    }
                } else {
                    timber.log.Timber$a v0_33 = new Object[0];
                    v4_3.r("未找到 视频", v0_33);
                    if (p25 != null) {
                        p25.invoke("未找到 【视频】");
                    }
                    return 0;
                }
            } else {
                timber.log.Timber$a v0_35 = new Object[0];
                v4_3.r("未找到 直播", v0_35);
                if (p25 != null) {
                    p25.invoke("未找到 【直播】");
                }
                return 0;
            }
        }
    }

    public static boolean f(String p17, String p18)
    {
        String v0_0 = p17;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "content");
        if ((!com.yunke.rpa.business.scripts.kuaishou.d.e) && (com.yunke.rpa.business.scripts.kuaishou.d.d)) {
            int v2_5;
            com.yunke.rpa.business.scripts.kuaishou.d.g();
            int v2_0 = com.yunke.rpa.util.By.a;
            com.yunke.rpa.model.UiObject v5_6 = v2_0.c("android.widget.TextView").y("com.smile.gifmaker:id/live_bottom_bar_item_title_text_view").F("更多").s(2000);
            StringBuilder v6_5 = 0;
            if (v5_6 == null) {
                v2_5 = 0;
            } else {
                com.yunke.rpa.model.UiObject v5_7 = v5_6.parent();
                if (v5_7 != null) {
                    v5_7.click();
                }
                int v7_0 = new Object[0];
                timber.log.Timber.a.a("点击 【更多】", v7_0);
                v2_0.v(1500);
                v2_5 = kotlin.l.a;
            }
            if (v2_5 != 0) {
                int v2_2 = 3;
                com.yunke.rpa.model.UiObject v5_9 = 0;
                while (v2_2 > 0) {
                    com.yunke.rpa.model.UiObject v5_13;
                    String v10_2 = com.yunke.rpa.util.By.a;
                    if (v10_2.c("androidx.recyclerview.widget.RecyclerView").s(1000) == null) {
                        v5_13 = 0;
                    } else {
                        com.yunke.rpa.model.UiObject v5_14 = com.yunke.rpa.business.scripts.c.c;
                        String v12_2 = com.yunke.rpa.business.scripts.c.b;
                        v10_2.u((((Number) v5_14.getValue()).intValue() / 2), (((Number) v12_2.getValue()).intValue() + -180), (((Number) v5_14.getValue()).intValue() / 2), (((Number) v12_2.getValue()).intValue() + -550), 200);
                        v10_2.v(1000);
                        v5_13 = kotlin.l.a;
                    }
                    if (v5_13 != null) {
                        v5_9 = v10_2.c("android.widget.TextView").L(1).F("发评论").s(1000);
                        if (v5_9 != null) {
                            break;
                        }
                        v2_2--;
                    } else {
                        String v1_6 = new Object[0];
                        timber.log.Timber.a.a("未找到【RecyclerView】", v1_6);
                        com.yunke.rpa.business.scripts.kuaishou.d.g();
                        return 0;
                    }
                }
                if (v5_9 != null) {
                    v5_9.clicks();
                    int v2_8 = timber.log.Timber.a;
                    com.yunke.rpa.util.By v4_2 = new Object[0];
                    v2_8.a("点击【发评论】", v4_2);
                    com.yunke.rpa.util.By v4_0 = com.yunke.rpa.util.By.a;
                    v4_0.v(150);
                    com.yunke.rpa.model.UiObject v5_2 = v4_0.c("EditText").s(500);
                    if (v5_2 != null) {
                        v5_2.click();
                        v4_0.v(100);
                        if ((p18 != null) && ((p18.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(p18, "null")))) {
                            StringBuilder v6_4 = new StringBuilder();
                            v6_4.append("@");
                            v6_4.append(p18);
                            v6_4.append(" ");
                            v6_4.append(p17);
                            v0_0 = v6_4.toString();
                        }
                        v5_2.setText(v0_0);
                        v4_0.v(1000);
                        v6_5 = kotlin.l.a;
                    }
                    if (v6_5 != null) {
                        String v0_2 = com.yunke.rpa.business.scripts.douyin.i.a(v4_0, "Button", "发送", 500);
                        if (v0_2 == null) {
                            String v0_3 = new Object[0];
                            v2_8.r("未找到 【发送】", v0_3);
                            com.yunke.rpa.business.scripts.kuaishou.d.g();
                        } else {
                            v0_2.click();
                            return 1;
                        }
                    } else {
                        String v0_4 = new Object[0];
                        v2_8.r("未找到 【输入框】", v0_4);
                        com.yunke.rpa.business.scripts.kuaishou.d.g();
                        return 0;
                    }
                } else {
                    String v1_5 = new Object[0];
                    timber.log.Timber.a.a("未找到【发评论】", v1_5);
                    com.yunke.rpa.business.scripts.kuaishou.d.g();
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return 0;
    }

    public static void g()
    {
        com.yunke.rpa.util.By v0_0 = com.yunke.rpa.business.scripts.kuaishou.d.a;
        if (v0_0 != null) {
            com.yunke.rpa.util.By v0_2 = v0_0.c;
            if ((v0_2 != null) && (kotlin.text.t.F(v0_2, "com.kuaishou.live.basic.dialog.LiveDialogContainerFragment", 0, 2, 0) == 1)) {
                com.yunke.rpa.util.By v0_1 = com.yunke.rpa.util.By.a;
                v0_1.b();
                v0_1.v(1000);
            }
        }
        return;
    }
}
