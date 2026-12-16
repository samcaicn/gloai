package com.ss.avframework.livestreamv2.c.b.d;

import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.avframework.livestreamv2.c.b.e.a;
import com.ss.avframework.livestreamv2.c.b.f;
import com.ss.avframework.livestreamv2.c.b.g;
import com.ss.avframework.livestreamv2.c.b.k;
import com.ss.avframework.livestreamv2.c.j;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: ClientStreamMixer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends e {
    private com.ss.bytertc.engine.e b;

    /* renamed from: f, reason: collision with root package name */
    private d f570f;

    /* renamed from: g, reason: collision with root package name */
    private f f571g;
    private com.ss.avframework.livestreamv2.c.b.e.b h;
    private com.ss.avframework.livestreamv2.c.b.a i;
    private g j;
    private com.ss.bytertc.engine.e.d k;
    private int l;

    /* renamed from: e, reason: collision with root package name */
    private final String f569e = "ClientStreamMixer";
    protected VideoMixer.VideoMixerDescription a = null;

    @Override // com.ss.avframework.livestreamv2.c.b.d.e
    public void b(com.ss.bytertc.engine.live.b bVar) {
    }

    public a(com.ss.bytertc.engine.e eVar, d dVar) {
        this.b = eVar;
        this.f570f = dVar;
        this.f582d = a.g.CLIENT_MIX;
        this.f571g = this.f570f.c();
        this.h = this.f570f.a();
        this.i = this.f570f.j();
        this.j = this.f570f.d();
        this.k = this.f570f.e();
    }

    @Override // com.ss.avframework.livestreamv2.c.b.d.e
    public void a(com.ss.bytertc.engine.live.b bVar) {
        super.a(bVar);
    }

    @Override // com.ss.avframework.livestreamv2.c.b.d.e
    public void a() {
        super.a();
    }

    @Override // com.ss.avframework.livestreamv2.c.b.d.e
    public void a(List<com.ss.avframework.livestreamv2.c.b.e.c> list, final String str, final boolean z) {
        boolean z2;
        VideoMixer.VideoMixerDescription f2;
        final List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        j a = this.f571g.a();
        if (this.h.f() != a.d.ANCHOR || this.h.q() != a.g.CLIENT_MIX || a == null || com.ss.avframework.livestreamv2.c.b.g.a.b() == null) {
            return;
        }
        if (com.ss.avframework.livestreamv2.c.b.g.a.b() != null && Thread.currentThread() != com.ss.avframework.livestreamv2.c.b.g.a.b().getLooper().getThread()) {
            com.ss.avframework.livestreamv2.c.b.g.a.a(new Runnable() { // from class: com.ss.avframework.livestreamv2.c.b.d.-$$Lambda$a$sUQ7UxJE9S0DPFI3dW2XANBbZrs
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.b(list2, str, z);
                }
            });
            return;
        }
        if (this.i.b || this.i.a) {
            AVLog.h("ClientStreamMixer", "don't need invalidateSei after stopped");
            return;
        }
        AVLog.a(list2, str);
        a(str);
        if (z) {
            if (this.j != null) {
                if (((this.l <= 1 && list2.size() > 1) || (this.l > 1 && list2.size() <= 1)) && this.f571g.a() != null) {
                    this.f571g.a().h();
                }
                this.l = list2.size();
            }
            com.ss.avframework.livestreamv2.d dVar = null;
            Iterator it = list2.iterator();
            boolean z3 = false;
            while (it.hasNext()) {
                com.ss.avframework.livestreamv2.c.b.e.c cVar = (com.ss.avframework.livestreamv2.c.b.e.c) ZeusTransformUtils.preCheckCast(it.next(), com.ss.avframework.livestreamv2.c.b.e.c.class, "com.byted.broadcast.lite");
                if (cVar.b().equals(this.i.r)) {
                    dVar = a.n();
                    z3 = true;
                    z2 = true;
                } else {
                    com.ss.avframework.livestreamv2.c.b.j a2 = ((k) ZeusTransformUtils.preCheckCast(this.i.m(), k.class, "com.byted.broadcast.lite")).a(cVar.b());
                    if (a2 != null) {
                        dVar = a2.b();
                    }
                    z2 = false;
                }
                if (dVar != null && (f2 = dVar.f()) != null) {
                    f2.a = (float) cVar.d();
                    f2.b = (float) cVar.e();
                    f2.c = f2.a + ((float) cVar.f());
                    f2.f879d = f2.b + ((float) cVar.g());
                    f2.f880e = cVar.i();
                    f2.b(2);
                    f2.a(!cVar.m());
                    dVar.a(f2);
                    if (z2) {
                        this.a = f2;
                    }
                }
            }
            if (z3) {
                return;
            }
            AVLog.h("ClientStreamMixer", "Didn't find my region.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(List list, String str, boolean z) {
        a((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), str, z);
    }

    private void a(String str) {
        try {
            j a = this.f571g.a();
            if (a == null) {
                return;
            }
            if (this.i.s) {
                AVLog.h("ClientStreamMixer", "Interact sei already cleared, don't add again!");
                return;
            }
            if (this.h.o()) {
                a.a("app_data", str != null ? str : "", 1, false, false);
                a.a("ts", Long.valueOf(System.currentTimeMillis()), 1, false, true);
            }
            if (this.h.r() != null) {
                a.a("canvas", new JSONObject().put(DownloadFileUtils.MODE_WRITE, this.h.r().a()).put("h", this.h.r().b()).put("bgnd", this.h.r().i()), -1);
            }
            if (str == null) {
                str = "";
            }
            a.a("app_data", str, -1);
            a.a("source", "LiveCore_Android_MixStream_" + this.k.f968g, -1);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
