package com.yunke.home.ui.digitalperson;
final class DigitalOperationDialog$updateStatusDisplay$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.model.response.DigitalPersonDialogDisplay $display;
    final synthetic com.yunke.home.ui.digitalperson.DigitalOperationDialog this$0;

    public DigitalOperationDialog$updateStatusDisplay$3(com.yunke.home.model.response.DigitalPersonDialogDisplay p1, com.yunke.home.ui.digitalperson.DigitalOperationDialog p2)
    {
        this.$display = p1;
        this.this$0 = p2;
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
        com.yunke.home.model.response.DigitalPersonAction v2_2 = this.$display.getLeftAction();
        if (v2_2 != null) {
            com.yunke.home.ui.digitalperson.DigitalOperationDialog.O(this.this$0).invoke(v2_2);
        }
        return;
    }
}
