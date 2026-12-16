package com.mob.commons.cc;

import com.mob.commons.cc.z;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class u {
    private static final HashMap<String, Class<?>> a;
    private final HashMap<String, HashMap<String, String[][]>> b = new HashMap<>();
    private final HashMap<Class<?>, t<?>> c = new HashMap<>();

    static {
        HashMap<String, Class<?>> hashMap = new HashMap<>();
        a = hashMap;
        hashMap.put(com.mob.commons.s.a("003?diKei"), Integer.TYPE);
        hashMap.put(com.mob.commons.s.a("006^dcdkdgff.gf"), Double.TYPE);
        hashMap.put("long", Long.TYPE);
        hashMap.put(com.mob.commons.s.a("0055efWg]dk=di"), Float.TYPE);
        hashMap.put("boolean", Boolean.TYPE);
        hashMap.put("short", Short.TYPE);
        hashMap.put("byte", Byte.TYPE);
        hashMap.put(com.mob.commons.s.a("004chd)dj"), Character.TYPE);
        hashMap.put("void", Void.TYPE);
    }

    public u() {
        a(z.a.class, z.a.class);
    }

    private boolean b(Class<?> cls, Class<?> cls2) {
        return (cls == Byte.TYPE && cls2 == Byte.class) || (cls == Short.TYPE && (cls2 == Short.class || cls2 == Byte.class || cls2 == Character.class)) || ((cls == Character.TYPE && (cls2 == Character.class || cls2 == Short.class || cls2 == Byte.class)) || ((cls == Integer.TYPE && (cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class || cls2 == Character.class)) || ((cls == Long.TYPE && (cls2 == Long.class || cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class || cls2 == Character.class)) || ((cls == Float.TYPE && (cls2 == Float.class || cls2 == Long.class || cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class || cls2 == Character.class)) || ((cls == Double.TYPE && (cls2 == Double.class || cls2 == Float.class || cls2 == Long.class || cls2 == Integer.class || cls2 == Short.class || cls2 == Byte.class || cls2 == Character.class)) || (cls == Boolean.TYPE && cls2 == Boolean.class))))));
    }

    public void a(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr), "utf-8"));
        try {
            try {
                HashMap<String, String[][]> hashMap = null;
                for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                    String substring = readLine.substring(0, 2);
                    String substring2 = readLine.substring(2);
                    if (":P".equals(substring)) {
                        arrayList.addAll(Arrays.asList(substring2.split("#")));
                    } else if (":C".equals(substring)) {
                        String str = (String) arrayList.get(Integer.parseInt(substring2));
                        hashMap = this.b.get(str);
                        if (hashMap == null) {
                            hashMap = new HashMap<>();
                            this.b.put(str, hashMap);
                        }
                    } else {
                        String[] split = substring2.split("#");
                        String str2 = (String) arrayList.get(Integer.parseInt(split[0]));
                        String[][] strArr = new String[Integer.parseInt(split[1])];
                        for (int i = 2; i < split.length; i++) {
                            String str3 = split[i].startsWith("+") ? "+" : null;
                            if (split[i].length() > 1) {
                                String[] split2 = split[i].substring(1).split(",");
                                String[] strArr2 = new String[split2.length + 1];
                                strArr2[0] = str3;
                                int i2 = 0;
                                while (i2 < split2.length) {
                                    int i3 = i2 + 1;
                                    strArr2[i3] = (String) arrayList.get(Integer.parseInt(split2[i2]));
                                    i2 = i3;
                                }
                                strArr[i - 2] = strArr2;
                            } else {
                                String[] strArr3 = new String[1];
                                strArr3[0] = str3;
                                strArr[i - 2] = strArr3;
                            }
                        }
                        hashMap.put(str2, strArr);
                    }
                }
            } finally {
                bufferedReader.close();
            }
        } catch (Throwable unused) {
            this.b.clear();
        }
    }

    public void a(Class<?> cls, Class<? extends t<?>> cls2) {
        try {
            t<?> newInstance = cls2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            if (this.c.get(cls) == null) {
                this.c.put(cls, newInstance);
            }
        } catch (Throwable unused) {
        }
    }

    public boolean a(Object obj, Class<?> cls, String str, Object[] objArr, s sVar) {
        t<?> tVar = null;
        for (Class<?> cls2 = cls; tVar == null && cls2 != null && cls2 != Object.class; cls2 = cls2.getSuperclass()) {
            tVar = this.c.get(cls2);
        }
        if (tVar == null) {
            return false;
        }
        boolean[] zArr = new boolean[1];
        Object[] objArr2 = new Object[1];
        Throwable[] thArr = new Throwable[1];
        boolean a2 = tVar.a(obj, cls, str, objArr, zArr, objArr2, thArr);
        if (a2) {
            if (thArr[0] == null) {
                if (!zArr[0]) {
                    sVar.a(objArr2[0]);
                }
            } else {
                throw thArr[0];
            }
        }
        return a2;
    }

    public boolean[] a(Class<?>[] clsArr, Object[] objArr, boolean[] zArr) {
        zArr[0] = true;
        if (clsArr.length != objArr.length) {
            return null;
        }
        boolean[] zArr2 = new boolean[clsArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj != null) {
                Class<?> cls = clsArr[i];
                if (cls.isInterface() && (obj instanceof z)) {
                    zArr2[i] = true;
                    zArr[0] = false;
                } else {
                    Class<?> cls2 = obj.getClass();
                    if (!b(cls, cls2) && !cls.isAssignableFrom(cls2)) {
                        return null;
                    }
                    zArr2[i] = false;
                }
            }
        }
        return zArr2;
    }

    public Object[] a(s sVar, Class<?>[] clsArr, Object[] objArr, boolean[] zArr) {
        Object[] objArr2 = new Object[zArr.length];
        for (int i = 0; i < zArr.length; i++) {
            if (objArr[i] != null) {
                if (zArr[i]) {
                    objArr2[i] = sVar.a(objArr[i], true, clsArr[i]);
                } else {
                    objArr2[i] = objArr[i];
                }
            }
        }
        return objArr2;
    }

    public Constructor a(Class<?> cls, Object[] objArr, boolean[][] zArr) {
        String[][] strArr;
        boolean z;
        boolean[] zArr2;
        boolean[] a2;
        HashMap<String, String[][]> hashMap = this.b.get(cls.getName());
        if (hashMap == null || (strArr = hashMap.get(com.mob.commons.s.a("006%iedi-eEdiWi4ig"))) == null) {
            return null;
        }
        for (String[] strArr2 : strArr) {
            if (strArr2.length - 1 == objArr.length) {
                int length = objArr.length;
                Class<?>[] clsArr = new Class[length];
                int i = 0;
                while (true) {
                    if (i >= length) {
                        z = false;
                        break;
                    }
                    int i2 = i + 1;
                    clsArr[i] = a(strArr2[i2]);
                    if (clsArr[i] == null) {
                        z = true;
                        break;
                    }
                    i = i2;
                }
                if (!z && (a2 = a(clsArr, objArr, (zArr2 = new boolean[1]))) != null) {
                    zArr[0] = a2;
                    zArr[1] = zArr2;
                    return cls.getDeclaredConstructor(clsArr);
                }
            }
        }
        return null;
    }

    public Method a(Class<?> cls, String str, boolean z, Object[] objArr, boolean[][] zArr) {
        String[][] strArr;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean[] zArr2;
        boolean[] a2;
        HashMap<String, String[][]> hashMap = this.b.get(cls.getName());
        if (hashMap == null || (strArr = hashMap.get(str)) == null) {
            return null;
        }
        for (String[] strArr2 : strArr) {
            if (strArr2[0] != null) {
                z2 = z;
                z3 = true;
            } else {
                z2 = z;
                z3 = false;
            }
            if ((z2 == z3) && strArr2.length - 1 == objArr.length) {
                int length = objArr.length;
                Class<?>[] clsArr = new Class[length];
                int i = 0;
                while (true) {
                    if (i >= length) {
                        z4 = false;
                        break;
                    }
                    int i2 = i + 1;
                    clsArr[i] = a(strArr2[i2]);
                    if (clsArr[i] == null) {
                        z4 = true;
                        break;
                    }
                    i = i2;
                }
                if (!z4 && (a2 = a(clsArr, objArr, (zArr2 = new boolean[1]))) != null) {
                    zArr[0] = a2;
                    zArr[1] = zArr2;
                    return cls.getDeclaredMethod(str, clsArr);
                }
            }
        }
        return null;
    }

    private Class<?> a(String str) {
        Class<?> cls = a.get(str);
        if (cls != null) {
            return cls;
        }
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
