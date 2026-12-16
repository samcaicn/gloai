package com.ss.avframework.livestreamv2.g;

import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.capture.a.d;
import com.ss.avframework.engine.VideoSink;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RecordVideoSink.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class b extends d {
    private int b;
    private int c;

    /* renamed from: d, reason: collision with root package name */
    private int f774d;
    private VideoSink a = new VideoSink() { // from class: com.ss.avframework.livestreamv2.g.b.1
    };

    /* renamed from: e, reason: collision with root package name */
    private int f775e = 0;

    @Override // com.ss.avframework.capture.a.d
    public void a(int i, int i2, int i3) {
        this.c = i;
        this.f774d = i2;
        this.b = i3;
        nativeAdaptedOutputFormat(i, i2, i3, false);
        this.f775e = 1;
    }

    @Override // com.ss.avframework.capture.a.d
    public void c() {
        this.f775e = 2;
    }

    @Override // com.ss.avframework.capture.a.d
    public int a(VideoFrame.Buffer buffer, int i, int i2, int i3, long j) {
        VideoFrame.Buffer buffer2 = (VideoFrame.Buffer) ZeusTransformUtils.wrapperContextForParams(buffer, VideoFrame.Buffer.class, "com.byted.broadcast.lite");
        if (this.f775e == 1) {
            return super.a(buffer2, i, i2, i3, j);
        }
        return -1;
    }

    @Override // com.ss.avframework.engine.a
    public int i() {
        return this.f775e;
    }

    public VideoSink b() {
        return this.a;
    }

    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        c();
        super.a();
        VideoSink videoSink = this.a;
        if (videoSink != null) {
            videoSink.a();
            this.a = null;
        }
    }
}
