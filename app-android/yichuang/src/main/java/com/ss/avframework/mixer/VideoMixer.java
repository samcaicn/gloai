package com.ss.avframework.mixer;

import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.buffer.c;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.utils.JNINamespace;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VideoMixer extends NativeMixer implements c.a {
    public static int a = 0;
    public static int b = 1;
    public static int c = 2;

    /* renamed from: d, reason: collision with root package name */
    public static int f876d = 3;

    /* renamed from: e, reason: collision with root package name */
    private final long f877e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f878f = true;

    private native void nativeAddVideoSink(VideoSink videoSink);

    private native void nativeCreate();

    private native void nativeReleaseTexture();

    private native void nativeRemoveVideoSink(VideoSink videoSink);

    private native void nativeReportLayersInfo();

    private native void nativeSetIsGameMixer(boolean z);

    private native void nativeSetLayerName(int i, String str);

    private native void nativeSetWPublishMode(boolean z);

    private native VideoMixerTexture nativeUploadI420ImageToTexture(long j, int i, int i2, ByteBuffer byteBuffer, int i3, ByteBuffer byteBuffer2, int i4, ByteBuffer byteBuffer3, int i5);

    private native void nativeVideoMixerRelease(long j);

    public native int nativeMixFrame(boolean z, int i, VideoFrame videoFrame);

    public native int nativeMixFrameTex(boolean z, int i, int i2, int i3, int i4, int i5, int[] iArr, float[] fArr);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class VideoMixerDescription {
        public float a;
        public float b;
        public float c;

        /* renamed from: d, reason: collision with root package name */
        public float f879d;

        /* renamed from: e, reason: collision with root package name */
        public int f880e;

        /* renamed from: f, reason: collision with root package name */
        public long f881f;

        public static VideoMixerDescription a() {
            return new VideoMixerDescription();
        }

        public static VideoMixerDescription b() {
            return new VideoMixerDescription(0.0f, 0.0f, 1.0f, 1.0f, 0, 1L);
        }

        public VideoMixerDescription(float f2, float f3, float f4, float f5, int i, long j) {
            this.f881f = 1L;
            this.a = f2;
            this.b = f3;
            this.c = f4;
            this.f879d = f5;
            this.f880e = i;
            this.f881f = j;
        }

        public VideoMixerDescription() {
            this.f881f = 1L;
            this.a = 0.0f;
            this.b = 0.0f;
            this.c = 1.0f;
            this.f879d = 1.0f;
            this.f880e = 1;
        }

        public VideoMixerDescription a(int i) {
            this.f880e = i;
            return this;
        }

        public VideoMixerDescription b(int i) {
            if (i == 1) {
                this.f881f |= 1;
            } else if (i == 2) {
                this.f881f &= -2;
            }
            return this;
        }

        public VideoMixerDescription a(boolean z) {
            if (z) {
                this.f881f &= -9;
            } else {
                this.f881f |= 8;
            }
            return this;
        }

        public void a(VideoMixerDescription videoMixerDescription) {
            this.a = videoMixerDescription.a;
            this.c = videoMixerDescription.c;
            this.b = videoMixerDescription.b;
            this.f879d = videoMixerDescription.f879d;
            this.f880e = videoMixerDescription.f880e;
            this.f881f = videoMixerDescription.f881f;
        }

        public String toString() {
            return "VideoDescription(this:" + super.toString() + ",l:" + this.a + ",r:" + this.c + ",t:" + this.b + ",b:" + this.f879d + ",z:" + this.f880e + ",f:" + this.f881f + ")";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class VideoMixerTexture {
        int a;

        public int getType() {
            return this.a;
        }
    }

    public VideoMixer() {
        nativeCreate();
        this.f877e = this.h;
    }

    public VideoMixer(long j) {
        a_(j);
        this.f877e = j;
    }

    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        if (this.f878f) {
            super.a();
        } else if (this.h != 0) {
            nativeVideoMixerRelease(this.h);
        }
        this.h = 0L;
    }

    @Deprecated
    public void a(VideoSink videoSink) {
        if (videoSink != null) {
            nativeAddVideoSink(videoSink);
        }
    }

    @Deprecated
    public void b(VideoSink videoSink) {
        if (videoSink != null) {
            nativeRemoveVideoSink(videoSink);
        }
    }

    public void c(VideoSink videoSink) {
        if (videoSink != null) {
            nativeRemoveVideoSink(videoSink);
        }
    }

    public int e() {
        return super.nativeCreateTrack(VideoMixerDescription.a());
    }

    public void a(int i, VideoMixerDescription videoMixerDescription) {
        super.nativeUpdateDescription(i, videoMixerDescription);
    }

    public void a(int i, String str) {
        nativeSetLayerName(i, str);
    }

    public VideoMixerDescription b(int i) {
        return (VideoMixerDescription) ZeusTransformUtils.preCheckCast(super.nativeGetDescription(i), VideoMixerDescription.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.avframework.mixer.Mixer
    public void a(int i, boolean z) {
        VideoMixerDescription b2 = b(i);
        if (b2 != null) {
            if (z) {
                b2.f881f &= -9;
            } else {
                b2.f881f |= 8;
            }
            a(i, b2);
        }
    }

    public void f() {
        nativeReportLayersInfo();
    }
}
