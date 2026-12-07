package com.yunke.helper.script.notification;
final class WechatSendSmallRoutineNineManager$checkWx$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.repository.db.table.AppInstanceModel $appModel;
    int I$0;
    int label;

    WechatSendSmallRoutineNineManager$checkWx$2(com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        this.$appModel = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkWx$2(this.$appModel, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$checkWx$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        long v1_2;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = this.label;
        if (v1_1 == 0) {
            Object v9_4;
            kotlin.ResultKt.throwOnFailure(p9);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动微信中，请稍等...");
            Object v9_3 = this.$appModel;
            if (v9_3 == null) {
                v9_4 = 0;
            } else {
                v9_4 = v9_3.getIndex();
            }
            v1_2 = v9_4;
            com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
            this.I$0 = v1_2;
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) != v0_0) {
                this.label = 2;
                if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("微信", v1_2, this) != v0_0) {
                    this.label = 3;
                    if (kotlinx.coroutines.DelayKt.delay(3000, this) != v0_0) {
                        if (this.$appModel == null) {
                            this.label = 4;
                            p9 = com.yunke.helper.script.util.WechatScriptUtil.a.l(this);
                            if (p9 != v0_0) {
                                if (((Boolean) p9).booleanValue()) {
                                    this.label = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, this) == v0_0) {
                                        return v0_0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_2 = this.I$0;
                kotlin.ResultKt.throwOnFailure(p9);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(p9);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(p9);
                    } else {
                        if (v1_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(p9);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(p9);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
