package com.bytedance.ies.web.jsbridge2;

import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: JsBridge2.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class y {
    private final b f;
    private final WebView g;
    private final l h;
    private final List<t> i;
    private v j;
    private volatile boolean k;
    static final ab<r> a = new ab<r>() { // from class: com.bytedance.ies.web.jsbridge2.y.1
        @Override // com.bytedance.ies.web.jsbridge2.ab
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public r b() {
            return k.a();
        }
    };
    static final ab<ag> b = new ab<ag>() { // from class: com.bytedance.ies.web.jsbridge2.y.2
        @Override // com.bytedance.ies.web.jsbridge2.ab
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ag b() {
            n b2 = k.b();
            if (b2 != null) {
                return new ag(b2);
            }
            return null;
        }
    };
    static ab<q> c = new ab<q>() { // from class: com.bytedance.ies.web.jsbridge2.y.3
        @Override // com.bytedance.ies.web.jsbridge2.ab
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public q b() {
            return k.d();
        }
    };
    private static final Object l = new Object();
    public static List<TimeLineEvent> d = new CopyOnWriteArrayList();
    static final ab<a> e = new ab<a>() { // from class: com.bytedance.ies.web.jsbridge2.y.4
        @Override // com.bytedance.ies.web.jsbridge2.ab
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return k.c();
        }
    };

    /* compiled from: JsBridge2.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        boolean a(aj ajVar);
    }

    public static l a(WebView webView) {
        return new l(webView);
    }

    public static l a(com.bytedance.ies.web.jsbridge2.a aVar) {
        return new l(aVar);
    }

    public <T> void a(String str, T t) {
        e();
        this.f.a(str, (String) t);
    }

    public y a(String str, f<?, ?> fVar) {
        return a(str, (String) null, fVar);
    }

    public y a(String str, String str2, f<?, ?> fVar) {
        e();
        this.f.k_.a(str, fVar);
        v vVar = this.j;
        if (vVar != null) {
            vVar.a(str);
        }
        return this;
    }

    public y a(String str, e.b bVar) {
        return a(str, (String) null, (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public y a(String str, String str2, e.b bVar) {
        e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        e();
        this.f.k_.a(str, bVar2);
        v vVar = this.j;
        if (vVar != null) {
            vVar.a(str);
        }
        return this;
    }

    public y a(String str, final y yVar) {
        v vVar;
        this.f.a(str, yVar.f.k);
        v vVar2 = this.j;
        if (vVar2 != null && (vVar = yVar.j) != null) {
            vVar2.a(vVar);
        }
        this.i.add(new t() { // from class: com.bytedance.ies.web.jsbridge2.y.5
            @Override // com.bytedance.ies.web.jsbridge2.t
            public void a() {
                yVar.b();
            }
        });
        return this;
    }

    public y a(String str) {
        return a(str, (String) null);
    }

    public y a(String str, String str2) {
        e();
        this.f.k_.a(str);
        v vVar = this.j;
        if (vVar != null) {
            vVar.b(str);
        }
        return this;
    }

    public y a(v vVar) {
        this.j = (v) ZeusTransformUtils.wrapperContextForParams(vVar, v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public WebView a() {
        return this.g;
    }

    public void b() {
        if (this.k) {
            return;
        }
        this.f.c();
        this.k = true;
        Iterator<t> it = this.i.iterator();
        while (it.hasNext()) {
            t tVar = (t) ZeusTransformUtils.preCheckCast(it.next(), t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (tVar != null) {
                tVar.a();
            }
        }
    }

    public boolean c() {
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(l lVar) {
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        this.k = false;
        this.h = lVar;
        TimeLineEvent.a a2 = TimeLineEvent.a.a().a(TimeLineEvent.b.u, Boolean.valueOf(lVar.i));
        String str = TimeLineEvent.b.F;
        ab<ag> abVar = b;
        a2.a(str, Boolean.valueOf(abVar.c() != null)).a(TimeLineEvent.b.ak, lVar.s);
        af a3 = (!lVar.i || abVar.c() == null) ? null : ((ag) ZeusTransformUtils.preCheckCast(abVar.c(), ag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(lVar.l, lVar.s);
        if (lVar.a != null) {
            this.f = new al();
        } else {
            this.f = lVar.c;
        }
        this.f.a(lVar, a3);
        this.g = lVar.a;
        arrayList.add(lVar.k);
        j.a(lVar.g);
        ai.a(lVar.h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b d() {
        return this.f;
    }

    private void e() {
        if (this.k) {
            j.a(new IllegalStateException("JsBridge2 is already released!!!"));
        }
    }
}
