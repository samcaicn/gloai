package com.ss.avframework.livestreamv2.c.b.d;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.avframework.livestreamv2.c.b.e.a;
import com.ss.avframework.livestreamv2.c.b.f;
import com.ss.avframework.livestreamv2.c.b.g;
import com.ss.avframework.livestreamv2.c.j;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* compiled from: RtcClientStreamMixer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b extends e {
    protected static HandlerThread a;
    public static Handler b;

    /* renamed from: e, reason: collision with root package name */
    private com.ss.bytertc.engine.e f572e;

    /* renamed from: g, reason: collision with root package name */
    private d f574g;
    private f h;
    private com.ss.avframework.livestreamv2.c.b.e.b i;
    private j j;
    private com.ss.avframework.livestreamv2.d k;
    private com.ss.avframework.livestreamv2.d l;
    private VideoMixer.VideoMixerDescription m;
    private com.ss.avframework.livestreamv2.c n;
    private com.ss.avframework.livestreamv2.c o;
    private com.ss.avframework.livestreamv2.c.b.a t;
    private g u;
    private com.ss.bytertc.engine.e.d v;

    /* renamed from: f, reason: collision with root package name */
    private final String f573f = "RtcClientStreamMixer";
    private boolean p = false;
    private boolean q = false;
    private int r = 44100;
    private int s = 2;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(com.ss.bytertc.engine.e eVar, d dVar) {
        this.f572e = eVar;
        this.f574g = dVar;
        this.h = dVar.c();
        this.i = this.f574g.a();
        f fVar = this.h;
        if (fVar != null) {
            this.j = fVar.a();
        }
        HandlerThread handlerThread = new HandlerThread("InteractMixThread");
        a = handlerThread;
        handlerThread.start();
        b = new Handler(a.getLooper());
        this.t = this.f574g.j();
        this.u = this.f574g.d();
        this.v = this.f574g.e();
        this.f582d = a.g.RTC_CLIENT_MIX;
        this.t = this.f574g.j();
        this.u = this.f574g.d();
        this.v = this.f574g.e();
    }

    @Override // com.ss.avframework.livestreamv2.c.b.d.e
    public void a(com.ss.bytertc.engine.live.b bVar) {
        super.a(bVar);
        bVar.a(1);
        a.f r = this.i.r();
        this.s = r.k();
        this.r = r.j();
        AVLog.f("RtcClientStreamMixer", "LiveTranscoding " + bVar.d().toString());
        this.f572e.a(bVar, new com.ss.bytertc.engine.live.a() { // from class: com.ss.avframework.livestreamv2.c.b.d.b.1
        });
    }

    @Override // com.ss.avframework.livestreamv2.c.b.d.e
    public void a() {
        this.f572e.b();
        Handler handler = b;
        if (handler != null && handler.getLooper() != null) {
            b.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.c.b.d.b.2
                @Override // java.lang.Runnable
                public void run() {
                    b.this.c = false;
                    b.this.p = false;
                    if (b.this.o != null) {
                        b.this.o.a();
                        b.this.j.b(b.this.o.c());
                    }
                    if (b.this.l != null) {
                        b.this.l.a();
                        b.this.j.a(b.this.l.e());
                    }
                    if (b.this.n != null) {
                        b.this.n.e();
                    }
                    if (b.this.k != null) {
                        b.this.k.g();
                    }
                    if (b.this.l != null) {
                        b.this.l.a(b.this.m);
                    }
                }
            });
        }
        b = null;
        HandlerThread handlerThread = a;
        a = null;
        if (handlerThread != null) {
            if (Build.VERSION.SDK_INT >= 18) {
                try {
                    handlerThread.quitSafely();
                    return;
                } catch (Throwable unused) {
                    handlerThread.quit();
                    return;
                }
            }
            handlerThread.quit();
        }
    }

    @Override // com.ss.avframework.livestreamv2.c.b.d.e
    public void a(List<com.ss.avframework.livestreamv2.c.b.e.c> list, String str, boolean z) {
        com.ss.bytertc.engine.live.b a2;
        List<com.ss.avframework.livestreamv2.c.b.e.c> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        com.ss.avframework.livestreamv2.c.b.e.b a3 = this.f574g.a();
        JSONObject b2 = this.f574g.b();
        if (a3.f() != a.d.ANCHOR || a3.q() != a.g.RTC_CLIENT_MIX || TextUtils.isEmpty(a3.r().n()) || (a2 = this.f574g.a(false)) == null) {
            return;
        }
        AVLog.a(list2, str);
        this.f574g.a(list2, a2);
        AVLog.a("RtcClientStreamMixer", str != null ? str : "");
        a2.c().a(str);
        if (b2 != null && !TextUtils.isEmpty(a3.r().n())) {
            Matcher matcher = Pattern.compile("stream-[0-9]+([0-9]{5})").matcher(a3.r().n());
            if (matcher.find()) {
                try {
                    b2.put("streamName", matcher.group());
                    a2.a(b2);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        a(str);
        b(a2);
    }

    @Override // com.ss.avframework.livestreamv2.c.b.d.e
    public void b(com.ss.bytertc.engine.live.b bVar) {
        bVar.a(1);
        this.f572e.a(bVar);
    }

    private void a(String str) {
        try {
            j a2 = this.h.a();
            if (a2 == null) {
                return;
            }
            if (this.t.s) {
                AVLog.h("RtcClientStreamMixer", "Interact sei already cleared, don't add again!");
                return;
            }
            if (this.i.o()) {
                a2.a("app_data", str != null ? str : "", 1, false, false);
                a2.a("ts", Long.valueOf(System.currentTimeMillis()), 1, false, true);
            }
            if (this.i.r() != null) {
                a2.a("canvas", new JSONObject().put(DownloadFileUtils.MODE_WRITE, this.i.r().a()).put("h", this.i.r().b()).put("bgnd", this.i.r().i()), -1);
            }
            if (str == null) {
                str = "";
            }
            a2.a("app_data", str, -1);
            a2.a("source", "LiveCore_Android_MixStream_" + this.v.f968g, -1);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
