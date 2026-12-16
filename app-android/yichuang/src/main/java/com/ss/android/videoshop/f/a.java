package com.ss.android.videoshop.f;

import android.text.TextUtils;
import android.util.Pair;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: VideoPref.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private static final LinkedHashMap<String, Pair<Long, Long>> a = new LinkedHashMap<>(10, 0.75f, true);
    private static final LinkedHashMap<String, Boolean> b = new LinkedHashMap<>(10, 0.75f, true);

    public static Long a(String str, boolean z) {
        Long l = null;
        if (str == null) {
            return null;
        }
        if (z && !b(str)) {
            return -1L;
        }
        LinkedHashMap<String, Pair<Long, Long>> linkedHashMap = a;
        synchronized (linkedHashMap) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(linkedHashMap.get(str), Pair.class, "com.byted.broadcast.lite");
            if (pair != null && pair.first != null) {
                l = Long.valueOf(((Long) ZeusTransformUtils.preCheckCast(pair.first, Long.class, "com.byted.broadcast.lite")).longValue());
            }
        }
        return l;
    }

    private static Long a(String str) {
        Long valueOf;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        LinkedHashMap<String, Pair<Long, Long>> linkedHashMap = a;
        synchronized (linkedHashMap) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(linkedHashMap.get(str), Pair.class, "com.byted.broadcast.lite");
            if (pair != null && pair.second != null) {
                j = ((Long) ZeusTransformUtils.preCheckCast(pair.second, Long.class, "com.byted.broadcast.lite")).longValue();
            }
            valueOf = Long.valueOf(j);
        }
        return valueOf;
    }

    public static void a(String str, long j, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (j <= 0) {
            return;
        }
        LinkedHashMap<String, Pair<Long, Long>> linkedHashMap = a;
        synchronized (linkedHashMap) {
            linkedHashMap.put(str, new Pair<>(Long.valueOf(j), Long.valueOf(z ? System.currentTimeMillis() : 0L)));
            linkedHashMap.get(str);
            if (linkedHashMap.size() > 10) {
                Iterator<Map.Entry<String, Pair<Long, Long>>> it = linkedHashMap.entrySet().iterator();
                it.next();
                it.remove();
            }
        }
    }

    private static boolean b(String str) {
        return !TextUtils.isEmpty(str) && System.currentTimeMillis() - a(str).longValue() <= 300000;
    }
}
