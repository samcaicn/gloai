package com.yunke.helper.ui.newMain.viewModel;
final class CusListViewModel$loadAccounts$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.ui.newMain.viewModel.CusListViewModel c;

    CusListViewModel$loadAccounts$1(com.yunke.helper.ui.newMain.viewModel.CusListViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.newMain.viewModel.CusListViewModel$loadAccounts$1 v0_1 = new com.yunke.helper.ui.newMain.viewModel.CusListViewModel$loadAccounts$1(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.viewModel.CusListViewModel$loadAccounts$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p14)
    {
        kotlinx.coroutines.flow.MutableStateFlow v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v1_2 = this.a;
        try {
            if (!v1_2) {
                kotlin.ResultKt.throwOnFailure(p14);
                kotlin.Unit v14_2 = com.yunke.helper.ui.newMain.viewModel.CusListViewModel.a(this.c);
                this.a = 1;
                p14 = v14_2.b(this);
                if (p14 != v0_0) {
                    kotlin.Unit v14_9 = kotlin.Result.constructor-impl(((java.util.List) p14));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p14);
                }
            }
        } catch (kotlinx.coroutines.flow.MutableStateFlow v0_5) {
            v14_9 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_5));
        }
        kotlinx.coroutines.flow.MutableStateFlow v0_6 = this.c;
        if (kotlin.Result.isSuccess-impl(v14_9)) {
            boolean v1_6 = kotlin.collections.CollectionsKt.filterNotNull(((java.util.List) v14_9));
            com.yunke.helper.ui.newMain.viewModel.CusUiListState v3_7 = new java.util.ArrayList();
            boolean v1_7 = v1_6.iterator();
            while (v1_7.hasNext()) {
                int v4_1 = v1_7.next();
                int v5_3 = ((com.yunke.common.net.entity.TodayAccountEntity) v4_1).getWxId();
                if ((v5_3 != 0) && (v5_3.length() != 0)) {
                    v3_7.add(v4_1);
                }
            }
            java.util.ArrayList v8_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v3_7, 10));
            boolean v1_10 = v3_7.iterator();
            while(true) {
                int v4_0 = 0;
                int v5_0 = "";
                if (!v1_10.hasNext()) {
                    break;
                }
                com.yunke.helper.ui.newMain.viewModel.CusUiListState v3_2 = ((com.yunke.common.net.entity.TodayAccountEntity) v1_10.next());
                com.yunke.helper.ui.newMain.viewModel.CusUiListState v6_0 = v3_2.getWxId();
                if (v6_0 == null) {
                    v6_0 = "";
                }
                int v7_1 = v3_2.getWxAlias();
                if (v7_1 == 0) {
                    com.yunke.helper.ui.newMain.viewModel.CusUiListState v3_3 = v3_2.getWxId();
                    if (v3_3 != null) {
                        v5_0 = v3_3;
                    }
                } else {
                    if (!kotlin.text.StringsKt.isBlank(v7_1)) {
                        v4_0 = v7_1;
                    }
                    if (v4_0 != 0) {
                        v5_0 = v4_0;
                    }
                }
                v8_1.add(new com.yunke.helper.ui.newMain.model.CusWxAccountUiModel(v6_0, v5_0));
            }
            kotlinx.coroutines.flow.MutableStateFlow v0_7 = com.yunke.helper.ui.newMain.viewModel.CusListViewModel.b(v0_6);
            do {
                boolean v1_11 = v0_7.getValue();
                com.yunke.helper.ui.newMain.viewModel.CusUiListState v6_2 = ((com.yunke.helper.ui.newMain.viewModel.CusUiListState) v1_11);
                int v7_2 = 0;
                if (!v8_1.isEmpty()) {
                    com.yunke.helper.ui.newMain.viewModel.CusUiListState v3_10 = v8_1.iterator();
                    while (v3_10.hasNext()) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.newMain.model.CusWxAccountUiModel) v3_10.next()).f(), v6_2.i())) {
                            v7_2 = 1;
                            break;
                        }
                    }
                }
                com.yunke.helper.ui.newMain.viewModel.CusUiListState v3_13;
                int v10_1;
                if (v7_2 == 0) {
                    com.yunke.helper.ui.newMain.viewModel.CusUiListState v3_12 = ((com.yunke.helper.ui.newMain.model.CusWxAccountUiModel) kotlin.collections.CollectionsKt.firstOrNull(v8_1));
                    if (v3_12 == null) {
                        v3_13 = 0;
                    } else {
                        v3_13 = v3_12.f();
                    }
                    if (v3_13 != null) {
                        v10_1 = v3_13;
                    } else {
                        v10_1 = "";
                    }
                } else {
                    v3_13 = v6_2.i();
                }
            } while(!v0_7.compareAndSet(v1_11, com.yunke.helper.ui.newMain.viewModel.CusUiListState.f(v6_2, 0, v8_1, 1, v10_1, 1, 0)));
        }
        kotlin.Unit v14_1 = kotlin.Result.exceptionOrNull-impl(v14_9);
        if (v14_1 != null) {
            kotlinx.coroutines.flow.MutableStateFlow v0_2 = new StringBuilder();
            v0_2.append("微信账号列表拉取失败：");
            v0_2.append(v14_1);
            com.yunke.util.j.a("CusListViewModel", v0_2.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
