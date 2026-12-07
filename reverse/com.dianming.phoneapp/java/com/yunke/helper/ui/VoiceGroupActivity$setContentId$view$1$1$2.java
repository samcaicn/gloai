package com.yunke.helper.ui;
final class VoiceGroupActivity$setContentId$view$1$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.VoiceGroupActivity a;

    VoiceGroupActivity$setContentId$view$1$1$2(com.yunke.helper.ui.VoiceGroupActivity p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        com.yunke.helper.ui.VoiceGroupActivity.J(this.a).launch(new android.content.Intent(this.a, com.yunke.helper.ui.voice.record.VoiceRecordActivity));
        return;
    }
}
