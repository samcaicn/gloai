package com.ss.avframework.livestreamv2;

import android.os.Handler;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.mixer.AudioMixer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InputAudioStream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f implements AudioCapturer.a, c {
    private com.ss.avframework.livestreamv2.a_.a a;
    private AudioTrack b;
    private Handler c;

    /* renamed from: d, reason: collision with root package name */
    private int f744d;

    /* renamed from: e, reason: collision with root package name */
    private int f745e;

    /* renamed from: f, reason: collision with root package name */
    private a f746f;

    /* renamed from: g, reason: collision with root package name */
    private AudioMixer.AudioMixerDescription f747g;

    /* compiled from: InputAudioStream.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(f fVar);

        void b(f fVar);
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer.a
    public void a(int i, Exception exc) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(MediaEngineFactory mediaEngineFactory, a aVar, int i, int i2, Handler handler, String str) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        com.ss.avframework.livestreamv2.a_.a aVar3 = new com.ss.avframework.livestreamv2.a_.a(i, i2, 16, handler, this);
        this.a = aVar3;
        this.b = mediaEngineFactory.a(aVar3, str);
        this.f747g = new AudioMixer.AudioMixerDescription();
        this.f746f = aVar2;
        this.f744d = i;
        this.f745e = i2;
        this.c = handler;
    }

    @Override // com.ss.avframework.livestreamv2.c
    public AudioTrack f() {
        return this.b;
    }

    @Override // com.ss.avframework.livestreamv2.c
    public int a(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
        com.ss.avframework.livestreamv2.a_.a aVar = this.a;
        if (aVar != null) {
            return aVar.a(byteBuffer, i, i2, i3, i4, j);
        }
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.c
    public int a() {
        com.ss.avframework.livestreamv2.a_.a aVar = this.a;
        if (aVar == null) {
            return 0;
        }
        aVar.c();
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.c
    public int b() {
        com.ss.avframework.livestreamv2.a_.a aVar = this.a;
        if (aVar == null) {
            return 0;
        }
        aVar.d();
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.c
    public String c() {
        AudioTrack audioTrack = this.b;
        return audioTrack != null ? audioTrack.b() : "";
    }

    @Override // com.ss.avframework.livestreamv2.c
    public void a(AudioMixer.AudioMixerDescription audioMixerDescription) {
        if (audioMixerDescription == null) {
            return;
        }
        this.f747g = audioMixerDescription;
        a aVar = this.f746f;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    @Override // com.ss.avframework.livestreamv2.c
    public AudioMixer.AudioMixerDescription d() {
        return this.f747g;
    }

    @Override // com.ss.avframework.livestreamv2.c
    public synchronized void e() {
        b();
        a aVar = this.f746f;
        if (aVar != null) {
            aVar.a(this);
        }
        com.ss.avframework.livestreamv2.a_.a aVar2 = this.a;
        if (aVar2 != null) {
            aVar2.a();
            this.a = null;
        }
        AudioTrack audioTrack = this.b;
        if (audioTrack != null) {
            audioTrack.a();
            this.b = null;
        }
    }
}
