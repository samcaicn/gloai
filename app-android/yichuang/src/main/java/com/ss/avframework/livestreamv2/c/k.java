package com.ss.avframework.livestreamv2.c;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.util.Log;
import android.view.View;
import com.ss.android.socialbase.downloader.constants.DownloadErrorCode;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.livestreamv2.c.e;
import com.ss.avframework.livestreamv2.c.g;
import com.ss.avframework.livestreamv2.c.j;
import com.ss.avframework.livestreamv2.d.e;
import com.ss.avframework.livestreamv2.e;
import com.ss.avframework.livestreamv2.h;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.a;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveCoreImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class k extends j implements AudioDeviceModule.Observer, j.c, e.b {
    private static ConcurrentLinkedQueue<String> G = new ConcurrentLinkedQueue<>();
    private com.ss.avframework.livestreamv2.f.c E;
    private boolean F;
    private String H;
    private View I;
    private j.e J;
    private l K;
    protected final AudioDeviceModule b;
    protected Handler c;

    /* renamed from: d, reason: collision with root package name */
    protected com.ss.avframework.utils.f f706d;

    /* renamed from: e, reason: collision with root package name */
    protected Handler f707e;

    /* renamed from: f, reason: collision with root package name */
    protected com.ss.avframework.opengl.b f708f;

    /* renamed from: g, reason: collision with root package name */
    protected Handler f709g;
    protected com.ss.avframework.utils.f h;
    protected com.ss.avframework.livestreamv2.e i;
    protected j.f j;
    protected e.d k;
    protected e.InterfaceC0033e l;
    protected com.ss.avframework.livestreamv2.l m;
    private a o;
    private g q;
    private c r;
    private g.a w;
    private VideoSink x;
    private e y;
    private e.a z;
    private boolean n = false;
    private long p = 0;
    private List<e.f> s = new ArrayList();
    private List<e.b> t = new ArrayList();
    private final Object u = new Object();
    private final Object v = new Object();
    private boolean A = true;
    private boolean B = false;
    private final com.ss.avframework.livestreamv2.j C = new com.ss.avframework.livestreamv2.j();
    private long D = 0;
    private boolean L = false;

    @Override // com.ss.avframework.engine.AudioDeviceModule.Observer
    public void a(int i, int i2, long j) {
        if (i == 5) {
            com.ss.avframework.livestreamv2.h hVar = (com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite");
            if (hVar != null) {
                hVar.c(i2);
                return;
            }
            return;
        }
        if (i == 2) {
            b(22, i2, 0);
            return;
        }
        if (i == 3) {
            b(23, i2, 0);
            return;
        }
        if (i == 4) {
            b(24, i2, 0);
            return;
        }
        if (i == 6) {
            b(25, i2, 0);
        } else if (i == 7) {
            b(26, i2, 0);
        } else {
            if (i != 10) {
                return;
            }
            b(31, i2, (int) j);
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a(int i) {
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar != null) {
            eVar.a(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.c.j
    public void a(j.f fVar) {
        this.j = (j.f) ZeusTransformUtils.wrapperContextForParams(fVar, j.f.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void h() {
        com.ss.avframework.livestreamv2.h hVar = (com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite"), com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite");
        if (hVar != null) {
            hVar.h();
        }
    }

    public k(j.a aVar) {
        this.F = false;
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
        AVLog.e("LiveCoreImpl", "create livecore " + this);
        this.F = aVar.aJ();
        AVLog.g("LiveCoreImpl", "GLThreadManager using auto recycler " + this.F);
        if (!this.F) {
            AVLog.g("LiveCoreImpl", "GLThreadManager using auto recycler " + this.F);
            GLThreadManager.c(this.F);
        }
        synchronized (G) {
            String stackTraceString = Log.getStackTraceString(new Throwable());
            this.H = stackTraceString;
            G.add(stackTraceString);
        }
        com.ss.avframework.utils.f a2 = com.ss.avframework.utils.g.a("LiveCoreWorkThread");
        this.f706d = a2;
        a2.start();
        this.c = this.f706d.e();
        com.ss.avframework.utils.f a3 = com.ss.avframework.utils.g.a("LiveCoreLogUploadThread");
        this.h = a3;
        a3.setPriority(1);
        this.h.start();
        this.f709g = this.h.e();
        com.ss.avframework.opengl.b b = com.ss.avframework.utils.g.b("LiveCoreVideoCaptureThread");
        this.f708f = b;
        b.start();
        this.f707e = this.f708f.e();
        if (aVar.E() == 3) {
            this.b = new AudioDeviceModule(this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.c, aVar.bX(), 1);
        } else {
            this.b = new AudioDeviceModule(this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.c, aVar.bX(), 0);
        }
        aVar.a(this.b.d(), aVar.bY());
        this.b.a(aVar.bT());
        this.b.b(aVar.p());
        this.b.b(aVar.S());
        if (aVar.p()) {
            this.b.f(false);
        } else {
            this.b.f(true);
        }
        this.b.g(false);
        this.b.i().a(true);
        TEBundle tEBundle = new TEBundle();
        this.b.i().b(tEBundle);
        tEBundle.a("adm_render_mix_enable_read_mode", aVar.bZ());
        this.b.i().a(tEBundle);
        tEBundle.a();
        this.b.e();
        TEBundle m = this.b.m();
        m.a("audio_sample", aVar.P());
        m.a("audio_channels", aVar.R());
        m.a("adm_audio_cap_sample_voip_mode", aVar.q());
        m.a("adm_audio_cap_channel_voip_mode", aVar.r());
        if (aVar.bU()) {
            m.a("adm_enable_agc", aVar.bW() ? 1 : 0);
            m.a("adm_enable_ns", aVar.bV());
            m.a("enable_aec_v2", true);
        } else {
            m.a("adm_aec_volume_coeff", 2.0d);
        }
        m.a("noise_suppress", aVar.bs());
        m.a("enable_auto_volume", aVar.br());
        if (aVar.O() == 5) {
            m.a("adm_enable_audio_high_quality", aVar.s());
            m.a("adm_using_direct_echo", true);
            if (aVar.S() > 0) {
                m.a("adm_audio_record_power_gap_ms", aVar.S());
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ADM: Using audio adm as captuer [");
        sb.append(aVar.O() == 5);
        sb.append("]");
        AVLog.f("LiveCoreImpl", sb.toString());
        AVLog.f("LiveCoreImpl", "ADM: Using audio echo at adm [" + m.b("adm_using_direct_echo") + "]");
        AVLog.f("LiveCoreImpl", "ADM: Using audio high quality [" + aVar.s() + "]");
        AVLog.f("LiveCoreImpl", "ADM: Using audio AecV2 [" + aVar.bU() + " ns " + aVar.bV() + "]");
        AVLog.f("LiveCoreImpl", "ADM: audio capture config  " + aVar.q() + "HZ@" + aVar.r() + "c on VoIP mode");
        m.a("adm_audio_player_channel", aVar.al());
        m.a("adm_audio_player_sample", aVar.ak());
        m.a("audio_bit_width", aVar.am());
        m.a("audio_aec_auto_switch", aVar.p() ? 1 : 0);
        JSONObject bY = aVar.bY();
        if (aVar.bX() == 1 && bY != null) {
            if (aVar.A().aC) {
                m.a("byteaudio_engine_opt_set_config_level", 1);
            }
            AVLog.f("LiveCoreImpl", "ByteAudio: server config:" + bY.toString());
        }
        m.a("adm_server_cfg", bY != null ? bY.toString() : "");
        m.a("adm_audio_player_force_media_mode", true);
        if (aVar.i(true) != null) {
            m.a("adm_recording_type", aVar.i(true));
        }
        if (aVar.i(false) != null) {
            m.a("adm_player_type", aVar.i(false));
        }
        a(m, aVar);
        this.b.a(m);
        m.a();
        com.ss.avframework.effect.b bR = aVar.bR();
        if (bR != null) {
            AVLog.e("LiveCoreImpl", "Using extern video effect handler.");
        }
        this.i = aVar.b(this.c, this.f707e, this.b, bR);
        a(aVar);
        if (aVar.E() != 3) {
            this.i.i().c(!aVar.aT());
        }
        this.o = new a((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite"));
        ((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite")).a(this.o);
        ((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite")).a((e.f) this);
        ((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite")).a((e.b) this);
        this.q = new i();
        this.r = new com.ss.avframework.livestreamv2.c.a(this.b);
        ((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite")).d(aVar.aW());
        a(true, true);
        a(false, true);
        f(true);
        this.i.i().a(new e.f() { // from class: com.ss.avframework.livestreamv2.c.k.1
        });
        AVLog.e("LiveCoreImpl", "create livecore done " + this);
    }

    private void a(TEBundle tEBundle, j.a aVar) {
        tEBundle.a("adm_support_hardware_ear_monitor", aVar.A().aT);
        if (aVar.A().aU != null) {
            tEBundle.a("adm_hardware_audio_effect_table", aVar.A().aU.toString());
        }
        try {
            JSONObject jSONObject = aVar.A().aU;
            if (jSONObject != null) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                    int i = jSONObject.getJSONObject(str).getInt("effect");
                    int i2 = jSONObject.getJSONObject(str).getInt("eq");
                    tEBundle.a("adm_hardware_audio_effect_table_" + str + "_effect", i);
                    tEBundle.a("adm_hardware_audio_effect_table_" + str + "_eq", i2);
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private void a(Context context) {
        AVLog.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), 10485760);
        AVLog.e("LiveCoreImpl", "SDK version: 11.5.0.10/release, native SDK version: " + MediaEngineFactory.a());
        AVLog.e("LiveCoreImpl", "Android OS: " + Build.VERSION.SDK_INT + "(" + Build.VERSION.RELEASE + ")");
        StringBuilder sb = new StringBuilder();
        sb.append("DevicesName: ");
        sb.append(Build.MODEL);
        AVLog.e("LiveCoreImpl", sb.toString());
    }

    private void x() {
        com.ss.avframework.livestreamv2.k.c.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c.-$$Lambda$k$Np1ikhwad7EWTayZr6Ezq7aU5Ps
            @Override // java.lang.Runnable
            public final void run() {
                k.this.B();
            }
        }, DownloadErrorCode.ERROR_CRONET_ERROR_BASE, "ReportNetworkQuality");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        j.a q = q();
        if (q == null) {
            return;
        }
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (ZeusTransformUtils.instanceOf(eVar, com.ss.avframework.livestreamv2.h.class)) {
            int ae = q.ae();
            int e2 = (int) ((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(eVar, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite")).e("estream_transport_real_fps");
            int e3 = (int) ((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(eVar, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite")).e("estream_transport_real_bps");
            b(102, 1, e2);
            b(103, 1, e3);
            int i = 3;
            int i2 = (ae * 2) / 3;
            if (e2 > i2) {
                i = 1;
            } else if (i2 >= e2 && e2 > ae / 3) {
                i = 2;
            }
            b(101, 1, i);
        }
    }

    private void y() {
        com.ss.avframework.livestreamv2.k.c.a("ReportNetworkQuality");
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.n = true;
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar != null) {
            eVar.a(list2);
        }
        x();
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a() {
        y();
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void b() {
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar != null) {
            eVar.b();
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void c() {
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar != null) {
            eVar.c();
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void d() {
        this.c.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.c.-$$Lambda$WzkHFMObDW1AIdypVMewVdkFz6g
            @Override // java.lang.Runnable
            public final void run() {
                k.this.g();
            }
        });
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar != null) {
            eVar.d();
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void e() {
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public synchronized void f() {
        Looper looper;
        Thread thread;
        AVLog.e("LiveCoreImpl", "begin release " + this);
        f(false);
        g();
        this.I = null;
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar != null) {
            ((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(eVar, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite")).a((e.b) null);
            ((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite")).a((e.f) null);
            ((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite")).a((VideoSink) null);
            com.ss.avframework.livestreamv2.d.e i = this.i.i();
            if (i != null) {
                i.a((e.f) null);
            }
        }
        synchronized (this.u) {
            this.s.clear();
        }
        synchronized (this.v) {
            this.t.clear();
        }
        e();
        d();
        w();
        if (this.m != null && ZeusTransformUtils.instanceOf(this.i, com.ss.avframework.livestreamv2.h.class)) {
            ((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite")).a((VideoSink) null);
        }
        e eVar2 = this.y;
        if (eVar2 != null) {
            this.z = null;
            eVar2.b();
        }
        a();
        com.ss.avframework.livestreamv2.e eVar3 = this.i;
        if (eVar3 != null) {
            eVar3.f();
        }
        com.ss.avframework.livestreamv2.l lVar = this.m;
        if (lVar != null) {
            lVar.a();
            this.m = null;
        }
        this.c.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.c.k.7
            @Override // java.lang.Runnable
            public void run() {
                k.this.b.q();
                k.this.b.p();
                k.this.b.a();
            }
        });
        final Object obj = new Object();
        final boolean[] zArr = {true};
        synchronized (obj) {
            this.c.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.c.k.8
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (obj) {
                        zArr[0] = false;
                        obj.notifyAll();
                    }
                }
            });
            try {
                obj.wait(500L);
                if (zArr[0] && (looper = this.c.getLooper()) != null && (thread = looper.getThread()) != null) {
                    com.ss.avframework.livestreamv2.h.a(thread, "LiveCoreImpl");
                }
            } catch (InterruptedException unused) {
            }
        }
        com.ss.avframework.utils.f fVar = this.f706d;
        if (fVar != null) {
            com.ss.avframework.utils.g.a(fVar);
            this.f706d = null;
        }
        com.ss.avframework.opengl.b bVar = this.f708f;
        if (bVar != null) {
            com.ss.avframework.utils.g.a(bVar);
            this.f708f = null;
        }
        com.ss.avframework.utils.f fVar2 = this.h;
        if (fVar2 != null) {
            com.ss.avframework.utils.g.a(fVar2);
            this.h = null;
        }
        c cVar = this.r;
        if (cVar != null) {
            ((com.ss.avframework.livestreamv2.c.a) ZeusTransformUtils.preCheckCast(cVar, com.ss.avframework.livestreamv2.c.a.class, "com.byted.broadcast.lite")).a();
            this.r = null;
        }
        g gVar = this.q;
        if (gVar != null) {
            ((i) ZeusTransformUtils.preCheckCast(gVar, i.class, "com.byted.broadcast.lite")).g();
            this.q = null;
        }
        VideoSink videoSink = this.x;
        if (videoSink != null) {
            videoSink.a();
            this.x = null;
        }
        this.f706d = null;
        this.f708f = null;
        this.h = null;
        this.l = null;
        this.k = null;
        this.j = null;
        this.i = null;
        this.a = null;
        this.y = null;
        this.E.c();
        if (!this.F) {
            GLThreadManager.l();
        }
        synchronized (G) {
            String str = this.H;
            if (str != null) {
                G.remove(str);
                this.H = null;
            }
            Iterator<String> it = G.iterator();
            while (it.hasNext()) {
                AVLog.e("LiveCoreImpl", "current remain livecores:" + ((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")));
            }
        }
        AVLog.e("LiveCoreImpl", "end release " + this + ": " + G.size());
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void g() {
        if (this.K != null) {
            this.c.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.c.k.9
                @Override // java.lang.Runnable
                public void run() {
                    com.ss.avframework.livestreamv2.e eVar = k.this.i;
                    if (eVar != null) {
                        eVar.g();
                    }
                    if (k.this.K != null) {
                        k.this.K.a();
                        k.this.K = null;
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a(e.InterfaceC0033e interfaceC0033e) {
        e.InterfaceC0033e interfaceC0033e2 = new e.InterfaceC0033e(this, (e.InterfaceC0033e) ZeusTransformUtils.wrapperContextForParams(interfaceC0033e, e.InterfaceC0033e.class, "com.byted.broadcast.lite")) { // from class: com.ss.avframework.livestreamv2.c.k.10
            final /* synthetic */ e.InterfaceC0033e a;
            final /* synthetic */ k b;

            {
                e.InterfaceC0033e interfaceC0033e3 = (e.InterfaceC0033e) ZeusTransformUtils.wrapperContextForParams(r4, e.InterfaceC0033e.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = interfaceC0033e3;
            }

            @Override // com.ss.avframework.livestreamv2.e.InterfaceC0033e
            public void a(int i, int i2, int i3) {
                if (this.b.J != null) {
                    this.b.J.a(i, i2, i3);
                }
                e.InterfaceC0033e interfaceC0033e3 = this.a;
                if (interfaceC0033e3 != null) {
                    interfaceC0033e3.a(i, i2, i3);
                }
            }
        };
        this.l = interfaceC0033e2;
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar != null) {
            eVar.a(interfaceC0033e2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a(e.d dVar) {
        this.k = (e.d) ZeusTransformUtils.wrapperContextForParams(dVar, e.d.class, "com.byted.broadcast.lite");
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar != null) {
            eVar.a(new e.d() { // from class: com.ss.avframework.livestreamv2.c.k.11
                @Override // com.ss.avframework.livestreamv2.e.d
                public void a(int i, int i2, Exception exc) {
                    com.ss.avframework.livestreamv2.f.c cVar = k.this.E;
                    if (cVar != null) {
                        cVar.a(i, i2, exc);
                    }
                    k.this.a(i, i2, exc);
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public int a(String str, Object obj, int i) {
        return a(str, obj, i, true, true);
    }

    @Override // com.ss.avframework.livestreamv2.e
    public int a(String str, Object obj, int i, boolean z, boolean z2) {
        return a(str, obj, i, z, z2, 0);
    }

    @Override // com.ss.avframework.livestreamv2.e
    public int a(String str, Object obj, int i, boolean z, boolean z2, int i2) {
        if (obj != null && i2 == 0) {
            a(str, obj);
        }
        if (str != null && !str.isEmpty() && obj != null && i2 == 1 && this.J != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(str, obj);
                this.J.a(jSONObject, j.b.SEI);
            } catch (Exception e2) {
                AVLog.a("LiveCoreImpl", "send interact encrypt sei failed", e2);
                e2.printStackTrace();
            }
        }
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar == null) {
            return 0;
        }
        return eVar.a(str, obj, i, z, z2, i2);
    }

    private void a(String str, Object obj) {
        j.e eVar = this.J;
        if (eVar != null) {
            eVar.a(str, obj);
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a(boolean z) {
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar != null) {
            eVar.a(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.c.j
    public j.a p() {
        com.ss.avframework.livestreamv2.h hVar = (com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite");
        if (hVar == null) {
            AVLog.a("LiveCoreImpl", "getInternalBuilder() while LiveStream is null", new AndroidRuntimeException("getInternalBuilder() while LiveStream is null"));
            return new j.a();
        }
        return (j.a) ZeusTransformUtils.preCheckCast(hVar.p(), j.a.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.avframework.livestreamv2.c.j
    public int s() {
        this.c.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.c.k.12
            @Override // java.lang.Runnable
            public void run() {
                if (k.this.b != null) {
                    int o = k.this.b.o();
                    if (o != 0) {
                        k.this.a(8, o, new Exception("ADM startPlayer error"));
                    } else {
                        k.this.b(18, 0, 0);
                    }
                }
            }
        });
        return 0;
    }

    public int w() {
        this.c.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.c.k.13
            @Override // java.lang.Runnable
            public void run() {
                if (k.this.b != null) {
                    int q = k.this.b.q();
                    if (q != 0) {
                        k.this.a(8, q, new Exception("ADM stopPlayer error"));
                    } else {
                        k.this.b(19, 0, 0);
                    }
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.c.j
    public f t() {
        return this.q;
    }

    @Override // com.ss.avframework.livestreamv2.c.j
    public c u() {
        return this.r;
    }

    @Override // com.ss.avframework.livestreamv2.e
    public boolean a(com.ss.avframework.livestreamv2.j jVar) {
        Handler handler;
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar == null) {
            return false;
        }
        boolean z = true;
        synchronized (this.C) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.D >= 1000) {
                this.D = currentTimeMillis;
                z = eVar.a(this.C);
                if (this.y != null) {
                    this.C.c(r0.a());
                } else {
                    if (this.q != null) {
                        this.C.c(r0.b());
                    }
                }
                if (q().A().aQ) {
                    if (this.b != null && (handler = this.c) != null) {
                        handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.c.-$$Lambda$k$CmjXGrIo5rgZgxsld7mjsTyp75Q
                            @Override // java.lang.Runnable
                            public final void run() {
                                k.this.A();
                            }
                        });
                    }
                } else {
                    AudioDeviceModule audioDeviceModule = this.b;
                    if (audioDeviceModule != null) {
                        this.C.a((int) audioDeviceModule.w());
                    }
                }
            }
            if (jVar != null && jVar != this.C) {
                jVar.x();
                jVar.a(this.C);
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        int w = (int) this.b.w();
        synchronized (this.C) {
            this.C.a(w);
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public com.ss.avframework.livestreamv2.d.e i() {
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar == null) {
            return null;
        }
        return eVar.i();
    }

    @Override // com.ss.avframework.livestreamv2.e
    public com.ss.avframework.livestreamv2.g.a j() {
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar == null) {
            return null;
        }
        return eVar.j();
    }

    @Override // com.ss.avframework.livestreamv2.e
    public com.ss.avframework.livestreamv2.b.a k() {
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar == null) {
            return null;
        }
        return eVar.k();
    }

    @Override // com.ss.avframework.livestreamv2.c.j
    public List<String> o() {
        com.ss.avframework.livestreamv2.h hVar = (com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite"), com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite");
        if (hVar != null) {
            return hVar.B();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.c.j
    public void b(boolean z) {
        com.ss.avframework.livestreamv2.h hVar = (com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite"), com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite");
        if (hVar != null) {
            hVar.b(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.c.j
    public void a(e.f fVar) {
        com.ss.avframework.livestreamv2.d.e i;
        e.f fVar2 = (e.f) ZeusTransformUtils.wrapperContextForParams(fVar, e.f.class, "com.byted.broadcast.lite");
        synchronized (this.u) {
            if (fVar2 != null) {
                if (!this.s.contains(fVar2)) {
                    if (this.s.isEmpty() && (i = i()) != null) {
                        i.e(true);
                    }
                    this.s.add(fVar2);
                }
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.c.j
    public void a(e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
        synchronized (this.v) {
            if (!this.t.contains(bVar2)) {
                this.t.add(bVar2);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public com.ss.avframework.livestreamv2.c l() {
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar == null) {
            return null;
        }
        return eVar.l();
    }

    @Override // com.ss.avframework.livestreamv2.e
    public com.ss.avframework.livestreamv2.d m() {
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar == null) {
            return null;
        }
        return eVar.m();
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a(String str) {
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar != null) {
            eVar.a(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void b(String str) {
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar != null) {
            eVar.b(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    @Deprecated
    public void a(boolean z, boolean z2) {
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar != null) {
            eVar.a(z, z2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.e
    public com.ss.avframework.livestreamv2.d n() {
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar == null) {
            return null;
        }
        return eVar.n();
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void c(final String str) {
        if (str == null) {
            return;
        }
        this.c.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.c.k.2
            @Override // java.lang.Runnable
            public void run() {
                AVLog.e("LiveCoreImpl", "Calling updateSdkParams:" + str);
                AudioDeviceModule audioDeviceModule = k.this.b;
                if (audioDeviceModule == null || audioDeviceModule.d() != 1) {
                    return;
                }
                try {
                    k.this.a(new JSONObject(str).getJSONObject("PushBase").getJSONObject("adm_server_cfg"));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar != null) {
            eVar.c(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject) {
        AudioDeviceModule audioDeviceModule = this.b;
        if (audioDeviceModule == null || !q().A().au) {
            return;
        }
        TEBundle m = audioDeviceModule.m();
        String jSONObject2 = jSONObject != null ? jSONObject.toString() : "";
        m.a("adm_server_cfg", jSONObject2);
        audioDeviceModule.a(m);
        m.a();
        AVLog.b(4, "LiveCoreImpl", "updateByteAudioConfig:" + jSONObject2, null);
        AVLog.c("LiveCoreImpl", "updateByteAudioConfig:" + jSONObject2);
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a(int i, int i2) {
        a(i, i2, 0);
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void a(int i, int i2, int i3) {
        com.ss.avframework.livestreamv2.e eVar = this.i;
        if (eVar != null) {
            eVar.a(i, i2, i3);
        }
    }

    public void a(com.ss.avframework.livestreamv2.i iVar) {
        if (this.E == null) {
            com.ss.avframework.livestreamv2.f.c cVar = new com.ss.avframework.livestreamv2.f.c((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite"), iVar.aG(), iVar.aH(), this, this.f706d, this.h);
            ((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite"), com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite")).a(cVar);
            this.E = cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveCoreImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a extends h.b {
        private volatile HashSet<Integer> a;

        a(com.ss.avframework.livestreamv2.h hVar) {
            super(hVar);
            this.a = new HashSet<>();
        }

        @Override // com.ss.avframework.livestreamv2.h.b
        public boolean a() {
            return super.a() || !this.a.isEmpty();
        }

        public void a(int i, boolean z) {
            synchronized (this.a) {
                if (z) {
                    this.a.add(Integer.valueOf(i));
                } else {
                    this.a.remove(Integer.valueOf(i));
                }
            }
            b();
        }
    }

    @Override // com.ss.avframework.livestreamv2.c.j
    public void a(int i, int i2, Object... objArr) {
        if (i == 1 || i == 2) {
            boolean z = i == 1;
            d(z);
            e(z);
        }
    }

    private void d(boolean z) {
        a aVar = this.o;
        if (aVar != null) {
            aVar.a(hashCode(), z);
        }
    }

    private void e(boolean z) {
        int a2;
        j.e eVar;
        if (ZeusTransformUtils.instanceOf(this.i, com.ss.avframework.livestreamv2.h.class)) {
            com.ss.avframework.livestreamv2.h hVar = (com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite");
            if (hVar.aa() == null || (a2 = hVar.aa().a(z)) <= 0 || (eVar = this.J) == null) {
                return;
            }
            eVar.a(32, a2, 0);
        }
    }

    public void a(View view, long j) {
        this.I = view;
        j.a q = q();
        if (q != null && q.z().C) {
            j |= 256;
        }
        if (ZeusTransformUtils.instanceOf(this.q, i.class)) {
            ((i) ZeusTransformUtils.preCheckCast(this.q, i.class, "com.byted.broadcast.lite")).a(view, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(q.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), j);
            c(this.L);
            com.ss.avframework.livestreamv2.l e2 = this.q.e();
            if (e2 != null) {
                e2.a(new a.b() { // from class: com.ss.avframework.livestreamv2.c.k.3
                    @Override // com.ss.avframework.opengl.a.b
                    public void a(int i, int i2, int i3) {
                        if (i == 1) {
                            k.this.b(301, i2, i3);
                            AVLog.e("LiveCoreImpl", "MSG_EGL_SURFACE_DESTROYED  from livecore");
                        } else if (i == 2) {
                            k.this.b(302, i2, i3);
                            AVLog.e("LiveCoreImpl", "MSG_EGL_SURFACE_WILL_BE_CREATED  from livecore");
                        }
                    }
                });
            }
        }
        if (this.w == null) {
            z();
        }
    }

    @Override // com.ss.avframework.livestreamv2.c.j
    public void a(View view) {
        a(view, 0L);
    }

    public void c(final boolean z) {
        this.L = z;
        this.f706d.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.c.k.4
            @Override // java.lang.Runnable
            public void run() {
                AVLog.b(4, "LiveCoreImpl", "setDisplayPlanarRender:" + z, null);
                AVLog.c("LiveCoreImpl", "setDisplayPlanarRender:" + z);
                VideoMixer d2 = k.this.q.d();
                if (d2 != null) {
                    TEBundle tEBundle = new TEBundle();
                    d2.b(tEBundle);
                    tEBundle.a("vmixer_planar_render", k.this.L);
                    d2.a(tEBundle);
                    tEBundle.a();
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.e
    public void b(final int i) {
        this.f706d.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.c.k.5
            @Override // java.lang.Runnable
            public void run() {
                if (k.this.i != null) {
                    k.this.i.b(i);
                }
            }
        });
    }

    private void z() {
        String a2 = com.ss.avframework.utils.e.a("cam");
        g.a a3 = this.q.a(a2, null, q().F(), q().G(), 2);
        this.q.a(a2);
        VideoMixer.VideoMixerDescription b = VideoMixer.VideoMixerDescription.b();
        b.b(2);
        a3.a(b);
        a3.a(true);
        this.w = a3;
        this.x = new VideoSink() { // from class: com.ss.avframework.livestreamv2.c.k.6
        };
        ((com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite")).a(this.x);
    }

    @Override // com.ss.avframework.livestreamv2.c.j
    public AudioDeviceModule r() {
        return this.b;
    }

    private void f(boolean z) {
        j.a q = q();
        if (q == null) {
            return;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject put = new JSONObject().put("version", "2.0.0").put("report_version", 5).put("product_line", "live").put("timestamp", currentTimeMillis).put("project_key", q.a);
            if (z) {
                this.p = currentTimeMillis;
                put.put("event_key", "live_core_start");
            } else {
                put.put("event_key", "live_core_end");
                long j = this.p;
                if (j != 0) {
                    put.put("push_duration", currentTimeMillis - j);
                }
                if (this.n) {
                    put.put("mode", "push");
                }
                com.ss.avframework.livestreamv2.h hVar = (com.ss.avframework.livestreamv2.h) ZeusTransformUtils.preCheckCast(this.i, com.ss.avframework.livestreamv2.h.class, "com.byted.broadcast.lite");
                if (hVar != null) {
                    put.put("create_encode_count", hVar.V());
                    put.put("change_video_fps_count", hVar.W());
                    com.ss.avframework.livestreamv2.f.c cVar = this.E;
                    if (cVar != null) {
                        cVar.a(put);
                    }
                }
            }
            j.a.InterfaceC0031a bS = q.bS();
            if (bS != null) {
                bS.a("live_client_monitor_log", put);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            AVLog.h("LiveCoreImpl", "Create live core log error: " + e2.toString());
        }
    }

    @Override // com.ss.avframework.livestreamv2.c.j
    public void a(j.e eVar) {
        this.J = (j.e) ZeusTransformUtils.wrapperContextForParams(eVar, j.e.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.avframework.livestreamv2.c.j
    public com.ss.avframework.player.a v() {
        try {
            return (com.ss.avframework.player.a) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.ss.avframework.livestreamv2.player.AVPlayer", "com.byted.broadcast.lite").getConstructor(c.class, Integer.TYPE, Integer.TYPE).newInstance(this.r, Integer.valueOf(q().ak()), Integer.valueOf(q().al())), com.ss.avframework.player.a.class, "com.byted.broadcast.lite");
        } catch (Exception e2) {
            AVLog.a("LiveCoreImpl", "Not found AVPlayer", e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, int i2, int i3) {
        e.InterfaceC0033e interfaceC0033e = this.l;
        if (interfaceC0033e != null) {
            try {
                interfaceC0033e.a(i, i2, i3);
            } catch (Throwable unused) {
                AVLog.a(4, "LiveCoreImpl", "reportLiveCoreInfo:", null, "LiveCoreImpl.reportLiveCoreInfo", 10000);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, Exception exc) {
        e.d dVar = this.k;
        if (dVar != null) {
            try {
                dVar.a(i, i2, exc);
            } catch (Throwable unused) {
                AVLog.a(4, "LiveCoreImpl", "reportLiveCoreError:", null, "LiveStream.reportLiveCoreError", 10000);
            }
        }
    }
}
