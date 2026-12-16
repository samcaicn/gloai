package com.bytedance.android.livesdk.ad.a;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: PermissionCheckerManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e implements d {
    private Map<String, d> a;
    private d b;

    public static e a() {
        return a.a;
    }

    /* compiled from: PermissionCheckerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class a {
        private static final e a = new e();
    }

    e() {
        b();
    }

    public void b() {
        HashMap hashMap = new HashMap();
        this.a = hashMap;
        hashMap.put("android.permission.CAMERA", new b());
        this.a.put("android.permission.RECORD_AUDIO", new com.bytedance.android.livesdk.ad.a.a());
        this.b = new c();
    }

    @Override // com.bytedance.android.livesdk.ad.a.d
    public boolean a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (this.a.containsKey(str)) {
            return ((d) ZeusTransformUtils.preCheckCast(this.a.get(str), d.class, "com.byted.broadcast.lite")).a(context2, str);
        }
        return this.b.a(context2, str);
    }

    public boolean a(Context context, String[] strArr) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        for (String str : strArr) {
            if (!a(context2, str)) {
                return false;
            }
        }
        return true;
    }
}
