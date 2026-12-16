package com.ss.avframework.livestreamv2.d;

import android.os.Handler;
import com.ss.avframework.effect.AudioKaraokeWrapper;
import com.ss.avframework.effect.NativeAudioEffect;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.Receiver;
import com.ss.avframework.livestreamv2.i;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: LiveCoreKaraokFilter.java */
@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g extends d {
    private ReentrantLock A;
    private com.ss.avframework.effect.a B;
    private boolean C;
    private final f D;
    private final boolean E;
    private long F;
    private boolean G;
    private NativeAudioEffect H;
    private boolean I;
    private final boolean J;
    boolean b;
    private final String c;

    /* renamed from: d, reason: collision with root package name */
    private final Handler f729d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f730e;

    /* renamed from: f, reason: collision with root package name */
    private final int f731f;

    /* renamed from: g, reason: collision with root package name */
    private e f732g;
    private int i;
    private int j;
    private IntBuffer k;
    private Receiver l;
    private AudioDeviceModule m;
    private AudioDeviceModule.AudioRenderSink n;
    private boolean o;
    private Object p;
    private boolean q;
    private boolean r;
    private boolean s;
    private float t;
    private float u;
    private float v;
    private boolean w;
    private TEBundle x;
    private Receiver y;
    private AudioKaraokeWrapper z;

    @Override // com.ss.avframework.livestreamv2.d.d
    public boolean c() {
        return false;
    }

    public g(AudioDeviceModule audioDeviceModule, Handler handler, i iVar, e eVar) {
        int i;
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        this.c = "LiveCoreKaraokFilter";
        this.k = ByteBuffer.allocateDirect(4).order(ByteOrder.nativeOrder()).asIntBuffer();
        this.p = new Object();
        this.q = true;
        this.r = false;
        this.s = true;
        this.t = 0.75f;
        this.u = 0.75f;
        this.v = 0.75f;
        this.b = false;
        this.w = false;
        this.C = false;
        this.F = 0L;
        this.G = false;
        this.I = false;
        this.i = iVar.ak();
        this.j = iVar.al();
        boolean bq = iVar.bq();
        this.f730e = bq;
        this.J = iVar.A().av;
        this.m = audioDeviceModule;
        this.n = audioDeviceModule.h();
        com.ss.avframework.livestreamv2.sdkparams.h A = iVar.A();
        if (iVar.br()) {
            i = (h() && A.aw && A.ax) ? 2 : 1;
        } else {
            i = 0;
        }
        this.f731f = i;
        this.o = true;
        this.f729d = handler;
        this.f732g = eVar2;
        this.A = new ReentrantLock();
        if (iVar.bQ()) {
            this.H = new NativeAudioEffect(this.i, this.j);
        }
        NativeAudioEffect nativeAudioEffect = this.H;
        if (nativeAudioEffect != null) {
            nativeAudioEffect.a(i == 1);
            this.H.b(bq);
        }
        if (iVar.bw() && (!h() || !iVar.A().aw)) {
            this.D = new f();
            this.E = false;
        } else {
            this.D = null;
            this.E = true;
        }
        b(this.r);
        AVLog.e("LiveCoreKaraokFilter", "enableAutoVolume: " + i + ", enablePitchShift: " + bq + ", mMixBgmWithQuirk: " + this.E);
    }

    public void b(boolean z) {
        AVLog.f("LiveCoreKaraokFilter", " setMixerEnable: " + this.r + " -> " + z);
        this.r = z;
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.n;
        if (audioRenderSink == null || !this.E) {
            return;
        }
        audioRenderSink.b(z ? 1L : 0L);
    }

    public void a(float f2) {
        this.v = f2;
        AudioDeviceModule audioDeviceModule = this.m;
        if (audioDeviceModule != null) {
            audioDeviceModule.a(f2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.d.d
    public void a(boolean z) {
        AudioDeviceModule audioDeviceModule;
        super.a(z);
        if (z) {
            a(this.v);
        } else {
            AudioDeviceModule audioDeviceModule2 = this.m;
            if (audioDeviceModule2 != null) {
                audioDeviceModule2.a(1.0f);
            }
        }
        if (z && (audioDeviceModule = this.m) != null && !audioDeviceModule.r()) {
            this.f729d.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.d.g.1
                @Override // java.lang.Runnable
                public void run() {
                    AudioDeviceModule audioDeviceModule3 = g.this.m;
                    if (audioDeviceModule3 == null || audioDeviceModule3.r()) {
                        return;
                    }
                    AVLog.f("LiveCoreKaraokFilter", "startPlayer adm " + audioDeviceModule3);
                    audioDeviceModule3.o();
                }
            });
        }
        AVLog.f("LiveCoreKaraokFilter", "setEnable " + z + " adm " + this.m + " voice " + this.v);
    }

    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        AVLog.f("LiveCoreKaraokFilter", "release karaoke.");
        a(false);
        this.o = false;
        synchronized (this.p) {
            Receiver receiver = this.l;
            if (receiver != null) {
                receiver.b();
                this.l.a();
                this.l = null;
            }
            Receiver receiver2 = this.y;
            if (receiver2 != null) {
                receiver2.b();
                this.y.a();
                this.y = null;
            }
        }
        com.ss.avframework.effect.a aVar = this.B;
        if (aVar != null) {
            aVar.b();
            this.B = null;
        }
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.n;
        if (audioRenderSink != null) {
            audioRenderSink.a();
            this.n = null;
        }
        this.m = null;
        g();
        TEBundle tEBundle = this.x;
        if (tEBundle != null) {
            tEBundle.a();
            this.x = null;
        }
        NativeAudioEffect nativeAudioEffect = this.H;
        if (nativeAudioEffect != null) {
            nativeAudioEffect.a();
            this.H = null;
        }
        super.a();
    }

    private void g() {
        this.A.lock();
        AudioKaraokeWrapper audioKaraokeWrapper = this.z;
        if (audioKaraokeWrapper != null) {
            audioKaraokeWrapper.a();
            this.z = null;
        }
        this.A.unlock();
    }

    @Override // com.ss.avframework.livestreamv2.d.d
    public com.ss.avframework.effect.a f() {
        e eVar;
        AudioDeviceModule audioDeviceModule = this.m;
        if (this.B == null && (eVar = this.f732g) != null && eVar.e()) {
            this.B = this.f732g.a(this.n, this.i, this.j);
            if (audioDeviceModule != null && !audioDeviceModule.r()) {
                audioDeviceModule.o();
            }
        }
        com.ss.avframework.effect.a aVar = this.B;
        StringBuilder sb = new StringBuilder();
        sb.append("Have audio strange voice ");
        sb.append(aVar != null ? aVar.toString() : "false");
        AVLog.f("LiveCoreKaraokFilter", sb.toString());
        return this.B;
    }

    private boolean h() {
        AudioDeviceModule audioDeviceModule = this.m;
        return audioDeviceModule != null && audioDeviceModule.d() == 1;
    }
}
