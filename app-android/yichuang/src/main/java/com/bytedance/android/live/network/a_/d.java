package com.bytedance.android.live.network.a_;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.RequestError;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;

/* compiled from: ListResponseTypeAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends a<com.bytedance.android.live.network.response.c> {
    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        return a(jsonElement, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), (JsonDeserializationContext) ZeusTransformUtils.wrapperContextForParams(jsonDeserializationContext, JsonDeserializationContext.class, "com.byted.broadcast.lite"));
    }

    public d(Gson gson) {
        super(gson);
    }

    public com.bytedance.android.live.network.response.c a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        int asInt = asJsonObject.get("status_code").getAsInt();
        if (asInt == 0) {
            return (com.bytedance.android.live.network.response.c) ZeusTransformUtils.preCheckCast(this.a.fromJson(jsonElement, type2), com.bytedance.android.live.network.response.c.class, "com.byted.broadcast.lite");
        }
        com.bytedance.android.live.network.response.c cVar = new com.bytedance.android.live.network.response.c();
        cVar.a = asInt;
        cVar.c = (R) ZeusTransformUtils.preCheckCast(this.a.fromJson(asJsonObject.get("extra"), Extra.class), Extra.class, "com.byted.broadcast.lite");
        cVar.d = (RequestError) ZeusTransformUtils.preCheckCast(this.a.fromJson(asJsonObject.get("data"), RequestError.class), RequestError.class, "com.byted.broadcast.lite");
        return cVar;
    }
}
