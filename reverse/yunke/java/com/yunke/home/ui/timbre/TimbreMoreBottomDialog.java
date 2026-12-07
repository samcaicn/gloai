package com.yunke.home.ui.timbre;
public final class TimbreMoreBottomDialog extends com.lxj.xpopup.core.BottomPopupView {
    public final com.yunke.api.home.model.SpeakInfo w;
    public final j4.l x;

    public TimbreMoreBottomDialog(android.content.Context p2, com.yunke.api.home.model.SpeakInfo p3, j4.l p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "speakInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onAction");
        super(p2);
        super.w = p3;
        super.x = p4;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.timbre.TimbreMoreBottomDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.timbre.TimbreMoreBottomDialog.Q(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.timbre.TimbreMoreBottomDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.timbre.TimbreMoreBottomDialog.P(p0, p1);
        return;
    }

    public static final void P(com.yunke.home.ui.timbre.TimbreMoreBottomDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        p0.x.invoke(com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action.MODIFY_NAME);
        return;
    }

    public static final void Q(com.yunke.home.ui.timbre.TimbreMoreBottomDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        p0.x.invoke(com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action.CLONE);
        return;
    }

    public void D()
    {
        com.yunke.home.ui.timbre.j0 v2_3;
        super.D();
        com.yunke.home.ui.timbre.k0 v0_4 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_modify_name));
        android.widget.TextView v1_2 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_clone));
        if (!kotlin.text.t.u(this.w.getState(), "unknown", 1)) {
            v2_3 = this.getContext().getString(com.yunke.home.R$string.timbre_reclone);
        } else {
            v2_3 = this.getContext().getString(com.yunke.home.R$string.timbre_clone);
        }
        v1_2.setText(v2_3);
        v0_4.setOnClickListener(new com.yunke.home.ui.timbre.j0(this));
        v1_2.setOnClickListener(new com.yunke.home.ui.timbre.k0(this));
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_timbre_more_options;
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
