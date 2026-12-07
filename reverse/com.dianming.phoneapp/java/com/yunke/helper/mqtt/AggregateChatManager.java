package com.yunke.helper.mqtt;
public final class AggregateChatManager {
    public static final com.yunke.helper.mqtt.AggregateChatManager$Companion d;
    public static final int e;
    private static volatile com.yunke.helper.mqtt.AggregateChatManager f;
    private final android.content.Context a;
    private java.util.concurrent.atomic.AtomicBoolean b;
    private final java.util.concurrent.atomic.AtomicBoolean c;

    static AggregateChatManager()
    {
        com.yunke.helper.mqtt.AggregateChatManager.d = new com.yunke.helper.mqtt.AggregateChatManager$Companion(0);
        com.yunke.helper.mqtt.AggregateChatManager.e = 8;
        return;
    }

    private AggregateChatManager(android.content.Context p2)
    {
        this.a = p2;
        this.b = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.c = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    public synthetic AggregateChatManager(android.content.Context p1, kotlin.jvm.internal.DefaultConstructorMarker p2)
    {
        this(p1);
        return;
    }

    public static final synthetic android.content.Context a(com.yunke.helper.mqtt.AggregateChatManager p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.mqtt.AggregateChatManager b()
    {
        return com.yunke.helper.mqtt.AggregateChatManager.f;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicBoolean c(com.yunke.helper.mqtt.AggregateChatManager p0)
    {
        return p0.c;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicBoolean d(com.yunke.helper.mqtt.AggregateChatManager p0)
    {
        return p0.b;
    }

    public static final synthetic void e(com.yunke.helper.mqtt.AggregateChatManager p0)
    {
        com.yunke.helper.mqtt.AggregateChatManager.f = p0;
        return;
    }

    public final Object f(com.yunke.repository.db.table.AggregateChatModel p4, kotlin.coroutines.Continuation p5)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.mqtt.AggregateChatManager$a(this, p4, 0), p5);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public final void g()
    {
        com.yunke.util.j.c("AggregateChatManager", "---restStartTrigger---");
        this.c.set(0);
        return;
    }

    public final void h(com.yunke.repository.db.table.AggregateChatModel p8)
    {
        String v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "data");
        this.b.set(1);
        com.hjq.window.n.k();
        String v0_7 = p8.getPushType();
        switch (v0_7.hashCode()) {
            case -1331157165:
                if (v0_7.equals("message_reply_wechat")) {
                    v0_2 = "执行微信私信";
                } else {
                    v0_2 = "聚合聊天";
                }
                break;
            case -1019892097:
                if (v0_7.equals("message_reply_whatsapp")) {
                    v0_2 = "执行WhatsApp回复私信";
                } else {
                }
                break;
            case -332761416:
                if (v0_7.equals("message_reply_ajkm")) {
                    v0_2 = "移动经纪人回复私信";
                } else {
                }
                break;
            case 1965069455:
                if (v0_7.equals("message_reply_wechat_video")) {
                    v0_2 = "执行微信视频号回复私信";
                } else {
                }
                break;
            default:
        }
        String v2_8;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p8.getPushType(), "message_reply_wechat")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p8.getPushType(), "message_reply_whatsapp")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p8.getPushType(), "message_reply_wechat_video")) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p8.getPushType(), "message_reply_ajkm")) {
                        v2_8 = "TASK_SPH_FROM_WE_WORK_SEND_MSG";
                    } else {
                        v2_8 = "TASK_SPH_FROM_AJK_SEND_MSG";
                    }
                } else {
                    v2_8 = "TASK_SPH_FROM_WHATS_VIDEO_SEND_MSG";
                }
            } else {
                v2_8 = "TASK_SPH_FROM_WHATSAPP_SEND_MSG";
            }
        } else {
            v2_8 = "TASK_SPH_FROM_WECHAT_SEND_MSG";
        }
        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, v2_8);
        com.yunke.helper.script.CoroutineScriptExecutor.a.d(new com.yunke.helper.mqtt.AggregateChatManager$b(p8, 0), v0_2, new com.yunke.helper.mqtt.AggregateChatManager$c(this));
        return;
    }

    public final void i(boolean p3)
    {
        java.util.concurrent.atomic.AtomicBoolean v0_1 = new StringBuilder();
        v0_1.append("---初始化---setStarting = ");
        v0_1.append(p3);
        com.yunke.util.j.c("聚合聊天", v0_1.toString());
        if (this.b.get()) {
            this.b.set(p3);
        }
        return;
    }

    public final void j(com.yunke.repository.db.table.AggregateChatModel p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "data");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.mqtt.AggregateChatManager$d(this, p8, 0), 3, 0);
        return;
    }

    public final void k(com.yunke.repository.db.table.AggregateChatModel p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "data");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.mqtt.AggregateChatManager$e(this, p8, 0), 3, 0);
        return;
    }

    public final void l(android.content.Context p6, android.content.Intent p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "intent");
        this.c.set(1);
        android.app.PendingIntent v7_1 = android.app.PendingIntent.getActivity(p6, kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(0, 1000), kotlin.random.Random.Default), p7, 201326592);
        android.app.AlarmManager v6_1 = p6.getSystemService("alarm");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1, "null cannot be cast to non-null type android.app.AlarmManager");
        ((android.app.AlarmManager) v6_1).set(0, (System.currentTimeMillis() + ((long) 2000)), v7_1);
        return;
    }
}
