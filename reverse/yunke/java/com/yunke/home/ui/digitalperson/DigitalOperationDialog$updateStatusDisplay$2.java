package com.yunke.home.ui.digitalperson;
final class DigitalOperationDialog$updateStatusDisplay$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.model.response.DigitalPersonDialogDisplay $display;
    final synthetic com.yunke.home.ui.digitalperson.DigitalOperationDialog this$0;

    public DigitalOperationDialog$updateStatusDisplay$2(com.yunke.home.ui.digitalperson.DigitalOperationDialog p1, com.yunke.home.model.response.DigitalPersonDialogDisplay p2)
    {
        this.this$0 = p1;
        this.$display = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        com.yunke.home.ui.digitalperson.DigitalOperationDialog.O(this.this$0).invoke(this.$display.getRightAction());
        return;
    }
}
