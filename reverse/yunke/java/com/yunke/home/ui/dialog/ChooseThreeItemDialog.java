package com.yunke.home.ui.dialog;
public final class ChooseThreeItemDialog extends com.lxj.xpopup.core.BottomPopupView {
    public com.yunke.home.ui.dialog.ChooseThreeItemDialog$a A;
    public int B;
    public final String w;
    public final String x;
    public final String y;
    public final String z;

    public ChooseThreeItemDialog(android.content.Context p2, String p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "option1");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "option2");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "option3");
        super(p2);
        super.w = p3;
        super.x = p4;
        super.y = p5;
        super.z = p6;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.dialog.ChooseThreeItemDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChooseThreeItemDialog.V(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.dialog.ChooseThreeItemDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChooseThreeItemDialog.S(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.dialog.ChooseThreeItemDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChooseThreeItemDialog.T(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.dialog.ChooseThreeItemDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChooseThreeItemDialog.W(p0, p1);
        return;
    }

    public static synthetic void R(com.yunke.home.ui.dialog.ChooseThreeItemDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChooseThreeItemDialog.U(p0, p1);
        return;
    }

    public static final void S(com.yunke.home.ui.dialog.ChooseThreeItemDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.dialog.ChooseThreeItemDialog$a v2_1 = p1.A;
        if (v2_1 != null) {
            v2_1.a(0);
        }
        p1.p();
        return;
    }

    public static final void T(com.yunke.home.ui.dialog.ChooseThreeItemDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.dialog.ChooseThreeItemDialog$a v2_1 = p1.A;
        if (v2_1 != null) {
            v2_1.a(1);
        }
        p1.p();
        return;
    }

    public static final void U(com.yunke.home.ui.dialog.ChooseThreeItemDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.dialog.ChooseThreeItemDialog$a v2_1 = p1.A;
        if (v2_1 != null) {
            v2_1.a(2);
        }
        p1.p();
        return;
    }

    public static final void V(com.yunke.home.ui.dialog.ChooseThreeItemDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.dialog.ChooseThreeItemDialog$a v2_1 = p1.A;
        if (v2_1 != null) {
            v2_1.a(p1.B);
        }
        p1.p();
        return;
    }

    public static final void W(com.yunke.home.ui.dialog.ChooseThreeItemDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public void D()
    {
        super.D();
        com.yunke.home.ui.dialog.w v1_6 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.ctv_by_front));
        android.widget.TextView v2_1 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.ctv_by_background));
        android.widget.TextView v3_2 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.ctv_by_import));
        ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_title)).setText(this.w);
        v1_6.setText(this.x);
        v2_1.setText(this.y);
        v3_2.setText(this.z);
        v1_6.setOnClickListener(new com.yunke.home.ui.dialog.s(this));
        v2_1.setOnClickListener(new com.yunke.home.ui.dialog.t(this));
        v3_2.setOnClickListener(new com.yunke.home.ui.dialog.u(this));
        ((android.widget.Button) this.findViewById(com.yunke.home.R$id.btn_commit)).setOnClickListener(new com.yunke.home.ui.dialog.v(this));
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.dialog.w(this));
        return;
    }

    public final com.yunke.home.ui.dialog.ChooseThreeItemDialog X(com.yunke.home.ui.dialog.ChooseThreeItemDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.A = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_three_item_setting;
    }

    public int getMaxWidth()
    {
        return -1;
    }

    public final void setData(int p1)
    {
        this.B = p1;
        return;
    }
}
