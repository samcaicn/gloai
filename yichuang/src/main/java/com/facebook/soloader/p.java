package com.facebook.soloader;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringEncryptUtils;
import com.facebook.soloader.SysUtil;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.annotation.Nullable;

/* compiled from: SoLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class p {
    static final boolean a;

    @Nullable
    static o b;

    @Nullable
    private static s[] f;

    @Nullable
    private static b g;
    private static int m;
    private static final ReentrantReadWriteLock c = new ReentrantReadWriteLock();

    @Nullable
    private static volatile q[] d = null;
    private static final AtomicInteger e = new AtomicInteger(0);
    private static final HashSet<String> h = new HashSet<>();
    private static final Map<String, Object> i = new HashMap();
    private static final Set<String> j = Collections.newSetFromMap(new ConcurrentHashMap());

    @Nullable
    private static r k = null;
    private static final String[] l = {System.mapLibraryName("breakpad")};
    private static int n = 0;

    static {
        boolean z = false;
        try {
            if (Build.VERSION.SDK_INT >= 18) {
                z = true;
            }
        } catch (NoClassDefFoundError | UnsatisfiedLinkError unused) {
        }
        a = z;
    }

    public static void a(Context context, int i2) throws IOException {
        a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i2, null, l);
    }

    public static void a(Context context, int i2, @Nullable o oVar, String[] strArr) throws IOException {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        o oVar2 = (o) ZeusTransformUtils.wrapperContextForParams(oVar, o.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (a()) {
            return;
        }
        StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            int b2 = b(context2, i2);
            n = b2;
            if ((i2 & RoomErrorKt.ERROR_CODE_TEEN_MODE) == 0 && SysUtil.a(context2, b2)) {
                i2 |= 72;
            }
            a(oVar2);
            a(context2, i2, strArr);
            com.facebook.soloader.a.a.b(new n());
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
        }
    }

    private static void a(Context context, int i2, String[] strArr) throws IOException {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (d != null) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.writeLock().lock();
        if (d != null) {
            reentrantReadWriteLock.writeLock().unlock();
            return;
        }
        try {
            m = i2;
            ArrayList arrayList = new ArrayList();
            a((ArrayList<q>) arrayList, strArr);
            if (context2 != null) {
                if ((i2 & 1) != 0) {
                    f = null;
                    if (Log.isLoggable("SoLoader", 3)) {
                        Log.d("SoLoader", "adding exo package source: lib-main");
                    }
                    arrayList.add(0, new h(context2, "lib-main"));
                } else {
                    if ((i2 & 64) != 0) {
                        a(context2, (ArrayList<q>) arrayList);
                    }
                    a(context2, (ArrayList<q>) arrayList, b());
                    b(context2, (ArrayList<q>) arrayList, 1);
                }
            }
            q[] qVarArr = (q[]) arrayList.toArray(new q[arrayList.size()]);
            int c2 = c();
            int length = qVarArr.length;
            while (true) {
                int i3 = length - 1;
                if (length <= 0) {
                    break;
                }
                if (Log.isLoggable("SoLoader", 3)) {
                    Log.d("SoLoader", "Preparing SO source: " + qVarArr[i3]);
                }
                boolean z = a;
                if (z) {
                    Api18TraceUtils.a("SoLoader", "_", qVarArr[i3].getClass().getSimpleName());
                }
                qVarArr[i3].a(c2);
                if (z) {
                    Api18TraceUtils.a();
                }
                length = i3;
            }
            d = qVarArr;
            e.getAndIncrement();
            if (Log.isLoggable("SoLoader", 3)) {
                Log.d("SoLoader", "init finish: " + d.length + " SO sources prepared");
            }
        } finally {
            c.writeLock().unlock();
        }
    }

    private static int b() {
        int i2 = n;
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2 || i2 == 3) {
            return 1;
        }
        throw new RuntimeException("Unsupported app type, we should not reach here");
    }

    private static void a(Context context, ArrayList<q> arrayList) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Build.VERSION.SDK_INT >= 21 && context2.getApplicationInfo().splitSourceDirs != null) {
            if (Log.isLoggable("SoLoader", 3)) {
                Log.d("SoLoader", "adding directApk sources from split apks");
            }
            for (String str : context2.getApplicationInfo().splitSourceDirs) {
                c cVar = new c(new File(str));
                if (Log.isLoggable("SoLoader", 3)) {
                    Log.d("SoLoader", "adding directApk source: " + cVar.toString());
                }
                arrayList.add(0, cVar);
            }
        }
        c cVar2 = new c(context2);
        if (Log.isLoggable("SoLoader", 3)) {
            Log.d("SoLoader", "adding directApk source: " + cVar2.toString());
        }
        arrayList.add(0, cVar2);
    }

    private static void a(Context context, ArrayList<q> arrayList, int i2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Build.VERSION.SDK_INT <= 17) {
            i2 |= 1;
        }
        g = new b(context2, i2);
        if (Log.isLoggable("SoLoader", 3)) {
            Log.d("SoLoader", "adding application source: " + g.toString());
        }
        arrayList.add(0, g);
    }

    private static void b(Context context, ArrayList<q> arrayList, int i2) throws IOException {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((m & 8) != 0) {
            f = null;
            File a2 = s.a(context2, "lib-main");
            try {
                SysUtil.b(a2);
                return;
            } catch (IOException e2) {
                Log.w("SoLoader", "Failed to delete " + a2.getCanonicalPath(), e2);
                return;
            }
        }
        File file = new File(context2.getApplicationInfo().sourceDir);
        ArrayList arrayList2 = new ArrayList();
        com.facebook.soloader.a aVar = new com.facebook.soloader.a(context2, file, "lib-main", i2);
        arrayList2.add(aVar);
        if (Log.isLoggable("SoLoader", 3)) {
            Log.d("SoLoader", "adding backup source from : " + aVar.toString());
        }
        a(context2, i2, (ArrayList<s>) arrayList2);
        f = (s[]) arrayList2.toArray(new s[arrayList2.size()]);
        arrayList.addAll(0, arrayList2);
    }

    private static void a(Context context, int i2, ArrayList<s> arrayList) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Build.VERSION.SDK_INT < 21 || context2.getApplicationInfo().splitSourceDirs == null) {
            return;
        }
        if (Log.isLoggable("SoLoader", 3)) {
            Log.d("SoLoader", "adding backup sources from split apks");
        }
        String[] strArr = context2.getApplicationInfo().splitSourceDirs;
        int length = strArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            File file = new File(strArr[i3]);
            StringBuilder sb = new StringBuilder();
            sb.append("lib-");
            int i5 = i4 + 1;
            sb.append(i4);
            com.facebook.soloader.a aVar = new com.facebook.soloader.a(context2, file, sb.toString(), i2);
            if (Log.isLoggable("SoLoader", 3)) {
                Log.d("SoLoader", "adding backup source: " + aVar.toString());
            }
            arrayList.add(aVar);
            i3++;
            i4 = i5;
        }
    }

    private static void a(ArrayList<q> arrayList, String[] strArr) {
        String str = SysUtil.b() ? "/system/lib64:/vendor/lib64" : "/system/lib:/vendor/lib";
        String str2 = System.getenv("LD_LIBRARY_PATH");
        if (str2 != null && !str2.equals("")) {
            str = str + ":" + str2;
        }
        Iterator it = new HashSet(Arrays.asList(str.split(":"))).iterator();
        while (it.hasNext()) {
            String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (Log.isLoggable("SoLoader", 3)) {
                Log.d("SoLoader", "adding system library source: " + str3);
            }
            arrayList.add(new d(new File(str3), 2, strArr));
        }
    }

    private static int c() {
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            int i2 = (m & 2) != 0 ? 1 : 0;
            reentrantReadWriteLock.writeLock().unlock();
            return i2;
        } catch (Throwable th) {
            c.writeLock().unlock();
            throw th;
        }
    }

    private static synchronized void a(@Nullable o oVar) {
        synchronized (p.class) {
            o oVar2 = (o) ZeusTransformUtils.wrapperContextForParams(oVar, o.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (oVar2 != null || b == null) {
                if (oVar2 != null) {
                    b = oVar2;
                    return;
                }
                final Runtime runtime = Runtime.getRuntime();
                final Method d2 = d();
                final boolean z = d2 != null;
                final String a2 = z ? SysUtil.Api14Utils.a() : null;
                final String b2 = b(a2);
                b = new o() { // from class: com.facebook.soloader.p.1
                    @Override // com.facebook.soloader.o
                    public void a(String str, e eVar, int i2) {
                        throw new UnsupportedOperationException();
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
                    
                        if (r1 == null) goto L56;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
                    
                        android.util.Log.e("SoLoader", "Error when loading lib: " + r1 + " lib hash: " + a(r9) + " search path is " + r10);
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
                    
                        return;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:21:?, code lost:
                    
                        return;
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:40:0x00a6  */
                    /* JADX WARN: Type inference failed for: r1v0 */
                    /* JADX WARN: Type inference failed for: r1v2 */
                    @Override // com.facebook.soloader.o
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void a(java.lang.String r9, int r10) {
                        /*
                            Method dump skipped, instructions count: 213
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.p.AnonymousClass1.a(java.lang.String, int):void");
                    }

                    private String a(String str) {
                        try {
                            File file = new File(str);
                            MessageDigest messageDigest = MessageDigest.getInstance(StringEncryptUtils.MD5);
                            FileInputStream fileInputStream = new FileInputStream(file);
                            try {
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    int read = fileInputStream.read(bArr);
                                    if (read > 0) {
                                        messageDigest.update(bArr, 0, read);
                                    } else {
                                        String format = String.format("%32x", new BigInteger(1, messageDigest.digest()));
                                        fileInputStream.close();
                                        return format;
                                    }
                                }
                            } catch (Throwable th) {
                                try {
                                    fileInputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (IOException | SecurityException | NoSuchAlgorithmException e2) {
                            return e2.toString();
                        }
                    }
                };
            }
        }
    }

    @Nullable
    private static Method d() {
        if (Build.VERSION.SDK_INT >= 23 && Build.VERSION.SDK_INT <= 27) {
            try {
                Method declaredMethod = Runtime.class.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class, String.class);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (NoSuchMethodException | SecurityException e2) {
                Log.w("SoLoader", "Cannot get nativeLoad method", e2);
            }
        }
        return null;
    }

    private static int b(Context context, int i2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int i3 = n;
        if (i3 != 0) {
            return i3;
        }
        int i4 = 1;
        if ((i2 & 32) == 0 && context2 != null) {
            ApplicationInfo applicationInfo = context2.getApplicationInfo();
            if ((applicationInfo.flags & 1) != 0) {
                i4 = (applicationInfo.flags & RoomErrorKt.ERROR_CODE_TEEN_MODE) != 0 ? 3 : 2;
            }
            if (Log.isLoggable("SoLoader", 3)) {
                Log.d("SoLoader", "ApplicationInfo.flags is: " + applicationInfo.flags + " appType is: " + i4);
            }
        }
        return i4;
    }

    /* compiled from: SoLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends UnsatisfiedLinkError {
        a(Throwable th, String str) {
            super("APK was built for a different platform. Supported ABIs: " + Arrays.toString(SysUtil.a()) + " error: " + str);
            initCause(th);
        }
    }

    public static boolean a(String str) {
        return a(str, 0);
    }

    public static boolean a(String str, int i2) throws UnsatisfiedLinkError {
        r rVar;
        Boolean c2 = c(str);
        if (c2 != null) {
            return c2.booleanValue();
        }
        int i3 = n;
        if ((i3 == 2 || i3 == 3) && (rVar = k) != null) {
            rVar.a(str);
            return true;
        }
        String a2 = k.a(str);
        return a(System.mapLibraryName(a2 != null ? a2 : str), str, a2, i2, null);
    }

    @Nullable
    private static Boolean c(String str) {
        Boolean valueOf;
        if (d != null) {
            return null;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (d == null) {
                if ("http://www.android.com/".equals(System.getProperty("java.vendor.url"))) {
                    e();
                } else {
                    synchronized (p.class) {
                        boolean z = !h.contains(str);
                        if (z) {
                            r rVar = k;
                            if (rVar != null) {
                                rVar.a(str);
                            } else {
                                System.loadLibrary(str);
                            }
                        }
                        valueOf = Boolean.valueOf(z);
                    }
                    reentrantReadWriteLock.readLock().unlock();
                    return valueOf;
                }
            }
            reentrantReadWriteLock.readLock().unlock();
            return null;
        } catch (Throwable th) {
            c.readLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str, int i2, StrictMode.ThreadPolicy threadPolicy) {
        b(str, null, null, i2, threadPolicy);
    }

    private static boolean a(String str, @Nullable String str2, @Nullable String str3, int i2, @Nullable StrictMode.ThreadPolicy threadPolicy) {
        boolean z;
        boolean z2 = false;
        do {
            try {
                z2 = b(str, str2, str3, i2, threadPolicy);
                z = false;
            } catch (UnsatisfiedLinkError e2) {
                int i3 = e.get();
                c.writeLock().lock();
                try {
                    try {
                        if (g == null || !g.a()) {
                            z = false;
                        } else {
                            Log.w("SoLoader", "sApplicationSoSource updated during load: " + str + ", attempting load again.");
                            e.getAndIncrement();
                            z = true;
                        }
                        c.writeLock().unlock();
                        if (e.get() == i3) {
                            throw e2;
                        }
                    } catch (IOException e3) {
                        throw new RuntimeException(e3);
                    }
                } catch (Throwable th) {
                    c.writeLock().unlock();
                    throw th;
                }
            }
        } while (z);
        return z2;
    }

    private static boolean b(String str, @Nullable String str2, @Nullable String str3, int i2, @Nullable StrictMode.ThreadPolicy threadPolicy) {
        boolean z;
        Object obj;
        boolean z2 = false;
        if (!TextUtils.isEmpty(str2) && j.contains(str2)) {
            return false;
        }
        synchronized (p.class) {
            HashSet<String> hashSet = h;
            if (!hashSet.contains(str)) {
                z = false;
            } else {
                if (str3 == null) {
                    return false;
                }
                z = true;
            }
            Map<String, Object> map = i;
            if (map.containsKey(str)) {
                obj = map.get(str);
            } else {
                Object obj2 = new Object();
                map.put(str, obj2);
                obj = obj2;
            }
            ReentrantReadWriteLock reentrantReadWriteLock = c;
            reentrantReadWriteLock.readLock().lock();
            try {
                synchronized (obj) {
                    if (!z) {
                        synchronized (p.class) {
                            if (hashSet.contains(str)) {
                                if (str3 == null) {
                                    reentrantReadWriteLock.readLock().unlock();
                                    return false;
                                }
                                z = true;
                            }
                            if (!z) {
                                try {
                                    if (Log.isLoggable("SoLoader", 3)) {
                                        Log.d("SoLoader", "About to load: " + str);
                                    }
                                    b(str, i2, threadPolicy);
                                    if (Log.isLoggable("SoLoader", 3)) {
                                        Log.d("SoLoader", "Loaded: " + str);
                                    }
                                    synchronized (p.class) {
                                        hashSet.add(str);
                                    }
                                } catch (UnsatisfiedLinkError e2) {
                                    String message = e2.getMessage();
                                    if (message != null && message.contains("unexpected e_machine:")) {
                                        throw new a(e2, message.substring(message.lastIndexOf("unexpected e_machine:")));
                                    }
                                    throw e2;
                                }
                            }
                        }
                    }
                    if ((i2 & 16) == 0) {
                        if (!TextUtils.isEmpty(str2) && j.contains(str2)) {
                            z2 = true;
                        }
                        if (str3 != null && !z2) {
                            boolean z3 = a;
                            if (z3) {
                                Api18TraceUtils.a("MergedSoMapping.invokeJniOnload[", str2, "]");
                            }
                            try {
                                try {
                                    if (Log.isLoggable("SoLoader", 3)) {
                                        Log.d("SoLoader", "About to merge: " + str2 + " / " + str);
                                    }
                                    k.b(str2);
                                    j.add(str2);
                                    if (z3) {
                                        Api18TraceUtils.a();
                                    }
                                } catch (UnsatisfiedLinkError e3) {
                                    throw new RuntimeException("Failed to call JNI_OnLoad from '" + str2 + "', which has been merged into '" + str + "'.  See comment for details.", e3);
                                }
                            } catch (Throwable th) {
                                if (a) {
                                    Api18TraceUtils.a();
                                }
                                throw th;
                            }
                        }
                    }
                    reentrantReadWriteLock.readLock().unlock();
                    return !z;
                }
            } catch (Throwable th2) {
                c.readLock().unlock();
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void b(java.lang.String r12, int r13, @javax.annotation.Nullable android.os.StrictMode.ThreadPolicy r14) throws java.lang.UnsatisfiedLinkError {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.p.b(java.lang.String, int, android.os.StrictMode$ThreadPolicy):void");
    }

    @Nullable
    public static String b(String str) {
        if (str == null) {
            return null;
        }
        String[] split = str.split(":");
        ArrayList arrayList = new ArrayList(split.length);
        for (String str2 : split) {
            if (!str2.contains("!")) {
                arrayList.add(str2);
            }
        }
        return TextUtils.join(":", arrayList);
    }

    private static void e() {
        if (!a()) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
    }

    public static boolean a() {
        if (d != null) {
            return true;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.readLock().lock();
        try {
            boolean z = d != null;
            reentrantReadWriteLock.readLock().unlock();
            return z;
        } catch (Throwable th) {
            c.readLock().unlock();
            throw th;
        }
    }

    public static void a(q qVar) throws IOException {
        ReentrantReadWriteLock reentrantReadWriteLock = c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            e();
            qVar.a(c());
            q[] qVarArr = new q[d.length + 1];
            qVarArr[0] = qVar;
            System.arraycopy(d, 0, qVarArr, 1, d.length);
            d = qVarArr;
            e.getAndIncrement();
            if (Log.isLoggable("SoLoader", 3)) {
                Log.d("SoLoader", "Prepended to SO sources: " + qVar);
            }
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            c.writeLock().unlock();
            throw th;
        }
    }
}
