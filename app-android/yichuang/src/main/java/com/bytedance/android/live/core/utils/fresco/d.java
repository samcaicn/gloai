package com.bytedance.android.live.core.utils.fresco;

import android.view.View;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: TagCompat.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d {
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
        if (ZeusTransformUtils.instanceOf(tag, a.class)) {
            ((a) ZeusTransformUtils.preCheckCast(tag, a.class, "com.byted.broadcast.lite")).put(str, obj);
            return true;
        }
        if (tag != null && !z) {
            return false;
        }
        view.setTag(new a(str, obj));
        return true;
    }

    public static Object a(View view, String str) {
        return b(view, str, null);
    }

    public static Object b(View view, String str, Object obj) {
        Object obj2;
        if (view != null) {
            Object tag = view.getTag();
            if (ZeusTransformUtils.instanceOf(tag, a.class) && (obj2 = ((a) ZeusTransformUtils.preCheckCast(tag, a.class, "com.byted.broadcast.lite")).get(str)) != null) {
                return obj2;
            }
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TagCompat.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a extends HashMap<String, Object> {
        private a(String str, Object obj) {
            put(str, obj);
        }
    }
}
