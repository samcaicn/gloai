package com.yunke.home.ui.dialog;
public final class EditTwoItemDialog extends com.lxj.xpopup.core.BottomPopupView {
    public final String w;
    public final String x;
    public com.yunke.home.ui.dialog.EditTwoItemDialog$a y;
    public int z;

    public EditTwoItemDialog(android.content.Context p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.w = p3;
        super.x = p4;
        return;
    }

    public synthetic EditTwoItemDialog(android.content.Context p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic void N(com.yunke.home.ui.dialog.EditTwoItemDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.EditTwoItemDialog.P(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.dialog.EditTwoItemDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.EditTwoItemDialog.Q(p0, p1);
        return;
    }

    public static final void P(com.yunke.home.ui.dialog.EditTwoItemDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.dialog.EditTwoItemDialog$a v2_1 = p1.y;
        if (v2_1 != null) {
            v2_1.a(0);
        }
        p1.p();
        return;
    }

    public static final void Q(com.yunke.home.ui.dialog.EditTwoItemDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.dialog.EditTwoItemDialog$a v2_1 = p1.y;
        if (v2_1 != null) {
            v2_1.a(1);
        }
        p1.p();
        return;
    }

    public void D()
    {
        super.D();
        com.yunke.home.ui.dialog.r0 v0_4 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_modify));
        android.widget.TextView v1_2 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_delete));
        com.yunke.home.ui.dialog.q0 v2_3 = this.w;
        if (v2_3 != null) {
            v0_4.setText(v2_3);
        }
        com.yunke.home.ui.dialog.q0 v2_0 = this.x;
        if (v2_0 != null) {
            v1_2.setText(v2_0);
        }
        v0_4.setOnClickListener(new com.yunke.home.ui.dialog.q0(this));
        v1_2.setOnClickListener(new com.yunke.home.ui.dialog.r0(this));
        return;
    }

    public final com.yunke.home.ui.dialog.EditTwoItemDialog R(com.yunke.home.ui.dialog.EditTwoItemDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_two_item_edit;
    }

    public int getMaxWidth()
    {
        return -1;
    }

    public final void setData(int p1)
    {
        this.z = p1;
        return;
    }
}
