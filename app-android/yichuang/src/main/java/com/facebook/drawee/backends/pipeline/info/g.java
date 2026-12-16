package com.facebook.drawee.backends.pipeline.info;

import android.graphics.Rect;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.annotation.Nullable;

/* compiled from: ImagePerfMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g extends com.facebook.imagepipeline.h.a {
    private final com.facebook.drawee.backends.pipeline.d a;
    private final com.facebook.common.time.b b;
    private final h c = new h();

    @Nullable
    private c d;

    @Nullable
    private b e;

    @Nullable
    private com.facebook.drawee.backends.pipeline.info.a.c f;

    @Nullable
    private com.facebook.drawee.backends.pipeline.info.a.a g;

    @Nullable
    private com.facebook.imagepipeline.h.b h;

    @Nullable
    private List<f> i;
    private boolean j;

    public g(com.facebook.common.time.b bVar, com.facebook.drawee.backends.pipeline.d dVar) {
        this.b = (com.facebook.common.time.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.common.time.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = dVar;
    }

    public void a(boolean z) {
        this.j = z;
        if (z) {
            d();
            b bVar = this.e;
            if (bVar != null) {
                this.a.a(bVar);
            }
            com.facebook.drawee.backends.pipeline.info.a.a aVar = this.g;
            if (aVar != null) {
                this.a.a((com.facebook.drawee.b.e) aVar);
            }
            com.facebook.imagepipeline.h.b bVar2 = this.h;
            if (bVar2 != null) {
                this.a.a((com.facebook.imagepipeline.h.c) bVar2);
                return;
            }
            return;
        }
        b bVar3 = this.e;
        if (bVar3 != null) {
            this.a.b(bVar3);
        }
        com.facebook.drawee.backends.pipeline.info.a.a aVar2 = this.g;
        if (aVar2 != null) {
            this.a.b((com.facebook.drawee.b.e) aVar2);
        }
        com.facebook.imagepipeline.h.b bVar4 = this.h;
        if (bVar4 != null) {
            this.a.b((com.facebook.imagepipeline.h.c) bVar4);
        }
    }

    public void a(@Nullable f fVar) {
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (fVar2 == null) {
            return;
        }
        if (this.i == null) {
            this.i = new LinkedList();
        }
        this.i.add(fVar2);
    }

    public void a() {
        List<f> list = this.i;
        if (list != null) {
            list.clear();
        }
    }

    public void a(h hVar, int i) {
        List<f> list;
        hVar.a(i);
        if (!this.j || (list = this.i) == null || list.isEmpty()) {
            return;
        }
        if (i == 3) {
            b();
        }
        e c = hVar.c();
        Iterator<f> it = this.i.iterator();
        while (it.hasNext()) {
            ((f) ZeusTransformUtils.preCheckCast(it.next(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(c, i);
        }
    }

    public void b(h hVar, int i) {
        List<f> list;
        if (!this.j || (list = this.i) == null || list.isEmpty()) {
            return;
        }
        e c = hVar.c();
        Iterator<f> it = this.i.iterator();
        while (it.hasNext()) {
            ((f) ZeusTransformUtils.preCheckCast(it.next(), f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(c, i);
        }
    }

    public void b() {
        com.facebook.drawee.g.b k = this.a.k();
        if (k == null || k.a() == null) {
            return;
        }
        Rect bounds = k.a().getBounds();
        this.c.c(bounds.width());
        this.c.d(bounds.height());
    }

    private void d() {
        if (this.g == null) {
            this.g = new com.facebook.drawee.backends.pipeline.info.a.a(this.b, this.c, this);
        }
        if (this.f == null) {
            this.f = new com.facebook.drawee.backends.pipeline.info.a.c(this.b, this.c);
        }
        if (this.e == null) {
            this.e = new com.facebook.drawee.backends.pipeline.info.a.b(this.c, this);
        }
        c cVar = this.d;
        if (cVar == null) {
            this.d = new c(this.a.g(), this.e);
        } else {
            cVar.b(this.a.g());
        }
        if (this.h == null) {
            this.h = new com.facebook.imagepipeline.h.b(this.f, this.d);
        }
    }

    public void c() {
        a();
        a(false);
        this.c.a();
    }
}
