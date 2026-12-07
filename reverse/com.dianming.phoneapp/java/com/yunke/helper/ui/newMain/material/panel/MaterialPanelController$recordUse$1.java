package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelController$recordUse$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic int c;

    MaterialPanelController$recordUse$1(String p1, int p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$recordUse$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$recordUse$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v1_0 = this.a;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p5);
                kotlin.Unit v5_15 = this.b;
                StringBuilder v1_3 = this.c;
                com.yunke.helper.ui.newMain.material.repository.MaterialRepository v3 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b();
                this.a = 1;
                if (v3.k(v5_15, v1_3, this) != v0_0) {
                    kotlin.Unit v5_6 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p5);
                }
            }
        } catch (kotlin.Unit v5_8) {
            v5_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_8));
        } catch (kotlin.Unit v5_7) {
            throw v5_7;
        } catch (kotlin.Unit v5_4) {
            v5_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_4));
        }
        String v0_2 = this.c;
        kotlin.Unit v5_11 = kotlin.Result.exceptionOrNull-impl(v5_6);
        if (v5_11 != null) {
            kotlin.Unit v5_12 = v5_11.getMessage();
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("面板取用上报失败 useType=");
            v1_2.append(v0_2);
            v1_2.append("：");
            v1_2.append(v5_12);
            com.yunke.util.j.c("MaterialPanel", v1_2.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
