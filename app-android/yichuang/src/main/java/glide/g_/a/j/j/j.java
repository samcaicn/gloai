package glide.g_.a.j.j;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import glide.g_.a.j.j.d;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* compiled from: HttpUrlFetcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class j implements d<InputStream> {

    @VisibleForTesting
    public static final b g = new a();
    public final glide.g_.a.j.l.g a;
    public final int b;

    /* renamed from: c, reason: collision with root package name */
    public final b f1087c;

    /* renamed from: d, reason: collision with root package name */
    public HttpURLConnection f1088d;

    /* renamed from: e, reason: collision with root package name */
    public InputStream f1089e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f1090f;

    /* compiled from: HttpUrlFetcher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements b {
        @Override // glide.g_.a.j.j.j.b
        public HttpURLConnection a(URL url) {
            return (HttpURLConnection) url.openConnection();
        }
    }

    /* compiled from: HttpUrlFetcher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface b {
        HttpURLConnection a(URL url);
    }

    public j(glide.g_.a.j.l.g gVar, int i) {
        this(gVar, i, g);
    }

    public static boolean e(int i) {
        return i / 100 == 2;
    }

    public static boolean f(int i) {
        return i / 100 == 3;
    }

    @Override // glide.g_.a.j.j.d
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // glide.g_.a.j.j.d
    public void b() {
        InputStream inputStream = this.f1089e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f1088d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f1088d = null;
    }

    public final InputStream c(HttpURLConnection httpURLConnection) {
        if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
            this.f1089e = glide.g_.a.p.b.c(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
        } else {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
            }
            this.f1089e = httpURLConnection.getInputStream();
        }
        return this.f1089e;
    }

    @Override // glide.g_.a.j.j.d
    public void cancel() {
        this.f1090f = true;
    }

    @Override // glide.g_.a.j.j.d
    public void d(@NonNull Priority priority, @NonNull d.a<? super InputStream> aVar) {
        StringBuilder sb;
        long b2 = glide.g_.a.p.e.b();
        try {
            try {
                aVar.e(g(this.a.h(), 0, null, this.a.e()));
            } catch (IOException e2) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e2);
                }
                aVar.c(e2);
                if (!Log.isLoggable("HttpUrlFetcher", 2)) {
                    return;
                } else {
                    sb = new StringBuilder();
                }
            }
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb = new StringBuilder();
                sb.append("Finished http url fetcher fetch in ");
                sb.append(glide.g_.a.p.e.a(b2));
                Log.v("HttpUrlFetcher", sb.toString());
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + glide.g_.a.p.e.a(b2));
            }
            throw th;
        }
    }

    public final InputStream g(URL url, int i, URL url2, Map<String, String> map) {
        if (i < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new HttpException("In re-direct loop");
                    }
                } catch (URISyntaxException unused) {
                }
            }
            this.f1088d = this.f1087c.a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f1088d.addRequestProperty(entry.getKey(), entry.getValue());
            }
            this.f1088d.setConnectTimeout(this.b);
            this.f1088d.setReadTimeout(this.b);
            this.f1088d.setUseCaches(false);
            this.f1088d.setDoInput(true);
            this.f1088d.setInstanceFollowRedirects(false);
            this.f1088d.connect();
            this.f1089e = this.f1088d.getInputStream();
            if (this.f1090f) {
                return null;
            }
            int responseCode = this.f1088d.getResponseCode();
            if (e(responseCode)) {
                return c(this.f1088d);
            }
            if (!f(responseCode)) {
                if (responseCode == -1) {
                    throw new HttpException(responseCode);
                }
                throw new HttpException(this.f1088d.getResponseMessage(), responseCode);
            }
            String headerField = this.f1088d.getHeaderField("Location");
            if (!TextUtils.isEmpty(headerField)) {
                URL url3 = new URL(url, headerField);
                b();
                return g(url3, i + 1, url, map);
            }
            throw new HttpException("Received empty or null redirect url");
        }
        throw new HttpException("Too many (> 5) redirects!");
    }

    @Override // glide.g_.a.j.j.d
    @NonNull
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }

    @VisibleForTesting
    public j(glide.g_.a.j.l.g gVar, int i, b bVar) {
        this.a = gVar;
        this.b = i;
        this.f1087c = bVar;
    }
}
