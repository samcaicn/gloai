package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingWheelPickerKt$HostingWheelPicker$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic androidx.compose.runtime.State b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic int d;

    HostingWheelPickerKt$HostingWheelPicker$1$1(androidx.compose.runtime.State p1, kotlin.jvm.functions.Function1 p2, int p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPicker$1$1(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPicker$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPicker$1$1$2 v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            kotlin.Unit v6_1 = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(new com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPicker$1$1$1(this.b));
            com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPicker$1$1$2 v1_1 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPicker$1$1$2(this.c, this.d);
            this.a = 1;
            if (v6_1.collect(v1_1, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
