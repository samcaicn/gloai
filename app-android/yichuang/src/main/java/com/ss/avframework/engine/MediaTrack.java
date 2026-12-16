package com.ss.avframework.engine;

import com.ss.avframework.statics.StaticsReport;
import com.ss.avframework.utils.JNINamespace;
import com.ss.avframework.utils.JniCommon;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class MediaTrack {
    protected ArrayList<VideoSink> a = new ArrayList<>();
    protected ArrayList<AudioSink> b = new ArrayList<>();
    private long c;

    /* renamed from: d, reason: collision with root package name */
    private a f514d;

    private native boolean nativeEnable(long j);

    private native String nativeId(long j);

    private native String nativeKind(long j);

    private native void nativeSetEnable(long j, boolean z);

    public native void nativeAddAudioSink(long j, AudioSink audioSink);

    public native void nativeAddVideoSink(long j, VideoSink videoSink);

    public native boolean nativeGetStaticsReport(long j, StaticsReport staticsReport);

    public native void nativeRemoveAudioSink(long j, AudioSink audioSink);

    public native void nativeRemoveVideoSink(long j, VideoSink videoSink);

    public MediaTrack(long j, a aVar) {
        this.c = j;
        this.f514d = aVar;
    }

    public String b() {
        return nativeId(this.c);
    }

    public synchronized void a() {
        if (this.c != 0) {
            Iterator<VideoSink> it = this.a.iterator();
            while (it.hasNext()) {
                VideoSink videoSink = (VideoSink) ZeusTransformUtils.preCheckCast(it.next(), VideoSink.class, "com.byted.broadcast.lite");
                nativeRemoveVideoSink(this.c, videoSink);
                videoSink.a();
                it.remove();
            }
            Iterator<AudioSink> it2 = this.b.iterator();
            while (it2.hasNext()) {
                AudioSink audioSink = (AudioSink) ZeusTransformUtils.preCheckCast(it2.next(), AudioSink.class, "com.byted.broadcast.lite");
                nativeRemoveAudioSink(this.c, audioSink);
                audioSink.a();
                it2.remove();
            }
            JniCommon.nativeReleaseRef(this.c);
            this.c = 0L;
        }
    }

    public boolean a(StaticsReport staticsReport) {
        return nativeGetStaticsReport(this.c, staticsReport);
    }

    public void a(VideoSink videoSink) {
        if (this.a.indexOf(videoSink) < 0) {
            this.a.add(videoSink);
            nativeAddVideoSink(this.c, videoSink);
        }
    }

    public void b(VideoSink videoSink) {
        if (this.a.remove(videoSink)) {
            nativeRemoveVideoSink(this.c, videoSink);
        }
    }

    public boolean c(VideoSink videoSink) {
        return this.a.contains(videoSink);
    }

    public void a(AudioSink audioSink) {
        if (this.b.indexOf(audioSink) < 0) {
            this.b.add(audioSink);
            nativeAddAudioSink(this.c, audioSink);
        }
    }

    public void b(AudioSink audioSink) {
        if (this.b.remove(audioSink)) {
            nativeRemoveAudioSink(this.c, audioSink);
        }
    }
}
