package com.ss.avframework.livestreamv2;

import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.mixer.AudioMixer;
import java.nio.ByteBuffer;

/* compiled from: IInputAudioStream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface c {
    int a();

    int a(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j);

    void a(AudioMixer.AudioMixerDescription audioMixerDescription);

    int b();

    String c();

    AudioMixer.AudioMixerDescription d();

    void e();

    AudioTrack f();
}
