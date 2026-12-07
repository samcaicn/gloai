package com.yunke.home.ui.digitalperson;
final class DigitalPersonFragment$startCarouselMonitor$1$1$1 extends kotlin.jvm.internal.Lambda implements j4.q {
    final synthetic com.yunke.home.model.response.HBScriptInfo $scriptInfo;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonFragment this$0;

    public DigitalPersonFragment$startCarouselMonitor$1$1$1(com.yunke.home.ui.digitalperson.DigitalPersonFragment p1, com.yunke.home.model.response.HBScriptInfo p2)
    {
        this.this$0 = p1;
        this.$scriptInfo = p2;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((Number) p1).intValue(), ((String) p2), ((Boolean) p3).booleanValue());
        return kotlin.l.a;
    }

    public final void invoke(int p7, String p8, boolean p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "desc");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.this$0), 0, 0, new com.yunke.home.ui.digitalperson.DigitalPersonFragment$startCarouselMonitor$1$1$1$1(this.this$0, this.$scriptInfo, p9, 0), 3, 0);
        return;
    }
}
