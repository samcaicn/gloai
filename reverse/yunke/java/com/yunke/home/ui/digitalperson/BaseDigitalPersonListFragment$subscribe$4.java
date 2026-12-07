package com.yunke.home.ui.digitalperson;
final class BaseDigitalPersonListFragment$subscribe$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment this$0;

    public BaseDigitalPersonListFragment$subscribe$4(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((kotlin.Pair) p1));
        return kotlin.l.a;
    }

    public final void invoke(kotlin.Pair p3)
    {
        this.this$0.dismissLoadingDialog();
        if (((CharSequence) p3.getSecond()).length() > 0) {
            android.content.Context v2_1 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v2_1, ((CharSequence) p3.getSecond()));
        }
        return;
    }
}
