package com.ss.avframework.livestreamv2.a_;

import android.os.Handler;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.utils.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* compiled from: AudioCapturerExternal.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends AudioCapturer {
    private AudioCapturer.a b;

    /* renamed from: d, reason: collision with root package name */
    private int f516d;

    /* renamed from: e, reason: collision with root package name */
    private int f517e;

    /* renamed from: f, reason: collision with root package name */
    private int f518f;

    /* renamed from: g, reason: collision with root package name */
    private Handler f519g;
    private boolean i;
    private Object j;
    private ByteBuffer k;
    private int l;

    @Override // com.ss.avframework.engine.a
    public int i() {
        return 1;
    }

    public a(int i, int i2, int i3, Handler handler, AudioCapturer.a aVar) {
        AudioCapturer.a aVar2 = (AudioCapturer.a) ZeusTransformUtils.wrapperContextForParams(aVar, AudioCapturer.a.class, "com.byted.broadcast.lite");
        this.j = new Object();
        this.b = aVar2;
        this.f516d = i;
        this.f517e = i2;
        this.f518f = i3;
        this.f519g = handler;
        this.i = false;
        this.l = 0;
        this.k = ByteBuffer.allocateDirect(4096);
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void c() {
        nativeAdaptedOutputFormat(this.f516d, this.f517e, this.f518f);
        synchronized (this.j) {
            this.i = true;
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public synchronized void d() {
        synchronized (this.j) {
            this.i = false;
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public int h() {
        return this.f517e;
    }

    public int a(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
        ByteBuffer byteBuffer2;
        if (!this.i) {
            return -1;
        }
        if (byteBuffer.isDirect()) {
            byteBuffer2 = byteBuffer;
        } else {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(byteBuffer.capacity());
            byteBuffer.position(0);
            allocateDirect.put(byteBuffer);
            allocateDirect.position(0);
            byteBuffer2 = allocateDirect;
        }
        a(byteBuffer2, i4 / i2, i, i2, j);
        return 0;
    }

    public void a(final Buffer buffer, final int i, final int i2, final int i3, final long j) {
        Handler handler = this.f519g;
        if (handler != null) {
            h.a(handler, new Runnable() { // from class: com.ss.avframework.livestreamv2.a_.a.1
                @Override // java.lang.Runnable
                public void run() {
                    a.this.nativeOnData(buffer, i, i2, i3, j);
                }
            });
        } else {
            nativeOnData(buffer, i, i2, i3, j);
        }
    }
}
