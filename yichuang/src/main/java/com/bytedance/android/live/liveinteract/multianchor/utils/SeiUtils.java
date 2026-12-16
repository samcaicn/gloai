package com.bytedance.android.live.liveinteract.multianchor.utils;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.e.k;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SeiUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/utils/SeiUtils;", "", "()V", "getVer", "", "seiRaw", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.j.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SeiUtils {
    public final Integer a(String str) {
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
                if (jSONObject.has("app_data")) {
                    String string = jSONObject.getString("app_data");
                    l.b(string, "`object`.getString(\"app_data\")");
                    JSONObject jSONObject2 = new JSONObject(new k("\\\\").a((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite"), ""));
                    if (jSONObject2.has("ver")) {
                        return Integer.valueOf(jSONObject2.optInt("ver"));
                    }
                    return null;
                }
                if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_Android", CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_IOS", CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_Windows", CharSequence.class, "com.byted.broadcast.lite"))) {
                    if (jSONObject.has("stream_type") && jSONObject.getInt("stream_type") == 1) {
                        return -1;
                    }
                    return 0;
                }
            } catch (JSONException unused) {
            }
        }
        return null;
    }
}
