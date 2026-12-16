package com.lynx.tasm;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.f;
import com.lynx.tasm.n;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.xml.transform.Transformer;

/* compiled from: LynxViewClientGroup.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class o extends n {
    private CopyOnWriteArrayList<n> a = new CopyOnWriteArrayList<>();

    public void a(n nVar) {
        if (this.a.contains(nVar)) {
            return;
        }
        this.a.add(nVar);
    }

    public void b(n nVar) {
        this.a.remove(nVar);
    }

    @Override // com.lynx.tasm.n
    public void a(String str) {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str);
        }
    }

    @Override // com.lynx.tasm.n
    public void a() {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }
    }

    @Override // com.lynx.tasm.n
    public void a(h hVar) {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(hVar);
        }
    }

    @Override // com.lynx.tasm.n
    public void b(String str) {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(str);
        }
    }

    @Override // com.lynx.tasm.n
    public void b() {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
    }

    @Override // com.lynx.tasm.n
    public void d() {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d();
        }
    }

    @Override // com.lynx.tasm.n
    public void f() {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f();
        }
    }

    @Override // com.lynx.tasm.n
    public void d(String str) {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d(str);
        }
    }

    @Override // com.lynx.tasm.n
    public void c(j jVar) {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(jVar);
        }
    }

    @Override // com.lynx.tasm.n
    public void d(j jVar) {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d(jVar);
        }
    }

    @Override // com.lynx.tasm.n
    public void a(j jVar) {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(jVar);
        }
    }

    @Override // com.lynx.tasm.n
    public void b(j jVar) {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(jVar);
        }
    }

    @Override // com.lynx.tasm.n
    public void c() {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
        }
    }

    @Override // com.lynx.tasm.n
    public void a(LynxPerfMetric lynxPerfMetric) {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(lynxPerfMetric);
        }
    }

    @Override // com.lynx.tasm.n
    public void b(LynxPerfMetric lynxPerfMetric) {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(lynxPerfMetric);
        }
    }

    @Override // com.lynx.tasm.n
    public void a(HashMap<String, Object> hashMap) {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(hashMap);
        }
    }

    @Override // com.lynx.tasm.n
    public void a(Set<String> set) {
        Set<String> set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(set2);
        }
    }

    @Override // com.lynx.tasm.n
    public void g() {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g();
        }
    }

    @Override // com.lynx.tasm.n, com.lynx.tasm.behavior.f
    public String c(String str) {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            String c = ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(str);
            if (c != null) {
                return c;
            }
        }
        return null;
    }

    @Override // com.lynx.tasm.n, com.lynx.tasm.behavior.f
    public void a(Context context, String str, String str2, float f, float f2, Transformer transformer, f.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        f.a aVar2 = (f.a) ZeusTransformUtils.wrapperContextForParams(aVar, f.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(context2, str, str2, f, f2, transformer, aVar2);
        }
    }

    @Override // com.lynx.tasm.n
    public void e() {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e();
        }
    }

    @Override // com.lynx.tasm.n
    public void a(String str, String str2, int i) {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str, str2, i);
        }
    }

    @Override // com.lynx.tasm.n
    public void a(Map<String, Object> map) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(map2);
        }
    }

    @Override // com.lynx.tasm.n
    public void h() {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).h();
        }
    }

    @Override // com.lynx.tasm.n
    public void a(n.b bVar) {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(bVar);
        }
    }

    @Override // com.lynx.tasm.n
    public void b(n.b bVar) {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(bVar);
        }
    }

    @Override // com.lynx.tasm.n
    public void c(n.b bVar) {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(bVar);
        }
    }

    @Override // com.lynx.tasm.n
    public void a(n.a aVar) {
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(aVar);
        }
    }

    @Override // com.lynx.tasm.n
    public void a(Map<String, Object> map, Map<String, Long> map2, String str) {
        Map<String, Object> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, Long> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(map3, map4, str);
        }
    }

    @Override // com.lynx.tasm.n
    public void b(Map<String, Object> map) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<n> it = this.a.iterator();
        while (it.hasNext()) {
            ((n) ZeusTransformUtils.preCheckCast(it.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(map2);
        }
    }
}
