package com.yunke.live.business.command;
final class CommandHandler$onReceiveHBXCallback$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $data;
    private synthetic Object L$0;
    int label;

    public CommandHandler$onReceiveHBXCallback$1(String p1, kotlin.coroutines.c p2)
    {
        this.$data = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.live.business.command.CommandHandler$onReceiveHBXCallback$1 v0_1 = new com.yunke.live.business.command.CommandHandler$onReceiveHBXCallback$1(this.$data, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.command.CommandHandler$onReceiveHBXCallback$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            com.yunke.base.YKAppContext v5_5 = new IllegalStateException;
            v5_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v5_5;
        } else {
            kotlin.e.b(p6);
            com.yunke.base.YKAppContext v5_2 = com.android.lib.base.utils.e.e(this.$data, "data");
            if (v5_2 != null) {
                if (v5_2.length() != 0) {
                    com.yunke.base.YKAppContext$Companion v2_2 = new org.json.JSONObject(v5_2);
                    String v3_0 = v2_2.optString("event");
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_0, "goods.switch")) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_0, "room.status")) {
                            android.content.Intent v0_1 = v2_2.optString("event");
                            Object[] v1_2 = new StringBuilder();
                            v1_2.append("HBX callback ignored event=");
                            v1_2.append(v0_1);
                            Object[] v1_3 = new Object[0];
                            timber.log.Timber.a.a(v1_2.toString(), v1_3);
                        } else {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_2);
                            com.yunke.base.YKAppContext v5_6 = ((com.yunke.api.home.model.HBXData) com.yunke.base.utils.JsonUtils.a.b(v5_2, com.yunke.api.home.model.HBXData));
                            if (v5_6 != null) {
                                android.content.Intent v0_5 = new android.content.Intent("com.yunke.director.hbx.event");
                                com.yunke.base.YKAppContext$Companion v2_7 = com.yunke.base.YKAppContext.Companion;
                                v0_5.setPackage(v2_7.getContext().getPackageName());
                                v0_5.putExtra("data", v5_6);
                                v2_7.getContext().sendBroadcast(v0_5);
                            } else {
                                return kotlin.l.a;
                            }
                        }
                    } else {
                        com.yunke.live.business.command.CommandHandler.b(com.yunke.live.business.command.CommandHandler.a, v2_2);
                    }
                    com.yunke.base.YKAppContext v5_11 = kotlin.Result.constructor-impl(kotlin.l.a);
                    com.yunke.base.YKAppContext v5_14 = kotlin.Result.exceptionOrNull-impl(v5_11);
                    if (v5_14 != null) {
                        Object[] v6_4 = new Object[0];
                        timber.log.Timber.a.t(v5_14, "onReceiveHBXCallback 处理异常", v6_4);
                    }
                    return kotlin.l.a;
                } else {
                }
            }
            return kotlin.l.a;
        }
    }
}
