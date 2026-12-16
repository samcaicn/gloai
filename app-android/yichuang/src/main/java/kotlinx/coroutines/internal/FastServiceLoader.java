package kotlinx.coroutines.internal;

import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* compiled from: FastServiceLoader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\u0005\u001a\u0004\u0018\u00010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\t\u001a\u00020\u0004H\u0082\bJ1\u0010\n\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\bH\u0002¢\u0006\u0002\u0010\u0010J*\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0012\"\u0004\b\u0000\u0010\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\b2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012H\u0000¢\u0006\u0002\b\u0014J/\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0012\"\u0004\b\u0000\u0010\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\b2\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J,\u0010\u001d\u001a\u0002H\u001e\"\u0004\b\u0000\u0010\u001e*\u00020\u001f2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u0002H\u001e0!H\u0082\b¢\u0006\u0002\u0010\"R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lkotlinx/coroutines/internal/FastServiceLoader;", "", "()V", "PREFIX", "", "createInstanceOf", "Lkotlinx/coroutines/internal/MainDispatcherFactory;", "baseClass", "Ljava/lang/Class;", "serviceClass", "getProviderInstance", "S", "name", "loader", "Ljava/lang/ClassLoader;", "service", "(Ljava/lang/String;Ljava/lang/ClassLoader;Ljava/lang/Class;)Ljava/lang/Object;", "load", "", "loadMainDispatcherFactory", "loadMainDispatcherFactory$kotlinx_coroutines_core", "loadProviders", "loadProviders$kotlinx_coroutines_core", "parse", "url", "Ljava/net/URL;", "parseFile", DownloadFileUtils.MODE_READ, "Ljava/io/BufferedReader;", "use", "R", "Ljava/util/jar/JarFile;", "block", "Lkotlin/Function1;", "(Ljava/util/jar/JarFile;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
/* renamed from: kotlinx.coroutines.internal.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class FastServiceLoader {
    public static final FastServiceLoader a = new FastServiceLoader();

    private FastServiceLoader() {
    }

    public final List<MainDispatcherFactory> a() {
        MainDispatcherFactory mainDispatcherFactory;
        if (!f.a()) {
            return b(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader());
        }
        try {
            ArrayList arrayList = new ArrayList(2);
            MainDispatcherFactory mainDispatcherFactory2 = null;
            try {
                mainDispatcherFactory = (MainDispatcherFactory) ZeusTransformUtils.preCheckCast(MainDispatcherFactory.class.cast(Class.forName("kotlinx.coroutines.android.AndroidDispatcherFactory", true, MainDispatcherFactory.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0])), MainDispatcherFactory.class, "com.byted.broadcast.lite");
            } catch (ClassNotFoundException unused) {
                mainDispatcherFactory = null;
            }
            if (mainDispatcherFactory != null) {
                arrayList.add(mainDispatcherFactory);
            }
            try {
                mainDispatcherFactory2 = (MainDispatcherFactory) ZeusTransformUtils.preCheckCast(MainDispatcherFactory.class.cast(Class.forName("kotlinx.coroutines.test.internal.TestMainDispatcherFactory", true, MainDispatcherFactory.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0])), MainDispatcherFactory.class, "com.byted.broadcast.lite");
            } catch (ClassNotFoundException unused2) {
            }
            if (mainDispatcherFactory2 != null) {
                arrayList.add(mainDispatcherFactory2);
            }
            return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
        } catch (Throwable unused3) {
            return b(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader());
        }
    }

    private final <S> List<S> b(Class<S> cls, ClassLoader classLoader) {
        try {
            return a(cls, classLoader);
        } catch (Throwable unused) {
            return kotlin.collections.s.l((Iterable) ZeusTransformUtils.preCheckCast(ServiceLoader.load(cls, classLoader), Iterable.class, "com.byted.broadcast.lite"));
        }
    }

    public final <S> List<S> a(Class<S> cls, ClassLoader classLoader) {
        ArrayList list = Collections.list(classLoader.getResources("META-INF/services/" + cls.getName()));
        kotlin.jvm.internal.l.b(list, "java.util.Collections.list(this)");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(list, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            kotlin.collections.s.a(collection, (Iterable) ZeusTransformUtils.preCheckCast(a.a((URL) ZeusTransformUtils.preCheckCast(it.next(), URL.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite"));
        }
        Set n = kotlin.collections.s.n((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"));
        if (!(!((Collection) ZeusTransformUtils.preCheckCast(n, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("No providers were loaded with FastServiceLoader".toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(n, Iterable.class, "com.byted.broadcast.lite");
        Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(kotlin.collections.s.a(iterable2, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it2 = iterable2.iterator();
        while (it2.hasNext()) {
            collection2.add(a.a((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite"), classLoader, cls));
        }
        return (List) ZeusTransformUtils.preCheckCast(collection2, List.class, "com.byted.broadcast.lite");
    }

    private final <S> S a(String str, ClassLoader classLoader, Class<S> cls) {
        Class<?> cls2 = Class.forName(str, false, classLoader);
        if (!cls.isAssignableFrom(cls2)) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException(("Expected service of class " + cls + ", but found " + cls2).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        return cls.cast(cls2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
    }

    private final List<String> a(URL url) {
        Closeable closeable;
        String url2 = url.toString();
        if (kotlin.text.n.b(url2, "jar", false, 2, (Object) null)) {
            String a2 = kotlin.text.n.a(kotlin.text.n.b(url2, "jar:file:", (String) null, 2, (Object) null), '!', (String) null, 2, (Object) null);
            String b = kotlin.text.n.b(url2, "!/", (String) null, 2, (Object) null);
            JarFile jarFile = new JarFile(a2, false);
            try {
                closeable = (Closeable) ZeusTransformUtils.preCheckCast(new BufferedReader((Reader) ZeusTransformUtils.preCheckCast(new InputStreamReader(jarFile.getInputStream(new ZipEntry(b)), "UTF-8"), Reader.class, "com.byted.broadcast.lite")), Closeable.class, "com.byted.broadcast.lite");
                Throwable th = (Throwable) ZeusTransformUtils.preCheckCast(null, Throwable.class, "com.byted.broadcast.lite");
                try {
                    List<String> a3 = a.a((BufferedReader) ZeusTransformUtils.preCheckCast(closeable, BufferedReader.class, "com.byted.broadcast.lite"));
                    kotlin.io.c.a(closeable, th);
                    jarFile.close();
                    return a3;
                } finally {
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        jarFile.close();
                        throw th3;
                    } catch (Throwable th4) {
                        kotlin.b.a(th2, th4);
                        throw th2;
                    }
                }
            }
        } else {
            closeable = (Closeable) ZeusTransformUtils.preCheckCast(new BufferedReader((Reader) ZeusTransformUtils.preCheckCast(new InputStreamReader(url.openStream()), Reader.class, "com.byted.broadcast.lite")), Closeable.class, "com.byted.broadcast.lite");
            Throwable th5 = (Throwable) ZeusTransformUtils.preCheckCast(null, Throwable.class, "com.byted.broadcast.lite");
            try {
                List<String> a4 = a.a((BufferedReader) ZeusTransformUtils.preCheckCast(closeable, BufferedReader.class, "com.byted.broadcast.lite"));
                kotlin.io.c.a(closeable, th5);
                return a4;
            } catch (Throwable th6) {
                try {
                    throw th6;
                } finally {
                }
            }
        }
    }

    private final List<String> a(BufferedReader bufferedReader) {
        boolean z;
        Set set = (Set) ZeusTransformUtils.preCheckCast(new LinkedHashSet(), Set.class, "com.byted.broadcast.lite");
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                String a2 = kotlin.text.n.a(readLine, "#", (String) null, 2, (Object) null);
                if (a2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                String obj = kotlin.text.n.b((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite")).toString();
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(obj, CharSequence.class, "com.byted.broadcast.lite");
                int i = 0;
                while (true) {
                    if (i >= charSequence.length()) {
                        z = true;
                        break;
                    }
                    char charAt = charSequence.charAt(i);
                    if (!(charAt == '.' || Character.isJavaIdentifierPart(charAt))) {
                        z = false;
                        break;
                    }
                    i++;
                }
                if (!z) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException(("Illegal service provider class name: " + obj).toString()), Throwable.class, "com.byted.broadcast.lite"));
                }
                if (((CharSequence) ZeusTransformUtils.preCheckCast(obj, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                    set.add(obj);
                }
            } else {
                return kotlin.collections.s.l((Iterable) ZeusTransformUtils.preCheckCast(set, Iterable.class, "com.byted.broadcast.lite"));
            }
        }
    }
}
