package com.bytedance.ies.web.jsbridge2;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: JsBridge2IESSupport.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class z implements com.bytedance.ies.web.a.e, v {
    private final b a;
    private final com.bytedance.ies.web.a.a b;
    private final y c;
    private final ac d;
    private final Map<String, d> e = new ConcurrentHashMap();
    private final Set<String> f;

    public static z a(WebView webView, y yVar) {
        return new z(webView, yVar);
    }

    private z(WebView webView, y yVar) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.f = copyOnWriteArraySet;
        this.c = yVar;
        b d = yVar.d();
        this.a = d;
        this.b = com.bytedance.ies.web.a.a.a(webView).a();
        if (ZeusTransformUtils.instanceOf(d, al.class)) {
            this.d = new ac((al) ZeusTransformUtils.preCheckCast(d, al.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), copyOnWriteArraySet);
        } else {
            this.d = null;
        }
    }

    public z a(WebViewClient webViewClient) {
        this.b.a(webViewClient);
        return this;
    }

    public z a(WebChromeClient webChromeClient) {
        this.b.a(webChromeClient);
        return this;
    }

    @Deprecated
    public z a(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b.b(list2);
        this.a.k.a().b(list2);
        Iterator<String> it = list2.iterator();
        while (it.hasNext()) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(this.e.get((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (dVar != null) {
                dVar.a = ah.PUBLIC;
            }
        }
        return this;
    }

    @Deprecated
    public z b(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b.a(list2);
        this.a.k.a().a(list2);
        return this;
    }

    public z c(String str) {
        this.b.a(str);
        return this;
    }

    @Deprecated
    public z a(String str, com.bytedance.ies.web.a.d dVar) {
        com.bytedance.ies.web.a.d dVar2 = (com.bytedance.ies.web.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.ies.web.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ac acVar = this.d;
        if (acVar != null) {
            this.b.a(str, acVar);
        }
        p pVar = new p(dVar2);
        this.a.k.a(str, (d) pVar);
        this.e.put(str, pVar);
        return this;
    }

    @Deprecated
    public com.bytedance.ies.web.a.a a() {
        return this.b;
    }

    public void b() {
        this.b.f();
    }

    @Override // com.bytedance.ies.web.jsbridge2.v
    public void a(String str) {
        this.f.remove(str);
        ac acVar = this.d;
        if (acVar != null) {
            this.b.a(str, acVar);
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.v
    public void b(String str) {
        this.f.add(str);
        this.e.remove(str);
    }

    @Override // com.bytedance.ies.web.jsbridge2.v
    public void a(v vVar) {
        v vVar2 = (v) ZeusTransformUtils.wrapperContextForParams(vVar, v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(vVar2, z.class)) {
            z zVar = (z) ZeusTransformUtils.preCheckCast(vVar2, z.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.e.putAll(zVar.e);
            this.f.addAll(zVar.f);
        }
    }
}
