package com.bytedance.android.live.core.utils.b_;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import com.bytedance.android.live.core.utils.an;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: FoldScreenUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    static Map<String, d> f3643a = new HashMap<String, d>() { // from class: com.bytedance.android.live.core.utils.b_.b.1
        {
            put("HUAWEI", new com.bytedance.android.live.core.utils.b_.a_.d());
        }
    };

    public static int a(Context context, Configuration configuration) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        d dVar = (d) ZeusTransformUtils.preCheckCast(f3643a.get(Build.MANUFACTURER.toUpperCase().trim()), d.class, "com.byted.broadcast.lite");
        if (dVar == null) {
            return -1;
        }
        return dVar.a(context2, configuration);
    }

    public static int a(Configuration configuration) {
        if (configuration == null) {
            return a();
        }
        return a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), configuration);
    }

    public static int a() {
        return a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), an.getResources().getConfiguration());
    }

    public static boolean b() {
        d dVar = (d) ZeusTransformUtils.preCheckCast(f3643a.get(Build.MANUFACTURER.toUpperCase().trim()), d.class, "com.byted.broadcast.lite");
        if (dVar == null) {
            return false;
        }
        return dVar.a();
    }
}
