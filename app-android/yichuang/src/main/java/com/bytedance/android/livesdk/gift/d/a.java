package com.bytedance.android.livesdk.gift.d;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: GiftInfoLogUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static String a(HashMap<Long, Integer> hashMap) {
        Iterator<Map.Entry<Long, Integer>> it = hashMap.entrySet().iterator();
        if (!it.hasNext()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        while (true) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            Long l = (Long) ZeusTransformUtils.preCheckCast(entry.getKey(), Long.class, "com.byted.broadcast.lite");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(entry.getValue(), Integer.class, "com.byted.broadcast.lite");
            sb.append('\"');
            sb.append(l);
            sb.append('\"');
            sb.append(':');
            sb.append(num);
            if (!it.hasNext()) {
                sb.append('}');
                return sb.toString();
            }
            sb.append(',');
            sb.append(' ');
        }
    }
}
