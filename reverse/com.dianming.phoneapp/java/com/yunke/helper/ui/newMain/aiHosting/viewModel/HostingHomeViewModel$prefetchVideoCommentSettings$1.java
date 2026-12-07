package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingHomeViewModel$prefetchVideoCommentSettings$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel b;

    HostingHomeViewModel$prefetchVideoCommentSettings$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$prefetchVideoCommentSettings$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel$prefetchVideoCommentSettings$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.Result$Companion v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_2 = this.a;
        try {
            if (v1_2 == null) {
                kotlin.ResultKt.throwOnFailure(p6);
                Object v6_30 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                if ((!v6_30.Z0()) || (v6_30.R0())) {
                    Object v6_16 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                    if ((!v6_16.X0()) || (v6_16.Q0())) {
                        Object v6_27 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                        if ((v6_27.a1()) && (!v6_27.S0())) {
                            Object v6_31 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.d(this.b);
                            this.a = 3;
                            if (v6_31.x("xhs", this) != v0_0) {
                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            } else {
                                return v0_0;
                            }
                        }
                    } else {
                        Object v6_19 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.d(this.b);
                        this.a = 2;
                        if (v6_19.x("tiktok", this) != v0_0) {
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } else {
                            return v0_0;
                        }
                    }
                } else {
                    Object v6_8 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.d(this.b);
                    this.a = 1;
                    if (v6_8.x("wechat", this) != v0_0) {
                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    } else {
                        return v0_0;
                    }
                }
            } else {
                if (v1_2 == 1) {
                    kotlin.ResultKt.throwOnFailure(p6);
                } else {
                    if (v1_2 == 2) {
                        kotlin.ResultKt.throwOnFailure(p6);
                    } else {
                        if (v1_2 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(p6);
                        }
                    }
                }
            }
        } catch (Object v6_13) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_13));
        } catch (Object v6_12) {
            throw v6_12;
        } catch (Object v6_10) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_10));
        } catch (Object v6_24) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_24));
        } catch (Object v6_23) {
            throw v6_23;
        } catch (Object v6_21) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_21));
        } catch (Object v6_2) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_2));
        } catch (Object v6_1) {
            throw v6_1;
        } catch (Object v6_35) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_35));
        }
        return kotlin.Unit.INSTANCE;
    }
}
