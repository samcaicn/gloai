package com.yunke.remotecontrol;
public abstract class c {
    public static boolean a;
    public static android.os.PowerManager$WakeLock b;
    public static final kotlinx.coroutines.m0 c;
    public static long d;

    static c()
    {
        kotlinx.coroutines.m0 v0_4 = java.util.concurrent.Executors.newSingleThreadExecutor(new com.yunke.remotecontrol.b());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "newSingleThreadExecutor(...)");
        com.yunke.remotecontrol.c.c = kotlinx.coroutines.n0.a(kotlinx.coroutines.m2.b(0, 1, 0).plus(kotlinx.coroutines.m1.c(v0_4)));
        return;
    }

    public static final Thread a(Runnable p2)
    {
        Thread v0_1 = new Thread(p2, "RemoteRootInput");
        v0_1.setDaemon(1);
        return v0_1;
    }

    public static void b()
    {
        timber.log.Timber$b v0_0 = timber.log.Timber.a;
        String v4_5 = new Object[0];
        v0_0.v("RemoteControlCommandHandler").a("收到心跳信号", v4_5);
        com.yunke.remotecontrol.a.c();
        if (com.yunke.remotecontrol.c.a) {
            Object[] v2_2;
            String v4_1 = (System.currentTimeMillis() - com.yunke.remotecontrol.a.b.get());
            if (v4_1 >= 90000) {
                v2_2 = 0;
            } else {
                v2_2 = 1;
            }
            String v1_1;
            timber.log.Timber$b v0_1 = v0_0.v("RemoteControlCommandHandler");
            long v8_1 = (90000 - v4_1);
            if (v2_2 == null) {
                v1_1 = "异常";
            } else {
                v1_1 = "健康";
            }
            Object[] v2_5 = new StringBuilder();
            v2_5.append("\n                |心跳状态更新:\n                |总心跳数: ");
            v2_5.append(com.yunke.remotecontrol.a.e);
            v2_5.append("\n                |距离超时: ");
            v2_5.append(v8_1);
            v2_5.append("ms\n                |状态: ");
            v2_5.append(v1_1);
            v2_5.append("\n            ");
            Object[] v2_7 = new Object[0];
            v0_1.p(kotlin.text.StringsKt__IndentKt.h(v2_5.toString(), 0, 1, 0), v2_7);
        }
        return;
    }

    public static void c(String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "data");
        if (com.yunke.remotecontrol.c.a) {
            float v11_14;
            float v11_1 = new kotlin.text.Regex("#").split(p11, 0);
            if (v11_1.isEmpty()) {
                v11_14 = kotlin.collections.o.j();
            } else {
                float v0_13 = v11_1.listIterator(v11_1.size());
                while (v0_13.hasPrevious()) {
                    if (((String) v0_13.previous()).length() != 0) {
                        v11_14 = kotlin.collections.CollectionsKt___CollectionsKt.z0(v11_1, (v0_13.nextIndex() + 1));
                    } else {
                    }
                }
            }
            float v11_10;
            float v0_21 = new String[0];
            float v11_16 = ((String[]) v11_14.toArray(v0_21));
            float v0_22 = v11_16[1];
            switch (v0_22.hashCode()) {
                case 49:
                    v11_10 = "1";
                    v0_22.equals(v11_10);
                    return;
                case 50:
                    v11_10 = "2";
                    v0_22.equals(v11_10);
                    return;
                case 51:
                    if (v0_22.equals("3")) {
                        float v0_9 = kotlin.text.r.k(v11_16[2]);
                        if (v0_9 == 0) {
                        } else {
                            float v0_11 = v0_9.floatValue();
                            float v11_7 = kotlin.text.r.k(v11_16[3]);
                            if (v11_7 == 0) {
                            } else {
                                float v11_8 = v11_7.floatValue();
                                float v0_12 = kotlin.ranges.a.c(v0_11, 0);
                                float v11_9 = kotlin.ranges.a.c(v11_8, 0);
                                if (!com.yunke.base.utils.DeviceBrandUtil.a.k()) {
                                    com.yunke.api.live.a.a.k(v0_12, v11_9);
                                } else {
                                    kotlinx.coroutines.g.b(com.yunke.remotecontrol.c.c, 0, 0, new com.yunke.remotecontrol.RemoteControlCommandHandler$dispatchRootInput$1(new com.yunke.remotecontrol.RemoteControlCommandHandler$startTouchDrag$1(v0_12, v11_9), 0), 3, 0);
                                    return;
                                }
                            }
                        }
                    } else {
                    }
                case 52:
                    if (v0_22.equals("4")) {
                        float v0_3 = kotlin.text.r.k(v11_16[2]);
                        if (v0_3 == 0) {
                        } else {
                            float v0_4 = v0_3.floatValue();
                            float v11_3 = kotlin.text.r.k(v11_16[3]);
                            if (v11_3 == 0) {
                            } else {
                                float v11_4 = v11_3.floatValue();
                                if ((System.currentTimeMillis() - com.yunke.remotecontrol.c.d) >= 30) {
                                    com.yunke.remotecontrol.c.d = System.currentTimeMillis();
                                    float v0_6 = kotlin.ranges.a.c(v0_4, 0);
                                    float v11_5 = kotlin.ranges.a.c(v11_4, 0);
                                    if (!com.yunke.base.utils.DeviceBrandUtil.a.k()) {
                                        com.yunke.api.live.a.a.n(v0_6, v11_5);
                                        return;
                                    } else {
                                        kotlinx.coroutines.g.b(com.yunke.remotecontrol.c.c, 0, 0, new com.yunke.remotecontrol.RemoteControlCommandHandler$dispatchRootInput$1(new com.yunke.remotecontrol.RemoteControlCommandHandler$updateTouchDrag$1(v0_6, v11_5), 0), 3, 0);
                                        return;
                                    }
                                } else {
                                }
                            }
                        }
                    } else {
                    }
                case 53:
                    if (v0_22.equals("5")) {
                        float v0_25 = kotlin.text.r.k(v11_16[2]);
                        if (v0_25 == 0) {
                        } else {
                            float v0_26 = v0_25.floatValue();
                            float v11_19 = kotlin.text.r.k(v11_16[3]);
                            if (v11_19 == 0) {
                            } else {
                                float v11_20 = v11_19.floatValue();
                                timber.log.Timber$b v3_4 = timber.log.Timber.a.v("RemoteControlCommandHandler");
                                kotlinx.coroutines.m0 v5_6 = new StringBuilder();
                                v5_6.append("鼠标抬起 x=");
                                v5_6.append(v0_26);
                                v5_6.append(" y=");
                                v5_6.append(v11_20);
                                com.yunke.api.live.a v2_17 = new Object[0];
                                v3_4.p(v5_6.toString(), v2_17);
                                float v0_29 = kotlin.ranges.a.c(v0_26, 0);
                                float v11_21 = kotlin.ranges.a.c(v11_20, 0);
                                if (!com.yunke.base.utils.DeviceBrandUtil.a.k()) {
                                    com.yunke.api.live.a.a.m(v0_29, v11_21);
                                    return;
                                } else {
                                    kotlinx.coroutines.g.b(com.yunke.remotecontrol.c.c, 0, 0, new com.yunke.remotecontrol.RemoteControlCommandHandler$dispatchRootInput$1(new com.yunke.remotecontrol.RemoteControlCommandHandler$stopTouchDrag$1(v0_29, v11_21), 0), 3, 0);
                                    return;
                                }
                            }
                        }
                    } else {
                    }
                case 54:
                    v0_22.equals("6");
                    return;
                default:
            }
            return;
        } else {
            float v0_18 = new Object[0];
            timber.log.Timber.a.v("RemoteControlCommandHandler").a("服务未开启：handleClickCommand", v0_18);
            return;
        }
    }

    public static void d(boolean p12)
    {
        Object[] v0_0 = com.yunke.remotecontrol.c.a;
        com.yunke.remotecontrol.c.a = p12;
        String v1_0 = timber.log.Timber.a;
        com.yunke.api.live.a v3_4 = v1_0.v("RemoteControlCommandHandler");
        int v4_3 = new StringBuilder();
        v4_3.append("服务运行状态更新: ");
        v4_3.append(v0_0);
        v4_3.append(" -> ");
        v4_3.append(p12);
        kotlinx.coroutines.m0 v6_0 = new Object[0];
        v3_4.a(v4_3.toString(), v6_0);
        if (p12 == null) {
            if (!com.yunke.base.utils.DeviceBrandUtil.a.k()) {
                com.yunke.api.live.a.a.l();
            } else {
                kotlinx.coroutines.g.b(com.yunke.remotecontrol.c.c, 0, 0, new com.yunke.remotecontrol.RemoteControlCommandHandler$dispatchRootInput$1(com.yunke.remotecontrol.RemoteControlCommandHandler$stopTouchDrag$2.INSTANCE, 0), 3, 0);
            }
        }
        if ((v0_0 != null) && (p12 == null)) {
            com.yunke.remotecontrol.a.a.e();
            Object[] v0_1 = new Object[0];
            v1_0.v("RemoteControlCommandHandler").a("服务停止，心跳监控已自动关闭", v0_1);
        }
        return;
    }

    public static void e()
    {
        Exception v0_0 = timber.log.Timber.a;
        Object[] v4_3 = new Object[0];
        v0_0.v("RemoteControlCommandHandler").k("启动视频录制", v4_3);
        if (!com.yunke.remotecontrol.c.a) {
            try {
                Object[] v2_1 = com.yunke.base.YKAppContext.Companion.getContext();
                Object[] v4_1 = new android.content.Intent(v2_1, com.yunke.remotecontrol.RemoteControlService);
                v4_1.setAction("start_capture");
                v2_1.startForegroundService(v4_1);
                com.yunke.remotecontrol.c.a = 1;
                com.yunke.remotecontrol.a.a.d();
                Object[] v4_2 = new Object[0];
                v0_0.v("RemoteControlCommandHandler").k("远程控制服务已启动，心跳监控已激活", v4_2);
                return;
            } catch (Exception v0_2) {
                Object[] v2_7 = new Object[0];
                timber.log.Timber.a.v("RemoteControlCommandHandler").f(v0_2, "启动视频录制失败", v2_7);
                return;
            }
        } else {
            timber.log.Timber$b v1_2 = new Object[0];
            v0_0.v("RemoteControlCommandHandler").r("服务已在运行，先停止当前服务", v1_2);
            return;
        }
    }

    public static void f(String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "data");
        try {
            if (kotlin.text.StringsKt__StringsKt.K(p11, "###", 0, 2, 0)) {
                String v11_1 = kotlin.text.StringsKt__StringsKt.z0(p11, new String[] {"###"}), 0, 0, 6, 0);
                if (v11_1.size() >= 2) {
                    String v11_3 = ((String) v11_1.get(1));
                    if (v11_3.length() != 0) {
                        try {
                            com.blankj.utilcode.util.d.g(v11_3);
                            return;
                        } catch (Exception v0_4) {
                            timber.log.Timber$b v2_2 = timber.log.Timber.a.v("RemoteControlCommandHandler");
                            Object[] v3_1 = new StringBuilder();
                            v3_1.append("打开应用失败：");
                            v3_1.append(v11_3);
                            Object[] v3_2 = new Object[0];
                            v2_2.t(v0_4, v3_1.toString(), v3_2);
                        }
                    } else {
                        timber.log.Timber$b v2_4 = new Object[0];
                        timber.log.Timber.a.v("RemoteControlCommandHandler").r("打开应用，包名不存在", v2_4);
                        return;
                    }
                } else {
                }
            }
        } catch (Exception v0_6) {
            Object[] v1_1 = new Object[0];
            timber.log.Timber.a.v("RemoteControlCommandHandler").t(v0_6, "打开应用失败", v1_1);
        }
        return;
    }

    public static void g()
    {
        int v3_5 = new Object[0];
        timber.log.Timber.a.v("RemoteControlCommandHandler").k("停止远程控制", v3_5);
        try {
            com.yunke.remotecontrol.a.a.e();
        } catch (com.yunke.base.YKAppContext v0_5) {
            Object[] v2_0 = new Object[0];
            timber.log.Timber.a.v("RemoteControlCommandHandler").f(v0_5, "停止远程控制失败", v2_0);
            return;
        }
        if (com.yunke.remotecontrol.c.a) {
            com.yunke.base.YKAppContext v0_3 = com.yunke.base.YKAppContext.Companion.getContext();
            int v3_1 = new android.content.Intent(v0_3, com.yunke.remotecontrol.RemoteControlService);
            v3_1.setAction("stop_capture");
            v0_3.startService(v3_1);
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.remotecontrol.RemoteControlCommandHandler$stopRemoteControl$1(v0_3, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public static void h(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "data");
        if (com.yunke.remotecontrol.c.a) {
            timber.log.Timber$b v0_7 = new kotlin.jvm.internal.Ref$ObjectRef();
            int v8_1 = kotlin.text.StringsKt__StringsKt.m0(p8, "0000");
            v0_7.element = v8_1;
            if (kotlin.text.t.F(v8_1, "data:image/jpeg;base64,", 0, 2, 0)) {
                int v8_5 = ((String) v0_7.element).substring(23);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_5, "substring(...)");
                v0_7.element = v8_5;
            }
            if (kotlin.text.t.F(((String) v0_7.element), "data:image/webp;base64,", 0, 2, 0)) {
                int v8_11 = ((String) v0_7.element).substring(23);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_11, "substring(...)");
                v0_7.element = v8_11;
            }
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.remotecontrol.RemoteControlCommandHandler$receivedFrontImage$1(v0_7, 0), 3, 0);
            return;
        } else {
            timber.log.Timber$b v0_5 = new Object[0];
            timber.log.Timber.a.v("RemoteControlCommandHandler").a("服务未开启：receivedFrontImage", v0_5);
            return;
        }
    }

    public static void i()
    {
        android.app.KeyguardManager$KeyguardLock v0_0 = com.yunke.remotecontrol.c.b;
        if ((v0_0 != null) && (v0_0.isHeld() == 1)) {
            android.app.KeyguardManager$KeyguardLock v0_5 = com.yunke.remotecontrol.c.b;
            if (v0_5 != null) {
                v0_5.release();
            }
        }
        android.app.KeyguardManager$KeyguardLock v0_6 = com.yunke.base.utils.ServiceManager.a;
        String v1_1 = v0_6.c().newWakeLock(805306394, "YKDirector::RemoteWakeLock");
        v1_1.acquire(10000);
        com.yunke.remotecontrol.c.b = v1_1;
        try {
            android.app.KeyguardManager$KeyguardLock v0_1 = v0_6.b();
        } catch (android.app.KeyguardManager$KeyguardLock v0_3) {
            timber.log.Timber.a.v("RemoteControlCommandHandler").s(v0_3);
            return;
        }
        if (v0_1.isKeyguardLocked()) {
            v0_1.newKeyguardLock("YKDirector::RemoteKeyguardLock").disableKeyguard();
        }
        return;
    }
}
