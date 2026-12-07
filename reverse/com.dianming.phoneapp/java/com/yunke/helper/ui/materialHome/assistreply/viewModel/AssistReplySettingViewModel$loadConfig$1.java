package com.yunke.helper.ui.materialHome.assistreply.viewModel;
final class AssistReplySettingViewModel$loadConfig$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel c;

    AssistReplySettingViewModel$loadConfig$1(com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel$loadConfig$1(this.c, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel$loadConfig$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        Object v1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.channels.Channel v0_2 = this.b;
        try {
            if (v0_2 == null) {
                kotlin.ResultKt.throwOnFailure(p13);
                Object v13_1 = com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel.a(this.c);
                this.b = 1;
                p13 = v13_1.k(this);
                if (p13 != v1) {
                    Object v13_8 = kotlin.Result.constructor-impl(((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) p13));
                    kotlinx.coroutines.channels.Channel v0_5 = this.c;
                    if (kotlin.Result.isSuccess-impl(v13_8)) {
                        String v4_2 = ((com.yunke.common.net.request.hosting.HostingV2ConfigEntity) v13_8);
                        com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel.e(v0_5, kotlin.coroutines.jvm.internal.Boxing.boxInt(v4_2.getRobotType()));
                        com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel.d(v0_5, 1);
                        kotlinx.coroutines.channels.Channel v0_6 = com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel.c(v0_5);
                        do {
                            boolean v3_1 = v0_6.getValue();
                            com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState v5_3 = ((com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState) v3_1);
                            String v6 = v4_2.getRobotId();
                            String v7 = v4_2.getRobotName();
                            String v8_0 = "";
                            if (v7 == null) {
                                v7 = "";
                            }
                            int v10_0 = 0;
                            if (kotlin.text.StringsKt.isBlank(v7)) {
                                v7 = 0;
                            }
                            if (v7 == null) {
                                v7 = "未设置";
                            }
                            int v9_1 = v4_2.getRobotDescription();
                            if (v9_1 != 0) {
                                v8_0 = v9_1;
                            }
                            if (!kotlin.text.StringsKt.isBlank(v8_0)) {
                                v10_0 = v8_0;
                            }
                            if (v10_0 == 0) {
                                v10_0 = "暂无描述";
                            }
                        } while(!v0_6.compareAndSet(v3_1, com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState.f(v5_3, v6, v7, v10_0, 0, 8, 0)));
                    }
                    if (kotlin.Result.exceptionOrNull-impl(v13_8) != null) {
                        kotlinx.coroutines.channels.Channel v0_8 = com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel.b(this.c);
                        boolean v3_5 = new com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingEvent$ShowToast("配置加载失败，请稍后重试");
                        this.a = v13_8;
                        this.b = 2;
                        if (v0_8.send(v3_5, this) == v1) {
                            return v1;
                        }
                    }
                } else {
                    return v1;
                }
            } else {
                if (v0_2 == 1) {
                    kotlin.ResultKt.throwOnFailure(p13);
                } else {
                    if (v0_2 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p13);
                    }
                }
            }
        } catch (kotlinx.coroutines.channels.Channel v0_4) {
            v13_8 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_4));
        } catch (kotlinx.coroutines.channels.Channel v0_3) {
            throw v0_3;
        } catch (kotlinx.coroutines.channels.Channel v0_1) {
            v13_8 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_1));
        }
        return kotlin.Unit.INSTANCE;
    }
}
