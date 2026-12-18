package com.facebook.drawee.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.facebook.common.internal.g;
import com.facebook.common.internal.h;
import com.facebook.drawee.d.t;
import com.facebook.drawee.d.u;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;
import com.facebook.drawee.a.b;
import com.facebook.drawee.g.b;

/* compiled from: DraweeHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b<DH extends com.facebook.drawee.g.b> implements u {
    private boolean a;
    private boolean b;
    private boolean c;
    private DH d;
    private com.facebook.drawee.g.a e;
    private final com.facebook.drawee.a.b f;

    public void a(Context context) {
    }

    public static <DH extends com.facebook.drawee.g.b> b<DH> a(@Nullable DH dh, Context context) {
        com.facebook.drawee.g.b bVar = (com.facebook.drawee.g.b) ZeusTransformUtils.wrapperContextForParams(dh, com.facebook.drawee.g.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        b<DH> bVar2 = new b<>(bVar);
        bVar2.a(context2);
        return bVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@Nullable DH dh) {
        com.facebook.drawee.g.b bVar = (com.facebook.drawee.g.b) ZeusTransformUtils.wrapperContextForParams(dh, com.facebook.drawee.g.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = false;
        this.b = false;
        this.c = true;
        this.e = null;
        this.f = com.facebook.drawee.a.b.a();
        if (bVar != null) {
            a((b<DH>) bVar);
        }
    }

    public void b() {
        this.f.a(b.a.ON_HOLDER_ATTACH);
        this.b = true;
        l();
    }

    public boolean c() {
        return this.b;
    }

    public void d() {
        this.f.a(b.a.ON_HOLDER_DETACH);
        this.b = false;
        l();
    }

    public boolean a(MotionEvent motionEvent) {
        if (i()) {
            return this.e.a(motionEvent);
        }
        return false;
    }

    @Override // com.facebook.drawee.d.u
    public void a(boolean z) {
        if (this.c == z) {
            return;
        }
        this.f.a(z ? b.a.ON_DRAWABLE_SHOW : b.a.ON_DRAWABLE_HIDE);
        this.c = z;
        l();
    }

    @Override // com.facebook.drawee.d.u
    public void a() {
        if (this.a) {
            return;
        }
        com.facebook.common.d.a_.b((Class<?>) com.facebook.drawee.a.b.class, "%x: Draw requested for a non-attached controller %x. %s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.e)), toString());
        this.b = true;
        this.c = true;
        l();
    }

    private void a(@Nullable u uVar) {
        u uVar2 = (u) ZeusTransformUtils.wrapperContextForParams(uVar, u.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Drawable h = h();
        if (ZeusTransformUtils.instanceOf(h, t.class)) {
            ((t) ZeusTransformUtils.preCheckCast(h, t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(uVar2);
        }
    }

    public void a(@Nullable com.facebook.drawee.g.a aVar) {
        com.facebook.drawee.g.a aVar2 = (com.facebook.drawee.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean z = this.a;
        if (z) {
            k();
        }
        if (i()) {
            this.f.a(b.a.ON_CLEAR_OLD_CONTROLLER);
            this.e.a((com.facebook.drawee.g.b) null);
        }
        this.e = aVar2;
        if (aVar2 != null) {
            this.f.a(b.a.ON_SET_CONTROLLER);
            this.e.a(this.d);
        } else {
            this.f.a(b.a.ON_CLEAR_CONTROLLER);
        }
        if (z) {
            j();
        }
    }

    @Nullable
    public com.facebook.drawee.g.a e() {
        return this.e;
    }

    public void a(DH dh) {
        com.facebook.drawee.g.b bVar = (com.facebook.drawee.g.b) ZeusTransformUtils.wrapperContextForParams(dh, com.facebook.drawee.g.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f.a(b.a.ON_SET_HIERARCHY);
        boolean i = i();
        a((u) null);
        DH dh2 = (DH) ZeusTransformUtils.preCheckCast(h.a(bVar), com.facebook.drawee.g.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = dh2;
        Drawable a = dh2.a();
        a(a == null || a.isVisible());
        a(this);
        if (i) {
            this.e.a(bVar);
        }
    }

    public DH f() {
        return (DH) ZeusTransformUtils.preCheckCast(h.a(this.d), com.facebook.drawee.g.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public boolean g() {
        return this.d != null;
    }

    public Drawable h() {
        DH dh = this.d;
        if (dh == null) {
            return null;
        }
        return dh.a();
    }

    public boolean i() {
        com.facebook.drawee.g.a aVar = this.e;
        return aVar != null && aVar.k() == this.d;
    }

    private void j() {
        if (this.a) {
            return;
        }
        this.f.a(b.a.ON_ATTACH_CONTROLLER);
        this.a = true;
        com.facebook.drawee.g.a aVar = this.e;
        if (aVar == null || aVar.k() == null) {
            return;
        }
        this.e.m();
    }

    private void k() {
        if (this.a) {
            this.f.a(b.a.ON_DETACH_CONTROLLER);
            this.a = false;
            if (i()) {
                this.e.n();
            }
        }
    }

    private void l() {
        if (this.b && this.c) {
            j();
        } else {
            k();
        }
    }

    public String toString() {
        return g.a(this).a("controllerAttached", this.a).a("holderAttached", this.b).a("drawableVisible", this.c).a(EventForwardLoader.KEY_EVENT_FORWARD_EVENTS, this.f.toString()).toString();
    }
}
