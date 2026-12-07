package com.yunke.home.ui.script.create;
final class CreateRoomScriptFragment$observe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.script.create.CreateRoomScriptFragment this$0;

    public CreateRoomScriptFragment$observe$2(com.yunke.home.ui.script.create.CreateRoomScriptFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.api.home.model.LiveScriptEntity) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.api.home.model.LiveScriptEntity p4)
    {
        if (p4 != null) {
            ((com.yunke.home.databinding.FragmentCreateRoomScriptBinding) this.this$0.getVb()).etTitle.setText(p4.getName());
            int v0_3 = ((com.yunke.home.databinding.FragmentCreateRoomScriptBinding) this.this$0.getVb()).tvSpeakerValue;
            int v1_0 = p4.getSpeakerName();
            if (kotlin.text.StringsKt__StringsKt.W(v1_0)) {
                v1_0 = p4.getSpeakerId();
            }
            v0_3.setText(v1_0);
            ((com.yunke.home.databinding.FragmentCreateRoomScriptBinding) this.this$0.getVb()).tvSpeakerValue.setTextColor(this.this$0.getResources().getColor(com.yunke.home.R$color.color_1a1a1a, 0));
            return;
        } else {
            return;
        }
    }
}
