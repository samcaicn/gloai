package com.bytedance.android.live.core.utils.b_;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import com.bytedance.android.live.core.utils.b_.a_.e;
import com.bytedance.android.live.core.utils.b_.a_.f;
import com.bytedance.android.live.core.utils.b_.a_.g;
import com.bytedance.android.live.core.utils.b_.a_.h;
import com.ss.alog.middleware.ALogService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: DigHoleScreenCheckerManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    static Map<String, c> f3638a = new HashMap<String, c>() { // from class: com.bytedance.android.live.core.utils.b_.a_.1
        {
            put("OPPO", new e());
            put("VIVO", new g());
            put("HISENSE", new com.bytedance.android.live.core.utils.b_.a_.b());
            put("HUAWEI", new com.bytedance.android.live.core.utils.b_.a_.d());
            put("XIAOMI", new h());
            put("ASUS", new com.bytedance.android.live.core.utils.b_.a_.a());
            put("ONEPLUS", new f());
        }
    };

    /* renamed from: b, reason: collision with root package name */
    static Map<String, c> f3639b = new HashMap<String, c>() { // from class: com.bytedance.android.live.core.utils.b_.a_.2
        {
            put("HONOR", new com.bytedance.android.live.core.utils.b_.a_.c());
        }
    };

    /* renamed from: c, reason: collision with root package name */
    private boolean f3640c;

    public a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f3640c = false;
        this.f3640c = b(context2) || a(context2);
    }

    private boolean a(Context context) {
        boolean z;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            String trim = Build.MANUFACTURER.toUpperCase().trim();
            String trim2 = Build.BRAND.toUpperCase().trim();
            c cVar = (c) ZeusTransformUtils.preCheckCast(f3638a.get(trim), c.class, "com.byted.broadcast.lite");
            c cVar2 = (c) ZeusTransformUtils.preCheckCast(f3639b.get(trim2), c.class, "com.byted.broadcast.lite");
            boolean z2 = cVar != null && cVar.a(context2);
            if (cVar2 != null && cVar != cVar2) {
                if (cVar2.a(context2)) {
                    z = true;
                    return !z2 || z;
                }
            }
            z = false;
            if (z2) {
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(context2, Activity.class) || Build.VERSION.SDK_INT < 28) {
            return false;
        }
        View decorView = ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDecorView();
        try {
            Object invoke = decorView.getClass().getMethod("getRootWindowInsets", new Class[0]).invoke(decorView, new Object[0]);
            Object invoke2 = invoke.getClass().getDeclaredMethod("getDisplayCutout", new Class[0]).invoke(invoke, new Object[0]);
            List list = (List) ZeusTransformUtils.preCheckCast(invoke2.getClass().getMethod("getBoundingRects", new Class[0]).invoke(invoke2, new Object[0]), List.class, "com.byted.broadcast.lite");
            if (list != null) {
                return list.size() > 0;
            }
            return false;
        } catch (Exception e) {
            ALogService.dSafely("DigHoleCheck", Log.getStackTraceString(e));
            return false;
        }
    }

    public boolean a() {
        return this.f3640c;
    }
}
