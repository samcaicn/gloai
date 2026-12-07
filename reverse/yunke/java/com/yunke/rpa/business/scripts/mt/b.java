package com.yunke.rpa.business.scripts.mt;
public final class b {
    public static final com.yunke.rpa.business.scripts.mt.b a;
    public static volatile boolean b;
    public static boolean c;
    public static boolean d;
    public static boolean e;
    public static com.yunke.rpa.business.scripts.mt.a f;
    public static String g;
    public static boolean h;
    public static final kotlin.collections.ArrayDeque i;

    static b()
    {
        com.yunke.rpa.business.scripts.mt.b.a = new com.yunke.rpa.business.scripts.mt.b();
        com.yunke.rpa.business.scripts.mt.b.i = new kotlin.collections.ArrayDeque();
        return;
    }

    public b()
    {
        return;
    }

    public static void b(long p19, String p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "liveTaskId");
        if (!com.yunke.rpa.business.scripts.mt.b.h) {
            int v8_0;
            Thread.sleep(2000);
            kotlinx.coroutines.m0 v2_4 = com.yunke.rpa.util.By.a;
            int v3_4 = com.yunke.rpa.business.scripts.douyin.i.a(v2_4, "TextView", "直播已结束", 20000);
            int v5_0 = timber.log.Timber.a;
            int v6_2 = 0;
            if (v3_4 == 0) {
                v8_0 = 0;
            } else {
                v8_0 = v3_4.bounds();
            }
            String v9_1;
            if (v3_4 == 0) {
                v9_1 = 0;
            } else {
                v9_1 = v3_4.getText();
            }
            int v10_2 = new StringBuilder();
            v10_2.append("ylNode=");
            v10_2.append(v8_0);
            v10_2.append("--");
            v10_2.append(v9_1);
            String v11_3 = new Object[0];
            v5_0.a(v10_2.toString(), v11_3);
            if (v3_4 != 0) {
                com.yunke.rpa.business.scripts.mt.b.h = 1;
                int v3_15 = new Object[0];
                v5_0.a("触发直播结束页面", v3_15);
                com.yunke.rpa.business.scripts.mt.b.b = 0;
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
                com.yunke.live.YKLiveService.Companion.getInstance().stopCurrentLive();
                int v0_4 = v2_4.x("直播已结束").s(2000);
                if (v0_4 != 0) {
                    int v0_5 = v0_4.parent();
                    if (v0_5 != 0) {
                        int v5_2;
                        String v9_3;
                        String v12_1;
                        int v3_12;
                        int v6_8;
                        int v0_6 = v0_5.find(v2_4.a("DFS").g("android.widget.TextView"));
                        boolean v1_26 = "";
                        if ((v0_6 != 0) && (!v0_6.isEmpty())) {
                            kotlinx.coroutines.m0 v2_5 = v0_6.size();
                            int v3_11 = v0_6.size();
                            String v11_0 = "";
                            String v12_0 = "";
                            String v13_0 = "";
                            String v9_2 = 0;
                            int v5_1 = 0;
                            while (v5_1 < v3_11) {
                                int v18_0;
                                boolean v16_0;
                                int v3_3;
                                CharSequence v14_3 = ((com.yunke.rpa.model.UiObject) v0_6.get(v5_1)).getText();
                                if ((v14_3 != null) && (!android.text.TextUtils.isEmpty(v14_3))) {
                                    if (!kotlin.text.StringsKt__StringsKt.K(v14_3, "直播已结束", 0, 2, v6_2)) {
                                        v16_0 = v1_26;
                                        v18_0 = v3_11;
                                        if (!kotlin.text.StringsKt__StringsKt.K(v14_3, "订单成交金额（元）", 0, 2, 0)) {
                                            if (!kotlin.text.StringsKt__StringsKt.K(v14_3, "累计观看人数", 0, 2, 0)) {
                                                if (!kotlin.text.StringsKt__StringsKt.K(v14_3, "成交订单数", 0, 2, 0)) {
                                                    v3_3 = 0;
                                                    if ((kotlin.text.StringsKt__StringsKt.K(v14_3, "人均观看时长", 0, 2, 0)) || (!kotlin.text.StringsKt__StringsKt.K(v14_3, "新增粉丝数", 0, 2, 0))) {
                                                        v5_1++;
                                                        v6_2 = v3_3;
                                                        v1_26 = v16_0;
                                                        v3_11 = v18_0;
                                                    } else {
                                                        boolean v1_10 = (v5_1 + 1);
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_6, "tvArrayNode");
                                                        if ((!v0_6.isEmpty()) && ((v1_10 <= v2_5) && (v0_6.size() == v2_5))) {
                                                            v13_0 = ((com.yunke.rpa.model.UiObject) v0_6.get(v1_10)).text();
                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v13_0, "--")) {
                                                            }
                                                        }
                                                        v13_0 = v16_0;
                                                    }
                                                } else {
                                                    boolean v1_14 = (v5_1 + 1);
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_6, "tvArrayNode");
                                                    if ((!v0_6.isEmpty()) && ((v1_14 <= v2_5) && (v0_6.size() == v2_5))) {
                                                        kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.rpa.model.UiObject) v0_6.get(v1_14)).text(), "--");
                                                    }
                                                }
                                            } else {
                                                boolean v1_18 = (v5_1 + 1);
                                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_6, "tvArrayNode");
                                                if ((!v0_6.isEmpty()) && ((v1_18 <= v2_5) && (v0_6.size() == v2_5))) {
                                                    v12_0 = ((com.yunke.rpa.model.UiObject) v0_6.get(v1_18)).text();
                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_0, "--")) {
                                                        v3_3 = 0;
                                                    }
                                                }
                                                v12_0 = v16_0;
                                            }
                                        } else {
                                            boolean v1_22 = (v5_1 + 1);
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_6, "tvArrayNode");
                                            if ((!v0_6.isEmpty()) && ((v1_22 <= v2_5) && (v0_6.size() == v2_5))) {
                                                v11_0 = ((com.yunke.rpa.model.UiObject) v0_6.get(v1_22)).text();
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v11_0, "--")) {
                                                }
                                            }
                                            v11_0 = v16_0;
                                        }
                                    } else {
                                        String v9_0 = (v5_1 + 1);
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_6, "tvArrayNode");
                                        if ((!v0_6.isEmpty()) && ((v9_0 <= v2_5) && (v0_6.size() == v2_5))) {
                                            v9_2 = ((com.yunke.rpa.model.UiObject) v0_6.get(v9_0)).text();
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_2, "--")) {
                                                v16_0 = v1_26;
                                            } else {
                                                v9_2 = v1_26;
                                                v16_0 = v9_2;
                                            }
                                        }
                                        v18_0 = v3_11;
                                    }
                                } else {
                                    v16_0 = v1_26;
                                    v18_0 = v3_11;
                                    v3_3 = v6_2;
                                }
                            }
                            v3_12 = v6_2;
                            v6_8 = v9_2;
                            v9_3 = v12_0;
                            v5_2 = v13_0;
                            v12_1 = v11_0;
                        } else {
                            v3_12 = 0;
                            v6_8 = 0;
                            v5_2 = "";
                            v9_3 = "";
                            v12_1 = "";
                        }
                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.scripts.mt.MTProScript$captureLiveData$1$1$1$1(new com.yunke.rpa.model.db.EndLiveEntity(p19, p21, v5_2, v6_8, 0, 0, v9_3, 0, 0, v12_1, 0, 0, 0, 0, 15792, 0), v3_12), 3, 0);
                    }
                }
            }
        }
        return;
    }

    public static void c(j4.a p8, j4.a p9, j4.p p10)
    {
        int v2_0 = com.yunke.rpa.business.scripts.mt.b.c;
        if (v2_0 == 0) {
            v2_0 = com.yunke.rpa.business.scripts.mt.b.b;
            if (v2_0 != 0) {
                com.yunke.rpa.business.scripts.mt.b.c = 1;
                com.yunke.rpa.business.d.a();
                v2_0 = 0;
                boolean v4_1 = com.yunke.rpa.util.d.c(com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.b);
                String v5_1 = new StringBuilder();
                v5_1.append("stopLive------- AccessibilityService state=");
                v5_1.append(v4_1);
                String v5_2 = new Object[0];
                timber.log.Timber.a.k(v5_1.toString(), v5_2);
                int v3_1 = 5;
                while ((v3_1 > 0) && (com.yunke.rpa.business.scripts.mt.b.b)) {
                    boolean v4_5;
                    boolean v4_4 = com.yunke.rpa.business.scripts.mt.b.f;
                    if (!v4_4) {
                        v4_5 = 0;
                    } else {
                        v4_5 = v4_4.c;
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_5, "com.dianping.live.live.mrn.MLiveMRNActivity")) {
                        boolean v4_7 = com.yunke.rpa.util.By.a;
                        v4_7.b();
                        v4_7.v(1500);
                    }
                    boolean v4_8 = com.yunke.rpa.util.By.a;
                    String v5_8 = v4_8.c("android.widget.ImageView").i("返回").s(2000);
                    if (v5_8 != null) {
                        String v5_9 = v5_8.parent();
                        if (v5_9 != null) {
                            v5_9.click();
                        }
                        v4_8.v(2000);
                    }
                    boolean v4_11 = v4_8.c("android.widget.TextView").F("直接结束").s(2000);
                    if (v4_11) {
                        boolean v4_12 = v4_11.parent();
                        if ((!v4_12) || (v4_12.click())) {
                            com.yunke.rpa.business.scripts.mt.b.b = 0;
                            com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                            com.yunke.rpa.business.d.h();
                            if (p9 != null) {
                                p9.invoke();
                                return;
                            }
                            return;
                        } else {
                        }
                    }
                    v3_1--;
                    if (p8 != null) {
                        p8.invoke();
                    }
                }
                if (com.yunke.rpa.business.scripts.mt.b.b) {
                    Object[] v9_2 = new Object[0];
                    timber.log.Timber.a.r("关播失败", v9_2);
                    com.yunke.rpa.business.d.h();
                    com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                    p10.invoke("com.meituan.mliveanchor", "关播失败");
                    return;
                }
            }
        }
        return;
    }

    public static boolean d(int p7, int p8, j4.a p9, j4.a p10)
    {
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("isStopping：");
        v5_1.append(com.yunke.rpa.business.scripts.mt.b.c);
        v5_1.append(", isStartLive:");
        v5_1.append(com.yunke.rpa.business.scripts.mt.b.b);
        v5_1.append(", isReplayCommon:");
        v5_1.append(com.yunke.rpa.business.scripts.mt.b.e);
        v5_1.append(",  isChangedGood:");
        v5_1.append(com.yunke.rpa.business.scripts.mt.b.d);
        Object[] v3_0 = new Object[0];
        timber.log.Timber.a.a(v5_1.toString(), v3_0);
        if ((!com.yunke.rpa.business.scripts.mt.b.c) && ((com.yunke.rpa.business.scripts.mt.b.b) && ((!com.yunke.rpa.business.scripts.mt.b.e) && (!com.yunke.rpa.business.scripts.mt.b.d)))) {
            boolean v7_1;
            com.yunke.rpa.business.scripts.mt.b.d = 1;
            if (!p7) {
                v7_1 = com.yunke.rpa.business.scripts.mt.e.b(p8);
            } else {
                v7_1 = 0;
            }
            com.yunke.rpa.business.scripts.mt.b.d = 0;
            if (!v7_1) {
                if (p10 != null) {
                    p10.invoke();
                }
            } else {
                if (p9 != null) {
                    p9.invoke();
                    return v7_1;
                }
            }
            return v7_1;
        } else {
            if (p10 != null) {
                p10.invoke();
            }
            return 0;
        }
    }

    public static boolean e(com.yunke.rpa.business.scripts.mt.c p16, String p17, int p18, boolean p19, j4.l p20)
    {
        com.yunke.rpa.business.scripts.c.c("com.meituan.mliveanchor");
        Thread.sleep(4000);
        String v3_5 = com.yunke.rpa.windows.a1.a;
        ((com.yunke.rpa.windows.a1) v3_5.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("进入开播选择页");
        p16.start();
        com.yunke.rpa.util.By v4_1 = com.yunke.rpa.util.By.a;
        String v9_2 = com.yunke.rpa.business.scripts.douyin.i.a(v4_1, "TextView", "结束直播", 3000);
        if (v9_2 != null) {
            String v9_5 = v9_2.parent();
            if (v9_5 != null) {
                v9_5.click();
            }
            String v9_7 = timber.log.Timber.a;
            long v11_1 = new Object[0];
            v9_7.a("结束直播", v11_1);
            v4_1.v(3000);
            long v11_4 = v4_1.c("TextView").F("结束直播").s(3000);
            if (v11_4 != 0) {
                long v11_5 = v11_4.parent();
                if (v11_5 != 0) {
                    v11_5.click();
                }
                long v11_6 = new Object[0];
                v9_7.a("结束直播", v11_6);
                v4_1.v(3000);
            }
        }
        com.yunke.rpa.model.UiObject v1_45;
        com.yunke.rpa.business.scripts.mt.d.b();
        int v6_20 = v4_1.c("TextView").F("开播").s(5000);
        if (v6_20 == 0) {
            v1_45 = 0;
        } else {
            int v6_21 = v6_20.parent();
            if (v6_21 != 0) {
                v6_21.click();
            }
            String v13_1 = new Object[0];
            timber.log.Timber.a.a("点击开播", v13_1);
            v4_1.v(4000);
            v1_45 = kotlin.l.a;
        }
        if (v1_45 != null) {
            com.yunke.rpa.model.UiObject v1_48;
            com.yunke.rpa.model.UiObject v1_47 = com.yunke.rpa.business.scripts.douyin.i.a(v4_1, "TextView", "开直播", 5000);
            if (v1_47 == null) {
                v1_48 = 0;
            } else {
                com.yunke.rpa.model.UiObject v1_49 = v1_47.parent();
                if (v1_49 != null) {
                    com.yunke.rpa.model.UiObject v1_50 = v1_49.parent();
                    if (v1_50 != null) {
                        v1_50.click();
                    }
                }
                int v6_23 = new Object[0];
                timber.log.Timber.a.a("点击开直播", v6_23);
                v4_1.v(6000);
                v1_48 = kotlin.l.a;
            }
            if (v1_48 != null) {
                p16.a = 1;
                if (!p16.isInterrupted()) {
                    p16.interrupt();
                }
                if (com.yunke.api.live.CameraStateManager.a.f()) {
                    int v2_5;
                    ((com.yunke.rpa.windows.a1) v3_5.getValue()).getClass();
                    com.yunke.rpa.windows.a1.a("准备翻转摄像头");
                    int v2_4 = v4_1.c("TextView").F("翻转").s(1500);
                    if (v2_4 == 0) {
                        v2_5 = 0;
                    } else {
                        int v2_6 = v2_4.parent();
                        if (v2_6 != 0) {
                            v2_6.click();
                        }
                        int v6_1 = new Object[0];
                        timber.log.Timber.a.a("点击翻转", v6_1);
                        v4_1.v(1500);
                        v2_5 = kotlin.l.a;
                    }
                    if (v2_5 == 0) {
                        if (p20 != null) {
                            p20.invoke("未找到翻转按钮");
                        }
                        return 0;
                    }
                }
                if (p19) {
                    int v2_13;
                    ((com.yunke.rpa.windows.a1) v3_5.getValue()).getClass();
                    com.yunke.rpa.windows.a1.a("编辑封面");
                    int v2_12 = v4_1.c("TextView").F("编辑封面").s(2000);
                    if (v2_12 == 0) {
                        v2_13 = 0;
                    } else {
                        int v2_14 = v2_12.parent();
                        if (v2_14 != 0) {
                            int v2_15 = v2_14.parent();
                            if (v2_15 != 0) {
                                v2_15.click();
                            }
                        }
                        int v6_3 = new Object[0];
                        timber.log.Timber.a.a("点击编辑封面", v6_3);
                        v4_1.v(1000);
                        v2_13 = kotlin.l.a;
                    }
                    if (v2_13 != 0) {
                        int v2_21;
                        int v2_20 = com.yunke.rpa.business.scripts.douyin.i.a(v4_1, "TextView", "选择封面", 2000);
                        if (v2_20 == 0) {
                            v2_21 = 0;
                        } else {
                            int v2_22 = v2_20.parent();
                            if (v2_22 != 0) {
                                v2_22.click();
                            }
                            int v6_9 = new Object[0];
                            timber.log.Timber.a.a("点击选择封面", v6_9);
                            v4_1.v(2000);
                            v2_21 = kotlin.l.a;
                        }
                        if (v2_21 != 0) {
                            ((com.yunke.rpa.windows.a1) v3_5.getValue()).getClass();
                            com.yunke.rpa.windows.a1.a("准备进入封面选择页");
                            if (v4_1.c("android.widget.TextView").G("访问照片、视频").s(2000) != null) {
                                int v2_30 = v4_1.c("android.widget.TextView").G("允许").s(1500);
                                if (v2_30 != 0) {
                                    v4_1.d(v2_30.unwrap());
                                    v4_1.v(1000);
                                }
                            }
                            int v2_34 = v4_1.c("android.support.v7.widget.RecyclerView").s(2000);
                            if ((v2_34 != 0) && (v2_34.childCount() >= 1)) {
                                com.yunke.rpa.model.UiObject v1_1;
                                int v2_35 = v2_34.child(1);
                                if (v2_35 == 0) {
                                    v1_1 = 0;
                                } else {
                                    v4_1.d(v2_35.unwrap());
                                    v4_1.v(3000);
                                    v1_1 = kotlin.l.a;
                                }
                                if (v1_1 != null) {
                                    com.yunke.rpa.model.UiObject v1_5;
                                    com.yunke.rpa.model.UiObject v1_4 = com.yunke.rpa.business.scripts.douyin.i.a(v4_1, "TextView", "完成", 1000);
                                    if (v1_4 == null) {
                                        v1_5 = 0;
                                    } else {
                                        v1_4.click();
                                        int v2_37 = new Object[0];
                                        timber.log.Timber.a.a("点击完成", v2_37);
                                        v4_1.v(1500);
                                        v1_5 = kotlin.l.a;
                                    }
                                    if (v1_5 != null) {
                                        com.yunke.rpa.model.UiObject v1_11;
                                        com.yunke.rpa.model.UiObject v1_10 = v4_1.c("ImageView").y("com.meituan.mliveanchor:id/btn_done").s(2000);
                                        if (v1_10 == null) {
                                            v1_11 = 0;
                                        } else {
                                            v1_10.click();
                                            int v2_39 = new Object[0];
                                            timber.log.Timber.a.a("点击裁剪完成", v2_39);
                                            v4_1.v(1500);
                                            v1_11 = kotlin.l.a;
                                        }
                                        if (v1_11 == null) {
                                            v4_1.e(1148518400, 1158651904);
                                            v4_1.v(2000);
                                        }
                                        if (v4_1.y("尽量使核心内容在").s(2000) == null) {
                                            if ((p17.length() <= 0) || (com.yunke.rpa.business.scripts.mt.d.c(p17))) {
                                                ((com.yunke.rpa.windows.a1) v3_5.getValue()).getClass();
                                                com.yunke.rpa.windows.a1.a("准备添加商品");
                                                if ((p18 != -1) && (!com.yunke.rpa.business.scripts.mt.e.a())) {
                                                    int v2_42 = new Object[0];
                                                    timber.log.Timber.a.r("添加商品失败", v2_42);
                                                }
                                                String v9_10;
                                                ((com.yunke.rpa.windows.a1) v3_5.getValue()).getClass();
                                                com.yunke.rpa.windows.a1.a("准备开始直播");
                                                com.yunke.rpa.model.UiObject v1_32 = v4_1.c("TextView").F("开始直播").L(1).s(5000);
                                                if (v1_32 == null) {
                                                    v9_10 = 0;
                                                } else {
                                                    com.yunke.rpa.model.UiObject v1_33 = v1_32.parent();
                                                    if (v1_33 != null) {
                                                        v1_33.click();
                                                    }
                                                    String v9_11 = new Object[0];
                                                    timber.log.Timber.a.a("点击开始直播", v9_11);
                                                    v4_1.v(5000);
                                                    v9_10 = kotlin.l.a;
                                                }
                                                if (v9_10 != null) {
                                                    android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.rpa.business.scripts.douyin.i.a(v4_1, "TextView", "直接开播", 2000);
                                                    if (v0_2 != null) {
                                                        android.view.accessibility.AccessibilityNodeInfo v0_3 = v0_2.parent();
                                                        if (v0_3 != null) {
                                                            v0_3.click();
                                                        }
                                                        com.yunke.rpa.model.UiObject v1_35 = new Object[0];
                                                        timber.log.Timber.a.a("点击直接开播", v1_35);
                                                        v4_1.v(3000);
                                                    }
                                                    v4_1.v(2000);
                                                    if (v4_1.x("直播开播协议").L(1).s(5000) != null) {
                                                        android.view.accessibility.AccessibilityNodeInfo v0_12 = v4_1.x("同意").L(1).s(1000);
                                                        if (v0_12 != null) {
                                                            int v2_47 = new Object[0];
                                                            timber.log.Timber.a.a("点击 直播开播协议", v2_47);
                                                            v4_1.d(v0_12.unwrap());
                                                        }
                                                    }
                                                    return 1;
                                                } else {
                                                    int v2_48 = new Object[0];
                                                    timber.log.Timber.a.a("未找到开始直播按钮", v2_48);
                                                    if (p20 != null) {
                                                        p20.invoke("未找到开始直播按钮");
                                                    }
                                                    return 0;
                                                }
                                            } else {
                                                if (p20 != null) {
                                                    p20.invoke("更新标题失败");
                                                }
                                                return 0;
                                            }
                                        } else {
                                            v4_1.b();
                                            v4_1.v(1000);
                                        }
                                    } else {
                                        int v2_49 = new Object[0];
                                        timber.log.Timber.a.a("未找到完成", v2_49);
                                        v4_1.v(1000);
                                    }
                                }
                            }
                        } else {
                            int v2_50 = new Object[0];
                            timber.log.Timber.a.a("未找到选择封面", v2_50);
                        }
                    } else {
                        int v2_18;
                        int v6_5 = com.yunke.rpa.business.scripts.douyin.i.a(v4_1, "TextView", "上传封面", 2000);
                        if (v6_5 == 0) {
                            v2_18 = 0;
                        } else {
                            int v6_6 = v6_5.parent();
                            if (v6_6 != 0) {
                                int v6_7 = v6_6.parent();
                                if (v6_7 != 0) {
                                    v6_7.click();
                                }
                            }
                            String v9_1 = new Object[0];
                            timber.log.Timber.a.a("上传封面", v9_1);
                            v4_1.v(1000);
                            v2_18 = kotlin.l.a;
                        }
                        if (v2_18 != 0) {
                        } else {
                            int v2_51 = new Object[0];
                            timber.log.Timber.a.a("未找到编辑封面", v2_51);
                        }
                    }
                    if (p20 != null) {
                        p20.invoke("更新封面失败");
                    }
                    return 0;
                }
            } else {
                if (p20 != null) {
                    p20.invoke("未找到开播按钮");
                }
                return 0;
            }
        } else {
            if (p20 != null) {
                p20.invoke("未找到开播按钮");
            }
            return 0;
        }
    }

    public static boolean f(String p14, String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "content");
        if (!com.yunke.rpa.business.scripts.mt.b.c) {
            if (!com.yunke.rpa.business.scripts.mt.b.d) {
                com.yunke.rpa.model.UiObject v3_2;
                com.yunke.rpa.business.scripts.mt.b.e = 1;
                com.yunke.rpa.util.By v2 = com.yunke.rpa.util.By.a;
                com.yunke.rpa.model.UiObject v3_1 = com.yunke.rpa.business.scripts.douyin.i.a(v2, "android.widget.TextView", "更多", 2000);
                kotlin.l v12 = 0;
                if (v3_1 == null) {
                    v3_2 = 0;
                } else {
                    v2.d(v3_1.unwrap());
                    v2.v(2000);
                    v3_2 = kotlin.l.a;
                }
                if (v3_2 != null) {
                    com.yunke.rpa.model.UiObject v3_14;
                    com.yunke.rpa.model.UiObject v3_4 = com.yunke.rpa.business.scripts.c.c;
                    String v5_0 = com.yunke.rpa.business.scripts.c.b;
                    v2.u((((Number) v3_4.getValue()).intValue() / 2), (((Number) v5_0.getValue()).intValue() + -300), (((Number) v3_4.getValue()).intValue() / 2), ((((Number) v5_0.getValue()).intValue() / 2) + -300), 500);
                    v2.v(1000);
                    com.yunke.rpa.model.UiObject v3_13 = v2.c("android.widget.TextView").F("评论").s(2000);
                    if (v3_13 == null) {
                        v3_14 = 0;
                    } else {
                        v2.d(v3_13.unwrap());
                        v2.v(2000);
                        v3_14 = kotlin.l.a;
                    }
                    if (v3_14 != null) {
                        timber.log.Timber$a v14_1;
                        com.yunke.rpa.model.UiObject v3_19 = v2.c("android.widget.EditText").G("说点什么").s(2000);
                        if (v3_19 == null) {
                            v14_1 = 0;
                        } else {
                            if ((p15 != null) && ((p15.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(p15, "null")))) {
                                StringBuilder v4_11 = new StringBuilder();
                                v4_11.append("@");
                                v4_11.append(p15);
                                v4_11.append(" ");
                                v4_11.append(p14);
                                p14 = v4_11.toString();
                            }
                            v3_19.setText(p14);
                            v2.v(2000);
                            v14_1 = kotlin.l.a;
                        }
                        if (v14_1 != null) {
                            timber.log.Timber$a v14_3 = com.yunke.rpa.business.scripts.douyin.i.a(v2, "android.widget.TextView", "发送", 2000);
                            if (v14_3 != null) {
                                v2.d(v14_3.unwrap());
                                v2.v(2000);
                                v12 = kotlin.l.a;
                            }
                            if (v12 != null) {
                                com.yunke.rpa.business.scripts.mt.b.e = 0;
                                return 1;
                            } else {
                                Object[] v15_1 = new Object[0];
                                timber.log.Timber.a.r("未找到 发送", v15_1);
                                com.yunke.rpa.business.scripts.mt.b.e = 0;
                                return 0;
                            }
                        } else {
                            Object[] v15_2 = new Object[0];
                            timber.log.Timber.a.r("未找到 说点什么", v15_2);
                            com.yunke.rpa.business.scripts.mt.b.e = 0;
                            return 0;
                        }
                    } else {
                        Object[] v15_3 = new Object[0];
                        timber.log.Timber.a.r("未找到 评论", v15_3);
                        com.yunke.rpa.business.scripts.mt.b.e = 0;
                        return 0;
                    }
                } else {
                    Object[] v15_4 = new Object[0];
                    timber.log.Timber.a.r("未找到 更多", v15_4);
                    com.yunke.rpa.business.scripts.mt.b.e = 0;
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final Object a(kotlin.coroutines.jvm.internal.ContinuationImpl p17)
    {
        String v1_1;
        if (!(p17 instanceof com.yunke.rpa.business.scripts.mt.MTProScript$findMessage$1)) {
            v1_1 = new com.yunke.rpa.business.scripts.mt.MTProScript$findMessage$1(this, p17);
        } else {
            v1_1 = ((com.yunke.rpa.business.scripts.mt.MTProScript$findMessage$1) p17);
            Object v2_3 = ((com.yunke.rpa.business.scripts.mt.MTProScript$findMessage$1) p17).label;
            if ((v2_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.mt.MTProScript$findMessage$1) p17).label = (v2_3 - -2147483648);
            }
        }
        int v16_1;
        int v3_10;
        java.util.ArrayList v7_7;
        kotlin.l v8_2;
        Object v0_6 = v1_1.result;
        Object v2_2 = kotlin.coroutines.intrinsics.a.e();
        int v3_0 = v1_1.label;
        kotlin.Triple v4_0 = -1;
        if (v3_0 == 0) {
            kotlin.e.b(v0_6);
            if ((!com.yunke.rpa.business.scripts.mt.b.c) && ((com.yunke.rpa.business.scripts.mt.b.b) && (!com.yunke.rpa.business.scripts.mt.b.d))) {
                Object v0_18 = com.yunke.rpa.util.By.a.c("android.widget.ScrollView").c(20, 500, ((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue(), ((Number) com.yunke.rpa.business.scripts.c.b.getValue()).intValue());
                v1_1.label = 1;
                v0_6 = v0_18.v(1000, v1_1);
                if (v0_6 != v2_2) {
                    Object v0_20 = ((com.yunke.rpa.model.UiObject) v0_6);
                    if (v0_20 != null) {
                        if (v0_20.childCount() != 0) {
                            v7_7 = new java.util.ArrayList();
                            v3_10 = (v0_20.getChildCount() - 1);
                            v8_2 = v0_20;
                            if ((v4_0 < v3_10) && (v7_7.size() < 10)) {
                                Object v0_26 = v8_2.child(v3_10);
                                if ((v0_26 != null) && (v0_26.childCount() != 0)) {
                                    Object v0_1 = v0_26.child((v0_26.childCount() - 1));
                                    if (v0_1 != null) {
                                        Object v0_2 = v0_1.find(com.yunke.rpa.util.By.a.c("TextView"));
                                        if ((v0_2 != null) && ((!v0_2.isEmpty()) && (v0_2.size() <= 2))) {
                                            Object v0_3;
                                            String v12 = 0;
                                            if (v0_2.size() != 1) {
                                                if (v0_2.size() != 2) {
                                                    v0_3 = "";
                                                } else {
                                                    v12 = ((com.yunke.rpa.model.UiObject) v0_2.get(1)).text();
                                                    v0_3 = ((com.yunke.rpa.model.UiObject) v0_2.get(0)).text();
                                                }
                                            } else {
                                                v0_3 = ((com.yunke.rpa.model.UiObject) v0_2.get(0)).text();
                                            }
                                            if (v0_3.length() != 0) {
                                                if (!v7_7.contains(v0_3)) {
                                                    v7_7.add(0, v0_3);
                                                }
                                                String v10_3 = kotlin.text.StringsKt__StringsKt.m0(kotlin.text.StringsKt__StringsKt.P0(v0_3, ": ", ""), "0");
                                                long v9_13 = kotlin.text.StringsKt__StringsKt.I0(v0_3, ": ", v0_3);
                                                StringBuilder v13_1 = timber.log.Timber.a;
                                                String v14_1 = new StringBuilder();
                                                v14_1.append("弹幕：");
                                                v14_1.append(v0_3);
                                                v14_1.append(", nickName = ");
                                                v14_1.append(v10_3);
                                                v14_1.append(", comment = ");
                                                v14_1.append(v9_13);
                                                v14_1.append(", userFlag=");
                                                v14_1.append(v12);
                                                int v15_4 = new Object[0];
                                                v13_1.a(v14_1.toString(), v15_4);
                                                String v14_3 = com.yunke.rpa.business.scripts.mt.b.i;
                                                v16_1 = v4_0;
                                                if (v14_3.size() >= 100) {
                                                    v14_3.removeFirst();
                                                }
                                                if (!v14_3.contains(v0_3)) {
                                                    v14_3.addLast(v0_3);
                                                    kotlin.Triple v4_4 = v13_1.v("MT");
                                                    StringBuilder v13_3 = new StringBuilder();
                                                    v13_3.append("收到新评论：");
                                                    v13_3.append(v0_3);
                                                    Object[] v11_1 = new Object[0];
                                                    v4_4.k(v13_3.toString(), v11_1);
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v9_13, "content");
                                                    com.yunke.rpa.business.scripts.mt.f.a.setValue(new kotlin.Triple(v9_13, v10_3, v12));
                                                    v1_1.L$0 = v8_2;
                                                    v1_1.L$1 = v7_7;
                                                    v1_1.I$0 = v3_10;
                                                    v1_1.label = 2;
                                                    if (kotlinx.coroutines.DelayKt.b(500, v1_1) == v2_2) {
                                                        return v2_2;
                                                    } else {
                                                        v3_10--;
                                                        v4_0 = v16_1;
                                                    }
                                                }
                                            } else {
                                                v16_1 = v4_0;
                                            }
                                        }
                                    }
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
            if (v3_0 == 1) {
                kotlin.e.b(v0_6);
            } else {
                if (v3_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v3_10 = v1_1.I$0;
                    v7_7 = ((java.util.List) v1_1.L$1);
                    v8_2 = ((com.yunke.rpa.model.UiObject) v1_1.L$0);
                    kotlin.e.b(v0_6);
                }
            }
        }
        return kotlin.l.a;
    }
}
