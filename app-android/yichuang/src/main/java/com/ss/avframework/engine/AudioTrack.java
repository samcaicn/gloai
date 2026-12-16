package com.ss.avframework.engine;

import com.ss.avframework.utils.JNINamespace;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AudioTrack extends MediaTrack {
    private AudioProcessor c;

    private native void nativeSetAudioProcessor(AudioProcessor audioProcessor);

    public AudioTrack(long j, a aVar) {
        super(j, aVar);
    }

    @Override // com.ss.avframework.engine.MediaTrack
    public void a(AudioSink audioSink) {
        super.a(audioSink);
    }

    @Override // com.ss.avframework.engine.MediaTrack
    public void b(AudioSink audioSink) {
        super.b(audioSink);
    }

    public void a(AudioProcessor audioProcessor) {
        this.c = audioProcessor;
        nativeSetAudioProcessor(audioProcessor);
    }

    @Override // com.ss.avframework.engine.MediaTrack
    public synchronized void a() {
        super.a();
        AudioProcessor audioProcessor = this.c;
        if (audioProcessor != null) {
            audioProcessor.a();
            this.c = null;
        }
    }
}
