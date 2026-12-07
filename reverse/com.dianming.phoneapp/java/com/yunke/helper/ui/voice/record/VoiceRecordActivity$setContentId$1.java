package com.yunke.helper.ui.voice.record;
public final class VoiceRecordActivity$setContentId$1 implements com.yunke.helper.utils.AudioRecorderHelper$OnRecordingListener {
    final synthetic com.yunke.helper.ui.voice.record.VoiceRecordActivity a;

    VoiceRecordActivity$setContentId$1(com.yunke.helper.ui.voice.record.VoiceRecordActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(boolean p3)
    {
        androidx.compose.runtime.MutableState v3_4 = com.yunke.helper.ui.voice.record.VoiceRecordActivity.P(this.a);
        if (v3_4 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v3_4, 0, 1, 0);
        }
        com.yunke.helper.ui.voice.record.VoiceRecordActivity.S(this.a, 0);
        com.yunke.helper.ui.voice.record.VoiceRecordActivity.Q(this.a).setValue(Boolean.FALSE);
        com.yunke.helper.ui.voice.record.VoiceRecordActivity.K(this.a).setValue(Float.valueOf(0));
        com.yunke.helper.ui.voice.record.VoiceRecordActivity.O(this.a).setValue(com.yunke.helper.ui.voice.record.RecordState.c);
        return;
    }
}
