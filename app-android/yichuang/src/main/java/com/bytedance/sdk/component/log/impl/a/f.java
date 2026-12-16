package com.bytedance.sdk.component.log.impl.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.log.impl.a.b.g;
import com.bytedance.sdk.component.log.impl.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Queue;

/* compiled from: RealTimeMemoryCacheStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f implements d {
    e a;
    private com.bytedance.sdk.component.log.impl.a.b.e b;
    private com.bytedance.sdk.component.log.impl.a.b.a c;
    private com.bytedance.sdk.component.log.impl.a.b.b d;
    private g e;
    private com.bytedance.sdk.component.log.impl.a.b.c f;
    private com.bytedance.sdk.component.log.impl.a.b.f g;
    private com.bytedance.sdk.component.log.impl.c.b.a h;
    private com.bytedance.sdk.component.log.impl.c.b.a i;
    private com.bytedance.sdk.component.log.impl.c.b.a j;
    private com.bytedance.sdk.component.log.impl.c.b.a k;
    private com.bytedance.sdk.component.log.impl.c.b.a l;
    private com.bytedance.sdk.component.log.impl.c.b.a m;
    private Queue<String> n;

    public f(Queue<String> queue) {
        Queue<String> queue2 = (Queue) ZeusTransformUtils.wrapperContextForParams(queue, Queue.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.n = queue2;
        this.a = i.d().b();
        if (com.bytedance.sdk.component.log.impl.core.a.a()) {
            com.bytedance.sdk.component.log.impl.c.b.a h = i.d().h();
            this.h = h;
            this.b = new com.bytedance.sdk.component.log.impl.a.b.e(h, queue2);
        }
        if (com.bytedance.sdk.component.log.impl.core.a.b()) {
            com.bytedance.sdk.component.log.impl.c.b.a i = i.d().i();
            this.i = i;
            this.c = new com.bytedance.sdk.component.log.impl.a.b.a(i, queue2);
        }
        if (com.bytedance.sdk.component.log.impl.core.a.e()) {
            com.bytedance.sdk.component.log.impl.c.b.a i2 = i.d().i();
            this.j = i2;
            this.d = new com.bytedance.sdk.component.log.impl.a.b.b(i2, queue2);
        }
        if (com.bytedance.sdk.component.log.impl.core.a.c()) {
            com.bytedance.sdk.component.log.impl.c.b.a i3 = i.d().i();
            this.k = i3;
            this.e = new g(i3, queue2);
        }
        if (com.bytedance.sdk.component.log.impl.core.a.d()) {
            com.bytedance.sdk.component.log.impl.c.b.a j = i.d().j();
            this.l = j;
            this.f = new com.bytedance.sdk.component.log.impl.a.b.c(j, queue2);
        }
        if (com.bytedance.sdk.component.log.impl.core.a.f()) {
            com.bytedance.sdk.component.log.impl.c.b.a k = i.d().k();
            this.m = k;
            this.g = new com.bytedance.sdk.component.log.impl.a.b.f(k, queue2);
        }
    }

    @Override // com.bytedance.sdk.component.log.impl.a.d
    public void a(com.bytedance.sdk.component.log.impl.c.a aVar, int i) {
        com.bytedance.sdk.component.log.impl.c.a aVar2 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            byte d = aVar2.d();
            byte e = aVar2.e();
            if (d == 0 && e == 1 && com.bytedance.sdk.component.log.impl.core.a.a()) {
                this.b.a(aVar2);
            } else if (d == 0 && e == 2 && com.bytedance.sdk.component.log.impl.core.a.b()) {
                this.c.a(aVar2);
            } else if (d == 3 && e == 2 && com.bytedance.sdk.component.log.impl.core.a.e()) {
                this.d.a(aVar2);
            } else if (d == 1 && e == 2 && com.bytedance.sdk.component.log.impl.core.a.c()) {
                this.e.a(aVar2);
            } else if (d == 1 && e == 3 && com.bytedance.sdk.component.log.impl.core.a.d()) {
                this.f.a(aVar2);
            } else if (d == 2 && e == 3 && com.bytedance.sdk.component.log.impl.core.a.f()) {
                this.g.a(aVar2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.component.log.impl.a.d
    public void a(int i, List<com.bytedance.sdk.component.log.impl.c.a> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || list2.size() == 0 || list2.get(0) == null) {
            return;
        }
        com.bytedance.sdk.component.log.impl.c.a aVar = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(list2.get(0), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        byte e = aVar.e();
        byte d = aVar.d();
        if (d == 0 && e == 1 && com.bytedance.sdk.component.log.impl.core.a.a()) {
            this.b.a(i, list2);
            return;
        }
        if (d == 0 && e == 2 && com.bytedance.sdk.component.log.impl.core.a.b()) {
            this.c.a(i, list2);
            return;
        }
        if (d == 3 && e == 2 && com.bytedance.sdk.component.log.impl.core.a.e()) {
            this.d.a(i, list2);
            return;
        }
        if (d == 1 && e == 2 && com.bytedance.sdk.component.log.impl.core.a.c()) {
            this.e.a(i, list2);
            return;
        }
        if (d == 1 && e == 3 && com.bytedance.sdk.component.log.impl.core.a.d()) {
            this.f.a(i, list2);
        } else if (d == 2 && e == 3 && com.bytedance.sdk.component.log.impl.core.a.f()) {
            this.g.a(i, list2);
        }
    }

    @Override // com.bytedance.sdk.component.log.impl.a.d
    public List<com.bytedance.sdk.component.log.impl.c.a> a(int i, int i2) {
        List<com.bytedance.sdk.component.log.impl.c.a> a;
        List<com.bytedance.sdk.component.log.impl.c.a> a2;
        List<com.bytedance.sdk.component.log.impl.c.a> a3;
        List<com.bytedance.sdk.component.log.impl.c.a> a4;
        List<com.bytedance.sdk.component.log.impl.c.a> a5;
        List<com.bytedance.sdk.component.log.impl.c.a> a6;
        if (com.bytedance.sdk.component.log.impl.core.a.a() && this.b.b(i, i2) && (a6 = this.b.a(i, i2)) != null && a6.size() != 0) {
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.r(), 1);
            return a6;
        }
        if (com.bytedance.sdk.component.log.impl.core.a.b() && this.c.b(i, i2) && (a5 = this.c.a(i, i2)) != null && a5.size() != 0) {
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.s(), 1);
            return a5;
        }
        if (com.bytedance.sdk.component.log.impl.core.a.e() && this.d.b(i, i2) && (a4 = this.d.a(i, i2)) != null && a4.size() != 0) {
            return a4;
        }
        if (com.bytedance.sdk.component.log.impl.core.a.c() && this.e.b(i, i2) && (a3 = this.e.a(i, i2)) != null && a3.size() != 0) {
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.t(), 1);
            return a3;
        }
        if (com.bytedance.sdk.component.log.impl.core.a.d() && this.f.b(i, i2) && (a2 = this.f.a(i, i2)) != null && a2.size() != 0) {
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.u(), 1);
            return a2;
        }
        if (!com.bytedance.sdk.component.log.impl.core.a.f() || !this.g.b(i, i2) || (a = this.g.a(i, i2)) == null || a.size() == 0) {
            return null;
        }
        return a;
    }

    @Override // com.bytedance.sdk.component.log.impl.a.d
    public boolean a(int i, boolean z) {
        com.bytedance.sdk.component.log.impl.a.b.f fVar;
        com.bytedance.sdk.component.log.impl.c.b.a aVar;
        com.bytedance.sdk.component.log.impl.a.b.c cVar;
        com.bytedance.sdk.component.log.impl.c.b.a aVar2;
        g gVar;
        com.bytedance.sdk.component.log.impl.c.b.a aVar3;
        com.bytedance.sdk.component.log.impl.a.b.b bVar;
        com.bytedance.sdk.component.log.impl.c.b.a aVar4;
        com.bytedance.sdk.component.log.impl.a.b.a aVar5;
        com.bytedance.sdk.component.log.impl.c.b.a aVar6;
        com.bytedance.sdk.component.log.impl.a.b.e eVar;
        com.bytedance.sdk.component.log.impl.c.b.a aVar7;
        return (com.bytedance.sdk.component.log.impl.core.a.a() && (eVar = this.b) != null && (aVar7 = this.h) != null && eVar.b(i, aVar7.a())) || (com.bytedance.sdk.component.log.impl.core.a.b() && (aVar5 = this.c) != null && (aVar6 = this.i) != null && aVar5.b(i, aVar6.a())) || ((com.bytedance.sdk.component.log.impl.core.a.e() && (bVar = this.d) != null && (aVar4 = this.j) != null && bVar.b(i, aVar4.a())) || ((com.bytedance.sdk.component.log.impl.core.a.c() && (gVar = this.e) != null && (aVar3 = this.k) != null && gVar.b(i, aVar3.a())) || ((com.bytedance.sdk.component.log.impl.core.a.d() && (cVar = this.f) != null && (aVar2 = this.l) != null && cVar.b(i, aVar2.a())) || (com.bytedance.sdk.component.log.impl.core.a.f() && (fVar = this.g) != null && (aVar = this.m) != null && fVar.b(i, aVar.a())))));
    }
}
