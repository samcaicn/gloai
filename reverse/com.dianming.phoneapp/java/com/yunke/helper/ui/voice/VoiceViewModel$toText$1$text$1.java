package com.yunke.helper.ui.voice;
final class VoiceViewModel$toText$1$text$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.voice.VoiceViewModel$toText$1$text$1 a;

    static VoiceViewModel$toText$1$text$1()
    {
        com.yunke.helper.ui.voice.VoiceViewModel$toText$1$text$1.a = new com.yunke.helper.ui.voice.VoiceViewModel$toText$1$text$1();
        return;
    }

    VoiceViewModel$toText$1$text$1()
    {
        super(1);
        return;
    }

    public final CharSequence a(com.yunke.common.net.entity.VoiceCharacterEntity p1)
    {
        String v1_1 = p1.getText();
        if (v1_1 == null) {
            v1_1 = "";
        }
        return v1_1;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.common.net.entity.VoiceCharacterEntity) p1));
    }
}
