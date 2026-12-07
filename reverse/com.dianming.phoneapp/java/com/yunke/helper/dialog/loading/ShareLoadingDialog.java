package com.yunke.helper.dialog.loading;
public final class ShareLoadingDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int z;
    private final String y;

    static ShareLoadingDialog()
    {
        return;
    }

    public ShareLoadingDialog(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        super(p2);
        super.y = p3;
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.TextView) this.findViewById(2131365207)).setText(this.y);
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131560433;
    }
}
