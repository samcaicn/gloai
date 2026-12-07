package com.yunke.mqtt;
public abstract class h {

    public static void a(String p10)
    {
        String v10_1;
        String v10_2 = com.android.lib.base.utils.e.e(p10, "data");
        if ((v10_2 != null) && (v10_2.length() != 0)) {
            v10_1 = com.android.lib.base.utils.e.e(v10_2, "message");
        } else {
            v10_1 = 0;
        }
        com.yunke.base.YKAppContext v1_1 = timber.log.Timber.a.v("MqttMsgDispatcher");
        String v2_2 = new StringBuilder();
        v2_2.append("账号准入拦截: ");
        v2_2.append(v10_1);
        kotlinx.coroutines.m0 v4_0 = new Object[0];
        v1_1.k(v2_2.toString(), v4_0);
        com.yunke.mqtt.f.i.d();
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.mqtt.MqttMsgDispatcher$handleAccountBlocked$1(0), 3, 0);
        j2.a.a.i(com.yunke.base.YKAppContext.Companion.getContext(), v10_1, 0);
        return;
    }

    public static void b(String p3)
    {
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("MqttMsgDispatcher");
        Object[] v1_4 = new StringBuilder();
        v1_4.append("收到: ");
        v1_4.append(p3);
        Object[] v1_2 = new Object[0];
        v0_1.a(v1_4.toString(), v1_2);
        return;
    }

    public static void c(String p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "msg");
        com.yunke.live.business.command.CommandHandler v1_26 = timber.log.Timber.a;
        kotlinx.coroutines.m0 v2_10 = new StringBuilder();
        v2_10.append("MqttMsgParser----");
        v2_10.append(p19);
        int v4_0 = new Object[0];
        v1_26.k(v2_10.toString(), v4_0);
        if (!android.text.TextUtils.isEmpty(p19)) {
            int v4_3 = com.android.lib.base.utils.e.e(p19, "pushType");
            if (v4_3 != 0) {
                com.yunke.mqtt.MqttMsgDispatcher$onReceivedMainMessage$2 v5_5 = com.android.lib.base.utils.e.d(p19, "createTime", System.currentTimeMillis());
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v4_3, "fresh_user_config")) || ((System.currentTimeMillis() - v5_5) <= 120000)) {
                    switch (v4_3.hashCode()) {
                        case -1765530773:
                            if (v4_3.equals("livem_live_new_comment")) {
                                com.yunke.live.business.command.CommandHandler.a.i(p19);
                                return;
                            } else {
                            }
                        case -1581345468:
                            if (v4_3.equals("baidu_callback_info")) {
                                com.yunke.live.business.command.CommandHandler.a.h(p19);
                                return;
                            } else {
                            }
                        case -1461149869:
                            if (v4_3.equals("livem_live_pop_goods")) {
                                com.yunke.live.business.command.CommandHandler.a.j(p19);
                                return;
                            } else {
                            }
                        case -1280127242:
                            if (v4_3.equals("phoneLog")) {
                                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.mqtt.MqttMsgDispatcher$onReceivedMainMessage$1(p19, 0), 3, 0);
                                return;
                            } else {
                            }
                        case -1184629219:
                            if (!v4_3.equals("remote_control_evoke")) {
                            }
                            break;
                        case -1095560449:
                            if (v4_3.equals("resumeDigitalPlay")) {
                                com.yunke.mqtt.h.b(p19);
                                if ((System.currentTimeMillis() - v5_5) <= 30000) {
                                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.mqtt.MqttMsgDispatcher$onReceivedMainMessage$3(0), 3, 0);
                                    return;
                                } else {
                                    Object[] v0_7 = new Object[0];
                                    v1_26.a("消息已超时30s，不执行", v0_7);
                                    return;
                                }
                            } else {
                            }
                        case -906531434:
                            if (v4_3.equals("pauseDigitalPlay")) {
                                com.yunke.mqtt.h.b(p19);
                                if ((System.currentTimeMillis() - v5_5) <= 30000) {
                                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.mqtt.MqttMsgDispatcher$onReceivedMainMessage$2(0), 3, 0);
                                    return;
                                } else {
                                    Object[] v0_5 = new Object[0];
                                    v1_26.a("消息已超时30s，不执行", v0_5);
                                    return;
                                }
                            } else {
                            }
                        case -641000906:
                            if (v4_3.equals("livem_live_reply_new")) {
                                com.yunke.live.business.command.CommandHandler.a.f();
                                return;
                            } else {
                            }
                        case 321492080:
                            if (v4_3.equals("user_disabled")) {
                                com.yunke.mqtt.h.a(p19);
                                return;
                            } else {
                            }
                        case 457302662:
                            if (!v4_3.equals("remote_control_evoke_im")) {
                            }
                            break;
                        case 477465765:
                            if (v4_3.equals("fresh_user_config")) {
                                Object[] v0_1 = new Object[0];
                                v1_26.k("收到配置变更推送，重新拉取用户配置", v0_1);
                                com.yunke.api.home.UserConfigSyncManager.a.s();
                                return;
                            } else {
                            }
                        case 656665598:
                            if (v4_3.equals("company_disabled")) {
                                com.yunke.mqtt.h.a(p19);
                                return;
                            } else {
                            }
                        case 950531227:
                            if (v4_3.equals("installRemoteApk")) {
                                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.mqtt.MqttMsgDispatcher$onReceivedMainMessage$5(p19, 0), 3, 0);
                                return;
                            } else {
                            }
                        case 1060134347:
                            if (v4_3.equals("logcatEvents")) {
                                com.yunke.live.business.command.LogcatEventsCommandHandler.a.f();
                                return;
                            } else {
                            }
                        case 1377323204:
                            if (v4_3.equals("new_task")) {
                                com.yunke.live.business.command.CommandHandler.a.e();
                                return;
                            } else {
                            }
                        case 1413179602:
                            if (v4_3.equals("bugreportz")) {
                                com.yunke.live.business.command.BugreportzCommandHandler.a.d();
                                return;
                            } else {
                            }
                        case 1894768847:
                            if (v4_3.equals("task_stop_live")) {
                                com.yunke.live.business.command.CommandHandler.a.g(p19);
                                return;
                            } else {
                            }
                        case 2060459449:
                            if (v4_3.equals("refreshChangeGroupPurchasePrompt")) {
                                com.yunke.mqtt.h.b(p19);
                                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.mqtt.MqttMsgDispatcher$onReceivedMainMessage$4(0), 3, 0);
                                return;
                            } else {
                            }
                        default:
                    }
                    Object[] v0_8 = com.android.lib.base.utils.e.f(p19, "data", 0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v4_3, "pushType");
                    com.yunke.mqtt.g.a.setValue(new com.yunke.mqtt.l(v5_5, v4_3, v0_8));
                    return;
                } else {
                    Object[] v0_9 = new Object[0];
                    v1_26.a("消息已超时，不执行", v0_9);
                    return;
                }
            }
        }
        return;
    }

    public static void d(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "msg");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "startCapture")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "captureHeart")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "stopCapture")) {
                    if (!kotlin.text.StringsKt__StringsKt.K(p5, "openApp", 0, 2, 0)) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "home")) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "powerup")) {
                                if (!kotlin.text.t.F(p5, "click", 0, 2, 0)) {
                                    if (!kotlin.text.t.F(p5, "0000", 0, 2, 0)) {
                                        if (kotlin.text.t.F(p5, "stopFrontImage", 0, 2, 0)) {
                                            com.yunke.mqtt.h.b(p5);
                                            try {
                                                Object[] v1_1 = new Object[0];
                                                timber.log.Timber.a.v("RemoteControlCommandHandler").a("停止远程画面传输", v1_1);
                                                com.yunke.live.YKLiveService.Companion.getInstance().getImageHookManager().t(0);
                                                return;
                                            } catch (Exception v5_6) {
                                                timber.log.Timber.a.v("RemoteControlCommandHandler").s(v5_6);
                                            }
                                        }
                                        return;
                                    } else {
                                        com.yunke.remotecontrol.c.h(p5);
                                        return;
                                    }
                                } else {
                                    com.yunke.remotecontrol.c.c(p5);
                                    return;
                                }
                            } else {
                                com.yunke.mqtt.h.b(p5);
                                com.yunke.remotecontrol.c.i();
                                return;
                            }
                        } else {
                            com.yunke.mqtt.h.b(p5);
                            timber.log.Timber$b v0_21 = new Object[0];
                            timber.log.Timber.a.v("RemoteControlCommandHandler").a("处理返回桌面命令", v0_21);
                            Exception v5_10 = new android.content.Intent("android.intent.action.MAIN");
                            v5_10.addCategory("android.intent.category.HOME");
                            v5_10.setFlags(268435456);
                            com.yunke.base.YKAppContext.Companion.getContext().startActivity(v5_10);
                            return;
                        }
                    } else {
                        com.yunke.mqtt.h.b(p5);
                        com.yunke.remotecontrol.c.f(p5);
                        return;
                    }
                } else {
                    com.yunke.mqtt.h.b(p5);
                    com.yunke.remotecontrol.c.g();
                    return;
                }
            } else {
                com.yunke.mqtt.h.b(p5);
                com.yunke.remotecontrol.c.b();
                return;
            }
        } else {
            com.yunke.mqtt.h.b(p5);
            com.yunke.remotecontrol.c.e();
            return;
        }
    }
}
