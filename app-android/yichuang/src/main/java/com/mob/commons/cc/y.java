package com.mob.commons.cc;

import com.mob.commons.cc.aa;
import com.mob.commons.cc.x;
import com.mob.commons.cc.z;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class y {
    public int a;
    public String b;
    public int c;
    public String d;
    public String e;

    /* renamed from: f, reason: collision with root package name */
    public String f259f;
    public int g;
    public String h;
    public int i;
    public int j;
    public int k;
    public String l;
    public Object[] m;
    public String n;
    public String[] o;
    public String p;
    public Object q;
    public int r;
    public int s;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a {
        public int a;
        public s b;
        public List<Object> c;
        public boolean d;
        public boolean e;

        /* renamed from: f, reason: collision with root package name */
        public ArrayList<y> f260f;
        public ArrayList<Object> g;

        public Object a() {
            return this.b.a();
        }

        public Object b(String str) {
            return this.b.a(str);
        }

        public void a(Object obj) {
            this.b.a(obj);
        }

        public void b(String str, Object obj) {
            this.b.a(str, obj);
        }

        public Class<?> a(String str) {
            return this.b.b(str);
        }

        public void a(String str, Class<?> cls) {
            this.b.a(str, cls);
        }

        public void a(String str, Object obj) {
            this.b.b(str, obj);
        }
    }

    public y(int i) {
        this.a = i;
    }

    public void a(x.a aVar) {
        int i = 0;
        switch (this.a) {
            case 1:
                this.h = (String) aVar.b();
                aVar.a();
                return;
            case 2:
                this.q = aVar.b();
                return;
            case 3:
                this.h = (String) aVar.b();
                return;
            case 4:
                this.k = ((Integer) aVar.b()).intValue();
                return;
            case 5:
                this.k = ((Integer) aVar.b()).intValue();
                return;
            case 6:
                this.s = ((Integer) aVar.b()).intValue();
                return;
            case 7:
                this.r = ((Integer) aVar.b()).intValue();
                return;
            case 8:
            case 15:
            case 23:
            case 25:
            case 28:
            case 30:
            case 33:
            case 34:
            default:
                return;
            case 9:
                this.h = (String) aVar.b();
                return;
            case 10:
                this.d = (String) aVar.b();
                this.e = (String) aVar.b();
                return;
            case 11:
                this.l = (String) aVar.b();
                return;
            case 12:
                this.p = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                return;
            case 13:
                this.n = (String) aVar.b();
                this.l = (String) aVar.b();
                return;
            case 14:
                this.n = (String) aVar.b();
                this.p = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                return;
            case 16:
                this.i = ((Integer) aVar.b()).intValue();
                return;
            case 17:
                this.n = (String) aVar.b();
                return;
            case 18:
                this.n = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                return;
            case 19:
                this.h = (String) aVar.b();
                return;
            case 20:
                this.f259f = (String) aVar.b();
                return;
            case 21:
                this.f259f = (String) aVar.b();
                int intValue = ((Integer) aVar.b()).intValue();
                this.g = intValue;
                this.g = intValue + aVar.c();
                return;
            case 22:
                this.f259f = (String) aVar.b();
                int intValue2 = ((Integer) aVar.b()).intValue();
                this.g = intValue2;
                this.g = intValue2 + aVar.c();
                return;
            case 24:
                this.l = (String) aVar.b();
                return;
            case 26:
                this.n = (String) aVar.b();
                this.l = (String) aVar.b();
                return;
            case 27:
                this.n = (String) aVar.b();
                return;
            case 29:
                this.h = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                int intValue3 = ((Integer) aVar.b()).intValue();
                this.j = intValue3;
                this.j = intValue3 + aVar.c();
                return;
            case 31:
                this.h = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                return;
            case 32:
                this.i = ((Integer) aVar.b()).intValue();
                return;
            case 35:
                this.d = (String) aVar.b();
                this.e = (String) aVar.b();
                return;
            case 36:
                int intValue4 = ((Integer) aVar.b()).intValue();
                this.o = new String[intValue4];
                while (i < intValue4) {
                    this.o[i] = (String) aVar.b();
                    aVar.a();
                    i++;
                }
                return;
            case 37:
                int intValue5 = ((Integer) aVar.b()).intValue();
                this.m = new Object[intValue5];
                while (i < intValue5) {
                    this.m[i] = aVar.b();
                    i++;
                }
                return;
            case 38:
                int intValue6 = ((Integer) aVar.b()).intValue();
                this.o = new String[intValue6];
                while (i < intValue6) {
                    this.o[i] = (String) aVar.b();
                    i++;
                }
                return;
        }
    }

    public void b(Object obj, s sVar) {
        Object a2 = sVar.a();
        if (obj instanceof Map) {
            ((Map) obj).put(this.l, a2);
            return;
        }
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            Field field = null;
            try {
                field = cls.getDeclaredField(this.l);
            } catch (Throwable unused) {
            }
            if (field != null && !Modifier.isStatic(field.getModifiers())) {
                field.setAccessible(true);
                field.set(obj, a2);
                return;
            }
        }
        y yVar = new y(12);
        yVar.b = this.b;
        yVar.c = this.c;
        yVar.p = "set" + Character.toUpperCase(this.l.charAt(0)) + this.l.substring(1);
        yVar.i = 1;
        yVar.a(obj, new Object[]{a2}, sVar);
    }

    public y() {
    }

    public void b(Class<?> cls, s sVar) {
        Field field;
        Object a2 = sVar.a();
        while (cls != null) {
            try {
                field = cls.getDeclaredField(this.l);
            } catch (Throwable unused) {
                field = null;
            }
            if (field != null && Modifier.isStatic(field.getModifiers())) {
                field.setAccessible(true);
                field.set(null, a2);
                return;
            }
            cls = cls.getSuperclass();
        }
        y yVar = new y(14);
        yVar.b = this.b;
        yVar.c = this.c;
        yVar.n = this.n;
        yVar.p = "set" + Character.toUpperCase(this.l.charAt(0)) + this.l.substring(1);
        yVar.i = 1;
        yVar.a(cls, new Object[]{a2}, sVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0016. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0a6a  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0a96 A[LOOP:13: B:476:0x0a93->B:478:0x0a96, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0aa3  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0a83  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.mob.commons.cc.y.a r22) {
        /*
            Method dump skipped, instructions count: 3922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mob.commons.cc.y.a(com.mob.commons.cc.y$a):void");
    }

    public void a(Object obj, s sVar) {
        if (obj instanceof Map) {
            sVar.a(((Map) obj).get(this.l));
            return;
        }
        if (com.mob.commons.s.a("006gfe>ej1ih").equals(this.l) && obj.getClass().isArray()) {
            sVar.a(Integer.valueOf(Array.getLength(obj)));
            return;
        }
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            Field field = null;
            try {
                field = cls.getDeclaredField(this.l);
            } catch (Throwable unused) {
            }
            if (field != null && !Modifier.isStatic(field.getModifiers())) {
                field.setAccessible(true);
                sVar.a(field.get(obj));
                return;
            }
        }
        y yVar = new y(12);
        yVar.b = this.b;
        yVar.c = this.c;
        yVar.p = com.mob.commons.s.a("0039ej>fi") + Character.toUpperCase(this.l.charAt(0)) + this.l.substring(1);
        yVar.i = 0;
        yVar.a(obj, new Object[0], sVar);
    }

    public void a(Class<?> cls, s sVar) {
        Field field;
        while (true) {
            if (cls != null) {
                if ("class".equals(this.l)) {
                    sVar.a(cls);
                    return;
                }
                if (cls.equals(x.class) && com.mob.commons.s.a("007+ddGfAdjfididk'e").equals(this.l)) {
                    sVar.a((Object) 70);
                    return;
                }
                if (cls.isEnum()) {
                    Object[] enumConstants = cls.getEnumConstants();
                    if (enumConstants != null) {
                        for (Object obj : enumConstants) {
                            if (((Enum) obj).name().equals(this.l)) {
                                sVar.a(obj);
                                return;
                            }
                        }
                    } else {
                        continue;
                    }
                } else {
                    try {
                        field = cls.getDeclaredField(this.l);
                    } catch (Throwable unused) {
                        field = null;
                    }
                    if (field != null && Modifier.isStatic(field.getModifiers())) {
                        field.setAccessible(true);
                        sVar.a(field.get(null));
                        return;
                    }
                    cls = cls.getSuperclass();
                }
            } else {
                y yVar = new y(14);
                yVar.b = this.b;
                yVar.c = this.c;
                yVar.n = this.n;
                yVar.p = com.mob.commons.s.a("003Qej(fi") + Character.toUpperCase(this.l.charAt(0)) + this.l.substring(1);
                yVar.i = 1;
                yVar.a(cls, new Object[0], sVar);
                return;
            }
        }
    }

    public void a(Class<?> cls, Object[] objArr, s sVar) {
        Class<?>[] parameterTypes;
        boolean[] zArr;
        boolean[] a2;
        Map map;
        List list;
        Class<?> cls2 = cls;
        if ("new".equals(this.p)) {
            if (List.class.isAssignableFrom(cls2) && objArr.length == 1 && objArr[0] != null && objArr[0].getClass().isArray()) {
                int length = Array.getLength(objArr[0]);
                if (cls2.equals(List.class)) {
                    list = new ArrayList(length);
                } else {
                    list = (List) cls.newInstance();
                }
                for (int i = 0; i < length; i++) {
                    list.add(Array.get(objArr[0], i));
                }
                sVar.a(list);
                return;
            }
            if (Map.class.isAssignableFrom(cls2) && objArr.length == 1 && objArr[0] != null) {
                if (cls2.equals(Map.class)) {
                    map = new HashMap();
                } else {
                    map = (Map) cls.newInstance();
                }
                if (objArr[0] instanceof Map) {
                    map.putAll((Map) objArr[0]);
                } else {
                    Class<?> cls3 = Class.forName("org.json.JSONObject");
                    a(map, a(objArr[0], cls3), cls3, Class.forName("org.json.JSONArray"));
                }
                sVar.a(map);
                return;
            }
            if (cls2.equals(aa.class)) {
                if (objArr.length == 2) {
                    sVar.a(new aa((Number) objArr[0], (Number) objArr[1], null));
                    return;
                }
                if (objArr.length == 3) {
                    sVar.a(new aa((Number) objArr[0], (Number) objArr[1], (Number) objArr[2]));
                    return;
                }
                throw new NoSuchMethodException("method name: new at line: " + this.b + "(" + this.c + ")");
            }
            boolean[][] zArr2 = new boolean[2];
            Constructor a3 = sVar.g().a(cls2, objArr, zArr2);
            if (a3 != null) {
                Object[] a4 = !zArr2[1][0] ? sVar.g().a(sVar, a3.getParameterTypes(), objArr, zArr2[0]) : objArr;
                a3.setAccessible(true);
                sVar.a(a3.newInstance(a4));
                return;
            }
            for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
                Class<?>[] parameterTypes2 = constructor.getParameterTypes();
                boolean[] zArr3 = new boolean[1];
                boolean[] a5 = sVar.g().a(parameterTypes2, objArr, zArr3);
                if (a5 != null) {
                    Object[] a6 = !zArr3[0] ? sVar.g().a(sVar, parameterTypes2, objArr, a5) : objArr;
                    constructor.setAccessible(true);
                    sVar.a(constructor.newInstance(a6));
                    return;
                }
            }
            throw new NoSuchMethodException("method name: new at line: " + this.b + "(" + this.c + ")");
        }
        if ("fromJson".equals(this.p) && Map.class.isAssignableFrom(cls2) && objArr.length == 1 && objArr[0] != null) {
            this.p = "new";
            a(cls, objArr, sVar);
            return;
        }
        if (cls2.equals(Array.class)) {
            if (this.p.equals(com.mob.commons.s.a("011ef%fgeeAeTfi8idecf")) && objArr.length == 2 && (objArr[1] instanceof Integer)) {
                sVar.a(Array.newInstance((Class<?>) objArr[0], ((Integer) objArr[1]).intValue()));
                return;
            }
            if ("copy".equals(this.p)) {
                int i2 = this.i;
                if (i2 == 5) {
                    System.arraycopy(objArr[0], Integer.parseInt(String.valueOf(objArr[1])), objArr[2], Integer.parseInt(String.valueOf(objArr[3])), Integer.parseInt(String.valueOf(objArr[44])));
                    return;
                }
                if (i2 == 2) {
                    System.arraycopy(objArr[0], 0, objArr[1], 0, Math.min(Array.getLength(objArr[0]), Array.getLength(objArr[1])));
                    return;
                }
                throw new NoSuchMethodException("method name: copy at line: " + this.b + "(" + this.c + ")");
            }
        } else if ("quit".equals(this.p) && cls2.equals(x.class)) {
            sVar.e();
            return;
        }
        if (sVar.g().a((Object) null, cls, this.p, objArr, sVar)) {
            return;
        }
        for (Class<?> cls4 = cls2; cls4 != null; cls4 = cls4.getSuperclass()) {
            boolean[][] zArr4 = new boolean[2];
            Method a7 = sVar.g().a(cls4, this.p, true, objArr, zArr4);
            if (a7 != null) {
                Object[] a8 = !zArr4[1][0] ? sVar.g().a(sVar, a7.getParameterTypes(), objArr, zArr4[0]) : objArr;
                a7.setAccessible(true);
                if (a7.getReturnType() == Void.TYPE) {
                    a7.invoke(null, a8);
                    return;
                } else {
                    sVar.a(a7.invoke(null, a8));
                    return;
                }
            }
        }
        while (cls2 != null) {
            for (Method method : cls2.getDeclaredMethods()) {
                if (method.getName().equals(this.p) && Modifier.isStatic(method.getModifiers()) && (a2 = sVar.g().a((parameterTypes = method.getParameterTypes()), objArr, (zArr = new boolean[1]))) != null) {
                    Object[] a9 = !zArr[0] ? sVar.g().a(sVar, parameterTypes, objArr, a2) : objArr;
                    method.setAccessible(true);
                    if (method.getReturnType() == Void.TYPE) {
                        method.invoke(null, a9);
                        return;
                    } else {
                        sVar.a(method.invoke(null, a9));
                        return;
                    }
                }
            }
            cls2 = cls2.getSuperclass();
        }
        throw new NoSuchMethodException("method name: " + this.p + " at line: " + this.b + "(" + this.c + ")");
    }

    private Object a(Object obj, Class<?> cls) {
        if (obj instanceof ByteArrayOutputStream) {
            return a(((ByteArrayOutputStream) obj).toByteArray(), cls);
        }
        if (obj instanceof byte[]) {
            return a(new String((byte[]) obj, "utf-8"), cls);
        }
        if (!(obj instanceof StringBuffer) && !(obj instanceof StringBuilder)) {
            if (obj instanceof String) {
                return cls.getConstructor(String.class).newInstance(obj);
            }
            if (obj.getClass().equals(cls)) {
                return obj;
            }
            throw new ClassCastException("Failed to cast " + obj + " to be " + cls.getName() + " at line: " + this.b + "(" + this.c + ")");
        }
        return a(obj.toString(), cls);
    }

    private void a(Map map, Object obj, Class<?> cls, Class<?> cls2) {
        Field declaredField = cls.getDeclaredField("nameValuePairs");
        declaredField.setAccessible(true);
        Map map2 = (Map) declaredField.get(obj);
        Field declaredField2 = cls.getDeclaredField("NULL");
        declaredField2.setAccessible(true);
        Object obj2 = declaredField2.get(null);
        for (Map.Entry entry : map2.entrySet()) {
            map.put(entry.getKey(), a(entry.getValue(), obj2, cls, cls2));
        }
    }

    private Object a(Object obj, Object obj2, Class<?> cls, Class<?> cls2) {
        if (obj == null || obj2.equals(obj)) {
            return null;
        }
        if (obj.getClass().equals(cls)) {
            HashMap hashMap = new HashMap();
            a((Map) hashMap, obj, cls, cls2);
            return hashMap;
        }
        if (!obj.getClass().equals(cls2)) {
            return obj;
        }
        Field declaredField = cls2.getDeclaredField("values");
        declaredField.setAccessible(true);
        List list = (List) declaredField.get(obj);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next(), obj2, cls, cls2));
        }
        return arrayList;
    }

    public void a(Object obj, Object[] objArr, s sVar) {
        byte[] bArr;
        String[] strArr;
        z zVar;
        String str;
        Class<?>[] parameterTypes;
        boolean[] zArr;
        boolean[] a2;
        Class<?>[] clsArr;
        Object[] objArr2 = objArr;
        int i = 0;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            Object obj2 = map.get(this.p);
            if (obj2 != null) {
                if (obj2 instanceof z) {
                    LinkedList<Object> b = ((z) obj2).b(objArr2);
                    if (b.size() > 0) {
                        sVar.a(b.get(0));
                        return;
                    }
                    return;
                }
                if (obj2 instanceof Method) {
                    sVar.a((Method) obj2, objArr2);
                    return;
                }
            } else {
                if ((com.mob.commons.s.a("005j>djdkeiec").equals(this.p) || com.mob.commons.s.a("0115dg.eKfi)d(ef6f8gldjdkeiec").equals(this.p)) && objArr2.length == 1 && objArr2[0] != null) {
                    if (objArr2[0] instanceof Class) {
                        clsArr = new Class[]{(Class) objArr2[0]};
                    } else if (objArr2[0] instanceof List) {
                        List list = (List) objArr2[0];
                        clsArr = (Class[]) list.toArray(new Class[list.size()]);
                    } else {
                        throw new NoSuchMethodException("method name: " + this.p + " at line: " + this.b + "(" + this.c + ")");
                    }
                    sVar.a(sVar.a(obj, com.mob.commons.s.a("005j@djdkeiec").equals(this.p), clsArr));
                    return;
                }
                if ("iterator".equals(this.p) && objArr2.length == 0) {
                    sVar.a(map.entrySet().iterator());
                    return;
                } else if ("toJson".equals(this.p) && objArr2.length == 0) {
                    sVar.a(Class.forName("org.json.JSONObject").getDeclaredConstructor(Map.class).newInstance(obj));
                    return;
                }
            }
        } else if (obj instanceof z) {
            z zVar2 = (z) obj;
            if (com.mob.commons.s.a("004ifIfiDi").equals(this.p)) {
                sVar.a(zVar2.a(objArr2));
                return;
            } else if (com.mob.commons.s.a("008cMdgdjdjecdiEe-ej").equals(this.p)) {
                sVar.a(zVar2.a(sVar, this.b, this.c));
                return;
            }
        } else if (obj instanceof Method) {
            if (com.mob.commons.s.a("004if4fi(i").equals(this.p)) {
                z.a aVar = new z.a();
                s b2 = sVar.b();
                try {
                    b2.a((Method) obj, objArr2);
                    aVar.b = b2.a();
                } catch (Throwable th) {
                    aVar.a = th;
                }
                sVar.a(aVar);
                return;
            }
            if (com.mob.commons.s.a("0133fi.fiQfdQccf fifidiff1gf").equals(this.p) && objArr2.length == 1) {
                ((Method) obj).setAccessible(((Boolean) objArr2[0]).booleanValue());
                return;
            }
        } else if (obj instanceof Collection) {
            Collection collection = (Collection) obj;
            int size = collection.size();
            if ("toArray".equals(this.p) && objArr2.length == 1 && objArr2[0] != null && (objArr2[0] instanceof Class)) {
                Object newInstance = Array.newInstance((Class<?>) objArr2[0], size);
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Array.set(newInstance, i, it.next());
                    i++;
                }
                sVar.a(newInstance);
                return;
            }
        } else if (obj.getClass().isArray()) {
            if ("iterator".equals(this.p) && objArr2.length == 0) {
                ArrayList arrayList = new ArrayList();
                int length = Array.getLength(obj);
                while (i < length) {
                    arrayList.add(Array.get(obj, i));
                    i++;
                }
                sVar.a(arrayList.iterator());
                return;
            }
            if ("toList".equals(this.p) && objArr2.length == 0) {
                ArrayList arrayList2 = new ArrayList();
                int length2 = Array.getLength(obj);
                while (i < length2) {
                    arrayList2.add(Array.get(obj, i));
                    i++;
                }
                sVar.a(arrayList2);
                return;
            }
            if (obj.getClass().getComponentType() == Byte.TYPE) {
                if (com.mob.commons.s.a("003!dfdchi").equals(this.p) && objArr2.length == 0) {
                    byte[] bArr2 = (byte[]) obj;
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr2, 0, bArr2.length);
                    Object a3 = a(byteArrayInputStream);
                    byteArrayInputStream.close();
                    sVar.a(a3);
                    return;
                }
                if ("hex".equals(this.p) && objArr2.length == 0) {
                    sVar.a(a((byte[]) obj));
                    return;
                } else if ("sha".equals(this.p) && objArr2.length == 1) {
                    MessageDigest messageDigest = MessageDigest.getInstance((String) objArr2[0]);
                    messageDigest.update((byte[]) obj);
                    sVar.a(messageDigest.digest());
                    return;
                }
            }
        } else if (Iterator.class.isAssignableFrom(obj.getClass())) {
            if ("hasNext".equals(this.p)) {
                sVar.a(Boolean.valueOf(((Iterator) obj).hasNext()));
                return;
            } else if ("next".equals(this.p)) {
                sVar.a(((Iterator) obj).next());
                return;
            } else if ("remove".equals(this.p)) {
                ((Iterator) obj).remove();
                return;
            }
        } else if (obj instanceof aa.a) {
            if ("hasNext".equals(this.p) && objArr2.length == 0) {
                sVar.a(Boolean.valueOf(((aa.a) obj).a()));
                return;
            } else if ("next".equals(this.p) && objArr2.length == 0) {
                sVar.a(((aa.a) obj).b());
                return;
            }
        } else if (obj instanceof aa) {
            if ("iterator".equals(this.p) && objArr2.length == 0) {
                sVar.a(((aa) obj).a());
                return;
            }
            if ("isInRange".equals(this.p) && objArr2.length == 1) {
                sVar.a(Boolean.valueOf(((aa) obj).a((Number) objArr2[0])));
                return;
            }
            if ("contains".equals(this.p) && objArr2.length == 1) {
                sVar.a(Boolean.valueOf(((aa) obj).b((Number) objArr2[0])));
                return;
            } else if ("boundary".equals(this.p) && objArr2.length == 0) {
                sVar.a(((aa) obj).b());
                return;
            }
        } else if (obj instanceof String) {
            if ("getBytes".equals(this.p)) {
                if (objArr2.length == 0) {
                    sVar.a(((String) obj).getBytes());
                    return;
                } else if (objArr2.length == 1 && (objArr2[0] instanceof String)) {
                    sVar.a(((String) obj).getBytes((String) objArr2[0]));
                    return;
                }
            } else if ("input".equals(this.p)) {
                if (objArr2.length == 0) {
                    sVar.a(new FileInputStream((String) obj));
                    return;
                } else if (objArr2.length == 1 && (objArr2[0] instanceof z)) {
                    FileInputStream fileInputStream = new FileInputStream((String) obj);
                    ((z) objArr2[0]).b(fileInputStream);
                    fileInputStream.close();
                    return;
                }
            } else if ("output".equals(this.p)) {
                if (objArr2.length == 0) {
                    sVar.a(new FileOutputStream((String) obj));
                    return;
                } else if (objArr2.length == 1 && (objArr2[0] instanceof z)) {
                    FileOutputStream fileOutputStream = new FileOutputStream((String) obj);
                    ((z) objArr2[0]).b(fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return;
                }
            } else {
                File file = null;
                String valueOf = null;
                String valueOf2 = null;
                FileInputStream fileInputStream2 = null;
                r3 = null;
                Collection collection2 = null;
                file = null;
                if (com.mob.commons.s.a("012?djYfd<dcgcdjdkdfgcdi<gf").equals(this.p)) {
                    if (objArr2.length == 0) {
                        valueOf = "utf-8";
                    } else if (objArr2.length == 1) {
                        valueOf = String.valueOf(objArr2[0]);
                    }
                    if (valueOf != null) {
                        FileInputStream fileInputStream3 = new FileInputStream((String) obj);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr3 = new byte[4096];
                        for (int read = fileInputStream3.read(bArr3); read != -1; read = fileInputStream3.read(bArr3)) {
                            byteArrayOutputStream.write(bArr3, 0, read);
                        }
                        fileInputStream3.close();
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                        sVar.a(new String(byteArrayOutputStream.toByteArray(), valueOf));
                        return;
                    }
                } else if (com.mob.commons.s.a("011QfgdjdiUif5fcdkgcdi]gf").equals(this.p)) {
                    if (objArr2.length == 1) {
                        valueOf2 = String.valueOf(objArr2[0]);
                        str = "utf-8";
                    } else if (objArr2.length == 2) {
                        valueOf2 = String.valueOf(objArr2[0]);
                        str = String.valueOf(objArr2[1]);
                    } else {
                        str = null;
                    }
                    if (valueOf2 != null) {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(valueOf2);
                        fileOutputStream2.write(((String) obj).getBytes(str));
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                        return;
                    }
                } else if (com.mob.commons.s.a("009)djTfdTdcfedi%ef+fi").equals(this.p)) {
                    String str2 = "utf-8";
                    if (objArr2.length == 0) {
                        zVar = null;
                        fileInputStream2 = new FileInputStream((String) obj);
                    } else if (objArr2.length == 1) {
                        if (objArr2[0] instanceof String) {
                            fileInputStream2 = new FileInputStream((String) obj);
                            str2 = (String) objArr2[0];
                            zVar = null;
                        } else {
                            if (objArr2[0] instanceof z) {
                                fileInputStream2 = new FileInputStream((String) obj);
                                zVar = (z) objArr2[0];
                            }
                            zVar = null;
                        }
                    } else {
                        if (objArr2.length == 2 && (objArr2[0] instanceof String) && (objArr2[1] instanceof z)) {
                            fileInputStream2 = new FileInputStream((String) obj);
                            str2 = (String) objArr2[0];
                            zVar = (z) objArr2[1];
                        }
                        zVar = null;
                    }
                    if (fileInputStream2 != null) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2, str2));
                        String readLine = bufferedReader.readLine();
                        if (zVar == null) {
                            ArrayList arrayList3 = new ArrayList();
                            while (readLine != null) {
                                arrayList3.add(readLine);
                                readLine = bufferedReader.readLine();
                            }
                            sVar.a(arrayList3);
                        } else {
                            while (readLine != null) {
                                zVar.b(readLine);
                                readLine = bufferedReader.readLine();
                            }
                        }
                        bufferedReader.close();
                        return;
                    }
                } else if (com.mob.commons.s.a("010CfgdjdiNifJfedi6ef]fi").equals(this.p)) {
                    String str3 = "utf-8";
                    if (objArr2.length >= 1) {
                        if (objArr2.length == 2 && (objArr2[1] instanceof String)) {
                            str3 = (String) objArr2[1];
                        }
                        if (objArr2[0] instanceof String) {
                            collection2 = new ArrayList();
                            collection2.add(objArr2[0]);
                        } else if (objArr2[0] instanceof Collection) {
                            collection2 = (Collection) objArr2[0];
                        } else if (objArr2[0].getClass().isArray()) {
                            collection2 = new ArrayList();
                            int length3 = Array.getLength(objArr2[0]);
                            for (int i2 = 0; i2 < length3; i2++) {
                                collection2.add(Array.get(objArr2[0], i2));
                            }
                        }
                    }
                    if (collection2 != null) {
                        FileOutputStream fileOutputStream3 = new FileOutputStream((String) obj);
                        Iterator it2 = collection2.iterator();
                        while (it2.hasNext()) {
                            fileOutputStream3.write((it2.next() + "\r\n").getBytes(str3));
                        }
                        fileOutputStream3.flush();
                        fileOutputStream3.close();
                        return;
                    }
                } else if (com.mob.commons.s.a("004fMei,fc").equals(this.p)) {
                    if (objArr2.length == 0) {
                        sVar.a(Runtime.getRuntime().exec((String) obj));
                        return;
                    }
                    if (objArr2.length == 1 || objArr2.length == 2) {
                        if (objArr2[0] instanceof String[]) {
                            strArr = (String[]) objArr2[0];
                        } else if (objArr2[0] instanceof List) {
                            List list2 = (List) objArr2[0];
                            int size2 = list2.size();
                            String[] strArr2 = new String[size2];
                            for (int i3 = 0; i3 < size2; i3++) {
                                Object obj3 = list2.get(i3);
                                strArr2[i3] = obj3 == null ? null : String.valueOf(obj3);
                            }
                            strArr = strArr2;
                        } else {
                            strArr = null;
                        }
                        if (objArr2.length == 2 && (objArr2[1] instanceof File)) {
                            file = (File) objArr2[1];
                        }
                        if (strArr != null) {
                            sVar.a(Runtime.getRuntime().exec((String) obj, strArr, file));
                            return;
                        }
                    }
                } else if (com.mob.commons.s.a("007PefdjdkdffkVf$ei").equals(this.p) && objArr2.length == 0) {
                    String str4 = (String) obj;
                    int length4 = str4.length();
                    if (length4 % 2 == 1) {
                        length4++;
                        bArr = new byte[length4 / 2];
                        str4 = "0" + str4;
                    } else {
                        bArr = new byte[length4 / 2];
                    }
                    int i4 = 0;
                    while (i < length4) {
                        int i5 = i + 2;
                        bArr[i4] = (byte) Integer.parseInt(str4.substring(i, i5), 16);
                        i4++;
                        i = i5;
                    }
                    sVar.a(bArr);
                    return;
                }
            }
        } else if (obj instanceof InputStream) {
            if (com.mob.commons.s.a("017iTdkfl<didSeeWej(dgYiRelQiHdj6fd3df").equals(this.p) && objArr2.length == 0) {
                sVar.a(new DataInputStream((InputStream) obj));
                return;
            }
            if (com.mob.commons.s.a("021iVdkfjdgefef>fVdjJf%dceeVejXdg iCel!i8dj>fdKdf").equals(this.p) && objArr2.length == 0) {
                sVar.a(new BufferedInputStream((InputStream) obj));
                return;
            }
            if (com.mob.commons.s.a("017i?dkidijeeglee=ejWdgDi4el+i$dj@fdJdf").equals(this.p) && objArr2.length == 0) {
                sVar.a(new GZIPInputStream((InputStream) obj));
                return;
            } else if (com.mob.commons.s.a("019i9dkghffhgUfci:ee+ej'dgOiGel+i<dj4fdDdf").equals(this.p) && objArr2.length == 0) {
                sVar.a(new ObjectInputStream((InputStream) obj));
                return;
            } else if (com.mob.commons.s.a("003=dfdchi").equals(this.p) && objArr2.length == 0) {
                a((InputStream) obj);
            }
        } else if (obj instanceof OutputStream) {
            if (com.mob.commons.s.a("018iXdkflGdid-ghdg[ij_dg+iFel1i+dj(fd)df").equals(this.p) && objArr2.length == 0) {
                sVar.a(new DataOutputStream((OutputStream) obj));
                return;
            }
            if (com.mob.commons.s.a("022i6dkfjdgefefUf:dj fLdcghdgOij)dgTiIel(i+djBfd@df").equals(this.p) && objArr2.length == 0) {
                sVar.a(new BufferedOutputStream((OutputStream) obj));
                return;
            }
            if (com.mob.commons.s.a("018i)dkidijeeglghdg[ijMdgAiFel5iIdj:fd>df").equals(this.p) && objArr2.length == 0) {
                sVar.a(new GZIPOutputStream((OutputStream) obj));
                return;
            } else if (com.mob.commons.s.a("020iWdkghffhg?fci0ghdg>ijVdgLiMelDiVdj*fd_df").equals(this.p) && objArr2.length == 0) {
                sVar.a(new ObjectOutputStream((OutputStream) obj));
                return;
            }
        } else if (obj instanceof Class) {
            if (com.mob.commons.s.a("006NdidfCjGdkdjEi").equals(this.p)) {
                if (objArr2.length == 0) {
                    Class<?> cls = (Class) obj;
                    sVar.a(cls.getSimpleName(), cls);
                    return;
                } else if (objArr2.length == 1 && (objArr2[0] instanceof String)) {
                    sVar.a((String) objArr2[0], (Class<?>) obj);
                    return;
                }
            }
        } else if (obj instanceof Throwable) {
            if (com.mob.commons.s.a("005ih-djdkfg").equals(this.p) && objArr2.length == 0) {
                throw ((Throwable) obj);
            }
        } else if (AccessibleObject.class.isAssignableFrom(obj.getClass()) && com.mob.commons.s.a("013%fi>fi6fdQccf4fifidiff>gf").equals(this.p) && objArr2.length == 1) {
            ((AccessibleObject) obj).setAccessible(((Boolean) objArr2[0]).booleanValue());
            return;
        }
        if (com.mob.commons.s.a("004g6dk%c$eh").equals(this.p) && objArr2.length > 0 && (objArr2[0] instanceof z)) {
            synchronized (obj) {
                z zVar3 = (z) objArr2[0];
                int length5 = objArr2.length - 1;
                Object[] objArr3 = new Object[length5];
                if (objArr2.length > 1) {
                    System.arraycopy(objArr2, 1, objArr3, 0, length5);
                }
                LinkedList<Object> b3 = zVar3.b(objArr3);
                if (!b3.isEmpty()) {
                    sVar.a(b3.get(0));
                }
            }
            return;
        }
        Class<?> cls2 = obj.getClass();
        if (sVar.g().a(obj, cls2, this.p, objArr, sVar)) {
            return;
        }
        for (Class<?> cls3 = cls2; cls3 != null; cls3 = cls3.getSuperclass()) {
            boolean[][] zArr2 = new boolean[2];
            Method a4 = sVar.g().a(cls3, this.p, false, objArr, zArr2);
            if (a4 != null) {
                if (!zArr2[1][0]) {
                    objArr2 = sVar.g().a(sVar, a4.getParameterTypes(), objArr2, zArr2[0]);
                }
                a4.setAccessible(true);
                if (a4.getReturnType() == Void.TYPE) {
                    a4.invoke(obj, objArr2);
                    return;
                } else {
                    sVar.a(a4.invoke(obj, objArr2));
                    return;
                }
            }
        }
        while (cls2 != null) {
            for (Method method : cls2.getDeclaredMethods()) {
                if (method.getName().equals(this.p) && !Modifier.isStatic(method.getModifiers()) && (a2 = sVar.g().a((parameterTypes = method.getParameterTypes()), objArr2, (zArr = new boolean[1]))) != null) {
                    if (!zArr[0]) {
                        objArr2 = sVar.g().a(sVar, parameterTypes, objArr2, a2);
                    }
                    method.setAccessible(true);
                    if (method.getReturnType() == Void.TYPE) {
                        method.invoke(obj, objArr2);
                        return;
                    } else {
                        sVar.a(method.invoke(obj, objArr2));
                        return;
                    }
                }
            }
            cls2 = cls2.getSuperclass();
        }
        throw new NoSuchMethodException("method name: " + this.p + " at line: " + this.b + "(" + this.c + ")");
    }

    private String a(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        byte[] bArr = new byte[1024];
        MessageDigest messageDigest = MessageDigest.getInstance(com.mob.commons.s.a("003+hcflhi"));
        int read = inputStream.read(bArr);
        while (read != -1) {
            messageDigest.update(bArr, 0, read);
            read = inputStream.read(bArr);
        }
        return a(messageDigest.digest());
    }

    private String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            stringBuffer.append(String.format("%02x", Byte.valueOf(b)));
        }
        return stringBuffer.toString();
    }
}
