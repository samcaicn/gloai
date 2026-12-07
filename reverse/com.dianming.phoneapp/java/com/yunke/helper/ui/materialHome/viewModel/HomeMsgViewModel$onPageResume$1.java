package com.yunke.helper.ui.materialHome.viewModel;
final class HomeMsgViewModel$onPageResume$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel b;

    HomeMsgViewModel$onPageResume$1(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$onPageResume$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$onPageResume$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        boolean v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.ArrayList v1_1 = this.a;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(p13);
                java.util.ArrayList v1_10 = com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel.a(this.b);
                this.a = 1;
                p13 = com.yunke.helper.ui.materialHome.MsgApi.a.c(1, v1_10, this);
                if (p13 != v0_0) {
                    java.util.ArrayList v1_2;
                    boolean v0_2 = 0;
                    if (((com.yunke.entity.YunkeDataEntity) p13) == null) {
                        v1_2 = 0;
                    } else {
                        v1_2 = ((com.yunke.entity.YunkeDataEntity) p13).getCode();
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v1_2, "10000")) {
                        kotlinx.coroutines.flow.MutableStateFlow v13_6 = ((com.yunke.entity.YunKeNewPageListEntity) ((com.yunke.entity.YunkeDataEntity) p13).getData());
                        if (v13_6 != null) {
                            v0_2 = v13_6.getPageList();
                        }
                        if (!v0_2) {
                            v0_2 = kotlin.collections.CollectionsKt.emptyList();
                        }
                        kotlinx.coroutines.flow.MutableStateFlow v13_8 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_2, 10));
                        boolean v0_3 = v0_2.iterator();
                        while (v0_3.hasNext()) {
                            java.util.ArrayList v1_12 = ((com.yunke.common.net.entity.TaskSystemMsgEntity) v0_3.next());
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_12, "it");
                            v13_8.add(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel.i.b(v1_12));
                        }
                        boolean v0_4 = this.b;
                        java.util.ArrayList v1_8 = new java.util.ArrayList();
                        kotlinx.coroutines.flow.MutableStateFlow v13_9 = v13_8.iterator();
                        while (v13_9.hasNext()) {
                            com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState v2_7 = v13_9.next();
                            if (com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel.c(v0_4).add(((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel) v2_7).l())) {
                                v1_8.add(v2_7);
                            }
                        }
                        if (!v1_8.isEmpty()) {
                            kotlinx.coroutines.flow.MutableStateFlow v13_13 = com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel.e(this.b);
                            do {
                                boolean v0_5 = v13_13.getValue();
                                com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState v2_5 = ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState) v0_5);
                            } while(!v13_13.compareAndSet(v0_5, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$UiState.i(v2_5, 0, kotlin.collections.CollectionsKt.plus(v1_8, v2_5.k()), 0, 0, 0, 0, 0, 125, 0)));
                        }
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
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
