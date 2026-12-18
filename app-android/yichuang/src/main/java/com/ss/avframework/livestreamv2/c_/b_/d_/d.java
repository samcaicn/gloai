package com.ss.avframework.livestreamv2.c_.b_.d_;

import android.text.TextUtils;
import com.ss.avframework.livestreamv2.c_.b_;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.ss.avframework.livestreamv2.c_.b_.f_;
import com.ss.avframework.livestreamv2.c_.b_.g;
import com.ss.avframework.livestreamv2.sdkparams.o;
import com.ss.avframework.utils.AVLog;
import com.ss.bytertc.engine.live.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: StreamMixManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    private final String a;
    private com.ss.avframework.livestreamv2.c_.b_.e_.b b;
    private com.ss.bytertc.engine.e c;

    /* renamed from: d, reason: collision with root package name */
    private JSONObject f577d;

    /* renamed from: e, reason: collision with root package name */
    private com.ss.avframework.livestreamv2.c_.b_.f_.b f578e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f579f;

    /* renamed from: g, reason: collision with root package name */
    private com.ss.avframework.livestreamv2.c_.b_.f_.a f580g;
    private o h;
    private Runnable i;
    private com.ss.bytertc.engine.handler.a j;
    private com.ss.bytertc.engine.e_.d k;
    private com.ss.avframework.livestreamv2.c_.b_.a l;
    private e m;
    private a.g n;
    private g o;
    private f p;
    private String q;
    private b.e r;
    private boolean s;

    public d(com.ss.avframework.livestreamv2.c_.b_.a aVar, com.ss.avframework.livestreamv2.c_.b_.e_.b bVar, com.ss.bytertc.engine.e eVar, com.ss.avframework.livestreamv2.c_.b_.f_.b bVar2, com.ss.avframework.livestreamv2.c_.b_.f_.a aVar2, o oVar, com.ss.bytertc.engine.handler.a aVar3, com.ss.bytertc.engine.e_.d dVar, g gVar, b.e eVar2) {
        com.ss.avframework.livestreamv2.c_.b_.f_.a aVar4 = (com.ss.avframework.livestreamv2.c_.b_.f_.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.ss.avframework.livestreamv2.c_.b_.f_.a.class, "com.byted.broadcast.lite");
        b.e eVar3 = (b.e) ZeusTransformUtils.wrapperContextForParams(eVar2, b.e.class, "com.byted.broadcast.lite");
        this.a = "StreamMixManager";
        this.f579f = false;
        this.l = aVar;
        this.b = bVar;
        this.c = eVar;
        this.f578e = bVar2;
        this.f580g = aVar4;
        this.h = oVar;
        this.j = aVar3;
        this.k = dVar;
        this.o = gVar;
        this.p = gVar.d();
        this.r = eVar3;
        this.s = false;
        this.n = a.g.NONE;
        a(eVar, this.b);
    }

    private void a(com.ss.bytertc.engine.e eVar, com.ss.avframework.livestreamv2.c_.b_.e_.a aVar) {
        if (aVar.q() == a.g.SERVER_MIX) {
            this.m = new c(eVar, this);
        } else if (aVar.q() == a.g.RTC_CLIENT_MIX) {
            this.m = new b(eVar, this);
        } else if (aVar.q() == a.g.CLIENT_MIX) {
            this.m = new a(eVar, this);
        }
    }

    public com.ss.avframework.livestreamv2.c_.b_.e_.b a() {
        return this.b;
    }

    public JSONObject b() {
        return this.f577d;
    }

    public f c() {
        return this.p;
    }

    public g d() {
        return this.o;
    }

    public com.ss.bytertc.engine.e_.d e() {
        return this.k;
    }

    public void f() {
        com.ss.bytertc.engine.e_.d k;
        com.ss.bytertc.engine.live.b a = a(true);
        if (a == null) {
            if (this.b.f() == a.d.ANCHOR && this.b.q() == a.g.SERVER_MIX) {
                if (this.b.r() == null) {
                    AVLog.h("StreamMixManager", "Fail to init LiveTranscoding: MixStreamConfig is null");
                    return;
                }
                if (TextUtils.isEmpty(this.b.r().n())) {
                    AVLog.h("StreamMixManager", "Fail to init LiveTranscoding: stream url is " + this.b.r().n());
                    return;
                }
                AVLog.h("StreamMixManager", "Fail to init LiveTranscoding: unknown reason");
                return;
            }
            return;
        }
        b.g E = this.b.E();
        if (E == null) {
            String str = "InteractConfig.getStreamMixer is null: interact mode " + this.b.g() + ", character " + this.b.f() + ", mix type " + this.b.q() + ". Create client stack: " + this.b.G();
            AVLog.h("StreamMixManager", str);
            AVLog.b(6, "StreamMixManager", str, null);
            return;
        }
        int a2 = this.b.r().a();
        int b = this.b.r().b();
        List<com.ss.avframework.livestreamv2.c_.b_.e_.c> n = this.l.n();
        com.ss.avframework.livestreamv2.c_.b_.a aVar = this.l;
        if (aVar != null && aVar.k() != null && this.l.k().k() != null && (k = this.l.k().k()) != null && k.f965d != null) {
            String str2 = this.l.k().k().f965d;
            this.q = str2;
            a.b(str2);
        }
        String a3 = E.a(a2, b, n);
        a(n, a);
        a.c().a(a3);
        if (this.f577d != null && !TextUtils.isEmpty(this.b.r().n())) {
            Matcher matcher = Pattern.compile("stream-[0-9]+([0-9]{5})").matcher(this.b.r().n());
            if (matcher.find()) {
                try {
                    this.f577d.put("streamName", matcher.group());
                    a.a(this.f577d);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            this.f577d = null;
        }
        this.f579f = true;
        a(a);
        a.a((JSONObject) null);
        com.ss.avframework.livestreamv2.c_.b_.f_.b bVar = this.f578e;
        if (bVar != null) {
            bVar.b("enableLiveTranscoding", "" + this + a.toString());
        }
    }

    public void a(com.ss.bytertc.engine.live.b bVar) {
        e eVar = this.m;
        if (eVar != null) {
            eVar.a(bVar);
        }
    }

    public void g() {
        e eVar = this.m;
        if (eVar != null) {
            eVar.a();
        }
        this.f579f = false;
        com.ss.avframework.livestreamv2.c_.b_.f_.b bVar = this.f578e;
        if (bVar != null) {
            bVar.b("disableLiveTranscoding", "" + this);
        }
    }

    public void h() {
        if (this.b.f() == a.d.ANCHOR) {
            if (this.b.q() == a.g.SERVER_MIX || this.b.q() == a.g.RTC_CLIENT_MIX) {
                this.c.b();
                com.ss.avframework.livestreamv2.c_.b_.f_.b bVar = this.f578e;
                if (bVar != null) {
                    bVar.b("disableLiveTranscoding", "" + this);
                }
            }
        }
    }

    public com.ss.bytertc.engine.live.b a(boolean z) {
        if ((this.b.q() != a.g.SERVER_MIX && this.b.q() != a.g.RTC_CLIENT_MIX) || this.b.f() != a.d.ANCHOR || this.b.r() == null || TextUtils.isEmpty(this.b.r().n())) {
            return null;
        }
        a.f r = this.b.r();
        com.ss.bytertc.engine.live.b e2 = com.ss.bytertc.engine.live.b.e();
        e2.a().c(r.c()).a(r.d()).d(r.a()).e(r.b()).a(r.f() == a.j.BYTEVC1 ? "ByteVC1" : "H264").b((int) (r.e() * r.d()));
        e2.b().c(r.k()).b(r.j()).a(r.m() == a.EnumC0030a.HE ? b.a.AAC_PROFILE_HEV1 : b.a.AAC_PROFILE_LC).a(r.l());
        if (z) {
            r.p();
        }
        e2.a(r.n());
        b.c a = new b.c.a().a();
        a.b(String.format("#%06x", Integer.valueOf(r.h())));
        e2.a(a);
        return e2;
    }

    private b.c.C0047b a(String str, double d2, double d3, double d4, double d5, int i, double d6) {
        b.c.C0047b c0047b = new b.c.C0047b();
        c0047b.a(str).a(d2, d3).b(d4, d5).a(i).a(d6);
        if (str.equals(this.k.f967f)) {
            c0047b.a(true);
        }
        if (!TextUtils.isEmpty(this.q)) {
            c0047b.b(this.q);
        }
        return c0047b;
    }

    public void a(List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list, com.ss.bytertc.engine.live.b bVar) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        b.c c = bVar.c();
        b.c.a aVar = new b.c.a();
        aVar.b(c.b()).a(c.a());
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            com.ss.avframework.livestreamv2.c_.b_.e_.c cVar = (com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(it.next(), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite");
            if (!TextUtils.isEmpty(cVar.b())) {
                b.c.C0047b a = a(cVar.b(), cVar.d(), cVar.e(), cVar.f(), cVar.g(), cVar.i(), cVar.m() ? 0.0d : 1.0d);
                a.b(cVar.l() ? 2 : 0).c(1);
                aVar.a(a);
            }
        }
        bVar.a(aVar.a());
    }

    public String a(List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        JSONArray jSONArray = new JSONArray();
        if (list2 != null) {
            try {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    com.ss.avframework.livestreamv2.c_.b_.e_.c cVar = (com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(it.next(), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite");
                    if (cVar != null) {
                        jSONArray.put(new JSONObject().put("uid", cVar.b()).put("left", cVar.d()).put("top", cVar.e()).put("width", cVar.f()).put("height", cVar.g()).put("zOrder", cVar.i()).put("mute", cVar.l()));
                    }
                }
            } catch (JSONException e2) {
                AVLog.h("StreamMixManager", "create layout json message happen exception: " + e2);
                return null;
            }
        }
        return jSONArray.toString();
    }

    public boolean i() {
        return this.f579f;
    }

    public void a(JSONObject jSONObject) {
        this.f577d = jSONObject;
    }

    public void a(a.g gVar) {
        if (gVar == a.g.CLIENT_MIX) {
            this.m = new a(this.c, this);
        } else if (gVar == a.g.SERVER_MIX) {
            this.m = new c(this.c, this);
        } else if (gVar == a.g.RTC_CLIENT_MIX) {
            this.m = new b(this.c, this);
        }
    }

    public void a(Runnable runnable) {
        this.i = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
    }

    public void b(a.g gVar) {
        if (gVar == this.b.q()) {
            return;
        }
        g();
        this.b.a(gVar);
        this.l.a(this.b);
        e eVar = this.m;
        if (eVar != null) {
            this.n = eVar.f582d;
        }
        a(this.b.q());
        if (gVar == a.g.SERVER_MIX) {
            this.s = true;
            f();
            this.f578e.a(0);
        } else if (gVar != a.g.CLIENT_MIX && gVar == a.g.RTC_CLIENT_MIX) {
            f();
            this.f578e.a(0);
        }
    }

    public boolean a(boolean z, List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list) {
        List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        AVLog.a(new Object[0]);
        if (this.b.f() == a.d.ANCHOR && this.b.q() != a.g.NONE && this.b.E() != null) {
            String a = this.b.E().a(this.b.r().a(), this.b.r().b(), list2);
            if (list2 != null && !list2.isEmpty()) {
                if (com.ss.avframework.livestreamv2.c_.b_.g.a.b() != null) {
                    com.ss.avframework.livestreamv2.c_.b_.g.a.a(new Runnable(this, list2, a, z) { // from class: com.ss.avframework.livestreamv2.c_.b_.d_.d.1
                        final /* synthetic */ List a;
                        final /* synthetic */ String b;
                        final /* synthetic */ boolean c;

                        /* renamed from: d, reason: collision with root package name */
                        final /* synthetic */ d f581d;

                        {
                            List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
                            this.f581d = this;
                            this.a = list3;
                            this.b = a;
                            this.c = z;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            if (this.f581d.m != null) {
                                this.f581d.m.a(this.a, this.b, this.c);
                            }
                        }
                    });
                }
                com.ss.avframework.livestreamv2.c_.b_.f_.b bVar = this.f578e;
                if (bVar == null) {
                    return true;
                }
                bVar.a(a(list2));
                return true;
            }
        }
        return false;
    }

    public com.ss.avframework.livestreamv2.c_.b_.a j() {
        return this.l;
    }
}
