package com.lansosdk.svga;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.lansosdk.svga.proto.MovieEntity;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.text.StringsKt__StringsKt;
import l.h;
import l.p.l;
import org.json.JSONObject;

/* compiled from: SVGAParser.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class SVGAParser {
    public int a;
    public boolean b;
    public Context c;
    public volatile int d;
    public volatile int e;
    public static final b i = new b(null);

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicInteger f0f = new AtomicInteger(0);
    public static SVGAParser g = new SVGAParser(null);
    public static ExecutorService h = Executors.newCachedThreadPool(a.a);

    /* compiled from: SVGAParser.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class a implements ThreadFactory {
        public static final a a = new a();

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "SVGAParser-Thread-" + SVGAParser.f0f.getAndIncrement());
        }
    }

    /* compiled from: SVGAParser.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class b {
        public b() {
        }

        public final ExecutorService a() {
            return SVGAParser.h;
        }

        public final SVGAParser b() {
            return SVGAParser.g;
        }

        public /* synthetic */ b(l.m.b.d dVar) {
            this();
        }
    }

    /* compiled from: SVGAParser.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a();

        void b(SVGAVideoEntity sVGAVideoEntity);
    }

    /* compiled from: SVGAParser.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface d {
        void a(List<? extends File> list);
    }

    /* compiled from: SVGAParser.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class e implements Runnable {
        public final /* synthetic */ String b;
        public final /* synthetic */ c c;
        public final /* synthetic */ d d;

        public e(String str, c cVar, d dVar) {
            this.b = str;
            this.c = cVar;
            this.d = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                SVGAParser.this.q(new FileInputStream(this.b), SVGACache.c.c(this.b), this.c, true, this.d, this.b);
            } catch (Exception e) {
                SVGAParser.this.w(e, this.c, this.b);
            }
        }
    }

    /* compiled from: SVGAParser.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class f implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ c b;
        public final /* synthetic */ SVGAVideoEntity c;

        public f(String str, c cVar, SVGAVideoEntity sVGAVideoEntity) {
            this.a = str;
            this.b = cVar;
            this.c = sVGAVideoEntity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            glide.q_.b.j.f.c_.a.e("SVGAParser", "================ " + this.a + " parser complete ================");
            c cVar = this.b;
            if (cVar != null) {
                cVar.b(this.c);
            }
        }
    }

    /* compiled from: SVGAParser.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class g implements Runnable {
        public final /* synthetic */ c a;

        public g(c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = this.a;
            if (cVar != null) {
                cVar.a();
            }
        }
    }

    public SVGAParser(Context context) {
        this.c = context != null ? context.getApplicationContext() : null;
        SVGACache.c.i(context);
    }

    public final void A(InputStream inputStream, String str) {
        glide.q_.b.j.f.c_.a.e("SVGAParser", "================ unzip prepare ================");
        File b2 = SVGACache.c.b(str);
        b2.mkdirs();
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                ZipInputStream zipInputStream = new ZipInputStream(bufferedInputStream);
                while (true) {
                    try {
                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                        if (nextEntry != null) {
                            String name = nextEntry.getName();
                            l.m.b.f.b(name, "zipItem.name");
                            if (!StringsKt__StringsKt.l(name, "../", false, 2, (Object) null)) {
                                String name2 = nextEntry.getName();
                                l.m.b.f.b(name2, "zipItem.name");
                                if (!StringsKt__StringsKt.l(name2, "/", false, 2, (Object) null)) {
                                    File file = new File(b2, nextEntry.getName());
                                    String absolutePath = b2.getAbsolutePath();
                                    l.m.b.f.b(absolutePath, "cacheDir.absolutePath");
                                    s(file, absolutePath);
                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                    try {
                                        byte[] bArr = new byte[2048];
                                        while (true) {
                                            int read = zipInputStream.read(bArr);
                                            if (read <= 0) {
                                                break;
                                            } else {
                                                fileOutputStream.write(bArr, 0, read);
                                            }
                                        }
                                        h hVar = h.a;
                                        l.l.a.a(fileOutputStream, (Throwable) null);
                                        glide.q_.b.j.f.c_.a.b("SVGAParser", "================ unzip complete ================");
                                        zipInputStream.closeEntry();
                                    } finally {
                                    }
                                }
                            }
                        } else {
                            h hVar2 = h.a;
                            l.l.a.a(zipInputStream, (Throwable) null);
                            l.l.a.a(bufferedInputStream, (Throwable) null);
                            return;
                        }
                    } finally {
                    }
                }
            } finally {
            }
        } catch (Exception e2) {
            glide.q_.b.j.f.c cVar = glide.q_.b.j.f.c_.a;
            cVar.b("SVGAParser", "================ unzip error ================");
            cVar.c("SVGAParser", "error", e2);
            SVGACache sVGACache = SVGACache.c;
            String absolutePath2 = b2.getAbsolutePath();
            l.m.b.f.b(absolutePath2, "cacheDir.absolutePath");
            sVGACache.e(absolutePath2);
            b2.delete();
            throw e2;
        }
    }

    public final void p(String str, c cVar, String str2) {
        FileInputStream fileInputStream;
        glide.q_.b.j.f.c cVar2 = glide.q_.b.j.f.c_.a;
        cVar2.e("SVGAParser", "================ decode " + str2 + " from cache ================");
        StringBuilder sb = new StringBuilder();
        sb.append("decodeFromCacheKey called with cacheKey : ");
        sb.append(str);
        cVar2.a("SVGAParser", sb.toString());
        if (this.c == null) {
            cVar2.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        try {
            File b2 = SVGACache.c.b(str);
            File file = new File(b2, "movie.binary");
            if (!file.isFile()) {
                file = null;
            }
            if (file != null) {
                try {
                    cVar2.e("SVGAParser", "binary change to entity");
                    fileInputStream = new FileInputStream(file);
                    try {
                        cVar2.e("SVGAParser", "binary change to entity success");
                        Object d2 = MovieEntity.ADAPTER.d(fileInputStream);
                        l.m.b.f.b(d2, "MovieEntity.ADAPTER.decode(it)");
                        v(new SVGAVideoEntity((MovieEntity) d2, b2, this.d, this.e), cVar, str2);
                        h hVar = h.a;
                        l.l.a.a(fileInputStream, (Throwable) null);
                    } finally {
                    }
                } catch (Exception e2) {
                    glide.q_.b.j.f.c_.a.c("SVGAParser", "binary change to entity fail", e2);
                    b2.delete();
                    file.delete();
                    throw e2;
                }
            }
            File file2 = new File(b2, "movie.spec");
            if (!file2.isFile()) {
                file2 = null;
            }
            if (file2 == null) {
                return;
            }
            try {
                cVar2.e("SVGAParser", "spec change to entity");
                fileInputStream = new FileInputStream(file2);
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[2048];
                        while (true) {
                            int read = fileInputStream.read(bArr, 0, 2048);
                            if (read == -1) {
                                JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                                glide.q_.b.j.f.c_.a.e("SVGAParser", "spec change to entity success");
                                v(new SVGAVideoEntity(jSONObject, b2, this.d, this.e), cVar, str2);
                                h hVar2 = h.a;
                                l.l.a.a(byteArrayOutputStream, (Throwable) null);
                                l.l.a.a(fileInputStream, (Throwable) null);
                                return;
                            }
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                    } finally {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } catch (Exception e3) {
                glide.q_.b.j.f.c_.a.c("SVGAParser", str2 + " movie.spec change to entity fail", e3);
                b2.delete();
                file2.delete();
                throw e3;
            }
        } catch (Exception e4) {
            w(e4, cVar, str2);
        }
    }

    public final void q(InputStream inputStream, String str, c cVar, boolean z, d dVar, String str2) {
        l.m.b.f.f(inputStream, "inputStream");
        l.m.b.f.f(str, "cacheKey");
        if (this.c == null) {
            glide.q_.b.j.f.c_.a.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        glide.q_.b.j.f.c_.a.e("SVGAParser", "================ decode " + str2 + " from input stream ================");
        h.execute(new SVGAParser$decodeFromInputStream$1(this, inputStream, str, cVar, str2, dVar, z));
    }

    public final void r(String str, c cVar, d dVar) {
        l.m.b.f.f(str, "fullPath");
        if (this.c == null) {
            glide.q_.b.j.f.c_.a.b("SVGAParser", "在配置 SVGAParser context 前, 无法解析 SVGA 文件。");
            return;
        }
        glide.q_.b.j.f.c cVar2 = glide.q_.b.j.f.c_.a;
        cVar2.e("SVGAParser", "================ decode " + str + " from sdcard ================");
        if (!new File(str).exists()) {
            cVar2.e("SVGAParser", "文件不存在 " + str);
            return;
        }
        h.execute(new e(str, cVar, dVar));
    }

    public final void s(File file, String str) {
        String canonicalPath = new File(str).getCanonicalPath();
        String canonicalPath2 = file.getCanonicalPath();
        l.m.b.f.b(canonicalPath2, "outputFileCanonicalPath");
        l.m.b.f.b(canonicalPath, "dstDirCanonicalPath");
        if (l.i(canonicalPath2, canonicalPath, false, 2, (Object) null)) {
            return;
        }
        throw new IOException("Found Zip Path Traversal Vulnerability with " + canonicalPath);
    }

    public final byte[] t(byte[] bArr) {
        Inflater inflater = new Inflater();
        inflater.setInput(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[2048];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int inflate = inflater.inflate(bArr2, 0, 2048);
                if (inflate <= 0) {
                    inflater.end();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    l.l.a.a(byteArrayOutputStream, (Throwable) null);
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr2, 0, inflate);
            } finally {
            }
        }
    }

    public final void u(Context context) {
        l.m.b.f.f(context, "context");
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext;
        SVGACache.c.i(applicationContext);
    }

    public final void v(SVGAVideoEntity sVGAVideoEntity, c cVar, String str) {
        new Handler(Looper.getMainLooper()).post(new f(str, cVar, sVGAVideoEntity));
    }

    public final void w(Exception exc, c cVar, String str) {
        exc.printStackTrace();
        glide.q_.b.j.f.c cVar2 = glide.q_.b.j.f.c_.a;
        cVar2.b("SVGAParser", "================ " + str + " parser error ================");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" parse error");
        cVar2.c("SVGAParser", sb.toString(), exc);
        new Handler(Looper.getMainLooper()).post(new g(cVar));
    }

    public final boolean x(byte[] bArr) {
        return bArr.length > 4 && bArr[0] == 80 && bArr[1] == 75 && bArr[2] == 3 && bArr[3] == 4;
    }

    public final byte[] y(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[2048];
            while (true) {
                int read = inputStream.read(bArr, 0, 2048);
                if (read <= 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    l.l.a.a(byteArrayOutputStream, (Throwable) null);
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } finally {
        }
    }

    public final void z(int i2, int i3) {
        this.d = i2;
        this.e = i3;
    }
}
