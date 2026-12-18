package com.bytedance.android.live.liveinteract.api.c_;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.liveinteract.api.data.a_.a_.a;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiCanvas;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveSeiHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f implements com.bytedance.android.live.liveinteract.api.data.a_.a_.a {

    /* renamed from: a, reason: collision with root package name */
    private long f4439a;

    /* renamed from: b, reason: collision with root package name */
    private a.InterfaceC0110a f4440b;

    /* renamed from: c, reason: collision with root package name */
    private a.b f4441c;
    private a.c d;
    private a.d e;

    public f(a.InterfaceC0110a interfaceC0110a) {
        a.InterfaceC0110a interfaceC0110a2 = (a.InterfaceC0110a) ZeusTransformUtils.wrapperContextForParams(interfaceC0110a, a.InterfaceC0110a.class, "com.byted.broadcast.lite");
        this.f4439a = 0L;
        this.f4440b = interfaceC0110a2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f(com.bytedance.android.live.liveinteract.api.data.a_.a_.a.InterfaceC0110a r3, com.bytedance.android.live.liveinteract.api.data.a_.a_.a.b r4, com.bytedance.android.live.liveinteract.api.data.a_.a_.a.c r5, com.bytedance.android.live.liveinteract.api.data.a_.a_.a.d r6) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.live.liveinteract.api.data.a_.a_.a$a> r0 = com.bytedance.android.live.liveinteract.api.data.a_.a_.a.InterfaceC0110a.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.live.liveinteract.api.data.a_.a_.a$a r3 = (com.bytedance.android.live.liveinteract.api.data.a_.a_.a.InterfaceC0110a) r3
            java.lang.Class<com.bytedance.android.live.liveinteract.api.data.a_.a_.a$b> r0 = com.bytedance.android.live.liveinteract.api.data.a_.a_.a.b.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.android.live.liveinteract.api.data.a_.a_.a$b r4 = (com.bytedance.android.live.liveinteract.api.data.a_.a_.a.b) r4
            java.lang.Class<com.bytedance.android.live.liveinteract.api.data.a_.a_.a$c> r0 = com.bytedance.android.live.liveinteract.api.data.a_.a_.a.c.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.bytedance.android.live.liveinteract.api.data.a_.a_.a$c r5 = (com.bytedance.android.live.liveinteract.api.data.a_.a_.a.c) r5
            java.lang.Class<com.bytedance.android.live.liveinteract.api.data.a_.a_.a$d> r0 = com.bytedance.android.live.liveinteract.api.data.a_.a_.a.d.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            com.bytedance.android.live.liveinteract.api.data.a_.a_.a$d r6 = (com.bytedance.android.live.liveinteract.api.data.a_.a_.a.d) r6
            r2.<init>(r3)
            r2.f4441c = r4
            r2.d = r5
            r2.e = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.api.c_.f.<init>(com.bytedance.android.live.liveinteract.api.data.a_.a_.a$a, com.bytedance.android.live.liveinteract.api.data.a_.a_.a$b, com.bytedance.android.live.liveinteract.api.data.a_.a_.a$c, com.bytedance.android.live.liveinteract.api.data.a_.a_.a$d):void");
    }

    public static boolean a(JSONObject jSONObject, int i) throws JSONException {
        return jSONObject.has("app_data") && new JSONObject(jSONObject.getString("app_data").replaceAll("\\\\", "")).optInt("ver") == i;
    }

    public void a(String str) {
        a.c cVar;
        a.b bVar;
        Log.i("dzy", "updateSei: " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("info") && jSONObject.has("source") && TextUtils.equals(jSONObject.optString("source"), "zego")) {
                jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(jSONObject.get("info"), JSONObject.class, "com.byted.broadcast.lite");
            }
            if (jSONObject.has("ktv_sei") && (bVar = this.f4441c) != null) {
                bVar.a(str);
                return;
            }
            if (jSONObject.has("video_info") && (cVar = this.d) != null) {
                cVar.a(jSONObject.getJSONObject("video_info").toString());
                return;
            }
            if (jSONObject.has("interact_video_sei") && this.e != null) {
                Log.d("interact_sei_debug", str);
                this.e.a(com.bytedance.android.live.liveinteract.api.data.a_.a_.a(str));
                return;
            }
            if (jSONObject.has("app_data")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.getString("app_data").replaceAll("\\\\", ""));
                long optLong = jSONObject2.optLong("timestamp");
                if (optLong > this.f4439a && jSONObject2.has("ver")) {
                    if (this.f4440b.isVersionSupported(jSONObject2.optInt("ver"))) {
                        this.f4439a = optLong;
                        this.f4440b.onSeiUpdated(b(jSONObject2));
                        return;
                    }
                    return;
                }
                return;
            }
            if (TextUtils.equals(jSONObject.optString("source"), "TTLiveSDK_Android") || TextUtils.equals(jSONObject.optString("source"), "TTLiveSDK_IOS") || TextUtils.equals(jSONObject.optString("source"), "TTLiveSDK_Windows")) {
                if (jSONObject.has("stream_type") && jSONObject.getInt("stream_type") == 1) {
                    this.f4440b.isVersionSupported(-1);
                } else {
                    this.f4440b.isVersionSupported(0);
                }
            }
        } catch (JSONException unused) {
            c.a(com.bytedance.android.live.linkpk.c.h(), str);
        }
    }

    public void a(JSONObject jSONObject) {
        a.b bVar;
        if (jSONObject != null) {
            try {
                if (jSONObject.has("info") && jSONObject.has("source") && TextUtils.equals(jSONObject.optString("source"), "zego")) {
                    jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(jSONObject.get("info"), JSONObject.class, "com.byted.broadcast.lite");
                }
                if (jSONObject.has("app_data")) {
                    JSONObject jSONObject2 = new JSONObject(jSONObject.getString("app_data").replaceAll("\\\\", ""));
                    long optLong = jSONObject2.optLong("timestamp");
                    if (optLong != this.f4439a && jSONObject2.has("ver")) {
                        if (this.f4440b.isVersionSupported(jSONObject2.optInt("ver"))) {
                            this.f4439a = optLong;
                            this.f4440b.onSeiUpdated(b(jSONObject2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!jSONObject.has("ktv_sei") || (bVar = this.f4441c) == null) {
                    return;
                }
                bVar.a(jSONObject.toString());
            } catch (JSONException unused) {
                c.a(com.bytedance.android.live.linkpk.c.h(), jSONObject.toString());
            }
        }
    }

    public static SeiAppData b(JSONObject jSONObject) throws JSONException {
        SeiAppData seiAppData = new SeiAppData();
        seiAppData.setTimestamp(jSONObject.optLong("timestamp"));
        seiAppData.setVersion(jSONObject.optInt("ver"));
        seiAppData.setVendor(jSONObject.optString("vendor"));
        seiAppData.setChannelId(jSONObject.optString("channel_id"));
        seiAppData.setSubScene(jSONObject.optInt("sub_scene"));
        String optString = jSONObject.optString("grids");
        seiAppData.setCount(jSONObject.optLong("count", 0L));
        try {
            JSONArray jSONArray = new JSONArray(optString);
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = (JSONObject) ZeusTransformUtils.preCheckCast(jSONArray.opt(i), JSONObject.class, "com.byted.broadcast.lite");
                SeiRegion height = new SeiRegion().setType(jSONObject2.optInt("type")).setX(jSONObject2.optDouble("x")).setY(jSONObject2.optDouble("y")).setWidth(jSONObject2.optDouble("w")).setHeight(jSONObject2.optDouble("h"));
                height.setAccount(jSONObject2.optString("account"));
                if (jSONObject2.has("p")) {
                    height.setPosition(jSONObject2.optInt("p"));
                }
                if (jSONObject2.has("uid")) {
                    height.setUid(jSONObject2.optInt("uid"));
                }
                if (jSONObject2.has("uid_str")) {
                    height.setUidStr(jSONObject2.optString("uid_str"));
                }
                if (jSONObject2.has("talk")) {
                    height.setTalk(jSONObject2.optInt("talk"));
                }
                if (jSONObject2.has("mute_audio")) {
                    height.setMuteAudio(jSONObject2.optInt("mute_audio"));
                }
                height.setStatus(jSONObject2.optInt("stat"));
                arrayList.add(height);
            }
            seiAppData.setGrids(arrayList);
        } catch (Exception e) {
            e.printStackTrace();
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("canvas");
        if (optJSONObject != null) {
            SeiCanvas seiCanvas = new SeiCanvas();
            seiCanvas.setWidth(optJSONObject.optInt("width"));
            seiCanvas.setHeight(optJSONObject.optInt("height"));
            seiCanvas.setBackground(optJSONObject.optString("background"));
            seiAppData.setCanvas(seiCanvas);
        }
        return seiAppData;
    }

    public void a() {
        this.f4439a = 0L;
    }
}
