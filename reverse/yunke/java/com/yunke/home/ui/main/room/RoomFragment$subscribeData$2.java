package com.yunke.home.ui.main.room;
final class RoomFragment$subscribeData$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.room.RoomFragment this$0;

    public RoomFragment$subscribeData$2(com.yunke.home.ui.main.room.RoomFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p4)
    {
        if (!(p4 instanceof p.a)) {
            if ((p4 instanceof p.c)) {
                com.yunke.home.ui.main.room.RoomFragment.g0(this.this$0, 0);
                com.android.lib.base.widget.CircleImageView v3_3 = ((com.yunke.home.databinding.FragmentMainRoomBinding) this.this$0.getVb()).layoutLivingTask;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "layoutLivingTask");
                x.c.e(v3_3);
            }
            return;
        } else {
            com.yunke.home.ui.main.room.RoomFragment.g0(this.this$0, 1);
            int v0_5 = ((com.yunke.home.databinding.FragmentMainRoomBinding) this.this$0.getVb()).layoutLivingTask;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "layoutLivingTask");
            x.c.r(v0_5);
            com.bumptech.glide.RequestBuilder v4_3 = ((com.yunke.home.model.vo.LivingVO) ((p.a) p4).c());
            ((com.yunke.home.databinding.FragmentMainRoomBinding) this.this$0.getVb()).tvLiveTime.setText(v4_3.getLiveTime());
            int v0_13 = ((com.yunke.home.databinding.FragmentMainRoomBinding) this.this$0.getVb()).tvLiveTitle;
            String v1_3 = v4_3.getLiveInfo().getRoomName();
            if (v1_3 == null) {
                v1_3 = "暂无标题";
            }
            v0_13.setText(v1_3);
            ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(this.this$0).load(v4_3.getLiveInfo().getRoomThumbnail()).error(com.yunke.home.R$drawable.icon_live_spzb)).into(((com.yunke.home.databinding.FragmentMainRoomBinding) this.this$0.getVb()).ivCover);
            return;
        }
    }
}
