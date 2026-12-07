package com.yunke.helper.ui.materialHome.viewModel;
final class HomeMsgViewModel$getReadCount$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel b;

    HomeMsgViewModel$getReadCount$1(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$getReadCount$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$getReadCount$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p14)
    {
        boolean v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = this.a;
        try {
            if (v1_0 == 0) {
                kotlin.ResultKt.throwOnFailure(p14);
                this.a = 1;
                p14 = com.yunke.helper.ui.materialHome.MsgApi.a.d(this);
                if (p14 != v0_0) {
                    int v1_1;
                    boolean v0_2 = 0;
                    if (((com.yunke.entity.YunkeDataEntity) p14) == null) {
                        v1_1 = 0;
                    } else {
                        v1_1 = ((com.yunke.common.net.entity.ReadCountEntity) ((com.yunke.entity.YunkeDataEntity) p14).getData());
                    }
                    if (((com.yunke.entity.YunkeDataEntity) p14) != null) {
                        v0_2 = ((com.yunke.entity.YunkeDataEntity) p14).getCode();
                    }
                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v0_2, "10000")) && (v1_1 != 0)) {
                        kotlinx.coroutines.flow.MutableStateFlow v14_7 = com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel.e(this.b);
                        do {
                            int v6;
                            boolean v0_3 = v14_7.getValue();
                            if (v1_1.getTaskNum() > 0) {
                                v6 = 1;
                            } else {
                                if (v1_1.getSysNum() <= 0) {
                                    v6 = 0;
                                } else {
                                }
                            }
                        } while(!v14_7.compareAndSet(v0_3, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState.i(((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState) v0_3), 0, 0, v6, 0, 0, 0, 0, 123, 0)));
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p14);
                }
            }
        } catch (Exception) {
        }
        return kotlin.Unit.INSTANCE;
    }
}
