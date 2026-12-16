package com.ss.avframework.engine;

import com.ss.avframework.mixer.AudioMixer;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.JNINamespace;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class MediaEditorStream {
    private long a;
    private VideoMixer b;
    private AudioMixer c;

    private native long nativeGetAudioMixer(long j);

    private native long nativeGetVideoMixer(long j);

    private native boolean nativeSetAudioMixerDescription(long j, String str, AudioMixer.AudioMixerDescription audioMixerDescription);

    private native void nativeSetOriginAudioTrack(long j, String str);

    private native void nativeSetOriginVideoTrack(long j, String str);

    private native boolean nativeSetVideoMixerDescription(long j, String str, VideoMixer.VideoMixerDescription videoMixerDescription);

    public MediaEditorStream(long j) {
        this.a = j;
    }

    public synchronized void a() {
        if (this.a == 0) {
            return;
        }
        VideoMixer videoMixer = this.b;
        if (videoMixer != null) {
            videoMixer.a();
            this.b = null;
        }
        AudioMixer audioMixer = this.c;
        if (audioMixer != null) {
            audioMixer.a();
            this.c = null;
        }
        this.a = 0L;
    }

    public VideoMixer b() {
        VideoMixer videoMixer = this.b;
        if (videoMixer != null) {
            return videoMixer;
        }
        VideoMixer videoMixer2 = new VideoMixer(nativeGetVideoMixer(this.a));
        this.b = videoMixer2;
        return videoMixer2;
    }

    public AudioMixer c() {
        AudioMixer audioMixer = this.c;
        if (audioMixer != null) {
            return audioMixer;
        }
        AudioMixer audioMixer2 = new AudioMixer(nativeGetAudioMixer(this.a));
        this.c = audioMixer2;
        return audioMixer2;
    }

    public boolean a(String str, VideoMixer.VideoMixerDescription videoMixerDescription) {
        return nativeSetVideoMixerDescription(this.a, str, videoMixerDescription);
    }

    public boolean a(String str, AudioMixer.AudioMixerDescription audioMixerDescription) {
        return nativeSetAudioMixerDescription(this.a, str, audioMixerDescription);
    }

    public void a(String str) {
        nativeSetOriginVideoTrack(this.a, str);
    }

    public void b(String str) {
        nativeSetOriginAudioTrack(this.a, str);
    }
}
