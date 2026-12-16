package q.a.b.i;

import java.util.Arrays;

/* compiled from: LongHashMap.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class c<T> {

    /* renamed from: a, reason: collision with root package name */
    public a<T>[] f85626a;

    /* renamed from: b, reason: collision with root package name */
    public int f85627b;

    /* renamed from: c, reason: collision with root package name */
    public int f85628c;

    /* renamed from: d, reason: collision with root package name */
    public int f85629d;

    /* compiled from: LongHashMap.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a<T> {

        /* renamed from: a, reason: collision with root package name */
        public final long f85630a;

        /* renamed from: b, reason: collision with root package name */
        public T f85631b;

        /* renamed from: c, reason: collision with root package name */
        public a<T> f85632c;

        public a(long j2, T t2, a<T> aVar) {
            this.f85630a = j2;
            this.f85631b = t2;
            this.f85632c = aVar;
        }
    }

    public c() {
        this(16);
    }

    public c(int i2) {
        this.f85627b = i2;
        this.f85628c = (i2 * 4) / 3;
        this.f85626a = new a[i2];
    }

    public void a() {
        this.f85629d = 0;
        Arrays.fill(this.f85626a, (Object) null);
    }

    public T b(long j2) {
        for (a<T> aVar = this.f85626a[((((int) j2) ^ ((int) (j2 >>> 32))) & Integer.MAX_VALUE) % this.f85627b]; aVar != null; aVar = aVar.f85632c) {
            if (aVar.f85630a == j2) {
                return aVar.f85631b;
            }
        }
        return null;
    }

    public T c(long j2, T t2) {
        int i2 = ((((int) j2) ^ ((int) (j2 >>> 32))) & Integer.MAX_VALUE) % this.f85627b;
        a<T> aVar = this.f85626a[i2];
        for (a<T> aVar2 = aVar; aVar2 != null; aVar2 = aVar2.f85632c) {
            if (aVar2.f85630a == j2) {
                T t3 = aVar2.f85631b;
                aVar2.f85631b = t2;
                return t3;
            }
        }
        this.f85626a[i2] = new a<>(j2, t2, aVar);
        int i3 = this.f85629d + 1;
        this.f85629d = i3;
        if (i3 <= this.f85628c) {
            return null;
        }
        f(this.f85627b * 2);
        return null;
    }

    public T d(long j2) {
        int i2 = ((((int) j2) ^ ((int) (j2 >>> 32))) & Integer.MAX_VALUE) % this.f85627b;
        a<T> aVar = this.f85626a[i2];
        a<T> aVar2 = null;
        while (aVar != null) {
            a<T> aVar3 = aVar.f85632c;
            if (aVar.f85630a == j2) {
                if (aVar2 == null) {
                    this.f85626a[i2] = aVar3;
                } else {
                    aVar2.f85632c = aVar3;
                }
                this.f85629d--;
                return aVar.f85631b;
            }
            aVar2 = aVar;
            aVar = aVar3;
        }
        return null;
    }

    public void e(int i2) {
        f((i2 * 5) / 3);
    }

    public void f(int i2) {
        a<T>[] aVarArr = new a[i2];
        int length = this.f85626a.length;
        for (int i3 = 0; i3 < length; i3++) {
            a<T> aVar = this.f85626a[i3];
            while (aVar != null) {
                long j2 = aVar.f85630a;
                int i4 = ((((int) (j2 >>> 32)) ^ ((int) j2)) & Integer.MAX_VALUE) % i2;
                a<T> aVar2 = aVar.f85632c;
                aVar.f85632c = aVarArr[i4];
                aVarArr[i4] = aVar;
                aVar = aVar2;
            }
        }
        this.f85626a = aVarArr;
        this.f85627b = i2;
        this.f85628c = (i2 * 4) / 3;
    }
}
