package com.yunke.home.ui.dialog;
public final class RoomMoreMenuPopup extends com.lxj.xpopup.core.AttachPopupView {
    public final boolean E;
    public final j4.a F;
    public final j4.a G;
    public final j4.a H;

    public RoomMoreMenuPopup(android.content.Context p2, boolean p3, j4.a p4, j4.a p5, j4.a p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onRenameClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onStopLiveClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "onDeleteClick");
        super(p2);
        super.E = p3;
        super.F = p4;
        super.G = p5;
        super.H = p6;
        return;
    }

    public static synthetic void R(com.yunke.home.ui.dialog.RoomMoreMenuPopup p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.RoomMoreMenuPopup.U(p0, p1);
        return;
    }

    public static synthetic void S(com.yunke.home.ui.dialog.RoomMoreMenuPopup p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.RoomMoreMenuPopup.V(p0, p1);
        return;
    }

    public static synthetic void T(com.yunke.home.ui.dialog.RoomMoreMenuPopup p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.RoomMoreMenuPopup.W(p0, p1);
        return;
    }

    public static final void U(com.yunke.home.ui.dialog.RoomMoreMenuPopup p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        p0.F.invoke();
        return;
    }

    public static final void V(com.yunke.home.ui.dialog.RoomMoreMenuPopup p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        p0.G.invoke();
        return;
    }

    public static final void W(com.yunke.home.ui.dialog.RoomMoreMenuPopup p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        p0.H.invoke();
        return;
    }

    public void D()
    {
        super.D();
        com.yunke.home.ui.dialog.d1 v0_6 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tvRename));
        android.widget.TextView v1_2 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tvStopLive));
        android.widget.TextView v2_1 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tvDelete));
        if (!this.E) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            x.c.e(v1_2);
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            x.c.r(v1_2);
        }
        v0_6.setOnClickListener(new com.yunke.home.ui.dialog.b1(this));
        v1_2.setOnClickListener(new com.yunke.home.ui.dialog.c1(this));
        v2_1.setOnClickListener(new com.yunke.home.ui.dialog.d1(this));
        return;
    }

    public int getAnimationDuration()
    {
        return 150;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_room_more_menu;
    }
}
