package com.yunke.helper.dialog;
public final class BubbleAttachDialog extends com.lxj.xpopup.core.AttachPopupView {
    public static final int G = 8;
    private String E;
    private boolean F;

    static BubbleAttachDialog()
    {
        return;
    }

    public BubbleAttachDialog(android.content.Context p2, String p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        super(p2);
        super.E = p3;
        super.F = p4;
        return;
    }

    public synthetic BubbleAttachDialog(android.content.Context p1, String p2, boolean p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = "";
        }
        if ((p4 & 4) != 0) {
            p3 = 1;
        }
        this(p1, p2, p3);
        return;
    }

    protected void J()
    {
        String v1_4;
        super.J();
        android.view.View vtmp1 = this.findViewById(2131363392);
        if (!this.F) {
            v1_4 = 2131232334;
        } else {
            v1_4 = 2131232333;
        }
        String v1_2;
        ((android.widget.ImageView) vtmp1).setImageResource(v1_4);
        if (!android.text.TextUtils.isEmpty(this.E)) {
            v1_2 = "";
        } else {
            v1_2 = "例如:好友备注是“马总”,则发送的效果:“马总，…”，未备注的好友不添加该前缀。 如选择“特殊格式”，只有备注“xxx@xxx”格式的好友才会发送前缀，如“马云@马总”发送的效果:“马总，…”";
        }
        ((android.widget.TextView) this.findViewById(2131364914)).setText(v1_2);
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131559092;
    }
}
