package com.yunke.home.ui.timbre;
final class ChooseSpeakerFragment$subscribe$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.timbre.ChooseSpeakerFragment this$0;

    public ChooseSpeakerFragment$subscribe$3(com.yunke.home.ui.timbre.ChooseSpeakerFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p2)
    {
        if ((p2 instanceof p.b)) {
            android.content.Context v1_2 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
            com.android.lib.base.utils.l.a.c(v1_2, com.yunke.home.R$string.timbre_filter_load_fail);
        }
        return;
    }
}
