package com.bytedance.android.live;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class GsonHelper {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final GsonBuilder f2139a;

        /* renamed from: b, reason: collision with root package name */
        private static final Gson f2140b;

        /* renamed from: c, reason: collision with root package name */
        private static final Gson f2141c;
        private static final JsonParser d;

        static {
            GsonBuilder registerTypeAdapter = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES).registerTypeAdapter(Room.class, new com.bytedance.android.live.d.c()).registerTypeAdapter(FeedItem.class, new com.bytedance.android.live.d.b()).registerTypeAdapter(Boolean.class, new com.bytedance.android.live.d.a()).registerTypeAdapter(Boolean.TYPE, new com.bytedance.android.live.d.a());
            f2139a = registerTypeAdapter;
            f2140b = registerTypeAdapter.create();
            f2141c = new Gson();
            d = new JsonParser();
        }
    }

    public static Gson get() {
        return a.f2140b;
    }

    public static Gson getDefault() {
        return a.f2141c;
    }

    public static JsonParser parser() {
        return a.d;
    }

    public static GsonBuilder builder() {
        return a.f2139a;
    }
}
