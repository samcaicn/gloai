package com.bytedance.android.live.core.setting;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* compiled from: OldSettingGsonHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class i {

    /* compiled from: OldSettingGsonHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final GsonBuilder f3569a;

        /* renamed from: b, reason: collision with root package name */
        private static final Gson f3570b;

        static {
            GsonBuilder registerTypeAdapter = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES).registerTypeAdapter(Boolean.class, new com.bytedance.android.live.core.setting.v2.helper.c()).registerTypeAdapter(Boolean.TYPE, new com.bytedance.android.live.core.setting.v2.helper.c());
            f3569a = registerTypeAdapter;
            f3570b = registerTypeAdapter.create();
        }
    }

    public static Gson a() {
        return a.f3570b;
    }
}
