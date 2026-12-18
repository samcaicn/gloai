package com.bytedance.android.live.liveinteract.multianchor.utils;

import android.text.TextUtils;
import com.bytedance.android.live.core.b_.a;
import com.bytedance.android.livesdkapi.model.CropSeiData;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.e.k;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;
import kotlin.u;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SeiUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0002¨\u0006\r"}, d2 = {"getCanvasSize", "Lkotlin/Pair;", "", "sei", "", "getCropSeiDataValid", "Lcom/bytedance/android/livesdkapi/model/CropSeiData;", "getGrids", "Lorg/json/JSONArray;", "getGridsCount", "getJsonObjectBySei", "Lorg/json/JSONObject;", "seiString", "liveinteract-api_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class g {
    public static final JSONArray a(String str) {
        l.d(str, "sei");
        JSONObject e = e(str);
        if (e == null || !e.has("app_data")) {
            return null;
        }
        String string = e.getString("app_data");
        l.b(string, "jsonObject.getString(\"app_data\")");
        return new JSONArray(new JSONObject(new k("\\\\").a((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite"), "")).optString("grids"));
    }

    public static final int b(String str) {
        l.d(str, "sei");
        JSONArray a2 = a(str);
        if (a2 != null) {
            return a2.length();
        }
        return 0;
    }

    private static final JSONObject e(String str) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("info") || !jSONObject.has("source") || !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("zego", CharSequence.class, "com.byted.broadcast.lite"))) {
                return jSONObject;
            }
            Object obj = jSONObject.get("info");
            if (obj != null) {
                return (JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite");
            }
            throw new u("null cannot be cast to non-null type org.json.JSONObject");
        } catch (JSONException e) {
            a.c("SeiUtils", e.getMessage());
            return null;
        }
    }

    public static final CropSeiData c(String str) {
        CropSeiData parseCropSei;
        l.d(str, "sei");
        JSONObject e = e(str);
        if (e == null || !e.has("live_crop") || (parseCropSei = CropSeiData.parseCropSei(e.getJSONObject("live_crop"))) == null || !parseCropSei.isLegalCropSei()) {
            return null;
        }
        return parseCropSei;
    }

    public static final n<Integer, Integer> d(String str) {
        l.d(str, "sei");
        JSONObject e = e(str);
        if (e == null || !e.has("app_data")) {
            return null;
        }
        String string = e.getString("app_data");
        l.b(string, "jsonObject.getString(\"app_data\")");
        JSONObject jSONObject = new JSONObject(new JSONObject(new k("\\\\").a((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite"), "")).optString("canvas"));
        return t.a(Integer.valueOf(jSONObject.optInt("width")), Integer.valueOf(jSONObject.optInt("height")));
    }
}
