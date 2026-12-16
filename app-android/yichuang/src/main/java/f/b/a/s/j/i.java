package f.b.a.s.j;

import android.graphics.Path;
import androidx.annotation.Nullable;

/* compiled from: ShapeFill.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class i implements b {
    public final boolean a;
    public final Path.FillType b;

    /* renamed from: c, reason: collision with root package name */
    public final String f754c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    public final f.b.a.s.i.a f755d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    public final f.b.a.s.i.d f756e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f757f;

    public i(String str, boolean z, Path.FillType fillType, @Nullable f.b.a.s.i.a aVar, @Nullable f.b.a.s.i.d dVar, boolean z2) {
        this.f754c = str;
        this.a = z;
        this.b = fillType;
        this.f755d = aVar;
        this.f756e = dVar;
        this.f757f = z2;
    }

    @Override // f.b.a.s.j.b
    public f.b.a.q.b.c a(f.b.a.f fVar, f.b.a.s.k.a aVar) {
        return new f.b.a.q.b.g(fVar, aVar, this);
    }

    @Nullable
    public f.b.a.s.i.a b() {
        return this.f755d;
    }

    public Path.FillType c() {
        return this.b;
    }

    public String d() {
        return this.f754c;
    }

    @Nullable
    public f.b.a.s.i.d e() {
        return this.f756e;
    }

    public boolean f() {
        return this.f757f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.a + '}';
    }
}
