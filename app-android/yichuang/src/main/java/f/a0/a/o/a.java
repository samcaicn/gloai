package f.a0.a.o;

import androidx.collection.SimpleArrayMap;
import androidx.fragment.app.Fragment;
import java.lang.reflect.Field;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a {
    public static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static Field b(Class cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            return declaredField;
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    public static void c(Class cls) {
        try {
            if (Fragment.class.getName().contains("support")) {
                ((SimpleArrayMap) b(Fragment.class, "sClassMap").get(null)).put(cls.getName(), cls);
                return;
            }
            Field b = b(Fragment.class, "sClassMap");
            if (b != null) {
                ((SimpleArrayMap) b.get(null)).put(cls.getName(), cls);
                return;
            }
            Class a = a("androidx.fragment.app.FragmentFactory");
            if (a == null) {
                return;
            }
            Field b2 = b(a, "sClassMap");
            if (b2 != null) {
                ((SimpleArrayMap) b2.get(null)).put(cls.getName(), cls);
                return;
            }
            Field b3 = b(a, "sClassCacheMap");
            if (b3 != null) {
                SimpleArrayMap simpleArrayMap = (SimpleArrayMap) b3.get(null);
                SimpleArrayMap simpleArrayMap2 = new SimpleArrayMap();
                simpleArrayMap2.put(cls.getName(), cls);
                simpleArrayMap.put(cls.getClassLoader(), simpleArrayMap2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
