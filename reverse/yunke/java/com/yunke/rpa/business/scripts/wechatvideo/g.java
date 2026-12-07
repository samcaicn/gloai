package com.yunke.rpa.business.scripts.wechatvideo;
public abstract class g {
    public static boolean a;
    public static boolean b;
    public static boolean c;
    public static boolean d;
    public static Long e;
    public static String f;
    public static final kotlin.collections.ArrayDeque g;
    public static String h;
    public static long i;

    static g()
    {
        com.yunke.rpa.business.scripts.wechatvideo.g.g = new kotlin.collections.ArrayDeque();
        return;
    }

    public static void a()
    {
        if ((System.currentTimeMillis() - com.yunke.rpa.business.scripts.wechatvideo.g.i) >= 1000) {
            com.yunke.rpa.business.scripts.wechatvideo.g.i = System.currentTimeMillis();
            String v0_1 = com.yunke.rpa.util.ByAuto.a;
            kotlinx.coroutines.flow.q v1_4 = v0_1.j("通过").H("进入").s(1000);
            if (v1_4 != null) {
                kotlinx.coroutines.flow.q v1_5 = v1_4.toAuto();
                if (v1_5 != null) {
                    String v0_13 = timber.log.Timber.a;
                    String v2_16 = v1_5.text();
                    Object[] v3_6 = new StringBuilder();
                    v3_6.append("弹幕1：");
                    v3_6.append(v2_16);
                    Object[] v3_7 = new Object[0];
                    v0_13.a(v3_6.toString(), v3_7);
                    if (!kotlin.text.t.F(v1_5.text(), "主播", 0, 2, 0)) {
                        kotlinx.coroutines.flow.q v1_0 = v1_5.text();
                        if ((v1_0 != null) && ((v1_0.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, com.yunke.rpa.business.scripts.wechatvideo.g.h)))) {
                            com.yunke.rpa.business.scripts.wechatvideo.g.h = v1_0;
                            String v2_5 = new StringBuilder();
                            v2_5.append("弹幕：");
                            v2_5.append(v1_0);
                            Object[] v3_0 = new Object[0];
                            v0_13.a(v2_5.toString(), v3_0);
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_0, "content");
                            com.yunke.rpa.business.scripts.wechatvideo.d.a.setValue(v1_0);
                            return;
                        } else {
                            return;
                        }
                    }
                }
            }
            String v0_5 = v0_1.j(" 来了").s(1000);
            if (v0_5 != null) {
                String v0_6 = v0_5.toAuto();
                if (v0_6 != null) {
                    kotlinx.coroutines.flow.q v1_7 = timber.log.Timber.a;
                    String v2_9 = v0_6.text();
                    Object[] v3_2 = new StringBuilder();
                    v3_2.append("弹幕2：");
                    v3_2.append(v2_9);
                    Object[] v3_3 = new Object[0];
                    v1_7.a(v3_2.toString(), v3_3);
                    if (!kotlin.text.t.F(v0_6.text(), "主播", 0, 2, 0)) {
                        String v10_1 = v0_6.text();
                        if ((v10_1 != null) && ((v10_1.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v10_1, com.yunke.rpa.business.scripts.wechatvideo.g.h)))) {
                            String v0_11 = kotlin.text.StringsKt__StringsKt.s0(v10_1, "来了", "", 0, 4, 0);
                            com.yunke.rpa.business.scripts.wechatvideo.g.h = v0_11;
                            String v2_14 = new StringBuilder();
                            v2_14.append("弹幕：");
                            v2_14.append(v0_11);
                            Object[] v3_4 = new Object[0];
                            v1_7.a(v2_14.toString(), v3_4);
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_11, "content");
                            com.yunke.rpa.business.scripts.wechatvideo.d.a.setValue(v0_11);
                        }
                    }
                }
            }
        }
        return;
    }

    public static void b(long p28, String p30)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "liveTaskId");
        kotlin.jvm.internal.Ref$ObjectRef v0_3 = timber.log.Timber.a;
        kotlin.l v1_57 = v0_3.v("DY");
        kotlin.text.Regex v3_29 = new StringBuilder();
        v3_29.append("hasCapturedEndLiveData:");
        v3_29.append(com.yunke.rpa.business.scripts.wechatvideo.g.d);
        int v5_2 = new Object[0];
        v1_57.a(v3_29.toString(), v5_2);
        if (!com.yunke.rpa.business.scripts.wechatvideo.g.d) {
            kotlinx.coroutines.m0 v2_8;
            kotlin.l v1_6 = com.yunke.rpa.util.ByAuto.a;
            kotlinx.coroutines.m0 v2_7 = v1_6.b("TextView").F("直播已结束").s(20000);
            if (v2_7 == null) {
                v2_8 = 0;
            } else {
                v2_8 = v2_7.toAuto();
            }
            int v6_29;
            if (v2_8 == null) {
                v6_29 = 0;
            } else {
                v6_29 = v2_8.bounds();
            }
            timber.log.Timber$a v7_4;
            if (v2_8 == null) {
                v7_4 = 0;
            } else {
                v7_4 = v2_8.getText();
            }
            int v8_4 = new StringBuilder();
            v8_4.append("ylNode=");
            v8_4.append(v6_29);
            v8_4.append("--");
            v8_4.append(v7_4);
            timber.log.Timber$a v7_8 = new Object[0];
            v0_3.a(v8_4.toString(), v7_8);
            if (v2_8 != null) {
                v1_6.h(2000);
                kotlinx.coroutines.m0 v2_13 = v1_6.j("回放生成后将展示在个人主页").s(2000);
                if ((v2_13 != null) && (v2_13.toAuto() != null)) {
                    kotlinx.coroutines.m0 v2_21;
                    kotlinx.coroutines.m0 v2_15 = new Object[0];
                    v0_3.a("", v2_15);
                    kotlinx.coroutines.m0 v2_19 = v1_6.i("生成").s(2000);
                    if ((v2_19 == null) || (v2_19.toAuto() == null)) {
                        v2_21 = 0;
                    } else {
                        v1_6.a();
                        kotlinx.coroutines.m0 v2_22 = new Object[0];
                        v0_3.a("点击 生成", v2_22);
                        v1_6.h(4000);
                        v2_21 = kotlin.l.a;
                    }
                    if (v2_21 == null) {
                        kotlinx.coroutines.m0 v2_23 = new Object[0];
                        v0_3.a("未找到 生成", v2_23);
                    }
                }
                int v12_4;
                com.yunke.rpa.business.scripts.wechatvideo.g.a = 0;
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
                com.yunke.live.YKLiveService.Companion.getInstance().stopCurrentLive();
                kotlinx.coroutines.m0 v2_0 = new Object[0];
                v0_3.a("触发直播结束页面", v2_0);
                kotlin.jvm.internal.Ref$ObjectRef v0_2 = new kotlin.jvm.internal.Ref$ObjectRef();
                kotlinx.coroutines.m0 v2_2 = new kotlin.jvm.internal.Ref$ObjectRef();
                int v8_2 = new kotlin.jvm.internal.Ref$ObjectRef();
                com.yunke.rpa.business.scripts.wechatvideo.WechatVideoScript$captureLiveData$1$6 v9_1 = new kotlin.jvm.internal.Ref$ObjectRef();
                kotlin.jvm.internal.Ref$ObjectRef v10_1 = new kotlin.jvm.internal.Ref$ObjectRef();
                kotlin.l v11_1 = new kotlin.jvm.internal.Ref$ObjectRef();
                int v12_2 = v1_6.k("直播时长").s(1000);
                if (v12_2 == 0) {
                    v12_4 = 0;
                } else {
                    int v12_3 = v12_2.toAuto();
                    if (v12_3 == 0) {
                    } else {
                        kotlin.jvm.internal.Ref$ObjectRef v15_0 = v12_3.text();
                        if (v15_0.length() <= 0) {
                            v12_4 = 0;
                        } else {
                            v12_4 = kotlin.text.t.B(v15_0, "直播时长 ", "", 0, 4, 0);
                        }
                    }
                }
                int v6_1 = v1_6.i("观众总数").s(1000);
                kotlin.jvm.internal.Ref$ObjectRef v21_0 = v12_4;
                if (v6_1 != 0) {
                    int v6_2 = v6_1.toAuto();
                    if (v6_2 != 0) {
                        int v6_3 = v6_2.parent();
                        if (v6_3 != 0) {
                            int v6_4 = v6_3.toAuto();
                            if (v6_4 != 0) {
                                kotlin.l v1_1 = v6_4.find(v1_6.b("android.widget.TextView"));
                                if (v1_1 != null) {
                                    int v6_6 = new java.util.ArrayList(kotlin.collections.p.t(v1_1, 10));
                                    kotlin.l v1_2 = v1_1.iterator();
                                    while (v1_2.hasNext()) {
                                        v6_6.add(((com.yunke.rpa.model.UiObject) v1_2.next()).toAuto());
                                    }
                                    int v12_8 = v6_6.size();
                                    int v14_1 = new java.util.ArrayList(kotlin.collections.p.t(v6_6, 10));
                                    kotlin.text.Regex v3_2 = v6_6.size();
                                    Object[] v13_2 = 0;
                                    while (v13_2 < v3_2) {
                                        int v26_1 = v6_6.get(v13_2);
                                        v13_2++;
                                        int v27 = v3_2;
                                        v14_1.add(((com.yunke.rpa.model.UiObjectByAuto) v26_1).text());
                                        v3_2 = v27;
                                    }
                                    kotlin.text.Regex v3_4 = new StringBuilder();
                                    v3_4.append("触发直播结束页面 观众总数区域 size=");
                                    v3_4.append(v12_8);
                                    v3_4.append(" texts=");
                                    v3_4.append(v14_1);
                                    Object[] v13_4 = new Object[0];
                                    timber.log.Timber.a.a(v3_4.toString(), v13_4);
                                    if (v6_6.size() >= 2) {
                                        kotlin.l v1_8 = ((com.yunke.rpa.model.UiObjectByAuto) v6_6.get(1)).text();
                                        v0_2.element = v1_8;
                                        int v6_8 = new StringBuilder();
                                        v6_8.append("触发直播结束页面 观众总数=");
                                        v6_8.append(v1_8);
                                        int v6_9 = new Object[0];
                                        timber.log.Timber.a.a(v6_8.toString(), v6_9);
                                    }
                                    kotlin.l v1_12 = com.yunke.rpa.util.ByAuto.a.k("最高在线").s(1000);
                                    if (v1_12 != null) {
                                        kotlin.l v1_13 = v1_12.toAuto();
                                        if (v1_13 != null) {
                                            int v6_10 = v1_13.text();
                                            int v12_14 = new StringBuilder();
                                            v12_14.append("触发直播结束页面 观众子信息=");
                                            v12_14.append(v6_10);
                                            Object[] v13_6 = new Object[0];
                                            timber.log.Timber.a.a(v12_14.toString(), v13_6);
                                            kotlin.text.Regex v3_14 = kotlin.text.Regex.find$default(new kotlin.text.Regex("新增关注(\\d+)人"), v1_13.text(), 0, 2, 0);
                                            if (v3_14 != null) {
                                                v8_2.element = v3_14.a().get(1);
                                            }
                                            kotlin.l v1_15 = kotlin.text.Regex.find$default(new kotlin.text.Regex("最高在线(\\d+)人"), v1_13.text(), 0, 2, 0);
                                            if (v1_15 != null) {
                                                v9_1.element = v1_15.a().get(1);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                kotlin.l v1_18 = com.yunke.rpa.util.ByAuto.a;
                int v6_18 = v1_18.i("点赞次数").s(1000);
                if (v6_18 != 0) {
                    int v6_19 = v6_18.toAuto();
                    if (v6_19 != 0) {
                        int v6_20 = v6_19.parent();
                        if (v6_20 != 0) {
                            int v6_21 = v6_20.toAuto();
                            if (v6_21 != 0) {
                                kotlin.l v1_20 = v6_21.find(v1_18.b("android.widget.TextView"));
                                if (v1_20 != null) {
                                    int v5_7 = new java.util.ArrayList(kotlin.collections.p.t(v1_20, 10));
                                    kotlin.l v1_21 = v1_20.iterator();
                                    while (v1_21.hasNext()) {
                                        v5_7.add(((com.yunke.rpa.model.UiObject) v1_21.next()).toAuto());
                                    }
                                    int v6_24 = v5_7.size();
                                    Object[] v13_11 = new java.util.ArrayList(kotlin.collections.p.t(v5_7, 10));
                                    int v14_6 = v5_7.size();
                                    kotlin.text.Regex v4_1 = 0;
                                    while (v4_1 < v14_6) {
                                        int v26_0 = (v4_1 + 1);
                                        v13_11.add(((com.yunke.rpa.model.UiObjectByAuto) v5_7.get(v4_1)).text());
                                        v4_1 = v26_0;
                                    }
                                    kotlin.text.Regex v4_3 = new StringBuilder();
                                    v4_3.append("触发直播结束页面 点赞次数区域 size=");
                                    v4_3.append(v6_24);
                                    v4_3.append(" texts=");
                                    v4_3.append(v13_11);
                                    timber.log.Timber$a v7_1 = new Object[0];
                                    timber.log.Timber.a.a(v4_3.toString(), v7_1);
                                    if (v5_7.size() >= 2) {
                                        kotlin.l v1_26 = ((com.yunke.rpa.model.UiObjectByAuto) v5_7.get(1)).text();
                                        v2_2.element = v1_26;
                                        int v5_9 = new StringBuilder();
                                        v5_9.append("触发直播结束页面 点赞次数=");
                                        v5_9.append(v1_26);
                                        int v5_10 = new Object[0];
                                        timber.log.Timber.a.a(v5_9.toString(), v5_10);
                                    }
                                    kotlin.l v1_30 = com.yunke.rpa.util.ByAuto.a.k("评论次数").s(1000);
                                    if (v1_30 != null) {
                                        kotlin.l v1_31 = v1_30.toAuto();
                                        if (v1_31 != null) {
                                            int v5_11 = v1_31.text();
                                            int v6_31 = new StringBuilder();
                                            v6_31.append("触发直播结束页面 点赞次数子信息=");
                                            v6_31.append(v5_11);
                                            timber.log.Timber$a v7_3 = new Object[0];
                                            timber.log.Timber.a.a(v6_31.toString(), v7_3);
                                            kotlin.text.Regex v4_10 = kotlin.text.Regex.find$default(new kotlin.text.Regex("评论次数(\\d+)次"), v1_31.text(), 0, 2, 0);
                                            if (v4_10 != null) {
                                                v10_1.element = v4_10.a().get(1);
                                            }
                                            kotlin.l v1_34 = kotlin.text.Regex.find$default(new kotlin.text.Regex("分享次数(\\d+)次"), v1_31.text(), 0, 2, 0);
                                            if (v1_34 != null) {
                                                v11_1.element = v1_34.a().get(1);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                int v5_20;
                kotlin.l v16_1;
                int v6_38;
                kotlin.l v1_40 = ((String) kotlinx.coroutines.g.d(0, new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoScript$captureLiveData$1$basicDataUrl$1(0), 1, 0));
                if (!com.yunke.api.home.h.a.a()) {
                    v16_1 = v1_40;
                    v6_38 = 1;
                    v5_20 = 0;
                } else {
                    kotlin.text.Regex v4_17 = com.yunke.rpa.util.ByAuto.a;
                    int v5_18 = v4_17.i("数据详情").s(2000);
                    if (v5_18 == 0) {
                    } else {
                        int v5_19 = v5_18.toAuto();
                        if (v5_19 == 0) {
                        } else {
                            v5_19.clicks();
                            v4_17.h(3000);
                            kotlin.text.Regex v4_19 = v4_17.e("数据概览").s(3000);
                            if (v4_19 == null) {
                                v16_1 = v1_40;
                            } else {
                                kotlin.text.Regex v4_20 = v4_19.toAuto();
                                if (v4_20 == null) {
                                } else {
                                    int v14_12;
                                    timber.log.Timber$a v7_6 = new Object[0];
                                    timber.log.Timber.a.a("进入数据详情页", v7_6);
                                    kotlin.text.Regex v4_21 = v4_20.parent();
                                    if (v4_21 == null) {
                                        v14_12 = 0;
                                    } else {
                                        v14_12 = v4_21.toAuto();
                                    }
                                    if (v14_12 != 0) {
                                        kotlin.text.Regex v4_22 = v14_12.childCount();
                                        int v5_23 = 0;
                                        while (v5_23 < v4_22) {
                                            kotlin.l v16_5;
                                            int v6_45 = v14_12.child(v5_23);
                                            if (v6_45 == 0) {
                                                v16_5 = v1_40;
                                            } else {
                                                int v6_46 = v6_45.toAuto();
                                                if (v6_46 == 0) {
                                                } else {
                                                    int v6_47 = v6_46.desc();
                                                    if (v6_47 != 0) {
                                                        timber.log.Timber$a v7_9 = v6_47.hashCode();
                                                        if (v7_9 == 797994819) {
                                                            v16_5 = v1_40;
                                                            if (v6_47.equals("新增关注")) {
                                                                kotlin.l v1_51 = v14_12.child((v5_23 + 2));
                                                                if (v1_51 != null) {
                                                                    kotlin.l v1_52 = v1_51.toAuto();
                                                                    if (v1_52 != null) {
                                                                        kotlin.l v1_53 = v1_52.desc();
                                                                        if (v1_53 != null) {
                                                                            v8_2.element = v1_53;
                                                                            timber.log.Timber$a v7_11 = new StringBuilder();
                                                                            v7_11.append("数据详情 新增关注=");
                                                                            v7_11.append(v1_53);
                                                                            Object[] v13_20 = new Object[0];
                                                                            timber.log.Timber.a.a(v7_11.toString(), v13_20);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            if (v7_9 == 895333620) {
                                                                v16_5 = v1_40;
                                                                if (v6_47.equals("点赞次数")) {
                                                                    kotlin.l v1_58 = v14_12.child((v5_23 + 2));
                                                                    if (v1_58 != null) {
                                                                        kotlin.l v1_59 = v1_58.toAuto();
                                                                        if (v1_59 != null) {
                                                                            kotlin.l v1_60 = v1_59.desc();
                                                                            if (v1_60 != null) {
                                                                                v2_2.element = v1_60;
                                                                                timber.log.Timber$a v7_14 = new StringBuilder();
                                                                                v7_14.append("数据详情 点赞次数=");
                                                                                v7_14.append(v1_60);
                                                                                Object[] v13_23 = new Object[0];
                                                                                timber.log.Timber.a.a(v7_14.toString(), v13_23);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                if (v7_9 == 1070856426) {
                                                                    v16_5 = v1_40;
                                                                    if (v6_47.equals("观众总数")) {
                                                                        kotlin.l v1_64 = v14_12.child((v5_23 + 2));
                                                                        if (v1_64 != null) {
                                                                            kotlin.l v1_65 = v1_64.toAuto();
                                                                            if (v1_65 != null) {
                                                                                kotlin.l v1_66 = v1_65.desc();
                                                                                if (v1_66 != null) {
                                                                                    v0_2.element = v1_66;
                                                                                    timber.log.Timber$a v7_17 = new StringBuilder();
                                                                                    v7_17.append("数据详情 观众总数=");
                                                                                    v7_17.append(v1_66);
                                                                                    Object[] v13_26 = new Object[0];
                                                                                    timber.log.Timber.a.a(v7_17.toString(), v13_26);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    if ((v7_9 == 1101173093) && (v6_47.equals("评论次数"))) {
                                                                        int v6_54 = v14_12.child((v5_23 + 2));
                                                                        if (v6_54 == 0) {
                                                                        } else {
                                                                            int v6_55 = v6_54.toAuto();
                                                                            if (v6_55 == 0) {
                                                                            } else {
                                                                                int v6_56 = v6_55.desc();
                                                                                if (v6_56 == 0) {
                                                                                } else {
                                                                                    v10_1.element = v6_56;
                                                                                    Object[] v13_29 = new StringBuilder();
                                                                                    v16_5 = v1_40;
                                                                                    v13_29.append("数据详情 评论次数=");
                                                                                    v13_29.append(v6_56);
                                                                                    Object[] v13_30 = new Object[0];
                                                                                    timber.log.Timber.a.a(v13_29.toString(), v13_30);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            v5_23++;
                                            v1_40 = v16_5;
                                        }
                                    }
                                    v16_1 = v1_40;
                                }
                            }
                            v6_38 = 1;
                            v5_20 = kotlinx.coroutines.g.d(0, new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoScript$captureLiveData$1$5$2(0), 1, 0);
                            kotlin.l v1_43 = com.yunke.rpa.util.ByAuto.a;
                            v1_43.a();
                            v1_43.h(1000);
                        }
                    }
                }
                kotlin.l v1_45 = kotlin.collections.o.o(new String[] {v16_1, v16_1}));
                kotlin.text.Regex v3_21 = ((CharSequence) v5_20);
                if ((v3_21 != null) && (v3_21.length() != 0)) {
                    v1_45.add(v5_20);
                }
                com.yunke.rpa.model.UiObjectByAuto v25_0 = v6_38;
                kotlin.jvm.internal.Ref$ObjectRef v23 = v11_1;
                java.util.List v24 = v1_45;
                kotlin.jvm.internal.Ref$ObjectRef v21_1 = v9_1;
                kotlin.jvm.internal.Ref$ObjectRef v22_1 = v10_1;
                String v20_2 = v8_2;
                kotlin.l v19_2 = v2_2;
                kotlin.l v1_47 = new com.yunke.rpa.model.db.EndLiveEntity(p28, p30, ((String) v8_2.element), v21_0, 0, 0, ((String) v0_2.element), ((String) v2_2.element), 0, 0, 0, 0, 0, 0, 16176, 0);
                com.yunke.rpa.business.scripts.wechatvideo.g.d = v25_0;
                kotlinx.coroutines.m0 v2_10 = com.yunke.base.app.AppScopeKt.b();
                int v5_26 = new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoScript$captureLiveData$1$6;
                v5_26(v0_2, v19_2, v20_2, v22_1, v21_1, v23, v24, v1_47, 0);
                kotlinx.coroutines.g.b(v2_10, 0, 0, v5_26, 3, 0);
            }
        }
        return;
    }

    public static void c(j4.a p10, j4.a p11, j4.p p12)
    {
        if ((!com.yunke.rpa.business.scripts.wechatvideo.g.c) && (com.yunke.rpa.business.scripts.wechatvideo.g.a)) {
            kotlinx.coroutines.m0 v3;
            if (com.yunke.api.home.h.a.a()) {
                com.yunke.rpa.business.scripts.wechatvideo.g.c = 1;
                com.yunke.rpa.business.d.a();
                v3 = 0;
                int v5_2 = com.yunke.rpa.util.d.c(com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.b);
                long v6_3 = new StringBuilder();
                v6_3.append("stopLive------- AccessibilityService state=");
                v6_3.append(v5_2);
                long v6_4 = new Object[0];
                timber.log.Timber.a.k(v6_3.toString(), v6_4);
                int v4_0 = 5;
                while ((v4_0 > 0) && (com.yunke.rpa.business.scripts.wechatvideo.g.a)) {
                    long v6_8;
                    int v5_5 = com.yunke.rpa.util.ByAuto.a;
                    long v6_7 = v5_5.f("com.tencent.mm:id/igx").s(2000);
                    if (v6_7 == 0) {
                        v6_8 = 0;
                    } else {
                        v6_8 = v6_7.toAuto();
                    }
                    if (v6_8 == 0) {
                        v5_5.d(((float) (((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue() - 15)), 1126825984);
                    } else {
                        v5_5.c(v6_8.unwrap());
                    }
                    int v5_9;
                    v5_5.h(2000);
                    int v5_8 = com.yunke.rpa.util.BySelector.t(v5_5.i("结束").h(1), 0, 1, 0);
                    if (v5_8 == 0) {
                        v5_9 = 0;
                    } else {
                        v5_9 = v5_8.toAuto();
                    }
                    if (v5_9 != 0) {
                        String v12_3 = v5_9.click();
                        Object[] v0_7 = new StringBuilder();
                        v0_7.append("结束直播 点击关闭  click=");
                        v0_7.append(v12_3);
                        v0_7.append("  ");
                        Object[] v0_8 = new Object[0];
                        timber.log.Timber.a.a(v0_7.toString(), v0_8);
                        com.yunke.rpa.business.scripts.wechatvideo.g.a = 0;
                        com.yunke.rpa.business.d.h();
                        com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                        if (p11 != null) {
                            p11.invoke();
                        }
                        com.yunke.rpa.business.scripts.wechatvideo.g.c = 0;
                        long v10_3 = com.yunke.rpa.business.scripts.wechatvideo.g.e;
                        if ((v10_3 != 0) && (com.yunke.rpa.business.scripts.wechatvideo.g.f != null)) {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v10_3);
                            long v10_4 = v10_3.longValue();
                            String v12_1 = com.yunke.rpa.business.scripts.wechatvideo.g.f;
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v12_1);
                            com.yunke.rpa.business.scripts.wechatvideo.g.b(v10_4, v12_1);
                        }
                    } else {
                        v4_0--;
                        if (p10 != 0) {
                            p10.invoke();
                        }
                    }
                }
                com.yunke.rpa.business.scripts.wechatvideo.g.a = 0;
                com.yunke.rpa.business.d.h();
                com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                long v10_9 = timber.log.Timber.a;
                String v11_3 = new Object[0];
                v10_9.r("关播失败", v11_3);
                if (p12 != null) {
                    p12.invoke("com.tencent.mm", "关播失败");
                }
                String v11_5 = new Object[0];
                v10_9.r("关播失败", v11_5);
                com.yunke.rpa.business.scripts.wechatvideo.g.c = 0;
                return;
            } else {
                if (com.yunke.rpa.business.scripts.wechatvideo.g.f != null) {
                    v3 = com.yunke.base.app.AppScopeKt.b();
                    kotlinx.coroutines.g.b(v3, 0, 0, new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoScript$stopLive$1(0), 3, 0);
                }
                if (p11 != null) {
                    p11.invoke();
                    return;
                }
            }
        }
        return;
    }

    public static boolean d(String p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "content");
        if (!com.yunke.rpa.business.scripts.wechatvideo.g.c) {
            Object[] v4_5;
            com.yunke.rpa.business.scripts.wechatvideo.g.b = 1;
            long v2_1 = com.yunke.rpa.util.ByAuto.a;
            Object[] v4_3 = v2_1.b("TextView").F("聊一聊").L(1).s(1000);
            kotlin.l v7 = 0;
            if (v4_3 == null) {
                v4_5 = 0;
            } else {
                Object[] v4_4 = v4_3.toAuto();
                if (v4_4 == null) {
                } else {
                    StringBuilder v9_1 = timber.log.Timber.a.v("WX");
                    String v10_0 = v4_4.text();
                    Object[] v11_1 = new StringBuilder();
                    v11_1.append("点击 ");
                    v11_1.append(v10_0);
                    Object[] v11_2 = new Object[0];
                    v9_1.a(v11_1.toString(), v11_2);
                    v4_4.clicks();
                    v2_1.h(1000);
                    v4_5 = kotlin.l.a;
                }
            }
            if (v4_5 != null) {
                timber.log.Timber$a v13_10;
                Object[] v4_9 = v2_1.b("EditText").L(1).s(1000);
                if (v4_9 == null) {
                    v13_10 = 0;
                } else {
                    Object[] v4_10 = v4_9.toAuto();
                    if (v4_10 == null) {
                    } else {
                        v4_10.click();
                        if ((p14 != null) && ((p14.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(p14, "null")))) {
                            StringBuilder v9_6 = new StringBuilder();
                            v9_6.append("@");
                            v9_6.append(p14);
                            v9_6.append(" ");
                            v9_6.append(p13);
                            p13 = v9_6.toString();
                        }
                        if (p13.length() > 60) {
                            p13 = p13.substring(0, 60);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p13, "substring(...)");
                        }
                        v4_10.setText(p13);
                        Object[] v14_9 = timber.log.Timber.a.v("WX");
                        Object[] v4_12 = new StringBuilder();
                        v4_12.append("输入回复");
                        v4_12.append(p13);
                        Object[] v4_13 = new Object[0];
                        v14_9.a(v4_12.toString(), v4_13);
                        v2_1.h(1000);
                        v13_10 = kotlin.l.a;
                    }
                }
                if (v13_10 != null) {
                    timber.log.Timber$a v13_3 = v2_1.b("TextView").F("发送").s(500);
                    if (v13_3 != null) {
                        timber.log.Timber$a v13_4 = v13_3.toAuto();
                        if (v13_4 != null) {
                            v13_4.clicks();
                            v7 = kotlin.l.a;
                        }
                    }
                    if (v7 != null) {
                        com.yunke.rpa.business.scripts.wechatvideo.g.b = 0;
                        return 1;
                    } else {
                        Object[] v14_2 = new Object[0];
                        timber.log.Timber.a.r("未找到 【发送】", v14_2);
                        com.yunke.rpa.business.scripts.wechatvideo.g.b = 0;
                        return 0;
                    }
                } else {
                    Object[] v14_3 = new Object[0];
                    timber.log.Timber.a.v("WX").a("未找到 EditText", v14_3);
                    com.yunke.rpa.business.scripts.wechatvideo.g.b = 0;
                    return 0;
                }
            } else {
                Object[] v14_4 = new Object[0];
                timber.log.Timber.a.v("WX").a("未找到 聊一聊", v14_4);
                com.yunke.rpa.business.scripts.wechatvideo.g.b = 0;
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static void e()
    {
        com.yunke.rpa.business.scripts.wechatvideo.g.a = 0;
        com.yunke.rpa.business.scripts.wechatvideo.g.c = 0;
        com.yunke.rpa.business.scripts.wechatvideo.g.e = 0;
        com.yunke.rpa.business.scripts.wechatvideo.g.b = 0;
        com.yunke.rpa.business.scripts.wechatvideo.g.f = 0;
        com.yunke.rpa.business.scripts.wechatvideo.g.g.clear();
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
        return;
    }
}
