package com.bytedance.android.livesdk.ad.c;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ManufacturerManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e implements c {
    private static final Map<String, c> b;
    c a;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put("VIVO", new g());
        hashMap.put("MEIZU", new d());
        hashMap.put("HUAWEI", new b());
        hashMap.put("XIAOMI", new h());
        hashMap.put("OPPO", new f());
    }

    public static c c() {
        return a.a;
    }

    /* compiled from: ManufacturerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class a {
        private static final c a = new e();
    }

    @Override // com.bytedance.android.livesdk.ad.c.c
    public Intent a(Context context) {
        return d().a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.ad.c.c
    public boolean a() {
        return d().a();
    }

    @Override // com.bytedance.android.livesdk.ad.c.c
    public boolean b() {
        return d().b();
    }

    private c d() {
        if (this.a == null) {
            this.a = new com.bytedance.android.livesdk.ad.c.a();
            String str = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str)) {
                String upperCase = str.toUpperCase();
                Map<String, c> map = b;
                if (map.containsKey(upperCase)) {
                    this.a = (c) ZeusTransformUtils.preCheckCast(map.get(upperCase), c.class, "com.byted.broadcast.lite");
                }
            }
        }
        return this.a;
    }
}
