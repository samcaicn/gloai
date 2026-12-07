package com.yunke.rpa.business.scripts.taobao;
public final class f {
    public static final com.yunke.rpa.business.scripts.taobao.f a;
    public static boolean b;
    public static boolean c;
    public static boolean d;
    public static com.yunke.rpa.business.scripts.taobao.a e;
    public static kotlinx.coroutines.u1 f;
    public static String g;
    public static boolean h;
    public static final kotlin.collections.ArrayDeque i;

    static f()
    {
        com.yunke.rpa.business.scripts.taobao.f.a = new com.yunke.rpa.business.scripts.taobao.f();
        com.yunke.rpa.business.scripts.taobao.f.i = new kotlin.collections.ArrayDeque();
        return;
    }

    public f()
    {
        return;
    }

    public static void b()
    {
        if ((!com.yunke.rpa.business.scripts.taobao.f.c) && (com.yunke.rpa.business.scripts.taobao.f.b)) {
            try {
                com.yunke.rpa.business.scripts.taobao.f.i();
                return;
            } catch (Exception v0_4) {
                Object[] v1_1 = new Object[0];
                timber.log.Timber.a.v("TB").t(v0_4, "处理评论节点时发生异常", v1_1);
                return;
            }
        } else {
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.v("TB").a("直播已停止或未开始，跳过消息处理", v1_2);
            return;
        }
    }

    public static void c(long p23, String p25)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "liveTaskId");
        if (!com.yunke.rpa.business.scripts.taobao.f.h) {
            String v6_1;
            int v0_3 = com.yunke.rpa.util.By.a;
            com.yunke.rpa.model.db.EndLiveEntity v1_0 = com.yunke.rpa.business.scripts.douyin.i.a(v0_3, "android.widget.TextView", "直播已结束", 18000);
            timber.log.Timber$a v2_2 = timber.log.Timber.a;
            if (v1_0 == null) {
                v6_1 = 0;
            } else {
                v6_1 = v1_0.bounds();
            }
            String v7_3 = new StringBuilder();
            v7_3.append("ylNode=");
            v7_3.append(v6_1);
            int v8_4 = new Object[0];
            v2_2.a(v7_3.toString(), v8_4);
            if (v1_0 != null) {
                int v0_1;
                com.yunke.rpa.business.scripts.taobao.f.h = 1;
                com.yunke.rpa.model.db.EndLiveEntity v1_2 = new Object[0];
                v2_2.a("触发直播结束页面", v1_2);
                com.yunke.rpa.business.scripts.taobao.f.b = 0;
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
                com.yunke.live.YKLiveService.Companion.getInstance().stopCurrentLive();
                timber.log.Timber$a v21 = v2_2;
                com.yunke.rpa.model.db.EndLiveEntity v1_7 = new com.yunke.rpa.model.db.EndLiveEntity(p23, p25, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16380, 0);
                v0_3.v(3000);
                timber.log.Timber$a v2_11 = v0_3.c("android.widget.TextView").F("直播数据").s(2500);
                if (v2_11 == null) {
                    v0_1 = 0;
                } else {
                    timber.log.Timber$a v2_12 = v2_11.parent();
                    if (v2_12 == null) {
                    } else {
                        int v0_6 = v2_12.find(v0_3.a("DFS").g("android.widget.TextView"));
                        if (v0_6 == 0) {
                        } else {
                            timber.log.Timber$a v2_13 = v0_6.size();
                            String v3_12 = new StringBuilder();
                            v3_12.append("tvArrayNode=");
                            v3_12.append(v2_13);
                            String v3_0 = new Object[0];
                            v21.a(v3_12.toString(), v3_0);
                            if ((v0_6.isEmpty()) || (v0_6.size() < 11)) {
                            } else {
                                timber.log.Timber$a v2_4 = v0_6.size();
                                int v8_0 = 0;
                                String v3_2 = 0;
                                String v4_2 = 0;
                                String v5_0 = 0;
                                String v6_0 = 0;
                                String v7_0 = 0;
                                while (v8_0 < v2_4) {
                                    boolean v9_3 = ((com.yunke.rpa.model.UiObject) v0_6.get(v8_0)).text();
                                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_3, "淘花花")) || ((v8_0 <= 0) || (v6_0 != null))) {
                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_3, "新增粉丝")) || ((v8_0 <= 0) || (v7_0 != null))) {
                                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_3, "观看次数")) || ((v8_0 <= 0) || (v5_0 != null))) {
                                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_3, "点赞人数")) || ((v8_0 <= 0) || (v4_2 != null))) {
                                                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v9_3, "成交金额（元）")) && ((v8_0 > 0) && (v3_2 == null))) {
                                                        v3_2 = ((com.yunke.rpa.model.UiObject) v0_6.get((v8_0 - 1))).text();
                                                    }
                                                } else {
                                                    v4_2 = ((com.yunke.rpa.model.UiObject) v0_6.get((v8_0 - 1))).text();
                                                }
                                            } else {
                                                v5_0 = ((com.yunke.rpa.model.UiObject) v0_6.get((v8_0 - 1))).text();
                                            }
                                        } else {
                                            v7_0 = ((com.yunke.rpa.model.UiObject) v0_6.get((v8_0 - 1))).text();
                                        }
                                    } else {
                                        v6_0 = ((com.yunke.rpa.model.UiObject) v0_6.get((v8_0 - 1))).text();
                                    }
                                    v8_0++;
                                }
                                v1_7.setFollowCount(v7_0);
                                v0_1 = 0;
                                v1_7.setViewDuration(0);
                                v1_7.setGiftGivers(0);
                                v1_7.setVirtualGifts(v6_0);
                                v1_7.setAudienceCount(v5_0);
                                v1_7.setLikeCount(v4_2);
                                v1_7.setTransactionAmount(v3_2);
                                String v4_3 = new Object[0];
                                timber.log.Timber.a.a(v1_7.toString(), v4_3);
                            }
                        }
                    }
                }
                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.scripts.taobao.TaoBaoScript$captureLiveData$1$2(v1_7, v0_1), 3, 0);
            }
        }
        return;
    }

    public static void d(j4.a p12)
    {
        if ((com.yunke.rpa.business.scripts.taobao.f.b) && (!com.yunke.rpa.business.scripts.taobao.f.c)) {
            com.yunke.rpa.business.scripts.taobao.f.c = 1;
            Object[] v2_1 = com.yunke.rpa.business.scripts.taobao.f.f;
            if (v2_1 != null) {
                kotlinx.coroutines.u1$a.b(v2_1, 0, 1, 0);
            }
            com.yunke.rpa.business.d.a();
            timber.log.Timber$a v5_1 = com.yunke.rpa.util.d.c(com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.b);
            Object[] v6_1 = new StringBuilder();
            v6_1.append("stopLive------- AccessibilityService state=");
            v6_1.append(v5_1);
            Object[] v6_2 = new Object[0];
            timber.log.Timber.a.k(v6_1.toString(), v6_2);
            int v4_1 = 5;
            while ((v4_1 > 0) && (com.yunke.rpa.business.scripts.taobao.f.b)) {
                Object[] v6_6;
                timber.log.Timber$a v5_4 = com.yunke.rpa.util.By.a;
                Object[] v6_5 = v5_4.o("com.taobao.live4anchor:id/tv_end_live2").s(1500);
                if (v6_5 == null) {
                    v6_6 = 0;
                } else {
                    Object[] v11 = new Object[0];
                    timber.log.Timber.a.a("点击 【关播】", v11);
                    v6_5.click();
                    v6_6 = kotlin.l.a;
                }
                Object[] v6_7;
                if (v6_6 != null) {
                    v6_7 = 1;
                } else {
                    Object[] v10_1 = new Object[0];
                    timber.log.Timber.a.r("未找到 【关播】", v10_1);
                    v6_7 = 0;
                }
                if (v6_7 != null) {
                    timber.log.Timber$a v5_7;
                    Thread.sleep(2000);
                    timber.log.Timber$a v5_6 = v5_4.x("终止直播").s(1500);
                    if (v5_6 == null) {
                        v5_7 = 0;
                    } else {
                        Object[] v8 = new Object[0];
                        timber.log.Timber.a.a("点击 【终止直播】", v8);
                        v5_6.clicks();
                        v5_7 = kotlin.l.a;
                        v6_7 = 1;
                    }
                    if (v5_7 == null) {
                        Object[] v7_3 = new Object[0];
                        timber.log.Timber.a.r("未找到 【终止直播】", v7_3);
                        v6_7 = 0;
                    }
                    if (v6_7 != null) {
                        com.yunke.rpa.business.d.h();
                        com.yunke.rpa.business.scripts.taobao.f.b = 0;
                        com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                        if (p12 == null) {
                            return;
                        } else {
                            p12.invoke();
                            return;
                        }
                    }
                } else {
                }
                v4_1--;
            }
            com.yunke.rpa.business.d.h();
            com.yunke.rpa.YKRpaService v1_2 = new Object[0];
            timber.log.Timber.a.r("关播失败", v1_2);
            return;
        }
        return;
    }

    public static void e(String p3)
    {
        kotlinx.coroutines.flow.q v0_3 = timber.log.Timber.a.v("TB");
        String v1_3 = new StringBuilder();
        v1_3.append("收到新评论：");
        v1_3.append(p3);
        Object[] v2_1 = new Object[0];
        v0_3.k(v1_3.toString(), v2_1);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        com.yunke.rpa.business.scripts.taobao.e.a.setValue(p3);
        return;
    }

    public static void f(java.util.ArrayList p7)
    {
        timber.log.Timber$b v0_0 = p7.size();
        StringBuilder v2_2 = 0;
        while (v2_2 < v0_0) {
            String v3_1 = p7.get(v2_2);
            v2_2++;
            String v3_2 = ((String) v3_1);
            kotlin.collections.ArrayDeque v4 = com.yunke.rpa.business.scripts.taobao.f.i;
            if (v4.size() >= 50) {
                v4.removeFirst();
            }
            v4.addLast(v3_2);
            com.yunke.rpa.business.scripts.taobao.f.e(v3_2);
        }
        timber.log.Timber$b v0_2 = timber.log.Timber.a.v("TB");
        String v7_1 = p7.size();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("处理了 ");
        v2_1.append(v7_1);
        v2_1.append(" 条新评论");
        Object[] v1_1 = new Object[0];
        v0_2.k(v2_1.toString(), v1_1);
        return;
    }

    public static boolean g(int p25, String p26, j4.a p27, j4.a p28)
    {
        if ((!com.yunke.rpa.business.scripts.taobao.f.c) && ((com.yunke.rpa.business.scripts.taobao.f.b) && (!com.yunke.rpa.business.scripts.taobao.f.d))) {
            com.yunke.rpa.business.scripts.taobao.f.d = 1;
            Object[] v2_14 = com.yunke.rpa.util.By.a;
            if (com.yunke.rpa.business.scripts.douyin.l.a(v2_14, "android.widget.TextView", "口袋宝贝(", 500) != null) {
                String v12_0 = new Object[0];
                timber.log.Timber.a.v("TB").a("点击退出 口袋宝贝", v12_0);
                v2_14.b();
                v2_14.v(1500);
            }
            kotlin.l v17;
            kotlin.l v0_9;
            timber.log.Timber$b v14_0 = com.yunke.rpa.business.scripts.douyin.l.a(v2_14, "android.widget.TextView", "宝贝", 2000);
            kotlin.l v16 = 0;
            if (v14_0 == null) {
                v17 = 1;
                v0_9 = 0;
            } else {
                v17 = 1;
                String v5_28 = new Object[0];
                timber.log.Timber.a.v("TB").a("点击 宝贝", v5_28);
                v14_0.clicks();
                v2_14.v(3000);
                v0_9 = kotlin.l.a;
            }
            kotlin.l v0_3;
            if (v0_9 != null) {
                kotlin.l v0_17 = com.yunke.rpa.business.scripts.douyin.i.a(v2_14, "android.widget.TextView", "导入上场商品", 2000);
                if (v0_17 != null) {
                    v0_17.clicks();
                    v2_14.v(2500);
                }
                kotlin.l v0_18 = com.yunke.rpa.business.scripts.douyin.l.a(v2_14, "android.widget.TextView", "口袋宝贝(", 2000);
                if (v0_18 != null) {
                    String v5_32;
                    kotlin.l v0_20 = v0_18.bounds();
                    timber.log.Timber$b v14_3 = com.yunke.rpa.business.scripts.douyin.i.a(v2_14, "android.widget.TextView", "结束讲解", 2000);
                    if (v14_3 == null) {
                        v5_32 = 0;
                    } else {
                        timber.log.Timber$b v6_4 = new Object[0];
                        timber.log.Timber.a.v("TB").a("点击 结束讲解", v6_4);
                        v14_3.clicks();
                        v2_14.v(1500);
                        v5_32 = v17;
                    }
                    String v12_6 = com.yunke.rpa.business.scripts.douyin.i.a(v2_14, "android.widget.TextView", "确认", 1000);
                    if (v12_6 != null) {
                        long v9_9 = new Object[0];
                        timber.log.Timber.a.v("TB").a("点击 确认", v9_9);
                        v12_6.clicks();
                        v2_14.v(2000);
                    }
                    if (v5_32 != null) {
                        if (com.yunke.rpa.business.scripts.douyin.l.a(v2_14, "android.widget.TextView", "口袋宝贝(", 500) != null) {
                            String v5_0 = new Object[0];
                            timber.log.Timber.a.v("TB").a("点击退出 口袋宝贝", v5_0);
                            v2_14.b();
                            v2_14.v(1500);
                        }
                        Object[] v4_5 = com.yunke.rpa.business.scripts.douyin.l.a(v2_14, "android.widget.TextView", "宝贝", 2000);
                        if (v4_5 != null) {
                            Object[] v7_0 = new Object[0];
                            timber.log.Timber.a.v("TB").a("点击 宝贝", v7_0);
                            v4_5.clicks();
                            v2_14.v(3500);
                        }
                    }
                    Object[] v2_0 = 20;
                    while (v2_0 > null) {
                        Object[] v4_7 = com.yunke.rpa.util.By.a;
                        String v5_7 = v4_7.c("android.widget.EditText").y("search-input").s(2000);
                        if (v5_7 != null) {
                            if (v5_7.bounds().top >= (v0_20.bottom + 40)) {
                                Object[] v2_3;
                                kotlin.l v0_1 = timber.log.Timber.a;
                                Object[] v7_5 = new Object[0];
                                v0_1.v("TB").a("找到 搜索框", v7_5);
                                if ((p26 != null) && (p26.length() != 0)) {
                                    v2_3 = p26;
                                } else {
                                    v2_3 = String.valueOf(p25);
                                }
                                v5_7.setText(v2_3);
                                v4_7.v(2000);
                                Object[] v2_4 = v5_7.parent();
                                if (v2_4 == null) {
                                    break;
                                }
                                Object[] v2_5 = v2_4.bounds();
                                v4_7.e((((float) v2_5.right) - ((float) com.android.lib.base.utils.j.b(com.yunke.base.YKAppContext.Companion.getContext(), 14))), ((float) v2_5.centerY()));
                                Object[] v2_8 = new Object[0];
                                v0_1.a("点击搜索", v2_8);
                                v4_7.v(2500);
                                break;
                            } else {
                                String v5_20 = com.yunke.rpa.business.scripts.c.c;
                                v4_7.u((((Number) v5_20.getValue()).intValue() / 2), (v0_20.bottom + 50), (((Number) v5_20.getValue()).intValue() / 2), (v0_20.bottom + 450), 700);
                                Object[] v7_25 = new Object[0];
                                timber.log.Timber.a.v("TB").a("滑动", v7_25);
                                v4_7.v(2000);
                                v2_0--;
                            }
                        } else {
                            Object[] v2_13 = new Object[0];
                            timber.log.Timber.a.v("TB").a("未找到 搜索框", v2_13);
                            v4_7.b();
                            v0_3 = 0;
                            com.yunke.rpa.business.scripts.taobao.f.d = 0;
                            if (v0_3 == null) {
                                if (p28 != null) {
                                    p28.invoke();
                                }
                                return 0;
                            } else {
                                if (p27 != null) {
                                    p27.invoke();
                                }
                                return v17;
                            }
                        }
                    }
                    kotlin.l v0_2 = com.yunke.rpa.util.By.a;
                    Object[] v2_11 = v0_2.c("android.widget.TextView").I(kotlin.collections.o.m(new String[] {"开始讲解", "再次讲解"}))).s(2000);
                    if (v2_11 != null) {
                        String v5_13 = new Object[0];
                        timber.log.Timber.a.v("TB").a("点击 开始讲解", v5_13);
                        v2_11.clicks();
                        v0_2.v(1500);
                        v16 = kotlin.l.a;
                    }
                    if (v16 != null) {
                        String v5_15 = com.yunke.rpa.business.scripts.douyin.i.a(v0_2, "android.widget.TextView", "讲解不录制", 2000);
                        if (v5_15 != null) {
                            int v8_5 = new Object[0];
                            timber.log.Timber.a.v("TB").a("点击 讲解不录制", v8_5);
                            v5_15.clicks();
                            v0_2.v(2000);
                        }
                        String v5_17 = com.yunke.rpa.business.scripts.douyin.i.a(v0_2, "android.widget.TextView", "仅讲解", 2000);
                        if (v5_17 != null) {
                            int v8_6 = new Object[0];
                            timber.log.Timber.a.v("TB").a("点击 仅讲解", v8_6);
                            v5_17.clicks();
                            v0_2.v(2000);
                        }
                        String v5_18 = com.yunke.rpa.business.scripts.douyin.i.a(v0_2, "android.widget.TextView", "确认", 2000);
                        if (v5_18 != null) {
                            Object[] v7_18 = new Object[0];
                            timber.log.Timber.a.v("TB").a("点击 确认", v7_18);
                            v5_18.clicks();
                            v0_2.v(2000);
                        }
                        if (com.yunke.rpa.business.scripts.douyin.l.a(v0_2, "android.widget.TextView", "口袋宝贝", 2000) != null) {
                            Object[] v4_15 = new Object[0];
                            timber.log.Timber.a.v("TB").a("退出 口袋宝贝", v4_15);
                            v0_2.b();
                            v0_2.v(2000);
                        }
                        v0_3 = v17;
                    } else {
                        String v5_19 = timber.log.Timber.a;
                        Object[] v7_20 = new Object[0];
                        v5_19.v("TB").a("未找到 开始讲解", v7_20);
                        if (com.yunke.rpa.business.scripts.douyin.l.a(v0_2, "android.widget.TextView", "口袋宝贝", 2000) == null) {
                        } else {
                            Object[] v4_16 = new Object[0];
                            v5_19.v("TB").a("退出 口袋宝贝", v4_16);
                            v0_2.b();
                            v0_2.v(2000);
                        }
                    }
                } else {
                    timber.log.Timber$b v3_7 = new Object[0];
                    timber.log.Timber.a.v("TB").a("未找到 口袋宝贝", v3_7);
                    v2_14.b();
                }
            } else {
                kotlin.l v0_16;
                timber.log.Timber$b v6_3 = new Object[0];
                timber.log.Timber.a.v("TB").a("未找到 宝贝", v6_3);
                kotlin.l v0_15 = com.yunke.rpa.business.scripts.douyin.i.a(v2_14, "android.widget.TextView", "导入上场商品", 2000);
                if (v0_15 == null) {
                    v0_16 = 0;
                } else {
                    v0_15.clicks();
                    v2_14.v(2000);
                    v0_16 = kotlin.l.a;
                }
                if (v0_16 != null) {
                }
            }
        } else {
            if (p28 != null) {
                p28.invoke();
            }
            return 0;
        }
    }

    public static boolean h(long p17, String p19, String p20, int p21, boolean p22, j4.l p23, j4.a p24, com.yunke.rpa.business.scripts.taobao.a p25)
    {
        com.yunke.rpa.business.scripts.c.c("com.taobao.live4anchor");
        p25.start();
        Thread.sleep(3000);
        com.yunke.rpa.util.By v9 = com.yunke.rpa.util.By.a;
        kotlin.c v10_2 = v9.A("跳过").s(500);
        if (v10_2 != null) {
            v10_2.click();
        }
        Thread.sleep(5000);
        kotlin.c v10_3 = com.yunke.rpa.windows.a1.a;
        ((com.yunke.rpa.windows.a1) v10_3.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("准备获取昵称");
        com.yunke.rpa.business.scripts.taobao.b.d();
        ((com.yunke.rpa.windows.a1) v10_3.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("准备进入开播页");
        timber.log.Timber$a v13_5 = timber.log.Timber.a;
        Object[] v6_5 = new Object[0];
        v13_5.a("查找 发布", v6_5);
        Object[] v6_8 = v9.o("com.taobao.live4anchor:id/btn_publish").s(2000);
        if (v6_8 == null) {
            Object[] v0_36 = new Object[0];
            v13_5.r("未找到 发布按钮", v0_36);
            if (p23 != null) {
                p23.invoke("未找到 发布按钮");
            }
            return 0;
        } else {
            Object[] v14_3 = new Object[0];
            v13_5.a("点击 发布", v14_3);
            v6_8.click();
            com.yunke.rpa.business.scripts.taobao.f.l();
            Thread.sleep(4000);
            timber.log.Timber$b v2_8 = v9.c("TextView").F("恢复直播").s(500);
            if (v2_8 == null) {
                Object[] v6_10 = new Object[0];
                v13_5.r("未找到 【恢复直播】", v6_10);
                ((com.yunke.rpa.windows.a1) v10_3.getValue()).getClass();
                com.yunke.rpa.windows.a1.a("准备设置标题");
                if (p20.length() > 0) {
                    timber.log.Timber$b v2_16 = v9.c("android.widget.EditText").y("com.taobao.live4anchor:id/tv_title").s(3000);
                    if (v2_16 != null) {
                        v2_16.setText(p20);
                        timber.log.Timber$b v2_18 = new StringBuilder();
                        v2_18.append("设置标题:");
                        v2_18.append(p20);
                        timber.log.Timber$b v2_19 = new Object[0];
                        v13_5.a(v2_18.toString(), v2_19);
                        v9.v(2500);
                    }
                }
                if (p22) {
                    ((com.yunke.rpa.windows.a1) v10_3.getValue()).getClass();
                    com.yunke.rpa.windows.a1.a("准备更新封面");
                    if (!com.yunke.rpa.business.scripts.taobao.b.c()) {
                        timber.log.Timber$b v2_1 = new Object[0];
                        v13_5.r("更新封面失败", v2_1);
                    }
                }
                if (p21 != -1) {
                    ((com.yunke.rpa.windows.a1) v10_3.getValue()).getClass();
                    com.yunke.rpa.windows.a1.a("准备添加商品");
                    if (!com.yunke.rpa.business.scripts.taobao.b.b()) {
                        if (v9.c("android.widget.TextView").K("通用商品").s(2000) != null) {
                            Object[] v8_0 = new Object[0];
                            v13_5.v("TB").a("退出 通用商品", v8_0);
                            v9.b();
                            v9.v(2500);
                        }
                        if (v9.c("android.widget.TextView").K("口袋宝贝").s(2000) != null) {
                            Object[] v8_1 = new Object[0];
                            v13_5.v("TB").a("退出 口袋宝贝", v8_1);
                            v9.b();
                            v9.v(2500);
                        }
                    }
                }
                if (com.yunke.api.live.CameraStateManager.a.f()) {
                    Object[] v0_21 = v9.c("android.widget.TextView").F("翻转").s(2500);
                    if (v0_21 != null) {
                        String v7_8 = new Object[0];
                        v13_5.a("点击 翻转", v7_8);
                        v0_21.clicks();
                        v9.v(2500);
                    }
                }
                Object[] v0_27;
                ((com.yunke.rpa.windows.a1) v10_3.getValue()).getClass();
                com.yunke.rpa.windows.a1.a("准备开始直播");
                Object[] v0_26 = v9.c("TextView").y("com.taobao.live4anchor:id/tv_start_live").s(2500);
                if (v0_26 == null) {
                    v0_27 = 0;
                } else {
                    Object[] v6_4 = new Object[0];
                    v13_5.v("TB").a("点击 开始直播", v6_4);
                    v0_26.clicks();
                    v0_27 = kotlin.l.a;
                }
                if (v0_27 == null) {
                    Object[] v0_28 = new Object[0];
                    v13_5.r("未找到 开始直播", v0_28);
                    if (p23 != null) {
                        p23.invoke("未找到 开始直播");
                    }
                    return 0;
                }
            } else {
                v9.d(v2_8.unwrap());
            }
            Object[] v0_31 = new com.yunke.rpa.business.scripts.taobao.d(p17, p19);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.taobao.live4anchor", "packageName");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_31, "delegate");
            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v0_31;
            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.taobao.live4anchor";
            v9.v(4000);
            com.yunke.rpa.business.scripts.taobao.f.b = 1;
            com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
            p24.invoke();
            com.yunke.rpa.business.scripts.taobao.f.k();
            return 1;
        }
    }

    public static void i()
    {
        boolean v0_1 = new java.util.ArrayList();
        java.util.ArrayList v1_6 = com.yunke.rpa.util.By.a.o("com.taobao.live4anchor:id/taolive_chat_item_content").n(50);
        int v2_2 = 0;
        if (v1_6 != null) {
            java.util.ArrayList v1_0 = v1_6.iterator();
            while (v1_0.hasNext()) {
                int v4_7;
                String v3_3 = ((com.yunke.rpa.model.UiObject) v1_0.next()).text();
                if ((v3_3 != null) && ((v3_3.length() != 0) && (kotlin.text.StringsKt__StringsKt.T0(v3_3).toString().length() != 0))) {
                    int v4_6;
                    int v4_4 = com.yunke.rpa.business.scripts.taobao.c.a;
                    if ((v4_4 == 0) || (!v4_4.isEmpty())) {
                        int v4_5 = v4_4.iterator();
                        while (v4_5.hasNext()) {
                            if (kotlin.text.StringsKt__StringsKt.K(v3_3, ((String) v4_5.next()), 0, 2, 0)) {
                                v4_6 = 1;
                            }
                        }
                        v4_6 = 0;
                    }
                    v4_7 = (v4_6 ^ 1);
                } else {
                    v4_7 = 0;
                }
                if (v4_7 != 0) {
                    v0_1.add(v3_3);
                }
            }
        }
        if (!v0_1.isEmpty()) {
            java.util.ArrayList v1_5 = new java.util.ArrayList();
            String v3_4 = v0_1.size();
            while (v2_2 < v3_4) {
                int v4_8 = v0_1.get(v2_2);
                v2_2++;
                if (!com.yunke.rpa.business.scripts.taobao.f.i.contains(((String) v4_8))) {
                    v1_5.add(v4_8);
                }
            }
            if (!v1_5.isEmpty()) {
                com.yunke.rpa.business.scripts.taobao.f.f(v1_5);
            }
            return;
        } else {
            java.util.ArrayList v1_8 = new Object[0];
            timber.log.Timber.a.v("TB").p("未提取到有效评论", v1_8);
            return;
        }
    }

    public static void j()
    {
        com.yunke.rpa.business.scripts.taobao.e.a.setValue(0);
        com.yunke.rpa.business.scripts.taobao.e.b.setValue(0);
        com.yunke.rpa.business.scripts.taobao.f.g = 0;
        com.yunke.rpa.business.scripts.taobao.f.c = 0;
        com.yunke.rpa.business.scripts.taobao.f.d = 0;
        com.yunke.rpa.business.scripts.taobao.f.b = 0;
        kotlinx.coroutines.u1 v0_1 = com.yunke.rpa.business.scripts.taobao.f.f;
        if (v0_1 != null) {
            kotlinx.coroutines.u1$a.b(v0_1, 0, 1, 0);
        }
        com.yunke.rpa.business.scripts.taobao.f.f = 0;
        com.yunke.rpa.business.scripts.taobao.f.l();
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
        return;
    }

    public static void k()
    {
        int v1_1 = new Object[0];
        timber.log.Timber.a.a("开始查找新用户进场", v1_1);
        kotlinx.coroutines.u1 v0_2 = com.yunke.rpa.business.scripts.taobao.f.f;
        if (v0_2 != null) {
            kotlinx.coroutines.u1$a.b(v0_2, 0, 1, 0);
        }
        com.yunke.rpa.business.scripts.taobao.f.f = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.taobao.TaoBaoScript$startFindAudienceEnter$1(0), 3, 0);
        return;
    }

    public static void l()
    {
        int v0_0 = com.yunke.rpa.business.scripts.taobao.f.e;
        if (v0_0 != 0) {
            v0_0.a = 1;
            if (!v0_0.isInterrupted()) {
                Thread.interrupted();
            }
        }
        com.yunke.rpa.business.scripts.taobao.f.e = 0;
        return;
    }

    public final Object a(kotlin.coroutines.jvm.internal.ContinuationImpl p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.rpa.business.scripts.taobao.TaoBaoScript$findAudienceEnter$1)) {
            v0_2 = new com.yunke.rpa.business.scripts.taobao.TaoBaoScript$findAudienceEnter$1(this, p7);
        } else {
            v0_2 = ((com.yunke.rpa.business.scripts.taobao.TaoBaoScript$findAudienceEnter$1) p7);
            Object[] v1_2 = ((com.yunke.rpa.business.scripts.taobao.TaoBaoScript$findAudienceEnter$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.taobao.TaoBaoScript$findAudienceEnter$1) p7).label = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.flow.q v7_1 = v0_2.result;
        Object[] v1_1 = kotlin.coroutines.intrinsics.a.e();
        long v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v7_1);
            kotlinx.coroutines.flow.q v7_5 = com.yunke.rpa.util.By.a.c("TextView").H("人观看").c(50, 50, 700, 500);
            v0_2.L$0 = this;
            v0_2.label = 1;
            v7_1 = v7_5.v(600, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v6_1 = new IllegalStateException;
                v6_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_1;
            } else {
                kotlin.e.b(v7_1);
            }
        }
        kotlin.l v6_3;
        kotlinx.coroutines.flow.q v7_7 = ((com.yunke.rpa.model.UiObject) v7_1);
        if (v7_7 == null) {
            v6_3 = 0;
        } else {
            v6_3 = v7_7.text();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.rpa.business.scripts.taobao.f.g, v6_3)) {
            com.yunke.rpa.business.scripts.taobao.f.g = v6_3;
            String v0_4 = new StringBuilder();
            v0_4.append("观看人数： ");
            v0_4.append(v6_3);
            Object[] v1_5 = new Object[0];
            timber.log.Timber.a.a(v0_4.toString(), v1_5);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter("", "audience");
            com.yunke.rpa.business.scripts.taobao.e.b.setValue(kotlin.f.a("", v6_3));
            return kotlin.l.a;
        } else {
            return kotlin.l.a;
        }
    }
}
