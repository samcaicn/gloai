package com.baidu.tiny.yu.Hx;

import ab.yu.yu.yu.g;
import android.content.Context;
import android.os.Build;
import com.baidu.tiny.Tiny;
import com.baidu.tiny.yu.P.c;
import com.baidu.tiny.yu.P.d;
import dalvik.system.DexClassLoader;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class a extends DexClassLoader {
    private static Method a;
    private final ClassLoader b;
    private Context c;

    public a(c cVar, String str, String str2, String str3, ClassLoader classLoader, Context context) {
        super(str, str2, str3, classLoader);
        a(cVar, str, classLoader);
        this.c = context;
        this.b = context.getClassLoader();
        a(this.b);
    }

    private static void a(ClassLoader classLoader) {
        Class<?> cls = classLoader.getClass();
        if (a == null) {
            a = ab.yu.yu.ZP.a.a(cls, "loadClass", (Class<?>[]) new Class[]{String.class, Boolean.TYPE});
            if (a == null) {
                throw new NoSuchMethodError("loadClass");
            }
        }
    }

    @Override // java.lang.ClassLoader
    protected Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
        try {
            Class<?> loadClass = super.loadClass(str, z);
            if (loadClass != null) {
                return loadClass;
            }
        } catch (ClassNotFoundException e) {
        }
        try {
            return a(str, z);
        } catch (ClassNotFoundException e2) {
            throw e2;
        }
    }

    private Class<?> a(String str, boolean z) throws ClassNotFoundException {
        try {
            return (Class) a.invoke(this.b, str, Boolean.valueOf(z));
        } catch (IllegalAccessException e) {
            throw new ClassNotFoundException("Calling the loadClass method failed (IllegalAccessException)", e);
        } catch (InvocationTargetException e2) {
            throw new ClassNotFoundException("Calling the loadClass method failed (InvocationTargetException)", e2);
        }
    }

    private void a(c cVar, String str, ClassLoader classLoader) {
        if (Build.VERSION.SDK_INT >= 21) {
            return;
        }
        try {
            List<File> a2 = a(cVar, str);
            if (a2 != null && a2.size() > 0) {
                LinkedList linkedList = new LinkedList();
                Class<?> cls = Class.forName("dalvik.system.BaseDexClassLoader");
                Object a3 = ab.yu.yu.ZP.a.a(cls, this, "pathList");
                linkedList.add((Object[]) ab.yu.yu.ZP.a.a(a3.getClass(), a3, "dexElements"));
                String b = com.baidu.tiny.yu.ab.a.b(this.c, cVar.c, new d(cVar.b));
                Iterator<File> it = a2.iterator();
                while (it.hasNext()) {
                    Object a4 = ab.yu.yu.ZP.a.a(cls, new DexClassLoader(it.next().getAbsolutePath(), b, b, classLoader), "pathList");
                    linkedList.add((Object[]) ab.yu.yu.ZP.a.a(a4.getClass(), a4, "dexElements"));
                }
                ab.yu.yu.ZP.a.a(a3.getClass(), a3, "dexElements", a(linkedList));
                ab.yu.yu.yu.c.c(new File(b));
                int length = Array.getLength(ab.yu.yu.ZP.a.a(a3.getClass(), a3, "dexElements"));
                StringBuilder sb = new StringBuilder();
                sb.append("dexElements length : ");
                sb.append(length);
                ab.yu.yu.ab.a.a(Tiny.TAG, sb.toString());
            }
        } catch (Exception e) {
            ab.yu.yu.ab.a.d(Tiny.TAG, e.toString());
        }
        ab.yu.yu.ab.a.a(Tiny.TAG, "installMultiDexesBeforeLollipop end");
    }

    private Object a(List<Object[]> list) {
        Object[] objArr = null;
        int i = 0;
        for (Object[] objArr2 : list) {
            if (objArr == null) {
                objArr = objArr2;
            }
            i += objArr2.length;
        }
        Object[] objArr3 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        int i2 = 0;
        for (Object[] objArr4 : list) {
            System.arraycopy(objArr4, 0, objArr3, i2, objArr4.length);
            i2 += objArr4.length;
        }
        return objArr3;
    }

    private List<File> a(c cVar, String str) {
        ZipFile zipFile;
        List<File> a2;
        ZipFile zipFile2 = null;
        try {
            if (cVar != null) {
                try {
                    zipFile = new ZipFile(str);
                    try {
                        a2 = a(this.c, cVar, zipFile);
                        zipFile2 = zipFile;
                    } catch (Exception e) {
                        e = e;
                        ab.yu.yu.ab.a.d(Tiny.TAG, e.toString());
                        g.a(zipFile);
                        return null;
                    }
                } catch (Exception e2) {
                    e = e2;
                    zipFile = null;
                } catch (Throwable th) {
                    th = th;
                    g.a((Closeable) null);
                    throw th;
                }
            } else {
                a2 = null;
            }
            g.a(zipFile2);
            return a2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static List<File> a(Context context, c cVar, ZipFile zipFile) {
        LinkedList linkedList = new LinkedList();
        Enumeration<? extends ZipEntry> entries = zipFile.entries();
        String str = null;
        while (entries.hasMoreElements()) {
            ZipEntry nextElement = entries.nextElement();
            String name = nextElement.getName();
            if (!name.contains("../")) {
                try {
                    if (name.contains(".dex") && !name.equals("classes.dex")) {
                        if (str == null) {
                            str = com.baidu.tiny.yu.ab.a.b(context, cVar.c, new d(cVar.b));
                        }
                        File file = new File(str, name);
                        a(zipFile, nextElement, file);
                        linkedList.add(file);
                        StringBuilder sb = new StringBuilder();
                        sb.append("dex path is : ");
                        sb.append(file.getAbsolutePath());
                        ab.yu.yu.ab.a.a(Tiny.TAG, sb.toString());
                    }
                } catch (Exception e) {
                    ab.yu.yu.ab.a.d(Tiny.TAG, e.toString());
                }
            }
        }
        return linkedList;
    }

    private static void a(ZipFile zipFile, ZipEntry zipEntry, File file) throws IOException {
        InputStream inputStream;
        try {
            inputStream = zipFile.getInputStream(zipEntry);
            try {
                ab.yu.yu.yu.c.a(inputStream, file);
                StringBuilder sb = new StringBuilder();
                sb.append("extractFile Success : ");
                sb.append(file.getName());
                ab.yu.yu.ab.a.a(Tiny.TAG, sb.toString());
                g.a(inputStream);
            } catch (Throwable th) {
                th = th;
                g.a(inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }
}
