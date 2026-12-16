package com.ss.avframework.engine;

import com.ss.avframework.utils.JNINamespace;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VideoTrack extends MediaTrack {
    protected VideoProcessor c;

    public native void nativeSetVideoProcessor(VideoProcessor videoProcessor);

    public VideoTrack(long j, a aVar) {
        super(j, aVar);
    }

    @Override // com.ss.avframework.engine.MediaTrack
    public void a(VideoSink videoSink) {
        super.a(videoSink);
    }

    @Override // com.ss.avframework.engine.MediaTrack
    public void b(VideoSink videoSink) {
        super.b(videoSink);
    }

    @Override // com.ss.avframework.engine.MediaTrack
    public boolean c(VideoSink videoSink) {
        return super.c(videoSink);
    }

    public void a(VideoProcessor videoProcessor) {
        this.c = videoProcessor;
        nativeSetVideoProcessor(videoProcessor);
    }

    @Override // com.ss.avframework.engine.MediaTrack
    public synchronized void a() {
        super.a();
        VideoProcessor videoProcessor = this.c;
        if (videoProcessor != null) {
            videoProcessor.a();
        }
    }
}
