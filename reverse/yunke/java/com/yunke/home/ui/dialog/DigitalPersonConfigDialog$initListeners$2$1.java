package com.yunke.home.ui.dialog;
final class DigitalPersonConfigDialog$initListeners$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.dialog.DigitalPersonConfigDialog this$0;

    public DigitalPersonConfigDialog$initListeners$2$1(com.yunke.home.ui.dialog.DigitalPersonConfigDialog p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.l.a;
    }

    public final void invoke(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "scannedText");
        android.content.Context v0_4 = com.yunke.home.ui.dialog.DigitalPersonConfigDialog.Q(this.this$0);
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.etUk.setText(p3);
        android.content.Context v0_2 = this.this$0.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "getContext(...)");
        com.android.lib.base.utils.l.a.d(v0_2, "扫描成功");
        com.yunke.home.ui.dialog.DigitalPersonConfigDialog.R(this.this$0);
        return;
    }
}
