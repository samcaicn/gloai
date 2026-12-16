package com.ss.avframework.livestreamv2.c.b.d;

import android.text.TextUtils;
import com.ss.avframework.livestreamv2.c.b.e.a;
import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* compiled from: ServerStreamMixer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c extends e {
    private com.ss.bytertc.engine.e a;
    private final String b = "ServerStreamMixer";

    /* renamed from: e, reason: collision with root package name */
    private d f575e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(com.ss.bytertc.engine.e eVar, d dVar) {
        this.a = eVar;
        this.f575e = dVar;
        this.f582d = a.g.SERVER_MIX;
    }

    @Override // com.ss.avframework.livestreamv2.c.b.d.e
    public void a(com.ss.bytertc.engine.live.b bVar) {
        super.a(bVar);
        this.a.a(bVar, new com.ss.bytertc.engine.live.a() { // from class: com.ss.avframework.livestreamv2.c.b.d.c.1
        });
    }

    @Override // com.ss.avframework.livestreamv2.c.b.d.e
    public void a() {
        super.a();
        this.a.b();
    }

    @Override // com.ss.avframework.livestreamv2.c.b.d.e
    public void a(List<com.ss.avframework.livestreamv2.c.b.e.c> list, String str, boolean z) {
        List<com.ss.avframework.livestreamv2.c.b.e.c> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        com.ss.avframework.livestreamv2.c.b.e.b a = this.f575e.a();
        JSONObject b = this.f575e.b();
        if (a.f() == a.d.ANCHOR && a.q() == a.g.SERVER_MIX && !TextUtils.isEmpty(a.r().n())) {
            if (a.a() != null && Thread.currentThread() != a.a().getLooper().getThread()) {
                a.a().post(new Runnable(this, list2, str, z) { // from class: com.ss.avframework.livestreamv2.c.b.d.c.2
                    final /* synthetic */ List a;
                    final /* synthetic */ String b;
                    final /* synthetic */ boolean c;

                    /* renamed from: d, reason: collision with root package name */
                    final /* synthetic */ c f576d;

                    {
                        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
                        this.f576d = this;
                        this.a = list3;
                        this.b = str;
                        this.c = z;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f576d.a(this.a, this.b, this.c);
                    }
                });
                return;
            }
            com.ss.bytertc.engine.live.b a2 = this.f575e.a(false);
            if (a2 == null) {
                return;
            }
            AVLog.a(list2, str);
            this.f575e.a(list2, a2);
            AVLog.a("ServerStreamMixer", str != null ? str : "");
            a2.c().a(str);
            if (b != null && !TextUtils.isEmpty(a.r().n())) {
                Matcher matcher = Pattern.compile("stream-[0-9]+([0-9]{5})").matcher(a.r().n());
                if (matcher.find()) {
                    try {
                        b.put("streamName", matcher.group());
                        a2.a(b);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
            b(a2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.c.b.d.e
    public void b(com.ss.bytertc.engine.live.b bVar) {
        this.a.a(bVar);
    }
}
