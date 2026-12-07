package com.yunke.home.ui.digitalperson;
final class BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1$dialog$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment this$0;

    public BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1$dialog$1(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.home.ui.dialog.DigitalPersonConfigDialog) p1), ((String) p2));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.ui.dialog.DigitalPersonConfigDialog p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "dlg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "uk");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.this$0), 0, 0, new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1$dialog$1$1(this.this$0, p9, p8, 0), 3, 0);
        return;
    }
}
