package com.yunke.phonebridge.hotupdate;
public class DexInjector {
    private static final String TAG = "DexInjector";

    public DexInjector()
    {
        return;
    }

    private static reflect.Field findField(Class p3, String p4)
    {
        Class v0_0 = p3;
        while (v0_0 != null) {
            try {
                p3 = v0_0.getDeclaredField(p4);
                return p3;
            } catch (NoSuchFieldException) {
                v0_0 = v0_0.getSuperclass();
            }
        }
        StringBuilder v4_1 = C.g.q("Field ", p4, " not found in ");
        v4_1.append(p3.getName());
        v4_1.append(" hierarchy");
        throw new NoSuchFieldException(v4_1.toString());
    }

    private static Object getDexElements(ClassLoader p3)
    {
        reflect.Field v0_3 = com.yunke.phonebridge.hotupdate.DexInjector.findField(p3.getClass(), "pathList");
        v0_3.setAccessible(1);
        Object v3_2 = v0_3.get(p3);
        reflect.Field v0_2 = com.yunke.phonebridge.hotupdate.DexInjector.findField(v3_2.getClass(), "dexElements");
        v0_2.setAccessible(1);
        return v0_2.get(v3_2);
    }

    public static boolean inject(ClassLoader p5, String p6, java.io.File p7)
    {
        int v4_2 = new StringBuilder("开始 Dex 注入, Plugin: ");
        v4_2.append(p6);
        android.util.Log.i("DexInjector", v4_2.toString());
        int v6_1 = com.yunke.phonebridge.hotupdate.DexInjector.getDexElements(new dalvik.system.DexClassLoader(p6, p7.getAbsolutePath(), 0, p5));
        if (v6_1 != 0) {
            Object v7_2 = com.yunke.phonebridge.hotupdate.DexInjector.getDexElements(p5);
            if (v7_2 != null) {
                Object v2_3 = com.yunke.phonebridge.hotupdate.DexInjector.mergeArrays(v6_1, v7_2);
                com.yunke.phonebridge.hotupdate.DexInjector.setDexElements(p5, v2_3);
                int v5_2 = new StringBuilder("Dex 注入成功, Plugin elements: ");
                v5_2.append(reflect.Array.getLength(v6_1));
                v5_2.append(", Host elements: ");
                v5_2.append(reflect.Array.getLength(v7_2));
                v5_2.append(", Merged elements: ");
                v5_2.append(reflect.Array.getLength(v2_3));
                android.util.Log.i("DexInjector", v5_2.toString());
                return 1;
            } else {
                android.util.Log.e("DexInjector", "无法获取 Host dexElements");
                return 0;
            }
        } else {
            android.util.Log.e("DexInjector", "无法获取 Plugin dexElements");
            return 0;
        }
    }

    private static Object mergeArrays(Object p4, Object p5)
    {
        int v0 = reflect.Array.getLength(p4);
        int v1 = reflect.Array.getLength(p5);
        Object v2_0 = reflect.Array.newInstance(p4.getClass().getComponentType(), (v0 + v1));
        System.arraycopy(p4, 0, v2_0, 0, v0);
        System.arraycopy(p5, 0, v2_0, v0, v1);
        return v2_0;
    }

    private static void setDexElements(ClassLoader p3, Object p4)
    {
        reflect.Field v0_3 = com.yunke.phonebridge.hotupdate.DexInjector.findField(p3.getClass(), "pathList");
        v0_3.setAccessible(1);
        Object v3_1 = v0_3.get(p3);
        reflect.Field v0_2 = com.yunke.phonebridge.hotupdate.DexInjector.findField(v3_1.getClass(), "dexElements");
        v0_2.setAccessible(1);
        v0_2.set(v3_1, p4);
        return;
    }
}
