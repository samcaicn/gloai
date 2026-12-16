package com.facebook.imagepipeline.k;

import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.i;
import com.facebook.imagepipeline.k.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import javax.annotation.Nullable;

/* compiled from: ImageRequestBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {

    @Nullable
    private com.facebook.imagepipeline.h.c o;
    private Uri a = null;
    private List<Uri> b = null;
    private b.EnumC0128b c = b.EnumC0128b.FULL_FETCH;

    @Nullable
    private com.facebook.imagepipeline.common.d d = null;

    @Nullable
    private RotationOptions e = null;
    private com.facebook.imagepipeline.common.b f = com.facebook.imagepipeline.common.b.a();
    private b.a g = b.a.DEFAULT;
    private boolean h = i.d().a();
    private boolean i = false;
    private Priority j = Priority.HIGH;

    @Nullable
    private d k = null;
    private boolean l = true;
    private boolean m = false;
    private boolean n = true;

    @Nullable
    private com.facebook.imagepipeline.common.a p = null;
    private String q = null;
    private boolean r = true;

    public static c a(Uri uri) {
        return new c().b(uri);
    }

    public static c a(int i) {
        return a(com.facebook.common.j.f.a(i));
    }

    public static c a(b bVar) {
        return a(bVar.b()).a(bVar.j()).a(bVar.i()).a(bVar.a()).c(bVar.l()).a(bVar.n()).a(bVar.u()).b(bVar.k()).a(bVar.m()).a(bVar.g()).a(bVar.v()).a(bVar.h());
    }

    private c() {
    }

    public c b(Uri uri) {
        h.a(uri);
        this.a = uri;
        return this;
    }

    public Uri a() {
        return this.a;
    }

    @Nullable
    public String b() {
        return this.q;
    }

    public List<Uri> c() {
        return this.b;
    }

    public c a(b.EnumC0128b enumC0128b) {
        this.c = enumC0128b;
        return this;
    }

    public b.EnumC0128b d() {
        return this.c;
    }

    @Deprecated
    public c a(boolean z) {
        if (z) {
            return a(RotationOptions.a());
        }
        return a(RotationOptions.b());
    }

    public c a(@Nullable com.facebook.imagepipeline.common.d dVar) {
        this.d = dVar;
        return this;
    }

    @Nullable
    public com.facebook.imagepipeline.common.d e() {
        return this.d;
    }

    public c a(@Nullable RotationOptions rotationOptions) {
        this.e = rotationOptions;
        return this;
    }

    @Nullable
    public RotationOptions f() {
        return this.e;
    }

    public c a(@Nullable com.facebook.imagepipeline.common.a aVar) {
        this.p = aVar;
        return this;
    }

    @Nullable
    public com.facebook.imagepipeline.common.a g() {
        return this.p;
    }

    public c a(com.facebook.imagepipeline.common.b bVar) {
        this.f = bVar;
        return this;
    }

    public com.facebook.imagepipeline.common.b h() {
        return this.f;
    }

    public c a(b.a aVar) {
        this.g = aVar;
        return this;
    }

    public b.a i() {
        return this.g;
    }

    public c b(boolean z) {
        this.h = z;
        return this;
    }

    public boolean j() {
        return this.h;
    }

    public c c(boolean z) {
        this.i = z;
        return this;
    }

    public boolean k() {
        return this.i;
    }

    public boolean l() {
        return this.l && com.facebook.common.j.f.b(this.a);
    }

    public boolean m() {
        return this.m;
    }

    public boolean n() {
        return this.n;
    }

    public c a(Priority priority) {
        this.j = priority;
        return this;
    }

    public Priority o() {
        return this.j;
    }

    public c a(d dVar) {
        this.k = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    @Nullable
    public d p() {
        return this.k;
    }

    public c a(com.facebook.imagepipeline.h.c cVar) {
        this.o = (com.facebook.imagepipeline.h.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.h.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    @Nullable
    public com.facebook.imagepipeline.h.c q() {
        return this.o;
    }

    public boolean r() {
        return this.r;
    }

    public b s() {
        t();
        return new b(this);
    }

    /* compiled from: ImageRequestBuilder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends RuntimeException {
        public a(String str) {
            super("Invalid request builder: " + str);
        }
    }

    public void t() {
        Uri uri = this.a;
        if (uri == null) {
            throw new a("Source must be set!");
        }
        if (com.facebook.common.j.f.h(uri)) {
            if (!this.a.isAbsolute()) {
                throw new a("Resource URI path must be absolute.");
            }
            if (this.a.getPath().isEmpty()) {
                throw new a("Resource URI must not be empty");
            }
            try {
                Integer.parseInt(this.a.getPath().substring(1));
            } catch (NumberFormatException unused) {
                throw new a("Resource URI path must be a resource id.");
            }
        }
        if (com.facebook.common.j.f.g(this.a) && !this.a.isAbsolute()) {
            throw new a("Asset URI path must be absolute.");
        }
    }
}
