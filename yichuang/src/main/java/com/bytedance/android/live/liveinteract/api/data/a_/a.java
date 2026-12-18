package com.bytedance.android.live.liveinteract.api.data.a_;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: VideoStateSeiData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("link_id")
    public String f4444a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("song_type")
    public int f4445b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("camera_open")
    public int f4446c;

    @SerializedName("timestamp")
    public long d;

    @SerializedName("mode")
    @Deprecated
    private int e;

    @SerializedName("sing_mode")
    private int f;

    public static a a(String str) throws JSONException {
        a aVar = new a();
        JSONObject optJSONObject = new JSONObject(str).optJSONObject("interact_video_sei");
        aVar.f4444a = optJSONObject.optString("link_id");
        aVar.d = optJSONObject.optLong("timestamp");
        aVar.f = optJSONObject.optInt("sing_mode");
        aVar.e = optJSONObject.optInt("mode");
        aVar.f4445b = optJSONObject.optInt("song_type");
        if (ZeusTransformUtils.instanceOf(optJSONObject.get("camera_open"), Boolean.class)) {
            aVar.f4446c = optJSONObject.optBoolean("camera_open") ? 1 : 0;
        } else {
            aVar.f4446c = optJSONObject.optInt("camera_open");
        }
        return aVar;
    }

    public String toString() {
        return "VideoStateSei{linkId='" + this.f4444a + "', singMode=" + this.f + ", mode=" + this.e + ", cameraOpen=" + this.f4446c + ", timestamp=" + this.d + '}';
    }
}
