package com.yunke.rpa.business.scripts.pinduoduo;
public final class d {
    public static boolean a;
    public static boolean b;
    public static boolean c;
    public static String d;
    public static String e;

    static d()
    {
        return;
    }

    public d()
    {
        return;
    }

    public static final com.yunke.rpa.model.UiObject a(String p5)
    {
        try {
            int v1_0 = com.yunke.rpa.util.By.a;
            int v2_0 = v1_0.x(p5).s(100);
        } catch (Exception) {
            return 0;
        }
        if (v2_0 == 0) {
            v2_0 = v1_0.f(p5).s(100);
            if (v2_0 == 0) {
                com.yunke.rpa.model.UiObject v5_2 = v1_0.c("ImageView").i(p5).s(100);
                if ((v5_2 == null) || ((v5_2.bounds().left <= 100) || (v5_2.bounds().top <= 100))) {
                    return 0;
                } else {
                    return v5_2;
                }
            }
        }
        return v2_0;
    }

    public static void b(long p19, String p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "liveTaskId");
        if (!com.yunke.rpa.business.scripts.pinduoduo.d.c) {
            int v8_2;
            com.yunke.rpa.model.UiObject v0_11 = timber.log.Timber.a;
            java.util.List v2_3 = new Object[0];
            v0_11.a("触发直播结束页面", v2_3);
            Thread.sleep(2000);
            int v5_0 = com.yunke.rpa.util.By.a;
            int v6_1 = com.yunke.rpa.business.scripts.douyin.i.a(v5_0, "TextView", "直播已结束", 20000);
            if (v6_1 == 0) {
                v8_2 = 0;
            } else {
                v8_2 = v6_1.bounds();
            }
            int v9_3;
            if (v6_1 == 0) {
                v9_3 = 0;
            } else {
                v9_3 = v6_1.getText();
            }
            CharSequence v10_5 = new StringBuilder();
            v10_5.append("ylNode=");
            v10_5.append(v8_2);
            v10_5.append("--");
            v10_5.append(v9_3);
            int v9_4 = new Object[0];
            v0_11.a(v10_5.toString(), v9_4);
            if (v6_1 != 0) {
                int v6_3;
                com.yunke.rpa.business.scripts.pinduoduo.d.c = 1;
                com.yunke.rpa.business.scripts.pinduoduo.d.a = 0;
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
                com.yunke.live.YKLiveService.Companion.getInstance().stopCurrentLive();
                com.yunke.rpa.model.UiObject v0_13 = v5_0.A("直播时长").s(1000);
                if (v0_13 == null) {
                    v6_3 = 0;
                } else {
                    int v8_6 = v0_13.text();
                    if ((v8_6 == 0) || (v8_6.length() <= 0)) {
                    } else {
                        v6_3 = kotlin.text.t.B(v8_6, "直播时长 ", "", 0, 4, 0);
                    }
                }
                java.util.List v2_4 = v5_0.x("成交金额(元)").s(2000);
                if (v2_4 != null) {
                    java.util.List v2_5 = v2_4.parent();
                    if (v2_5 != null) {
                        java.util.List v2_6 = v2_5.find(v5_0.a("DFS").g("android.widget.TextView"));
                        if ((v2_6 != null) && (!v2_6.isEmpty())) {
                            int v3_6 = v2_6.size();
                            int v5_5 = v2_6.size();
                            int v8_0 = 0;
                            int v9_0 = 0;
                            while (v8_0 < v5_5) {
                                CharSequence v10_2 = ((com.yunke.rpa.model.UiObject) v2_6.get(v8_0)).getText();
                                if ((v10_2 != null) && (!android.text.TextUtils.isEmpty(v10_2))) {
                                    if (!kotlin.text.StringsKt__StringsKt.K(v10_2, "成交金额(元)", 0, 2, 0)) {
                                        if ((!kotlin.text.StringsKt__StringsKt.K(v10_2, "累计观看(人)", 0, 2, 0)) && ((!kotlin.text.StringsKt__StringsKt.K(v10_2, "累计观看(人次)", 0, 2, 0)) && ((!kotlin.text.StringsKt__StringsKt.K(v10_2, "新增粉丝(人)", 0, 2, 0)) && ((!kotlin.text.StringsKt__StringsKt.K(v10_2, "老粉进房占比", 0, 2, 0)) && ((!kotlin.text.StringsKt__StringsKt.K(v10_2, "老粉成交占比", 0, 2, 0)) && (!kotlin.text.StringsKt__StringsKt.K(v10_2, "扶持流量(人次)", 0, 2, 0))))))) {
                                            kotlin.text.StringsKt__StringsKt.K(v10_2, "扶持成交额(元)", 0, 2, 0);
                                        }
                                    } else {
                                        v9_0 = (v8_0 + 1);
                                    }
                                }
                                v8_0++;
                            }
                            if ((!v2_6.isEmpty()) && ((v3_6 <= v9_0) && (v2_6.size() == v9_0))) {
                                ((com.yunke.rpa.model.UiObject) v2_6.get(v3_6)).text();
                            }
                        }
                    }
                }
                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.scripts.pinduoduo.PddScript$captureLiveData$1$3(new com.yunke.rpa.model.db.EndLiveEntity(p19, p21, 0, v6_3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16372, 0), 0), 3, 0);
            }
        }
        return;
    }

    public static void c(j4.a p8)
    {
        Object[] v1_0 = com.yunke.rpa.business.scripts.pinduoduo.d.a;
        if (v1_0 != null) {
            com.yunke.rpa.business.d.a();
            v1_0 = 0;
            String v3_10 = com.yunke.rpa.util.d.c(com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.b);
            Object[] v4_0 = new StringBuilder();
            v4_0.append("stopLive------- AccessibilityService state=");
            v4_0.append(v3_10);
            Object[] v4_1 = new Object[0];
            timber.log.Timber.a.k(v4_0.toString(), v4_1);
            com.yunke.rpa.YKRpaService v2_0 = 10;
            while ((v2_0 > null) && (com.yunke.rpa.business.scripts.pinduoduo.d.a)) {
                String v3_2 = com.yunke.rpa.util.By.a;
                v3_2.e(1116471296, 1130758144);
                v3_2.v(2000);
                String v3_5 = com.yunke.rpa.util.BySelector.t(v3_2.x("确认关闭").h(1), 0, 1, 0);
                if (v3_5 != null) {
                    String v3_6 = v3_5.click();
                    StringBuilder v5_4 = new StringBuilder();
                    v5_4.append("结束直播 点击关闭 closeNode=");
                    v5_4.append(1);
                    v5_4.append(" click=");
                    v5_4.append(v3_6);
                    v5_4.append("  ");
                    Object[] v4_7 = new Object[0];
                    timber.log.Timber.a.a(v5_4.toString(), v4_7);
                    com.yunke.rpa.business.scripts.pinduoduo.d.a = 0;
                    com.yunke.rpa.business.d.h();
                    com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                    if (p8 != null) {
                        p8.invoke();
                        return;
                    }
                } else {
                    v2_0--;
                }
            }
            com.yunke.rpa.business.d.h();
            com.yunke.rpa.YKRpaService v2_1 = new Object[0];
            timber.log.Timber.a.r("关播失败", v2_1);
            return;
        }
        return;
    }

    public static boolean d()
    {
        if (com.yunke.rpa.business.scripts.pinduoduo.d.b) {
            android.view.accessibility.AccessibilityNodeInfo v2_9;
            timber.log.Timber$a v0_3 = com.yunke.rpa.util.By.a;
            android.view.accessibility.AccessibilityNodeInfo v2_20 = com.yunke.rpa.business.scripts.douyin.i.a(v0_3, "android.widget.TextView", "更换封面", 3000);
            kotlin.l v10 = 0;
            if (v2_20 == null) {
                v2_9 = 0;
            } else {
                String v13_0 = v2_20.text();
                android.graphics.Rect v14_0 = v2_20.bounds();
                StringBuilder v15_1 = new StringBuilder();
                v15_1.append("点击  text=");
                v15_1.append(v13_0);
                v15_1.append(" bounds=");
                v15_1.append(v14_0);
                android.graphics.Rect v14_1 = new Object[0];
                timber.log.Timber.a.a(v15_1.toString(), v14_1);
                v0_3.d(v2_20.unwrap());
                v0_3.v(1500);
                v2_9 = kotlin.l.a;
            }
            if (v2_9 != null) {
                android.view.accessibility.AccessibilityNodeInfo v2_14;
                android.view.accessibility.AccessibilityNodeInfo v2_12 = com.yunke.rpa.business.scripts.douyin.i.a(v0_3, "android.widget.TextView", "从手机相册里选择", 3000);
                if (v2_12 == null) {
                    v2_14 = 0;
                } else {
                    String v13_2 = v2_12.text();
                    android.graphics.Rect v14_2 = v2_12.bounds();
                    StringBuilder v15_3 = new StringBuilder();
                    v15_3.append("点击  text=");
                    v15_3.append(v13_2);
                    v15_3.append(" bounds=");
                    v15_3.append(v14_2);
                    String v7_1 = new Object[0];
                    timber.log.Timber.a.a(v15_3.toString(), v7_1);
                    v0_3.d(v2_12.unwrap());
                    v0_3.v(1500);
                    v2_14 = kotlin.l.a;
                }
                if (v2_14 != null) {
                    android.view.accessibility.AccessibilityNodeInfo v2_18 = v0_3.c("android.widget.TextView").I(kotlin.collections.o.m(new String[] {"全部允许", "允许"}))).s(1500);
                    if (v2_18 != null) {
                        v0_3.d(v2_18.unwrap());
                        v0_3.v(1000);
                    }
                    if (v0_3.x("相机胶卷").s(1000) != null) {
                        android.view.accessibility.AccessibilityNodeInfo v2_26 = v0_3.c("android.widget.GridView").s(2000);
                        if (v2_26 != null) {
                            android.view.accessibility.AccessibilityNodeInfo v2_0;
                            android.view.accessibility.AccessibilityNodeInfo v2_27 = v2_26.child(0);
                            if (v2_27 == null) {
                                v2_0 = 0;
                            } else {
                                v0_3.d(v2_27.unwrap());
                                v0_3.v(3000);
                                v2_0 = kotlin.l.a;
                            }
                            if (v2_0 != null) {
                                if (v0_3.x("封面裁剪").s(3000) != null) {
                                    android.view.accessibility.AccessibilityNodeInfo v2_5 = com.yunke.rpa.business.scripts.douyin.i.a(v0_3, "android.widget.TextView", "确认", 2000);
                                    if (v2_5 != null) {
                                        v0_3.d(v2_5.unwrap());
                                        v0_3.v(2000);
                                        v10 = kotlin.l.a;
                                    }
                                    if (v10 != null) {
                                        return 1;
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    Object[] v1_1 = new Object[0];
                    timber.log.Timber.a.r("未找到 从手机相册里选择", v1_1);
                    return 0;
                }
            } else {
                Object[] v1_2 = new Object[0];
                timber.log.Timber.a.r("未找到 更换封面", v1_2);
                return 0;
            }
        } else {
            return 1;
        }
    }

    public static boolean e(long p18, String p20, String p21, boolean p22, j4.l p23, j4.a p24, com.yunke.rpa.business.scripts.pinduoduo.c p25)
    {
        kotlin.l v16;
        String v4_1;
        kotlin.l v1_0 = com.yunke.base.YKAppContext.Companion;
        com.yunke.rpa.util.d.e(v1_0.getContext(), "com.xunmeng.pinduoduo");
        com.yunke.rpa.business.scripts.pinduoduo.d.b = p22;
        com.yunke.rpa.business.scripts.c.c("com.xunmeng.pinduoduo");
        Object[] v2_6 = com.yunke.rpa.util.By.a;
        v2_6.v(2000);
        p25.start();
        int v6_6 = v2_6.c("TextView").F("多多视频").s(6000);
        if (v6_6 == 0) {
            v16 = 2000;
            v4_1 = 0;
        } else {
            Object[] v14_8 = v6_6.text();
            StringBuilder v15_4 = v6_6.bounds();
            v16 = 2000;
            String v4_5 = new StringBuilder();
            v4_5.append("点击  text=");
            v4_5.append(v14_8);
            v4_5.append(" bounds=");
            v4_5.append(v15_4);
            String v5_2 = new Object[0];
            timber.log.Timber.a.a(v4_5.toString(), v5_2);
            v2_6.d(v6_6.unwrap());
            v2_6.v(1500);
            v4_1 = kotlin.l.a;
        }
        if (v4_1 != null) {
            String v5_10;
            String v4_8 = com.yunke.rpa.windows.a1.a;
            ((com.yunke.rpa.windows.a1) v4_8.getValue()).getClass();
            com.yunke.rpa.windows.a1.a("准备进入开播页");
            String v5_9 = v2_6.c("android.widget.ImageView").i("拍摄").s(4000);
            if (v5_9 == null) {
                v5_10 = 0;
            } else {
                String v13_31 = v5_9.text();
                Object[] v14_9 = v5_9.bounds();
                StringBuilder v15_6 = new StringBuilder();
                v15_6.append("点击  text=");
                v15_6.append(v13_31);
                v15_6.append(" bounds=");
                v15_6.append(v14_9);
                Object[] v14_10 = new Object[0];
                timber.log.Timber.a.a(v15_6.toString(), v14_10);
                v5_9.clicks();
                v2_6.v(1500);
                v5_10 = kotlin.l.a;
            }
            if (v5_10 != null) {
                int v6_1;
                ((com.yunke.rpa.windows.a1) v4_8.getValue()).getClass();
                com.yunke.rpa.windows.a1.a("进入开播页");
                int v6_0 = v2_6.c("android.widget.TextView").F("开直播").s(3000);
                if (v6_0 == 0) {
                    v6_1 = 0;
                } else {
                    String v11_0 = v6_0.text();
                    String v13_0 = v6_0.bounds();
                    Object[] v14_1 = new StringBuilder();
                    v14_1.append("点击  text=");
                    v14_1.append(v11_0);
                    v14_1.append(" bounds=");
                    v14_1.append(v13_0);
                    String v13_1 = new Object[0];
                    timber.log.Timber.a.a(v14_1.toString(), v13_1);
                    v6_0.clicks();
                    v2_6.v(1500);
                    v6_1 = kotlin.l.a;
                }
                if (v6_1 != 0) {
                    p25.a = 1;
                    if (!p25.isInterrupted()) {
                        p25.interrupt();
                    }
                    if (p21.length() > 0) {
                        String v13_4;
                        ((com.yunke.rpa.windows.a1) v4_8.getValue()).getClass();
                        com.yunke.rpa.windows.a1.a("准备添加标题");
                        String v11_9 = v2_6.c("android.widget.EditText").s(3000);
                        if (v11_9 == null) {
                            v13_4 = 0;
                        } else {
                            v11_9.click();
                            v2_6.v(1000);
                            v11_9.setText(p21);
                            com.yunke.rpa.util.By.w(v2_6, 0, 1, 0);
                            v2_6.b();
                            v2_6.v(1500);
                            v13_4 = kotlin.l.a;
                        }
                        if (v13_4 == null) {
                            Object[] v2_2 = new Object[0];
                            timber.log.Timber.a.r("未找到 标题", v2_2);
                            if (p23 != null) {
                                p23.invoke("未找到 标题");
                            }
                            return 0;
                        }
                    }
                    if (p22) {
                        ((com.yunke.rpa.windows.a1) v4_8.getValue()).getClass();
                        com.yunke.rpa.windows.a1.a("准备添加封面");
                        if (!com.yunke.rpa.business.scripts.pinduoduo.d.d()) {
                            if (p23 != null) {
                                p23.invoke("设置封面失败");
                            }
                            return 0;
                        }
                    }
                    if (com.yunke.api.live.CameraStateManager.a.f()) {
                        kotlin.l v1_6;
                        ((com.yunke.rpa.windows.a1) v4_8.getValue()).getClass();
                        com.yunke.rpa.windows.a1.a("准备切换摄像头");
                        v2_6.e((((float) ((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue()) - com.android.lib.base.utils.j.a(v1_0.getContext(), 1097859072)), 1128792064);
                        kotlin.l v1_5 = com.yunke.rpa.business.scripts.douyin.i.a(v2_6, "android.widget.TextView", "切换镜头", 3000);
                        if (v1_5 == null) {
                            v1_6 = 0;
                        } else {
                            kotlin.l v1_10;
                            String v13_24 = timber.log.Timber.a;
                            Object[] v14_3 = v1_5.text();
                            StringBuilder v15_1 = v1_5.bounds();
                            String v11_13 = new StringBuilder();
                            v11_13.append("点击  text=");
                            v11_13.append(v14_3);
                            v11_13.append(" bounds=");
                            v11_13.append(v15_1);
                            Object[] v14_4 = new Object[0];
                            v13_24.a(v11_13.toString(), v14_4);
                            v1_5.clicks();
                            v2_6.v(1500);
                            kotlin.l v1_9 = v2_6.c("android.widget.TextView").F("更多").s(3000);
                            if (v1_9 == null) {
                                v1_10 = 0;
                            } else {
                                String v11_16 = v1_9.text();
                                Object[] v14_6 = v1_9.bounds();
                                StringBuilder v15_3 = new StringBuilder();
                                v15_3.append("点击  text=");
                                v15_3.append(v11_16);
                                v15_3.append(" bounds=");
                                v15_3.append(v14_6);
                                Object[] v14_7 = new Object[0];
                                v13_24.a(v15_3.toString(), v14_7);
                                v1_9.clicks();
                                v2_6.v(1500);
                                v1_10 = kotlin.l.a;
                            }
                            if (v1_10 == null) {
                                kotlin.l v1_11 = new Object[0];
                                v13_24.r("未找到 更多", v1_11);
                            }
                            v1_6 = kotlin.l.a;
                        }
                        if (v1_6 == null) {
                            String v11_19 = new Object[0];
                            timber.log.Timber.a.r("未找到 切换镜头", v11_19);
                        }
                    }
                    String v11_20;
                    ((com.yunke.rpa.windows.a1) v4_8.getValue()).getClass();
                    com.yunke.rpa.windows.a1.a("准备开始直播");
                    kotlin.l v1_18 = v2_6.c("android.widget.TextView").F("开始直播").s(3000);
                    if (v1_18 == null) {
                        v11_20 = 0;
                    } else {
                        String v5_0 = v1_18.text();
                        String v11_21 = v1_18.bounds();
                        String v13_28 = new StringBuilder();
                        v13_28.append("点击  text=");
                        v13_28.append(v5_0);
                        v13_28.append(" bounds=");
                        v13_28.append(v11_21);
                        Object[] v7_3 = new Object[0];
                        timber.log.Timber.a.a(v13_28.toString(), v7_3);
                        v1_18.clicks();
                        v2_6.v(1500);
                        v11_20 = kotlin.l.a;
                    }
                    if (v11_20 != null) {
                        com.yunke.rpa.YKRpaService v0_2 = new com.yunke.rpa.business.scripts.pinduoduo.a(p18, p20);
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.xunmeng.pinduoduo", "packageName");
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_2, "delegate");
                        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v0_2;
                        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.xunmeng.pinduoduo";
                        Thread.sleep(v16);
                        com.yunke.rpa.business.scripts.pinduoduo.d.a = 1;
                        com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
                        p24.invoke();
                        return 1;
                    } else {
                        Object[] v2_1 = new Object[0];
                        timber.log.Timber.a.r("未找到 开始直播", v2_1);
                        if (p23 != null) {
                            p23.invoke("未找到 开始直播");
                        }
                        return 0;
                    }
                } else {
                    Object[] v2_3 = new Object[0];
                    timber.log.Timber.a.r("未找到 开直播", v2_3);
                    if (p23 != null) {
                        p23.invoke("未找到 开直播");
                    }
                    return 0;
                }
            } else {
                Object[] v2_4 = new Object[0];
                timber.log.Timber.a.r("未找到 拍摄", v2_4);
                if (p23 != null) {
                    p23.invoke("未找到 拍摄");
                }
                return 0;
            }
        } else {
            Object[] v2_5 = new Object[0];
            timber.log.Timber.a.r("未找到 多多视频", v2_5);
            if (p23 != null) {
                p23.invoke("未找到 多多视频");
            }
            return 0;
        }
    }

    public static void f()
    {
        int v0_0 = com.yunke.rpa.util.By.a;
        String v5 = 0;
        String v1_9 = com.yunke.rpa.util.BySelector.t(v0_0.c("android.support.v7.widget.RecyclerView"), 0, 1, 0);
        if ((v1_9 != null) && (v1_9.childCount() != 0)) {
            String v1_1 = v1_9.child((v1_9.childCount() - 1));
            if (v1_1 != null) {
                int v0_2 = v1_1.find(v0_0.c("TextView"));
                if ((v0_2 != 0) && ((!v0_2.isEmpty()) && (v0_2.size() == 1))) {
                    int v0_3 = v0_2.iterator();
                    String v1_5 = "";
                    while (v0_3.hasNext()) {
                        String v2_11 = ((com.yunke.rpa.model.UiObject) v0_3.next()).getText();
                        Object[] v3_4 = new StringBuilder();
                        v3_4.append(v1_5);
                        v3_4.append(v2_11);
                        v1_5 = v3_4.toString();
                    }
                    if ((v1_5 == null) || ((v1_5.length() == 0) || (kotlin.jvm.internal.Intrinsics.areEqual(v1_5, com.yunke.rpa.business.scripts.pinduoduo.d.d)))) {
                        int v0_10 = com.yunke.rpa.util.By.a.z("来了").G("通过").s(2000);
                        if (v0_10 != 0) {
                            v5 = v0_10.text();
                        }
                        if ((v0_10 == 0) || ((v5 == null) || (v5.length() <= 0))) {
                            return;
                        } else {
                            v1_5 = v5;
                        }
                    }
                    com.yunke.rpa.business.scripts.pinduoduo.d.d = v1_5;
                    String v2_7 = new StringBuilder();
                    v2_7.append("弹幕：");
                    v2_7.append(v1_5);
                    Object[] v3_2 = new Object[0];
                    timber.log.Timber.a.a(v2_7.toString(), v3_2);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_5, "content");
                    com.yunke.rpa.business.scripts.pinduoduo.b.a.setValue(v1_5);
                }
            }
        }
        return;
    }

    public static void g()
    {
        String v0_4 = com.yunke.rpa.util.By.a.z("来了").G("通过").s(2000);
        if (v0_4 != null) {
            String v0_1 = v0_4.text();
            if ((v0_1 != null) && ((v0_1.length() > 0) && ((v0_1.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_1, com.yunke.rpa.business.scripts.pinduoduo.d.e))))) {
                com.yunke.rpa.business.scripts.pinduoduo.d.e = v0_1;
                String v2_1 = new StringBuilder();
                v2_1.append("弹幕1：");
                v2_1.append(v0_1);
                Object[] v3_2 = new Object[0];
                timber.log.Timber.a.a(v2_1.toString(), v3_2);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_1, "content");
                com.yunke.rpa.business.scripts.pinduoduo.b.a.setValue(v0_1);
            }
        }
        return;
    }
}
