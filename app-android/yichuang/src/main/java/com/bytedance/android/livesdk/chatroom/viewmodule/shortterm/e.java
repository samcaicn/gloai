package com.bytedance.android.livesdk.chatroom.viewmodule.shortterm;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.f;
import com.bytedance.android.livesdk.ao.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: CommonIconModelAnimationUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e {
    private static List<Integer> a = new ArrayList();
    private static List<Integer> b = new ArrayList();

    public static boolean a(f fVar) {
        if (fVar == null || fVar.f == null || !fVar.f.m || fVar.f.i != 1 || TextUtils.isEmpty(fVar.f.f)) {
            return false;
        }
        int i = fVar.a;
        int i2 = fVar.f.j;
        if (i2 == 1) {
            return true;
        }
        if (i2 == 2) {
            return !b.contains(Integer.valueOf(i));
        }
        if (i2 == 3) {
            return !a.contains(Integer.valueOf(i));
        }
        if (i2 != 4) {
            if (i2 != 5) {
                return false;
            }
            ShortTouchUtils.a(i, fVar.e, fVar.f.l);
            return false;
        }
        if (((Map) ZeusTransformUtils.preCheckCast(b.fe.getValue(), Map.class, "com.byted.broadcast.lite")).containsKey(String.valueOf(i))) {
            return !TextUtils.equals((String) ZeusTransformUtils.preCheckCast(r5.get(String.valueOf(i)), String.class, "com.byted.broadcast.lite"), new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(new Date()));
        }
        return true;
    }

    public static void b(f fVar) {
        if (fVar == null || fVar.f == null) {
            return;
        }
        int i = fVar.a;
        int i2 = fVar.f.j;
        if (i2 == 3) {
            a.add(Integer.valueOf(i));
        } else {
            if (i2 != 4) {
                return;
            }
            Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(b.fe.getValue(), Map.class, "com.byted.broadcast.lite");
            map.put(String.valueOf(i), new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(new Date()));
            b.fe.setValue(map);
        }
    }

    public static void c(f fVar) {
        if (fVar == null || fVar.f == null) {
            return;
        }
        int i = fVar.a;
        if (fVar.f.j == 2) {
            b.add(Integer.valueOf(i));
        }
    }
}
