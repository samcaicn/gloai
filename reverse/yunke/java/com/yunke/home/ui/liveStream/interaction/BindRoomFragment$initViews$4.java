package com.yunke.home.ui.liveStream.interaction;
final class BindRoomFragment$initViews$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.interaction.BindRoomFragment this$0;

    public BindRoomFragment$initViews$4(com.yunke.home.ui.liveStream.interaction.BindRoomFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "it");
        if (com.yunke.home.ui.liveStream.interaction.BindRoomFragment.C(this.this$0) == null) {
            com.yunke.home.ui.liveStream.interaction.BindRoomFragment v5_2 = ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).etLink.getText();
            if ((v5_2 != null) && (v5_2.length() != 0)) {
                com.yunke.home.ui.liveStream.interaction.BindRoomFragment v5_4 = this.this$0;
                y1.a$a v0_3 = new y1.a$a(v5_4.requireContext()).n(1);
                android.content.Context v2_1 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
                com.yunke.home.ui.liveStream.interaction.BindRoomFragment.G(v5_4, v0_3.d(new com.yunke.home.ui.dialog.LiveBroadcastDialog(v2_1, "未解析直播间链接，是否继续开播？", new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$initViews$4$a(this.this$0))).J());
                return;
            }
        }
        com.yunke.home.ui.liveStream.interaction.BindRoomFragment.B(this.this$0).r(com.yunke.home.ui.liveStream.interaction.BindRoomFragment.C(this.this$0));
        com.yunke.home.ui.liveStream.interaction.BindRoomFragment.D(this.this$0);
        return;
    }
}
