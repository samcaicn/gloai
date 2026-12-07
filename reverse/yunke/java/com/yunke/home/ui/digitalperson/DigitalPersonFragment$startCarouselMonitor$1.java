package com.yunke.home.ui.digitalperson;
final class DigitalPersonFragment$startCarouselMonitor$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $hasRefreshedOnStart;
    final synthetic com.yunke.home.model.response.HBScriptInfo $scriptInfo;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonFragment this$0;

    public DigitalPersonFragment$startCarouselMonitor$1(com.yunke.home.ui.digitalperson.DigitalPersonFragment p1, com.yunke.home.model.response.HBScriptInfo p2, kotlin.jvm.internal.Ref$BooleanRef p3)
    {
        this.this$0 = p1;
        this.$scriptInfo = p2;
        this.$hasRefreshedOnStart = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.ui.digitalperson.CarouselProgress) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.ui.digitalperson.CarouselProgress p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "progress");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.this$0), 0, 0, new com.yunke.home.ui.digitalperson.DigitalPersonFragment$startCarouselMonitor$1$1(p9, this.this$0, this.$scriptInfo, this.$hasRefreshedOnStart, 0), 3, 0);
        return;
    }
}
