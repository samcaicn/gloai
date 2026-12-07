package com.yunke.helper.mqtt;
final class MqttPushReceiver$e extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;

    MqttPushReceiver$e(String p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.mqtt.MqttPushReceiver$e(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.mqtt.MqttPushReceiver$e) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.yunke.helper.mqtt.MqttPushReceiver$e$a v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatSendMoneyScript v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            if ((com.yunke.helper.script.Script.a.o()) || (com.yunke.helper.task.TaskId.get().mCurrentId > 0)) {
                com.yunke.util.j.c("startSendMoney", "----当前有执行任务，不去执行了。---");
            } else {
                String v3_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "mContext");
                com.yunke.helper.ui.automaticHosting.AutomaticHostingHelper.a.k(v3_0);
                String v3_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mContext");
                if (!com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.d(v3_1)) {
                    com.yunke.util.j.c("startSendMoney", "----当前没有权限---");
                    Object v6_10 = ((com.yunke.repository.model.MqttBtyxEntity) com.yunke.util.GsonUtils.a.a(this.b, com.yunke.repository.model.MqttBtyxEntity));
                    if ((v6_10 == null) || (v6_10.getQueueIds().isEmpty())) {
                        com.yunke.util.j.c("startSendMoney", "----数据解析异常---");
                    } else {
                        Object v6_14 = ((String) kotlin.collections.CollectionsKt.first(v6_10.getQueueIds()));
                        this.a = 1;
                        if (com.yunke.helper.script.wechat.WechatSendMoneyScript.a.v(v6_14, 3, "未开启权限", this) == v0_0) {
                            return v0_0;
                        }
                    }
                } else {
                    com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.mqtt.MqttPushReceiver$e$a(0), "发送红包素材");
                }
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
