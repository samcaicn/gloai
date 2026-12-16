package com.bytedance.sdk.component.log.impl.a;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.log.impl.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: DBCacheStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements d {
    private com.bytedance.sdk.component.log.impl.a.a.a.c a;
    private com.bytedance.sdk.component.log.impl.a.a.a.a b;
    private com.bytedance.sdk.component.log.impl.a.a.a.b c;
    private com.bytedance.sdk.component.log.impl.a.a.a.f d;
    private com.bytedance.sdk.component.log.impl.a.a.a.e e;
    private com.bytedance.sdk.component.log.impl.a.a.a.d f;
    private com.bytedance.sdk.component.log.impl.c.b.a g;
    private com.bytedance.sdk.component.log.impl.c.b.a h;
    private com.bytedance.sdk.component.log.impl.c.b.a i;
    private com.bytedance.sdk.component.log.impl.c.b.a j;
    private com.bytedance.sdk.component.log.impl.c.b.a k;
    private com.bytedance.sdk.component.log.impl.c.b.a l;

    public c() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.d().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (com.bytedance.sdk.component.log.impl.core.a.a()) {
            com.bytedance.sdk.component.log.impl.c.b.a h = i.d().h();
            this.g = h;
            this.a = new com.bytedance.sdk.component.log.impl.a.a.a.c(context, h);
        }
        if (com.bytedance.sdk.component.log.impl.core.a.b()) {
            com.bytedance.sdk.component.log.impl.c.b.a i = i.d().i();
            this.h = i;
            this.b = new com.bytedance.sdk.component.log.impl.a.a.a.a(context, i);
        }
        if (com.bytedance.sdk.component.log.impl.core.a.e()) {
            com.bytedance.sdk.component.log.impl.c.b.a i2 = i.d().i();
            this.i = i2;
            this.c = new com.bytedance.sdk.component.log.impl.a.a.a.b(context, i2);
        }
        if (com.bytedance.sdk.component.log.impl.core.a.c()) {
            com.bytedance.sdk.component.log.impl.c.b.a i3 = i.d().i();
            this.j = i3;
            this.d = new com.bytedance.sdk.component.log.impl.a.a.a.f(context, i3);
        }
        if (com.bytedance.sdk.component.log.impl.core.a.d()) {
            com.bytedance.sdk.component.log.impl.c.b.a j = i.d().j();
            this.k = j;
            this.e = new com.bytedance.sdk.component.log.impl.a.a.a.e(context, j);
        }
        if (com.bytedance.sdk.component.log.impl.core.a.f()) {
            com.bytedance.sdk.component.log.impl.c.b.a k = i.d().k();
            this.l = k;
            this.f = new com.bytedance.sdk.component.log.impl.a.a.a.d(context, k);
        }
    }

    @Override // com.bytedance.sdk.component.log.impl.a.d
    public void a(com.bytedance.sdk.component.log.impl.c.a aVar, int i) {
        com.bytedance.sdk.component.log.impl.c.a aVar2 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            return;
        }
        try {
            aVar2.b(System.currentTimeMillis());
            if (aVar2.d() == 0 && aVar2.e() == 1) {
                if (com.bytedance.sdk.component.log.impl.core.a.a()) {
                    this.a.a(aVar2);
                }
            } else if (aVar2.d() == 0 && aVar2.e() == 2) {
                if (com.bytedance.sdk.component.log.impl.core.a.b()) {
                    this.b.a(aVar2);
                }
            } else if (aVar2.d() == 3 && aVar2.e() == 2) {
                if (com.bytedance.sdk.component.log.impl.core.a.e()) {
                    this.c.a(aVar2);
                }
            } else if (aVar2.d() == 1 && aVar2.e() == 2) {
                if (com.bytedance.sdk.component.log.impl.core.a.c()) {
                    this.d.a(aVar2);
                }
            } else if (aVar2.d() == 1 && aVar2.e() == 3) {
                if (com.bytedance.sdk.component.log.impl.core.a.d()) {
                    this.e.a(aVar2);
                }
            } else if (aVar2.d() == 2 && aVar2.e() == 3 && com.bytedance.sdk.component.log.impl.core.a.f()) {
                this.f.a(aVar2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.G(), 1);
        }
    }

    @Override // com.bytedance.sdk.component.log.impl.a.d
    public void a(int i, List<com.bytedance.sdk.component.log.impl.c.a> list) {
        List<com.bytedance.sdk.component.log.impl.c.a> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.sdk.component.log.impl.b.c.a("dbCache handleResult start");
        if (list2 != null && list2.size() != 0 && list2.get(0) != null) {
            com.bytedance.sdk.component.log.impl.c.a aVar = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.preCheckCast(list2.get(0), com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (i == 200 || i == -1) {
                com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.X(), list2.size());
                if (i != 200) {
                    com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.Z(), list2.size());
                }
                if (aVar.d() == 0 && aVar.e() == 1) {
                    if (com.bytedance.sdk.component.log.impl.core.a.a()) {
                        this.a.delete(list2);
                    }
                } else if (aVar.d() == 0 && aVar.e() == 2) {
                    if (com.bytedance.sdk.component.log.impl.core.a.b()) {
                        this.b.delete(list2);
                    }
                } else if (aVar.d() == 3 && aVar.e() == 2) {
                    if (com.bytedance.sdk.component.log.impl.core.a.e()) {
                        this.c.delete(list2);
                    }
                } else if (aVar.d() == 1 && aVar.e() == 2) {
                    if (com.bytedance.sdk.component.log.impl.core.a.c()) {
                        this.d.delete(list2);
                    }
                } else if (aVar.d() == 1 && aVar.e() == 3) {
                    if (com.bytedance.sdk.component.log.impl.core.a.d()) {
                        this.e.delete(list2);
                    }
                } else if (aVar.d() == 2 && aVar.e() == 3 && com.bytedance.sdk.component.log.impl.core.a.f()) {
                    this.f.delete(list2);
                }
            }
        }
        com.bytedance.sdk.component.log.impl.b.c.a("dbCache handleResult end");
    }

    public List<com.bytedance.sdk.component.log.impl.c.a> b(com.bytedance.sdk.component.log.impl.c.a aVar, int i) {
        com.bytedance.sdk.component.log.impl.c.a aVar2 = (com.bytedance.sdk.component.log.impl.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.sdk.component.log.impl.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2.d() == 0 && aVar2.e() == 1 && com.bytedance.sdk.component.log.impl.core.a.a()) {
            if (this.g.b() <= i) {
                return null;
            }
            List<com.bytedance.sdk.component.log.impl.c.a> a = this.a.a(this.g.b() - i, "_id");
            if (a != null && a.size() != 0) {
                com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.A(), 1);
            }
            return a;
        }
        if (aVar2.d() == 0 && aVar2.e() == 2 && com.bytedance.sdk.component.log.impl.core.a.b()) {
            if (this.h.b() > i) {
                List<com.bytedance.sdk.component.log.impl.c.a> a2 = this.b.a(this.h.b() - i, "_id");
                if (a2 != null && a2.size() != 0) {
                    com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.B(), 1);
                }
                return a2;
            }
        } else if (aVar2.d() == 3 && aVar2.e() == 2 && com.bytedance.sdk.component.log.impl.core.a.e()) {
            if (this.i.b() > i) {
                return this.c.a(this.i.b() - i, "_id");
            }
        } else if (aVar2.d() == 1 && aVar2.e() == 2 && com.bytedance.sdk.component.log.impl.core.a.c()) {
            if (this.j.b() > i) {
                List<com.bytedance.sdk.component.log.impl.c.a> a3 = this.d.a(this.j.b() - i, "_id");
                if (a3 != null && a3.size() != 0) {
                    com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.C(), 1);
                }
                return a3;
            }
        } else if (aVar2.d() == 1 && aVar2.e() == 3 && com.bytedance.sdk.component.log.impl.core.a.d()) {
            if (this.k.b() > i) {
                List<com.bytedance.sdk.component.log.impl.c.a> a4 = this.e.a(this.k.b() - i, "_id");
                if (a4 != null && a4.size() != 0) {
                    com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.D(), 1);
                }
                return a4;
            }
        } else if (aVar2.d() == 2 && aVar2.e() == 3 && com.bytedance.sdk.component.log.impl.core.a.f() && this.l.b() > i) {
            return this.f.a(this.l.b() - i, "_id");
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.log.impl.a.d
    public List<com.bytedance.sdk.component.log.impl.c.a> a(int i, int i2) {
        List<com.bytedance.sdk.component.log.impl.c.a> a;
        List<com.bytedance.sdk.component.log.impl.c.a> a2;
        List<com.bytedance.sdk.component.log.impl.c.a> a3;
        List<com.bytedance.sdk.component.log.impl.c.a> a4;
        List<com.bytedance.sdk.component.log.impl.c.a> a5;
        List<com.bytedance.sdk.component.log.impl.c.a> a6;
        if (com.bytedance.sdk.component.log.impl.core.a.a() && (a6 = this.a.a("_id")) != null && a6.size() != 0) {
            com.bytedance.sdk.component.log.impl.b.c.a("high db list size:" + a6.size());
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.w(), 1);
            return a6;
        }
        if (com.bytedance.sdk.component.log.impl.core.a.b() && (a5 = this.b.a("_id")) != null && a5.size() != 0) {
            com.bytedance.sdk.component.log.impl.b.c.a("realad db list size:" + a5.size());
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.x(), 1);
            return a5;
        }
        if (com.bytedance.sdk.component.log.impl.core.a.e() && (a4 = this.c.a("_id")) != null && a4.size() != 0) {
            com.bytedance.sdk.component.log.impl.b.c.a("v3ad db list size:" + a4.size());
            return a4;
        }
        if (com.bytedance.sdk.component.log.impl.core.a.c() && (a3 = this.d.a("_id")) != null && a3.size() != 0) {
            com.bytedance.sdk.component.log.impl.b.c.a("real stats db list size:" + a3.size());
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.y(), 1);
            return a3;
        }
        if (com.bytedance.sdk.component.log.impl.core.a.d() && (a2 = this.e.a("_id")) != null && a2.size() != 0) {
            com.bytedance.sdk.component.log.impl.b.c.a("batch db list size:" + a2.size());
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.z(), 1);
            return a2;
        }
        if (!com.bytedance.sdk.component.log.impl.core.a.f() || (a = this.f.a("_id")) == null || a.size() == 0) {
            return null;
        }
        com.bytedance.sdk.component.log.impl.b.c.a("other db list size:" + a.size());
        return a;
    }

    @Override // com.bytedance.sdk.component.log.impl.a.d
    public boolean a(int i, boolean z) {
        com.bytedance.sdk.component.log.impl.a.a.a.d dVar;
        com.bytedance.sdk.component.log.impl.a.a.a.e eVar;
        com.bytedance.sdk.component.log.impl.a.a.a.f fVar;
        com.bytedance.sdk.component.log.impl.a.a.a.b bVar;
        com.bytedance.sdk.component.log.impl.a.a.a.a aVar;
        com.bytedance.sdk.component.log.impl.a.a.a.c cVar;
        if (com.bytedance.sdk.component.log.impl.core.a.a() && (cVar = this.a) != null && cVar.a(i)) {
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.n(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.log.impl.core.a.b() && (aVar = this.b) != null && aVar.a(i)) {
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.o(), 1);
            return true;
        }
        if (com.bytedance.sdk.component.log.impl.core.a.e() && (bVar = this.c) != null && bVar.a(i)) {
            return true;
        }
        if (com.bytedance.sdk.component.log.impl.core.a.c() && (fVar = this.d) != null && fVar.a(i)) {
            com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.p(), 1);
            return true;
        }
        if (!com.bytedance.sdk.component.log.impl.core.a.d() || (eVar = this.e) == null || !eVar.a(i)) {
            return com.bytedance.sdk.component.log.impl.core.a.f() && (dVar = this.f) != null && dVar.a(i);
        }
        com.bytedance.sdk.component.log.impl.b.b.a(com.bytedance.sdk.component.log.impl.core.d.d.q(), 1);
        return true;
    }
}
