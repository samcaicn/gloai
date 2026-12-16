package f.g.a.j.k.y;

import android.util.Log;
import f.g.a.h.a;
import f.g.a.j.k.y.a;
import java.io.File;
import java.io.IOException;

/* compiled from: DiskLruCacheWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e implements a {
    public final File b;

    /* renamed from: c, reason: collision with root package name */
    public final long f1175c;

    /* renamed from: e, reason: collision with root package name */
    public f.g.a.h.a f1177e;

    /* renamed from: d, reason: collision with root package name */
    public final c f1176d = new c();
    public final j a = new j();

    @Deprecated
    public e(File file, long j) {
        this.b = file;
        this.f1175c = j;
    }

    public static a c(File file, long j) {
        return new e(file, j);
    }

    @Override // f.g.a.j.k.y.a
    public void a(f.g.a.j.c cVar, a.b bVar) {
        f.g.a.h.a d2;
        String b = this.a.b(cVar);
        this.f1176d.a(b);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + b + " for for Key: " + cVar);
            }
            try {
                d2 = d();
            } catch (IOException e2) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e2);
                }
            }
            if (d2.X(b) != null) {
                return;
            }
            a.c U = d2.U(b);
            if (U != null) {
                try {
                    if (bVar.a(U.f(0))) {
                        U.e();
                    }
                    U.b();
                    return;
                } catch (Throwable th) {
                    U.b();
                    throw th;
                }
            }
            throw new IllegalStateException("Had two simultaneous puts for: " + b);
        } finally {
            this.f1176d.b(b);
        }
    }

    @Override // f.g.a.j.k.y.a
    public File b(f.g.a.j.c cVar) {
        String b = this.a.b(cVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + b + " for for Key: " + cVar);
        }
        try {
            a.e X = d().X(b);
            if (X != null) {
                return X.a(0);
            }
            return null;
        } catch (IOException e2) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e2);
            return null;
        }
    }

    public final synchronized f.g.a.h.a d() {
        if (this.f1177e == null) {
            this.f1177e = f.g.a.h.a.Z(this.b, 1, 1, this.f1175c);
        }
        return this.f1177e;
    }
}
