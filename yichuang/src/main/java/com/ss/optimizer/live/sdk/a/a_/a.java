package com.ss.optimizer.live.sdk.a.a_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveSettings.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    public String a;
    public int b;
    public boolean c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1035d;

    /* renamed from: e, reason: collision with root package name */
    private int f1036e;

    /* renamed from: f, reason: collision with root package name */
    private String f1037f;

    /* renamed from: g, reason: collision with root package name */
    private JSONObject f1038g;

    public a(JSONObject jSONObject) {
        this.f1036e = 0;
        this.f1037f = null;
        this.f1038g = null;
        this.a = null;
        this.b = 300;
        this.c = false;
        this.f1035d = false;
        if (jSONObject == null) {
            return;
        }
        try {
            this.f1036e = jSONObject.getInt("StatusCode");
            this.f1037f = jSONObject.getString("StatusMessage");
            if (this.f1036e == 0) {
                this.f1038g = jSONObject.getJSONObject("IpMap");
                this.a = jSONObject.getString("Symbol");
            }
            this.b = jSONObject.getInt("DnsTTL");
            this.c = jSONObject.getBoolean("EnableIpSettings");
            this.f1035d = jSONObject.getBoolean("EnablePing");
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public Set<String> a() {
        JSONObject jSONObject;
        HashSet hashSet = new HashSet();
        if (this.f1036e == 0 && (jSONObject = this.f1038g) != null && jSONObject.length() > 0) {
            Iterator<String> keys = this.f1038g.keys();
            while (keys.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                if (str != null && !str.equals("")) {
                    hashSet.add(str);
                }
            }
        }
        return hashSet;
    }

    public List<String> a(String str) {
        JSONObject jSONObject;
        if (this.f1036e != 0 || (jSONObject = this.f1038g) == null || jSONObject.length() <= 0) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (!this.f1038g.has(str)) {
                return null;
            }
            JSONArray jSONArray = this.f1038g.getJSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
            return arrayList;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
