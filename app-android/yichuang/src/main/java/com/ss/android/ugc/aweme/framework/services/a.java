package com.ss.android.ugc.aweme.framework.services;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: ConfigLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class a {
    private static final String[] a = {"services/", "services/AwemeLive/", "services/AwemeIM/", "services/AwemeReactNative/", "services/AwemePush/", "services/AwemeShare/", "services/AwemeMain/", "services/AwemePlugin/", "services/SdkDebugger/", "services/AwemeMusic/", "services/AwemeVideo/", "services/AwemeFramework/", "services/AwemeCommerce/"};
    private static final Map<String, List<C0010a>> b = Collections.synchronizedMap(new LinkedHashMap());

    public static <T> Iterator<T> a(Class<T> cls) {
        ClassLoader classLoader = cls.getClassLoader();
        return new b(a(cls, classLoader), cls, classLoader);
    }

    private static <T> List<C0010a> a(Class<T> cls, ClassLoader classLoader) {
        Map<String, List<C0010a>> map = b;
        synchronized (map) {
            List<C0010a> list = (List) ZeusTransformUtils.preCheckCast(map.get(cls.getName()), List.class, "com.byted.broadcast.lite");
            if (list != null) {
                return list;
            }
            List<C0010a> linkedList = new LinkedList<>();
            for (String str : a) {
                Enumeration<URL> a2 = a(cls, classLoader, str);
                while (a2 != null && a2.hasMoreElements()) {
                    linkedList.addAll(a((URL) ZeusTransformUtils.preCheckCast(a2.nextElement(), URL.class, "com.byted.broadcast.lite")));
                }
            }
            Map<String, List<C0010a>> map2 = b;
            synchronized (map2) {
                if (!map2.containsKey(cls.getName())) {
                    map2.put(cls.getName(), linkedList);
                } else {
                    linkedList = (List) ZeusTransformUtils.preCheckCast(map2.get(cls.getName()), List.class, "com.byted.broadcast.lite");
                }
            }
            return linkedList;
        }
    }

    private static Enumeration<URL> a(Class cls, ClassLoader classLoader, String str) {
        String str2 = str + cls.getName();
        if (classLoader == null) {
            try {
                return ClassLoader.getSystemResources(str2);
            } catch (IOException e2) {
                e2.printStackTrace();
                return null;
            }
        }
        try {
            return classLoader.getResources(str2);
        } catch (IOException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    private static List<C0010a> a(URL url) {
        for (int i = 0; i < 3; i++) {
            try {
                return b(url);
            } catch (ConcurrentModificationException e2) {
                if (i < 2) {
                    try {
                        Thread.sleep(2L);
                    } catch (InterruptedException e3) {
                        e3.printStackTrace();
                    }
                } else {
                    throw e2;
                }
            }
        }
        return new LinkedList();
    }

    private static List<C0010a> b(URL url) {
        InputStream inputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        IOException e2;
        LinkedList linkedList = new LinkedList();
        BufferedReader bufferedReader2 = null;
        try {
            inputStream = url.openStream();
            try {
                inputStreamReader = new InputStreamReader(inputStream);
            } catch (IOException e3) {
                bufferedReader = null;
                e2 = e3;
                inputStreamReader = null;
            } catch (Throwable th) {
                th = th;
                inputStreamReader = null;
            }
        } catch (IOException e4) {
            inputStreamReader = null;
            bufferedReader = null;
            e2 = e4;
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
            inputStreamReader = null;
        }
        try {
            bufferedReader = new BufferedReader(inputStreamReader);
            try {
                try {
                    for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                        C0010a a2 = C0010a.a(readLine);
                        if (a2 != null) {
                            linkedList.add(a2);
                        }
                    }
                } catch (IOException e5) {
                    e2 = e5;
                    e2.printStackTrace();
                    a(bufferedReader);
                    a(inputStreamReader);
                    a(inputStream);
                    return linkedList;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader2 = bufferedReader;
                a(bufferedReader2);
                a(inputStreamReader);
                a(inputStream);
                throw th;
            }
        } catch (IOException e6) {
            bufferedReader = null;
            e2 = e6;
        } catch (Throwable th4) {
            th = th4;
            a(bufferedReader2);
            a(inputStreamReader);
            a(inputStream);
            throw th;
        }
        a(bufferedReader);
        a(inputStreamReader);
        a(inputStream);
        return linkedList;
    }

    private static void a(Closeable closeable) {
        Closeable closeable2 = (Closeable) ZeusTransformUtils.wrapperContextForParams(closeable, Closeable.class, "com.byted.broadcast.lite");
        if (closeable2 != null) {
            try {
                closeable2.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ConfigLoader.java */
    /* renamed from: com.ss.android.ugc.aweme.framework.services.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class C0010a {
        public final String a;
        public final boolean b;
        public Object c;

        public C0010a(String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        public static C0010a a(String str) {
            if (str == null || "".equals(str)) {
                return null;
            }
            String[] split = str.split(":");
            return new C0010a(split[0], split.length > 1 ? Boolean.parseBoolean(split[1]) : false);
        }
    }

    /* compiled from: ConfigLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class b<T> implements Iterator<T> {
        private List<C0010a> a;
        private ClassLoader b;
        private Class c;

        /* renamed from: d, reason: collision with root package name */
        private int f226d;

        public b(List<C0010a> list, Class<T> cls, ClassLoader classLoader) {
            List<C0010a> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.f226d = 0;
            this.b = classLoader;
            this.c = cls;
            this.a = list2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            List<C0010a> list = this.a;
            return list != null && this.f226d < list.size();
        }

        @Override // java.util.Iterator
        public T next() {
            C0010a c0010a = (C0010a) ZeusTransformUtils.preCheckCast(this.a.get(this.f226d), C0010a.class, "com.byted.broadcast.lite");
            this.f226d++;
            synchronized (c0010a) {
                if (c0010a.b && c0010a.c != null) {
                    return (T) c0010a.c;
                }
                if (c0010a.b) {
                    c0010a.c = a(c0010a);
                    return (T) c0010a.c;
                }
                return a(c0010a);
            }
        }

        private T a(C0010a c0010a) {
            try {
                Class<?> cls = Class.forName(c0010a.a, false, this.b);
                if (!this.c.isAssignableFrom(cls)) {
                    throw new RuntimeException(new ClassCastException("source: " + cls.getName() + ", dest: " + this.c.getName()));
                }
                try {
                    Constructor<?> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    return (T) declaredConstructor.newInstance(new Object[0]);
                } catch (IllegalAccessException e2) {
                    throw new RuntimeException(e2);
                } catch (InstantiationException e3) {
                    throw new RuntimeException(e3);
                } catch (NoSuchMethodException e4) {
                    throw new RuntimeException(e4);
                } catch (InvocationTargetException e5) {
                    throw new RuntimeException(e5);
                }
            } catch (ClassNotFoundException e6) {
                throw new RuntimeException(e6);
            }
        }
    }
}
