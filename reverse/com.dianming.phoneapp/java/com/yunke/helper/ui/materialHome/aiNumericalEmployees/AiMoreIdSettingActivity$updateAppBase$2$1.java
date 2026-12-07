package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
final class AiMoreIdSettingActivity$updateAppBase$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity b;
    final synthetic boolean c;
    final synthetic boolean d;
    final synthetic boolean e;
    final synthetic boolean f;
    final synthetic boolean g;
    final synthetic boolean h;

    AiMoreIdSettingActivity$updateAppBase$2$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity p1, boolean p2, boolean p3, boolean p4, boolean p5, boolean p6, boolean p7, kotlin.coroutines.Continuation p8)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        this.g = p6;
        this.h = p7;
        super(1, p8);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p10)
    {
        return new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$updateAppBase$2$1(this.b, this.c, this.d, this.e, this.f, this.g, this.h, p10);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity$updateAppBase$2$1) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p10);
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity v1_1 = this.b;
            boolean v2_1 = this.c;
            boolean v3 = this.d;
            boolean v4 = this.e;
            boolean v5 = this.f;
            boolean v6 = this.g;
            boolean v7 = this.h;
            this.a = 1;
            IllegalStateException v10_1 = v1_1.X(v2_1, v3, v4, v5, v6, v7, this);
            if (v10_1 != v0_0) {
                return v10_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p10);
                return p10;
            }
        }
    }
}
