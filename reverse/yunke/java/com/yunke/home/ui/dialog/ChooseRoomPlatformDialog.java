package com.yunke.home.ui.dialog;
public final class ChooseRoomPlatformDialog extends com.lxj.xpopup.core.BottomPopupView {
    public com.yunke.home.ui.dialog.ChooseRoomPlatformDialog$a w;
    public androidx.recyclerview.widget.RecyclerView x;
    public com.yunke.home.ui.main.quick.LivePlatformAdapter y;

    public ChooseRoomPlatformDialog(android.content.Context p2, j4.p p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onChangePackage");
        super(p2);
        super.y = new com.yunke.home.ui.main.quick.LivePlatformAdapter(new com.yunke.home.ui.dialog.ChooseRoomPlatformDialog$livePlatformAdapter$1(p3, super), new com.yunke.home.ui.dialog.ChooseRoomPlatformDialog$livePlatformAdapter$2(super));
        return;
    }

    public static synthetic void N(com.yunke.home.ui.dialog.ChooseRoomPlatformDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChooseRoomPlatformDialog.Q(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.dialog.ChooseRoomPlatformDialog$a O(com.yunke.home.ui.dialog.ChooseRoomPlatformDialog p0)
    {
        return p0.w;
    }

    private final void P()
    {
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.dialog.n(this));
        int v0_9 = this.findViewById(com.yunke.home.R$id.rv);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "findViewById(...)");
        int v0_1 = ((androidx.recyclerview.widget.RecyclerView) v0_9);
        this.x = v0_1;
        androidx.recyclerview.widget.RecyclerView v2 = 0;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mRv");
            v0_1 = 0;
        }
        v0_1.setAdapter(this.y);
        int v0_3 = this.x;
        if (v0_3 != 0) {
            v2 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mRv");
        }
        int v3_1 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getContext(...)");
        v2.addItemDecoration(new com.luck.picture.lib.decoration.GridSpacingItemDecoration(2, com.android.lib.base.utils.j.b(v3_1, 15), 0));
        android.view.View v6_1 = this.findViewById(com.yunke.home.R$id.cl_bottom);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "findViewById(...)");
        x.c.e(v6_1);
        return;
    }

    public static final void Q(com.yunke.home.ui.dialog.ChooseRoomPlatformDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public void D()
    {
        super.D();
        this.P();
        return;
    }

    public final com.yunke.home.ui.dialog.ChooseRoomPlatformDialog R(com.yunke.home.ui.dialog.ChooseRoomPlatformDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_choose_room_platform;
    }

    public int getMaxWidth()
    {
        return -1;
    }

    public final void setData(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        this.y.b(p2);
        return;
    }
}
