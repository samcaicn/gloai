package com.yunke.rpa.business.scripts.facebook;
public final class e {
    public static final com.yunke.rpa.business.scripts.facebook.e a;
    public static volatile boolean b;
    public static boolean c;
    public static boolean d;
    public static com.yunke.rpa.business.scripts.facebook.c e;
    public static Long f;
    public static String g;
    public static kotlinx.coroutines.u1 h;
    public static boolean i;
    public static final kotlin.collections.ArrayDeque j;

    static e()
    {
        com.yunke.rpa.business.scripts.facebook.e.a = new com.yunke.rpa.business.scripts.facebook.e();
        com.yunke.rpa.business.scripts.facebook.e.j = new kotlin.collections.ArrayDeque();
        return;
    }

    public e()
    {
        return;
    }

    public static void b()
    {
        String v3_3 = com.yunke.rpa.util.By.a;
        Object[] v4_0 = v3_3.c("android.widget.Button").i("Done").s(2000);
        if (v4_0 == null) {
            timber.log.Timber$b v0_3 = v3_3.x("Done").s(1500);
            if (v0_3 == null) {
                timber.log.Timber$b v0_7 = kotlin.collections.o.m(new String[] {"完成", "OK", "Close", "关闭"})).iterator();
                while (v0_7.hasNext()) {
                    String v3_7 = ((String) v0_7.next());
                    Object[] v4_4 = com.yunke.rpa.util.By.a;
                    Object[] v7_2 = v4_4.x(v3_7).s(500);
                    if (v7_2 == null) {
                        Object[] v7_4 = v4_4.f(v3_7).s(500);
                        if (v7_4 != null) {
                            v7_4.clicks();
                            timber.log.Timber$b v0_11 = timber.log.Timber.a.v("FacebookScript");
                            Object[] v7_6 = new StringBuilder();
                            v7_6.append("通过desc点击关闭按钮: ");
                            v7_6.append(v3_7);
                            Object[] v7_7 = new Object[0];
                            v0_11.a(v7_6.toString(), v7_7);
                            v4_4.v(1500);
                            return;
                        }
                    } else {
                        v7_2.clicks();
                        timber.log.Timber$b v0_13 = timber.log.Timber.a.v("FacebookScript");
                        Object[] v7_9 = new StringBuilder();
                        v7_9.append("点击关闭按钮: ");
                        v7_9.append(v3_7);
                        Object[] v7_10 = new Object[0];
                        v0_13.a(v7_9.toString(), v7_10);
                        v4_4.v(1500);
                        return;
                    }
                }
                Object[] v4_2 = new Object[0];
                timber.log.Timber.a.v("FacebookScript").r("未找到Done按钮", v4_2);
                return;
            } else {
                v0_3.clicks();
                Object[] v7_11 = new Object[0];
                timber.log.Timber.a.v("FacebookScript").a("通过text点击Done按钮", v7_11);
                v3_3.v(1500);
                return;
            }
        } else {
            v4_0.clicks();
            Object[] v7_12 = new Object[0];
            timber.log.Timber.a.v("FacebookScript").a("点击Done按钮关闭结束页面", v7_12);
            v3_3.v(1500);
            return;
        }
    }

    public static void c(j4.a p9, j4.a p10, j4.p p11)
    {
        if ((!com.yunke.rpa.business.scripts.facebook.e.c) && (com.yunke.rpa.business.scripts.facebook.e.b)) {
            com.yunke.rpa.business.scripts.facebook.e.c = 1;
            com.yunke.rpa.business.d.a();
            Object[] v3_7 = com.yunke.rpa.business.scripts.facebook.e.h;
            if (v3_7 != null) {
                kotlinx.coroutines.u1$a.b(v3_7, 0, 1, 0);
            }
            com.yunke.rpa.business.scripts.facebook.e.h = 0;
            try {
                String v5_0 = new Object[0];
                timber.log.Timber.a.v("FacebookScript").a("开始关闭直播", v5_0);
                Object[] v3_2 = 5;
            } catch (timber.log.Timber$b v9_7) {
                com.yunke.rpa.business.scripts.facebook.e.i();
                throw v9_7;
            }
            while ((v3_2 > null) && (com.yunke.rpa.business.scripts.facebook.e.b)) {
                timber.log.Timber$b v6_1 = com.yunke.rpa.business.scripts.facebook.e.f();
                if (v6_1 != null) {
                    v6_1.clicks();
                    timber.log.Timber$b v9_4 = timber.log.Timber.a;
                    String v11_1 = v9_4.v("FacebookScript");
                    Object[] v3_3 = v6_1.text();
                    Object[] v4_4 = new StringBuilder();
                    v4_4.append("点击关播按钮: ");
                    v4_4.append(v3_3);
                    Object[] v4_5 = new Object[0];
                    v11_1.a(v4_4.toString(), v4_5);
                    Thread.sleep(5000);
                    com.yunke.rpa.business.scripts.facebook.e.b = 0;
                    com.yunke.rpa.business.d.h();
                    com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                    Object[] v3_6 = new Object[0];
                    v9_4.v("FacebookScript").k("stopLive success", v3_6);
                    if (p10 != null) {
                        p10.invoke();
                    }
                    com.yunke.rpa.business.scripts.facebook.e.i();
                    return;
                } else {
                    timber.log.Timber$b v6_3 = timber.log.Timber.a.v("FacebookScript");
                    String v7_1 = new StringBuilder();
                    v7_1.append("未找到关播按钮，重试中... 剩余次数: ");
                    v7_1.append(v3_2);
                    Object[] v8_1 = new Object[0];
                    v6_3.a(v7_1.toString(), v8_1);
                    v3_2--;
                    Thread.sleep(2000);
                    if (p9 != null) {
                        p9.invoke();
                    }
                }
            }
            Thread.sleep(2000);
            com.yunke.rpa.business.d.h();
            Object[] v10_1 = new Object[0];
            timber.log.Timber.a.v("FacebookScript").r("关播失败", v10_1);
            p11.invoke("com.facebook.katana", "关播失败");
            com.yunke.rpa.business.scripts.facebook.e.i();
            return;
        } else {
            return;
        }
    }

    public static boolean d(j4.l p16, j4.a p17)
    {
        String v6_32;
        com.yunke.rpa.business.scripts.c.c("com.facebook.katana");
        timber.log.Timber$b v0_36 = com.yunke.rpa.util.By.a;
        v0_36.v(3000);
        ((com.yunke.rpa.windows.a1) com.yunke.rpa.windows.a1.a.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("准备进入Facebook直播页");
        String v6_30 = v0_36.h("Create, Double tap to create a new").s(5000);
        if (v6_30 == null) {
            v6_32 = 0;
        } else {
            String v15_0 = new Object[0];
            timber.log.Timber.a.v("FacebookScript").a("点击 Create", v15_0);
            v6_30.clicks();
            v0_36.v(2000);
            v6_32 = kotlin.l.a;
        }
        if (v6_32 == null) {
            String v6_36;
            String v6_35 = v0_36.h("创建").s(3000);
            if (v6_35 == null) {
                v6_36 = 0;
            } else {
                long v14_2 = new Object[0];
                timber.log.Timber.a.v("FacebookScript").a("点击 创建", v14_2);
                v6_35.clicks();
                v0_36.v(2000);
                v6_36 = kotlin.l.a;
            }
            if (v6_36 == null) {
                if (p16 != null) {
                    p16.invoke("未找到 Create");
                }
                Object[] v2_8 = new Object[0];
                timber.log.Timber.a.v("FacebookScript").a("未找到 Create", v2_8);
                return 0;
            }
        }
        String v6_39;
        String v6_38 = com.yunke.rpa.business.scripts.douyin.i.a(v0_36, "TextView", "Live", 3000);
        if (v6_38 == null) {
            v6_39 = 0;
        } else {
            long v14_3 = new Object[0];
            timber.log.Timber.a.v("FacebookScript").a("点击 Live", v14_3);
            v6_38.clicks();
            v0_36.v(5000);
            v6_39 = kotlin.l.a;
        }
        if (v6_39 != null) {
            com.yunke.rpa.business.scripts.facebook.e.h();
            com.yunke.rpa.business.scripts.facebook.b.b();
            if (!com.yunke.api.live.LiveConfig.a.k()) {
                if (v0_36.f("Public").s(1500) == null) {
                    String v6_49 = v0_36.c("android.widget.ImageView").j("Exit the Live composer").s(1500);
                    if (v6_49 != null) {
                        String v6_51 = v6_49.parent();
                        if (v6_51 != null) {
                            if (v6_51.childCount() >= 3) {
                                if (v6_51.child(2) != null) {
                                    String v6_5;
                                    String v6_4 = v0_36.c("android.widget.HorizontalScrollView").C(2).s(1500);
                                    if (v6_4 == null) {
                                        v6_5 = 0;
                                    } else {
                                        v6_4.clicks();
                                        Object[] v8_0 = new Object[0];
                                        timber.log.Timber.a.v("FacebookHelper").a("点击 HorizontalScrollView", v8_0);
                                        v0_36.v(1500);
                                        v6_5 = kotlin.l.a;
                                    }
                                    if (v6_5 != null) {
                                        String v6_12;
                                        String v6_11 = v0_36.f("Public, Anyone on or off Facebook").s(1500);
                                        if (v6_11 == null) {
                                            v6_12 = 0;
                                        } else {
                                            v6_11.clicks();
                                            Object[] v8_1 = new Object[0];
                                            timber.log.Timber.a.v("FacebookHelper").a("点击 Public", v8_1);
                                            v0_36.v(1000);
                                            v6_12 = kotlin.l.a;
                                        }
                                        if (v6_12 != null) {
                                            String v6_19 = v0_36.x("Save").s(1500);
                                            if (v6_19 == null) {
                                                Object[] v7_2 = new Object[0];
                                                timber.log.Timber.a.v("FacebookHelper").a("未找到 Save", v7_2);
                                            } else {
                                                v6_19.clicks();
                                                Object[] v8_2 = new Object[0];
                                                timber.log.Timber.a.v("FacebookHelper").a("点击 Save", v8_2);
                                                v0_36.v(2000);
                                            }
                                        } else {
                                            Object[] v7_4 = new Object[0];
                                            timber.log.Timber.a.v("FacebookHelper").a("未找到 Public", v7_4);
                                        }
                                    } else {
                                        Object[] v7_5 = new Object[0];
                                        timber.log.Timber.a.v("FacebookHelper").a("未找到 HorizontalScrollView", v7_5);
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        int v12_0 = new Object[0];
                        timber.log.Timber.a.v("FacebookHelper").a("未找到Public", v12_0);
                    }
                } else {
                    int v12_1 = new Object[0];
                    timber.log.Timber.a.v("FacebookHelper").a("当前已是Public模式", v12_1);
                }
            } else {
            }
            if (com.yunke.api.live.CameraStateManager.a.f()) {
                timber.log.Timber$b v0_18;
                ((com.yunke.rpa.windows.a1) com.yunke.rpa.windows.a1.a.getValue()).getClass();
                com.yunke.rpa.windows.a1.a("准备翻转摄像头");
                timber.log.Timber$b v0_17 = com.yunke.rpa.util.By.a;
                long v4_0 = v0_17.f("Rotate").s(3000);
                if (v4_0 == 0) {
                    v0_18 = 0;
                } else {
                    Object[] v7_10 = v4_0.desc();
                    Object[] v8_3 = v4_0.bounds();
                    int v12_3 = new StringBuilder();
                    v12_3.append("点击  text=");
                    v12_3.append(v7_10);
                    v12_3.append(" bounds=");
                    v12_3.append(v8_3);
                    Object[] v8_4 = new Object[0];
                    timber.log.Timber.a.a(v12_3.toString(), v8_4);
                    v4_0.clicks();
                    v0_17.v(2000);
                    v0_18 = kotlin.l.a;
                }
                if (v0_18 == null) {
                    Object[] v2_6 = new Object[0];
                    timber.log.Timber.a.r("未找到 Rotate", v2_6);
                    if (p16 != null) {
                        p16.invoke("未找到 Rotate");
                    }
                    return 0;
                }
            }
            timber.log.Timber$b v0_22 = kotlin.collections.o.m(new String[] {"Go Live", "开始直播"})).iterator();
            long v4_2 = 0;
            while (v0_22.hasNext()) {
                v4_2 = com.yunke.rpa.util.By.a.c("android.widget.Button").i(((String) v0_22.next())).s(1500);
                if (v4_2 != 0) {
                    break;
                }
            }
            int v12_4;
            if (v4_2 == 0) {
                v12_4 = 0;
            } else {
                v4_2.clicks();
                timber.log.Timber$a v5_4 = v4_2.desc();
                long v4_6 = v4_2.bounds();
                Object[] v8_6 = new StringBuilder();
                v8_6.append("点击  text=");
                v8_6.append(v5_4);
                v8_6.append(" bounds=");
                v8_6.append(v4_6);
                timber.log.Timber$a v5_5 = new Object[0];
                timber.log.Timber.a.a(v8_6.toString(), v5_5);
                com.yunke.rpa.util.By.a.v(2000);
                v12_4 = kotlin.l.a;
            }
            if (v12_4 != 0) {
                timber.log.Timber$b v0_25 = com.yunke.rpa.util.By.a;
                long v4_10 = v0_25.c("android.widget.Button").i("GO LIVE").s(4000);
                if (v4_10 != 0) {
                    v4_10.clicks();
                    Object[] v7_14 = v4_10.desc();
                    long v4_11 = v4_10.bounds();
                    Object[] v8_8 = new StringBuilder();
                    v8_8.append("点击  text=");
                    v8_8.append(v7_14);
                    v8_8.append(" bounds=");
                    v8_8.append(v4_11);
                    long v4_12 = new Object[0];
                    timber.log.Timber.a.a(v8_8.toString(), v4_12);
                    v0_25.v(2000);
                }
                v0_25.v(5000);
                if (com.yunke.rpa.business.scripts.facebook.e.k()) {
                    com.yunke.rpa.YKRpaService v1_1 = com.yunke.rpa.business.scripts.facebook.e.g;
                    if (v1_1 == null) {
                        v1_1 = "";
                    }
                    com.yunke.rpa.business.scripts.facebook.e.e = new com.yunke.rpa.business.scripts.facebook.c(v1_1);
                    timber.log.Timber$b v0_29 = com.yunke.rpa.business.scripts.facebook.e.e;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_29);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.facebook.katana", "packageName");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_29, "delegate");
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v0_29;
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.facebook.katana";
                    com.yunke.rpa.business.scripts.facebook.e.b = 1;
                    com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
                    p17.invoke();
                    com.yunke.rpa.business.scripts.facebook.e.j();
                    return 1;
                } else {
                    if (p16 != null) {
                        p16.invoke("未能确认直播已开始");
                    }
                    Object[] v2_4 = new Object[0];
                    timber.log.Timber.a.v("FacebookScript").a("未能确认直播已开始", v2_4);
                    return 0;
                }
            } else {
                if (p16 != null) {
                    p16.invoke("未找到 Go Live");
                }
                Object[] v2_5 = new Object[0];
                timber.log.Timber.a.v("FacebookScript").a("未找到 Go Live", v2_5);
                return 0;
            }
        } else {
            if (p16 != null) {
                p16.invoke("未找到 Live");
            }
            Object[] v2_7 = new Object[0];
            timber.log.Timber.a.v("FacebookScript").a("未找到 Live", v2_7);
            return 0;
        }
    }

    public static boolean e(String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "content");
        if (!com.yunke.rpa.business.scripts.facebook.e.c) {
            com.yunke.rpa.business.scripts.facebook.e.d = 1;
            timber.log.Timber$b v4_3;
            Object[] v3_0 = com.yunke.rpa.util.By.a;
            timber.log.Timber$b v4_2 = v3_0.c("android.widget.ImageView").i("Comment").s(1500);
            if (v4_2 == null) {
                v4_3 = 0;
            } else {
                v4_2.clicks();
                v3_0.v(1500);
                String v8_0 = new Object[0];
                timber.log.Timber.a.v("FacebookScript").a("点击 Comment", v8_0);
                v4_3 = kotlin.l.a;
            }
            if (v4_3 != null) {
                timber.log.Timber$b v4_8 = v3_0.c("android.widget.AutoCompleteTextView").s(1500);
                if (v4_8 != null) {
                    v4_8.click();
                    v3_0.v(500);
                    if (p10 != null) {
                        if (p10.length() != 0) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p10, "null")) {
                                StringBuilder v7_5 = new StringBuilder();
                                v7_5.append("@");
                                v7_5.append(p10);
                                v7_5.append(" ");
                                v7_5.append(p9);
                                p9 = v7_5.toString();
                            } else {
                            }
                        } else {
                        }
                    }
                    if (p9.length() > 200) {
                        p9 = p9.substring(0, 200);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p9, "substring(...)");
                    }
                    v4_8.setText(p9);
                    String v10_7 = timber.log.Timber.a;
                    timber.log.Timber$b v4_9 = v10_7.v("FacebookScript");
                    StringBuilder v7_8 = new StringBuilder();
                    v7_8.append("输入回复: ");
                    v7_8.append(p9);
                    StringBuilder v7_9 = new Object[0];
                    v4_9.a(v7_8.toString(), v7_9);
                    v3_0.v(500);
                    timber.log.Timber$b v9_7 = v3_0.f("Send").s(1000);
                    if (v9_7 != null) {
                        v9_7.clicks();
                        Object[] v3_2 = new Object[0];
                        v10_7.v("FacebookScript").a("发送回复成功", v3_2);
                        com.yunke.rpa.business.scripts.facebook.e.d = 0;
                        return 1;
                    }
                }
                Object[] v1_5 = new Object[0];
                timber.log.Timber.a.v("FacebookScript").a("未找到评论输入框", v1_5);
                com.yunke.rpa.business.scripts.facebook.e.d = 0;
                return 0;
            } else {
                com.yunke.rpa.business.scripts.facebook.e.d = 0;
                Object[] v1_1 = new Object[0];
                timber.log.Timber.a.v("FacebookScript").a("未找到 Comment", v1_1);
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static com.yunke.rpa.model.UiObject f()
    {
        timber.log.Timber$b v0_16 = com.yunke.rpa.util.By.a.c("android.widget.Button").i("Finish").s(2000);
        if (v0_16 == null) {
            timber.log.Timber$b v0_4 = kotlin.collections.o.m(new String[] {"Finish", "End Live Video", "End", "结束直播"})).iterator();
            while (v0_4.hasNext()) {
                com.yunke.rpa.model.UiObject v4_7 = ((String) v0_4.next());
                com.yunke.rpa.model.UiObject v6_2 = com.yunke.rpa.util.By.a.x(v4_7).s(1500);
                if (v6_2 != null) {
                    timber.log.Timber$b v0_15 = timber.log.Timber.a.v("FacebookScript");
                    String v1_7 = new StringBuilder();
                    v1_7.append("通过text找到关播按钮: ");
                    v1_7.append(v4_7);
                    Object[] v2_3 = new Object[0];
                    v0_15.a(v1_7.toString(), v2_3);
                    return v6_2;
                }
            }
            timber.log.Timber$b v0_9 = kotlin.collections.o.m(new String[] {"Finish", "End", "Close", "结束"})).iterator();
            while (v0_9.hasNext()) {
                String v1_4 = ((String) v0_9.next());
                com.yunke.rpa.model.UiObject v4_5 = com.yunke.rpa.util.By.a.f(v1_4).s(1000);
                if (v4_5 != null) {
                    timber.log.Timber$b v0_12 = timber.log.Timber.a.v("FacebookScript");
                    StringBuilder v3_2 = new StringBuilder();
                    v3_2.append("通过desc找到关播按钮: ");
                    v3_2.append(v1_4);
                    Object[] v2_1 = new Object[0];
                    v0_12.a(v3_2.toString(), v2_1);
                    return v4_5;
                }
            }
            return 0;
        } else {
            Object[] v2_4 = new Object[0];
            timber.log.Timber.a.v("FacebookScript").a("通过desc找到Finish按钮", v2_4);
            return v0_16;
        }
    }

    public static void h()
    {
        com.yunke.rpa.util.By v2 = "Allow";
        java.util.Iterator v0_0 = kotlin.collections.o.m(new String[] {"OK", "Skip"})).iterator();
        while (v0_0.hasNext()) {
            String v1_2 = ((String) v0_0.next());
            v2 = com.yunke.rpa.util.By.a;
            com.yunke.rpa.model.UiObject v3_1 = v2.x(v1_2).s(1000);
            if (v3_1 != null) {
                timber.log.Timber$b v6_1 = timber.log.Timber.a.v("FacebookScript");
                Object[] v7_2 = new StringBuilder();
                v7_2.append("点击弹窗按钮: ");
                v7_2.append(v1_2);
                Object[] v7_4 = new Object[0];
                v6_1.a(v7_2.toString(), v7_4);
                v3_1.clicks();
                v2.v(1000);
            }
        }
        return;
    }

    public static void i()
    {
        com.yunke.rpa.business.scripts.facebook.e.e = 0;
        com.yunke.rpa.business.scripts.facebook.e.c = 0;
        com.yunke.rpa.business.scripts.facebook.e.d = 0;
        com.yunke.rpa.business.scripts.facebook.e.f = 0;
        com.yunke.rpa.business.scripts.facebook.e.g = 0;
        com.yunke.rpa.business.scripts.facebook.e.j.clear();
        com.yunke.rpa.business.scripts.facebook.e.b = 0;
        kotlinx.coroutines.u1 v1_0 = com.yunke.rpa.business.scripts.facebook.e.h;
        if (v1_0 != null) {
            kotlinx.coroutines.u1$a.b(v1_0, 0, 1, 0);
        }
        com.yunke.rpa.business.scripts.facebook.e.h = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
        return;
    }

    public static void j()
    {
        com.yunke.rpa.business.scripts.facebook.e.h = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.facebook.FacebookScript$startFindMessage$1(0), 3, 0);
        return;
    }

    public static boolean k()
    {
        int v0_6 = kotlin.collections.o.m(new String[] {"LIVE", "Comments will appear here", "Finish"})).iterator();
        while (v0_6.hasNext()) {
            String v1_3 = ((String) v0_6.next());
            if (com.yunke.rpa.util.By.a.y(v1_3).s(2000) != null) {
                int v0_2 = timber.log.Timber.a.v("FacebookScript");
                StringBuilder v3_5 = new StringBuilder();
                v3_5.append("检测到直播标识: ");
                v3_5.append(v1_3);
                Object[] v2_2 = new Object[0];
                v0_2.a(v3_5.toString(), v2_2);
                return 1;
            }
        }
        return 0;
    }

    public final Object a(kotlin.coroutines.jvm.internal.ContinuationImpl p6)
    {
        com.yunke.rpa.business.scripts.facebook.FacebookScript$captureLiveData$1 v0_2;
        if (!(p6 instanceof com.yunke.rpa.business.scripts.facebook.FacebookScript$captureLiveData$1)) {
            v0_2 = new com.yunke.rpa.business.scripts.facebook.FacebookScript$captureLiveData$1(this, p6);
        } else {
            v0_2 = ((com.yunke.rpa.business.scripts.facebook.FacebookScript$captureLiveData$1) p6);
            Object v1_2 = ((com.yunke.rpa.business.scripts.facebook.FacebookScript$captureLiveData$1) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.facebook.FacebookScript$captureLiveData$1) p6).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.business.scripts.facebook.FacebookScript$captureLiveData$2 v6_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v6_1);
            if (!com.yunke.rpa.business.scripts.facebook.e.i) {
                v0_2.label = 1;
                v6_1 = this.g(v0_2);
                if (v6_1 != v1_1) {
                    if (((Boolean) v6_1).booleanValue()) {
                        Object v5_3 = kotlinx.coroutines.x0.b();
                        com.yunke.rpa.business.scripts.facebook.FacebookScript$captureLiveData$2 v6_5 = new com.yunke.rpa.business.scripts.facebook.FacebookScript$captureLiveData$2(0);
                        v0_2.label = 2;
                        if (kotlinx.coroutines.g.e(v5_3, v6_5, v0_2) == v1_1) {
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
                kotlin.e.b(v6_1);
            } else {
                if (v2_0 != 2) {
                    Object v5_6 = new IllegalStateException;
                    v5_6("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_6;
                } else {
                    kotlin.e.b(v6_1);
                }
            }
        }
        return kotlin.l.a;
    }

    public final Object g(kotlin.coroutines.jvm.internal.ContinuationImpl p14)
    {
        String v0_6;
        if (!(p14 instanceof com.yunke.rpa.business.scripts.facebook.FacebookScript$detectLiveEndedPage$1)) {
            v0_6 = new com.yunke.rpa.business.scripts.facebook.FacebookScript$detectLiveEndedPage$1(this, p14);
        } else {
            v0_6 = ((com.yunke.rpa.business.scripts.facebook.FacebookScript$detectLiveEndedPage$1) p14);
            com.yunke.rpa.util.BySelector v1_10 = ((com.yunke.rpa.business.scripts.facebook.FacebookScript$detectLiveEndedPage$1) p14).label;
            if ((v1_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.facebook.FacebookScript$detectLiveEndedPage$1) p14).label = (v1_10 - -2147483648);
            }
        }
        java.util.Iterator v8_3;
        Object[] v14_5;
        com.yunke.rpa.util.BySelector v1_9;
        java.util.Iterator v8_1;
        com.yunke.rpa.util.BySelector v1_2;
        long v9_1;
        Boolean v13_2 = v0_6.result;
        Object[] v14_4 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.util.BySelector v1_5 = v0_6.label;
        if (v1_5 == null) {
            kotlin.e.b(v13_2);
            Boolean v13_17 = kotlin.collections.o.m(new String[] {"Your live broadcast has ended", "Live Video Ended", "Your live video has ended", "直播已结束", "您的直播已结束"}));
            v9_1 = v13_17;
            v8_1 = v13_17.iterator();
            if (!v8_1.hasNext()) {
                v8_3 = v9_1.iterator();
                if (!v8_3.hasNext()) {
                    Boolean v13_1 = com.yunke.rpa.util.ByKt.a.a("android.widget.Button").i("Done");
                    v0_6.L$0 = 0;
                    v0_6.L$1 = 0;
                    v0_6.L$2 = 0;
                    v0_6.label = 3;
                    v13_2 = v13_1.v(1000, v0_6);
                    if (v13_2 != v14_4) {
                        Boolean v13_8;
                        if (v13_2 == null) {
                            v13_8 = 0;
                        } else {
                            v13_8 = 1;
                        }
                        com.yunke.rpa.util.BySelector v1_4 = com.yunke.rpa.util.ByKt.a.b("Delete video");
                        v0_6.I$0 = v13_8;
                        v0_6.label = 4;
                        String v0_3 = v1_4.v(500, v0_6);
                        if (v0_3 != v14_4) {
                            v14_5 = v13_8;
                            v13_2 = v0_3;
                        } else {
                            return v14_4;
                        }
                    }
                } else {
                    Boolean v13_4 = ((String) v8_3.next());
                    com.yunke.rpa.util.BySelector v11_1 = com.yunke.rpa.util.ByKt.a.c(v13_4);
                    v0_6.L$0 = v8_3;
                    v0_6.L$1 = v13_4;
                    v0_6.L$2 = 0;
                    v0_6.label = 2;
                    com.yunke.rpa.util.BySelector v1_1 = v11_1.v(1000, v0_6);
                    if (v1_1 != v14_4) {
                        v1_2 = v13_4;
                        v13_2 = v1_1;
                        if (((com.yunke.rpa.model.UiObject) v13_2) == null) {
                        } else {
                            Boolean v13_6 = timber.log.Timber.a.v("FacebookScript");
                            Object[] v14_2 = new StringBuilder();
                            v14_2.append("通过desc检测到直播结束: ");
                            v14_2.append(v1_2);
                            String v0_2 = new Object[0];
                            v13_6.a(v14_2.toString(), v0_2);
                            return d4.a.a(1);
                        }
                    }
                }
            } else {
                v1_9 = ((String) v8_1.next());
                Boolean v13_23 = com.yunke.rpa.util.ByKt.a.k(v1_9);
                v0_6.L$0 = v9_1;
                v0_6.L$1 = v8_1;
                v0_6.L$2 = v1_9;
                v0_6.label = 1;
                v13_2 = v13_23.v(1500, v0_6);
                if (v13_2 == v14_4) {
                    return v14_4;
                } else {
                    if (((com.yunke.rpa.model.UiObject) v13_2) == null) {
                    } else {
                        Boolean v13_25 = timber.log.Timber.a.v("FacebookScript");
                        Object[] v14_9 = new StringBuilder();
                        v14_9.append("检测到直播结束标题: ");
                        v14_9.append(v1_9);
                        String v0_8 = new Object[0];
                        v13_25.a(v14_9.toString(), v0_8);
                        return d4.a.a(1);
                    }
                }
            }
        } else {
            if (v1_5 == 1) {
                v1_9 = ((String) v0_6.L$2);
                v8_1 = ((java.util.Iterator) v0_6.L$1);
                v9_1 = ((java.util.List) v0_6.L$0);
                kotlin.e.b(v13_2);
            } else {
                if (v1_5 == 2) {
                    v1_2 = ((String) v0_6.L$1);
                    v8_3 = ((java.util.Iterator) v0_6.L$0);
                    kotlin.e.b(v13_2);
                } else {
                    if (v1_5 == 3) {
                        kotlin.e.b(v13_2);
                    } else {
                        if (v1_5 != 4) {
                            Boolean v13_9 = new IllegalStateException;
                            v13_9("call to \'resume\' before \'invoke\' with coroutine");
                            throw v13_9;
                        } else {
                            v14_5 = v0_6.I$0;
                            kotlin.e.b(v13_2);
                        }
                    }
                }
            }
        }
        Boolean v13_10;
        if (v13_2 == null) {
            v13_10 = 0;
        } else {
            v13_10 = 1;
        }
        if ((v14_5 == null) || (v13_10 == null)) {
            return d4.a.a(0);
        } else {
            Object[] v14_7 = new Object[0];
            timber.log.Timber.a.v("FacebookScript").a("通过Done和Delete按钮检测到直播结束页面", v14_7);
            return d4.a.a(1);
        }
    }
}
