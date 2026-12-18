package com.bytedance.bdinstall.k_;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.bdinstall.ai;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: SPCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j extends d {
    private final Context a;
    private final SharedPreferences b;
    private final ai c;

    public j(Context context, SharedPreferences sharedPreferences, ai aiVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            throw new IllegalArgumentException("context can't be null");
        }
        this.a = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = sharedPreferences2;
        this.c = aiVar;
    }

    @Override // com.bytedance.bdinstall.k_.d, com.bytedance.bdinstall.k_.i
    public void a(String str, String str2) {
        g(str, str2);
    }

    @Override // com.bytedance.bdinstall.k_.d, com.bytedance.bdinstall.k_.i
    public String a(String str) {
        return c(str);
    }

    @Override // com.bytedance.bdinstall.k_.d
    public String[] b(String str) {
        String c = c(str);
        if (TextUtils.isEmpty(c)) {
            return null;
        }
        return c.split("\n");
    }

    @Override // com.bytedance.bdinstall.k_.d
    public void a(String str, String[] strArr) {
        if (str == null || strArr == null) {
            return;
        }
        g(str, TextUtils.join("\n", strArr));
    }

    private String c(String str) {
        return d(str).getString(str, null);
    }

    private void g(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor edit = d(str).edit();
        edit.putString(str, str2);
        edit.apply();
    }

    private SharedPreferences d(String str) {
        if (Api.KEY_DEVICE_ID.equals(str) || Api.KEY_INSTALL_ID.equals(str) || "bd_did".equals(str)) {
            return this.b;
        }
        return com.bytedance.bdinstall.l_.j.a(this.a, this.c);
    }

    @Override // com.bytedance.bdinstall.k_.d
    public void a(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        Iterator<String> it = list2.iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!TextUtils.isEmpty(str)) {
                SharedPreferences d = d(str);
                SharedPreferences.Editor editor = (SharedPreferences.Editor) ZeusTransformUtils.preCheckCast(hashMap.get(d), SharedPreferences.Editor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (editor == null) {
                    editor = d(str).edit();
                    hashMap.put(d, editor);
                }
                if (d != null && d.contains(str)) {
                    editor.remove(str);
                }
            }
        }
        Iterator it2 = hashMap.entrySet().iterator();
        while (it2.hasNext()) {
            ((SharedPreferences.Editor) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getValue(), SharedPreferences.Editor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).apply();
        }
        super.a(list2);
    }
}
