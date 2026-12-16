package com.bytedance.android.livesdk.feed.n;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;

/* compiled from: FeedItemDeserializer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d implements JsonDeserializer<FeedItem> {
    private Gson a = GsonHelper.get();

    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        return a(jsonElement, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), (JsonDeserializationContext) ZeusTransformUtils.wrapperContextForParams(jsonDeserializationContext, JsonDeserializationContext.class, "com.byted.broadcast.lite"));
    }

    public FeedItem a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonDeserializationContext jsonDeserializationContext2 = (JsonDeserializationContext) ZeusTransformUtils.wrapperContextForParams(jsonDeserializationContext, JsonDeserializationContext.class, "com.byted.broadcast.lite");
        try {
            FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(this.a.fromJson(jsonElement, FeedItem.class), FeedItem.class, "com.byted.broadcast.lite");
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            int i = feedItem.type;
            if (i == 1 || i == 2 || i == 3) {
                feedItem.item = (com.bytedance.android.live.base.model.d) ZeusTransformUtils.preCheckCast(jsonDeserializationContext2.deserialize(asJsonObject.get("data"), Room.class), com.bytedance.android.live.base.model.d.class, "com.byted.broadcast.lite");
            }
            return feedItem;
        } catch (Exception e) {
            e.printStackTrace();
            throw new JsonParseException("error type");
        }
    }
}
