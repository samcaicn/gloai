package com.yunke.helper.ui.newMain.material.panel;
public final class MaterialPanelController$special$$inlined$flatMapLatest$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3 {
    int a;
    private synthetic Object b;
    synthetic Object c;

    public MaterialPanelController$special$$inlined$flatMapLatest$1(kotlin.coroutines.Continuation p2)
    {
        super(3, p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.invoke(((kotlinx.coroutines.flow.FlowCollector) p1), p2, ((kotlin.coroutines.Continuation) p3));
    }

    public final Object invoke(kotlinx.coroutines.flow.FlowCollector p2, Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$special$$inlined$flatMapLatest$1 v0_1 = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$special$$inlined$flatMapLatest$1(p4);
        v0_1.b = p2;
        v0_1.c = p3;
        return v0_1.invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.flow.Flow v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p11);
            kotlin.Unit v11_6 = ((kotlinx.coroutines.flow.FlowCollector) this.b);
            kotlinx.coroutines.flow.Flow v1_5 = ((kotlin.Pair) this.c);
            kotlinx.coroutines.flow.Flow v1_3 = new androidx.paging.Pager(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.d(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.a), 0, new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$materialPagedList$2$1(((Integer) v1_5.component2()), ((com.yunke.helper.ui.newMain.material.model.MaterialViewType) v1_5.component1())), 2, 0).getFlow();
            this.a = 1;
            if (kotlinx.coroutines.flow.FlowKt.emitAll(v11_6, v1_3, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p11);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
