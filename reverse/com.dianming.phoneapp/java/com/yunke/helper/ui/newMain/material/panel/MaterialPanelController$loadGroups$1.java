package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelController$loadGroups$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialViewType c;
    final synthetic int d;

    MaterialPanelController$loadGroups$1(com.yunke.helper.ui.newMain.material.model.MaterialViewType p1, int p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$loadGroups$1(this.c, this.d, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$loadGroups$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p21)
    {
        boolean v2_5;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v3_3;
        kotlinx.coroutines.flow.MutableStateFlow v0_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_3 = this.b;
        try {
            if (!v2_3) {
                kotlin.ResultKt.throwOnFailure(p21);
                v2_5 = new java.util.ArrayList();
                int v4_7 = this.c;
                int v5_0 = this.d;
                int v6_1 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b();
                int v4_1 = v4_7.b();
                int v7_2 = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$loadGroups$1$1$1(v2_5, v5_0);
                this.a = v2_5;
                this.b = 1;
                v3_3 = v6_1.d(v4_1, v7_2, this);
                if (v3_3 == v0_4) {
                    return v0_4;
                }
            } else {
                if (v2_3 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_5 = ((java.util.List) this.a);
                    kotlin.ResultKt.throwOnFailure(p21);
                    v3_3 = p21;
                }
            }
        } catch (kotlinx.coroutines.flow.MutableStateFlow v0_12) {
            kotlinx.coroutines.flow.MutableStateFlow v0_10 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_12));
        } catch (kotlinx.coroutines.flow.MutableStateFlow v0_11) {
            throw v0_11;
        } catch (kotlinx.coroutines.flow.MutableStateFlow v0_8) {
            v0_10 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_8));
        }
        v0_10 = kotlin.Result.constructor-impl(((java.util.List) v3_3));
        if ((kotlin.Result.isSuccess-impl(v0_10)) && (com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.a() == this.d)) {
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v3_7 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.c();
            do {
                int v4_5 = v3_7.getValue();
            } while(!v3_7.compareAndSet(v4_5, com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState.n(((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) v4_5), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, kotlin.collections.CollectionsKt.toList(v2_5), 0, 1023, 0)));
        }
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v3_8 = this.d;
        kotlinx.coroutines.flow.MutableStateFlow v0_14 = kotlin.Result.exceptionOrNull-impl(v0_10);
        if (v0_14 != null) {
            int v4_9 = new StringBuilder();
            v4_9.append("筛选卡分组拉取失败：");
            v4_9.append(v0_14);
            com.yunke.util.j.a("MaterialPanel", v4_9.toString());
            if ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.a() == v3_8) && (v2_5.isEmpty())) {
                kotlinx.coroutines.flow.MutableStateFlow v0_2 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.c();
                do {
                    boolean v2_0 = v0_2.getValue();
                } while(!v0_2.compareAndSet(v2_0, com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState.n(((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) v2_0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2047, 0)));
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
