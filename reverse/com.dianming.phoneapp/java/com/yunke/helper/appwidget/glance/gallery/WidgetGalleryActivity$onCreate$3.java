package com.yunke.helper.appwidget.glance.gallery;
final class WidgetGalleryActivity$onCreate$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int label;
    final synthetic com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity this$0;

    WidgetGalleryActivity$onCreate$3(com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$onCreate$3(this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$onCreate$3) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity v1_1 = this.this$0;
            this.label = 1;
            if (com.yunke.helper.appwidget.glance.WidgetGate.INSTANCE.refreshSwitchCache(v1_1, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
