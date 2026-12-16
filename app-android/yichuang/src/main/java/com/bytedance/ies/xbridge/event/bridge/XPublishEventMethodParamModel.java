package com.bytedance.ies.xbridge.event.bridge;

import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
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

/* compiled from: XPublishEventMethodParamModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/bytedance/ies/xbridge/event/bridge/XPublishEventMethodParamModel;", "Lcom/bytedance/ies/xbridge/model/params/XBaseParamModel;", "eventName", "", "timestamp", "", "(Ljava/lang/String;J)V", "getEventName", "()Ljava/lang/String;", Api.COL_PARAM, "Lcom/bytedance/ies/xbridge/XReadableMap;", "getParams", "()Lcom/bytedance/ies/xbridge/XReadableMap;", "setParams", "(Lcom/bytedance/ies/xbridge/XReadableMap;)V", "getTimestamp", "()J", "Companion", "x-bridge-event_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.c.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class XPublishEventMethodParamModel extends XBaseParamModel {
    public static final a a = new a(null);
    private XReadableMap c;
    private final String d;
    private final long e;

    public XPublishEventMethodParamModel(String str, long j) {
        l.d(str, "eventName");
        this.d = str;
        this.e = j;
    }

    /* renamed from: b, reason: from getter */
    public final String getD() {
        return this.d;
    }

    /* renamed from: c, reason: from getter */
    public final long getE() {
        return this.e;
    }

    /* renamed from: a, reason: from getter */
    public final XReadableMap getC() {
        return this.c;
    }

    public final void a(XReadableMap xReadableMap) {
        this.c = (XReadableMap) ZeusTransformUtils.wrapperContextForParams(xReadableMap, XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: XPublishEventMethodParamModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bytedance/ies/xbridge/event/bridge/XPublishEventMethodParamModel$Companion;", "", "()V", "convert", "Lcom/bytedance/ies/xbridge/event/bridge/XPublishEventMethodParamModel;", ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE, "Lcom/bytedance/ies/xbridge/XReadableMap;", "x-bridge-event_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.ies.xbridge.c.a.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        @JvmStatic
        public final XPublishEventMethodParamModel a(XReadableMap xReadableMap) {
            double a;
            XReadableMap xReadableMap2 = (XReadableMap) ZeusTransformUtils.wrapperContextForParams(xReadableMap, XReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(xReadableMap2, ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE);
            String a2 = i.a(xReadableMap2, "eventName", (String) null, 2, (Object) null);
            if ((((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0) || !xReadableMap2.a("timestamp")) {
                return null;
            }
            XDynamic h = xReadableMap2.h("timestamp");
            int i = f.a[h.getType().ordinal()];
            if (i == 1) {
                a = h.a();
            } else {
                if (i != 2) {
                    return null;
                }
                a = h.a();
            }
            XReadableMap a3 = i.a(xReadableMap2, Api.COL_PARAM, (XReadableMap) null, 2, (Object) null);
            XPublishEventMethodParamModel xPublishEventMethodParamModel = new XPublishEventMethodParamModel(a2, (long) a);
            xPublishEventMethodParamModel.a(a3);
            return xPublishEventMethodParamModel;
        }
    }
}
