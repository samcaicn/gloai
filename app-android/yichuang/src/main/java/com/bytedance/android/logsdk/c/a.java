package com.bytedance.android.logsdk.c;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;

/* compiled from: SpmGsonHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {

    /* compiled from: SpmGsonHelper.java */
    /* renamed from: com.bytedance.android.logsdk.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class C0022a {
        private static final GsonBuilder a;
        private static final Gson b;
        private static final Gson c;
        private static final JsonParser d;

        static {
            GsonBuilder fieldNamingPolicy = new GsonBuilder().disableHtmlEscaping().setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
            a = fieldNamingPolicy;
            b = fieldNamingPolicy.create();
            c = new Gson();
            d = new JsonParser();
        }
    }

    public static Gson a() {
        return C0022a.b;
    }
}
