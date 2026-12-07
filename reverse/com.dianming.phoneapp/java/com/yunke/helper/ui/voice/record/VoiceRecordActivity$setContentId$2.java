package com.yunke.helper.ui.voice.record;
final class VoiceRecordActivity$setContentId$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.voice.record.VoiceRecordActivity a;

    VoiceRecordActivity$setContentId$2(com.yunke.helper.ui.voice.record.VoiceRecordActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).floatValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(float p4)
    {
        com.yunke.helper.ui.voice.record.VoiceRecordActivity.K(this.a).setValue(Float.valueOf(kotlin.ranges.RangesKt.coerceIn((p4 * 1077936128), 0, 1065353216)));
        return;
    }
}
