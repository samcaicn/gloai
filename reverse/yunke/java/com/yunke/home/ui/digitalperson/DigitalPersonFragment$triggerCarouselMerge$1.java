package com.yunke.home.ui.digitalperson;
final class DigitalPersonFragment$triggerCarouselMerge$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $hasRefreshedOnStart;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonFragment this$0;

    public DigitalPersonFragment$triggerCarouselMerge$1(com.yunke.home.ui.digitalperson.DigitalPersonFragment p1, kotlin.jvm.internal.Ref$BooleanRef p2)
    {
        this.this$0 = p1;
        this.$hasRefreshedOnStart = p2;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.home.model.response.HBScriptInfo) p1), ((Boolean) p2).booleanValue());
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.response.HBScriptInfo p9, boolean p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "updatedScriptInfo");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.this$0), 0, 0, new com.yunke.home.ui.digitalperson.DigitalPersonFragment$triggerCarouselMerge$1$1(this.this$0, p9, p10, this.$hasRefreshedOnStart, 0), 3, 0);
        return;
    }
}
