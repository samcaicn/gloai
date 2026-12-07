package com.yunke.rpa.business.scripts;
public final class c {
    public static final com.yunke.rpa.business.scripts.c a;
    public static final kotlin.c b;
    public static final kotlin.c c;

    static c()
    {
        com.yunke.rpa.business.scripts.c.a = new com.yunke.rpa.business.scripts.c();
        com.yunke.rpa.business.scripts.c.b = kotlin.d.a(com.yunke.rpa.business.scripts.CommonScript$screenHeight$2.INSTANCE);
        com.yunke.rpa.business.scripts.c.c = kotlin.d.a(com.yunke.rpa.business.scripts.CommonScript$screenWidth$2.INSTANCE);
        return;
    }

    public c()
    {
        return;
    }

    public static void c(String p16)
    {
        String v14_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "pkg");
        com.yunke.base.YKAppContext v1_2 = com.yunke.base.YKAppContext.Companion;
        com.yunke.base.YKAppContext v2 = v1_2.getContext();
        com.yunke.rpa.util.By v3_0 = com.yunke.base.utils.ServiceManager.a.c().isIgnoringBatteryOptimizations(v1_2.getContext().getPackageName());
        long v4_5 = com.android.lib.base.utils.a.a(p16);
        timber.log.Timber$a v5 = timber.log.Timber.a;
        Object[] v6_2 = com.yunke.rpa.util.d.a(v1_2.getContext(), p16);
        long v7_1 = com.yunke.rpa.util.d.c(com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.b);
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("startLive versionName=");
        v8_1.append(v6_2);
        v8_1.append(", ignoringBattery=");
        v8_1.append(v3_0);
        v8_1.append(", AccessibilityService state=");
        v8_1.append(v7_1);
        long v7_2 = new Object[0];
        v5.a(v8_1.toString(), v7_2);
        com.yunke.rpa.util.d.e(v1_2.getContext(), p16);
        com.yunke.rpa.util.By v3_4 = com.yunke.rpa.util.By.a;
        v3_4.v(1000);
        int v9_5 = com.yunke.rpa.windows.a1.a;
        StringBuilder v10_13 = ((com.yunke.rpa.windows.a1) v9_5.getValue());
        String v11_1 = new StringBuilder();
        v11_1.append("进入");
        v11_1.append(v4_5);
        v11_1.append("设置页");
        String v11_2 = v11_1.toString();
        v10_13.getClass();
        com.yunke.rpa.windows.a1.a(v11_2);
        StringBuilder v10_15 = v2.getString(com.yunke.guitask.R$string.rpa_force_stop);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_15, "getString(...)");
        StringBuilder v10_16 = com.yunke.rpa.util.By.k(v3_4, v10_15, 0, 2, 0);
        if (v10_16 != null) {
            v14_1 = 0;
        } else {
            v14_1 = 1;
        }
        StringBuilder v10_17;
        if (v10_16 == null) {
            v10_17 = 0;
        } else {
            v10_16.clicks();
            v10_17 = kotlin.l.a;
        }
        StringBuilder v15_1 = new StringBuilder();
        v15_1.append("forceStopNode=");
        v15_1.append(v14_1);
        v15_1.append(" click=");
        v15_1.append(v10_17);
        String v12_9 = new Object[0];
        v5.a(v15_1.toString(), v12_9);
        v3_4.v(1000);
        StringBuilder v10_20 = v2.getString(com.yunke.guitask.R$string.rpa_force_stop);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_20, "getString(...)");
        StringBuilder v10_22 = v3_4.x(v10_20).s(500);
        if (v10_22 != null) {
            v10_22.click();
        }
        v3_4.v(1000);
        StringBuilder v10_1 = v2.getString(com.yunke.guitask.R$string.rpa_sure);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "getString(...)");
        StringBuilder v10_3 = v3_4.x(v10_1).s(500);
        if (v10_3 == null) {
            StringBuilder v10_5 = v2.getString(com.yunke.guitask.R$string.rpa_ok);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_5, "getString(...)");
            v10_3 = v3_4.x(v10_5).s(500);
        }
        if (v10_3 == null) {
            StringBuilder v10_8 = v2.getString(com.yunke.guitask.R$string.rpa_force_stop);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_8, "getString(...)");
            v10_3 = v3_4.x(v10_8).s(500);
        }
        String v12_2;
        int v9_1 = ((com.yunke.rpa.windows.a1) v9_5.getValue());
        String v12_1 = new StringBuilder();
        v12_1.append("启动");
        v12_1.append(v4_5);
        v12_1.append("中");
        long v4_3 = v12_1.toString();
        v9_1.getClass();
        com.yunke.rpa.windows.a1.a(v4_3);
        if (v10_3 == null) {
            v12_2 = 0;
        } else {
            v12_2 = 1;
        }
        long v4_4;
        if (v10_3 == null) {
            v4_4 = 0;
        } else {
            v4_4 = v10_3.text();
        }
        int v9_2;
        if (v10_3 == null) {
            v9_2 = 0;
        } else {
            v9_2 = Boolean.valueOf(v10_3.clickable());
        }
        int v13_1;
        if (v10_3 == null) {
            v13_1 = 0;
        } else {
            v10_3.clicks();
            v13_1 = kotlin.l.a;
        }
        StringBuilder v10_11 = new StringBuilder();
        v10_11.append("startLive app node!=null ");
        v10_11.append(v12_2);
        v10_11.append(" text=");
        v10_11.append(v4_4);
        v10_11.append(" clickable=");
        v10_11.append(v9_2);
        v10_11.append("click=");
        v10_11.append(v13_1);
        Object[] v6_0 = new Object[0];
        v5.a(v10_11.toString(), v6_0);
        v3_4.v(1000);
        com.yunke.rpa.util.d.d(v1_2.getContext(), p16);
        v3_4.v(1000);
        com.yunke.rpa.model.UiObject v0_2 = v2.getString(com.yunke.guitask.R$string.rpa_always_allow);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "getString(...)");
        com.yunke.rpa.model.UiObject v0_4 = v3_4.x(v0_2).s(500);
        if (v0_4 != null) {
            v0_4.click();
        }
        com.yunke.rpa.model.UiObject v0_6 = v2.getString(com.yunke.guitask.R$string.rpa_open);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "getString(...)");
        com.yunke.rpa.model.UiObject v0_8 = v3_4.x(v0_6).s(500);
        if (v0_8 != null) {
            v0_8.click();
        }
        return;
    }

    public static void d(String p1, j4.a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "pkg");
        com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.scripts.CommonScript$forceStopApp$1(p1, p2));
        return;
    }

    public final Object a(String p17, kotlin.coroutines.jvm.internal.ContinuationImpl p18)
    {
        com.yunke.rpa.model.UiObject v1_1;
        if (!(p18 instanceof com.yunke.rpa.business.scripts.CommonScript$forceStopAppKt$1)) {
            v1_1 = new com.yunke.rpa.business.scripts.CommonScript$forceStopAppKt$1(this, p18);
        } else {
            v1_1 = ((com.yunke.rpa.business.scripts.CommonScript$forceStopAppKt$1) p18);
            com.yunke.rpa.model.UiObject v2_11 = ((com.yunke.rpa.business.scripts.CommonScript$forceStopAppKt$1) p18).label;
            if ((v2_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.CommonScript$forceStopAppKt$1) p18).label = (v2_11 - -2147483648);
            }
        }
        com.yunke.rpa.business.scripts.CommonScript$forceStopAppKt$1 v5 = v1_1;
        kotlin.l v0_11;
        com.yunke.rpa.model.UiObject v2_2;
        kotlin.l v0_17;
        com.yunke.rpa.model.UiObject v1_2;
        kotlin.l v0_5 = v5.result;
        com.yunke.rpa.model.UiObject v1_3 = kotlin.coroutines.intrinsics.a.e();
        int v8 = 1;
        kotlin.l v14 = 0;
        switch (v5.label) {
            case 0:
                kotlin.e.b(v0_5);
                com.yunke.rpa.util.d.e(com.yunke.base.YKAppContext.Companion.getContext(), p17);
                v5.L$0 = 0;
                v5.label = 1;
                if (com.yunke.rpa.util.ByKt.a.i(1000, v5) != v1_3) {
                    v0_17 = 0;
                    int v3_17 = com.yunke.base.YKAppContext.Companion.getContext().getString(com.yunke.guitask.R$string.rpa_force_stop);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_17, "getString(...)");
                    v5.L$0 = v0_17;
                    v5.label = 2;
                    com.yunke.rpa.model.UiObject v2_14 = com.yunke.rpa.util.ByKt.f(com.yunke.rpa.util.ByKt.a, v3_17, 0, v5, 2, 0);
                    if (v2_14 != v1_3) {
                        v2_2 = v0_17;
                        v0_5 = v2_14;
                        kotlin.l v0_22 = ((com.yunke.rpa.model.UiObject) v0_5);
                        if (v0_22 != null) {
                            v8 = 0;
                        }
                        if (v0_22 != null) {
                            v0_22.clicks();
                            v14 = kotlin.l.a;
                        }
                        kotlin.l v0_24 = new StringBuilder();
                        v0_24.append("startLive--------forceStopNode=");
                        v0_24.append(v8);
                        v0_24.append(" click=");
                        v0_24.append(v14);
                        Object[] v4_8 = new Object[0];
                        timber.log.Timber.a.a(v0_24.toString(), v4_8);
                        v5.L$0 = v2_2;
                        v5.label = 3;
                        if (com.yunke.rpa.util.ByKt.a.i(1000, v5) != v1_3) {
                            int v3_3 = com.yunke.base.YKAppContext.Companion.getContext().getString(com.yunke.guitask.R$string.rpa_force_stop);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "getString(...)");
                            kotlin.l v0_4 = com.yunke.rpa.util.ByKt.a.j(v3_3);
                            v5.L$0 = v2_2;
                            v5.label = 4;
                            v0_5 = v0_4.v(500, v5);
                            if (v0_5 != v1_3) {
                                kotlin.l v0_6 = ((com.yunke.rpa.model.UiObject) v0_5);
                                if (v0_6 != null) {
                                    v0_6.clicks();
                                }
                                v5.L$0 = v2_2;
                                v5.label = 5;
                                if (com.yunke.rpa.util.ByKt.a.i(1000, v5) != v1_3) {
                                    int v3_8 = com.yunke.base.YKAppContext.Companion.getContext().getString(com.yunke.guitask.R$string.rpa_sure);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "getString(...)");
                                    kotlin.l v0_10 = com.yunke.rpa.util.ByKt.a.j(v3_8);
                                    v5.L$0 = v2_2;
                                    v5.label = 6;
                                    v0_5 = v0_10.v(500, v5);
                                    if (v0_5 != v1_3) {
                                        v0_11 = ((com.yunke.rpa.model.UiObject) v0_5);
                                        if (v0_11 != null) {
                                        } else {
                                            int v3_12 = com.yunke.base.YKAppContext.Companion.getContext().getString(com.yunke.guitask.R$string.rpa_force_stop);
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_12, "getString(...)");
                                            kotlin.l v0_13 = com.yunke.rpa.util.ByKt.a.j(v3_12);
                                            v5.L$0 = v2_2;
                                            v5.label = 7;
                                            v0_5 = v0_13.v(500, v5);
                                            if (v0_5 != v1_3) {
                                                v1_2 = v2_2;
                                                v0_11 = ((com.yunke.rpa.model.UiObject) v0_5);
                                                v2_2 = v1_2;
                                            } else {
                                                return v1_3;
                                            }
                                        }
                                    } else {
                                        return v1_3;
                                    }
                                } else {
                                    return v1_3;
                                }
                            } else {
                                return v1_3;
                            }
                        } else {
                            return v1_3;
                        }
                    } else {
                        return v1_3;
                    }
                } else {
                    return v1_3;
                }
            case 1:
                com.yunke.rpa.model.UiObject v2_10 = ((j4.a) v5.L$0);
                kotlin.e.b(v0_5);
                v0_17 = v2_10;
                break;
            case 2:
                v2_2 = ((j4.a) v5.L$0);
                kotlin.e.b(v0_5);
                break;
            case 3:
                v2_2 = ((j4.a) v5.L$0);
                kotlin.e.b(v0_5);
                break;
            case 4:
                v2_2 = ((j4.a) v5.L$0);
                kotlin.e.b(v0_5);
                break;
            case 5:
                v2_2 = ((j4.a) v5.L$0);
                kotlin.e.b(v0_5);
                break;
            case 6:
                v2_2 = ((j4.a) v5.L$0);
                kotlin.e.b(v0_5);
                break;
            case 7:
                v1_2 = ((j4.a) v5.L$0);
                kotlin.e.b(v0_5);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v0_11 != null) {
            v0_11.clicks();
        }
        if (v2_2 != null) {
            v2_2.invoke();
        }
        return kotlin.l.a;
    }

    public final Object b(kotlin.coroutines.c p17)
    {
        String v1_2 = ((com.yunke.rpa.business.scripts.CommonScript$forceStopAndRestartAppKt$1) p17);
        String v2_17 = ((com.yunke.rpa.business.scripts.CommonScript$forceStopAndRestartAppKt$1) p17).label;
        if ((v2_17 & -2147483648) == 0) {
            v1_2 = new com.yunke.rpa.business.scripts.CommonScript$forceStopAndRestartAppKt$1(this, p17);
        } else {
            ((com.yunke.rpa.business.scripts.CommonScript$forceStopAndRestartAppKt$1) p17).label = (v2_17 - -2147483648);
        }
        com.yunke.rpa.business.scripts.CommonScript$forceStopAndRestartAppKt$1 v5 = v1_2;
        int v3_6;
        int v4_4;
        Object v0_5;
        int v3_8;
        String v2_11;
        String v10_2;
        Object v0_20;
        int v3_22;
        String v2_9;
        Object v0_3 = v5.result;
        String v1_1 = kotlin.coroutines.intrinsics.a.e();
        String v8_0 = 1;
        switch (v5.label) {
            case 0:
                kotlin.e.b(v0_3);
                Object v0_43 = com.yunke.base.YKAppContext.Companion;
                v3_22 = v0_43.getContext();
                String v2_32 = com.yunke.base.utils.ServiceManager.a.c().isIgnoringBatteryOptimizations(v0_43.getContext().getPackageName());
                int v4_16 = com.android.lib.base.utils.a.a(0);
                int v7_1 = com.yunke.rpa.util.d.a(v0_43.getContext(), 0);
                StringBuilder v9_0 = com.yunke.rpa.util.d.c(com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.b);
                String v10_1 = new StringBuilder();
                v10_1.append("startLive versionName=");
                v10_1.append(v7_1);
                v10_1.append(", ignoringBattery=");
                v10_1.append(v2_32);
                v10_1.append(", AccessibilityService state=");
                v10_1.append(v9_0);
                int v7_3 = new Object[0];
                timber.log.Timber.a.a(v10_1.toString(), v7_3);
                com.yunke.rpa.util.d.e(v0_43.getContext(), 0);
                v5.L$0 = 0;
                v5.L$1 = v3_22;
                v5.L$2 = v4_16;
                v5.label = 1;
                if (com.yunke.rpa.util.ByKt.a.i(1000, v5) != v1_1) {
                    v0_5 = v4_16;
                    v10_2 = 0;
                    StringBuilder v9_1 = v3_22;
                    int v3_1 = new StringBuilder();
                    v3_1.append("进入");
                    v3_1.append(v0_5);
                    v3_1.append("设置页");
                    int v3_2 = v3_1.toString();
                    ((com.yunke.rpa.windows.a1) com.yunke.rpa.windows.a1.a.getValue()).getClass();
                    com.yunke.rpa.windows.a1.a(v3_2);
                    int v3_4 = v9_1.getString(com.yunke.guitask.R$string.rpa_force_stop);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "getString(...)");
                    v5.L$0 = v10_2;
                    v5.L$1 = v9_1;
                    v5.L$2 = v0_5;
                    v5.label = 2;
                    String v2_8 = com.yunke.rpa.util.ByKt.f(com.yunke.rpa.util.ByKt.a, v3_4, 0, v5, 2, 0);
                    if (v2_8 != v1_1) {
                        v2_9 = v0_5;
                        v0_3 = v2_8;
                        v3_6 = v9_1;
                        v4_4 = v10_2;
                        int v7_5;
                        Object v0_6 = ((com.yunke.rpa.model.UiObject) v0_3);
                        if (v0_6 != null) {
                            v7_5 = 0;
                        } else {
                            v7_5 = 1;
                        }
                        Object v0_7;
                        if (v0_6 == null) {
                            v0_7 = 0;
                        } else {
                            v0_7 = d4.a.a(v0_6.click());
                        }
                        StringBuilder v9_3 = new StringBuilder();
                        v9_3.append("forceStopNode=");
                        v9_3.append(v7_5);
                        v9_3.append(" click=");
                        v9_3.append(v0_7);
                        int v7_7 = new Object[0];
                        timber.log.Timber.a.a(v9_3.toString(), v7_7);
                        v5.L$0 = v4_4;
                        v5.L$1 = v3_6;
                        v5.L$2 = v2_9;
                        v5.label = 3;
                        if (com.yunke.rpa.util.ByKt.a.i(1000, v5) != v1_1) {
                            long v6_7 = v3_6.getString(com.yunke.guitask.R$string.rpa_force_stop);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_7, "getString(...)");
                            Object v0_13 = com.yunke.rpa.util.ByKt.a.j(v6_7);
                            v5.L$0 = v4_4;
                            v5.L$1 = v3_6;
                            v5.L$2 = v2_9;
                            v5.label = 4;
                            v0_3 = v0_13.v(500, v5);
                            if (v0_3 != v1_1) {
                                Object v0_14 = ((com.yunke.rpa.model.UiObject) v0_3);
                                if (v0_14 != null) {
                                    d4.a.a(v0_14.click());
                                }
                                v5.L$0 = v4_4;
                                v5.L$1 = v3_6;
                                v5.L$2 = v2_9;
                                v5.label = 5;
                                if (com.yunke.rpa.util.ByKt.a.i(1000, v5) != v1_1) {
                                    long v6_13 = v3_6.getString(com.yunke.guitask.R$string.rpa_sure);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_13, "getString(...)");
                                    Object v0_19 = com.yunke.rpa.util.ByKt.a.j(v6_13);
                                    v5.L$0 = v4_4;
                                    v5.L$1 = v3_6;
                                    v5.L$2 = v2_9;
                                    v5.label = 6;
                                    v0_3 = v0_19.v(500, v5);
                                    if (v0_3 != v1_1) {
                                        v0_20 = ((com.yunke.rpa.model.UiObject) v0_3);
                                        if (v0_20 != null) {
                                            int v7_9 = new StringBuilder();
                                            v7_9.append("启动");
                                            v7_9.append(v2_9);
                                            v7_9.append("中");
                                            String v2_14 = v7_9.toString();
                                            ((com.yunke.rpa.windows.a1) com.yunke.rpa.windows.a1.a.getValue()).getClass();
                                            com.yunke.rpa.windows.a1.a(v2_14);
                                            if (v0_20 == null) {
                                                v8_0 = 0;
                                            }
                                            long v6_23;
                                            if (v0_20 == null) {
                                                v6_23 = 0;
                                            } else {
                                                v6_23 = v0_20.text();
                                            }
                                            int v7_10;
                                            if (v0_20 == null) {
                                                v7_10 = 0;
                                            } else {
                                                v7_10 = d4.a.a(v0_20.clickable());
                                            }
                                            Object v0_23;
                                            if (v0_20 == null) {
                                                v0_23 = 0;
                                            } else {
                                                v0_23 = d4.a.a(v0_20.click());
                                            }
                                            StringBuilder v9_6 = new StringBuilder();
                                            v9_6.append("startLive app node!=null ");
                                            v9_6.append(v8_0);
                                            v9_6.append(" text=");
                                            v9_6.append(v6_23);
                                            v9_6.append(" clickable=");
                                            v9_6.append(v7_10);
                                            v9_6.append("click=");
                                            v9_6.append(v0_23);
                                            long v6_26 = new Object[0];
                                            timber.log.Timber.a.a(v9_6.toString(), v6_26);
                                            v5.L$0 = v4_4;
                                            v5.L$1 = v3_6;
                                            v5.L$2 = 0;
                                            v5.label = 8;
                                            if (com.yunke.rpa.util.ByKt.a.i(1000, v5) != v1_1) {
                                                v2_11 = v3_6;
                                                v3_8 = v4_4;
                                                com.yunke.rpa.util.d.d(com.yunke.base.YKAppContext.Companion.getContext(), v3_8);
                                                v5.L$0 = v2_11;
                                                v5.L$1 = 0;
                                                v5.label = 9;
                                                if (com.yunke.rpa.util.ByKt.a.i(1000, v5) != v1_1) {
                                                    int v3_11 = v2_11.getString(com.yunke.guitask.R$string.rpa_always_allow);
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_11, "getString(...)");
                                                    Object v0_33 = com.yunke.rpa.util.ByKt.a.j(v3_11);
                                                    v5.L$0 = v2_11;
                                                    v5.label = 10;
                                                    v0_3 = v0_33.v(500, v5);
                                                    if (v0_3 != v1_1) {
                                                        Object v0_34 = ((com.yunke.rpa.model.UiObject) v0_3);
                                                        if (v0_34 != null) {
                                                            d4.a.a(v0_34.click());
                                                        }
                                                        String v2_20 = v2_11.getString(com.yunke.guitask.R$string.rpa_open);
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_20, "getString(...)");
                                                        Object v0_37 = com.yunke.rpa.util.ByKt.a.j(v2_20);
                                                        v5.L$0 = 0;
                                                        v5.label = 11;
                                                        v0_3 = v0_37.v(500, v5);
                                                        if (v0_3 != v1_1) {
                                                            Object v0_38 = ((com.yunke.rpa.model.UiObject) v0_3);
                                                            if (v0_38 != null) {
                                                                d4.a.a(v0_38.click());
                                                            }
                                                            return kotlin.l.a;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            long v6_17 = v3_6.getString(com.yunke.guitask.R$string.rpa_force_stop);
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_17, "getString(...)");
                                            Object v0_22 = com.yunke.rpa.util.ByKt.a.j(v6_17);
                                            v5.L$0 = v4_4;
                                            v5.L$1 = v3_6;
                                            v5.L$2 = v2_9;
                                            v5.label = 7;
                                            v0_3 = v0_22.v(500, v5);
                                            if (v0_3 != v1_1) {
                                                v0_20 = ((com.yunke.rpa.model.UiObject) v0_3);
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                String v2_28 = ((String) v5.L$2);
                v3_22 = ((com.yunke.base.YKAppContext) v5.L$1);
                int v4_13 = ((String) v5.L$0);
                kotlin.e.b(v0_3);
                v0_5 = v2_28;
                v10_2 = v4_13;
                break;
            case 2:
                v2_9 = ((String) v5.L$2);
                v3_6 = ((com.yunke.base.YKAppContext) v5.L$1);
                v4_4 = ((String) v5.L$0);
                kotlin.e.b(v0_3);
                break;
            case 3:
                v2_9 = ((String) v5.L$2);
                v3_6 = ((com.yunke.base.YKAppContext) v5.L$1);
                v4_4 = ((String) v5.L$0);
                kotlin.e.b(v0_3);
                break;
            case 4:
                v2_9 = ((String) v5.L$2);
                v3_6 = ((com.yunke.base.YKAppContext) v5.L$1);
                v4_4 = ((String) v5.L$0);
                kotlin.e.b(v0_3);
                break;
            case 5:
                v2_9 = ((String) v5.L$2);
                v3_6 = ((com.yunke.base.YKAppContext) v5.L$1);
                v4_4 = ((String) v5.L$0);
                kotlin.e.b(v0_3);
                break;
            case 6:
                v2_9 = ((String) v5.L$2);
                v3_6 = ((com.yunke.base.YKAppContext) v5.L$1);
                v4_4 = ((String) v5.L$0);
                kotlin.e.b(v0_3);
                break;
            case 7:
                v2_9 = ((String) v5.L$2);
                v3_6 = ((com.yunke.base.YKAppContext) v5.L$1);
                v4_4 = ((String) v5.L$0);
                kotlin.e.b(v0_3);
                break;
            case 8:
                v2_11 = ((com.yunke.base.YKAppContext) v5.L$1);
                v3_8 = ((String) v5.L$0);
                kotlin.e.b(v0_3);
                break;
            case 9:
                v2_11 = ((com.yunke.base.YKAppContext) v5.L$0);
                kotlin.e.b(v0_3);
                break;
            case 10:
                v2_11 = ((com.yunke.base.YKAppContext) v5.L$0);
                kotlin.e.b(v0_3);
                break;
            case 11:
                kotlin.e.b(v0_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }
}
