package com.yunke.home.ui.script;
final class ChooseScriptForStudioFragment$provideListImplementation$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.script.ChooseScriptForStudioFragment this$0;

    public ChooseScriptForStudioFragment$provideListImplementation$2(com.yunke.home.ui.script.ChooseScriptForStudioFragment p1)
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

    public final void invoke(com.yunke.api.home.model.LiveScriptEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "entity");
        android.content.Intent v0_2 = new android.content.Intent();
        v0_2.putExtra("script_id", p5.getId());
        v0_2.putExtra("script_name", p5.getName());
        v0_2.putExtra("script_voice_id", p5.getSpeakerId());
        v0_2.putExtra("script_voice_name", p5.getSpeakerName());
        v0_2.putExtra("script_voice_version", p5.getSpeakerVersion());
        v0_2.putExtra("script_voice_resource_id", p5.getSpeakerResourceId());
        this.this$0.requireActivity().setResult(-1, v0_2);
        this.this$0.requireActivity().finish();
        return;
    }
}
