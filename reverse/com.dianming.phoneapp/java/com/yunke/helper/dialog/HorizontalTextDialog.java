package com.yunke.helper.dialog;
public final class HorizontalTextDialog extends com.lxj.xpopup.core.HorizontalAttachPopupView {
    public static final int H = 8;
    private String G;

    static HorizontalTextDialog()
    {
        return;
    }

    public HorizontalTextDialog(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        super(p2);
        super.G = p3;
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.TextView) this.findViewById(2131365517)).setText(this.G);
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131559106;
    }
}
