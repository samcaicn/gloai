package com.facebook.imagepipeline.c;

import android.net.Uri;
import com.bytedance.frameworks.baselib.network.http.util.HttpHost;
import javax.annotation.Nullable;

/* compiled from: DefaultCacheKeyFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j implements f {
    private static j a;
    private boolean b = false;
    private boolean c = false;
    private String[] d = null;

    public Uri a(Uri uri) {
        return uri;
    }

    public static synchronized j a() {
        j jVar;
        synchronized (j.class) {
            if (a == null) {
                a = new j();
            }
            jVar = a;
        }
        return jVar;
    }

    @Override // com.facebook.imagepipeline.c.f
    public com.facebook.cache.a.d a(com.facebook.imagepipeline.k.b bVar, Object obj) {
        return new c(b(a(bVar.b())), bVar.g(), bVar.h(), bVar.j(), null, null, obj);
    }

    @Override // com.facebook.imagepipeline.c.f
    public com.facebook.cache.a.d b(com.facebook.imagepipeline.k.b bVar, Object obj) {
        com.facebook.cache.a.d dVar;
        String str;
        com.facebook.imagepipeline.k.d u = bVar.u();
        if (u != null) {
            com.facebook.cache.a.d b = u.b();
            str = u.getClass().getName();
            dVar = b;
        } else {
            dVar = null;
            str = null;
        }
        return new c(b(a(bVar.b())), bVar.g(), bVar.h(), bVar.j(), dVar, str, obj);
    }

    @Override // com.facebook.imagepipeline.c.f
    public com.facebook.cache.a.d c(com.facebook.imagepipeline.k.b bVar, @Nullable Object obj) {
        return a(bVar, bVar.b(), obj);
    }

    @Override // com.facebook.imagepipeline.c.f
    public com.facebook.cache.a.d a(com.facebook.imagepipeline.k.b bVar, Uri uri, @Nullable Object obj) {
        return new com.facebook.cache.a.i(b(a(uri)));
    }

    @Override // com.facebook.imagepipeline.c.f
    public com.facebook.cache.a.d d(com.facebook.imagepipeline.k.b bVar, @Nullable Object obj) {
        return new u(a(bVar.b()).toString(), bVar.g(), bVar.t());
    }

    public String b(Uri uri) {
        if (this.b) {
            return c(uri);
        }
        return uri.toString();
    }

    private String c(Uri uri) {
        if (uri == null) {
            return "";
        }
        if (!HttpHost.DEFAULT_SCHEME_NAME.equals(uri.getScheme()) && !"https".equals(uri.getScheme())) {
            return uri.toString();
        }
        String[] strArr = this.d;
        if (strArr == null || strArr.length <= 0) {
            return uri.toString();
        }
        String host = uri.getHost();
        if (host != null) {
            for (String str : this.d) {
                if (str != null && host.endsWith(str)) {
                    return d(uri);
                }
            }
        }
        return uri.toString();
    }

    private String d(Uri uri) {
        StringBuilder sb = new StringBuilder();
        sb.append(uri.getScheme());
        sb.append(":");
        if (uri.getEncodedAuthority() != null) {
            sb.append("//");
        }
        String encodedPath = uri.getEncodedPath();
        if (encodedPath != null) {
            sb.append(encodedPath);
        }
        if (this.c) {
            return sb.toString();
        }
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery != null) {
            sb.append("?");
            sb.append(encodedQuery);
        }
        String encodedFragment = uri.getEncodedFragment();
        if (encodedFragment != null) {
            sb.append("#");
            sb.append(encodedFragment);
        }
        return sb.toString();
    }
}
