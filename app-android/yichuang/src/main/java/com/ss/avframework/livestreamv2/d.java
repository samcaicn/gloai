package com.ss.avframework.livestreamv2;

import com.ss.avframework.mixer.VideoMixer;
import java.nio.ByteBuffer;

/* compiled from: IInputVideoStream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface d {
    int a();

    int a(ByteBuffer byteBuffer, int i, int i2, int i3, long j);

    void a(VideoMixer.VideoMixerDescription videoMixerDescription);

    int c();

    String e();

    VideoMixer.VideoMixerDescription f();

    void g();
}
