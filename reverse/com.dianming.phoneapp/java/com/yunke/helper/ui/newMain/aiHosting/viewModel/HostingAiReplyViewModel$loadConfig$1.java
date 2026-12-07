package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingAiReplyViewModel$loadConfig$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel c;

    HostingAiReplyViewModel$loadConfig$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$loadConfig$1(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel$loadConfig$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.channels.Channel v1_0 = this.b;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p6);
                Object v6_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.b(this.c);
                this.b = 1;
                p6 = v6_1.k(this);
                if (p6 != v0_0) {
                    Object v6_4 = kotlin.Result.constructor-impl(((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p6));
                    kotlinx.coroutines.channels.Channel v1_1 = this.c;
                    if (kotlin.Result.isSuccess-impl(v6_4)) {
                        String v4_2 = ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) v6_4);
                        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.e(v1_1, v4_2);
                        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.d(v1_1, 1);
                        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.a(v1_1, v4_2);
                    }
                    if (kotlin.Result.exceptionOrNull-impl(v6_4) != null) {
                        kotlinx.coroutines.channels.Channel v1_3 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel.c(this.c);
                        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyEvent$ShowToast v3_3 = new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyEvent$ShowToast("配置加载失败，请稍后重试");
                        this.a = v6_4;
                        this.b = 2;
                        if (v1_3.send(v3_3, this) == v0_0) {
                            return v0_0;
                        }
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 == 1) {
                    kotlin.ResultKt.throwOnFailure(p6);
                } else {
                    if (v1_0 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p6);
                    }
                }
            }
        } catch (Object v6_6) {
            v6_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_6));
        } catch (Object v6_5) {
            throw v6_5;
        } catch (Object v6_2) {
            v6_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_2));
        }
        return kotlin.Unit.INSTANCE;
    }
}
