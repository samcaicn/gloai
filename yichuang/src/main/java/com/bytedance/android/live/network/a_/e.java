package com.bytedance.android.live.network.a_;

import com.bytedance.android.live.network.response.RequestError;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;

/* compiled from: ResponseTypeAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e extends a<com.bytedance.android.live.network.response.d> {
    public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        return a(jsonElement, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), (JsonDeserializationContext) ZeusTransformUtils.wrapperContextForParams(jsonDeserializationContext, JsonDeserializationContext.class, "com.byted.broadcast.lite"));
    }

    public e(Gson gson) {
        super(gson);
    }

    public com.bytedance.android.live.network.response.d a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.network.response.d dVar = (com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(this.a.fromJson(jsonElement, type2), com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite");
        if (dVar.statusCode != 0) {
            dVar.error = (RequestError) ZeusTransformUtils.preCheckCast(this.a.fromJson(jsonElement.getAsJsonObject().get("data"), RequestError.class), RequestError.class, "com.byted.broadcast.lite");
        }
        return dVar;
    }
}
