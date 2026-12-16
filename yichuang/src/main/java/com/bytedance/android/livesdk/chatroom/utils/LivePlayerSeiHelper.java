package com.bytedance.android.livesdk.chatroom.utils;

import android.text.TextUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.u;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LivePlayerSeiHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/utils/LivePlayerSeiHelper;", "", "()V", "needUpdateSei", "", "seiRaw", "", "updateLinkSei", "lastSei", "newSei", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.n.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LivePlayerSeiHelper {
    public final String a(String str, String str2) {
        return a(str2) ? str2 : str;
    }

    private final boolean a(String str) {
        if (str != null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("info") && jSONObject.has("source") && TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("zego", CharSequence.class, "com.byted.broadcast.lite"))) {
                    Object obj = jSONObject.get("info");
                    if (obj == null) {
                        throw new u("null cannot be cast to non-null type org.json.JSONObject");
                    }
                    jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite");
                }
                if (jSONObject.has("app_data") || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_Android", CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_IOS", CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_Windows", CharSequence.class, "com.byted.broadcast.lite"))) {
                    return true;
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }
}
