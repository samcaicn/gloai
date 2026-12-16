package com.bytedance.ies.web.jsbridge2;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.ies.web.jsbridge2.n;
import com.bytedance.ies.web.jsbridge2.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PermissionConfigRepository.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ag {
    private final Collection<String> a;
    private final Map<String, af> b;
    private final n c;
    private final Set<a> d;
    private final String e;
    private final Executor f;
    private final Handler g;
    private volatile boolean h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PermissionConfigRepository.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ag(n nVar) {
        n nVar2 = (n) ZeusTransformUtils.wrapperContextForParams(nVar, n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = new ConcurrentHashMap();
        this.d = new CopyOnWriteArraySet();
        this.g = new Handler(Looper.getMainLooper());
        this.h = false;
        this.c = nVar2;
        String g = nVar2.g();
        if (TextUtils.isEmpty(g)) {
            this.e = nVar2.a().b;
        } else {
            this.e = g;
        }
        this.f = nVar2.d();
        this.a = new LinkedList(nVar2.b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public af a(String str, List<TimeLineEvent> list) {
        List<TimeLineEvent> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!this.a.contains(str) && !TextUtils.equals(str, "host")) {
            TimeLineEvent.a.a().a(TimeLineEvent.b.n, str).a(TimeLineEvent.b.o, str).a(TimeLineEvent.b.al, list2);
            throw new IllegalArgumentException("Namespace: " + str + " not registered.");
        }
        return a(str, null, list2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(a aVar) {
        this.d.add((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(a aVar) {
        this.d.remove((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public boolean a() {
        if (y.e.c() == null || !((y.a) ZeusTransformUtils.preCheckCast(y.e.c(), y.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(aj.PERMISSION_CONFIG_DEFAULT_FETCHED)) {
            return this.h;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public n.c b() {
        n nVar = this.c;
        if (nVar != null) {
            return nVar.f();
        }
        return null;
    }

    private af a(String str, JSONObject jSONObject, List<TimeLineEvent> list) {
        List<TimeLineEvent> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        af afVar = (af) ZeusTransformUtils.preCheckCast(this.b.get(str), af.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TimeLineEvent.a a2 = TimeLineEvent.a.a().a(TimeLineEvent.b.n, str);
        if (afVar == null) {
            af afVar2 = new af(str, this.c.e(), this.c.c(), this.c.d(), jSONObject, list2);
            this.b.put(str, afVar2);
            a2.a(TimeLineEvent.b.ah, list2);
            return afVar2;
        }
        if (jSONObject == null) {
            return afVar;
        }
        afVar.update(jSONObject, list2);
        a2.a(TimeLineEvent.b.ai, list2);
        return afVar;
    }
}
