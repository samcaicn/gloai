package com.bytedance.ies.xbridge.event.bridge;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.i;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: XSubscribeEventMethodParamModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/bytedance/ies/xbridge/event/bridge/XSubscribeEventMethodParamModel;", "Lcom/bytedance/ies/xbridge/model/params/XBaseParamModel;", "eventName", "", "timestamp", "", "(Ljava/lang/String;J)V", "getEventName", "()Ljava/lang/String;", "getTimestamp", "()J", "Companion", "x-bridge-event_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.c.a.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class XSubscribeEventMethodParamModel extends XBaseParamModel {
    public static final a a = new a(null);
    private final String c;
    private final long d;

    /* compiled from: XSubscribeEventMethodParamModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bytedance/ies/xbridge/event/bridge/XSubscribeEventMethodParamModel$Companion;", "", "()V", "convert", "Lcom/bytedance/ies/xbridge/event/bridge/XSubscribeEventMethodParamModel;", Api.COL_PARAM, "Lcom/bytedance/ies/xbridge/XReadableMap;", "x-bridge-event_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xbridge.c.a.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        @JvmStatic
        public final XSubscribeEventMethodParamModel a(XReadableMap xReadableMap) {
            long a;
            XReadableMap xReadableMap2 = (XReadableMap) ZeusTransformUtils.wrapperContextForParams(xReadableMap, XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(xReadableMap2, Api.COL_PARAM);
            String a2 = i.a(xReadableMap2, "eventName", (String) null, 2, (Object) null);
            if ((((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0) || !xReadableMap2.a("timestamp")) {
                return null;
            }
            XDynamic h = xReadableMap2.h("timestamp");
            int i = j.a[h.getType().ordinal()];
            if (i == 1) {
                a = (long) h.a();
            } else {
                if (i != 2) {
                    return null;
                }
                a = h.b();
            }
            return new XSubscribeEventMethodParamModel(a2, a);
        }
    }

    public XSubscribeEventMethodParamModel(String str, long j) {
        l.d(str, "eventName");
        this.c = str;
        this.d = j;
    }

    /* renamed from: a, reason: from getter */
    public final String getC() {
        return this.c;
    }

    /* renamed from: b, reason: from getter */
    public final long getD() {
        return this.d;
    }
}
