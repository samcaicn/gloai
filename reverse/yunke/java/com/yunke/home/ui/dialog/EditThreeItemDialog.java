package com.yunke.home.ui.dialog;
public final class EditThreeItemDialog extends com.lxj.xpopup.core.BottomPopupView {
    public final String w;
    public final String x;
    public final String y;

    public static synthetic void N(com.yunke.home.ui.dialog.EditThreeItemDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.EditThreeItemDialog.Q(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.dialog.EditThreeItemDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.EditThreeItemDialog.R(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.dialog.EditThreeItemDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.EditThreeItemDialog.S(p0, p1);
        return;
    }

    public static final void Q(com.yunke.home.ui.dialog.EditThreeItemDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.getClass();
        p0.p();
        return;
    }

    public static final void R(com.yunke.home.ui.dialog.EditThreeItemDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.getClass();
        p0.p();
        return;
    }

    public static final void S(com.yunke.home.ui.dialog.EditThreeItemDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.getClass();
        p0.p();
        return;
    }

    public void D()
    {
        super.D();
        com.yunke.home.ui.dialog.p0 v0_6 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_modify));
        android.widget.TextView v1_2 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_import_txt));
        android.widget.TextView v2_1 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_delete));
        com.yunke.home.ui.dialog.n0 v3_0 = this.w;
        if (v3_0 != null) {
            v0_6.setText(v3_0);
        }
        com.yunke.home.ui.dialog.n0 v3_1 = this.x;
        if (v3_1 != null) {
            v1_2.setText(v3_1);
        }
        com.yunke.home.ui.dialog.n0 v3_2 = this.y;
        if (v3_2 != null) {
            v2_1.setText(v3_2);
        }
        v0_6.setOnClickListener(new com.yunke.home.ui.dialog.n0(this));
        v1_2.setOnClickListener(new com.yunke.home.ui.dialog.o0(this));
        v2_1.setOnClickListener(new com.yunke.home.ui.dialog.p0(this));
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_three_item_edit;
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
