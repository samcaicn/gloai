package com.bytedance.android.livesdk.utils;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.forward.EventForwardLoader;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.util.HttpHost;
import com.bytedance.retrofit2.client.Header;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* compiled from: LiveMessageTracer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0018\u0010\b\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0007J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J!\u0010\u000f\u001a\u00020\u00102\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00100\u0013¢\u0006\u0002\b\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J \u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0007J\u0010\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001bH\u0007J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0004H\u0007J\"\u0010\"\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0018H\u0007J\u0010\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020'H\u0007J\u0010\u0010(\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0004H\u0007J\u0010\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u0004H\u0007J\u0010\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u0018H\u0007J\u0010\u0010-\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0004H\u0007J\u0010\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u0004H\u0007J\b\u00100\u001a\u00020\u0010H\u0007J\u0010\u00101\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0004H\u0007J\u0012\u00102\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/android/livesdk/utils/LiveMessageTracer;", "", "()V", "LOGGER_TAG", "", "getMessageFetchType", "fetchType", "", "retrieveLogId", "headers", "", "Lcom/bytedance/retrofit2/client/Header;", "retrieveMessageTypeInfo", "apiResult", "Lcom/ss/ugc/live/sdk/message/data/ProtoApiResult;", "trace", "", PlayerMonitorEvent.LEVEL_INFO, "dataBuilder", "Lkotlin/Function1;", "Lorg/json/JSONObject;", "Lkotlin/ExtensionFunctionType;", "traceDetermineMessageStrategy", "directHttp", "", "traceLiveMessageClientDataInit", "roomId", "", "userId", "identity", "traceMessageApiHttpCall", EventForwardLoader.KEY_EVENT_FORWARD_BATCH_EVENT_INTERVAL, "traceMessageApiHttpCallFailed", "reason", "traceMessageApiHttpCallSuccess", "logId", "isDetermineMessageStrategy", "traceReceiveWsPayload", "payloadItem", "Lcom/ss/ugc/live/sdk/message/data/PayloadItem;", "traceReceiveWsPayloadFailed", "traceStartWsConnect", "url", "traceWsConnectClosed", "wsConnectedBefore", "traceWsConnectFailed", "traceWsConnectState", "state", "traceWsConnectSuccess", "traceWsDisconnect", "traceWsPayloadDecode", "livemessage-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.LiveMessageTracer, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveMessageTracer {
    public static final LiveMessageTracer a = new LiveMessageTracer();

    private final String a(int i) {
        return i == 1 ? "ws" : HttpHost.DEFAULT_SCHEME_NAME;
    }

    /* compiled from: LiveMessageTracer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lorg/json/JSONObject;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.utils.LiveMessageTracer$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function1<JSONObject, kotlin.ab> {
        final /* synthetic */ com.ss.ugc.live.b.a.a_.e a;
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.ss.ugc.live.b.a.a_.e eVar, String str) {
            super(1);
            this.a = eVar;
            this.b = str;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(JSONObject jSONObject) {
            kotlin.jvm.internal.l.d(jSONObject, "$receiver");
            jSONObject.put(PlayerMonitorEvent.LEVEL_INFO, "fetch message success with http");
            jSONObject.put("count", this.a.d.size());
            jSONObject.put("cursor", this.a.a);
            jSONObject.put("message_types", LiveMessageTracer.c(this.a));
            jSONObject.put("fetch_interval", this.a.b);
            jSONObject.put("log_id", this.b);
        }
    }

    /* compiled from: LiveMessageTracer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lorg/json/JSONObject;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.utils.LiveMessageTracer$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function1<JSONObject, kotlin.ab> {
        final /* synthetic */ com.ss.ugc.live.b.a.a_.e a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.ss.ugc.live.b.a.a_.e eVar) {
            super(1);
            this.a = eVar;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return kotlin.ab.a;
        }

        public final void a(JSONObject jSONObject) {
            kotlin.jvm.internal.l.d(jSONObject, "$receiver");
            jSONObject.put(PlayerMonitorEvent.LEVEL_INFO, "fetch message success with ws");
            jSONObject.put("count", this.a.d.size());
            jSONObject.put("cursor", this.a.a);
            jSONObject.put("message_types", LiveMessageTracer.c(this.a));
            jSONObject.put("log_id", this.a.l);
        }
    }

    private LiveMessageTracer() {
    }

    @JvmStatic
    public static final void a(long j, String str, String str2) {
        kotlin.jvm.internal.l.d(str, "userId");
        kotlin.jvm.internal.l.d(str2, "identity");
        a.g("live message client data init, room id: " + j + ", user id: " + str + ", identity: " + str2);
    }

    @JvmStatic
    public static final void a(boolean z) {
        a.g("try determine message strategy, direct http: " + z);
    }

    @JvmStatic
    public static final void a(long j) {
        a.g("start message http api call, interval: " + j);
    }

    @JvmStatic
    public static final void a(com.ss.ugc.live.b.a.a_.e eVar, String str, boolean z) {
        kotlin.jvm.internal.l.d(str, "logId");
        if (eVar != null) {
            LiveMessageTracer liveMessageTracer = a;
            liveMessageTracer.a((Function1<? super JSONObject, kotlin.ab>) ZeusTransformUtils.preCheckCast(new a(eVar, str), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (z) {
                liveMessageTracer.g("determine message strategy: " + liveMessageTracer.a(eVar.f));
            }
        }
    }

    @JvmStatic
    public static final void a(String str) {
        kotlin.jvm.internal.l.d(str, "reason");
        a.g("fetch message failed with http, reason: " + str);
    }

    @JvmStatic
    public static final void b(String str) {
        kotlin.jvm.internal.l.d(str, "url");
        a.g("start connect to ws, url is " + str);
    }

    @JvmStatic
    public static final void c(String str) {
        kotlin.jvm.internal.l.d(str, "state");
        a.g("ws connect state: " + str);
    }

    @JvmStatic
    public static final void d(String str) {
        kotlin.jvm.internal.l.d(str, "reason");
        a.g("ws connect failed, reason: " + str);
    }

    @JvmStatic
    public static final void b(boolean z) {
        a.g("ws connect closed, before ws connected: " + z);
    }

    @JvmStatic
    public static final void a() {
        a.g("ws connect success");
    }

    @JvmStatic
    public static final void e(String str) {
        kotlin.jvm.internal.l.d(str, "reason");
        a.g("ws disconnected, reason: " + str);
    }

    @JvmStatic
    public static final void a(com.ss.ugc.live.b.a.a_.d dVar) {
        kotlin.jvm.internal.l.d(dVar, "payloadItem");
        a.g("ws packet received, payload type is " + dVar.a() + ", logId: " + dVar.d());
    }

    @JvmStatic
    public static final void f(String str) {
        kotlin.jvm.internal.l.d(str, "reason");
        a.g("ws packet received failed, reason: " + str);
    }

    @JvmStatic
    public static final void a(com.ss.ugc.live.b.a.a_.e eVar) {
        if (eVar != null) {
            a.a((Function1<? super JSONObject, kotlin.ab>) ZeusTransformUtils.preCheckCast(new b(eVar), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private final void g(String str) {
        com.bytedance.android.livesdk.log.j.b().a("ttlive_msg", str);
        Logger.d("LiveMessageTracer", str);
    }

    private final void a(Function1<? super JSONObject, kotlin.ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            JSONObject jSONObject = new JSONObject();
            function12.invoke(jSONObject);
            com.bytedance.android.livesdk.log.j.b().a("ttlive_msg", jSONObject);
            Logger.d("LiveMessageTracer", jSONObject.toString());
        } catch (Throwable th) {
            com.bytedance.android.livesdk.log.j.b().a("ttlive_msg", "trace failed: " + th.getMessage());
            Logger.d("LiveMessageTracer", "trace failed: " + th.getMessage());
        }
    }

    @JvmStatic
    public static final String a(List<Header> list) {
        Object obj;
        String value;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (kotlin.jvm.internal.l.a("x-tt-logid", ((Header) ZeusTransformUtils.preCheckCast(obj, Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getName())) {
                    break;
                }
            }
            Header header = (Header) ZeusTransformUtils.preCheckCast(obj, Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (header != null && (value = header.getValue()) != null) {
                return value;
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JvmStatic
    public static final String c(com.ss.ugc.live.b.a.a_.e eVar) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(",", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list = eVar.d;
        kotlin.jvm.internal.l.b(list, "apiResult.messages");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(kotlin.collections.s.a(iterable, 10)), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            com.ss.ugc.live.b.a.a_.b bVar = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(it.next(), com.ss.ugc.live.b.a.a_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(bVar, "it");
            collection.add(Integer.valueOf(bVar.getIntType()));
        }
        String join = TextUtils.join(charSequence, (Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        kotlin.jvm.internal.l.b(join, "TextUtils.join(\",\", apiR…sages.map { it.intType })");
        return join;
    }
}
