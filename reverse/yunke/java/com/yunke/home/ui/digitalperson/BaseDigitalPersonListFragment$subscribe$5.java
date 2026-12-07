package com.yunke.home.ui.digitalperson;
final class BaseDigitalPersonListFragment$subscribe$5 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment this$0;

    public BaseDigitalPersonListFragment$subscribe$5(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Boolean) p1));
        return kotlin.l.a;
    }

    public final void invoke(Boolean p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNull(p1);
        if (p1.booleanValue()) {
            this.this$0.R().notifyDataSetChanged();
        }
        return;
    }
}
