package com.iflytek.sparkchain.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class Tools {
    private ArrayList<i.a> pluginList;

    public Tools() {
        this.pluginList = new ArrayList<>();
    }

    public Tools(i.a[] aVarArr) {
        ArrayList<i.a> arrayList = new ArrayList<>();
        this.pluginList = arrayList;
        arrayList.addAll(Arrays.asList(aVarArr));
    }

    public Tools append(Tools tools) {
        this.pluginList.addAll(tools.getAllPlugin());
        return this;
    }

    public Tools append(i.a aVar) {
        this.pluginList.add(aVar);
        return this;
    }

    public Tools append(i.a[] aVarArr) {
        this.pluginList.addAll(Arrays.asList(aVarArr));
        return this;
    }

    public ArrayList<i.a> getAllPlugin() {
        return this.pluginList;
    }

    public i.a getPlugin(String str) {
        if (str != null && !str.isEmpty()) {
            Iterator<i.a> it = this.pluginList.iterator();
            while (it.hasNext()) {
                i.a next = it.next();
                if (str.equals(next.a)) {
                    return next;
                }
            }
        }
        return null;
    }

    public String toString() {
        JSONArray jSONArray = new JSONArray();
        Iterator<i.a> it = this.pluginList.iterator();
        while (it.hasNext()) {
            i.a next = it.next();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("name", b.a(next.a) ? "" : next.a);
                jSONObject.put("desc", b.a(next.b) ? "" : next.b);
                jSONObject.put("prompt", "");
                jSONObject.put("isDirect", next.c);
                jSONObject.put("platform", "android");
                jSONArray.put(jSONObject);
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
        return jSONArray.toString();
    }
}
