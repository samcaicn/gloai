package com.yunke.home.ui.main.room;
final class RoomFragment$subscribeData$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.room.RoomFragment this$0;

    public RoomFragment$subscribeData$1(com.yunke.home.ui.main.room.RoomFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p6)
    {
        int v1 = 0;
        if ((p6 instanceof p.d)) {
            int v0_8;
            if (!(p6 instanceof p.a)) {
                v0_8 = 0;
            } else {
                v0_8 = ((p.a) p6);
            }
            int v0_1;
            if (v0_8 == 0) {
                v0_1 = 0;
            } else {
                v0_1 = ((java.util.List) v0_8.c());
            }
            if ((v0_1 != 0) && ((v0_1.size() >= com.yunke.home.ui.main.room.RoomFragment.P(this.this$0)) && ((v0_1.size() % com.yunke.home.ui.main.room.RoomFragment.P(this.this$0)) == 0))) {
                v1 = 1;
            }
        }
        com.yunke.home.ui.main.room.RoomFragment v5_1 = this.this$0;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p6);
        com.android.lib.base.ui.c.b(v5_1, p6, new com.yunke.home.ui.main.room.RoomFragment$subscribeData$1$1(v1), 0);
        return;
    }
}
