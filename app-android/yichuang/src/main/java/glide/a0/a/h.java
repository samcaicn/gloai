package glide.a0.a;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.volcengine.zeus.GlobalParam;
import com.volcengine.zeus.Zeus;
import com.volcengine.zeus.log.ZeusLogger;
import com.volcengine.zeus.util.FieldUtils;
import com.volcengine.zeus.util.MethodUtils;
import glide.a0.a.m;
import glide.a0.a.z.j;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface h extends IInterface {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static abstract class a extends Binder implements h {

        /* renamed from: glide.a0.a.h$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public static class C0010a implements h {
            public static h b;
            public IBinder a;

            public C0010a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // glide.a0.a.h
            public final ComponentName a(Intent intent, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.volcengine.zeus.IServiceManager");
                    if (intent != null) {
                        obtain.writeInt(1);
                        intent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    if (!this.a.transact(1, obtain, obtain2, 0) && a.f() != null) {
                        return a.f().a(intent, str);
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? (ComponentName) ComponentName.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.a;
            }

            @Override // glide.a0.a.h
            public final boolean b(Intent intent, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.volcengine.zeus.IServiceManager");
                    if (intent != null) {
                        obtain.writeInt(1);
                        intent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeString(str);
                    if (!this.a.transact(2, obtain, obtain2, 0) && a.f() != null) {
                        return a.f().b(intent, str);
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // glide.a0.a.h
            public final void c(m mVar) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.volcengine.zeus.IServiceManager");
                    obtain.writeStrongBinder(mVar != null ? mVar.asBinder() : null);
                    if (!this.a.transact(4, obtain, obtain2, 0) && a.f() != null) {
                        a.f().c(mVar);
                    } else {
                        obtain2.readException();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // glide.a0.a.h
            public final boolean d(Intent intent, m mVar, int i2, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.volcengine.zeus.IServiceManager");
                    if (intent != null) {
                        obtain.writeInt(1);
                        intent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(mVar != null ? mVar.asBinder() : null);
                    obtain.writeInt(i2);
                    obtain.writeString(str);
                    if (!this.a.transact(3, obtain, obtain2, 0) && a.f() != null) {
                        return a.f().d(intent, mVar, i2, str);
                    }
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "com.volcengine.zeus.IServiceManager");
        }

        public static h f() {
            return C0010a.b;
        }

        public static h g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.volcengine.zeus.IServiceManager");
            if (queryLocalInterface != null && (queryLocalInterface instanceof h)) {
                return (h) queryLocalInterface;
            }
            return new C0010a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            if (i2 == 1) {
                parcel.enforceInterface("com.volcengine.zeus.IServiceManager");
                ComponentName a = a(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readString());
                parcel2.writeNoException();
                if (a != null) {
                    parcel2.writeInt(1);
                    a.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
            if (i2 == 2) {
                parcel.enforceInterface("com.volcengine.zeus.IServiceManager");
                boolean b = b(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(b ? 1 : 0);
                return true;
            }
            if (i2 == 3) {
                parcel.enforceInterface("com.volcengine.zeus.IServiceManager");
                boolean d = d(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, m.a.f(parcel.readStrongBinder()), parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(d ? 1 : 0);
                return true;
            }
            if (i2 != 4) {
                if (i2 != 1598968902) {
                    return super.onTransact(i2, parcel, parcel2, i3);
                }
                parcel2.writeString("com.volcengine.zeus.IServiceManager");
                return true;
            }
            parcel.enforceInterface("com.volcengine.zeus.IServiceManager");
            c(m.a.f(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b {
        public static Class a;
        public static Object b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ Object a;

            public a(Object obj) {
                this.a = obj;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    try {
                        Object unused = b.b = MethodUtils.invokeStaticMethod(b.a, "currentActivityThread", new Object[0]);
                        synchronized (this.a) {
                            this.a.notify();
                        }
                    } catch (Exception e) {
                        ZeusLogger.errReport(ZeusLogger.TAG, "ActivityThreadHelper main looper invoke currentActivityThread failed.", e);
                        synchronized (this.a) {
                            this.a.notify();
                        }
                    }
                } catch (Throwable th) {
                    synchronized (this.a) {
                        this.a.notify();
                        throw th;
                    }
                }
            }
        }

        public static final Object a() {
            if (b == null) {
                try {
                    synchronized (b.class) {
                        if (b == null) {
                            if (a == null) {
                                a = Class.forName("android.app.ActivityThread");
                            }
                            b = MethodUtils.invokeStaticMethod(a, "currentActivityThread", new Object[0]);
                        }
                        if (b == null && Looper.myLooper() != Looper.getMainLooper()) {
                            Object obj = new Object();
                            new Handler(Looper.getMainLooper()).post(new a(obj));
                            if (b == null) {
                                synchronized (obj) {
                                    try {
                                        obj.wait(5000L);
                                    } catch (InterruptedException e) {
                                        ZeusLogger.errReport(ZeusLogger.TAG, "ActivityThreadHelper currentActivityThread interruptedException failed.", e);
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    ZeusLogger.errReport(ZeusLogger.TAG, "ActivityThreadHelper currentActivityThread failed.", e2);
                }
            }
            return b;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class c {
        public static String a;
        public static Map<String, Integer> b;

        static {
            HashMap hashMap = new HashMap();
            b = hashMap;
            hashMap.put("arm64-v8a", 64);
            b.put("armeabi-v7a", 32);
            b.put("armeabi", 32);
            b.put("x86_64", 64);
            b.put("x86", 32);
            b.put("mips64", 64);
            b.put("mips", 32);
            a = m();
        }

        public static glide.a0.a.z.h<Boolean, Map<String, List<ZipEntry>>> a(File file) {
            ZipFile zipFile;
            boolean i2;
            HashMap hashMap = new HashMap();
            ZipFile zipFile2 = null;
            try {
                try {
                    zipFile = new ZipFile(file);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e) {
                e = e;
            }
            try {
                hashMap.putAll(d(zipFile));
                if (hashMap.isEmpty()) {
                    i2 = true;
                    ZeusLogger.i(ZeusLogger.TAG_SO, "NativeLibHelper isPluginApkMatchHostAbi [true] soEntries empty, ".concat(String.valueOf(file)));
                } else {
                    i2 = i(hashMap, a);
                    if (i2) {
                        ZeusLogger.i(ZeusLogger.TAG_SO, "NativeLibHelper isPluginApkMatchHostAbi [" + i2 + "], " + file);
                    } else {
                        ZeusLogger.w(ZeusLogger.TAG_SO, "NativeLibHelper isPluginApkMatchHostAbi [" + i2 + "], " + file);
                    }
                }
                glide.a0.a.z.h<Boolean, Map<String, List<ZipEntry>>> hVar = new glide.a0.a.z.h<>(Boolean.valueOf(i2), hashMap);
                try {
                    zipFile.close();
                } catch (IOException unused) {
                    ZeusLogger.w(ZeusLogger.TAG_SO, "NativeLibHelper isPluginApkMatchHostAbi, close sourceApkZipFile error!");
                }
                return hVar;
            } catch (IOException e2) {
                e = e2;
                zipFile2 = zipFile;
                ZeusLogger.errReport(ZeusLogger.TAG_SO, "NativeLibHelper isPluginApkMatchHostAbi, get sourceApk ZipFile failed!", e);
                glide.a0.a.z.h<Boolean, Map<String, List<ZipEntry>>> hVar2 = new glide.a0.a.z.h<>(Boolean.FALSE, hashMap);
                if (zipFile2 != null) {
                    try {
                        zipFile2.close();
                    } catch (IOException unused2) {
                        ZeusLogger.w(ZeusLogger.TAG_SO, "NativeLibHelper isPluginApkMatchHostAbi, close sourceApkZipFile error!");
                    }
                }
                return hVar2;
            } catch (Throwable th2) {
                th = th2;
                zipFile2 = zipFile;
                if (zipFile2 != null) {
                    try {
                        zipFile2.close();
                    } catch (IOException unused3) {
                        ZeusLogger.w(ZeusLogger.TAG_SO, "NativeLibHelper isPluginApkMatchHostAbi, close sourceApkZipFile error!");
                    }
                }
                throw th;
            }
        }

        public static String b() {
            String str = a;
            if (str != null) {
                return str;
            }
            String m2 = m();
            a = m2;
            return m2;
        }

        public static String c(JSONObject jSONObject) {
            if (!glide.a0.a.z.l.a()) {
                return null;
            }
            try {
                String str = (String) FieldUtils.readField(Zeus.getAppApplication().getApplicationInfo(), "primaryCpuAbi");
                ZeusLogger.w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiAuto, primaryCpuAbi=".concat(String.valueOf(str)));
                h(jSONObject, "primaryCpuAbi", str);
                if (str == null) {
                    return null;
                }
                int i2 = 0;
                if (Build.VERSION.SDK_INT >= 23) {
                    try {
                        i2 = Process.is64Bit() ? 64 : 32;
                        ZeusLogger.w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiAuto, processMode=".concat(String.valueOf(i2)));
                    } catch (Exception unused) {
                        ZeusLogger.w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiAuto, processMode exception default=".concat(String.valueOf(i2)));
                    }
                } else {
                    ZeusLogger.w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiAuto, processMode default=0");
                }
                h(jSONObject, "processMode", String.valueOf(i2));
                if (i2 != 0) {
                    if (b.get(str).intValue() != i2) {
                        return null;
                    }
                    ZeusLogger.w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiAuto2, sHostAbi=".concat(String.valueOf(str)));
                    return str;
                }
                ZeusLogger.w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiAuto1, sHostAbi=".concat(String.valueOf(str)));
                return str;
            } catch (Exception e) {
                ZeusLogger.errReport(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiAuto failed!", e);
                h(jSONObject, "autoError", "1");
                return null;
            }
        }

        public static Map<String, List<ZipEntry>> d(ZipFile zipFile) {
            String[] split;
            HashMap hashMap = new HashMap();
            Enumeration<? extends ZipEntry> entries = zipFile.entries();
            Pattern compile = Pattern.compile("^lib/[^/]+/lib[^/]+.so$");
            while (entries.hasMoreElements()) {
                ZipEntry nextElement = entries.nextElement();
                if (!nextElement.isDirectory() && !nextElement.getName().contains("../") && nextElement.getName().startsWith("lib/") && compile.matcher(nextElement.getName()).matches() && (split = nextElement.getName().split(File.separator)) != null && split.length >= 2) {
                    String str = split[split.length - 2];
                    if (b.containsKey(str)) {
                        if (hashMap.get(str) == null) {
                            hashMap.put(str, new LinkedList());
                        }
                        ((List) hashMap.get(str)).add(nextElement);
                    }
                }
            }
            ZeusLogger.i(ZeusLogger.TAG_SO, "NativeLibHelper getAllSoZipEntries, zipFile=" + zipFile.getName() + ", soEntries=" + hashMap.toString());
            return hashMap;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x0147, code lost:
        
            if (r1.isEmpty() == false) goto L68;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x014e, code lost:
        
            if (r17.exists() != false) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x0150, code lost:
        
            r17.mkdirs();
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x0153, code lost:
        
            r1 = r1.iterator();
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x015b, code lost:
        
            if (r1.hasNext() == false) goto L93;
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x015d, code lost:
        
            g(r2, (java.util.zip.ZipEntry) r1.next(), r17);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void e(java.io.File r16, java.io.File r17, java.lang.String r18, java.util.Map<java.lang.String, java.util.List<java.util.zip.ZipEntry>> r19) {
            /*
                Method dump skipped, instructions count: 438
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: glide.a0.a.h.c.e(java.io.File, java.io.File, java.lang.String, java.util.Map):void");
        }

        public static void f(Map<String, List<ZipEntry>> map, String str, List<ZipEntry> list, Set<String> set) {
            List<ZipEntry> list2 = map.get(str);
            if (list2 == null || list2.size() == 0) {
                return;
            }
            for (ZipEntry zipEntry : list2) {
                String substring = zipEntry.getName().substring(zipEntry.getName().lastIndexOf(File.separator) + 1);
                if (!set.contains(substring)) {
                    list.add(zipEntry);
                    set.add(substring);
                }
            }
        }

        public static void g(ZipFile zipFile, ZipEntry zipEntry, File file) {
            String name = zipEntry.getName();
            if (name.contains("..")) {
                return;
            }
            File file2 = new File(file, name.substring(name.lastIndexOf(File.separator) + 1));
            int i2 = 0;
            boolean z = false;
            do {
                if (file2.exists()) {
                    file2.delete();
                }
                try {
                    ZeusLogger.i(ZeusLogger.TAG_INSTALL, "NativeLibHelper copySoZipEntry, soZipEntry=" + zipEntry + ", targetSoFile=" + file2);
                    j.d(zipFile.getInputStream(zipEntry), new FileOutputStream(file2));
                    z = true;
                } catch (IOException e) {
                    if (i2 >= 3) {
                        throw e;
                    }
                    i2++;
                }
            } while (!z);
        }

        public static void h(JSONObject jSONObject, String str, String str2) {
            try {
                jSONObject.put(str, str2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        public static boolean i(Map<String, List<ZipEntry>> map, String str) {
            if (TextUtils.equals(str, "armeabi") || TextUtils.equals(str, "armeabi-v7a")) {
                return map.containsKey("armeabi") || map.containsKey("armeabi-v7a");
            }
            return map.containsKey(str);
        }

        public static int j() {
            return b.get(b()).intValue();
        }

        public static String k(JSONObject jSONObject) {
            HashSet hashSet;
            String[] strArr;
            try {
                ZipFile zipFile = new ZipFile(new File(Zeus.getAppApplication().getPackageManager().getPackageInfo(Zeus.getAppApplication().getPackageName(), 0).applicationInfo.sourceDir));
                hashSet = new HashSet(d(zipFile).keySet());
                try {
                    zipFile.close();
                } catch (IOException unused) {
                    ZeusLogger.w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiManual, close sourceApkZipFile error!");
                }
                strArr = glide.a0.a.z.l.a() ? Build.SUPPORTED_ABIS : new String[]{Build.CPU_ABI, Build.CPU_ABI2};
            } catch (Throwable th) {
                ZeusLogger.errReport(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiManual failed!", th);
                h(jSONObject, "manualError", "1");
            }
            if (hashSet.isEmpty()) {
                ZeusLogger.w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiManual, host source apk .so is empty, use supportedABIs[0]=" + strArr[0]);
                h(jSONObject, "supportedABI0", strArr[0]);
                return strArr[0];
            }
            for (String str : strArr) {
                if (hashSet.contains(str)) {
                    ZeusLogger.w(ZeusLogger.TAG_SO, "NativeLibHelper inferHostAbiManual, match cpuAbi=".concat(String.valueOf(str)));
                    h(jSONObject, "matchCpuAbi", str);
                    return str;
                }
            }
            if (glide.a0.a.z.l.a()) {
                String[] strArr2 = Build.SUPPORTED_ABIS;
                h(jSONObject, "defaultABI0", strArr2[0]);
                return strArr2[0];
            }
            String str2 = Build.CPU_ABI;
            h(jSONObject, "defaultABI", str2);
            return str2;
        }

        public static boolean l(File file) {
            ZipFile zipFile;
            ZipFile zipFile2 = null;
            try {
                try {
                    zipFile = new ZipFile(file);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e) {
                e = e;
            }
            try {
                Enumeration<? extends ZipEntry> entries = zipFile.entries();
                Pattern compile = Pattern.compile("^lib/[^/]+/lib[^/]+.so$");
                while (entries.hasMoreElements()) {
                    ZipEntry nextElement = entries.nextElement();
                    if (!nextElement.isDirectory() && compile.matcher(nextElement.getName()).matches()) {
                        try {
                            zipFile.close();
                            return true;
                        } catch (IOException unused) {
                            ZeusLogger.w(ZeusLogger.TAG_SO, "NativeLibHelper hasNativeLib, close sourceApkZipFile error!");
                            return true;
                        }
                    }
                }
                try {
                    zipFile.close();
                } catch (IOException unused2) {
                    ZeusLogger.w(ZeusLogger.TAG_SO, "NativeLibHelper hasNativeLib, close sourceApkZipFile error!");
                }
                return false;
            } catch (IOException e2) {
                e = e2;
                zipFile2 = zipFile;
                ZeusLogger.errReport(ZeusLogger.TAG_SO, "NativeLibHelper hasNativeLib, get sourceApk ZipFile failed!", e);
                if (zipFile2 != null) {
                    try {
                        zipFile2.close();
                    } catch (IOException unused3) {
                        ZeusLogger.w(ZeusLogger.TAG_SO, "NativeLibHelper hasNativeLib, close sourceApkZipFile error!");
                    }
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                zipFile2 = zipFile;
                if (zipFile2 != null) {
                    try {
                        zipFile2.close();
                    } catch (IOException unused4) {
                        ZeusLogger.w(ZeusLogger.TAG_SO, "NativeLibHelper hasNativeLib, close sourceApkZipFile error!");
                    }
                }
                throw th;
            }
        }

        public static String m() {
            JSONObject n2 = n();
            String c = c(n2);
            return c == null ? k(n2) : c;
        }

        public static JSONObject n() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("primaryCpuAbi", "0");
                jSONObject.put("processMode", "0");
                jSONObject.put("supportedABI0", "0");
                jSONObject.put("matchCpuAbi", "0");
                jSONObject.put("defaultABI0", "0");
                jSONObject.put("defaultABI", "0");
                jSONObject.put("autoError", "0");
                jSONObject.put("manualError", "0");
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return jSONObject;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class d {
        public static File a;
        public static File b;
        public static File c;

        public static String a() {
            Application appApplication = Zeus.getAppApplication();
            if (b == null) {
                File downloadDir = GlobalParam.getInstance().getDownloadDir();
                if (downloadDir == null) {
                    downloadDir = new File(appApplication.getFilesDir(), ".zeus" + q.b);
                }
                b = downloadDir;
            }
            return b(b);
        }

        public static String b(File file) {
            if (file == null) {
                return null;
            }
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getPath();
        }

        public static String c(String str) {
            return e(str);
        }

        public static String d(String str, int i2) {
            k();
            File file = a;
            String[] strArr = {str, "version-".concat(String.valueOf(i2))};
            for (int i3 = 0; i3 < 2; i3++) {
                String str2 = strArr[i3];
                if (!TextUtils.isEmpty(str2)) {
                    file = new File(file, str2);
                }
            }
            if (file != null) {
                return file.getPath();
            }
            return null;
        }

        public static String e(String... strArr) {
            k();
            File file = a;
            if (strArr.length > 0) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        file = new File(file, str);
                    }
                }
            }
            return b(file);
        }

        public static String f() {
            Application appApplication = Zeus.getAppApplication();
            if (c == null) {
                c = new File(appApplication.getFilesDir(), ".zeus" + q.a);
            }
            return b(c);
        }

        public static String g(String str, int i2) {
            return new File(e(str, "version-".concat(String.valueOf(i2)), "apk"), "base-1.apk").getPath();
        }

        public static String h() {
            Application appApplication = Zeus.getAppApplication();
            try {
                if (!"mounted".equals(Environment.getExternalStorageState())) {
                    return null;
                }
                File externalFilesDir = appApplication.getExternalFilesDir(".zeus" + q.b);
                if (externalFilesDir != null) {
                    return b(externalFilesDir);
                }
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        public static String i(String str, int i2) {
            return glide.a0.a.z.l.k() ? e(str, "version-".concat(String.valueOf(i2)), "apk", "oat", glide.a0.a.k.b.b()) : e(str, "version-".concat(String.valueOf(i2)), "dalvik-cache");
        }

        public static String j(String str, int i2) {
            return e(str, "version-".concat(String.valueOf(i2)), "lib");
        }

        public static void k() {
            if (a == null) {
                File file = new File(Zeus.getAppApplication().getFilesDir(), "zeus" + q.c);
                a = file;
                b(file);
            }
        }

        public static String l(String str, int i2) {
            return new File(e(str, "version-".concat(String.valueOf(i2)), "apk", "temp"), "base-1.apk").getPath();
        }

        public static String m(String str, int i2) {
            return new File(e(str, "version-".concat(String.valueOf(i2)), "apk")).getPath();
        }

        public static String n(String str, int i2) {
            return new File(e(str, "version-".concat(String.valueOf(i2)), "apk", "temp")).getPath();
        }

        public static String o(String str, int i2) {
            return glide.a0.a.z.l.k() ? e(str, "version-".concat(String.valueOf(i2)), "apk", "temp", "oat", glide.a0.a.k.b.b()) : e(str, "version-".concat(String.valueOf(i2)), "dalvik-cache");
        }

        public static String p(String str, int i2) {
            return e(str, "version-".concat(String.valueOf(i2)), "secondary-dexes");
        }

        public static boolean q(@NonNull String str, int i2) {
            StringBuilder sb = new StringBuilder();
            k();
            sb.append(a.getPath());
            String str2 = File.separator;
            sb.append(str2);
            sb.append(str);
            sb.append(str2);
            sb.append("version-");
            sb.append(i2);
            return new File(sb.toString()).exists();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class e {
        public static String a;

        static {
            new CopyOnWriteArrayList();
        }

        public static String a() {
            if (!TextUtils.isEmpty(a)) {
                return a;
            }
            try {
                if (Build.VERSION.SDK_INT >= 28) {
                    String processName = Application.getProcessName();
                    if (!TextUtils.isEmpty(processName)) {
                        a = processName;
                    }
                    return a;
                }
            } catch (Throwable unused) {
            }
            try {
                Object invokeStaticMethod = MethodUtils.invokeStaticMethod(Class.forName("android.app.ActivityThread"), "currentProcessName", new Object[0]);
                if (!TextUtils.isEmpty((String) invokeStaticMethod)) {
                    a = (String) invokeStaticMethod;
                }
                return a;
            } catch (Exception e) {
                e.printStackTrace();
                String d = d();
                a = d;
                return d;
            }
        }

        public static String b(String str) {
            return (TextUtils.isEmpty(str) || !str.contains(":")) ? "main" : str.split(":")[1];
        }

        public static boolean c(Context context) {
            String a2 = a();
            return (a2 == null || !a2.contains(":")) && a2 != null && a2.equals(context.getPackageName());
        }

        public static String d() {
            BufferedReader bufferedReader;
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/cmdline"), "iso-8859-1"));
            } catch (Throwable unused) {
                bufferedReader = null;
            }
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int read = bufferedReader.read();
                    if (read <= 0) {
                        break;
                    }
                    sb.append((char) read);
                }
                if (ZeusLogger.isDebug()) {
                    ZeusLogger.d("Process", "get processName = " + sb.toString());
                }
                String sb2 = sb.toString();
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                return sb2;
            } catch (Throwable unused3) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused4) {
                    }
                }
                return null;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class f {
        public static Executor a = Executors.newCachedThreadPool(new a());
        public static final Object b = new Object();
        public static Handler c = null;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public class a implements ThreadFactory {
            public final AtomicInteger a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "zeus-Fast-" + this.a.getAndIncrement());
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public class b implements ThreadFactory {
            public final AtomicInteger a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "zeus-Install-" + this.a.getAndIncrement());
            }
        }

        public static Handler a() {
            Handler handler;
            synchronized (b) {
                if (c == null) {
                    c = new Handler(Looper.getMainLooper());
                }
                handler = c;
            }
            return handler;
        }

        public static ExecutorService b(int i2) {
            return Executors.newFixedThreadPool(i2, new b());
        }

        public static void c(Runnable runnable) {
            a.execute(runnable);
        }

        public static void d(Runnable runnable) {
            if (a().getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                a().post(runnable);
            }
        }
    }

    ComponentName a(Intent intent, String str);

    boolean b(Intent intent, String str);

    void c(m mVar);

    boolean d(Intent intent, m mVar, int i2, String str);
}
