package f.b.a.t;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.core.util.Pair;
import com.airbnb.lottie.network.FileExtension;
import f.b.a.d;
import f.b.a.e;
import f.b.a.l;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.zip.ZipInputStream;

/* compiled from: NetworkFetcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b {
    public final Context a;
    public final String b;

    /* renamed from: c, reason: collision with root package name */
    public final a f765c;

    public b(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = str;
        this.f765c = new a(applicationContext, str);
    }

    public static l<d> e(Context context, String str) {
        return new b(context, str).d();
    }

    @Nullable
    @WorkerThread
    public final d a() {
        l<d> h;
        Pair<FileExtension, InputStream> a = this.f765c.a();
        if (a == null) {
            return null;
        }
        FileExtension fileExtension = (FileExtension) a.first;
        InputStream inputStream = (InputStream) a.second;
        if (fileExtension == FileExtension.ZIP) {
            h = e.r(new ZipInputStream(inputStream), this.b);
        } else {
            h = e.h(inputStream, this.b);
        }
        if (h.b() != null) {
            return h.b();
        }
        return null;
    }

    @WorkerThread
    public final l<d> b() {
        try {
            return c();
        } catch (IOException e2) {
            return new l<>((Throwable) e2);
        }
    }

    @WorkerThread
    public final l c() {
        f.b.a.v.d.a("Fetching " + this.b);
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.b).openConnection();
        httpURLConnection.setRequestMethod("GET");
        try {
            httpURLConnection.connect();
            if (httpURLConnection.getErrorStream() == null && httpURLConnection.getResponseCode() == 200) {
                l<d> g = g(httpURLConnection);
                StringBuilder sb = new StringBuilder();
                sb.append("Completed fetch from network. Success: ");
                sb.append(g.b() != null);
                f.b.a.v.d.a(sb.toString());
                return g;
            }
            return new l((Throwable) new IllegalArgumentException("Unable to fetch " + this.b + ". Failed with " + httpURLConnection.getResponseCode() + "\n" + f(httpURLConnection)));
        } catch (Exception e2) {
            return new l((Throwable) e2);
        } finally {
            httpURLConnection.disconnect();
        }
    }

    @WorkerThread
    public l<d> d() {
        d a = a();
        if (a != null) {
            return new l<>(a);
        }
        f.b.a.v.d.a("Animation for " + this.b + " not found in cache. Fetching from network.");
        return b();
    }

    public final String f(HttpURLConnection httpURLConnection) {
        httpURLConnection.getResponseCode();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        sb.append(readLine);
                        sb.append('\n');
                    } else {
                        try {
                            break;
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception e2) {
                    throw e2;
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        }
        bufferedReader.close();
        return sb.toString();
    }

    @Nullable
    public final l<d> g(HttpURLConnection httpURLConnection) {
        FileExtension fileExtension;
        l<d> h;
        String contentType = httpURLConnection.getContentType();
        if (contentType == null) {
            contentType = "application/json";
        }
        if (contentType.contains("application/zip")) {
            f.b.a.v.d.a("Handling zip response.");
            fileExtension = FileExtension.ZIP;
            h = e.r(new ZipInputStream(new FileInputStream(this.f765c.e(httpURLConnection.getInputStream(), fileExtension))), this.b);
        } else {
            f.b.a.v.d.a("Received json response.");
            fileExtension = FileExtension.JSON;
            h = e.h(new FileInputStream(new File(this.f765c.e(httpURLConnection.getInputStream(), fileExtension).getAbsolutePath())), this.b);
        }
        if (h.b() != null) {
            this.f765c.d(fileExtension);
        }
        return h;
    }
}
