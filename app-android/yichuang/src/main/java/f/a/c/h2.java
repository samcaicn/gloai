package f.a.c;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Build;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class h2 {
    public boolean a;
    public boolean q;
    public MediaCodec b = null;

    /* renamed from: c, reason: collision with root package name */
    public MediaCodec f456c = null;

    /* renamed from: d, reason: collision with root package name */
    public MediaMuxer f457d = null;

    /* renamed from: e, reason: collision with root package name */
    public int f458e = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f459f = -1;
    public MediaFormat g = null;
    public MediaFormat h = null;
    public int i = 0;
    public int j = -1;
    public int k = -1;
    public int l = -1;
    public String m = null;
    public boolean n = false;
    public boolean o = false;
    public Object p = new Object();
    public boolean r = false;
    public boolean s = false;
    public boolean t = false;
    public boolean u = false;
    public boolean v = false;
    public boolean w = false;
    public int x = 44100;
    public int y = 2;
    public int z = 4096;

    public h2() {
        this.a = false;
        this.q = false;
        this.a = false;
        this.q = false;
    }

    public final Surface a() {
        MediaCodec mediaCodec = this.b;
        if (mediaCodec == null || !this.q) {
            return null;
        }
        return mediaCodec.createInputSurface();
    }

    public final void b(int i, int i2, int i3, String str) {
        this.j = i;
        this.k = i2;
        this.l = (i3 <= 3145728 || i * i2 > 307200) ? i3 : 3145728;
        s.f("configure width: " + i + "height:" + i2 + "frameRate30bitRate:" + i3);
        this.m = str;
        if (this.a) {
            s.k(" configure error!");
            return;
        }
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat("video/avc", this.j, this.k);
        createVideoFormat.setInteger("color-format", 2130708361);
        createVideoFormat.setInteger("bitrate", this.l);
        createVideoFormat.setInteger("frame-rate", 30);
        createVideoFormat.setInteger("i-frame-interval", 1);
        if (Build.VERSION.SDK_INT >= 21) {
            createVideoFormat.setInteger("bitrate-mode", 2);
        }
        try {
            MediaCodec createEncoderByType = MediaCodec.createEncoderByType("video/avc");
            this.b = createEncoderByType;
            createEncoderByType.configure(createVideoFormat, (Surface) null, (MediaCrypto) null, 1);
            this.q = true;
            this.t = true;
        } catch (Exception unused) {
            this.b = null;
            s.d(" en configure error....width:" + i + " height:" + i2 + " fps:30 br:" + i3);
            throw new Exception("Video Configure error. configure size : " + i + " x " + i2);
        }
    }

    public final boolean c(int i) {
        this.y = 2;
        this.x = i;
        this.z = 2 * 2048;
        MediaFormat createAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", i, 2);
        createAudioFormat.setInteger("bitrate", 128000);
        createAudioFormat.setInteger("aac-profile", 2);
        try {
            MediaCodec createEncoderByType = MediaCodec.createEncoderByType("audio/mp4a-latm");
            this.f456c = createEncoderByType;
            createEncoderByType.configure(createAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            this.q = true;
            this.s = true;
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public final synchronized boolean d(byte[] bArr) {
        String str;
        boolean z = false;
        if (this.w) {
            return false;
        }
        if (!this.a) {
            return false;
        }
        MediaCodec mediaCodec = this.f456c;
        if (mediaCodec != null && !this.r) {
            if (bArr != null && bArr.length == this.z) {
                ByteBuffer[] inputBuffers = mediaCodec.getInputBuffers();
                int dequeueInputBuffer = this.f456c.dequeueInputBuffer(100L);
                if (dequeueInputBuffer >= 0) {
                    inputBuffers[dequeueInputBuffer].clear();
                    inputBuffers[dequeueInputBuffer].put(bArr);
                    this.i = this.i + 1;
                    this.f456c.queueInputBuffer(dequeueInputBuffer, 0, bArr.length, (long) (((r0 << 10) * 1000000.0d) / this.x), 0);
                    z = true;
                } else {
                    str = "audio data in buffers is fulling feed error!!!";
                    s.k(str);
                }
            } else if (bArr == null) {
                int dequeueInputBuffer2 = mediaCodec.dequeueInputBuffer(100L);
                if (dequeueInputBuffer2 >= 0) {
                    this.f456c.queueInputBuffer(dequeueInputBuffer2, 0, 0, -1L, 4);
                    this.w = true;
                    z = true;
                } else {
                    str = "lan song sdk audio error. code:w008";
                    s.k(str);
                }
            }
            k();
            return z;
        }
        return false;
    }

    public final void e() {
        if (this.a) {
            s.k("video yuvEncoder has started, invailable call!");
            return;
        }
        if (!this.q || this.b == null || this.m == null) {
            s.d("ve not configure." + this.q + " videoEncoder:" + this.b + "mSavePath" + this.m);
            return;
        }
        try {
            this.n = false;
            this.f457d = new MediaMuxer(this.m, 0);
            this.b.start();
            MediaCodec mediaCodec = this.f456c;
            if (mediaCodec != null) {
                mediaCodec.start();
            }
            this.a = true;
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        } catch (Exception e3) {
            this.a = false;
            e3.printStackTrace();
            throw new Exception("code 12812 Error");
        }
    }

    public final synchronized void f() {
        this.r = true;
        MediaCodec mediaCodec = this.b;
        if (mediaCodec != null) {
            if (this.a) {
                mediaCodec.stop();
            }
            this.b.release();
            this.b = null;
        }
        MediaCodec mediaCodec2 = this.f456c;
        if (mediaCodec2 != null) {
            mediaCodec2.stop();
            this.f456c.release();
            this.f456c = null;
        }
        MediaMuxer mediaMuxer = this.f457d;
        if (mediaMuxer != null) {
            if (this.n && this.o) {
                mediaMuxer.stop();
                this.f457d.release();
            }
            this.n = false;
            this.f457d = null;
        }
        this.a = false;
        this.q = false;
    }

    public final long g() {
        try {
            return j();
        } catch (Exception e2) {
            e2.printStackTrace();
            return -2L;
        }
    }

    public final void h() {
        MediaFormat mediaFormat;
        MediaFormat mediaFormat2;
        synchronized (this) {
            if (!this.n) {
                if (this.t && !this.u && (mediaFormat2 = this.g) != null) {
                    this.f458e = this.f457d.addTrack(mediaFormat2);
                    this.u = true;
                    if (!this.s) {
                        this.f457d.start();
                        this.n = true;
                    }
                }
                if (this.s && !this.v && (mediaFormat = this.h) != null) {
                    this.f459f = this.f457d.addTrack(mediaFormat);
                    this.v = true;
                    if (!this.t) {
                        this.f457d.start();
                        this.n = true;
                    }
                }
                if (this.t && this.u && this.s && this.v) {
                    this.f457d.start();
                    this.n = true;
                }
            }
        }
    }

    public final boolean i() {
        synchronized (this) {
            if (this.n) {
                return true;
            }
            if (this.u) {
                return this.s && this.v;
            }
            return true;
        }
    }

    public final long j() {
        MediaCodec mediaCodec;
        if (!this.a || !i() || (mediaCodec = this.b) == null) {
            return -1L;
        }
        ByteBuffer[] outputBuffers = mediaCodec.getOutputBuffers();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        while (true) {
            int dequeueOutputBuffer = this.b.dequeueOutputBuffer(bufferInfo, 10000L);
            if (dequeueOutputBuffer == -1) {
                return -1L;
            }
            if (dequeueOutputBuffer == -3) {
                outputBuffers = this.b.getOutputBuffers();
            } else if (dequeueOutputBuffer == -2) {
                this.g = this.b.getOutputFormat();
                h();
            } else {
                if (dequeueOutputBuffer >= 0) {
                    ByteBuffer byteBuffer = outputBuffers[dequeueOutputBuffer];
                    int i = bufferInfo.flags;
                    if ((i & 2) != 0) {
                        this.b.releaseOutputBuffer(dequeueOutputBuffer, false);
                        return -1L;
                    }
                    if ((i & 4) != 0) {
                        return -2L;
                    }
                    if (bufferInfo.size != 0 && byteBuffer != null && this.f457d != null && this.n) {
                        byteBuffer.position(bufferInfo.offset);
                        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                        synchronized (this.p) {
                            this.f457d.writeSampleData(this.f458e, byteBuffer, bufferInfo);
                            this.o = true;
                        }
                    }
                    this.b.releaseOutputBuffer(dequeueOutputBuffer, false);
                    return bufferInfo.presentationTimeUs;
                }
                s.d(" yuvEncoder.dequeueOutputBuffer: ".concat(String.valueOf(dequeueOutputBuffer)));
            }
        }
    }

    public final long k() {
        MediaCodec mediaCodec = this.f456c;
        if (mediaCodec == null || this.f457d == null) {
            return -1L;
        }
        ByteBuffer[] outputBuffers = mediaCodec.getOutputBuffers();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int dequeueOutputBuffer = this.f456c.dequeueOutputBuffer(bufferInfo, 10000L);
        if (dequeueOutputBuffer == -1) {
            return -1L;
        }
        if (dequeueOutputBuffer == -3) {
            this.f456c.getOutputBuffers();
            return -1L;
        }
        if (dequeueOutputBuffer == -2) {
            this.h = this.f456c.getOutputFormat();
            h();
            return -1L;
        }
        if (dequeueOutputBuffer < 0) {
            s.d("unexpected resulttt : ".concat(String.valueOf(dequeueOutputBuffer)));
            return -1L;
        }
        ByteBuffer byteBuffer = outputBuffers[dequeueOutputBuffer];
        int i = bufferInfo.flags;
        if ((i & 2) != 0) {
            this.f456c.releaseOutputBuffer(dequeueOutputBuffer, false);
            return -1L;
        }
        if ((i & 4) != 0) {
            this.f456c.releaseOutputBuffer(dequeueOutputBuffer, false);
            return -2L;
        }
        long j = 0;
        if (bufferInfo.size != 0 && byteBuffer != null && this.f457d != null && this.n) {
            byteBuffer.position(bufferInfo.offset);
            byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
            synchronized (this.p) {
                this.f457d.writeSampleData(this.f459f, byteBuffer, bufferInfo);
                this.o = true;
            }
            j = bufferInfo.presentationTimeUs;
        }
        this.f456c.releaseOutputBuffer(dequeueOutputBuffer, false);
        return j;
    }
}
