package com.yunke.helper.ui.newMain.viewModel;
final class NewTaskViewModel$load$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel c;

    NewTaskViewModel$load$1(com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel$load$1 v0_1 = new com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel$load$1(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel$load$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p20)
    {
        kotlinx.coroutines.flow.MutableStateFlow v2_2;
        kotlin.Unit v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.flow.MutableStateFlow v2_4 = this.a;
        try {
            if (v2_4 == null) {
                kotlin.ResultKt.throwOnFailure(p20);
                kotlinx.coroutines.flow.MutableStateFlow v2_1 = com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel.c(this.c);
                this.a = 1;
                v2_2 = v2_1.c(1, 1, 2, this);
                if (v2_2 != v0_1) {
                    kotlin.Unit v0_6 = kotlin.Result.constructor-impl(((com.yunke.common.net.entity.TaskStatListEntity) v2_2));
                } else {
                    return v0_1;
                }
            } else {
                if (v2_4 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p20);
                    v2_2 = p20;
                }
            }
        } catch (kotlin.Unit v0_4) {
            v0_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_4));
        }
        kotlinx.coroutines.flow.MutableStateFlow v2_6 = this.c;
        if (kotlin.Result.isSuccess-impl(v0_6)) {
            kotlin.Unit v0_7 = ((com.yunke.common.net.entity.TaskStatListEntity) v0_6);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_7, com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel.b(v2_6))) {
                com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel.e(v2_6, v0_7);
                kotlinx.coroutines.flow.MutableStateFlow v2_7 = com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel.d(v2_6);
                do {
                    int v6_1;
                    boolean v4_4 = v2_7.getValue();
                    com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState v5_2 = ((com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState) v4_4);
                    int v6_0 = v0_7.getPendingHandleList();
                    int v7_1 = 0;
                    if (v6_0 == 0) {
                        v6_1 = 0;
                    } else {
                        v6_1 = v6_0.getCount();
                    }
                    int v8_2;
                    int v8_1 = v0_7.getTodayTodoList();
                    if (v8_1 == 0) {
                        v8_2 = 0;
                    } else {
                        v8_2 = v8_1.getCount();
                    }
                    java.util.ArrayList v9_3 = v0_7.getTodayCompletedList();
                    if (v9_3 != null) {
                        v7_1 = v9_3.getCount();
                    }
                    java.util.ArrayList v9_5;
                    java.util.ArrayList v9_4 = v0_7.getPendingHandleList();
                    java.util.ArrayList v10_2 = 0;
                    if (v9_4 == null) {
                        v9_5 = 0;
                    } else {
                        v9_5 = v9_4.getList();
                    }
                    if (v9_5 == null) {
                        v9_5 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    java.util.ArrayList v9_6 = kotlin.collections.CollectionsKt.take(v9_5, 2);
                    int v11_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v9_6, 10));
                    java.util.ArrayList v9_7 = v9_6.iterator();
                    while (v9_7.hasNext()) {
                        v11_2.add(com.yunke.helper.ui.newMain.model.TaskCardUiModelKt.toCardUiModel(((com.yunke.common.net.entity.TaskStatItemEntity) v9_7.next())));
                    }
                    java.util.ArrayList v9_8 = v0_7.getTodayTodoList();
                    if (v9_8 != null) {
                        v10_2 = v9_8.getList();
                    }
                    if (v10_2 == null) {
                        v10_2 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    java.util.ArrayList v9_0 = kotlin.collections.CollectionsKt.take(v10_2, 2);
                    java.util.ArrayList v10_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v9_0, 10));
                    java.util.ArrayList v9_1 = v9_0.iterator();
                    while (v9_1.hasNext()) {
                        v10_1.add(com.yunke.helper.ui.newMain.model.TaskCardUiModelKt.toCardUiModel(((com.yunke.common.net.entity.TaskStatItemEntity) v9_1.next())));
                    }
                } while(!v2_7.compareAndSet(v4_4, com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState.l(v5_2, v6_1, v8_2, v7_1, v11_2, v10_1, 0, 0, 0, 0, 0, 992, 0)));
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
