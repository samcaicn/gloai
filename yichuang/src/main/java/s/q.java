package s;

import io.netty.handler.codec.http.HttpHeaders;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import o.c0;
import o.d0;
import o.g0;
import o.y;
import o.z;
import s.n;
import s.z.x;

/* compiled from: RequestFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class q {
    public final Method a;
    public final z b;
    public final String c;

    @Nullable
    public final String d;

    @Nullable
    public final y e;

    /* renamed from: f, reason: collision with root package name */
    @Nullable
    public final c0 f670f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f671g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f672h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f673i;

    /* renamed from: j, reason: collision with root package name */
    public final n<?>[] f674j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f675k;

    /* compiled from: RequestFactory.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a {
        public static final Pattern x = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
        public static final Pattern y = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");
        public final s a;
        public final Method b;
        public final Annotation[] c;
        public final Annotation[][] d;
        public final Type[] e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f676f;

        /* renamed from: g, reason: collision with root package name */
        public boolean f677g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f678h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f679i;

        /* renamed from: j, reason: collision with root package name */
        public boolean f680j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f681k;

        /* renamed from: l, reason: collision with root package name */
        public boolean f682l;

        /* renamed from: m, reason: collision with root package name */
        public boolean f683m;

        /* renamed from: n, reason: collision with root package name */
        @Nullable
        public String f684n;

        /* renamed from: o, reason: collision with root package name */
        public boolean f685o;

        /* renamed from: p, reason: collision with root package name */
        public boolean f686p;

        /* renamed from: q, reason: collision with root package name */
        public boolean f687q;

        /* renamed from: r, reason: collision with root package name */
        @Nullable
        public String f688r;

        /* renamed from: s, reason: collision with root package name */
        @Nullable
        public y f689s;

        /* renamed from: t, reason: collision with root package name */
        @Nullable
        public c0 f690t;

        @Nullable
        public Set<String> u;

        @Nullable
        public n<?>[] v;
        public boolean w;

        public a(s sVar, Method method) {
            this.a = sVar;
            this.b = method;
            this.c = method.getAnnotations();
            this.e = method.getGenericParameterTypes();
            this.d = method.getParameterAnnotations();
        }

        public static Class<?> a(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }

        public static Set<String> h(String str) {
            Matcher matcher = x.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        public q b() {
            for (Annotation annotation : this.c) {
                e(annotation);
            }
            if (this.f684n != null) {
                if (!this.f685o) {
                    if (!this.f687q) {
                        if (this.f686p) {
                            throw w.m(this.b, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                        }
                    } else {
                        throw w.m(this.b, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                int length = this.d.length;
                this.v = new n[length];
                int i2 = length - 1;
                int i3 = 0;
                while (true) {
                    boolean z = true;
                    if (i3 >= length) {
                        break;
                    }
                    n<?>[] nVarArr = this.v;
                    Type type = this.e[i3];
                    Annotation[] annotationArr = this.d[i3];
                    if (i3 != i2) {
                        z = false;
                    }
                    nVarArr[i3] = f(i3, type, annotationArr, z);
                    i3++;
                }
                if (this.f688r == null && !this.f683m) {
                    throw w.m(this.b, "Missing either @%s URL or @Url parameter.", this.f684n);
                }
                boolean z2 = this.f686p;
                if (!z2 && !this.f687q && !this.f685o && this.f678h) {
                    throw w.m(this.b, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                }
                if (z2 && !this.f676f) {
                    throw w.m(this.b, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (this.f687q && !this.f677g) {
                    throw w.m(this.b, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                return new q(this);
            }
            throw w.m(this.b, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
        }

        public final y c(String[] strArr) {
            y.a aVar = new y.a();
            for (String str : strArr) {
                int indexOf = str.indexOf(58);
                if (indexOf == -1 || indexOf == 0 || indexOf == str.length() - 1) {
                    throw w.m(this.b, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String substring = str.substring(0, indexOf);
                String trim = str.substring(indexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(substring)) {
                    try {
                        this.f690t = c0.c(trim);
                    } catch (IllegalArgumentException e) {
                        throw w.n(this.b, e, "Malformed content type: %s", trim);
                    }
                } else {
                    aVar.a(substring, trim);
                }
            }
            return aVar.f();
        }

        public final void d(String str, String str2, boolean z) {
            String str3 = this.f684n;
            if (str3 != null) {
                throw w.m(this.b, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.f684n = str;
            this.f685o = z;
            if (str2.isEmpty()) {
                return;
            }
            int indexOf = str2.indexOf(63);
            if (indexOf != -1 && indexOf < str2.length() - 1) {
                String substring = str2.substring(indexOf + 1);
                if (x.matcher(substring).find()) {
                    throw w.m(this.b, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", substring);
                }
            }
            this.f688r = str2;
            this.u = h(str2);
        }

        public final void e(Annotation annotation) {
            if (annotation instanceof s.z.b) {
                d("DELETE", ((s.z.b) annotation).value(), false);
                return;
            }
            if (annotation instanceof s.z.f) {
                d("GET", ((s.z.f) annotation).value(), false);
                return;
            }
            if (annotation instanceof s.z.g) {
                d("HEAD", ((s.z.g) annotation).value(), false);
                return;
            }
            if (annotation instanceof s.z.n) {
                d("PATCH", ((s.z.n) annotation).value(), true);
                return;
            }
            if (annotation instanceof s.z.o) {
                d("POST", ((s.z.o) annotation).value(), true);
                return;
            }
            if (annotation instanceof s.z.p) {
                d("PUT", ((s.z.p) annotation).value(), true);
                return;
            }
            if (annotation instanceof s.z.m) {
                d("OPTIONS", ((s.z.m) annotation).value(), false);
                return;
            }
            if (annotation instanceof s.z.h) {
                s.z.h hVar = (s.z.h) annotation;
                d(hVar.method(), hVar.path(), hVar.hasBody());
                return;
            }
            if (annotation instanceof s.z.k) {
                String[] value = ((s.z.k) annotation).value();
                if (value.length != 0) {
                    this.f689s = c(value);
                    return;
                }
                throw w.m(this.b, "@Headers annotation is empty.", new Object[0]);
            }
            if (annotation instanceof s.z.l) {
                if (!this.f686p) {
                    this.f687q = true;
                    return;
                }
                throw w.m(this.b, "Only one encoding annotation is allowed.", new Object[0]);
            }
            if (annotation instanceof s.z.e) {
                if (!this.f687q) {
                    this.f686p = true;
                    return;
                }
                throw w.m(this.b, "Only one encoding annotation is allowed.", new Object[0]);
            }
        }

        @Nullable
        public final n<?> f(int i2, Type type, @Nullable Annotation[] annotationArr, boolean z) {
            n<?> nVar;
            if (annotationArr != null) {
                nVar = null;
                for (Annotation annotation : annotationArr) {
                    n<?> g2 = g(i2, type, annotationArr, annotation);
                    if (g2 != null) {
                        if (nVar != null) {
                            throw w.o(this.b, i2, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        nVar = g2;
                    }
                }
            } else {
                nVar = null;
            }
            if (nVar != null) {
                return nVar;
            }
            if (z) {
                try {
                    if (w.h(type) == l.j.a.class) {
                        this.w = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw w.o(this.b, i2, "No Retrofit annotation found.", new Object[0]);
        }

        @Nullable
        public final n<?> g(int i2, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof s.z.y) {
                j(i2, type);
                if (!this.f683m) {
                    if (!this.f679i) {
                        if (!this.f680j) {
                            if (!this.f681k) {
                                if (!this.f682l) {
                                    if (this.f688r != null) {
                                        throw w.o(this.b, i2, "@Url cannot be used with @%s URL", this.f684n);
                                    }
                                    this.f683m = true;
                                    if (type != z.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                                        throw w.o(this.b, i2, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                    }
                                    return new n.p(this.b, i2);
                                }
                                throw w.o(this.b, i2, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                            }
                            throw w.o(this.b, i2, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                        }
                        throw w.o(this.b, i2, "A @Url parameter must not come after a @Query.", new Object[0]);
                    }
                    throw w.o(this.b, i2, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                throw w.o(this.b, i2, "Multiple @Url method annotations found.", new Object[0]);
            }
            if (annotation instanceof s.z.s) {
                j(i2, type);
                if (!this.f680j) {
                    if (!this.f681k) {
                        if (!this.f682l) {
                            if (!this.f683m) {
                                if (this.f688r == null) {
                                    throw w.o(this.b, i2, "@Path can only be used with relative url on @%s", this.f684n);
                                }
                                this.f679i = true;
                                s.z.s sVar = (s.z.s) annotation;
                                String value = sVar.value();
                                i(i2, value);
                                return new n.k(this.b, i2, value, this.a.i(type, annotationArr), sVar.encoded());
                            }
                            throw w.o(this.b, i2, "@Path parameters may not be used with @Url.", new Object[0]);
                        }
                        throw w.o(this.b, i2, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                    }
                    throw w.o(this.b, i2, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                throw w.o(this.b, i2, "A @Path parameter must not come after a @Query.", new Object[0]);
            }
            if (annotation instanceof s.z.t) {
                j(i2, type);
                s.z.t tVar = (s.z.t) annotation;
                String value2 = tVar.value();
                boolean encoded = tVar.encoded();
                Class<?> h2 = w.h(type);
                this.f680j = true;
                if (Iterable.class.isAssignableFrom(h2)) {
                    if (type instanceof ParameterizedType) {
                        return new n.l(value2, this.a.i(w.g(0, (ParameterizedType) type), annotationArr), encoded).c();
                    }
                    throw w.o(this.b, i2, h2.getSimpleName() + " must include generic type (e.g., " + h2.getSimpleName() + "<String>)", new Object[0]);
                }
                if (h2.isArray()) {
                    return new n.l(value2, this.a.i(a(h2.getComponentType()), annotationArr), encoded).b();
                }
                return new n.l(value2, this.a.i(type, annotationArr), encoded);
            }
            if (annotation instanceof s.z.v) {
                j(i2, type);
                boolean encoded2 = ((s.z.v) annotation).encoded();
                Class<?> h3 = w.h(type);
                this.f681k = true;
                if (Iterable.class.isAssignableFrom(h3)) {
                    if (type instanceof ParameterizedType) {
                        return new n.C0058n(this.a.i(w.g(0, (ParameterizedType) type), annotationArr), encoded2).c();
                    }
                    throw w.o(this.b, i2, h3.getSimpleName() + " must include generic type (e.g., " + h3.getSimpleName() + "<String>)", new Object[0]);
                }
                if (h3.isArray()) {
                    return new n.C0058n(this.a.i(a(h3.getComponentType()), annotationArr), encoded2).b();
                }
                return new n.C0058n(this.a.i(type, annotationArr), encoded2);
            }
            if (annotation instanceof s.z.u) {
                j(i2, type);
                Class<?> h4 = w.h(type);
                this.f682l = true;
                if (Map.class.isAssignableFrom(h4)) {
                    Type i3 = w.i(type, h4, Map.class);
                    if (i3 instanceof ParameterizedType) {
                        ParameterizedType parameterizedType = (ParameterizedType) i3;
                        Type g2 = w.g(0, parameterizedType);
                        if (String.class == g2) {
                            return new n.m(this.b, i2, this.a.i(w.g(1, parameterizedType), annotationArr), ((s.z.u) annotation).encoded());
                        }
                        throw w.o(this.b, i2, "@QueryMap keys must be of type String: " + g2, new Object[0]);
                    }
                    throw w.o(this.b, i2, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw w.o(this.b, i2, "@QueryMap parameter type must be Map.", new Object[0]);
            }
            if (annotation instanceof s.z.i) {
                j(i2, type);
                String value3 = ((s.z.i) annotation).value();
                Class<?> h5 = w.h(type);
                if (Iterable.class.isAssignableFrom(h5)) {
                    if (type instanceof ParameterizedType) {
                        return new n.f(value3, this.a.i(w.g(0, (ParameterizedType) type), annotationArr)).c();
                    }
                    throw w.o(this.b, i2, h5.getSimpleName() + " must include generic type (e.g., " + h5.getSimpleName() + "<String>)", new Object[0]);
                }
                if (h5.isArray()) {
                    return new n.f(value3, this.a.i(a(h5.getComponentType()), annotationArr)).b();
                }
                return new n.f(value3, this.a.i(type, annotationArr));
            }
            if (annotation instanceof s.z.j) {
                if (type == y.class) {
                    return new n.h(this.b, i2);
                }
                j(i2, type);
                Class<?> h6 = w.h(type);
                if (Map.class.isAssignableFrom(h6)) {
                    Type i4 = w.i(type, h6, Map.class);
                    if (i4 instanceof ParameterizedType) {
                        ParameterizedType parameterizedType2 = (ParameterizedType) i4;
                        Type g3 = w.g(0, parameterizedType2);
                        if (String.class == g3) {
                            return new n.g(this.b, i2, this.a.i(w.g(1, parameterizedType2), annotationArr));
                        }
                        throw w.o(this.b, i2, "@HeaderMap keys must be of type String: " + g3, new Object[0]);
                    }
                    throw w.o(this.b, i2, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw w.o(this.b, i2, "@HeaderMap parameter type must be Map.", new Object[0]);
            }
            if (annotation instanceof s.z.c) {
                j(i2, type);
                if (this.f686p) {
                    s.z.c cVar = (s.z.c) annotation;
                    String value4 = cVar.value();
                    boolean encoded3 = cVar.encoded();
                    this.f676f = true;
                    Class<?> h7 = w.h(type);
                    if (Iterable.class.isAssignableFrom(h7)) {
                        if (type instanceof ParameterizedType) {
                            return new n.d(value4, this.a.i(w.g(0, (ParameterizedType) type), annotationArr), encoded3).c();
                        }
                        throw w.o(this.b, i2, h7.getSimpleName() + " must include generic type (e.g., " + h7.getSimpleName() + "<String>)", new Object[0]);
                    }
                    if (h7.isArray()) {
                        return new n.d(value4, this.a.i(a(h7.getComponentType()), annotationArr), encoded3).b();
                    }
                    return new n.d(value4, this.a.i(type, annotationArr), encoded3);
                }
                throw w.o(this.b, i2, "@Field parameters can only be used with form encoding.", new Object[0]);
            }
            if (annotation instanceof s.z.d) {
                j(i2, type);
                if (this.f686p) {
                    Class<?> h8 = w.h(type);
                    if (Map.class.isAssignableFrom(h8)) {
                        Type i5 = w.i(type, h8, Map.class);
                        if (i5 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType3 = (ParameterizedType) i5;
                            Type g4 = w.g(0, parameterizedType3);
                            if (String.class == g4) {
                                h i6 = this.a.i(w.g(1, parameterizedType3), annotationArr);
                                this.f676f = true;
                                return new n.e(this.b, i2, i6, ((s.z.d) annotation).encoded());
                            }
                            throw w.o(this.b, i2, "@FieldMap keys must be of type String: " + g4, new Object[0]);
                        }
                        throw w.o(this.b, i2, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw w.o(this.b, i2, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                throw w.o(this.b, i2, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
            }
            if (annotation instanceof s.z.q) {
                j(i2, type);
                if (this.f687q) {
                    s.z.q qVar = (s.z.q) annotation;
                    this.f677g = true;
                    String value5 = qVar.value();
                    Class<?> h9 = w.h(type);
                    if (value5.isEmpty()) {
                        if (Iterable.class.isAssignableFrom(h9)) {
                            if (type instanceof ParameterizedType) {
                                if (d0.b.class.isAssignableFrom(w.h(w.g(0, (ParameterizedType) type)))) {
                                    return n.o.a.c();
                                }
                                throw w.o(this.b, i2, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                            }
                            throw w.o(this.b, i2, h9.getSimpleName() + " must include generic type (e.g., " + h9.getSimpleName() + "<String>)", new Object[0]);
                        }
                        if (h9.isArray()) {
                            if (d0.b.class.isAssignableFrom(h9.getComponentType())) {
                                return n.o.a.b();
                            }
                            throw w.o(this.b, i2, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        if (d0.b.class.isAssignableFrom(h9)) {
                            return n.o.a;
                        }
                        throw w.o(this.b, i2, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    y g5 = y.g("Content-Disposition", "form-data; name=\"" + value5 + "\"", HttpHeaders.Names.CONTENT_TRANSFER_ENCODING, qVar.encoding());
                    if (Iterable.class.isAssignableFrom(h9)) {
                        if (type instanceof ParameterizedType) {
                            Type g6 = w.g(0, (ParameterizedType) type);
                            if (!d0.b.class.isAssignableFrom(w.h(g6))) {
                                return new n.i(this.b, i2, g5, this.a.g(g6, annotationArr, this.c)).c();
                            }
                            throw w.o(this.b, i2, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                        throw w.o(this.b, i2, h9.getSimpleName() + " must include generic type (e.g., " + h9.getSimpleName() + "<String>)", new Object[0]);
                    }
                    if (h9.isArray()) {
                        Class<?> a = a(h9.getComponentType());
                        if (!d0.b.class.isAssignableFrom(a)) {
                            return new n.i(this.b, i2, g5, this.a.g(a, annotationArr, this.c)).b();
                        }
                        throw w.o(this.b, i2, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    if (!d0.b.class.isAssignableFrom(h9)) {
                        return new n.i(this.b, i2, g5, this.a.g(type, annotationArr, this.c));
                    }
                    throw w.o(this.b, i2, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                }
                throw w.o(this.b, i2, "@Part parameters can only be used with multipart encoding.", new Object[0]);
            }
            if (annotation instanceof s.z.r) {
                j(i2, type);
                if (this.f687q) {
                    this.f677g = true;
                    Class<?> h10 = w.h(type);
                    if (Map.class.isAssignableFrom(h10)) {
                        Type i7 = w.i(type, h10, Map.class);
                        if (i7 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType4 = (ParameterizedType) i7;
                            Type g7 = w.g(0, parameterizedType4);
                            if (String.class == g7) {
                                Type g8 = w.g(1, parameterizedType4);
                                if (!d0.b.class.isAssignableFrom(w.h(g8))) {
                                    return new n.j(this.b, i2, this.a.g(g8, annotationArr, this.c), ((s.z.r) annotation).encoding());
                                }
                                throw w.o(this.b, i2, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                            }
                            throw w.o(this.b, i2, "@PartMap keys must be of type String: " + g7, new Object[0]);
                        }
                        throw w.o(this.b, i2, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw w.o(this.b, i2, "@PartMap parameter type must be Map.", new Object[0]);
                }
                throw w.o(this.b, i2, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
            }
            if (annotation instanceof s.z.a) {
                j(i2, type);
                if (!this.f686p && !this.f687q) {
                    if (!this.f678h) {
                        try {
                            h g9 = this.a.g(type, annotationArr, this.c);
                            this.f678h = true;
                            return new n.c(this.b, i2, g9);
                        } catch (RuntimeException e) {
                            throw w.p(this.b, e, i2, "Unable to create @Body converter for %s", type);
                        }
                    }
                    throw w.o(this.b, i2, "Multiple @Body method annotations found.", new Object[0]);
                }
                throw w.o(this.b, i2, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
            }
            if (!(annotation instanceof x)) {
                return null;
            }
            j(i2, type);
            Class<?> h11 = w.h(type);
            for (int i8 = i2 - 1; i8 >= 0; i8--) {
                n<?> nVar = this.v[i8];
                if ((nVar instanceof n.q) && ((n.q) nVar).a.equals(h11)) {
                    throw w.o(this.b, i2, "@Tag type " + h11.getName() + " is duplicate of parameter #" + (i8 + 1) + " and would always overwrite its value.", new Object[0]);
                }
            }
            return new n.q(h11);
        }

        public final void i(int i2, String str) {
            if (y.matcher(str).matches()) {
                if (!this.u.contains(str)) {
                    throw w.o(this.b, i2, "URL \"%s\" does not contain \"{%s}\".", this.f688r, str);
                }
                return;
            }
            throw w.o(this.b, i2, "@Path parameter name must match %s. Found: %s", x.pattern(), str);
        }

        public final void j(int i2, Type type) {
            if (w.j(type)) {
                throw w.o(this.b, i2, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
    }

    public q(a aVar) {
        this.a = aVar.b;
        this.b = aVar.a.c;
        this.c = aVar.f684n;
        this.d = aVar.f688r;
        this.e = aVar.f689s;
        this.f670f = aVar.f690t;
        this.f671g = aVar.f685o;
        this.f672h = aVar.f686p;
        this.f673i = aVar.f687q;
        this.f674j = aVar.v;
        this.f675k = aVar.w;
    }

    public static q b(s sVar, Method method) {
        return new a(sVar, method).b();
    }

    public g0 a(Object[] objArr) {
        n<?>[] nVarArr = this.f674j;
        int length = objArr.length;
        if (length == nVarArr.length) {
            p pVar = new p(this.c, this.b, this.d, this.e, this.f670f, this.f671g, this.f672h, this.f673i);
            if (this.f675k) {
                length--;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i2 = 0; i2 < length; i2++) {
                arrayList.add(objArr[i2]);
                nVarArr[i2].a(pVar, objArr[i2]);
            }
            g0.a k2 = pVar.k();
            k2.j(k.class, new k(this.a, arrayList));
            return k2.b();
        }
        throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + nVarArr.length + ")");
    }
}
