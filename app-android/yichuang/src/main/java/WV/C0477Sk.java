package WV;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Sk, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0477Sk {
    public static Boolean b = null;
    public static InterfaceC0045Bt c = null;
    public static InterfaceC0123Et d = null;
    public static String e = null;
    public static boolean f = false;
    public static int g = -1;
    public static Boolean h;
    public static final ThreadLocal i = new ThreadLocal();
    public static final C0321Mk j = new ThreadLocal();
    public static final C0347Nk k = new C0347Nk(0);
    public static final C0347Nk l = new C0347Nk(1);
    public static final C0347Nk m = new C0347Nk(2);
    public final Context a;

    public C0477Sk(Context context) {
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [WV.Sa] */
    public static void a(ClassLoader classLoader) {
        try {
            InterfaceC0123Et interfaceC0123Et = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            int i2 = AbstractBinderC0097Dt.a;
            if (iBinder != null) {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                if (queryLocalInterface instanceof InterfaceC0123Et) {
                    interfaceC0123Et = (InterfaceC0123Et) queryLocalInterface;
                } else {
                    interfaceC0123Et = new AbstractC0467Sa(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
                }
            }
            d = interfaceC0123Et;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new Exception("Failed to instantiate dynamite loader", e2);
        }
    }

    public static boolean b(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(h)) {
            return true;
        }
        boolean z = false;
        if (h == null) {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 268435456);
            if (C0510Tr.b.b(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z = true;
            }
            h = Boolean.valueOf(z);
            if (z && resolveContentProvider != null && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    public static ClassLoader c() {
        ClassLoader classLoader;
        synchronized (AbstractC0296Lk.class) {
            try {
                if (AbstractC0296Lk.a == null) {
                    AbstractC0296Lk.a = AbstractC0296Lk.a();
                }
                classLoader = AbstractC0296Lk.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (classLoader != null) {
            return classLoader;
        }
        return new DelegateLastClassLoader(e, ClassLoader.getSystemClassLoader());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [WV.Bt] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public static InterfaceC0045Bt d(Context context) {
        ?? r4;
        synchronized (C0477Sk.class) {
            InterfaceC0045Bt interfaceC0045Bt = c;
            if (interfaceC0045Bt != null) {
                return interfaceC0045Bt;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                int i2 = AbstractBinderC0019At.a;
                if (iBinder == null) {
                    r4 = 0;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    if (queryLocalInterface instanceof InterfaceC0045Bt) {
                        r4 = (InterfaceC0045Bt) queryLocalInterface;
                    } else {
                        r4 = new AbstractC0467Sa(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
                    }
                }
                if (r4 != 0) {
                    c = r4;
                    return r4;
                }
            } catch (Exception e2) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e2.getMessage());
            }
            return null;
        }
    }

    public static Field e(Context context) {
        return context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
    }

    public static int f(Context context, String str, boolean z, boolean z2) {
        boolean z3;
        MatrixCursor matrixCursor = null;
        try {
            try {
                MatrixCursor l2 = l(context, str, z, ((Long) j.get()).longValue());
                if (l2 != null) {
                    try {
                        if (l2.moveToFirst()) {
                            boolean z4 = false;
                            int i2 = l2.getInt(0);
                            if (i2 > 0) {
                                synchronized (C0477Sk.class) {
                                    try {
                                        e = l2.getString(2);
                                        int columnIndex = l2.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            g = l2.getInt(columnIndex);
                                        }
                                        int columnIndex2 = l2.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            if (l2.getInt(columnIndex2) != 0) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            f = z3;
                                        } else {
                                            z3 = false;
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                C0373Ok c0373Ok = (C0373Ok) i.get();
                                if (c0373Ok != null && c0373Ok.a == null) {
                                    c0373Ok.a = l2;
                                    z4 = true;
                                }
                                if (!z4) {
                                    matrixCursor = l2;
                                }
                                z4 = z3;
                            } else {
                                matrixCursor = l2;
                            }
                            if (z2 && z4) {
                                throw new Exception("forcing fallback to container DynamiteLoader impl");
                            }
                            if (matrixCursor != null) {
                                matrixCursor.close();
                            }
                            return i2;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        if (e instanceof DynamiteModule$LoadingException) {
                            throw e;
                        }
                        throw new Exception("V2 version check failed: " + e.getMessage(), e);
                    } catch (Throwable th2) {
                        th = th2;
                        matrixCursor = l2;
                        if (matrixCursor != null) {
                            matrixCursor.close();
                        }
                        throw th;
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new Exception("Failed to connect to dynamite module ContentResolver.");
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, WV.Ok] */
    public static C0477Sk h(Context context, C0347Nk c0347Nk, String str) {
        long j2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            ThreadLocal threadLocal = i;
            C0373Ok c0373Ok = (C0373Ok) threadLocal.get();
            ?? obj = new Object();
            threadLocal.set(obj);
            C0321Mk c0321Mk = j;
            Long l2 = (Long) c0321Mk.get();
            long longValue = l2.longValue();
            try {
                j2 = longValue;
                try {
                    c0321Mk.set(Long.valueOf(SystemClock.uptimeMillis()));
                    C0451Rk c2 = c0347Nk.c(context, str, k);
                    Log.i("DynamiteModule", "Considering local module " + str + ":" + c2.a + " and remote module " + str + ":" + c2.b);
                    int i2 = c2.c;
                    if (i2 != 0) {
                        if (i2 == -1) {
                            if (c2.a != 0) {
                            }
                        }
                        if (i2 != 1 || c2.b != 0) {
                            if (i2 == -1) {
                                Log.i("DynamiteModule", "Selected local version of " + str);
                                C0477Sk c0477Sk = new C0477Sk(applicationContext);
                                if (j2 == 0) {
                                    c0321Mk.remove();
                                } else {
                                    c0321Mk.set(l2);
                                }
                                Cursor cursor = obj.a;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                threadLocal.set(c0373Ok);
                                return c0477Sk;
                            }
                            if (i2 == 1) {
                                try {
                                    C0477Sk i3 = i(c2.b, context, str);
                                    if (j2 == 0) {
                                        c0321Mk.remove();
                                    } else {
                                        c0321Mk.set(l2);
                                    }
                                    Cursor cursor2 = obj.a;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    threadLocal.set(c0373Ok);
                                    return i3;
                                } catch (DynamiteModule$LoadingException e2) {
                                    Log.w("DynamiteModule", "Failed to load remote module: " + e2.getMessage());
                                    int i4 = c2.a;
                                    if (i4 != 0 && c0347Nk.c(context, str, new C0399Pk(i4)).c == -1) {
                                        Log.i("DynamiteModule", "Selected local version of " + str);
                                        C0477Sk c0477Sk2 = new C0477Sk(applicationContext);
                                        if (j2 == 0) {
                                            c0321Mk.remove();
                                        } else {
                                            c0321Mk.set(l2);
                                        }
                                        Cursor cursor3 = obj.a;
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                        threadLocal.set(c0373Ok);
                                        return c0477Sk2;
                                    }
                                    throw new Exception("Remote load failed. No local fallback found.", e2);
                                }
                            }
                            throw new Exception("VersionPolicy returned invalid code:" + c2.c);
                        }
                    }
                    throw new Exception("No acceptable module " + str + " found. Local version is " + c2.a + " and remote version is " + c2.b + ".");
                } catch (Throwable th) {
                    th = th;
                    if (j2 == 0) {
                        c0321Mk.remove();
                    } else {
                        c0321Mk.set(l2);
                    }
                    Cursor cursor4 = obj.a;
                    if (cursor4 != null) {
                        cursor4.close();
                    }
                    threadLocal.set(c0373Ok);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                j2 = longValue;
            }
        } else {
            throw new Exception("null application Context");
        }
    }

    public static C0477Sk i(int i2, Context context, String str) {
        Boolean bool;
        try {
            synchronized (C0477Sk.class) {
                if (b(context)) {
                    bool = b;
                } else {
                    throw new Exception("Remote loading disabled");
                }
            }
            if (bool != null) {
                if (bool.booleanValue()) {
                    return k(i2, context, str);
                }
                return j(i2, context, str);
            }
            throw new Exception("Failed to determine which loading route to use.");
        } catch (RemoteException e2) {
            throw new Exception("Failed to load remote module.", e2);
        } catch (DynamiteModule$LoadingException e3) {
            throw e3;
        } catch (Throwable th) {
            throw new Exception("Failed to load remote module.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v9, types: [WV.Hu] */
    public static C0477Sk j(int i2, Context context, String str) {
        ?? r5;
        Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
        InterfaceC0045Bt d2 = d(context);
        if (d2 != null) {
            C2337zt c2337zt = (C2337zt) d2;
            Parcel t = c2337zt.t(c2337zt.n(), 6);
            int readInt = t.readInt();
            t.recycle();
            IInterface iInterface = null;
            IInterface iInterface2 = null;
            IInterface iInterface3 = null;
            if (readInt >= 3) {
                C0373Ok c0373Ok = (C0373Ok) i.get();
                if (c0373Ok != null) {
                    ObjectWrapper objectWrapper = new ObjectWrapper(context);
                    ObjectWrapper objectWrapper2 = new ObjectWrapper(c0373Ok.a);
                    Parcel n = c2337zt.n();
                    AbstractC0367Oe.c(n, objectWrapper);
                    n.writeString(str);
                    n.writeInt(i2);
                    AbstractC0367Oe.c(n, objectWrapper2);
                    Parcel t2 = c2337zt.t(n, 8);
                    IBinder readStrongBinder = t2.readStrongBinder();
                    String str2 = AbstractBinderC0176Gu.DESCRIPTOR;
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(AbstractBinderC0176Gu.DESCRIPTOR);
                        if (queryLocalInterface instanceof InterfaceC0202Hu) {
                            iInterface2 = (InterfaceC0202Hu) queryLocalInterface;
                        } else {
                            iInterface2 = new AbstractC0467Sa(readStrongBinder, AbstractBinderC0176Gu.DESCRIPTOR);
                        }
                    }
                    t2.recycle();
                    r5 = iInterface2;
                } else {
                    throw new Exception("No cached result cursor holder");
                }
            } else if (readInt == 2) {
                Log.w("DynamiteModule", "IDynamite loader version = 2");
                ObjectWrapper objectWrapper3 = new ObjectWrapper(context);
                Parcel n2 = c2337zt.n();
                AbstractC0367Oe.c(n2, objectWrapper3);
                n2.writeString(str);
                n2.writeInt(i2);
                Parcel t3 = c2337zt.t(n2, 4);
                IBinder readStrongBinder2 = t3.readStrongBinder();
                String str3 = AbstractBinderC0176Gu.DESCRIPTOR;
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface(AbstractBinderC0176Gu.DESCRIPTOR);
                    if (queryLocalInterface2 instanceof InterfaceC0202Hu) {
                        iInterface3 = (InterfaceC0202Hu) queryLocalInterface2;
                    } else {
                        iInterface3 = new AbstractC0467Sa(readStrongBinder2, AbstractBinderC0176Gu.DESCRIPTOR);
                    }
                }
                t3.recycle();
                r5 = iInterface3;
            } else {
                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                ObjectWrapper objectWrapper4 = new ObjectWrapper(context);
                Parcel n3 = c2337zt.n();
                AbstractC0367Oe.c(n3, objectWrapper4);
                n3.writeString(str);
                n3.writeInt(i2);
                Parcel t4 = c2337zt.t(n3, 2);
                IBinder readStrongBinder3 = t4.readStrongBinder();
                String str4 = AbstractBinderC0176Gu.DESCRIPTOR;
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface(AbstractBinderC0176Gu.DESCRIPTOR);
                    if (queryLocalInterface3 instanceof InterfaceC0202Hu) {
                        iInterface = (InterfaceC0202Hu) queryLocalInterface3;
                    } else {
                        iInterface = new AbstractC0467Sa(readStrongBinder3, AbstractBinderC0176Gu.DESCRIPTOR);
                    }
                }
                t4.recycle();
                r5 = iInterface;
            }
            Object L = ObjectWrapper.L(r5);
            if (L != null) {
                return new C0477Sk((Context) L);
            }
            throw new Exception("Failed to load remote module.");
        }
        throw new Exception("Failed to create IDynamiteLoader.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v5, types: [WV.Hu] */
    public static C0477Sk k(int i2, Context context, String str) {
        InterfaceC0123Et interfaceC0123Et;
        boolean z;
        ?? r3;
        Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i2);
        synchronized (C0477Sk.class) {
            interfaceC0123Et = d;
        }
        if (interfaceC0123Et != null) {
            C0373Ok c0373Ok = (C0373Ok) i.get();
            if (c0373Ok != null && c0373Ok.a != null) {
                Context applicationContext = context.getApplicationContext();
                Cursor cursor = c0373Ok.a;
                IInterface iInterface = null;
                IInterface iInterface2 = null;
                new ObjectWrapper(null);
                synchronized (C0477Sk.class) {
                    if (g >= 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    ObjectWrapper objectWrapper = new ObjectWrapper(applicationContext);
                    ObjectWrapper objectWrapper2 = new ObjectWrapper(cursor);
                    C0071Ct c0071Ct = (C0071Ct) interfaceC0123Et;
                    Parcel n = c0071Ct.n();
                    AbstractC0367Oe.c(n, objectWrapper);
                    n.writeString(str);
                    n.writeInt(i2);
                    AbstractC0367Oe.c(n, objectWrapper2);
                    Parcel t = c0071Ct.t(n, 3);
                    IBinder readStrongBinder = t.readStrongBinder();
                    String str2 = AbstractBinderC0176Gu.DESCRIPTOR;
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(AbstractBinderC0176Gu.DESCRIPTOR);
                        if (queryLocalInterface instanceof InterfaceC0202Hu) {
                            iInterface2 = (InterfaceC0202Hu) queryLocalInterface;
                        } else {
                            iInterface2 = new AbstractC0467Sa(readStrongBinder, AbstractBinderC0176Gu.DESCRIPTOR);
                        }
                    }
                    t.recycle();
                    r3 = iInterface2;
                } else {
                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                    ObjectWrapper objectWrapper3 = new ObjectWrapper(applicationContext);
                    ObjectWrapper objectWrapper4 = new ObjectWrapper(cursor);
                    C0071Ct c0071Ct2 = (C0071Ct) interfaceC0123Et;
                    Parcel n2 = c0071Ct2.n();
                    AbstractC0367Oe.c(n2, objectWrapper3);
                    n2.writeString(str);
                    n2.writeInt(i2);
                    AbstractC0367Oe.c(n2, objectWrapper4);
                    Parcel t2 = c0071Ct2.t(n2, 2);
                    IBinder readStrongBinder2 = t2.readStrongBinder();
                    String str3 = AbstractBinderC0176Gu.DESCRIPTOR;
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface(AbstractBinderC0176Gu.DESCRIPTOR);
                        if (queryLocalInterface2 instanceof InterfaceC0202Hu) {
                            iInterface = (InterfaceC0202Hu) queryLocalInterface2;
                        } else {
                            iInterface = new AbstractC0467Sa(readStrongBinder2, AbstractBinderC0176Gu.DESCRIPTOR);
                        }
                    }
                    t2.recycle();
                    r3 = iInterface;
                }
                Context context2 = (Context) ObjectWrapper.L(r3);
                if (context2 != null) {
                    return new C0477Sk(context2);
                }
                throw new Exception("Failed to get module context");
            }
            throw new Exception("No result cursor");
        }
        throw new Exception("DynamiteLoaderV2 was not cached.");
    }

    public static MatrixCursor l(Context context, String str, boolean z, long j2) {
        String str2;
        if (z) {
            str2 = "api_force_staging";
        } else {
            str2 = "api";
        }
        Uri build = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(str2).appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(j2)).build();
        ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(build);
        if (acquireUnstableContentProviderClient == null) {
            return null;
        }
        try {
            Cursor query = acquireUnstableContentProviderClient.query(build, null, null, null, null);
            if (query == null) {
                if (query != null) {
                    query.close();
                }
                acquireUnstableContentProviderClient.release();
                return null;
            }
            try {
                MatrixCursor m2 = m(query);
                query.close();
                acquireUnstableContentProviderClient.release();
                return m2;
            } finally {
            }
        } catch (RemoteException unused) {
            acquireUnstableContentProviderClient.release();
            return null;
        } catch (Throwable th) {
            acquireUnstableContentProviderClient.release();
            throw th;
        }
    }

    public static MatrixCursor m(Cursor cursor) {
        int count = cursor.getCount();
        int columnCount = cursor.getColumnCount();
        MatrixCursor matrixCursor = new MatrixCursor(cursor.getColumnNames(), count);
        for (int i2 = 0; i2 < count; i2++) {
            if (cursor.moveToPosition(i2)) {
                Object[] objArr = new Object[columnCount];
                for (int i3 = 0; i3 < columnCount; i3++) {
                    int type = cursor.getType(i3);
                    if (type != 0) {
                        if (type != 1) {
                            if (type != 2) {
                                if (type != 3) {
                                    if (type == 4) {
                                        objArr[i3] = cursor.getBlob(i3);
                                    } else {
                                        throw new RemoteException("Unknown column type");
                                    }
                                } else {
                                    objArr[i3] = cursor.getString(i3);
                                }
                            } else {
                                objArr[i3] = Double.valueOf(cursor.getDouble(i3));
                            }
                        } else {
                            objArr[i3] = Long.valueOf(cursor.getLong(i3));
                        }
                    } else {
                        objArr[i3] = null;
                    }
                }
                matrixCursor.addRow(objArr);
            } else {
                throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
            }
        }
        return matrixCursor;
    }

    public final IBinder g(String str) {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            throw new Exception("Failed to instantiate module class: ".concat(str), e2);
        }
    }
}
