package com.yunke.rpa.business.scripts.tiktok;
public abstract class b {
    public static String a = "com.zhiliaoapp.musically";
    public static volatile boolean b;
    public static boolean c;
    public static boolean d;
    public static boolean e;
    public static com.yunke.rpa.business.scripts.tiktok.c f;
    public static com.yunke.rpa.business.scripts.tiktok.a g;
    public static boolean h;
    public static final kotlin.collections.ArrayDeque i;

    static b()
    {
        com.yunke.rpa.business.scripts.tiktok.b.i = new kotlin.collections.ArrayDeque();
        return;
    }

    public static com.yunke.rpa.model.TikTokBarrageInfo a(com.yunke.rpa.model.UiObject p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "uiObject");
        com.yunke.rpa.model.TikTokBarrageInfo v1_1 = new com.yunke.rpa.model.TikTokBarrageInfo(0, 0, 0, 7, 0);
        if (p7.getChildCount() > 0) {
            boolean v3_3;
            String v0_2 = com.yunke.rpa.util.By.a;
            boolean v3_2 = p7.find(v0_2.c("TextView"));
            if (!v3_2) {
                v3_3 = 0;
            } else {
                v3_3 = v3_2.size();
            }
            String v5_3;
            String v5_0 = p7.child(0);
            if (v5_0 == null) {
                v5_3 = 0;
            } else {
                String v5_1 = v5_0.find(v0_2.c("TextView"));
                if (v5_1 == null) {
                } else {
                    v5_3 = v5_1.size();
                }
            }
            if (v3_3 <= v5_3) {
                p7 = p7.child(0);
            }
            if (p7) {
                boolean v7_6 = p7.find(v0_2.c("TextView"));
                if ((v7_6) && (!v7_6.isEmpty())) {
                    boolean v3_0 = "";
                    if (v7_6.size() != 1) {
                        boolean v7_10;
                        boolean v7_7 = kotlin.collections.CollectionsKt___CollectionsKt.z0(v7_6, 2);
                        String v0_8 = ((com.yunke.rpa.model.UiObject) v7_7.get(0));
                        boolean v7_9 = ((com.yunke.rpa.model.UiObject) v7_7.get(1));
                        if (v0_8.bounds().top >= v7_9.bounds().top) {
                            v7_10 = kotlin.f.a(v7_9, v0_8);
                        } else {
                            v7_10 = kotlin.f.a(v0_8, v7_9);
                        }
                        boolean v7_12 = ((com.yunke.rpa.model.UiObject) v7_10.component2());
                        v1_1.setName(kotlin.text.StringsKt__StringsKt.m0(String.valueOf(((com.yunke.rpa.model.UiObject) v7_10.component1()).getText()), "￼ "));
                        v1_1.setBarrage(kotlin.text.StringsKt__StringsKt.m0(String.valueOf(v7_12.getText()), "￼ "));
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v1_1.getBarrage(), "Invite")) {
                            v1_1.setBarrage("");
                            v1_1.setName("");
                        }
                    } else {
                        boolean v7_5;
                        boolean v7_3 = ((com.yunke.rpa.model.UiObject) v7_6.get(0)).getText();
                        if (!v7_3) {
                            v7_5 = 0;
                        } else {
                            boolean v7_4 = v7_3.toString();
                            if (!v7_4) {
                            } else {
                                v7_5 = kotlin.text.StringsKt__StringsKt.m0(v7_4, "￼ ");
                            }
                        }
                        if (v7_5) {
                            v3_0 = v7_5;
                        }
                        v1_1.setMsg(v3_0);
                        return v1_1;
                    }
                }
            }
        }
        return v1_1;
    }

    public static void b()
    {
        Object[] v1_1;
        timber.log.Timber$a v0_0 = com.yunke.rpa.util.By.a;
        Object[] v1_10 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "Change", 3000);
        String v2_4 = 0;
        if (v1_10 == null) {
            v1_1 = 0;
        } else {
            String v8_0 = v1_10.text();
            String v9_0 = v1_10.bounds();
            com.yunke.rpa.model.UiObject v10_1 = new StringBuilder();
            v10_1.append("点击  text=");
            v10_1.append(v8_0);
            v10_1.append(" bounds=");
            v10_1.append(v9_0);
            String v9_1 = new Object[0];
            timber.log.Timber.a.a(v10_1.toString(), v9_1);
            v1_10.clicks();
            v0_0.v(1500);
            v1_1 = kotlin.l.a;
        }
        if (v1_1 != null) {
            Object[] v1_7;
            Object[] v1_6 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "TextView", "Select from Library", 2500);
            if (v1_6 == null) {
                v1_7 = 0;
            } else {
                v1_6.clicks();
                v0_0.v(1500);
                v1_7 = kotlin.l.a;
            }
            if (v1_7 != null) {
                if (v0_0.c("android.widget.TextView").G("访问照片、视频").s(2000) != null) {
                    Object[] v1_14 = v0_0.c("android.widget.TextView").G("允许").s(1500);
                    if (v1_14 != null) {
                        v0_0.d(v1_14.unwrap());
                        v0_0.v(1000);
                    }
                }
                Object[] v1_18 = v0_0.c("android.widget.GridView").s(2000);
                if (v1_18 == null) {
                    Object[] v1_19 = new Object[0];
                    timber.log.Timber.a.r("未找到 相册", v1_19);
                    return;
                } else {
                    com.yunke.rpa.model.UiObject v10_4 = v1_18.child(0);
                    if (v10_4 != null) {
                        v2_4 = v10_4.className();
                    }
                    String v2_7;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_4, "android.widget.TextView")) {
                        v2_7 = 1;
                    } else {
                        v2_7 = 2;
                    }
                    Object[] v1_20 = v1_18.child(v2_7);
                    if (v1_20 != null) {
                        v1_20.clicks();
                        v0_0.v(1500);
                        Object[] v1_23 = v0_0.c("TextView").F("Save").s(2000);
                        if (v1_23 != null) {
                            v1_23.clicks();
                            v0_0.v(2000);
                            com.yunke.rpa.business.scripts.tiktok.b.l();
                            v0_0.b();
                            return;
                        }
                    }
                    v0_0.b();
                    Object[] v1_2 = new Object[0];
                    timber.log.Timber.a.r("图片选择错误", v1_2);
                    return;
                }
            } else {
                Object[] v1_3 = new Object[0];
                timber.log.Timber.a.r("未找到 从手机相册选择", v1_3);
                return;
            }
        } else {
            Object[] v1_4 = new Object[0];
            timber.log.Timber.a.r("未找到 【Change】", v1_4);
            return;
        }
    }

    public static void c(long p8, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "liveTaskId");
        if (!com.yunke.rpa.business.scripts.tiktok.b.h) {
            Thread.sleep(2000);
            kotlinx.coroutines.m0 v2_5 = com.yunke.rpa.util.By.a;
            int v3_1 = v2_5.s(com.yunke.rpa.business.scripts.tiktok.b.a).F("Viewers").s(2000);
            if (v3_1 == 0) {
                v3_1 = v2_5.x("Gifters").s(2000);
            }
            com.yunke.rpa.model.UiObject vtmp7 = v2_5.A("Duration: ").s(1000);
            if ((v3_1 != 0) && (vtmp7 != null)) {
                com.yunke.rpa.business.scripts.tiktok.b.h = 1;
                com.yunke.live.YKLiveService v1_1 = timber.log.Timber.a;
                kotlinx.coroutines.m0 v2_2 = new StringBuilder();
                v2_2.append("ylNode=");
                v2_2.append((1 ^ com.yunke.rpa.business.scripts.tiktok.b.b));
                int v3_5 = new Object[0];
                v1_1.a(v2_2.toString(), v3_5);
                int v0_9 = new Object[0];
                v1_1.a("触发直播结束页面", v0_9);
                com.yunke.rpa.business.scripts.tiktok.b.b = 0;
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
                com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
                com.yunke.live.YKLiveService.Companion.getInstance().stopCurrentLive();
                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.scripts.tiktok.TikTokScript$captureLiveData$1(p8, p10, 0), 3, 0);
            }
        }
        return;
    }

    public static void d(j4.a p8, j4.a p9, j4.p p10)
    {
        int v2_0 = com.yunke.rpa.business.scripts.tiktok.b.c;
        if (v2_0 == 0) {
            v2_0 = com.yunke.rpa.business.scripts.tiktok.b.b;
            if (v2_0 != 0) {
                com.yunke.rpa.business.scripts.tiktok.b.c = 1;
                com.yunke.rpa.business.d.a();
                v2_0 = 0;
                String v3_0 = timber.log.Timber.a;
                Object[] v4_2 = com.yunke.rpa.util.d.c(com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.b);
                long v5_3 = new StringBuilder();
                v5_3.append("stopLive------- AccessibilityService state=");
                v5_3.append(v4_2);
                long v5_4 = new Object[0];
                v3_0.k(v5_3.toString(), v5_4);
                Object[] v4_4 = com.yunke.rpa.util.By.a;
                long v5_8 = v4_4.c("android.widget.Button").i("Got it").s(200);
                if (v5_8 != 0) {
                    v5_8.click();
                    String v6_3 = new Object[0];
                    v3_0.v("DY").a("点击[关闭]，退出弹框", v6_3);
                    v4_4.v(1000);
                }
                String v3_6 = 5;
                while ((v3_6 > null) && (com.yunke.rpa.business.scripts.tiktok.b.b)) {
                    Object[] v4_6 = com.yunke.rpa.util.By.a;
                    v4_6.b();
                    Thread.sleep(2500);
                    long v5_13 = com.yunke.rpa.business.scripts.tiktok.b.j();
                    if (v5_13 == 0) {
                        v3_6--;
                        if (p8 != null) {
                            p8.invoke();
                        }
                    } else {
                        if (!v5_13.clickable()) {
                            v4_6.d(v5_13.unwrap());
                        } else {
                            v5_13.click();
                        }
                        timber.log.Timber$a v8_12 = timber.log.Timber.a;
                        String v3_7 = v5_13.text();
                        if (v3_7.length() == 0) {
                            v3_7 = v5_13.desc();
                            if (v3_7 == null) {
                                v3_7 = "";
                            }
                        }
                        long v5_15 = new StringBuilder();
                        v5_15.append("点击关播确认【");
                        v5_15.append(v3_7);
                        v5_15.append("】");
                        long v5_0 = new Object[0];
                        v8_12.a(v5_15.toString(), v5_0);
                        v4_6.v(2000);
                        com.yunke.rpa.business.scripts.tiktok.b.b = 0;
                        com.yunke.rpa.business.scripts.tiktok.b.c = 0;
                        com.yunke.rpa.business.d.h();
                        com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                        Object[] v4_1 = new Object[0];
                        v8_12.k("stopLive", v4_1);
                        if (p9 != null) {
                            p9.invoke();
                        }
                    }
                }
                if (com.yunke.rpa.business.scripts.tiktok.b.b) {
                    Object[] v9_2 = new Object[0];
                    timber.log.Timber.a.r("关播失败，走结束进程兜底", v9_2);
                    com.yunke.rpa.business.d.h();
                    com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                    p10.invoke(com.yunke.rpa.business.scripts.tiktok.b.a, "关播失败");
                    com.yunke.rpa.business.scripts.tiktok.b.b = 0;
                    com.yunke.rpa.business.scripts.tiktok.b.c = 0;
                    return;
                } else {
                    com.yunke.rpa.business.scripts.tiktok.b.c = 0;
                    return;
                }
            }
        }
        return;
    }

    public static void e(java.util.ArrayList p10)
    {
        kotlin.collections.v.Q(p10);
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v1_2 = p10.size();
        com.yunke.rpa.model.TikTokBarrageInfo v3_4 = 0;
        while (v3_4 < v1_2) {
            kotlinx.coroutines.flow.q v4_5 = p10.get(v3_4);
            v3_4++;
            String v5_6 = ((com.yunke.rpa.model.TikTokBarrageInfo) v4_5);
            Object[] v6_4 = com.yunke.rpa.business.scripts.tiktok.b.i;
            if ((v6_4 == null) || (!v6_4.isEmpty())) {
                Object[] v6_5 = v6_4.iterator();
                while (v6_5.hasNext()) {
                    boolean v7_4 = ((com.yunke.rpa.model.TikTokBarrageInfo) v6_5.next());
                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v7_4.getName(), v5_6.getName())) && ((kotlin.jvm.internal.Intrinsics.areEqual(v7_4.getMsg(), v5_6.getMsg())) && (kotlin.jvm.internal.Intrinsics.areEqual(v7_4.getBarrage(), v5_6.getBarrage())))) {
                    }
                }
            }
            v0_1.add(v4_5);
        }
        int v10_2 = v0_1.size();
        int v1_0 = 0;
        while (v1_0 < v10_2) {
            com.yunke.rpa.model.TikTokBarrageInfo v3_2 = v0_1.get(v1_0);
            v1_0++;
            com.yunke.rpa.model.TikTokBarrageInfo v3_3 = ((com.yunke.rpa.model.TikTokBarrageInfo) v3_2);
            kotlinx.coroutines.flow.q v4_4 = com.yunke.rpa.business.scripts.tiktok.b.i;
            if (v4_4.size() >= 50) {
                v4_4.removeFirst();
            }
            v4_4.addLast(v3_3);
        }
        int v10_1 = v0_1.size();
        int v1_1 = 0;
        while (v1_1 < v10_1) {
            com.yunke.rpa.model.TikTokBarrageInfo v3_0 = v0_1.get(v1_1);
            v1_1++;
            com.yunke.rpa.model.TikTokBarrageInfo v3_1 = ((com.yunke.rpa.model.TikTokBarrageInfo) v3_0);
            kotlinx.coroutines.flow.q v4_1 = timber.log.Timber.a.v("TikTokScript");
            String v5_2 = com.yunke.base.utils.JsonUtils.a.d(v3_1);
            Object[] v6_1 = new StringBuilder();
            v6_1.append("收到新评论：");
            v6_1.append(v5_2);
            Object[] v6_2 = new Object[0];
            v4_1.k(v6_1.toString(), v6_2);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_1, "info");
            com.yunke.rpa.business.scripts.tiktok.d.a.setValue(v3_1);
        }
        return;
    }

    public static boolean f(int p9, int p10, j4.a p11, j4.a p12)
    {
        String v0_0 = timber.log.Timber.a;
        com.yunke.rpa.util.By v2_2 = v0_0.v("DY");
        String v7_2 = new StringBuilder();
        v7_2.append("isStopping：");
        v7_2.append(com.yunke.rpa.business.scripts.tiktok.b.c);
        v7_2.append(", isStartLive:");
        v7_2.append(com.yunke.rpa.business.scripts.tiktok.b.b);
        v7_2.append(", isReplayCommon:");
        v7_2.append(com.yunke.rpa.business.scripts.tiktok.b.e);
        v7_2.append(",  isChangedGood:");
        v7_2.append(com.yunke.rpa.business.scripts.tiktok.b.d);
        long v5_0 = new Object[0];
        v2_2.a(v7_2.toString(), v5_0);
        if ((!com.yunke.rpa.business.scripts.tiktok.b.c) && ((com.yunke.rpa.business.scripts.tiktok.b.b) && ((!com.yunke.rpa.business.scripts.tiktok.b.e) && (!com.yunke.rpa.business.scripts.tiktok.b.d)))) {
            com.yunke.rpa.business.scripts.tiktok.b.d = 1;
            com.yunke.rpa.util.By v2_6 = com.yunke.rpa.util.By.a;
            String v3_8 = v2_6.c("android.widget.Button").i("Got it").s(200);
            if (v3_8 != null) {
                v3_8.click();
                String v3_9 = new Object[0];
                v0_0.v("DY").a("点击[关闭]，退出弹框", v3_9);
                v2_6.v(1000);
            }
            boolean v9_1;
            com.yunke.rpa.business.scripts.tiktok.e.a();
            if (p9) {
                v9_1 = 0;
            } else {
                boolean v9_4;
                boolean v9_3 = com.yunke.rpa.business.scripts.douyin.i.a(v2_6, "TextView", "Shop", 1000);
                if (!v9_3) {
                    v9_4 = 0;
                } else {
                    v9_3.clicks();
                    String v3_10 = new Object[0];
                    v0_0.v("TK").a("点击：【Shop】", v3_10);
                    v2_6.v(1500);
                    v9_4 = kotlin.l.a;
                }
                if (v9_4) {
                    boolean v9_9 = v2_6.c("com.lynx.tasm.behavior.ui.LynxFlattenUI").m("Products").s(5000);
                    if (v9_9) {
                        v9_1 = com.yunke.rpa.business.scripts.tiktok.e.b(p10, v9_9.bounds().bottom);
                        com.yunke.rpa.business.scripts.tiktok.e.a();
                    } else {
                        Object[] v10_1 = new Object[0];
                        v0_0.v("TK").r("未找到：【Products】", v10_1);
                        v2_6.b();
                    }
                } else {
                    Object[] v10_2 = new Object[0];
                    v0_0.v("TK").r("未找到：【Shop】", v10_2);
                }
            }
            com.yunke.rpa.business.scripts.tiktok.b.d = 0;
            if (!v9_1) {
                if (p12 != null) {
                    p12.invoke();
                }
            } else {
                if (p11 != null) {
                    p11.invoke();
                    return v9_1;
                }
            }
            return v9_1;
        } else {
            if (p12 != null) {
                p12.invoke();
            }
            return 0;
        }
    }

    public static boolean g(String p21)
    {
        ((com.yunke.rpa.windows.a1) com.yunke.rpa.windows.a1.a.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("准备获取昵称和头像");
        int v0_9 = com.yunke.rpa.util.By.a;
        String v1_12 = v0_9.c("android.widget.FrameLayout").i(p21).s(200);
        if (v1_12 != null) {
            v1_12.click();
        }
        v0_9.v(1000);
        String v4_3 = v0_9.c("Button").i("Edit profile").s(2000);
        if (v4_3 == null) {
            String v4_6 = v0_9.x("Edit").s(2000);
            if (v4_6 != null) {
                v4_6.click();
                v0_9.v(1500);
                com.yunke.api.live.model.LiveLoginInfo v10_1 = new com.yunke.api.live.model.LiveLoginInfo(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
                String v4_8 = com.yunke.rpa.business.scripts.douyin.i.a(v0_9, "TextView", "Name", 2000);
                if (v4_8 != null) {
                    String v4_9 = v4_8.bounds();
                    String v1_14 = v0_9.c("TextView").c(v4_9.right, v4_9.top, ((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue(), v4_9.bottom).s(1000);
                    if (v1_14 != null) {
                        v10_1.setName(v1_14.text());
                        String v2_8 = v10_1.getName();
                        String v4_13 = new StringBuilder();
                        v4_13.append("nickName：");
                        v4_13.append(v2_8);
                        String v4_14 = new Object[0];
                        timber.log.Timber.a.a(v4_13.toString(), v4_14);
                    }
                }
                String v1_20 = v0_9.c("Button").m("Username, ").s(2000);
                if (v1_20 != null) {
                    String v1_2;
                    String v1_1 = v1_20.desc();
                    if (v1_1 == null) {
                        v1_2 = 0;
                    } else {
                        v1_2 = kotlin.text.StringsKt__StringsKt.m0(v1_1, "Username, ");
                    }
                    v10_1.setId(v1_2);
                    String v2_0 = v10_1.getId();
                    String v3_1 = new StringBuilder();
                    v3_1.append("id：");
                    v3_1.append(v2_0);
                    String v3_2 = new Object[0];
                    timber.log.Timber.a.a(v3_1.toString(), v3_2);
                }
                String v1_4 = v10_1.getId();
                if ((v1_4 != null) && (v1_4.length() != 0)) {
                    String v1_6 = v10_1.getName();
                    if ((v1_6 != null) && (v1_6.length() != 0)) {
                        int v0_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
                        String v1_10 = com.yunke.api.live.model.LivePlatform.TIKTOK.getValue();
                        String v2_5 = new StringBuilder();
                        v2_5.append("home_platform_login_info");
                        v2_5.append(v1_10);
                        v0_4.putString(v2_5.toString(), com.yunke.base.utils.JsonUtils.a.d(v10_1));
                        return 1;
                    }
                }
                v0_9.b();
                v0_9.v(2000);
            }
        } else {
            v4_3.click();
        }
        return 0;
    }

    public static boolean h(String p17, String p18)
    {
        timber.log.Timber$a v0_0 = p17;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "content");
        if (!com.yunke.rpa.business.scripts.tiktok.b.c) {
            if (!com.yunke.rpa.business.scripts.tiktok.b.d) {
                com.yunke.rpa.business.scripts.tiktok.b.e = 1;
                com.yunke.rpa.util.By v4 = com.yunke.rpa.util.By.a;
                Object[] v5_9 = com.yunke.rpa.business.scripts.douyin.i.a(v4, "TextView", "More", 500);
                if (v5_9 == null) {
                    Object[] v5_29 = v4.q(":id/pqi").g("FrameLayout").s(500);
                    if (v5_29 == null) {
                        timber.log.Timber$a v2_4;
                        Object[] v5_30 = com.yunke.base.YKAppContext.Companion;
                        int v10_3 = com.android.lib.base.utils.j.b(v5_30.getContext(), 49);
                        Object[] v5_32 = com.android.lib.base.utils.j.b(v5_30.getContext(), 73);
                        timber.log.Timber$a v11_3 = timber.log.Timber.a;
                        kotlin.c v12_1 = com.yunke.rpa.business.scripts.c.c;
                        int v13_3 = (((Number) v12_1.getValue()).intValue() - v10_3);
                        kotlin.c v14 = com.yunke.rpa.business.scripts.c.b;
                        String v6_10 = (((Number) v14.getValue()).intValue() - v5_32);
                        timber.log.Timber$a v2_28 = ((Number) v12_1.getValue()).intValue();
                        com.yunke.rpa.model.UiObject v7_8 = ((Number) v14.getValue()).intValue();
                        int v8_4 = new StringBuilder();
                        v8_4.append("left=");
                        v8_4.append(v13_3);
                        v8_4.append(", top=");
                        v8_4.append(v6_10);
                        v8_4.append(", right=");
                        v8_4.append(v2_28);
                        v8_4.append(", bottom=");
                        v8_4.append(v7_8);
                        String v6_12 = new Object[0];
                        v11_3.a(v8_4.toString(), v6_12);
                        timber.log.Timber$a v2_3 = v4.c("android.widget.ImageView").c((((Number) v12_1.getValue()).intValue() - v10_3), (((Number) v14.getValue()).intValue() - v5_32), ((Number) v12_1.getValue()).intValue(), ((Number) v14.getValue()).intValue()).s(2000);
                        if (v2_3 == null) {
                            v2_4 = 0;
                        } else {
                            Object[] v5_5 = new Object[0];
                            v11_3.a("点击：【More】image", v5_5);
                            v2_3.clicks();
                            v4.v(1000);
                            v2_4 = kotlin.l.a;
                        }
                        if (v2_4 == null) {
                            timber.log.Timber$a v0_1 = new Object[0];
                            v11_3.r("未找到：【More】image", v0_1);
                            com.yunke.rpa.business.scripts.tiktok.b.e = 0;
                            return 0;
                        }
                    } else {
                        v5_29.click();
                    }
                } else {
                    Object[] v5_24;
                    timber.log.Timber$a v11_0 = new Object[0];
                    timber.log.Timber.a.a("点击：【More】", v11_0);
                    Object[] v5_20 = v5_9.parent();
                    if (v5_20 == null) {
                        v5_24 = 0;
                    } else {
                        Object[] v5_22 = v5_20.parent();
                        if (v5_22 == null) {
                        } else {
                            Object[] v5_23 = v5_22.parent();
                            if (v5_23 == null) {
                            } else {
                                v5_24 = Boolean.valueOf(v5_23.click());
                            }
                        }
                    }
                    if (v5_24 == null) {
                    }
                }
                v4.v(1000);
                timber.log.Timber$a v2_7 = v4.x("Comment").s(500);
                if (v2_7 != null) {
                    timber.log.Timber$a v2_8 = v2_7.parent();
                    if (v2_8 != null) {
                        String v6_6;
                        v2_8.click();
                        v4.v(1200);
                        com.yunke.rpa.model.UiObject v7_7 = v4.c("EditText").s(500);
                        if (v7_7 == null) {
                            v6_6 = 0;
                            if (v6_6 != null) {
                                com.yunke.rpa.business.scripts.tiktok.b.e = 0;
                            } else {
                                Object[] v1_5 = new Object[0];
                                timber.log.Timber.a.r("未找到 【输入框】", v1_5);
                                com.yunke.rpa.business.scripts.tiktok.b.e = 0;
                                return 0;
                            }
                        } else {
                            v7_7.click();
                            if ((p18 != null) && ((p18.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(p18, "null")))) {
                                Object[] v5_14 = new StringBuilder();
                                v5_14.append("@");
                                v5_14.append(p18);
                                v5_14.append(" ");
                                v5_14.append(p17);
                                v0_0 = v5_14.toString();
                            }
                            v7_7.setText(v0_0);
                            v4.v(1500);
                            timber.log.Timber$a v2_13 = v4.c("EditText").s(500);
                            if (v2_13 != null) {
                                timber.log.Timber$a v2_14 = v2_13.text();
                                if ((v2_14.length() == 0) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_14, "[]"))) {
                                    Object[] v1_6 = new Object[0];
                                    timber.log.Timber.a.r("文本为空，超过字数限制", v1_6);
                                    v4.b();
                                    com.yunke.rpa.business.scripts.tiktok.b.e = 0;
                                    return 0;
                                }
                            }
                            timber.log.Timber$a v2_16 = v7_7.parent();
                            if (v2_16 != null) {
                                timber.log.Timber$a v2_17 = v2_16.parent();
                                if (v2_17 != null) {
                                    timber.log.Timber$a v2_18 = v2_17.parent();
                                    if ((v2_18 != null) && (v2_18.getChildCount() > 1)) {
                                        timber.log.Timber$a v2_19 = v2_18.getChild(1);
                                        if (v2_19.getChildCount() > 0) {
                                            v4.d(v2_19.getChild(0).unwrap());
                                            Object[] v5_21 = new Object[0];
                                            timber.log.Timber.a.a("点击【发送】", v5_21);
                                            v4.v(1500);
                                            com.yunke.rpa.business.scripts.tiktok.b.e = 0;
                                            return 1;
                                        }
                                    }
                                }
                            }
                            Object[] v1_4 = new Object[0];
                            timber.log.Timber.a.r("未找到 【发送】", v1_4);
                            com.yunke.rpa.business.scripts.tiktok.b.e = 0;
                            v6_6 = kotlin.l.a;
                        }
                        return 1;
                    }
                }
                Object[] v1_2 = new Object[0];
                timber.log.Timber.a.r("未找到：【Comment】", v1_2);
                com.yunke.rpa.business.scripts.tiktok.b.e = 0;
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean i(String p17, boolean p18, j4.l p19, j4.a p20, com.yunke.rpa.business.scripts.tiktok.a p21)
    {
        try {
            String v8_14;
            com.yunke.live.YKLiveService$Companion v4_6 = com.yunke.base.YKAppContext.Companion.getContext().getResources();
            com.yunke.rpa.business.scripts.c.c(com.yunke.rpa.business.scripts.tiktok.b.a);
            p21.start();
            com.yunke.rpa.util.By v5_1 = com.yunke.rpa.util.By.a;
            v5_1.v(5000);
            String v10_0 = v4_6.getStringArray(com.yunke.live.R$array.tk_start_script);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_0, "getStringArray(...)");
            String v14_4 = v4_6.getStringArray(com.yunke.live.R$array.tk_start_script_en);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_4, "getStringArray(...)");
            kotlin.jvm.internal.Ref$ObjectRef v11_1 = new kotlin.jvm.internal.Ref$ObjectRef();
            v11_1.element = v10_0;
            String v2_6 = com.yunke.rpa.windows.a1.a;
            ((com.yunke.rpa.windows.a1) v2_6.getValue()).getClass();
            com.yunke.rpa.windows.a1.a("准备开始直播");
            kotlin.jvm.internal.Ref$BooleanRef v13_1 = new kotlin.jvm.internal.Ref$BooleanRef();
            kotlin.jvm.internal.Ref$ObjectRef v12_1 = new kotlin.jvm.internal.Ref$ObjectRef();
            v12_1.element = "";
            int v9_1 = new com.yunke.rpa.business.scripts.tiktok.TikTokScript$startLiveBegin$1(v10_0, v11_1, v12_1, v13_1, v14_4);
            com.yunke.live.YKLiveService$Companion v4_4 = com.yunke.live.YKLiveService.Companion;
        } catch (Exception) {
            return 0;
        }
        if (v4_4.getInstance().isLiving()) {
            v9_1.invoke();
            v8_14 = Boolean.TRUE;
        } else {
            v8_14 = 0;
        }
        if (v8_14 == null) {
            if (p19 == null) {
                return 0;
            } else {
                p19.invoke("【Create】未找到");
                return 0;
            }
        } else {
            if (!v13_1.element) {
                String v8_18;
                String v8_17 = new com.yunke.rpa.business.scripts.tiktok.TikTokScript$startLiveBegin$3(v11_1, v12_1, v13_1);
                if (v4_4.getInstance().isLiving()) {
                    v8_17.invoke();
                    v8_18 = Boolean.TRUE;
                } else {
                    v8_18 = 0;
                }
                if (v8_18 == null) {
                    if (p19 != null) {
                        p19.invoke("【LIVE】未找到");
                    }
                    return 0;
                } else {
                    if (!v13_1.element) {
                        v5_1.v(2000);
                        String v8_21 = com.yunke.rpa.business.scripts.tiktok.b.g;
                        if (v8_21 != null) {
                            v8_21.b = 1;
                            if (!v8_21.isInterrupted()) {
                                Thread.interrupted();
                            }
                        }
                        com.yunke.rpa.business.scripts.tiktok.b.g = 0;
                        v5_1.v(3000);
                        if (v4_4.getInstance().isLiving()) {
                            if (p17.length() != 0) {
                                ((com.yunke.rpa.windows.a1) v2_6.getValue()).getClass();
                                com.yunke.rpa.windows.a1.a("准备添加标题");
                                if (p17.length() != 0) {
                                    String v8_4;
                                    String v8_3 = v5_1.c("android.widget.EditText").s(3000);
                                    if (v8_3 == null) {
                                        v8_4 = 0;
                                    } else {
                                        v8_3.setText(p17);
                                        v5_1.v(1500);
                                        v8_4 = kotlin.l.a;
                                    }
                                    if (v8_4 == null) {
                                        Object[] v15 = new Object[0];
                                        timber.log.Timber.a.r("未找到 标题", v15);
                                    }
                                } else {
                                }
                            } else {
                            }
                            if (p18) {
                                ((com.yunke.rpa.windows.a1) v2_6.getValue()).getClass();
                                com.yunke.rpa.windows.a1.a("准备添加封面");
                                com.yunke.rpa.business.scripts.tiktok.b.b();
                            }
                            boolean v1_3;
                            ((com.yunke.rpa.windows.a1) v2_6.getValue()).getClass();
                            com.yunke.rpa.windows.a1.a("准备开始直播");
                            boolean v1_2 = new com.yunke.rpa.business.scripts.tiktok.TikTokScript$startLiveBegin$5(v11_1, v12_1, v13_1);
                            if (v4_4.getInstance().isLiving()) {
                                v1_2.invoke();
                                v1_3 = Boolean.TRUE;
                            } else {
                                v1_3 = 0;
                            }
                            if (!v1_3) {
                                if (p19 != null) {
                                    p19.invoke("已关播");
                                }
                                return 0;
                            } else {
                                if (!v13_1.element) {
                                    boolean v1_5 = com.yunke.rpa.business.scripts.tiktok.b.f;
                                    if (v1_5) {
                                        String v2_4 = com.yunke.rpa.business.scripts.tiktok.b.a;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v2_4, "packageName");
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_5, "delegate");
                                        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v1_5;
                                        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = v2_4;
                                    }
                                    v5_1.v(5000);
                                    if (v4_4.getInstance().isLiving()) {
                                        com.yunke.rpa.business.scripts.tiktok.b.c = 0;
                                        com.yunke.rpa.business.scripts.tiktok.b.b = 1;
                                        com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
                                        p20.invoke();
                                        return 1;
                                    } else {
                                        if (p19 != null) {
                                            p19.invoke("已关播");
                                        }
                                        return 0;
                                    }
                                } else {
                                    if (p19 != null) {
                                        p19.invoke(v12_1.element);
                                    }
                                    return 0;
                                }
                            }
                        } else {
                            if (p19 != null) {
                                p19.invoke("已关播");
                            }
                            return 0;
                        }
                    } else {
                        if (p19 != null) {
                            p19.invoke(v12_1.element);
                        }
                        return 0;
                    }
                }
            } else {
                if (p19 != null) {
                    p19.invoke(v12_1.element);
                }
                return 0;
            }
        }
    }

    public static com.yunke.rpa.model.UiObject j()
    {
        int v0_7 = com.yunke.base.YKAppContext.Companion.getContext().getResources();
        int v0_4 = kotlin.collections.o.m(new String[] {v0_7.getString(com.yunke.live.R$string.tk_end_now), v0_7.getString(com.yunke.live.R$string.tk_end_now_en), "End LIVE", "End live", "结束直播"})).iterator();
        while (v0_4.hasNext()) {
            com.yunke.rpa.model.UiObject v1_2 = ((String) v0_4.next());
            com.yunke.rpa.util.By v2_1 = com.yunke.rpa.util.By.a;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            com.yunke.rpa.model.UiObject v3_2 = v2_1.i(v1_2, 2);
            if (v3_2 == null) {
                com.yunke.rpa.model.UiObject v3_4 = v2_1.x(v1_2).s(800);
                if (v3_4 == null) {
                    com.yunke.rpa.model.UiObject v1_4 = v2_1.f(v1_2).s(800);
                    if (v1_4 != null) {
                        return v1_4;
                    }
                } else {
                    return v3_4;
                }
            } else {
                return v3_2;
            }
        }
        return 0;
    }

    public static void k()
    {
        com.yunke.rpa.business.scripts.tiktok.b.b = 0;
        com.yunke.rpa.business.scripts.tiktok.b.f = 0;
        com.yunke.rpa.business.scripts.tiktok.b.d = 0;
        com.yunke.rpa.business.scripts.tiktok.b.c = 0;
        com.yunke.rpa.business.scripts.tiktok.b.e = 0;
        com.yunke.rpa.business.scripts.tiktok.b.i.clear();
        kotlinx.coroutines.flow.q v0_5 = com.yunke.rpa.business.scripts.tiktok.b.g;
        if (v0_5 != null) {
            v0_5.b = 1;
            if (!v0_5.isInterrupted()) {
                Thread.interrupted();
            }
        }
        com.yunke.rpa.business.scripts.tiktok.b.g = 0;
        com.yunke.rpa.business.scripts.tiktok.d.b.setValue("");
        com.yunke.rpa.business.scripts.tiktok.d.a.setValue(0);
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
        return;
    }

    public static void l()
    {
        com.yunke.rpa.util.By v0 = com.yunke.rpa.util.By.a;
        if (com.yunke.rpa.business.scripts.douyin.i.a(v0, "TextView", "Cover uploading", 10) != null) {
            v0.v(1500);
            com.yunke.rpa.business.scripts.tiktok.b.l();
        }
        return;
    }
}
