package com.facebook.imagepipeline.k;

import android.net.Uri;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.facebook.common.internal.g;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.RotationOptions;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.List;
import javax.annotation.Nullable;

/* compiled from: ImageRequest.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private final a a;
    private final Uri b;
    private final List<Uri> c;
    private final int d;
    private File e;
    private final boolean f;
    private final boolean g;
    private final com.facebook.imagepipeline.common.b h;

    @Nullable
    private final com.facebook.imagepipeline.common.d i;
    private final RotationOptions j;

    @Nullable
    private final com.facebook.imagepipeline.common.a k;
    private final Priority l;
    private final EnumC0128b m;
    private final boolean n;
    private final boolean o;
    private final boolean p;

    @Nullable
    private final d q;

    @Nullable
    private final com.facebook.imagepipeline.h.c r;
    private boolean s;
    private final String t;
    private com.facebook.imagepipeline.a u;

    public static b a(@Nullable Uri uri) {
        if (uri == null) {
            return null;
        }
        return c.a(uri).s();
    }

    public static b a(@Nullable String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return a(Uri.parse(str));
    }

    public b(c cVar) {
        this.a = cVar.i();
        Uri a2 = cVar.a();
        this.b = a2;
        this.c = cVar.c();
        this.d = b(a2);
        this.f = cVar.j();
        this.g = cVar.k();
        this.h = cVar.h();
        this.i = cVar.e();
        this.j = cVar.f() == null ? RotationOptions.a() : cVar.f();
        this.k = cVar.g();
        this.l = cVar.o();
        this.m = cVar.d();
        this.n = cVar.l();
        this.o = cVar.m();
        this.p = cVar.n();
        this.q = cVar.p();
        this.r = cVar.q();
        this.s = cVar.r();
        this.t = cVar.b();
    }

    public a a() {
        return this.a;
    }

    public Uri b() {
        return this.b;
    }

    public List<Uri> c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }

    public int e() {
        com.facebook.imagepipeline.common.d dVar = this.i;
        return dVar != null ? dVar.a : Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O;
    }

    public int f() {
        com.facebook.imagepipeline.common.d dVar = this.i;
        return dVar != null ? dVar.b : Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O;
    }

    @Nullable
    public com.facebook.imagepipeline.common.d g() {
        return this.i;
    }

    public RotationOptions h() {
        return this.j;
    }

    @Nullable
    public com.facebook.imagepipeline.common.a i() {
        return this.k;
    }

    public com.facebook.imagepipeline.common.b j() {
        return this.h;
    }

    public boolean k() {
        return this.f;
    }

    public boolean l() {
        return this.g;
    }

    public Priority m() {
        return this.l;
    }

    public EnumC0128b n() {
        return this.m;
    }

    public String o() {
        return this.t;
    }

    public boolean p() {
        return this.n;
    }

    public boolean q() {
        return this.o;
    }

    public boolean r() {
        return this.p;
    }

    public boolean s() {
        return q() && g() != null;
    }

    public synchronized File t() {
        if (this.e == null) {
            this.e = new File(this.b.getPath());
        }
        return this.e;
    }

    @Nullable
    public d u() {
        return this.q;
    }

    @Nullable
    public com.facebook.imagepipeline.h.c v() {
        return this.r;
    }

    public void a(com.facebook.imagepipeline.a aVar) {
        this.u = aVar;
    }

    public boolean w() {
        return this.s;
    }

    public boolean equals(Object obj) {
        if (!ZeusTransformUtils.instanceOf(obj, b.class)) {
            return false;
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!g.a(this.b, bVar.b) || !g.a(this.a, bVar.a) || !g.a(this.e, bVar.e) || !g.a(this.k, bVar.k) || !g.a(this.h, bVar.h) || !g.a(this.i, bVar.i) || !g.a(this.j, bVar.j)) {
            return false;
        }
        d dVar = this.q;
        com.facebook.cache.a.d b = dVar != null ? dVar.b() : null;
        d dVar2 = bVar.q;
        return g.a(b, dVar2 != null ? dVar2.b() : null);
    }

    public int hashCode() {
        d dVar = this.q;
        return g.a(this.a, this.b, this.e, this.k, this.h, this.i, this.j, dVar != null ? dVar.b() : null);
    }

    public String toString() {
        return g.a(this).a(AppConstants.BUNDLE_URI, this.b).a("cacheChoice", this.a).a("decodeOptions", this.h).a("postprocessor", this.q).a("priority", this.l).a("resizeOptions", this.i).a("rotationOptions", this.j).a("bytesRange", this.k).toString();
    }

    /* compiled from: ImageRequest.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum a {
        CUSTOM,
        SMALL,
        DEFAULT;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* compiled from: ImageRequest.java */
    /* renamed from: com.facebook.imagepipeline.k.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum EnumC0128b {
        FULL_FETCH(1),
        DISK_CACHE(2),
        ENCODED_MEMORY_CACHE(3),
        BITMAP_MEMORY_CACHE(4);

        private int e;

        public static EnumC0128b valueOf(String str) {
            return (EnumC0128b) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0128b.class, str), EnumC0128b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        EnumC0128b(int i) {
            this.e = i;
        }

        public int a() {
            return this.e;
        }

        public static EnumC0128b a(EnumC0128b enumC0128b, EnumC0128b enumC0128b2) {
            return enumC0128b.a() > enumC0128b2.a() ? enumC0128b : enumC0128b2;
        }
    }

    private static int b(Uri uri) {
        if (uri == null) {
            return -1;
        }
        if (com.facebook.common.j.f.b(uri)) {
            return 0;
        }
        if (com.facebook.common.j.f.c(uri)) {
            return com.facebook.common.e.a.a(com.facebook.common.e.a.b(uri.getPath())) ? 2 : 3;
        }
        if (com.facebook.common.j.f.d(uri)) {
            return 4;
        }
        if (com.facebook.common.j.f.g(uri)) {
            return 5;
        }
        if (com.facebook.common.j.f.h(uri)) {
            return 6;
        }
        if (com.facebook.common.j.f.j(uri)) {
            return 7;
        }
        return com.facebook.common.j.f.i(uri) ? 8 : -1;
    }
}
