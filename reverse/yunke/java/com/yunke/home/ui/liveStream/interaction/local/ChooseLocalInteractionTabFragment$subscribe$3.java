package com.yunke.home.ui.liveStream.interaction.local;
final class ChooseLocalInteractionTabFragment$subscribe$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment this$0;

    public ChooseLocalInteractionTabFragment$subscribe$3(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Boolean) p1));
        return kotlin.l.a;
    }

    public final void invoke(Boolean p3)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(Boolean.valueOf(((com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding) this.this$0.getVb()).cbAll.isChecked()), p3)) {
            com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment.I(this.this$0, 1);
            android.widget.CheckBox v2_4 = ((com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding) this.this$0.getVb()).cbAll;
            kotlin.jvm.internal.Intrinsics.checkNotNull(p3);
            v2_4.setChecked(p3.booleanValue());
        }
        return;
    }
}
