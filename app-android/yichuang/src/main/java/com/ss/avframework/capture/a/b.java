package com.ss.avframework.capture.a;

import android.content.Intent;
import android.media.AudioFormat;
import android.media.AudioPlaybackCaptureConfiguration;
import android.media.AudioRecord;
import android.os.Build;
import com.ss.avframework.capture.a.d;
import com.ss.avframework.capture.audio.d;
import com.ss.avframework.utils.AVLog;
import com.ttnet.org.chromium.net.NetError;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ScreenVideoCaptureWithInnerRecord.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b extends c {

    /* renamed from: e, reason: collision with root package name */
    private AudioRecord f470e;

    /* renamed from: f, reason: collision with root package name */
    private com.ss.avframework.capture.audio.d f471f;

    /* renamed from: g, reason: collision with root package name */
    private int f472g;
    private int i;
    private int j;

    public b(Intent intent, d.a aVar) {
        super(intent, (d.a) ZeusTransformUtils.wrapperContextForParams(aVar, d.a.class, "com.byted.broadcast.lite"));
        this.f472g = 10;
        this.i = 0;
        this.j = NetError.ERR_CERT_INVALID;
    }

    private void d() {
        if (this.f473d != null && this.f470e == null && this.f471f == null) {
            int minBufferSize = AudioRecord.getMinBufferSize(44100, 16, 2);
            if (minBufferSize == -1 || minBufferSize == -2) {
                throw new IllegalStateException("AudioRecord.getMinBufferSize failed: " + minBufferSize);
            }
            AVLog.b("ScreenVideoCaptureWithInnerRecord", "AudioRecord.getMinBufferSize: " + minBufferSize);
            AudioPlaybackCaptureConfiguration.Builder builder = new AudioPlaybackCaptureConfiguration.Builder(this.f473d);
            builder.addMatchingUsage(14);
            builder.addMatchingUsage(1);
            AudioRecord build = new AudioRecord.Builder().setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(44100).setChannelMask(16).build()).setBufferSizeInBytes(minBufferSize).setAudioPlaybackCaptureConfig(builder.build()).build();
            this.f470e = build;
            build.startRecording();
            com.ss.avframework.capture.audio.d dVar = new com.ss.avframework.capture.audio.d(this.f470e, 0);
            this.f471f = dVar;
            dVar.a();
        }
    }

    public void a(d.a aVar) {
        d.a aVar2 = (d.a) ZeusTransformUtils.wrapperContextForParams(aVar, d.a.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 29) {
            if (aVar2 != null) {
                try {
                    d();
                } catch (Exception e2) {
                    int i = this.i;
                    this.i = i + 1;
                    if (i < this.f472g) {
                        a(aVar2);
                        AVLog.b(5, "ScreenVideoCaptureWithInnerRecord", "try restart audioRecord", e2);
                        return;
                    } else {
                        AVLog.b(5, "ScreenVideoCaptureWithInnerRecord", "ScreenVideoCaptureWithInnerRecordError,code:" + this.j, e2);
                        return;
                    }
                }
            }
            com.ss.avframework.capture.audio.d dVar = this.f471f;
            if (dVar != null) {
                dVar.a(aVar2);
            }
        }
    }

    @Override // com.ss.avframework.capture.a.c, com.ss.avframework.capture.a.d
    public void c() {
        AudioRecord audioRecord = this.f470e;
        if (audioRecord != null) {
            audioRecord.stop();
        }
        com.ss.avframework.capture.audio.d dVar = this.f471f;
        if (dVar != null) {
            dVar.b();
        }
        super.c();
    }

    @Override // com.ss.avframework.capture.a.c, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public void a() {
        AudioRecord audioRecord = this.f470e;
        this.f470e = null;
        if (audioRecord != null) {
            audioRecord.release();
        }
        this.f471f = null;
        super.a();
    }
}
