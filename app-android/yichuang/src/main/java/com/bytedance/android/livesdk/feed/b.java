package com.bytedance.android.livesdk.feed;

import android.text.TextUtils;

/* compiled from: AppConstants.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    public static final boolean a = c.a.booleanValue();
    public static final boolean b = false;
    public static final String c = b();
    public static final String d = a();
    public static final String[] e = {"dm16.byteoversea.com", "dm.toutiao.com", "dm.bytedance.com", "dm.pstatp.com"};
    public static final String[] f = {"wo", "SAMSUNG", "google", "91dingzhi"};
    public static final String g = c();
    public static final String h = d();
    public static final String i = e();
    public static final String j = f();

    public static String a() {
        return a ? TextUtils.equals("fg", "openlive") ? " flipagram_i18n_" : TextUtils.equals("vigo", "openlive") ? " live_i18n_" : " ive_i18n_" : " live_stream_";
    }

    private static String b() {
        if (!a) {
            return "huoshan_android";
        }
        if (TextUtils.equals("fg", "openlive")) {
            return "flipagram_android";
        }
        if (TextUtils.equals("vigo", "openlive")) {
        }
        return "hypstar_android";
    }

    private static String c() {
        return TextUtils.equals("fg", "openlive") ? "1570022200" : TextUtils.equals("vigo", "openlive") ? "1541836912" : "";
    }

    private static String d() {
        return TextUtils.equals("fg", "openlive") ? "472064670264-p830d2k61ivgab1ihaq1oe5u50jf54q9.apps.googleusercontent.com" : TextUtils.equals("vigo", "openlive") ? "908812512490-tqgub82rl7tuj6g8n7qvac1e21nqsiop.apps.googleusercontent.com" : "";
    }

    private static String e() {
        return TextUtils.equals("fg", "openlive") ? "WfP3mPeebrOwgRseDaoA9A" : TextUtils.equals("vigo", "openlive") ? "ZhcvKT9ZDltWNGqO7s5weH0aY" : "";
    }

    private static String f() {
        return TextUtils.equals("fg", "openlive") ? "P0LoW03UNFPR8oHUBJJPYX7nws3LEba3MbGnzhVrVZ0" : TextUtils.equals("vigo", "openlive") ? "IfpxAJzlJ9sFeX5WNWLF1otayTvSFfXFO9JXNmkfCQ7Lh2Bmkt" : "";
    }
}
