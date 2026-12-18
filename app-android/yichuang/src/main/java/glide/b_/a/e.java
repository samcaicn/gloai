package glide.b_.a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.WorkerThread;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.faceunity.utils.MiscUtil;
import glide.b_.a.u.t;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* compiled from: LottieCompositionFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e {
    public static final Map<String, m<glide.b_.a.d>> a = new HashMap();

    /* compiled from: LottieCompositionFactory.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements h<glide.b_.a.d> {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // glide.b_.a.h
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(glide.b_.a.d dVar) {
            e.a.remove(this.a);
        }
    }

    /* compiled from: LottieCompositionFactory.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b implements h<Throwable> {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // glide.b_.a.h
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th) {
            e.a.remove(this.a);
        }
    }

    /* compiled from: LottieCompositionFactory.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class c implements Callable<l<glide.b_.a.d>> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        public c(Context context, String str) {
            this.a = context;
            this.b = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public l<glide.b_.a.d> call() {
            return glide.b_.a.t.b.e(this.a, this.b);
        }
    }

    /* compiled from: LottieCompositionFactory.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class d implements Callable<l<glide.b_.a.d>> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f639c;

        public d(Context context, String str, String str2) {
            this.a = context;
            this.b = str;
            this.f639c = str2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public l<glide.b_.a.d> call() {
            return e.f(this.a, this.b, this.f639c);
        }
    }

    /* compiled from: LottieCompositionFactory.java */
    /* renamed from: glide.b_.a.e$e, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class CallableC0020e implements Callable<l<glide.b_.a.d>> {
        public final /* synthetic */ WeakReference a;
        public final /* synthetic */ Context b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f640c;

        public CallableC0020e(WeakReference weakReference, Context context, int i) {
            this.a = weakReference;
            this.b = context;
            this.f640c = i;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public l<glide.b_.a.d> call() {
            Context context = (Context) this.a.get();
            if (context == null) {
                context = this.b;
            }
            return e.n(context, this.f640c);
        }
    }

    /* compiled from: LottieCompositionFactory.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class f implements Callable<l<glide.b_.a.d>> {
        public final /* synthetic */ InputStream a;
        public final /* synthetic */ String b;

        public f(InputStream inputStream, String str) {
            this.a = inputStream;
            this.b = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public l<glide.b_.a.d> call() {
            return e.h(this.a, this.b);
        }
    }

    /* compiled from: LottieCompositionFactory.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class g implements Callable<l<glide.b_.a.d>> {
        public final /* synthetic */ glide.b_.a.d a;

        public g(glide.b_.a.d dVar) {
            this.a = dVar;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public l<glide.b_.a.d> call() {
            return new l<>(this.a);
        }
    }

    public static m<glide.b_.a.d> b(@Nullable String str, Callable<l<glide.b_.a.d>> callable) {
        glide.b_.a.d a2 = str == null ? null : glide.b_.a.s.f.b().a(str);
        if (a2 != null) {
            return new m<>(new g(a2));
        }
        if (str != null) {
            Map<String, m<glide.b_.a.d>> map = a;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        m<glide.b_.a.d> mVar = new m<>(callable);
        if (str != null) {
            mVar.f(new a(str));
            mVar.e(new b(str));
            a.put(str, mVar);
        }
        return mVar;
    }

    @Nullable
    public static glide.b_.a.g c(glide.b_.a.d dVar, String str) {
        for (glide.b_.a.g gVar : dVar.i().values()) {
            if (gVar.b().equals(str)) {
                return gVar;
            }
        }
        return null;
    }

    public static m<glide.b_.a.d> d(Context context, String str) {
        return e(context, str, "asset_" + str);
    }

    public static m<glide.b_.a.d> e(Context context, String str, @Nullable String str2) {
        return b(str2, new d(context.getApplicationContext(), str, str2));
    }

    @WorkerThread
    public static l<glide.b_.a.d> f(Context context, String str, @Nullable String str2) {
        try {
            if (str.endsWith(".zip")) {
                return r(new ZipInputStream(context.getAssets().open(str)), str2);
            }
            return h(context.getAssets().open(str), str2);
        } catch (IOException e2) {
            return new l<>((Throwable) e2);
        }
    }

    public static m<glide.b_.a.d> g(InputStream inputStream, @Nullable String str) {
        return b(str, new f(inputStream, str));
    }

    @WorkerThread
    public static l<glide.b_.a.d> h(InputStream inputStream, @Nullable String str) {
        return i(inputStream, str, true);
    }

    @WorkerThread
    public static l<glide.b_.a.d> i(InputStream inputStream, @Nullable String str, boolean z) {
        try {
            return j(JsonReader.T(p.k.d(p.k.k(inputStream))), str);
        } finally {
            if (z) {
                glide.b_.a.v.h.c(inputStream);
            }
        }
    }

    @WorkerThread
    public static l<glide.b_.a.d> j(JsonReader jsonReader, @Nullable String str) {
        return k(jsonReader, str, true);
    }

    public static l<glide.b_.a.d> k(JsonReader jsonReader, @Nullable String str, boolean z) {
        try {
            try {
                glide.b_.a.d a2 = t.a(jsonReader);
                if (str != null) {
                    glide.b_.a.s.f.b().c(str, a2);
                }
                l<glide.b_.a.d> lVar = new l<>(a2);
                if (z) {
                    glide.b_.a.v.h.c(jsonReader);
                }
                return lVar;
            } catch (Exception e2) {
                l<glide.b_.a.d> lVar2 = new l<>(e2);
                if (z) {
                    glide.b_.a.v.h.c(jsonReader);
                }
                return lVar2;
            }
        } catch (Throwable th) {
            if (z) {
                glide.b_.a.v.h.c(jsonReader);
            }
            throw th;
        }
    }

    public static m<glide.b_.a.d> l(Context context, @RawRes int i) {
        return m(context, i, u(context, i));
    }

    public static m<glide.b_.a.d> m(Context context, @RawRes int i, @Nullable String str) {
        return b(str, new CallableC0020e(new WeakReference(context), context.getApplicationContext(), i));
    }

    @WorkerThread
    public static l<glide.b_.a.d> n(Context context, @RawRes int i) {
        return o(context, i, u(context, i));
    }

    @WorkerThread
    public static l<glide.b_.a.d> o(Context context, @RawRes int i, @Nullable String str) {
        try {
            return h(context.getResources().openRawResource(i), str);
        } catch (Resources.NotFoundException e2) {
            return new l<>((Throwable) e2);
        }
    }

    public static m<glide.b_.a.d> p(Context context, String str) {
        return q(context, str, "url_" + str);
    }

    public static m<glide.b_.a.d> q(Context context, String str, @Nullable String str2) {
        return b(str2, new c(context, str));
    }

    @WorkerThread
    public static l<glide.b_.a.d> r(ZipInputStream zipInputStream, @Nullable String str) {
        try {
            return s(zipInputStream, str);
        } finally {
            glide.b_.a.v.h.c(zipInputStream);
        }
    }

    @WorkerThread
    public static l<glide.b_.a.d> s(ZipInputStream zipInputStream, @Nullable String str) {
        HashMap hashMap = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            glide.b_.a.d dVar = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    dVar = k(JsonReader.T(p.k.d(p.k.k(zipInputStream))), null, false).b();
                } else {
                    if (!name.contains(MiscUtil.IMAGE_FORMAT_PNG) && !name.contains(".webp")) {
                        zipInputStream.closeEntry();
                    }
                    hashMap.put(name.split("/")[r1.length - 1], BitmapFactory.decodeStream(zipInputStream));
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (dVar == null) {
                return new l<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                glide.b_.a.g c2 = c(dVar, (String) entry.getKey());
                if (c2 != null) {
                    c2.f(glide.b_.a.v.h.l((Bitmap) entry.getValue(), c2.e(), c2.c()));
                }
            }
            for (Map.Entry<String, glide.b_.a.g> entry2 : dVar.i().entrySet()) {
                if (entry2.getValue().a() == null) {
                    return new l<>((Throwable) new IllegalStateException("There is no image for " + entry2.getValue().b()));
                }
            }
            if (str != null) {
                glide.b_.a.s.f.b().c(str, dVar);
            }
            return new l<>(dVar);
        } catch (IOException e2) {
            return new l<>((Throwable) e2);
        }
    }

    public static boolean t(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static String u(Context context, @RawRes int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        sb.append(t(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }
}
