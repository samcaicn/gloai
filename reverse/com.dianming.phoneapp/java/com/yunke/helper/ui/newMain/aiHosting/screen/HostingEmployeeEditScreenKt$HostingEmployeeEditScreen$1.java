package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic kotlin.jvm.functions.Function0 e;
    final synthetic kotlin.jvm.functions.Function0 f;

    HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function0 p5, kotlin.coroutines.Continuation p6)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p8, kotlin.coroutines.Continuation p9)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$1(this.b, this.c, this.d, this.e, this.f, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$1$1 v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p8);
            kotlin.Unit v8_6 = this.b.q();
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$1$1 v1_0 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$1$1(this.c, this.d, this.e, this.f);
            this.a = 1;
            if (v8_6.collect(v1_0, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p8);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
