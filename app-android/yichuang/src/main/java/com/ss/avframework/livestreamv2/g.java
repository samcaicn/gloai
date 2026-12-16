package com.ss.avframework.livestreamv2;

import android.os.Handler;
import com.ss.avframework.capture.a.d;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.engine.VideoTrack;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InputVideoStream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g implements d.a, d {
    private com.ss.avframework.capture.a.a a;
    private VideoTrack b;
    private int c;

    /* renamed from: d, reason: collision with root package name */
    private int f766d;

    /* renamed from: e, reason: collision with root package name */
    private int f767e;

    /* renamed from: f, reason: collision with root package name */
    private Handler f768f;

    /* renamed from: g, reason: collision with root package name */
    private a f769g;
    private VideoMixer.VideoMixerDescription h;
    private int i;
    private int j;
    private q k;

    /* compiled from: InputVideoStream.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(g gVar);

        void a(g gVar, VideoMixer.VideoMixerDescription videoMixerDescription);
    }

    @Override // com.ss.avframework.capture.a.d.a
    public void V_() {
    }

    @Override // com.ss.avframework.capture.a.d.a
    public void a(int i, Exception exc) {
    }

    @Override // com.ss.avframework.capture.a.d.a
    public void d() {
    }

    public g(MediaEngineFactory mediaEngineFactory, Handler handler, a aVar, int i, int i2, int i3, String str) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.i = 0;
        this.j = 0;
        com.ss.avframework.capture.a.a aVar3 = new com.ss.avframework.capture.a.a(this, handler);
        this.a = aVar3;
        this.b = mediaEngineFactory.a(aVar3, str);
        this.f769g = aVar2;
        this.c = i3;
        this.f766d = i;
        this.f767e = i2;
        this.f768f = handler;
        this.h = new VideoMixer.VideoMixerDescription();
        this.k = new q(1000);
    }

    public VideoTrack h() {
        return this.b;
    }

    @Override // com.ss.avframework.livestreamv2.d
    public int a(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        if (this.a == null) {
            return -1;
        }
        i();
        return this.a.a(byteBuffer, i, i2, i3, j, TimeUtils.b());
    }

    private void i() {
        q qVar = this.k;
        if (qVar != null) {
            qVar.a();
        }
    }

    @Override // com.ss.avframework.livestreamv2.d
    public int a() {
        if (this.a == null) {
            return 0;
        }
        AVLog.g("InputVideoStream", "InputVideoStream: start.width:" + this.f766d + ",height:" + this.f767e + ",fps:" + this.c);
        this.a.a(this.f766d, this.f767e, this.c);
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.d
    public int c() {
        if (this.a == null) {
            return 0;
        }
        AVLog.g("InputVideoStream", "InputVideoStream: stop.");
        this.a.c();
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.d
    public String e() {
        VideoTrack videoTrack = this.b;
        return videoTrack != null ? videoTrack.b() : "";
    }

    @Override // com.ss.avframework.livestreamv2.d
    public void a(VideoMixer.VideoMixerDescription videoMixerDescription) {
        if (videoMixerDescription == null) {
            return;
        }
        AVLog.g("InputVideoStream", "update mix description:" + this + ",desc:" + videoMixerDescription.toString());
        this.h.a(videoMixerDescription);
        a aVar = this.f769g;
        if (aVar != null) {
            aVar.a(this, videoMixerDescription);
        }
    }

    @Override // com.ss.avframework.livestreamv2.d
    public VideoMixer.VideoMixerDescription f() {
        return this.h;
    }

    @Override // com.ss.avframework.livestreamv2.d
    public synchronized void g() {
        a aVar = this.f769g;
        if (aVar != null) {
            aVar.a(this);
        }
        com.ss.avframework.capture.a.a aVar2 = this.a;
        if (aVar2 != null) {
            aVar2.a();
            this.a = null;
        }
        VideoTrack videoTrack = this.b;
        if (videoTrack != null) {
            videoTrack.a();
            this.b = null;
        }
    }
}
