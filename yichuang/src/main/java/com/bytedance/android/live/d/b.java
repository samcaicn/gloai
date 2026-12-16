package com.bytedance.android.live.d;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;

/* compiled from: FeedItemTypeAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b implements JsonDeserializer<FeedItem>, JsonSerializer<FeedItem> {
    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        return a(jsonElement, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), (JsonDeserializationContext) ZeusTransformUtils.wrapperContextForParams(jsonDeserializationContext, JsonDeserializationContext.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ JsonElement serialize(Object obj, Type type, JsonSerializationContext jsonSerializationContext) {
        return a((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite"), (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), (JsonSerializationContext) ZeusTransformUtils.wrapperContextForParams(jsonSerializationContext, JsonSerializationContext.class, "com.byted.broadcast.lite"));
    }

    public FeedItem a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        try {
            FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(GsonHelper.getDefault().fromJson(jsonElement, FeedItem.class), FeedItem.class, "com.byted.broadcast.lite");
            feedItem.init();
            return feedItem;
        } catch (Exception e) {
            e.printStackTrace();
            throw new JsonParseException("error type");
        }
    }

    public JsonElement a(FeedItem feedItem, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject asJsonObject = GsonHelper.getDefault().toJsonTree(feedItem).getAsJsonObject();
        asJsonObject.add("data", GsonHelper.getDefault().toJsonTree(feedItem.getRoom(), Room.class));
        return asJsonObject;
    }
}
