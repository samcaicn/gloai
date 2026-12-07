package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$r extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic kotlin.jvm.internal.Ref$IntRef b;
    final synthetic android.content.Intent c;
    final synthetic android.content.Context d;

    AiTaskAutoUtil$r(kotlin.jvm.internal.Ref$IntRef p1, android.content.Intent p2, android.content.Context p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.autoTask.AiTaskAutoUtil$r(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiTaskAutoUtil$r) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        android.app.Application v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        android.content.Context v1_5 = this.a;
        if (v1_5 == null) {
            kotlin.ResultKt.throwOnFailure(p13);
            com.yunke.util.j.c("AutoTaskQueueService", "定时任务已启动");
            if (com.yunke.helper.autoTask.AiTaskAutoUtil.e().get()) {
                com.yunke.helper.autoTask.AutoTaskForegroundService$Companion v13_35 = com.yunke.helper.autoTask.AiTaskAutoUtil.e().get();
                android.app.Application v0_4 = new StringBuilder();
                v0_4.append("---isShowMoreActivity");
                v0_4.append(v13_35);
                com.yunke.util.j.c("AutoTaskQueueService", v0_4.toString());
                return kotlin.Unit.INSTANCE;
            } else {
                android.content.Intent v5_4;
                if (this.b.element != 0) {
                    v5_4 = 7000;
                } else {
                    v5_4 = 4500;
                }
                this.a = 1;
                if (kotlinx.coroutines.DelayKt.delay(v5_4, this) == v0_0) {
                    return v0_0;
                } else {
                    com.yunke.helper.autoTask.AutoTaskForegroundService$Companion v13_14 = com.yunke.helper.autoTask.AiTaskAutoUtil.e().get();
                    android.content.Context v1_4 = new StringBuilder();
                    v1_4.append("isShowMoreActivity---");
                    v1_4.append(v13_14);
                    com.yunke.util.j.c("AutoTaskQueueService", v1_4.toString());
                    if ((this.b.element < 3) || (com.yunke.helper.autoTask.AiTaskAutoUtil.e().get())) {
                        if (!com.yunke.helper.autoTask.AiTaskAutoUtil.e().get()) {
                            com.yunke.helper.autoTask.AutoTaskForegroundService$Companion v13_23 = this.b.element;
                            if (v13_23 != null) {
                                if (v13_23 != 1) {
                                    com.yunke.helper.autoTask.AutoTaskForegroundService.a.a(this.d, this.c);
                                } else {
                                    kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.autoTask.AiTaskAutoUtil$r$a(this.c, 0), 3, 0);
                                }
                            } else {
                                com.yunke.helper.autoTask.AiTaskAutoUtil.f(com.yunke.helper.autoTask.AiTaskAutoUtil.a, this.d, this.c);
                            }
                            com.yunke.helper.autoTask.AutoTaskForegroundService$Companion v13_27 = this.b;
                            android.content.Context v1_11 = (v13_27.element + 1);
                            v13_27.element = v1_11;
                            com.yunke.helper.autoTask.AutoTaskForegroundService$Companion v13_29 = new StringBuilder();
                            v13_29.append("---appModel != null---重试多开页面第");
                            v13_29.append(v1_11);
                            v13_29.append("次--");
                            com.yunke.util.j.c("AutoTaskQueueService", v13_29.toString());
                        } else {
                            com.yunke.helper.autoTask.AiTaskAutoUtil.g(com.yunke.helper.autoTask.AiTaskAutoUtil.a);
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        android.content.Context v1_0 = this.c;
                        this.a = 2;
                        p13 = com.yunke.helper.autoTask.AiTaskAutoUtil.c(com.yunke.helper.autoTask.AiTaskAutoUtil.a, v1_0, this);
                        if (p13 == v0_0) {
                            return v0_0;
                        }
                    }
                }
            }
        } else {
            if (v1_5 == 1) {
                kotlin.ResultKt.throwOnFailure(p13);
            } else {
                if (v1_5 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p13);
                }
            }
        }
        if (!((Boolean) p13).booleanValue()) {
            com.yunke.helper.ui.windows.Windows.a.H();
            com.yunke.util.j.c("AutoTaskQueueService", "---appModel != null---开启托管悬浮窗--兜底方案执行失败，开启托管弹窗。");
            com.yunke.helper.autoTask.AutoTaskForegroundService$Companion v13_11 = com.yunke.helper.autoTask.AITaskTimeUtil.a;
            android.app.Application v0_2 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "mContext");
            v13_11.h(v0_2, v13_11.a());
        }
        return kotlin.Unit.INSTANCE;
    }
}
