package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: DailyRankLynxFilterResultConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/config/DailyRankLynxFilterResultConfig;", "", "()V", "DEFAULT_FILTER_CONFIG", "Lcom/google/gson/JsonObject;", "DEFAULT_FILTER_CONFIG$annotations", "getDEFAULT_FILTER_CONFIG", "()Lcom/google/gson/JsonObject;", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DailyRankLynxFilterResultConfig {
    public static final DailyRankLynxFilterResultConfig a = new DailyRankLynxFilterResultConfig();
    private static final JsonObject b;

    static {
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("rank", (Number) ZeusTransformUtils.preCheckCast(0, Number.class, "com.byted.broadcast.lite"));
        jsonObject2.addProperty("gap_description", (Number) ZeusTransformUtils.preCheckCast(0, Number.class, "com.byted.broadcast.lite"));
        jsonObject2.addProperty("fixed_footer_description", (Number) ZeusTransformUtils.preCheckCast(0, Number.class, "com.byted.broadcast.lite"));
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.addProperty("id", (Number) ZeusTransformUtils.preCheckCast(0, Number.class, "com.byted.broadcast.lite"));
        jsonObject3.addProperty("sec_uid", (Number) ZeusTransformUtils.preCheckCast(0, Number.class, "com.byted.broadcast.lite"));
        jsonObject3.addProperty("nickname", (Number) ZeusTransformUtils.preCheckCast(0, Number.class, "com.byted.broadcast.lite"));
        JsonObject jsonObject4 = new JsonObject();
        JsonObject jsonObject5 = new JsonObject();
        jsonObject5.addProperty("_length", (Number) ZeusTransformUtils.preCheckCast(1, Number.class, "com.byted.broadcast.lite"));
        jsonObject4.add("url_list", (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject5, JsonElement.class, "com.byted.broadcast.lite"));
        jsonObject3.add("avatar_thumb", (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject4, JsonElement.class, "com.byted.broadcast.lite"));
        JsonObject jsonObject6 = new JsonObject();
        jsonObject6.addProperty("follow_status", (Number) ZeusTransformUtils.preCheckCast(0, Number.class, "com.byted.broadcast.lite"));
        jsonObject3.add("follow_info", (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject6, JsonElement.class, "com.byted.broadcast.lite"));
        JsonObject jsonObject7 = new JsonObject();
        JsonObject jsonObject8 = new JsonObject();
        jsonObject8.addProperty("_length", (Number) ZeusTransformUtils.preCheckCast(-1, Number.class, "com.byted.broadcast.lite"));
        jsonObject7.add("room_ids", (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject8, JsonElement.class, "com.byted.broadcast.lite"));
        jsonObject3.add("own_room", (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject7, JsonElement.class, "com.byted.broadcast.lite"));
        jsonObject2.add("user", (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject3, JsonElement.class, "com.byted.broadcast.lite"));
        jsonObject.addProperty("delta_time", (Number) ZeusTransformUtils.preCheckCast(0, Number.class, "com.byted.broadcast.lite"));
        jsonObject.addProperty("subtitle", (Number) ZeusTransformUtils.preCheckCast(0, Number.class, "com.byted.broadcast.lite"));
        jsonObject.addProperty("region_name", (Number) ZeusTransformUtils.preCheckCast(0, Number.class, "com.byted.broadcast.lite"));
        jsonObject.addProperty("rules_url_v2", (Number) ZeusTransformUtils.preCheckCast(0, Number.class, "com.byted.broadcast.lite"));
        jsonObject.addProperty("charts_description", (Number) ZeusTransformUtils.preCheckCast(0, Number.class, "com.byted.broadcast.lite"));
        jsonObject.add("anchor_info", (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject2, JsonElement.class, "com.byted.broadcast.lite"));
        JsonObject jsonObject9 = new JsonObject();
        jsonObject9.addProperty("_length", (Number) ZeusTransformUtils.preCheckCast(-1, Number.class, "com.byted.broadcast.lite"));
        jsonObject9.add("_filter_keys", (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject2, JsonElement.class, "com.byted.broadcast.lite"));
        jsonObject.add("ranks", (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject9, JsonElement.class, "com.byted.broadcast.lite"));
        b = jsonObject;
    }

    private DailyRankLynxFilterResultConfig() {
    }

    public static final JsonObject a() {
        return b;
    }
}
