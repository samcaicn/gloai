package com.bytedance.android.livesdk.log.a;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ListView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TTLiveALogMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static volatile a a;
    private static final j b = j.b();

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    public void a(String str, String str2, int i, Map map) {
        a(str, str2, i, a((Map<String, Object>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    public void a(String str, String str2, int i, JSONObject jSONObject) {
        JSONObject a2;
        if (jSONObject == null || (a2 = a(jSONObject.toString())) == null) {
            return;
        }
        a(a2, "service", str2);
        a(a2, "status_code", i);
        b.b(str, a2);
    }

    public void a(LiveVerticalViewPager liveVerticalViewPager, int i) {
        if (liveVerticalViewPager == null || i == -1) {
            return;
        }
        JSONObject a2 = a(a(liveVerticalViewPager, "ViewPage#onPageSelected()"));
        a(a2, "position", i);
        a(a2, "description", "room scroll change");
        b.b(b.Page.n, a2);
    }

    private JSONObject a(Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entry.getValue());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONObject;
    }

    private JSONObject a(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private void a(JSONObject jSONObject, String str, int i) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, i);
        } catch (Exception unused) {
        }
    }

    private void a(JSONObject jSONObject, String str, String str2) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, str2);
        } catch (Exception unused) {
        }
    }

    public String a(View view) {
        if (view == null || view.getId() <= 0) {
            return "";
        }
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            try {
            } catch (Exception unused) {
                return "";
            }
        }
        return "R.id." + ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getResourceEntryName(view.getId());
    }

    public String b(View view) {
        return ZeusTransformUtils.instanceOf(view, TextView.class) ? ((TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getText().toString() : "";
    }

    public String c(View view) {
        String tag = view != null ? view.getTag() : "";
        return tag == null ? "" : String.valueOf(tag);
    }

    public String d(View view) {
        return view != null ? (String) ZeusTransformUtils.preCheckCast(view.getContentDescription(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "";
    }

    public Map<String, String> a(View view, String str) {
        HashMap hashMap = new HashMap();
        try {
            hashMap.put("type", "action");
            hashMap.put("action", str);
        } catch (Throwable unused) {
        }
        if (view == null) {
            return hashMap;
        }
        hashMap.put("class_name", view.toString());
        StringBuffer stringBuffer = new StringBuffer();
        boolean z = true;
        String str2 = (String) ZeusTransformUtils.preCheckCast(view.getTag(-16777215), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (str2 != null) {
            stringBuffer.append("page_name:");
            stringBuffer.append(str2);
        }
        ViewParent parent = view.getParent();
        while (true) {
            if (parent.getParent() == null || !ZeusTransformUtils.instanceOf(parent, View.class) || !TextUtils.isEmpty(str2)) {
                break;
            }
            View view2 = (View) ZeusTransformUtils.preCheckCast(parent, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (view2.getTag(-16777215) != null) {
                String str3 = (String) ZeusTransformUtils.preCheckCast(view2.getTag(-16777215), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                stringBuffer.append("page_name:");
                stringBuffer.append(str3);
                break;
            }
            parent = parent.getParent();
        }
        JSONObject jSONObject = new JSONObject();
        String a2 = a(view);
        if (!TextUtils.isEmpty(a2)) {
            hashMap.put("id", a2);
            stringBuffer.append("|id:");
            stringBuffer.append(a2);
            z = false;
        }
        if (view.getParent() != null) {
            if (ZeusTransformUtils.instanceOf(view.getParent(), RecyclerView.class)) {
                int indexOfChild = ((RecyclerView) ZeusTransformUtils.preCheckCast(view.getParent(), RecyclerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).indexOfChild(view);
                stringBuffer.append("|RecyclerView");
                stringBuffer.append("|position:");
                stringBuffer.append(indexOfChild);
                a(jSONObject, "position", indexOfChild);
                if (ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
                    a(jSONObject, "children_info", a(0, (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                }
            } else if (ZeusTransformUtils.instanceOf(view.getParent(), ListView.class)) {
                int indexOfChild2 = ((ListView) ZeusTransformUtils.preCheckCast(view.getParent(), ListView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).indexOfChild(view);
                stringBuffer.append("|ListView");
                stringBuffer.append("|position:");
                stringBuffer.append(indexOfChild2);
                a(jSONObject, "position", indexOfChild2);
                if (ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
                    a(jSONObject, "children_info", a(0, (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                }
            }
        }
        String b2 = b(view);
        if (!TextUtils.isEmpty(b2)) {
            a(jSONObject, FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL, b2);
            stringBuffer.append("|text:");
            stringBuffer.append(b2);
            z = false;
        }
        String c = c(view);
        if (!TextUtils.isEmpty(c)) {
            a(jSONObject, "tag", c);
            stringBuffer.append("|tag:");
            stringBuffer.append(c);
            z = false;
        }
        String d = d(view);
        if (!TextUtils.isEmpty(d)) {
            a(jSONObject, "description", d);
            stringBuffer.append("|description:");
            stringBuffer.append(d);
            z = false;
        }
        if (jSONObject.length() > 0) {
            z = false;
        }
        if (z && ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            a(jSONObject, "children_info", a(0, (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }
        hashMap.put(Api.COL_PARAM, jSONObject.toString());
        hashMap.put("path", stringBuffer.toString());
        return hashMap;
    }

    private String a(int i, ViewGroup viewGroup) {
        StringBuffer stringBuffer = new StringBuffer();
        if (viewGroup == null) {
            return stringBuffer.toString();
        }
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            stringBuffer.append("|index:");
            stringBuffer.append(i);
            stringBuffer.append(i2);
            String b2 = b(childAt);
            if (!TextUtils.isEmpty(b2)) {
                stringBuffer.append("|text:");
                stringBuffer.append(b2);
            }
            if (!TextUtils.isEmpty(c(childAt))) {
                stringBuffer.append("|tag:");
                stringBuffer.append(b2);
            }
            String d = d(childAt);
            if (!TextUtils.isEmpty(d)) {
                stringBuffer.append("|description:");
                stringBuffer.append(d);
            }
            if (ZeusTransformUtils.instanceOf(childAt, ViewGroup.class)) {
                stringBuffer.append(a(i2, (ViewGroup) ZeusTransformUtils.preCheckCast(childAt, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            }
        }
        return stringBuffer.toString();
    }
}
