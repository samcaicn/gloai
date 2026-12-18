package com.bytedance.android.livesdk.gift.platform.business.effect.assets;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: AssetsManagerFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d {
    private static final Map<String, f> a = new HashMap();

    public static f a(String str) {
        Map<String, f> map = a;
        if (!map.containsKey(str) || map.get(str) == null) {
            map.put(str, new c(str));
        }
        return (f) ZeusTransformUtils.preCheckCast(map.get(str), glide.class, "com.byted.broadcast.lite");
    }
}
