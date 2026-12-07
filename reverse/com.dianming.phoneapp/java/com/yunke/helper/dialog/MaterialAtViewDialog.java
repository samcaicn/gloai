package com.yunke.helper.dialog;
public final class MaterialAtViewDialog extends com.lxj.xpopup.core.AttachPopupView {
    public static final int F = 8;
    private String E;

    static MaterialAtViewDialog()
    {
        return;
    }

    public MaterialAtViewDialog(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        super(p2);
        super.E = p3;
        return;
    }

    public synthetic MaterialAtViewDialog(android.content.Context p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        this(p1, p2);
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.TextView) this.findViewById(2131365517)).setText(this.E);
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131559645;
    }

    public final String getMessage()
    {
        return this.E;
    }

    public final void setMessage(String p1)
    {
        this.E = p1;
        return;
    }
}
