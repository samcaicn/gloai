package com.bytedance.android.live.core.utils;

import android.graphics.Color;
import java.util.HashMap;

/* compiled from: CertSdkTheme.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public static String f3653a = "SCREEN_COLOR";

    /* renamed from: b, reason: collision with root package name */
    public static String f3654b = "PROGRESS_COLOR";

    /* renamed from: c, reason: collision with root package name */
    public static String f3655c = "PROGRESS_BG_COLOR";
    public static String d = "TEXT_COLOR";
    public static String e = "RETURN_STYPE";

    public static HashMap<String, Object> a() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(f3655c, Integer.valueOf(Color.parseColor("#1EFFFFFF")));
        hashMap.put(f3654b, Integer.valueOf(Color.parseColor("#50FE2C55")));
        hashMap.put(d, Integer.valueOf(Color.parseColor("#E6FFFFFF")));
        hashMap.put(f3653a, Integer.valueOf(Color.parseColor("#161823")));
        return hashMap;
    }
}
