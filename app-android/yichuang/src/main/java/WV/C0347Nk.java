package WV;

import android.content.Context;
import android.database.Cursor;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import java.lang.reflect.Field;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Nk, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0347Nk implements InterfaceC0425Qk {
    public final /* synthetic */ int a;

    public /* synthetic */ C0347Nk(int i) {
        this.a = i;
    }

    @Override // WV.InterfaceC0425Qk
    public int a(Context context, String str) {
        try {
            Class<?> loadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (!AbstractC1147hG.a(declaredField.get(null), str)) {
                Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
                return 0;
            }
            return declaredField2.getInt(null);
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: " + e.getMessage());
            return 0;
        }
    }

    @Override // WV.InterfaceC0425Qk
    public int b(Context context, String str, boolean z) {
        Field e;
        Throwable th;
        RemoteException remoteException;
        int readInt;
        C0373Ok c0373Ok;
        Cursor cursor;
        synchronized (C0477Sk.class) {
            Boolean bool = C0477Sk.b;
            Cursor cursor2 = null;
            if (bool == null) {
                try {
                    e = C0477Sk.e(context);
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                    Log.w("DynamiteModule", "Failed to load module via V2: " + String.valueOf(e2));
                    bool = Boolean.FALSE;
                }
                synchronized (e.getDeclaringClass()) {
                    ClassLoader classLoader = (ClassLoader) e.get(null);
                    if (classLoader == ClassLoader.getSystemClassLoader()) {
                        bool = Boolean.FALSE;
                    } else if (classLoader != null) {
                        try {
                            C0477Sk.a(classLoader);
                        } catch (DynamiteModule$LoadingException unused) {
                        }
                        bool = Boolean.TRUE;
                    } else {
                        if (!C0477Sk.b(context)) {
                            return 0;
                        }
                        if (!C0477Sk.f) {
                            Boolean bool2 = Boolean.TRUE;
                            if (!bool2.equals(null)) {
                                try {
                                    int f = C0477Sk.f(context, str, z, true);
                                    String str2 = C0477Sk.e;
                                    if (str2 != null && !str2.isEmpty()) {
                                        ClassLoader c = C0477Sk.c();
                                        C0477Sk.a(c);
                                        e.set(null, c);
                                        C0477Sk.b = bool2;
                                        return f;
                                    }
                                    return f;
                                } catch (DynamiteModule$LoadingException unused2) {
                                    e.set(null, ClassLoader.getSystemClassLoader());
                                    bool = Boolean.FALSE;
                                }
                            }
                        }
                        e.set(null, ClassLoader.getSystemClassLoader());
                        bool = Boolean.FALSE;
                    }
                    C0477Sk.b = bool;
                }
            }
            if (bool.booleanValue()) {
                try {
                    return C0477Sk.f(context, str, z, false);
                } catch (DynamiteModule$LoadingException e3) {
                    AbstractC2269yp.a("Failed to retrieve remote module version: ", e3.getMessage(), "DynamiteModule");
                    return 0;
                }
            }
            InterfaceC0045Bt d = C0477Sk.d(context);
            try {
                if (d == null) {
                    return 0;
                }
                try {
                    C2337zt c2337zt = (C2337zt) d;
                    Parcel t = c2337zt.t(c2337zt.n(), 6);
                    int readInt2 = t.readInt();
                    t.recycle();
                    if (readInt2 >= 3) {
                        ThreadLocal threadLocal = C0477Sk.i;
                        C0373Ok c0373Ok2 = (C0373Ok) threadLocal.get();
                        if (c0373Ok2 != null && (cursor = c0373Ok2.a) != null) {
                            return cursor.getInt(0);
                        }
                        Cursor cursor3 = (Cursor) ObjectWrapper.L(c2337zt.K(new ObjectWrapper(context), str, z, ((Long) C0477Sk.j.get()).longValue()));
                        if (cursor3 != null) {
                            try {
                                if (cursor3.moveToFirst()) {
                                    readInt = cursor3.getInt(0);
                                    if (readInt > 0 && (c0373Ok = (C0373Ok) threadLocal.get()) != null && c0373Ok.a == null) {
                                        c0373Ok.a = cursor3;
                                    } else {
                                        cursor2 = cursor3;
                                    }
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                }
                            } catch (RemoteException e4) {
                                cursor2 = cursor3;
                                remoteException = e4;
                                Log.w("DynamiteModule", "Failed to retrieve remote module version: " + remoteException.getMessage());
                                if (cursor2 == null) {
                                    return 0;
                                }
                                cursor2.close();
                                return 0;
                            } catch (Throwable th2) {
                                th = th2;
                                cursor2 = cursor3;
                                if (cursor2 != null) {
                                    cursor2.close();
                                    throw th;
                                }
                                throw th;
                            }
                        }
                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                        if (cursor3 == null) {
                            return 0;
                        }
                        cursor3.close();
                        return 0;
                    }
                    if (readInt2 == 2) {
                        Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                        ObjectWrapper objectWrapper = new ObjectWrapper(context);
                        C2337zt c2337zt2 = (C2337zt) d;
                        Parcel n = c2337zt2.n();
                        AbstractC0367Oe.c(n, objectWrapper);
                        n.writeString(str);
                        n.writeInt(z ? 1 : 0);
                        Parcel t2 = c2337zt2.t(n, 5);
                        readInt = t2.readInt();
                        t2.recycle();
                    } else {
                        Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                        ObjectWrapper objectWrapper2 = new ObjectWrapper(context);
                        C2337zt c2337zt3 = (C2337zt) d;
                        Parcel n2 = c2337zt3.n();
                        AbstractC0367Oe.c(n2, objectWrapper2);
                        n2.writeString(str);
                        n2.writeInt(z ? 1 : 0);
                        Parcel t3 = c2337zt3.t(n2, 3);
                        readInt = t3.readInt();
                        t3.recycle();
                    }
                    return readInt;
                } catch (RemoteException e5) {
                    remoteException = e5;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public C0451Rk c(Context context, String str, InterfaceC0425Qk interfaceC0425Qk) {
        switch (this.a) {
            case 1:
                C0451Rk c0451Rk = new C0451Rk();
                int b = interfaceC0425Qk.b(context, str, true);
                c0451Rk.b = b;
                if (b != 0) {
                    c0451Rk.c = 1;
                } else {
                    int a = interfaceC0425Qk.a(context, str);
                    c0451Rk.a = a;
                    if (a != 0) {
                        c0451Rk.c = -1;
                    }
                }
                return c0451Rk;
            default:
                C0451Rk c0451Rk2 = new C0451Rk();
                c0451Rk2.a = interfaceC0425Qk.a(context, str);
                int b2 = interfaceC0425Qk.b(context, str, true);
                c0451Rk2.b = b2;
                int i = c0451Rk2.a;
                if (i == 0 && b2 == 0) {
                    c0451Rk2.c = 0;
                } else if (b2 >= i) {
                    c0451Rk2.c = 1;
                } else {
                    c0451Rk2.c = -1;
                }
                return c0451Rk2;
        }
    }
}
