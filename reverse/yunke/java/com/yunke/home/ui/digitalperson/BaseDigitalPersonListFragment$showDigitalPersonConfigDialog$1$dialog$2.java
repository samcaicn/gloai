package com.yunke.home.ui.digitalperson;
final class BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1$dialog$2 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment this$0;

    public BaseDigitalPersonListFragment$showDigitalPersonConfigDialog$1$dialog$2(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField) p1), ((j4.l) p2));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.ui.dialog.DigitalPersonConfigDialog$ScanField p2, j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "callback");
        com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment.P(this.this$0, p3);
        com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment.M(this.this$0).launch(new android.content.Intent(this.this$0.requireContext(), com.yunke.home.ui.qr.QRScanActivity));
        return;
    }
}
