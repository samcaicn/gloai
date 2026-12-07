package com.yunke.helper.ui.materialHome.viewModel;
final class HomeMsgViewModel$getArticleStats$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel b;

    HomeMsgViewModel$getArticleStats$1(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$getArticleStats$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$getArticleStats$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        boolean v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = this.a;
        try {
            if (v1_0 == 0) {
                kotlin.ResultKt.throwOnFailure(p13);
                this.a = 1;
                p13 = com.yunke.helper.ui.materialHome.MsgApi.a.b(this);
                if (p13 != v0_0) {
                    int v1_1;
                    boolean v0_2 = 0;
                    if (((com.yunke.entity.YunkeDataEntity) p13) == null) {
                        v1_1 = 0;
                    } else {
                        v1_1 = ((com.yunke.common.net.entity.BrowsePeopleEntity) ((com.yunke.entity.YunkeDataEntity) p13).getData());
                    }
                    if (((com.yunke.entity.YunkeDataEntity) p13) != null) {
                        v0_2 = ((com.yunke.entity.YunkeDataEntity) p13).getCode();
                    }
                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v0_2, "10000")) && (v1_1 != 0)) {
                        kotlinx.coroutines.flow.MutableStateFlow v13_7 = com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel.e(this.b);
                        do {
                            boolean v0_3 = v13_7.getValue();
                            com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState v2_2 = ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState) v0_3);
                            int v3_0 = v1_1.getBrowsePeople();
                            if (v3_0 == 0) {
                                v3_0 = kotlin.collections.CollectionsKt.emptyList();
                            }
                        } while(!v13_7.compareAndSet(v0_3, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState.i(v2_2, 0, 0, 0, new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$BrowseUiModel(v3_0, String.valueOf(v1_1.getBrowsePeopleNum())), 0, 0, 0, 119, 0)));
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p13);
                }
            }
        } catch (Exception) {
        }
        return kotlin.Unit.INSTANCE;
    }
}
