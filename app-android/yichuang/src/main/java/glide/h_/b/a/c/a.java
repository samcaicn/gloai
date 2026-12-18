package glide.h_.b.a.c;

import android.content.Context;
import android.text.TextUtils;
import java.util.List;

/* compiled from: LogHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class a {
    public String a;
    public b b;

    /* renamed from: c, reason: collision with root package name */
    public d f1339c;

    /* renamed from: d, reason: collision with root package name */
    public String f1340d;

    /* renamed from: e, reason: collision with root package name */
    public c f1341e;

    /* renamed from: f, reason: collision with root package name */
    public long f1342f;

    /* compiled from: LogHandler.java */
    /* renamed from: glide.h_.b.a.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static abstract class AbstractC0075a implements b {
        @Override // glide.h_.b.a.c.a.b
        public long f() {
            return 604800000L;
        }
    }

    /* compiled from: LogHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface b {
        String a();

        List<String> b();

        int c();

        long d();

        String e();

        long f();
    }

    /* compiled from: LogHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface c {
        boolean a();

        long b();

        boolean c();
    }

    public a(Context context, b bVar, c cVar) {
        this.b = bVar;
        this.f1341e = cVar;
        if (bVar == null) {
            throw new IllegalArgumentException("config is null.");
        }
        if (cVar != null) {
            String a = bVar.a();
            this.a = a;
            if (!TextUtils.isEmpty(a)) {
                d a2 = d.a(context);
                this.f1339c = a2;
                a2.d(this.a, this);
                return;
            }
            throw new IllegalArgumentException("type is empty.");
        }
        throw new IllegalArgumentException("responseConfig is null");
    }

    public long a() {
        return this.f1342f;
    }

    public void b(long j) {
        this.f1342f = j;
    }

    public void c(byte[] bArr, boolean z) {
    }

    public boolean d(String str) {
        return f(glide.h_.b.a.c.c.c(str));
    }

    public abstract boolean e(String str, byte[] bArr);

    public boolean f(byte[] bArr) {
        return this.f1339c.f(this.a, bArr);
    }

    public b g() {
        return this.b;
    }

    public void h(String str) {
        this.f1340d = str;
    }

    public c i() {
        return this.f1341e;
    }

    public String j() {
        return this.f1340d;
    }
}
