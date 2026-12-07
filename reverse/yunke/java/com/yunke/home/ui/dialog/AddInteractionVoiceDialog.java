package com.yunke.home.ui.dialog;
public final class AddInteractionVoiceDialog extends com.lxj.xpopup.core.BottomPopupView {
    public com.yunke.home.ui.dialog.AddInteractionVoiceDialog$a w;

    public AddInteractionVoiceDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    public static synthetic void N(com.yunke.home.ui.dialog.AddInteractionVoiceDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.AddInteractionVoiceDialog.S(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.dialog.AddInteractionVoiceDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.AddInteractionVoiceDialog.R(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.dialog.AddInteractionVoiceDialog$a P(com.yunke.home.ui.dialog.AddInteractionVoiceDialog p0)
    {
        return p0.w;
    }

    public static final void R(com.yunke.home.ui.dialog.AddInteractionVoiceDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void S(com.yunke.home.ui.dialog.AddInteractionVoiceDialog p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        j1.f.a(p2.getContext()).e(k1.d.b()).h(1).c(0).a(0).f(600).e(104857600).g(l2.a.g()).forResult(new com.yunke.home.ui.dialog.AddInteractionVoiceDialog$b(p2));
        return;
    }

    public void D()
    {
        super.D();
        this.Q();
        return;
    }

    public final void Q()
    {
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.dialog.c(this));
        ((androidx.appcompat.widget.LinearLayoutCompat) this.findViewById(com.yunke.home.R$id.ll_add_interaction_select)).setOnClickListener(new com.yunke.home.ui.dialog.d(this));
        ((com.yunke.home.view.RecordLayout) this.findViewById(com.yunke.home.R$id.ll_add_interaction_record)).c(600, new com.yunke.home.ui.dialog.AddInteractionVoiceDialog$initViews$3(this));
        return;
    }

    public final com.yunke.home.ui.dialog.AddInteractionVoiceDialog T(com.yunke.home.ui.dialog.AddInteractionVoiceDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_add_interaction_record;
    }

    public int getMaxHeight()
    {
        return ((int) (((float) com.lxj.xpopup.util.e.q(this.getContext())) * 1056964608));
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
