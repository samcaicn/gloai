package s;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import o.d0;
import o.h0;
import o.y;

/* compiled from: ParameterHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class n<T> {

    /* compiled from: ParameterHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a extends n<Iterable<T>> {
        public a() {
        }

        @Override // s.n
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(s.p pVar, @Nullable Iterable<T> iterable) {
            if (iterable == null) {
                return;
            }
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                n.this.a(pVar, it.next());
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b extends n<Object> {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // s.n
        public void a(s.p pVar, @Nullable Object obj) {
            if (obj == null) {
                return;
            }
            int length = Array.getLength(obj);
            for (int i2 = 0; i2 < length; i2++) {
                n.this.a(pVar, Array.get(obj, i2));
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class c<T> extends n<T> {
        public final Method a;
        public final int b;
        public final s.h<T, h0> c;

        public c(Method method, int i2, s.h<T, h0> hVar) {
            this.a = method;
            this.b = i2;
            this.c = hVar;
        }

        @Override // s.n
        public void a(s.p pVar, @Nullable T t2) {
            if (t2 != null) {
                try {
                    pVar.l(this.c.a(t2));
                    return;
                } catch (IOException e) {
                    throw w.p(this.a, e, this.b, "Unable to convert " + t2 + " to RequestBody", new Object[0]);
                }
            }
            throw w.o(this.a, this.b, "Body parameter value must not be null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class d<T> extends n<T> {
        public final String a;
        public final s.h<T, String> b;
        public final boolean c;

        public d(String str, s.h<T, String> hVar, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.a = str;
            this.b = hVar;
            this.c = z;
        }

        @Override // s.n
        public void a(s.p pVar, @Nullable T t2) {
            String a;
            if (t2 == null || (a = this.b.a(t2)) == null) {
                return;
            }
            pVar.a(this.a, a, this.c);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class e<T> extends n<Map<String, T>> {
        public final Method a;
        public final int b;
        public final s.h<T, String> c;
        public final boolean d;

        public e(Method method, int i2, s.h<T, String> hVar, boolean z) {
            this.a = method;
            this.b = i2;
            this.c = hVar;
            this.d = z;
        }

        @Override // s.n
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(s.p pVar, @Nullable Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value == null) {
                            throw w.o(this.a, this.b, "Field map contained null value for key '" + key + "'.", new Object[0]);
                        }
                        String a = this.c.a(value);
                        if (a != null) {
                            pVar.a(key, a, this.d);
                        } else {
                            throw w.o(this.a, this.b, "Field map value '" + value + "' converted to null by " + this.c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                        }
                    } else {
                        throw w.o(this.a, this.b, "Field map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw w.o(this.a, this.b, "Field map was null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class f<T> extends n<T> {
        public final String a;
        public final s.h<T, String> b;

        public f(String str, s.h<T, String> hVar) {
            Objects.requireNonNull(str, "name == null");
            this.a = str;
            this.b = hVar;
        }

        @Override // s.n
        public void a(s.p pVar, @Nullable T t2) {
            String a;
            if (t2 == null || (a = this.b.a(t2)) == null) {
                return;
            }
            pVar.b(this.a, a);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class g<T> extends n<Map<String, T>> {
        public final Method a;
        public final int b;
        public final s.h<T, String> c;

        public g(Method method, int i2, s.h<T, String> hVar) {
            this.a = method;
            this.b = i2;
            this.c = hVar;
        }

        @Override // s.n
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(s.p pVar, @Nullable Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value == null) {
                            throw w.o(this.a, this.b, "Header map contained null value for key '" + key + "'.", new Object[0]);
                        }
                        pVar.b(key, this.c.a(value));
                    } else {
                        throw w.o(this.a, this.b, "Header map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw w.o(this.a, this.b, "Header map was null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class h extends n<y> {
        public final Method a;
        public final int b;

        public h(Method method, int i2) {
            this.a = method;
            this.b = i2;
        }

        @Override // s.n
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(s.p pVar, @Nullable y yVar) {
            if (yVar != null) {
                pVar.c(yVar);
                return;
            }
            throw w.o(this.a, this.b, "Headers parameter must not be null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class i<T> extends n<T> {
        public final Method a;
        public final int b;
        public final y c;
        public final s.h<T, h0> d;

        public i(Method method, int i2, y yVar, s.h<T, h0> hVar) {
            this.a = method;
            this.b = i2;
            this.c = yVar;
            this.d = hVar;
        }

        @Override // s.n
        public void a(s.p pVar, @Nullable T t2) {
            if (t2 == null) {
                return;
            }
            try {
                pVar.d(this.c, this.d.a(t2));
            } catch (IOException e) {
                throw w.o(this.a, this.b, "Unable to convert " + t2 + " to RequestBody", e);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class j<T> extends n<Map<String, T>> {
        public final Method a;
        public final int b;
        public final s.h<T, h0> c;
        public final String d;

        public j(Method method, int i2, s.h<T, h0> hVar, String str) {
            this.a = method;
            this.b = i2;
            this.c = hVar;
            this.d = str;
        }

        @Override // s.n
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(s.p pVar, @Nullable Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value == null) {
                            throw w.o(this.a, this.b, "Part map contained null value for key '" + key + "'.", new Object[0]);
                        }
                        pVar.d(y.g("Content-Disposition", "form-data; name=\"" + key + "\"", HttpHeaders.Names.CONTENT_TRANSFER_ENCODING, this.d), this.c.a(value));
                    } else {
                        throw w.o(this.a, this.b, "Part map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw w.o(this.a, this.b, "Part map was null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class k<T> extends n<T> {
        public final Method a;
        public final int b;
        public final String c;
        public final s.h<T, String> d;
        public final boolean e;

        public k(Method method, int i2, String str, s.h<T, String> hVar, boolean z) {
            this.a = method;
            this.b = i2;
            Objects.requireNonNull(str, "name == null");
            this.c = str;
            this.d = hVar;
            this.e = z;
        }

        @Override // s.n
        public void a(s.p pVar, @Nullable T t2) {
            if (t2 != null) {
                pVar.f(this.c, this.d.a(t2), this.e);
                return;
            }
            throw w.o(this.a, this.b, "Path parameter \"" + this.c + "\" value must not be null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class l<T> extends n<T> {
        public final String a;
        public final s.h<T, String> b;
        public final boolean c;

        public l(String str, s.h<T, String> hVar, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.a = str;
            this.b = hVar;
            this.c = z;
        }

        @Override // s.n
        public void a(s.p pVar, @Nullable T t2) {
            String a;
            if (t2 == null || (a = this.b.a(t2)) == null) {
                return;
            }
            pVar.g(this.a, a, this.c);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class m<T> extends n<Map<String, T>> {
        public final Method a;
        public final int b;
        public final s.h<T, String> c;
        public final boolean d;

        public m(Method method, int i2, s.h<T, String> hVar, boolean z) {
            this.a = method;
            this.b = i2;
            this.c = hVar;
            this.d = z;
        }

        @Override // s.n
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(s.p pVar, @Nullable Map<String, T> map) {
            if (map != null) {
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        T value = entry.getValue();
                        if (value == null) {
                            throw w.o(this.a, this.b, "Query map contained null value for key '" + key + "'.", new Object[0]);
                        }
                        String a = this.c.a(value);
                        if (a != null) {
                            pVar.g(key, a, this.d);
                        } else {
                            throw w.o(this.a, this.b, "Query map value '" + value + "' converted to null by " + this.c.getClass().getName() + " for key '" + key + "'.", new Object[0]);
                        }
                    } else {
                        throw w.o(this.a, this.b, "Query map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw w.o(this.a, this.b, "Query map was null", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* renamed from: s.n$n, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class C0058n<T> extends n<T> {
        public final s.h<T, String> a;
        public final boolean b;

        public C0058n(s.h<T, String> hVar, boolean z) {
            this.a = hVar;
            this.b = z;
        }

        @Override // s.n
        public void a(s.p pVar, @Nullable T t2) {
            if (t2 == null) {
                return;
            }
            pVar.g(this.a.a(t2), null, this.b);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class o extends n<d0.b> {
        public static final o a = new o();

        @Override // s.n
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void a(s.p pVar, @Nullable d0.b bVar) {
            if (bVar != null) {
                pVar.e(bVar);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class p extends n<Object> {
        public final Method a;
        public final int b;

        public p(Method method, int i2) {
            this.a = method;
            this.b = i2;
        }

        @Override // s.n
        public void a(s.p pVar, @Nullable Object obj) {
            if (obj != null) {
                pVar.m(obj);
                return;
            }
            throw w.o(this.a, this.b, "@Url parameter is null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class q<T> extends n<T> {
        public final Class<T> a;

        public q(Class<T> cls) {
            this.a = cls;
        }

        @Override // s.n
        public void a(s.p pVar, @Nullable T t2) {
            pVar.h(this.a, t2);
        }
    }

    public abstract void a(s.p pVar, @Nullable T t2);

    public final n<Object> b() {
        return new b();
    }

    public final n<Iterable<T>> c() {
        return new a();
    }
}
