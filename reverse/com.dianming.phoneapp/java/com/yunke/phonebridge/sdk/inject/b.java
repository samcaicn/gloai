package com.yunke.phonebridge.sdk.inject;
public class b {
    public static final String A = "text";
    public static final String B = "delete_count";
    public static final String C = "key_code";
    public static final String D = "key_codes";
    public static final String E = "center_x";
    public static final String F = "center_y";
    public static final String G = "start_scale";
    public static final String H = "end_scale";
    public static final String I = "enqueued_success";
    public static final String J = "success";
    public static final String K = "message";
    public static final String L = "action_type";
    public static final String M = "task_id";
    public static final String N = "package_name";
    public static final String O = "screen_width";
    public static final String P = "screen_height";
    public static final String Q = "has_permission";
    public static final int R = 1;
    public static final int S = 2;
    public static final int T = 3;
    public static final int U = 4;
    public static final int V = 5;
    public static final int W = 6;
    public static final int X = 7;
    public static final long Y = 500;
    public static final long Z = 300;
    public static final String a = "com.yunke.phonebridge.inject";
    public static final long a0 = 300;
    public static final String b = "com.yunke.enterprisep.service.inject";
    public static final String c = "click";
    public static final String d = "long_click";
    public static final String e = "swipe";
    public static final String f = "swipe_path";
    public static final String g = "input_text";
    public static final String h = "clear_input_text";
    public static final String i = "input_text_at";
    public static final String j = "delete_text";
    public static final String k = "delete_and_input_text";
    public static final String l = "press_key";
    public static final String m = "press_key_combo";
    public static final String n = "double_click";
    public static final String o = "pinch";
    public static final String p = "get_screen_size";
    public static final String q = "has_permission";
    public static final String r = "task_id";
    public static final String s = "package_name";
    public static final String t = "x";
    public static final String u = "y";
    public static final String v = "end_x";
    public static final String w = "end_y";
    public static final String x = "duration";
    public static final String y = "x_points";
    public static final String z = "y_points";

    public b()
    {
        return;
    }

    public static android.net.Uri a()
    {
        android.net.Uri v0_1 = android.net.Uri.parse("content://com.yunke.phonebridge.inject/result");
        if (com.yunke.phonebridge.sdk.inject.b.d()) {
            v0_1 = android.net.Uri.parse("content://com.yunke.enterprisep.service.inject/result");
        }
        return v0_1;
    }

    public static android.net.Uri b(String p2)
    {
        android.net.Uri$Builder v0_2 = android.net.Uri.parse("content://com.yunke.phonebridge.inject/result");
        if (com.yunke.phonebridge.sdk.inject.b.d()) {
            v0_2 = android.net.Uri.parse("content://com.yunke.enterprisep.service.inject/result");
        }
        return v0_2.buildUpon().appendPath(p2).build();
    }

    public static android.net.Uri c(String p2)
    {
        android.net.Uri$Builder v0_2 = android.net.Uri.parse("content://com.yunke.phonebridge.inject");
        if (com.yunke.phonebridge.sdk.inject.b.d()) {
            v0_2 = android.net.Uri.parse("content://com.yunke.enterprisep.service.inject");
        }
        return v0_2.buildUpon().appendPath(p2).build();
    }

    private static boolean d()
    {
        if ((!com.yunke.phonebridge.sdk.inject.a.g()) && ((!com.yunke.phonebridge.sdk.inject.a.h()) && ((!com.yunke.phonebridge.sdk.inject.a.c()) && (!com.yunke.phonebridge.sdk.inject.a.a())))) {
            return 0;
        } else {
            return 1;
        }
    }
}
