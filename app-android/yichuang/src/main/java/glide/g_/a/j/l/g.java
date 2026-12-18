package glide.g_.a.j.l;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* compiled from: GlideUrl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g implements glide.g_.a.j.c {
    public final h b;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    public final URL f1195c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f1196d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    public String f1197e;

    /* renamed from: f, reason: collision with root package name */
    @Nullable
    public URL f1198f;

    @Nullable
    public volatile byte[] g;
    public int h;

    public g(URL url) {
        this(url, h.a);
    }

    @Override // glide.g_.a.j.c
    public void a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.f1196d;
        if (str != null) {
            return str;
        }
        URL url = this.f1195c;
        glide.g_.a.p.i.d(url);
        return url.toString();
    }

    public final byte[] d() {
        if (this.g == null) {
            this.g = c().getBytes(glide.g_.a.j.c.a);
        }
        return this.g;
    }

    public Map<String, String> e() {
        return this.b.a();
    }

    @Override // glide.g_.a.j.c
    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return c().equals(gVar.c()) && this.b.equals(gVar.b);
    }

    public final String f() {
        if (TextUtils.isEmpty(this.f1197e)) {
            String str = this.f1196d;
            if (TextUtils.isEmpty(str)) {
                URL url = this.f1195c;
                glide.g_.a.p.i.d(url);
                str = url.toString();
            }
            this.f1197e = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f1197e;
    }

    public final URL g() {
        if (this.f1198f == null) {
            this.f1198f = new URL(f());
        }
        return this.f1198f;
    }

    public URL h() {
        return g();
    }

    @Override // glide.g_.a.j.c
    public int hashCode() {
        if (this.h == 0) {
            int hashCode = c().hashCode();
            this.h = hashCode;
            this.h = (hashCode * 31) + this.b.hashCode();
        }
        return this.h;
    }

    public String toString() {
        return c();
    }

    public g(String str) {
        this(str, h.a);
    }

    public g(URL url, h hVar) {
        glide.g_.a.p.i.d(url);
        this.f1195c = url;
        this.f1196d = null;
        glide.g_.a.p.i.d(hVar);
        this.b = hVar;
    }

    public g(String str, h hVar) {
        this.f1195c = null;
        glide.g_.a.p.i.b(str);
        this.f1196d = str;
        glide.g_.a.p.i.d(hVar);
        this.b = hVar;
    }
}
