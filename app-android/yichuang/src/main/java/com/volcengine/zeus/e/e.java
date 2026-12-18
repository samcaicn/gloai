package com.volcengine.zeus.e;

import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.volcengine.zeus.Zeus;
import com.volcengine.zeus.util.FieldUtils;
import com.volcengine.zeus.util.MethodUtils;
import glide.a0.a.h;
import glide.a0.a.k.e;
import glide.a0.a.z.j;
import glide.a0.a.z.k;
import java.io.File;
import java.io.FileDescriptor;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class e implements e.c {
    public static volatile IBinder a;
    public static volatile Object b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class b extends ResultReceiver {
        public b() {
            super(null);
        }

        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int i2, Bundle bundle) {
            super.onReceiveResult(i2, bundle);
        }
    }

    public static Object a(Object obj, String str, Object[] objArr, Class<?>[] clsArr) {
        try {
            return MethodUtils.invokeMethod(obj, str, objArr, clsArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object b(Field field, Object obj) {
        try {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            Object obj2 = field.get(obj);
            field.setAccessible(false);
            return obj2;
        } catch (Exception unused) {
            return null;
        }
    }

    public static void c(String[] strArr) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        obtain.writeFileDescriptor(FileDescriptor.in);
        obtain.writeFileDescriptor(FileDescriptor.out);
        obtain.writeFileDescriptor(FileDescriptor.err);
        obtain.writeStringArray(strArr);
        obtain.writeStrongBinder(null);
        new b().writeToParcel(obtain, 0);
        try {
            a.transact(1598246212, obtain, obtain2, 0);
            obtain2.readException();
        } catch (Exception unused) {
        } catch (Throwable th) {
            obtain.recycle();
            obtain2.recycle();
            throw th;
        }
        obtain.recycle();
        obtain2.recycle();
    }

    @Override // glide.a0.a.k.e.c
    public final boolean a(String str, int i2) {
        boolean z;
        IBinder asBinder;
        if (a == null) {
            PackageManager packageManager = Zeus.getAppApplication().getPackageManager();
            Field field = packageManager == null ? null : FieldUtils.getField(packageManager.getClass(), "mPM");
            if (field != null) {
                Object b2 = b(field, packageManager);
                b = b2;
                if ((b2 instanceof IInterface) && (asBinder = ((IInterface) b).asBinder()) != null) {
                    a = asBinder;
                }
            }
        }
        if (str != null) {
            String g2 = h.d.g(str, i2);
            String l2 = h.d.l(str, i2);
            try {
                k.a(g2, l2);
            } catch (Exception unused) {
            }
            String packageName = Zeus.getAppApplication().getPackageName();
            String b3 = glide.a0.a.k.b.b();
            int i3 = Build.VERSION.SDK_INT;
            if (i3 == 30) {
                if (b != null && packageName != null && l2 != null && b3 != null) {
                    a(b, "notifyDexLoad", new Object[]{packageName, Collections.singletonMap(l2, "PCL[]"), b3}, new Class[]{String.class, Map.class, String.class});
                }
            } else if (i3 == 29 && b != null && packageName != null && l2 != null && b3 != null) {
                a(b, "notifyDexLoad", new Object[]{packageName, Collections.singletonList("dalvik.system.DexClassLoader"), Collections.singletonList(l2), b3}, new Class[]{String.class, List.class, List.class, String.class});
            }
        }
        String l3 = h.d.l(str, i2);
        String str2 = h.d.o(str, i2) + File.separator + glide.a0.a.k.b.c(l3);
        int i4 = 1;
        while (true) {
            if (i4 > 3) {
                z = false;
                break;
            }
            c(new String[]{"compile", "-m", "speed", "-f", "--secondary-dex", Zeus.getAppApplication().getPackageName()});
            if (glide.a0.a.k.b.f(str2)) {
                z = true;
                break;
            }
            i4++;
        }
        if (str != null) {
            try {
                j.g(h.d.n(str, i2), h.d.m(str, i2));
            } catch (Exception unused2) {
            }
            try {
                File file = new File(h.d.l(str, i2));
                if (file.exists()) {
                    file.delete();
                }
            } catch (Exception unused3) {
            }
            c(new String[]{"reconcile-secondary-dex-files", Zeus.getAppApplication().getPackageName()});
        }
        return z;
    }
}
