package f.g_.a;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.GeneratedAppGlideModule;
import com.bumptech.glide.MemoryCategory;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import f.g_.a.j.j.k;
import f.g_.a.j.j.m;
import f.g_.a.j.k.i;
import f.g_.a.j.k.y.h;
import f.g_.a.j.l.a;
import f.g_.a.j.l.b;
import f.g_.a.j.l.d;
import f.g_.a.j.l.e;
import f.g_.a.j.l.f;
import f.g_.a.j.l.k;
import f.g_.a.j.l.s;
import f.g_.a.j.l.t;
import f.g_.a.j.l.u;
import f.g_.a.j.l.v;
import f.g_.a.j.l.w;
import f.g_.a.j.l.x;
import f.g_.a.j.l.y.a;
import f.g_.a.j.l.y.b;
import f.g_.a.j.l.y.c;
import f.g_.a.j.l.y.d;
import f.g_.a.j.l.y.e;
import f.g_.a.j.l.y.f;
import f.g_.a.j.m.d.n;
import f.g_.a.j.m.d.r;
import f.g_.a.j.m.d.u;
import f.g_.a.j.m.d.w;
import f.g_.a.j.m.d.y;
import f.g_.a.j.m.d.z;
import f.g_.a.j.m.e.a;
import f.g_.a.k.k;
import f.g_.a.p.j;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: Glide.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b implements ComponentCallbacks2 {
    public static volatile b i;
    public static volatile boolean j;
    public final f.g_.a.j.k.x.e a;
    public final h b;

    /* renamed from: c, reason: collision with root package name */
    public final d f1035c;

    /* renamed from: d, reason: collision with root package name */
    public final Registry f1036d;

    /* renamed from: e, reason: collision with root package name */
    public final f.g_.a.j.k.x.b f1037e;

    /* renamed from: f, reason: collision with root package name */
    public final k f1038f;
    public final f.g_.a.k.d g;
    public final List<f> h = new ArrayList();

    /* compiled from: Glide.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface a {
        @NonNull
        f.g_.a.n.e build();
    }

    public f.g_.a.j.l.b(@NonNull Context context, @NonNull i iVar, @NonNull h hVar, @NonNull f.g_.a.j.k.x.e eVar, @NonNull f.g_.a.j.k.x.b bVar, @NonNull k kVar, @NonNull f.g_.a.k.d dVar, int i2, @NonNull a aVar, @NonNull Map<Class<?>, g<?, ?>> map, @NonNull List<f.g_.a.n.d<Object>> list, boolean z, boolean z2) {
        f.g_.a.j.g gVar;
        f.g_.a.j.g wVar;
        f.g_.a.j.m.f.d dVar2;
        MemoryCategory memoryCategory = MemoryCategory.NORMAL;
        this.a = eVar;
        this.f1037e = bVar;
        this.b = hVar;
        this.f1038f = kVar;
        this.g = dVar;
        Resources resources = context.getResources();
        Registry registry = new Registry();
        this.f1036d = registry;
        registry.o(new DefaultImageHeaderParser());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 27) {
            registry.o(new n());
        }
        List g = registry.g();
        f.g_.a.j.m.h.a aVar2 = new f.g_.a.j.m.h.a(context, g, eVar, bVar);
        f.g_.a.j.g<ParcelFileDescriptor, Bitmap> h = z.h(eVar);
        f.g_.a.j.m.d.k kVar2 = new f.g_.a.j.m.d.k(registry.g(), resources.getDisplayMetrics(), eVar, bVar);
        if (z2 && i3 >= 28) {
            wVar = new r();
            gVar = new f.g_.a.j.m.d.h();
        } else {
            gVar = new f.g_.a.j.m.d.g(kVar2);
            wVar = new w(kVar2, bVar);
        }
        f.g_.a.j.m.f.d dVar3 = new f.g_.a.j.m.f.d(context);
        s.c cVar = new s.c(resources);
        s.d dVar4 = new s.d(resources);
        s.b bVar2 = new s.b(resources);
        s.a aVar3 = new s.a(resources);
        f.g_.a.j.m.d.c cVar2 = new f.g_.a.j.m.d.c(bVar);
        f.g_.a.j.m.i.a aVar4 = new f.g_.a.j.m.i.a();
        f.g_.a.j.m.i.d dVar5 = new f.g_.a.j.m.i.d();
        ContentResolver contentResolver = context.getContentResolver();
        registry.a(ByteBuffer.class, new f.g_.a.j.l.c());
        registry.a(InputStream.class, new t(bVar));
        registry.e("Bitmap", ByteBuffer.class, Bitmap.class, gVar);
        registry.e("Bitmap", InputStream.class, Bitmap.class, wVar);
        if (m.c()) {
            dVar2 = dVar3;
            registry.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new f.g_.a.j.m.d.t(kVar2));
        } else {
            dVar2 = dVar3;
        }
        registry.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, h);
        registry.e("Bitmap", AssetFileDescriptor.class, Bitmap.class, z.c(eVar));
        registry.d(Bitmap.class, Bitmap.class, v.a.a());
        registry.e("Bitmap", Bitmap.class, Bitmap.class, new y());
        registry.b(Bitmap.class, cVar2);
        registry.e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new f.g_.a.j.m.d.a(resources, gVar));
        registry.e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new f.g_.a.j.m.d.a(resources, wVar));
        registry.e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new f.g_.a.j.m.d.a(resources, h));
        registry.b(BitmapDrawable.class, new f.g_.a.j.m.d.b(eVar, cVar2));
        registry.e("Gif", InputStream.class, GifDrawable.class, new f.g_.a.j.m.h.i(g, aVar2, bVar));
        registry.e("Gif", ByteBuffer.class, GifDrawable.class, aVar2);
        registry.b(GifDrawable.class, new f.g_.a.j.m.h.c());
        registry.d(f.g_.a.i.a.class, f.g_.a.i.a.class, v.a.a());
        registry.e("Bitmap", f.g_.a.i.a.class, Bitmap.class, new f.g_.a.j.m.h.g(eVar));
        f.g_.a.j.m.f.d dVar6 = dVar2;
        registry.c(Uri.class, Drawable.class, dVar6);
        registry.c(Uri.class, Bitmap.class, new u(dVar6, eVar));
        registry.p(new a.C0060a());
        registry.d(File.class, ByteBuffer.class, new d.b());
        registry.d(File.class, InputStream.class, new f.e());
        registry.c(File.class, File.class, new f.g_.a.j.m.g.a());
        registry.d(File.class, ParcelFileDescriptor.class, new f.b());
        registry.d(File.class, File.class, v.a.a());
        registry.p(new k.a(bVar));
        if (m.c()) {
            registry.p(new m.a());
        }
        Class cls = Integer.TYPE;
        registry.d(cls, InputStream.class, cVar);
        registry.d(cls, ParcelFileDescriptor.class, bVar2);
        registry.d(Integer.class, InputStream.class, cVar);
        registry.d(Integer.class, ParcelFileDescriptor.class, bVar2);
        registry.d(Integer.class, Uri.class, dVar4);
        registry.d(cls, AssetFileDescriptor.class, aVar3);
        registry.d(Integer.class, AssetFileDescriptor.class, aVar3);
        registry.d(cls, Uri.class, dVar4);
        registry.d(String.class, InputStream.class, new e.c());
        registry.d(Uri.class, InputStream.class, new e.c());
        registry.d(String.class, InputStream.class, new u.c());
        registry.d(String.class, ParcelFileDescriptor.class, new u.b());
        registry.d(String.class, AssetFileDescriptor.class, new u.a());
        registry.d(Uri.class, InputStream.class, new b.a());
        registry.d(Uri.class, InputStream.class, new a.c(context.getAssets()));
        registry.d(Uri.class, ParcelFileDescriptor.class, new a.b(context.getAssets()));
        registry.d(Uri.class, InputStream.class, new c.a(context));
        registry.d(Uri.class, InputStream.class, new d.a(context));
        if (i3 >= 29) {
            registry.d(Uri.class, InputStream.class, new e.c(context));
            registry.d(Uri.class, ParcelFileDescriptor.class, new e.b(context));
        }
        registry.d(Uri.class, InputStream.class, new w.d(contentResolver));
        registry.d(Uri.class, ParcelFileDescriptor.class, new w.b(contentResolver));
        registry.d(Uri.class, AssetFileDescriptor.class, new w.a(contentResolver));
        registry.d(Uri.class, InputStream.class, new x.a());
        registry.d(URL.class, InputStream.class, new f.a());
        registry.d(Uri.class, File.class, new k.a(context));
        registry.d(f.g_.a.j.l.g.class, InputStream.class, new a.C0057a());
        registry.d(byte[].class, ByteBuffer.class, new b.a());
        registry.d(byte[].class, InputStream.class, new b.d());
        registry.d(Uri.class, Uri.class, v.a.a());
        registry.d(Drawable.class, Drawable.class, v.a.a());
        registry.c(Drawable.class, Drawable.class, new f.g_.a.j.m.f.e());
        registry.q(Bitmap.class, BitmapDrawable.class, new f.g_.a.j.m.i.b(resources));
        registry.q(Bitmap.class, byte[].class, aVar4);
        registry.q(Drawable.class, byte[].class, new f.g_.a.j.m.i.c(eVar, aVar4, dVar5));
        registry.q(GifDrawable.class, byte[].class, dVar5);
        if (i3 >= 23) {
            f.g_.a.j.g<ByteBuffer, Bitmap> d2 = z.d(eVar);
            registry.c(ByteBuffer.class, Bitmap.class, d2);
            registry.c(ByteBuffer.class, BitmapDrawable.class, new f.g_.a.j.m.d.a(resources, d2));
        }
        this.f1035c = new d(context, bVar, registry, new f.g_.a.n.h.f(), aVar, map, list, iVar, z, i2);
    }

    @GuardedBy("Glide.class")
    public static void a(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        if (!j) {
            j = true;
            m(context, generatedAppGlideModule);
            j = false;
            return;
        }
        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
    }

    @NonNull
    public static b c(@NonNull Context context) {
        if (i == null) {
            GeneratedAppGlideModule d2 = d(context.getApplicationContext());
            synchronized (b.class) {
                if (i == null) {
                    a(context, d2);
                }
            }
        }
        return i;
    }

    @Nullable
    public static GeneratedAppGlideModule d(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (IllegalAccessException e2) {
            q(e2);
            throw null;
        } catch (InstantiationException e3) {
            q(e3);
            throw null;
        } catch (NoSuchMethodException e4) {
            q(e4);
            throw null;
        } catch (InvocationTargetException e5) {
            q(e5);
            throw null;
        }
    }

    @NonNull
    public static f.g_.a.k.k l(@Nullable Context context) {
        f.g_.a.p.i.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return c(context).k();
    }

    @GuardedBy("Glide.class")
    public static void m(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        n(context, new c(), generatedAppGlideModule);
    }

    @GuardedBy("Glide.class")
    public static void n(@NonNull Context context, @NonNull c cVar, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<f.g_.a.l.c> emptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            emptyList = new f.g_.a.l.e(applicationContext).a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            Set d2 = generatedAppGlideModule.d();
            Iterator<f.g_.a.l.c> it = emptyList.iterator();
            while (it.hasNext()) {
                f.g_.a.l.c next = it.next();
                if (d2.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<f.g_.a.l.c> it2 = emptyList.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        cVar.b(generatedAppGlideModule != null ? generatedAppGlideModule.e() : null);
        Iterator<f.g_.a.l.c> it3 = emptyList.iterator();
        while (it3.hasNext()) {
            it3.next().a(applicationContext, cVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.a(applicationContext, cVar);
        }
        b a2 = cVar.a(applicationContext);
        for (f.g_.a.l.c cVar2 : emptyList) {
            try {
                cVar2.b(applicationContext, a2, a2.f1036d);
            } catch (AbstractMethodError e2) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + cVar2.getClass().getName(), e2);
            }
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.b(applicationContext, a2, a2.f1036d);
        }
        applicationContext.registerComponentCallbacks(a2);
        i = a2;
    }

    public static void q(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    @NonNull
    public static f t(@NonNull Activity activity) {
        return l(activity).i(activity);
    }

    @NonNull
    public static f u(@NonNull Context context) {
        return l(context).k(context);
    }

    @NonNull
    public static f v(@NonNull View view) {
        return l(view.getContext()).l(view);
    }

    @NonNull
    public static f w(@NonNull FragmentActivity fragmentActivity) {
        return l(fragmentActivity).n(fragmentActivity);
    }

    public void b() {
        j.a();
        this.b.b();
        this.a.b();
        this.f1037e.b();
    }

    @NonNull
    public f.g_.a.j.k.x.b e() {
        return this.f1037e;
    }

    @NonNull
    public f.g_.a.j.k.x.e f() {
        return this.a;
    }

    public f.g_.a.k.d g() {
        return this.g;
    }

    @NonNull
    public Context h() {
        return this.f1035c.getBaseContext();
    }

    @NonNull
    public d i() {
        return this.f1035c;
    }

    @NonNull
    public Registry j() {
        return this.f1036d;
    }

    @NonNull
    public f.g_.a.k.k k() {
        return this.f1038f;
    }

    public void o(f fVar) {
        synchronized (this.h) {
            if (!this.h.contains(fVar)) {
                this.h.add(fVar);
            } else {
                throw new IllegalStateException("Cannot register already registered manager");
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i2) {
        r(i2);
    }

    public boolean p(@NonNull f.g_.a.n.h.j<?> jVar) {
        synchronized (this.h) {
            Iterator<f> it = this.h.iterator();
            while (it.hasNext()) {
                if (it.next().A(jVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    public void r(int i2) {
        j.a();
        Iterator<f> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().onTrimMemory(i2);
        }
        this.b.a(i2);
        this.a.a(i2);
        this.f1037e.a(i2);
    }

    public void s(f fVar) {
        synchronized (this.h) {
            if (this.h.contains(fVar)) {
                this.h.remove(fVar);
            } else {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
        }
    }
}
