package com.mob.commons.cc;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class s {
    private u a;
    private HashMap<String, Object> c;
    private s e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f257f;
    private LinkedList<Object> b = new LinkedList<>();
    private HashMap<String, Class<?>> d = new HashMap<>();

    public s(HashMap<String, Object> hashMap, u uVar) {
        this.a = uVar;
        this.c = new HashMap<>(hashMap);
    }

    public void a(Object obj) {
        this.b.push(obj);
    }

    public void b(String str, Object obj) {
        if (this.c.containsKey(str)) {
            this.c.put(str, obj);
            return;
        }
        s sVar = this.e;
        if (sVar != null) {
            sVar.b(str, obj);
            return;
        }
        throw new RuntimeException("\"" + str + "\" has not defined");
    }

    public s c() {
        return this.e;
    }

    public int d() {
        return this.b.size();
    }

    public void e() {
        this.f257f = true;
    }

    public boolean f() {
        return this.f257f;
    }

    public u g() {
        return this.a;
    }

    public Object a() {
        return this.b.pop();
    }

    public void a(String str, Object obj) {
        if (!this.c.containsKey(str)) {
            this.c.put(str, obj);
            return;
        }
        throw new RuntimeException("\"" + str + "\" has defined");
    }

    public Object a(String str) {
        for (s sVar = this; sVar != null; sVar = sVar.e) {
            if (sVar.c.containsKey(str)) {
                return sVar.c.get(str);
            }
        }
        throw new RuntimeException("Can not find \"" + str + "\"");
    }

    public Class<?> b(String str) {
        for (s sVar = this; sVar != null; sVar = sVar.e) {
            if (sVar.d.containsKey(str)) {
                return sVar.d.get(str);
            }
        }
        throw new RuntimeException("Can not find class " + str);
    }

    public void a(String str, Class<?> cls) {
        this.d.put(str, cls);
    }

    public s b() {
        s sVar = new s(new HashMap(), this.a);
        sVar.e = this;
        return sVar;
    }

    public Object a(final Object obj, final boolean z, Class<?>... clsArr) {
        return Proxy.newProxyInstance(getClass().getClassLoader(), clsArr, new InvocationHandler() { // from class: com.mob.commons.cc.s.1
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj2, Method method, Object[] objArr) {
                Throwable th;
                z zVar;
                LinkedList<Object> b;
                try {
                    Object obj3 = obj;
                    if (obj3 == null) {
                        zVar = null;
                    } else if (obj3 instanceof z) {
                        zVar = (z) obj3;
                    } else {
                        zVar = (z) ((Map) obj3).get(method.getName());
                    }
                    if (zVar != null) {
                        if (objArr == null) {
                            objArr = new Object[0];
                        }
                        if (z) {
                            b = zVar.b(objArr);
                        } else {
                            try {
                                b = zVar.b(objArr);
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    throw th;
                                } catch (Throwable unused) {
                                }
                            }
                        }
                        if (b.isEmpty()) {
                            return null;
                        }
                        return b.get(0);
                    }
                } catch (Throwable unused2) {
                }
                th = null;
                if (th == null) {
                    return null;
                }
                throw th;
            }
        });
    }

    public void a(Method method, int i) {
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = a();
        }
        a(method, objArr);
    }

    public void a(Method method, Object[] objArr) {
        Object obj;
        if (Modifier.isStatic(method.getModifiers())) {
            obj = null;
        } else if (objArr.length > 0) {
            obj = objArr[0];
            int length = objArr.length - 1;
            Object[] objArr2 = new Object[length];
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                objArr2[i] = objArr[i2];
                i = i2;
            }
            objArr = objArr2;
        } else {
            throw new RuntimeException("receiver not found");
        }
        method.setAccessible(true);
        for (int i3 = 0; i3 < objArr.length; i3++) {
            if (method.getParameterTypes()[i3].isInterface() && (objArr[i3] instanceof z)) {
                objArr[i3] = a(objArr[i3], true, method.getParameterTypes()[i3]);
            }
        }
        if (method.getReturnType() == Void.TYPE) {
            method.invoke(obj, objArr);
        } else {
            a(method.invoke(obj, objArr));
        }
    }
}
