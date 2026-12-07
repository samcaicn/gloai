package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingEmployeeEditViewModel$chooseKnowledgeSource$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic boolean b;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel c;
    final synthetic boolean d;

    HostingEmployeeEditViewModel$chooseKnowledgeSource$1(boolean p1, com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel p2, boolean p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$chooseKnowledgeSource$1(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel$chooseKnowledgeSource$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p23)
    {
        kotlin.Unit v1_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_2 = this.a;
        if (v2_2 == null) {
            kotlin.ResultKt.throwOnFailure(p23);
            if (!this.b) {
                Object v2_1 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.e(this.c);
                do {
                    com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$RequestCloudPick v4_0 = v2_1.getValue();
                } while(!v2_1.compareAndSet(v4_0, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) v4_0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8191, 0)));
                com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$RequestCloudPick v4_3;
                Object v2_4 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.d(this.c);
                if (!this.d) {
                    v4_3 = com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$RequestCloudPick.a;
                } else {
                    v4_3 = com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$RequestLocalPick.a;
                }
                this.a = 2;
                if (v2_4.send(v4_3, this) != v1_0) {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                Object v2_7 = com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel.d(this.c);
                com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast v3_2 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditEvent$ShowToast("本地知识库和云端支持库暂不支持同时使用");
                this.a = 1;
                if (v2_7.send(v3_2, this) != v1_0) {
                    return kotlin.Unit.INSTANCE;
                }
            }
            return v1_0;
        } else {
            if ((v2_2 != 1) && (v2_2 != 2)) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p23);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
