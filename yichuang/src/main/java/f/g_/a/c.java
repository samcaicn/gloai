package f.g_.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import f.g_.a.b;
import f.g_.a.j.k.i;
import f.g_.a.j.k.x.j;
import f.g_.a.j.k.y.a;
import f.g_.a.j.k.y.h;
import f.g_.a.j.k.y.i;
import f.g_.a.k.k;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: GlideBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class c {
    public i b;

    /* renamed from: c, reason: collision with root package name */
    public f.g_.a.j.k.x.e f1039c;

    /* renamed from: d, reason: collision with root package name */
    public f.g_.a.j.k.x.b f1040d;

    /* renamed from: e, reason: collision with root package name */
    public h f1041e;

    /* renamed from: f, reason: collision with root package name */
    public f.g_.a.j.k.z.a f1042f;
    public f.g_.a.j.k.z.a g;
    public a.InterfaceC0049a h;
    public f.g_.a.j.k.y.i f.g_.a.j.k.i;
    public f.g_.a.k.d j;

    @Nullable
    public k.b m;
    public f.g_.a.j.k.z.a n;
    public boolean o;

    @Nullable
    public List<f.g_.a.n.d<Object>> p;
    public boolean q;
    public boolean r;
    public final Map<Class<?>, g<?, ?>> a = new ArrayMap();
    public int k = 4;
    public b.a l = new a(this);

    /* compiled from: GlideBuilder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements b.a {
        public a(c cVar) {
        }

        @Override // f.g_.a.b.a
        @NonNull
        public f.g_.a.n.e build() {
            return new f.g_.a.n.e();
        }
    }

    @NonNull
    public b a(@NonNull Context context) {
        if (this.f1042f == null) {
            this.f1042f = f.g_.a.j.k.z.a.g();
        }
        if (this.g == null) {
            this.g = f.g_.a.j.k.z.a.e();
        }
        if (this.n == null) {
            this.n = f.g_.a.j.k.z.a.c();
        }
        if (this.i == null) {
            this.i = new i.a(context).a();
        }
        if (this.j == null) {
            this.j = new f.g_.a.k.f();
        }
        if (this.f1039c == null) {
            int b = this.i.b();
            if (b > 0) {
                this.f1039c = new f.g_.a.j.k.x.k(b);
            } else {
                this.f1039c = new f.g_.a.j.k.x.f();
            }
        }
        if (this.f1040d == null) {
            this.f1040d = new j(this.i.a());
        }
        if (this.f1041e == null) {
            this.f1041e = new f.g_.a.j.k.y.g(this.i.d());
        }
        if (this.h == null) {
            this.h = new f.g_.a.j.k.y.f(context);
        }
        if (this.b == null) {
            this.b = new f.g_.a.j.k.i(this.f1041e, this.h, this.g, this.f1042f, f.g_.a.j.k.z.a.h(), this.n, this.o);
        }
        List<f.g_.a.n.d<Object>> list = this.p;
        if (list == null) {
            this.p = Collections.emptyList();
        } else {
            this.p = Collections.unmodifiableList(list);
        }
        return new b(context, this.b, this.f1041e, this.f1039c, this.f1040d, new k(this.m), this.j, this.k, this.l, this.a, this.p, this.q, this.r);
    }

    public void b(@Nullable k.b bVar) {
        this.m = bVar;
    }
}
