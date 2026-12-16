package f.a0.a.i;

import com.volcengine.zeus.dex.DirectDex;
import com.volcengine.zeus.e.g;
import com.volcengine.zeus.util.FieldUtils;
import dalvik.system.DexFile;
import f.a0.a.h;
import f.a0.a.k.b;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a {
    public static volatile int a;
    public static volatile Constructor<?> b;

    /* JADX WARN: Removed duplicated region for block: B:11:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0037 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x001a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(java.io.File r12, java.lang.Object r13) {
        /*
            java.lang.Class r0 = java.lang.Boolean.TYPE
            int r1 = f.a0.a.i.a.a
            java.lang.reflect.Constructor<?> r2 = f.a0.a.i.a.b
            r3 = 0
            if (r2 != 0) goto L10
            java.lang.String r4 = "dalvik.system.DexPathList$Element"
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch: java.lang.Exception -> L10
            goto L11
        L10:
            r4 = r3
        L11:
            r5 = 8
            r6 = 4
            r7 = 0
            r8 = 3
            r9 = 2
            r10 = 1
            if (r2 != 0) goto L35
            java.lang.Class[] r2 = new java.lang.Class[r6]     // Catch: java.lang.Exception -> L34
            java.lang.Class<java.io.File> r11 = java.io.File.class
            r2[r7] = r11     // Catch: java.lang.Exception -> L34
            r2[r10] = r0     // Catch: java.lang.Exception -> L34
            java.lang.Class<java.io.File> r11 = java.io.File.class
            r2[r9] = r11     // Catch: java.lang.Exception -> L34
            java.lang.Class<dalvik.system.DexFile> r11 = dalvik.system.DexFile.class
            r2[r8] = r11     // Catch: java.lang.Exception -> L34
            java.lang.reflect.Constructor r2 = r4.getConstructor(r2)     // Catch: java.lang.Exception -> L34
            r2.setAccessible(r10)     // Catch: java.lang.Exception -> L34
            r1 = 8
            goto L35
        L34:
            r2 = r3
        L35:
            if (r2 != 0) goto L4f
            java.lang.Class[] r2 = new java.lang.Class[r8]     // Catch: java.lang.Exception -> L4e
            java.lang.Class<java.io.File> r11 = java.io.File.class
            r2[r7] = r11     // Catch: java.lang.Exception -> L4e
            java.lang.Class<java.util.zip.ZipFile> r11 = java.util.zip.ZipFile.class
            r2[r10] = r11     // Catch: java.lang.Exception -> L4e
            java.lang.Class<dalvik.system.DexFile> r11 = dalvik.system.DexFile.class
            r2[r9] = r11     // Catch: java.lang.Exception -> L4e
            java.lang.reflect.Constructor r2 = r4.getConstructor(r2)     // Catch: java.lang.Exception -> L4e
            r2.setAccessible(r10)     // Catch: java.lang.Exception -> L4e
            r1 = 4
            goto L4f
        L4e:
            r2 = r3
        L4f:
            if (r2 != 0) goto L69
            java.lang.Class[] r2 = new java.lang.Class[r8]     // Catch: java.lang.Exception -> L68
            java.lang.Class<java.io.File> r11 = java.io.File.class
            r2[r7] = r11     // Catch: java.lang.Exception -> L68
            java.lang.Class<java.io.File> r11 = java.io.File.class
            r2[r10] = r11     // Catch: java.lang.Exception -> L68
            java.lang.Class<dalvik.system.DexFile> r11 = dalvik.system.DexFile.class
            r2[r9] = r11     // Catch: java.lang.Exception -> L68
            java.lang.reflect.Constructor r2 = r4.getConstructor(r2)     // Catch: java.lang.Exception -> L68
            r2.setAccessible(r10)     // Catch: java.lang.Exception -> L68
            r1 = 2
            goto L69
        L68:
            r2 = r3
        L69:
            if (r2 != 0) goto L85
            java.lang.Class[] r2 = new java.lang.Class[r6]     // Catch: java.lang.Exception -> L84
            java.lang.Class<java.io.File> r11 = java.io.File.class
            r2[r7] = r11     // Catch: java.lang.Exception -> L84
            r2[r10] = r0     // Catch: java.lang.Exception -> L84
            java.lang.Class<java.io.File> r0 = java.io.File.class
            r2[r9] = r0     // Catch: java.lang.Exception -> L84
            java.lang.Class<dalvik.system.DexFile> r0 = dalvik.system.DexFile.class
            r2[r8] = r0     // Catch: java.lang.Exception -> L84
            java.lang.reflect.Constructor r2 = r4.getConstructor(r2)     // Catch: java.lang.Exception -> L84
            r2.setAccessible(r10)     // Catch: java.lang.Exception -> L84
            r1 = 1
            goto L85
        L84:
            r2 = r3
        L85:
            f.a0.a.i.a.b = r2
            f.a0.a.i.a.a = r1
            if (r1 == r10) goto L9f
            if (r1 == r9) goto L92
            if (r1 == r6) goto L92
            if (r1 == r5) goto L9f
            goto Laf
        L92:
            java.lang.Object[] r0 = new java.lang.Object[r8]
            r0[r7] = r12
            r0[r10] = r3
            r0[r9] = r13
            java.lang.Object r3 = b(r2, r0)
            goto Laf
        L9f:
            java.lang.Object[] r0 = new java.lang.Object[r6]
            r0[r7] = r12
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            r0[r10] = r12
            r0[r9] = r3
            r0[r8] = r13
            java.lang.Object r3 = b(r2, r0)
        Laf:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a0.a.i.a.a(java.io.File, java.lang.Object):java.lang.Object");
    }

    public static Object b(Constructor<?> constructor, Object... objArr) {
        try {
            return constructor.newInstance(objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void c(ClassLoader classLoader, String str, int i2) {
        Object obj = FieldUtils.getField(classLoader.getClass(), "pathList").get(classLoader);
        ArrayList arrayList = new ArrayList();
        String[] split = g.c(str, i2).split(":");
        String i3 = h.d.i(str, i2);
        for (String str2 : split) {
            Object native_load_direct_dex = DirectDex.native_load_direct_dex(str2);
            if (native_load_direct_dex == null) {
                native_load_direct_dex = DexFile.loadDex(str2, i3 + File.separator + b.c(str2), 0);
            }
            arrayList.add(a(new File(str2), native_load_direct_dex));
        }
        Object[] array = arrayList.toArray();
        Field field = FieldUtils.getField(obj.getClass(), "dexElements");
        Object[] objArr = (Object[]) field.get(obj);
        Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), objArr.length + array.length);
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        System.arraycopy(array, 0, objArr2, objArr.length, array.length);
        field.set(obj, objArr2);
    }
}
