package com.yunke.live.business.command;
public final class CommandHandler {
    public static final com.yunke.live.business.command.CommandHandler a;
    public static long b;

    static CommandHandler()
    {
        com.yunke.live.business.command.CommandHandler.a = new com.yunke.live.business.command.CommandHandler();
        return;
    }

    private CommandHandler()
    {
        return;
    }

    public static final synthetic long a()
    {
        return com.yunke.live.business.command.CommandHandler.b;
    }

    public static final synthetic void b(com.yunke.live.business.command.CommandHandler p0, org.json.JSONObject p1)
    {
        p0.d(p1);
        return;
    }

    public static final synthetic void c(long p0)
    {
        com.yunke.live.business.command.CommandHandler.b = p0;
        return;
    }

    public final void d(org.json.JSONObject p20)
    {
        String v0_2;
        String v0_6 = p20.optJSONObject("data");
        if (v0_6 == null) {
            v0_2 = 0;
        } else {
            v0_2 = v0_6.optString("goods_id");
        }
        if (v0_2 == null) {
            v0_2 = "";
        }
        if (!kotlin.text.StringsKt__StringsKt.W(v0_2)) {
            Object[] v2_11 = com.yunke.live.YKLiveService.Companion.getInstance().getLivingInfo();
            if (v2_11 != null) {
                if (v2_11.getTaskInfo().getRemainStopTime() >= 60000) {
                    String v4_7;
                    String v4_6 = v2_11.getShopCarRule();
                    if (v4_6 == null) {
                        v4_7 = 0;
                    } else {
                        v4_7 = v4_6.findProductIndexByGoodsId(v0_2);
                    }
                    if (v4_7 != null) {
                        if ((System.currentTimeMillis() - com.yunke.live.business.command.CommandHandler.b) >= 20000) {
                            Object[] v2_13;
                            com.yunke.live.business.command.CommandHandler.b = System.currentTimeMillis();
                            Object[] v2_12 = v2_11.getShopCarRule();
                            if (v2_12 == null) {
                                v2_13 = 0;
                            } else {
                                v2_13 = v2_12.getType();
                            }
                            com.yunke.rpa.business.newinteraction.model.InteractionTask v6_2 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.GOODS_CHANGE, 0, 0, (((long) 60000) + System.currentTimeMillis()), 0, 0, new com.yunke.rpa.business.newinteraction.model.ChangeGoods(v2_13, v4_7.intValue(), -1, 0), 109, 0);
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v6_2, "interactionTask");
                            com.yunke.rpa.business.newinteraction.b.a.setValue(v6_2);
                            Object[] v2_16 = new StringBuilder();
                            v2_16.append("goods.switch: goods_id=");
                            v2_16.append(v0_2);
                            v2_16.append(" -> index=");
                            v2_16.append(v4_7);
                            Object[] v2_17 = new Object[0];
                            timber.log.Timber.a.a(v2_16.toString(), v2_17);
                            return;
                        } else {
                            timber.log.Timber$a v1_8 = new Object[0];
                            timber.log.Timber.a.r("goods.switch 太频繁，忽略", v1_8);
                            return;
                        }
                    } else {
                        Object[] v2_20 = new StringBuilder();
                        v2_20.append("goods.switch: 未绑定 goods_id=");
                        v2_20.append(v0_2);
                        Object[] v2_0 = new Object[0];
                        timber.log.Timber.a.a(v2_20.toString(), v2_0);
                        return;
                    }
                } else {
                    Object[] v2_2 = new StringBuilder();
                    v2_2.append("goods.switch: 直播快结束，忽略 goods_id=");
                    v2_2.append(v0_2);
                    Object[] v2_3 = new Object[0];
                    timber.log.Timber.a.a(v2_2.toString(), v2_3);
                    return;
                }
            } else {
                Object[] v2_5 = new StringBuilder();
                v2_5.append("goods.switch: 未开播，忽略 goods_id=");
                v2_5.append(v0_2);
                Object[] v2_6 = new Object[0];
                timber.log.Timber.a.a(v2_5.toString(), v2_6);
                return;
            }
        } else {
            timber.log.Timber$a v1_3 = new Object[0];
            timber.log.Timber.a.r("goods.switch: goods_id empty", v1_3);
            return;
        }
    }

    public final void e()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.command.CommandHandler$onFoundNewTask$1(0), 3, 0);
        return;
    }

    public final void f()
    {
        if (com.yunke.live.YKLiveService.Companion.getInstance().isLiving()) {
            com.yunke.rpa.business.newinteraction.b.c.setValue(Long.valueOf(System.currentTimeMillis()));
        }
        return;
    }

    public final void g(String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "msg");
        try {
            com.yunke.live.YKLiveService v11_3 = com.android.lib.base.utils.e.e(p12, "data");
        } catch (com.yunke.live.business.command.CommandHandler$onFoundRemoteStopLiveTask$1$1 v0_2) {
            timber.log.Timber.a.s(v0_2);
            return;
        }
        if (v11_3 != null) {
            if (v11_3.length() != 0) {
                kotlin.l v12_1 = com.android.lib.base.utils.e.e(v11_3, "taskNumber");
                if (v12_1 != null) {
                    kotlin.l v12_2 = kotlin.text.s.n(v12_1);
                    if (v12_2 != null) {
                        long v1 = v12_2.longValue();
                        String v3 = com.android.lib.base.utils.e.e(v11_3, "taskId");
                        if (v3 != null) {
                            kotlin.l v12_5;
                            com.yunke.live.YKLiveService v11_2 = com.yunke.live.YKLiveService.Companion;
                            com.yunke.api.live.model.LiveInfo v4 = v11_2.getInstance().getLivingInfo();
                            if (v4 == null) {
                                v12_5 = 0;
                            } else {
                                if (v4.getTaskInfo().getTaskId() == v1) {
                                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.command.CommandHandler$onFoundRemoteStopLiveTask$1$1(v1, v3, v4, 0), 3, 0);
                                }
                                v12_5 = kotlin.l.a;
                            }
                            if (v12_5 == null) {
                                v11_2.getInstance().stopTask(v1, v3);
                            }
                        } else {
                        }
                    }
                }
            } else {
            }
        }
        return;
    }

    public final void h(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "data");
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.command.CommandHandler$onReceiveHBXCallback$1(p7, 0), 3, 0);
        return;
    }

    public final void i(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "msg");
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.command.CommandHandler$onReceiveNewComment$1(p7, 0), 3, 0);
        return;
    }

    public final void j(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "msg");
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.command.CommandHandler$popGoods$1(p7, 0), 3, 0);
        return;
    }
}
