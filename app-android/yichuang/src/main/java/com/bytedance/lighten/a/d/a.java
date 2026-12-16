package com.bytedance.lighten.a.d;

import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: TagCompat.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static void a(View view, Object obj) {
        a(view, "DraweeHolder", obj);
    }

    public static Object a(View view) {
        return a(view, "DraweeHolder");
    }

    public static boolean a(View view, String str, Object obj) {
        return a(view, str, obj, true);
    }

    public static boolean a(View view, String str, Object obj, boolean z) {
        if (view == null) {
            return false;
        }
        Object tag = view.getTag();
        if (ZeusTransformUtils.instanceOf(tag, C0079a.class)) {
            ((C0079a) ZeusTransformUtils.preCheckCast(tag, C0079a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(str, obj);
            return true;
        }
        if (tag != null && !z) {
            return false;
        }
        view.setTag(new C0079a(str, obj));
        return true;
    }

    public static Object a(View view, String str) {
        return b(view, str, null);
    }

    public static Object b(View view, String str, Object obj) {
        Object obj2;
        if (view != null) {
            Object tag = view.getTag();
            if (ZeusTransformUtils.instanceOf(tag, C0079a.class) && (obj2 = ((C0079a) ZeusTransformUtils.preCheckCast(tag, C0079a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(str)) != null) {
                return obj2;
            }
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TagCompat.java */
    /* renamed from: com.bytedance.lighten.a.d.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0079a extends HashMap<String, Object> {
        private C0079a(String str, Object obj) {
            put(str, obj);
        }
    }
}
