package com.bytedance.android.live.browser.webview.fragment;

import android.app.Activity;
import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.browser.utils.e;
import com.bytedance.android.live.core.b.a;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: AbsHybridParamHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {
    public static int a(Uri uri, String str, int i, int i2) {
        if (i == -1) {
            i = i2;
        }
        if (uri != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (str != null && !str.startsWith("#") && !"white".equals(str) && !"black".equals(str)) {
                        str = "#" + str;
                    }
                    return Color.parseColor(str);
                }
            } catch (Exception e) {
                a.b("AbsHybridParamHelper", e);
                return i2;
            }
        }
        return i;
    }

    @Deprecated
    public static boolean a(String str) {
        List list = (List) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_THEME_LIGHT_ALLOW_LIST.getValue(), List.class, "com.byted.broadcast.lite");
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (!str2.startsWith("http")) {
                    str2 = "http://" + str2;
                }
                Uri parse = Uri.parse(str2);
                if (parse != null && (TextUtils.isEmpty(parse.getPath()) || str.contains(parse.getPath()))) {
                    if (TextUtils.isEmpty(parse.getHost()) || str.contains(parse.getHost())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void a(Activity activity, boolean z, String str, String str2, boolean z2, boolean z3) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 != null) {
            if (z) {
                e.a(activity2);
                e.c(activity2);
                a(activity2, "#FFFFFFFF");
                return;
            }
            if ("white".equals(str)) {
                e.b(activity2);
                e.c(activity2);
            } else if ("black".equals(str)) {
                e.a(activity2);
                if (!z2 && !z3) {
                    e.c(activity2);
                }
            }
            a(activity2, str2);
        }
    }

    public static void a(Activity activity, String str) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (StringUtils.isEmpty(str)) {
            return;
        }
        e.a(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"));
        e.c(activity2);
        try {
            e.a(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"), Color.parseColor(str));
        } catch (Exception unused) {
        }
    }

    public static void b(Activity activity, String str) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.core.utils.c.a.a(activity2);
        if ("white".equals(str)) {
            e.b(activity2);
        } else if ("black".equals(str)) {
            e.a(activity2);
        }
    }
}
