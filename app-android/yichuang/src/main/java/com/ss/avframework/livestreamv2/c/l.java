package com.ss.avframework.livestreamv2.c;

import com.ss.avframework.capture.audio.d;
import com.ss.avframework.engine.AudioDeviceModule;
import java.nio.ByteBuffer;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ScreenAudioPlaybackObserver.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class l implements d.a {
    private final com.ss.avframework.livestreamv2.c a;
    private final d.a b;
    private final AudioDeviceModule c;

    @Override // com.ss.avframework.capture.audio.d.a
    public void a(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        this.a.a(byteBuffer, i2, i3, 16, i * i3, j);
        AudioDeviceModule audioDeviceModule = this.c;
        if (audioDeviceModule != null) {
            audioDeviceModule.a(byteBuffer, i, i2, i3, j);
        }
        d.a aVar = this.b;
        if (aVar != null) {
            aVar.a(byteBuffer, i, i2, i3, j);
        }
    }

    @Override // com.ss.avframework.capture.audio.d.a
    public void a(int i, Exception exc) {
        d.a aVar = this.b;
        if (aVar != null) {
            aVar.a(i, exc);
        }
    }

    public void a() {
        this.c.j(false);
        this.a.b();
        this.a.e();
    }
}
