package ab.yu.yu.z;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class b {
    private static Map<String, Integer> a = new a(32);
    private static int b = -1;

    public static synchronized int a() {
        int i;
        synchronized (b.class) {
            if (-1 == b) {
                b = 0;
                try {
                    List list = (List) ab.yu.yu.ZP.a.a(ab.yu.yu.ZP.a.a("com.qihoo360.replugin.RePlugin"), "getPluginInfoList", (Class<?>[]) new Class[0]).invoke(null, new Object[0]);
                    Method a2 = ab.yu.yu.ZP.a.a(ab.yu.yu.ZP.a.a("com.qihoo360.replugin.model.PluginInfo"), "getPackageName", (Class<?>[]) new Class[0]);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Integer num = a.get((String) a2.invoke(it.next(), new Object[0]));
                        if (num != null) {
                            b = num.intValue() | b;
                        }
                    }
                } catch (Exception e) {
                    b = 0;
                }
            }
            i = b;
        }
        return i;
    }
}
