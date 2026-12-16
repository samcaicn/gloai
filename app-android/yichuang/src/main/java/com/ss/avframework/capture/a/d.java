package com.ss.avframework.capture.a;

import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.engine.VideoSource;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VideoCapturer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class d extends VideoSource {

    /* compiled from: VideoCapturer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void V_();

        void a(int i, Exception exc);

        void d();
    }

    public abstract void a(int i, int i2, int i3);

    public abstract void c();

    public float e() {
        return 0.0f;
    }

    public int a(VideoFrame.Buffer buffer, int i, int i2, int i3, long j) {
        return nativeOnFrame((VideoFrame.Buffer) ZeusTransformUtils.wrapperContextForParams(buffer, VideoFrame.Buffer.class, "com.byted.broadcast.lite"), i, i2, i3, j);
    }
}
