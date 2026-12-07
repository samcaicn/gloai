package com.yunke.home.ui.dialog;
public final class CustomAttachTitleRightPopup extends com.lxj.xpopup.core.AttachPopupView {
    public final String E;
    public android.widget.TextView F;

    public CustomAttachTitleRightPopup(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "tips");
        super(p2);
        super.E = p3;
        return;
    }

    public void D()
    {
        super.D();
        int v0_2 = this.findViewById(com.yunke.home.R$id.tvTips);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "findViewById(...)");
        int v0_1 = ((android.widget.TextView) v0_2);
        this.F = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvTips");
            v0_1 = 0;
        }
        v0_1.setText(this.E);
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_attach_popup_titile_right;
    }
}
