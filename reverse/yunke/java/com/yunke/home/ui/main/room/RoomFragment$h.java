package com.yunke.home.ui.main.room;
public final class RoomFragment$h implements com.yunke.home.ui.dialog.ChangeNameDialog$a {
    public final synthetic com.yunke.home.ui.main.room.RoomFragment a;
    public final synthetic com.yunke.home.model.request.RoomInfo b;
    public final synthetic int c;

    public RoomFragment$h(com.yunke.home.ui.main.room.RoomFragment p1, com.yunke.home.model.request.RoomInfo p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        com.yunke.home.ui.main.room.RoomFragment.h0(this.a, this.b, p3, this.c);
        return;
    }
}
