package com.bytedance.android.monitorV2.util;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: JsConfigConvertUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/monitorV2/util/JsConfigConvertUtils;", "", "()V", "Companion", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.n.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class JsConfigConvertUtils {
    public static final a a = new a(null);

    /* compiled from: JsConfigConvertUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/monitorV2/util/JsConfigConvertUtils$Companion;", "", "()V", "convert", "Lorg/json/JSONObject;", "originObject", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.n.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final JSONObject a(JSONObject jSONObject) {
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject != null) {
                String c = f.c(jSONObject, "pid");
                l.b(c, "pid");
                if (((CharSequence) ZeusTransformUtils.preCheckCast(c, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                    f.a(jSONObject2, "pid", c);
                }
                String c2 = f.c(jSONObject, "bid");
                l.b(c2, "bid");
                if (((CharSequence) ZeusTransformUtils.preCheckCast(c2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                    f.a(jSONObject2, "bid", c2);
                }
                JSONObject d = f.d(jSONObject, "context");
                if (d != null) {
                    Iterator<String> keys = d.keys();
                    l.b(keys, "context.keys()");
                    while (keys.hasNext()) {
                        String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        Object obj = d.get(str);
                        if (obj != null && !ZeusTransformUtils.instanceOf(obj, String.class)) {
                            f.a(d, str, obj.toString());
                        }
                    }
                    f.a(jSONObject2, "context", d);
                }
                String c3 = f.c(jSONObject, "env");
                l.b(c3, "env");
                if (((CharSequence) ZeusTransformUtils.preCheckCast(c3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                    f.a(jSONObject2, "env", c3);
                }
                String c4 = f.c(jSONObject, "release");
                l.b(c4, "release");
                if (((CharSequence) ZeusTransformUtils.preCheckCast(c4, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                    f.a(jSONObject2, "release", c4);
                }
            }
            return jSONObject2;
        }
    }
}
