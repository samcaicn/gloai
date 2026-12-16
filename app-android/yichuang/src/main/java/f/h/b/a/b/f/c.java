package f.h.b.a.b.f;

import android.text.TextUtils;
import cn.sharesdk.onekeyshare.themes.classic.PlatformPageAdapter;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: MonitorConfigure.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c {
    public static b a = new a();
    public static ConcurrentHashMap<String, b> b;

    static {
        ConcurrentHashMap<String, b> concurrentHashMap = new ConcurrentHashMap<>();
        b = concurrentHashMap;
        concurrentHashMap.put("default", a);
    }

    public static int a(String str) {
        if (!TextUtils.isEmpty(str) && b.get(str) != null) {
            return b.get(str).reportInterval();
        }
        return a.reportInterval();
    }

    public static List<String> b(String str, String str2) {
        if (!TextUtils.isEmpty(str) && b.get(str) != null) {
            return b.get(str).reportUrl(str2);
        }
        return a.reportUrl(str2);
    }

    public static void c(String str, b bVar) {
        if (bVar == null) {
            return;
        }
        b.put(str, bVar);
    }

    public static int d(String str) {
        if (!TextUtils.isEmpty(str) && b.get(str) != null) {
            return b.get(str).reportCount();
        }
        return a.reportCount();
    }

    public static JSONObject e(String str) {
        if (!TextUtils.isEmpty(str) && b.get(str) != null) {
            return b.get(str).reportJsonHeaderInfo();
        }
        return a.reportJsonHeaderInfo();
    }

    public static int f(String str) {
        if (!TextUtils.isEmpty(str) && b.get(str) != null) {
            return b.get(str).reportFailRepeatCount();
        }
        return a.reportFailRepeatCount();
    }

    public static int g(String str) {
        int reportFailRepeatBaseTime;
        if (!TextUtils.isEmpty(str) && b.get(str) != null) {
            reportFailRepeatBaseTime = b.get(str).reportFailRepeatBaseTime();
        } else {
            reportFailRepeatBaseTime = a.reportFailRepeatBaseTime();
        }
        return reportFailRepeatBaseTime * PlatformPageAdapter.MIN_CLICK_INTERVAL;
    }

    public static boolean h(String str) {
        if (!TextUtils.isEmpty(str) && b.get(str) != null) {
            return b.get(str).getRemoveSwitch();
        }
        return a.getRemoveSwitch();
    }
}
