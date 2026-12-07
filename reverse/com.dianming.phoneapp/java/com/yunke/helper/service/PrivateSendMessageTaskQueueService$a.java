package com.yunke.helper.service;
final class PrivateSendMessageTaskQueueService$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic com.yunke.helper.service.PrivateSendMessageTaskQueueService c;
    final synthetic android.content.Intent d;

    PrivateSendMessageTaskQueueService$a(String p1, com.yunke.helper.service.PrivateSendMessageTaskQueueService p2, android.content.Intent p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.service.PrivateSendMessageTaskQueueService$a(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.service.PrivateSendMessageTaskQueueService$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        com.yunke.helper.service.PrivateSendMessageTaskQueueService v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.service.PrivateSendMessageUtil v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p9);
            if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, "startTask")) {
                com.yunke.helper.ui.automaticHosting.AutomaticHostingHelper.a.k(this.c);
                com.yunke.helper.service.PrivateSendMessageTaskQueueService v9_4 = this.c;
                this.a = 1;
                if (com.yunke.helper.service.PrivateSendMessageTaskQueueService.c(v9_4, v9_4, this) != v0_0) {
                    this.a = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1000, this) != v0_0) {
                        com.yunke.helper.autoTask.AiTaskAutoUtil.a.p();
                        this.a = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, this) == v0_0) {
                            return v0_0;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(p9);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(p9);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p9);
                    }
                }
            }
        }
        com.yunke.helper.service.PrivateSendMessageTaskQueueService v9_12 = com.yunke.login.l0.C().userId;
        com.yunke.helper.service.PrivateSendMessageTaskQueueService v0_2 = "";
        if (v9_12 == null) {
            v9_12 = "";
        }
        com.yunke.helper.service.PrivateSendMessageUtil v1_3 = this.d.getStringExtra("delId");
        if (v1_3 != null) {
            v0_2 = v1_3;
        }
        com.yunke.helper.service.PrivateSendMessageUtil v1_4 = this.b;
        switch (v1_4.hashCode()) {
            case -2129302265:
                if (v1_4.equals("startTask")) {
                    com.yunke.helper.service.PrivateSendMessageTaskQueueService.e(this.c, v9_12);
                } else {
                }
            case -1367724422:
                if (v1_4.equals("cancel")) {
                    com.yunke.helper.autoTask.AiTaskStartActivity.d.a();
                    com.yunke.helper.service.PrivateSendMessageTaskQueueService.a(this.c);
                } else {
                }
                break;
            case -1335458389:
                if (v1_4.equals("delete")) {
                    com.yunke.helper.service.PrivateSendMessageUtil.a.b(this.c, v9_12, v0_2);
                    com.yunke.helper.service.PrivateSendMessageTaskQueueService.b(this.c);
                } else {
                }
                break;
            case -934610812:
                if (v1_4.equals("remove")) {
                    com.yunke.helper.service.PrivateSendMessageUtil.a.b(this.c, v9_12, v0_2);
                    com.yunke.helper.service.PrivateSendMessageTaskQueueService.b(this.c);
                } else {
                }
                break;
            case 96784904:
                if (v1_4.equals("error")) {
                    com.yunke.helper.service.PrivateSendMessageUtil.a.b(this.c, v9_12, v0_2);
                    com.yunke.helper.service.PrivateSendMessageTaskQueueService.b(this.c);
                } else {
                }
                break;
            default:
        }
        return kotlin.Unit.INSTANCE;
    }
}
