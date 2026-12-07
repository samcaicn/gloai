package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic kotlin.jvm.functions.Function3 d;

    HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingPlatformSettingViewModel p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function3 p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$1(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$1$1 v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            kotlin.Unit v6_6 = this.b.h();
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$1$1 v1_0 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingPlatformSettingScreenKt$HostingPlatformSettingScreen$1$1(this.c, this.d);
            this.a = 1;
            if (v6_6.collect(v1_0, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
