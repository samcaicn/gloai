package ms.bd.c;

import android.content.Context;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f0 {
    protected static String LIBNAME;
    protected static String SensorLibName;

    public static synchronized void a(Context context, int i, Map<String, String> map) {
        synchronized (f0.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            d2.a(context2, LIBNAME, SensorLibName, false);
            ArrayList arrayList = new ArrayList();
            String[] strArr = null;
            if (map2 != null) {
                Iterator it = map2.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
                    String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite");
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        arrayList.add(str);
                        arrayList.add(str2);
                    }
                }
                strArr = (String[]) arrayList.toArray(new String[0]);
            }
            int i2 = b.a;
            l.a(83886081, i, 0L, null, strArr);
        }
    }
}
