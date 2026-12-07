package com.yunke.home.ui.dialog;
final class ChooseRoomPlatformDialog$livePlatformAdapter$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.dialog.ChooseRoomPlatformDialog this$0;

    public ChooseRoomPlatformDialog$livePlatformAdapter$2(com.yunke.home.ui.dialog.ChooseRoomPlatformDialog p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.ui.main.quick.LivePlatformVO) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.ui.main.quick.LivePlatformVO p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        com.yunke.home.ui.dialog.ChooseRoomPlatformDialog$a v0_2 = com.yunke.home.ui.dialog.ChooseRoomPlatformDialog.O(this.this$0);
        if (v0_2 != null) {
            v0_2.a(p2.getLivePlatform());
        }
        this.this$0.p();
        return;
    }
}
