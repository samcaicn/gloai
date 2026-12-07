package com.yunke.rpa.business;
public final class d {
    public static com.yunke.rpa.business.newinteraction.c a;
    public static com.yunke.rpa.business.datareport.h b;
    public static com.yunke.api.live.model.LiveInfo c;
    public static String d;
    public static com.yunke.rpa.business.scripts.custom.b e;
    public static kotlinx.coroutines.u1 f;
    public static kotlinx.coroutines.u1 g;
    public static com.yunke.live.business.director.studio.engine.script.InteractiveSpeechManager h;
    public static final java.util.Set i;

    static d()
    {
        com.yunke.rpa.business.d.i = java.util.Collections.synchronizedSet(new java.util.LinkedHashSet());
        return;
    }

    public d()
    {
        return;
    }

    public static void a()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.business.RPAManager$hideDebugWindow$1(0), 3, 0);
        return;
    }

    public static void b(com.yunke.api.live.model.LiveInfo p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "liveInfo");
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.business.RPAManager$showOrHideWindow$1(1, p14, 0, 0), 3, 0);
        kotlinx.coroutines.u1 v1_0 = com.yunke.rpa.business.d.e;
        if (v1_0 != null) {
            v1_0.c();
        }
        com.yunke.rpa.business.d.e = 0;
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.RPAManager$onStartLiveSuccess$1(p14, 0), 3, 0);
        kotlinx.coroutines.u1 v1_1 = com.yunke.rpa.business.d.f;
        if (v1_1 != null) {
            kotlinx.coroutines.u1$a.b(v1_1, 0, 1, 0);
        }
        com.yunke.rpa.business.d.f = 0;
        com.yunke.rpa.business.d.f = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.RPAManager$startCheckLiveStop$1(p14, 0), 3, 0);
        return;
    }

    public static final void c(com.yunke.api.live.model.LiveInfo p9, String p10)
    {
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.k("开播脚本执行失败", v1_1);
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.RPAManager$onStartLiveFailed$1(p9, p10, 0), 3, 0);
        return;
    }

    public static void d(com.yunke.api.live.model.LivePlatform p1, int p2, int p3, j4.a p4, j4.a p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "livePlatform");
        com.yunke.rpa.business.d.a();
        com.yunke.rpa.business.RPAManager$changeGoodsExplain$innerOnSuccess$1 v0_2 = new com.yunke.rpa.business.RPAManager$changeGoodsExplain$innerOnSuccess$1(p4);
        com.yunke.rpa.business.RPAManager$changeGoodsExplain$innerOnFailure$1 v4_2 = new com.yunke.rpa.business.RPAManager$changeGoodsExplain$innerOnFailure$1(p5);
        com.yunke.rpa.business.RPAManager$changeGoodsExplain$4 v1_1 = com.yunke.rpa.business.a.a[p1.ordinal()];
        if (v1_1 == 1) {
            com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$changeGoodsExplain$1(p2, p3, v0_2, v4_2));
            return;
        } else {
            if (v1_1 == 2) {
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$changeGoodsExplain$2(p2, p3, v0_2, v4_2));
                return;
            } else {
                if (v1_1 == 6) {
                    com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$changeGoodsExplain$3(p2, p3, v0_2, v4_2));
                    return;
                } else {
                    if (v1_1 == 7) {
                        com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$changeGoodsExplain$5(p2, p3, v0_2, v4_2));
                        return;
                    } else {
                        if (v1_1 == 8) {
                            com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$changeGoodsExplain$4(p2, p3, v0_2, v4_2));
                            return;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    public static void e(com.yunke.rpa.model.db.EndLiveEntity p15)
    {
        kotlinx.coroutines.u1 v0_0 = com.yunke.rpa.business.d.g;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        com.yunke.rpa.business.d.g = 0;
        kotlinx.coroutines.u1 v0_1 = com.yunke.rpa.business.d.f;
        if (v0_1 != null) {
            kotlinx.coroutines.u1$a.b(v0_1, 0, 1, 0);
        }
        com.yunke.rpa.business.d.f = 0;
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.business.RPAManager$stopLiveManual$1(0), 3, 0);
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.RPAManager$stopLiveManual$2(p15, 0), 3, 0);
        return;
    }

    public static void f(Long p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "liveTaskId");
        com.yunke.rpa.business.RPAManager$stopLive$onSuccess$1 v2_3 = new Object[0];
        timber.log.Timber.a.v("RPA").k("stopLive", v2_3);
        com.yunke.rpa.business.RPAManager$stopLive$onNotFoundCloseLiveButton$1 v0_1 = com.yunke.rpa.business.d.g;
        if (v0_1 != null) {
            kotlinx.coroutines.u1$a.b(v0_1, 0, 1, 0);
        }
        com.yunke.rpa.business.d.g = 0;
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.business.RPAManager$stopLive$1(0), 3, 0);
        com.yunke.rpa.business.RPAManager$stopLive$onNotFoundCloseLiveButton$1 v0_3 = com.yunke.rpa.business.d.e;
        if (v0_3 != null) {
            v0_3.c();
        }
        com.yunke.rpa.business.d.e = 0;
        com.yunke.rpa.business.RPAManager$stopLive$onNotFoundCloseLiveButton$1 v0_4 = com.yunke.rpa.business.d.f;
        if (v0_4 != null) {
            kotlinx.coroutines.u1$a.b(v0_4, 0, 1, 0);
        }
        int v4_4;
        com.yunke.rpa.business.d.f = 0;
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.RPAManager$stopLive$2(0), 3, 0);
        com.yunke.rpa.business.RPAManager$stopLive$onSuccess$1 v2_2 = new com.yunke.rpa.business.RPAManager$stopLive$onSuccess$1(com.yunke.rpa.business.d.c);
        com.yunke.rpa.business.RPAManager$stopLive$onNotFoundCloseLiveButton$1 v0_6 = com.yunke.rpa.business.RPAManager$stopLive$onNotFoundCloseLiveButton$1.INSTANCE;
        int v4_2 = com.yunke.rpa.business.d.c;
        if (v4_2 == 0) {
            v4_4 = 0;
        } else {
            int v4_3 = v4_2.getTaskInfo();
            if (v4_3 == 0) {
            } else {
                v4_4 = v4_3.getLivePlatform();
            }
        }
        int v4_6;
        if (v4_4 != 0) {
            v4_6 = com.yunke.rpa.business.a.a[v4_4.ordinal()];
        } else {
            v4_6 = -1;
        }
        switch (v4_6) {
            case 1:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$stopLive$3(p10, v0_6, v2_2, p11));
                return;
            case 2:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$stopLive$4(v0_6, v2_2, p10, p11));
                return;
            case 3:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$stopLive$5(v0_6, v2_2, p10, p11));
                return;
            case 4:
                if (com.yunke.api.home.h.a.a()) {
                    com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$stopLive$7(v0_6, v2_2, p10, p11));
                    return;
                } else {
                    com.yunke.rpa.business.scripts.wechatvideo.g.c(v0_6, v2_2, 0);
                    v2_2.invoke();
                    return;
                }
            case 5:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$stopLive$8(v2_2));
                return;
            case 6:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$stopLive$6(p10, v0_6, v2_2, p11));
                return;
            case 7:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$stopLive$9(v2_2));
                return;
            case 8:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$stopLive$10(v0_6, v2_2, p10, p11));
                return;
            case 9:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$stopLive$11(v0_6, v2_2));
                return;
            case 10:
                com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
                com.yunke.rpa.business.d.e(0);
                return;
            case 11:
                com.yunke.rpa.business.RPAManager$stopLive$12 v10_5 = com.yunke.rpa.business.d.e;
                if (v10_5 == null) {
                } else {
                    v10_5.c();
                }
                break;
            case 12:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$stopLive$12(v0_6, v2_2));
                return;
            case 13:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$stopLive$13(v0_6, v2_2, p10, p11));
                return;
            default:
        }
        return;
    }

    public static void g(Long p9, String p10, String p11, String p12)
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.RPAManager$onStopLiveFailed$1(p9, p10, 1, 1, p11, p12, 0), 3, 0);
        return;
    }

    public static void h()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.RPAManager$showDebugWindowIfNeed$1(0), 3, 0);
        return;
    }

    public static void i(com.yunke.api.live.model.LiveInfo p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "liveInfo");
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.business.RPAManager$reset$1(0), 3, 0);
        kotlinx.coroutines.u1 v1_0 = com.yunke.rpa.business.d.g;
        if (v1_0 != null) {
            kotlinx.coroutines.u1$a.b(v1_0, 0, 1, 0);
        }
        com.yunke.rpa.business.d.g = 0;
        kotlinx.coroutines.u1 v1_4 = com.yunke.rpa.business.d.b;
        if (v1_4 != null) {
            v1_4.e();
        }
        com.yunke.rpa.business.d.b = 0;
        kotlinx.coroutines.u1 v1_8 = com.yunke.rpa.business.d.e;
        if (v1_8 != null) {
            v1_8.c();
        }
        com.yunke.rpa.business.d.e = 0;
        kotlinx.coroutines.u1 v1_9 = com.yunke.rpa.business.d.a;
        if (v1_9 != null) {
            v1_9.c();
        }
        kotlinx.coroutines.u1 v1_15;
        com.yunke.rpa.business.d.a = 0;
        com.yunke.rpa.business.d.i.clear();
        com.yunke.rpa.business.d.c = p14;
        kotlinx.coroutines.u1 v1_13 = p14.getTaskInfo().getLiveUrl();
        if ((v1_13 != null) && (v1_13.length() != 0)) {
            v1_15 = 0;
        } else {
            v1_15 = 1;
        }
        String v4_8;
        kotlinx.coroutines.u1 v1_16 = (v1_15 ^ 1);
        com.yunke.rpa.business.d.d = p14.getRealRoomCode();
        String v4_5 = p14.getTaskInfo().getLiveTitle();
        if ((v4_5 != null) && (v4_5.length() != 0)) {
            v4_8 = p14.getTaskInfo().getLiveTitle();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_8);
        } else {
            v4_8 = "";
        }
        android.content.ComponentName v5_3 = timber.log.Timber.a;
        int v6_15 = p14.getTaskInfo().getLiveTitle();
        kotlinx.coroutines.m0 v8_7 = p14.getTaskInfo().getLiveUrl();
        int v9_4 = new StringBuilder();
        v9_4.append("传入的liveTitle");
        v9_4.append(v6_15);
        v9_4.append("---");
        v9_4.append(v8_7);
        kotlinx.coroutines.m0 v8_8 = new Object[0];
        v5_3.k(v9_4.toString(), v8_8);
        if ((p14.getTaskInfo().getLivePlatform() != com.yunke.api.live.model.LivePlatform.CUSTOM) && ((p14.getTaskInfo().getLivePlatform() != com.yunke.api.live.model.LivePlatform.TEST) && ((p14.getTaskInfo().getLivePlatform() != com.yunke.api.live.model.LivePlatform.WX_VIDEO) || (com.yunke.api.home.h.a.a())))) {
            com.yunke.rpa.business.d.a();
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.business.RPAManager$startWindow$1(p14.getTaskInfo().getLivePlatform(), 0), 3, 0);
        }
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
        com.yunke.rpa.business.scripts.f.b();
        switch (com.yunke.rpa.business.a.a[p14.getTaskInfo().getLivePlatform().ordinal()]) {
            case 1:
                com.yunke.rpa.business.scripts.custom.b v0_25 = com.yunke.base.utils.MDMUtils.a;
                kotlinx.coroutines.u1 v3_3 = com.yunke.base.YKAppContext.Companion;
                v0_25.b(v3_3.getContext(), new android.content.ComponentName("com.ss.android.ugc.aweme", "com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity"), 1);
                v0_25.b(v3_3.getContext(), new android.content.ComponentName("com.ss.android.ugc.aweme", "com.ss.android.ugc.aweme.app.TransDeepLinkHandlerActivity"), 1);
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$startLive$1(p14, v4_8, v1_16));
                return;
            case 2:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$startLive$2(p14, v4_8, v1_16));
                return;
            case 3:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$startLive$3(p14, v4_8, v1_16));
                return;
            case 4:
                if (!com.yunke.api.home.h.a.a()) {
                    kotlinx.coroutines.u1 v1_5 = p14.getPlatformPackage();
                    if (v1_5 == null) {
                        v1_5 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformPackage(p14.getTaskInfo().getLivePlatform());
                    }
                    String v4_1 = p14.getLiveTaskId();
                    if ((v4_1 != null) && (v4_1.length() != 0)) {
                        kotlinx.coroutines.u1 v3_2 = com.yunke.rpa.business.d.g;
                        if (v3_2 != null) {
                            kotlinx.coroutines.u1$a.b(v3_2, 0, 1, 0);
                        }
                        com.yunke.rpa.business.d.g = 0;
                        com.yunke.rpa.business.d.g = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.RPAManager$startLivePresenceReport$1(v4_1, 0), 3, 0);
                    } else {
                        kotlinx.coroutines.u1 v2_2 = new Object[0];
                        v5_3.r("本地开播上报跳过：liveTaskId 为空", v2_2);
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "liveInfo");
                    com.yunke.rpa.business.scripts.custom.b v0_18 = new com.yunke.rpa.business.scripts.custom.b(p14, v1_5);
                    com.yunke.rpa.business.d.e = v0_18;
                    v0_18.a();
                    return;
                } else {
                    com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$startLive$4(p14, v4_8, v1_16));
                    return;
                }
            case 5:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$startLive$5(p14, v4_8, v1_16));
                return;
            case 6:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$startLive$6(p14, v4_8, v1_16));
                return;
            case 7:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$startLive$7(p14, v4_8, v1_16));
                return;
            case 8:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$startLive$8(p14, v4_8, v1_16));
                return;
            case 9:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$startLive$9(p14, v4_8, v1_16));
                return;
            case 10:
                com.yunke.rpa.business.d.b(p14);
                return;
            case 11:
                kotlinx.coroutines.u1 v1_1 = p14.getLiveTaskId();
                if ((v1_1 != null) && (v1_1.length() != 0)) {
                    kotlinx.coroutines.u1 v3_1 = com.yunke.rpa.business.d.g;
                    if (v3_1 != null) {
                        kotlinx.coroutines.u1$a.b(v3_1, 0, 1, 0);
                    }
                    com.yunke.rpa.business.d.g = 0;
                    com.yunke.rpa.business.d.g = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.RPAManager$startLivePresenceReport$1(v1_1, 0), 3, 0);
                } else {
                    kotlinx.coroutines.u1 v1_3 = new Object[0];
                    v5_3.r("本地开播上报跳过：liveTaskId 为空", v1_3);
                }
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "liveInfo");
                com.yunke.rpa.business.scripts.custom.b v0_6 = new com.yunke.rpa.business.scripts.custom.b(p14, 0);
                com.yunke.rpa.business.d.e = v0_6;
                v0_6.a();
                return;
            case 12:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$startLive$10(p14, v4_8, v1_16));
                return;
            case 13:
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.RPAManager$startLive$11(p14, v4_8, v1_16));
                return;
            default:
                return;
        }
    }

    public static void j(com.yunke.api.live.model.LiveInfo p11)
    {
        if (p11 != null) {
            Object[] v0_0 = p11.getHumanRoomId();
            if (v0_0 != null) {
                String v1_0 = p11.getHumanType();
                if ((v1_0 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_0))) {
                    kotlin.jvm.internal.Ref$ObjectRef v2_1 = new kotlin.jvm.internal.Ref$ObjectRef();
                    int v3_0 = p11.getHumanScriptId();
                    v2_1.element = v3_0;
                    if (v3_0 == 0) {
                        int v3_2 = p11.getComponents().iterator();
                        while (v3_2.hasNext()) {
                            int v5_1 = v3_2.next();
                            if ((((com.yunke.api.studio.model.BaseComponent) v5_1) instanceof com.yunke.api.studio.model.DigitalPersonComponent)) {
                            }
                            int v5_2;
                            if (!(v5_1 instanceof com.yunke.api.studio.model.DigitalPersonComponent)) {
                                v5_2 = 0;
                            } else {
                                v5_2 = ((com.yunke.api.studio.model.DigitalPersonComponent) v5_1);
                            }
                            int v3_4;
                            if (v5_2 == 0) {
                                v3_4 = 0;
                            } else {
                                v3_4 = Integer.valueOf(v5_2.getScriptId());
                            }
                            v2_1.element = v3_4;
                        }
                        v5_1 = 0;
                    }
                    if (p11.isBaiduDigitalType()) {
                        timber.log.Timber$a v11_2 = v2_1.element;
                        if ((v11_2 == null) || (((Integer) v11_2).intValue() == 0)) {
                            Object[] v0_2 = new Object[0];
                            timber.log.Timber.a.r("tryStopDigitalLiveStream error : humanScriptId null", v0_2);
                            return;
                        }
                    }
                    if (com.yunke.rpa.business.d.i.add(v0_0)) {
                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.RPAManager$tryStopDigitalLiveStream$2(v1_0, v0_0, v2_1, 0), 3, 0);
                        return;
                    }
                }
            }
        }
        return;
    }
}
