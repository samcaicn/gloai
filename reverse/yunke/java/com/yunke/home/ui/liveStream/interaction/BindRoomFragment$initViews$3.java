package com.yunke.home.ui.liveStream.interaction;
final class BindRoomFragment$initViews$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.interaction.BindRoomFragment this$0;

    public BindRoomFragment$initViews$3(com.yunke.home.ui.liveStream.interaction.BindRoomFragment p1)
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

    public final void invoke(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        String v2_11 = ((com.yunke.home.databinding.FragmentBindRoomBinding) this.this$0.getVb()).etLink.getText();
        if ((v2_11 != null) && (v2_11.length() != 0)) {
            com.yunke.home.ui.liveStream.interaction.BindRoomFragment v1_1 = this.this$0;
            com.yunke.home.ui.liveStream.interaction.BindRoomFragment.E(v1_1, String.valueOf(((com.yunke.home.databinding.FragmentBindRoomBinding) v1_1.getVb()).etLink.getText()));
        }
        return;
    }
}
