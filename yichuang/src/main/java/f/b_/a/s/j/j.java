package f.b_.a.s.j;

import java.util.Arrays;
import java.util.List;

/* compiled from: ShapeGroup.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class j implements b {
    public final String a;
    public final List<b> b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f758c;

    public j(String str, List<b> list, boolean z) {
        this.a = str;
        this.b = list;
        this.f758c = z;
    }

    @Override // f.b_.a.s.j.b
    public f.b_.a.q.b.c a(f.b_.a.f fVar, f.b_.a.s.k.a aVar) {
        return new f.b_.a.q.b.d(fVar, aVar, this);
    }

    public List<b> b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return this.f758c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.a + "' Shapes: " + Arrays.toString(this.b.toArray()) + '}';
    }
}
