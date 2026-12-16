package com.bytedance.android.livesdk.message.a;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.a.d;
import com.bytedance.android.live.network.NetworkSettingKeys;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostConfig;
import com.bytedance.android.livesdk.chatroom.api.MessageApi;
import com.bytedance.android.livesdk.message.a.a;
import com.bytedance.android.livesdk.message.model.ex;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.u.j;
import com.bytedance.android.livesdk.utils.an;
import com.bytedance.android.livesdk.utils.at;
import com.bytedance.android.livesdk.utils.au;
import com.bytedance.android.livesdk.utils.bb;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdk.utils.p;
import com.bytedance.android.livesdkapi.message.BaseMessage;
import com.bytedance.android.livesdkapi.message.ExternalMessageInject;
import com.bytedance.android.livesdkapi.message.MessageJsonPassThroughModel;
import com.bytedance.android.livesdkapi.message.ProtoMessageFetchResult;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.android.livesdkapi.ws.LiveWsBridge;
import com.bytedance.android.livesdkapi.ws.LiveWsConnectState;
import com.bytedance.android.livesdkapi.ws.LiveWsManager;
import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.bytedance.android.livesdkapi.ws.OnLiveWsMessageReceiveListener;
import com.bytedance.android.livesdkapi.ws.OnLiveWsMessageSendListener;
import com.bytedance.android.tools.pbadapter.a.d;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.common.util.NetworkUtils;
import com.ss.ugc.live.b.a.a.e;
import com.ss.ugc.live.b.a.c.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: LiveMessageClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements com.ss.ugc.live.b.a.c.b {
    private b.a a;
    private boolean b;
    private long c;
    private String d;
    private Context e;
    private long g;
    private String h;
    private String i;
    private String o;
    private String s;
    private String x;
    private long j = 0;
    private long k = 0;
    private long l = 0;
    private boolean m = true;
    private boolean n = true;
    private g p = new g();
    private boolean q = false;
    private boolean r = false;
    private boolean t = au.a();
    private at u = new at();
    private d<LiveWsBridge> v = d.a();
    private p w = new p();
    private MessageApi f = (MessageApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(MessageApi.class), MessageApi.class, "com.byted.broadcast.lite");

    private boolean j() {
        return false;
    }

    public void a() {
    }

    public void b() {
    }

    public void b(com.ss.ugc.live.b.a.a.d dVar) {
    }

    public void c() {
    }

    public a(boolean z, String str) {
        this.b = z;
        this.h = z ? "anchor" : "audience";
        this.d = str;
    }

    public void a(long j, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.c = j;
        this.e = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        String str = this.d;
        if (str != null) {
            an.a(j, str, this.h);
        }
    }

    public void a(String str) {
        this.s = str;
    }

    public void a(boolean z) {
        this.r = z;
    }

    public void a(b.a aVar) {
        this.a = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
    }

    public void a(Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (this.t && !j()) {
            an.a(false);
            a(map2, true);
        } else {
            an.a(true);
            a(map2, false);
        }
    }

    public void b(Map<String, String> map) {
        a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), false);
    }

    private void a(Map<String, String> map, boolean z) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        if (!this.q && this.r) {
            map2.put("get_history", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            this.q = true;
        }
        map2.put("resp_content_type", "protobuf");
        if (!TextUtils.isEmpty(this.s)) {
            map2.put("room_tag", this.s);
        }
        c(map2);
        if (this.f == null) {
            this.f = (MessageApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(MessageApi.class), MessageApi.class, "com.byted.broadcast.lite");
        }
        b(this.o);
        d("before message api http call");
        a(map2, this.o, z);
    }

    private void c(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        map2.put("live_id", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        map2.remove("fetch_time");
        map2.remove("ack_ids");
        map2.put("identity", this.h);
        map2.put("last_rtt", String.valueOf(this.j));
        map2.put("recv_cnt", String.valueOf(this.k));
        map2.put("parse_cnt", String.valueOf(this.l));
        if (TextUtils.isEmpty(this.i)) {
            return;
        }
        map2.put("internal_ext", this.i);
    }

    public void a(com.ss.ugc.live.b.a.a.d dVar) {
        try {
            e a = a(com.bytedance.android.tools.pbadapter.a.d.a(au.a(dVar)), false, true);
            a.k = dVar.a();
            a.l = dVar.d();
            an.a(a);
            b.a aVar = this.a;
            if (aVar != null) {
                aVar.c(a);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(final String str, final String str2, final byte[] bArr, final long j, final long j2) {
        this.v.a(new com.bytedance.android.live.core.utils.a.a() { // from class: com.bytedance.android.livesdk.message.a.-$$Lambda$a$TmEcAHEKwbL1nBaCyEFuesfnh58
            public final void accept(Object obj) {
                a.a(j, j2, bArr, str2, str, (LiveWsBridge) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(long j, long j2, byte[] bArr, String str, String str2, LiveWsBridge liveWsBridge) {
        LiveWsBridge liveWsBridge2 = (LiveWsBridge) ZeusTransformUtils.wrapperContextForParams(liveWsBridge, LiveWsBridge.class, "com.byted.broadcast.lite");
        if (liveWsBridge2.isConnected()) {
            liveWsBridge2.sendMessage(LiveWsMessage.Builder.create(10001).setLogId(j).setSeqId(j2).setService(1).setMethod(1).setPayload(bArr).setPayloadType(str).setPayloadEncoding(str2).build(), (OnLiveWsMessageSendListener) null);
        }
    }

    private void a(Map<String, String> map, String str, boolean z) {
        Call<d.b> fetchMessagePbByteArraySource;
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (h()) {
            fetchMessagePbByteArraySource = this.f.fetchMessagePbByteArraySource(bb.a().c() + "/webcast/room/" + this.c + "/_fetch_message_polling/", map2, str);
        } else {
            fetchMessagePbByteArraySource = this.f.fetchMessagePbByteArraySource(this.c, z ? 1 : 0, map2, str, 1);
        }
        long j = this.g;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            this.g = currentTimeMillis;
            an.a(j > 0 ? currentTimeMillis - j : 0L);
            SsResponse execute = fetchMessagePbByteArraySource.execute();
            String a = an.a(execute.headers());
            if (execute.isSuccessful()) {
                try {
                    d("on message api http call success");
                    if (this.a != null) {
                        e a2 = a((d.b) ZeusTransformUtils.preCheckCast(execute.body(), d.b.class, "com.byted.broadcast.lite"), z, false);
                        if (z && this.t) {
                            an.a(a2, a, true);
                            b.a aVar = this.a;
                            if (aVar != null) {
                                aVar.a(a2);
                            }
                        } else {
                            an.a(a2, a, false);
                            b.a aVar2 = this.a;
                            if (aVar2 != null) {
                                aVar2.b(a2);
                            }
                        }
                    }
                    return;
                } catch (Exception e) {
                    Log.e("LiveMessageClient", "Failed to parse message queue", e);
                    f();
                    b.a aVar3 = this.a;
                    if (aVar3 != null) {
                        aVar3.a(e);
                    }
                    an.a("Parse error, message:" + e.getMessage());
                    com.bytedance.android.livesdk.message.g.a("Parse error, message:" + e.getMessage(), Log.getStackTraceString(e));
                    return;
                }
            }
            f();
            b.a aVar4 = this.a;
            if (aVar4 != null) {
                aVar4.a(new Exception(String.valueOf(execute.code())));
            }
            an.a("Api error, error_code:" + execute.code() + ", logId: " + a);
            StringBuilder sb = new StringBuilder();
            sb.append("Api error, error_code:");
            sb.append(execute.code());
            com.bytedance.android.livesdk.message.g.a(sb.toString(), (String) null);
        } catch (Exception e2) {
            f();
            Logger.e(e2.toString());
            b.a aVar5 = this.a;
            if (aVar5 != null) {
                aVar5.a(e2);
            }
            StringWriter stringWriter = new StringWriter();
            e2.printStackTrace(new PrintWriter(stringWriter));
            an.a("network exception: " + e2.getMessage());
            com.bytedance.android.livesdk.message.g.a(e2.getMessage(), stringWriter.toString());
        }
    }

    public void b(String str) {
        this.o = str;
    }

    private void f() {
        this.j = -1L;
        this.k = 0L;
        this.l = 0L;
    }

    private e a(d.b bVar, boolean z, boolean z2) throws Exception {
        d.b bVar2 = (d.b) ZeusTransformUtils.wrapperContextForParams(bVar, d.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.tools.pbadapter.a.b protoDecoder = ((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).getProtoDecoder(ProtoMessageFetchResult.class);
        if (protoDecoder == null) {
            throw new AssertionError("No ProtoDecoder found for ProtoMessageFetchResult??!");
        }
        ProtoMessageFetchResult protoMessageFetchResult = (ProtoMessageFetchResult) ZeusTransformUtils.preCheckCast(protoDecoder.decode(this.p.a(bVar2)), ProtoMessageFetchResult.class, "com.byted.broadcast.lite");
        if (z) {
            this.x = protoMessageFetchResult.pushServer;
            com.bytedance.android.live.core.b.a.c("LiveWs", "determinedFetchType: fetchType is " + protoMessageFetchResult.fetchType + ", push server is " + this.x);
        }
        e eVar = new e();
        eVar.a = protoMessageFetchResult.cursor;
        eVar.b = protoMessageFetchResult.fetchInterval;
        eVar.c = protoMessageFetchResult.now;
        eVar.d = new LinkedList();
        eVar.f = protoMessageFetchResult.fetchType;
        eVar.g = protoMessageFetchResult.routeParams;
        eVar.h = protoMessageFetchResult.heartbeatDuration;
        eVar.i = protoMessageFetchResult.needAck;
        eVar.j = protoMessageFetchResult.internalExt;
        this.i = protoMessageFetchResult.internalExt;
        if (!z2) {
            long currentTimeMillis = System.currentTimeMillis();
            this.j = currentTimeMillis - this.g;
            long j = (protoMessageFetchResult.now + ((currentTimeMillis - this.g) / 2)) - currentTimeMillis;
            Log.e("LiveMessageClient", "http setServerTimeGap apiCallEndTime = " + currentTimeMillis);
            Log.e("LiveMessageClient", "http setServerTimeGap result.now = " + protoMessageFetchResult.now);
            Log.e("LiveMessageClient", "http setServerTimeGap apiCallStartTime = " + this.g);
            Log.e("LiveMessageClient", "http setServerTimeGap lastRTT = " + this.j);
            Log.e("LiveMessageClient", "http setServerTimeGap = " + j);
            if (protoMessageFetchResult.now != 0) {
                br.c(j);
            }
        }
        if (Lists.isEmpty(protoMessageFetchResult.messages)) {
            return eVar;
        }
        Iterator it = protoMessageFetchResult.messages.iterator();
        while (it.hasNext()) {
            ProtoMessageFetchResult.BaseProtoMessage baseProtoMessage = (ProtoMessageFetchResult.BaseProtoMessage) ZeusTransformUtils.preCheckCast(it.next(), ProtoMessageFetchResult.BaseProtoMessage.class, "com.byted.broadcast.lite");
            if (!TextUtils.isEmpty(baseProtoMessage.method) && baseProtoMessage.payload != null && baseProtoMessage.payload.length >= 1) {
                BaseMessage baseMessage = null;
                try {
                    if (baseProtoMessage.method.startsWith("WebcastOpen")) {
                        Class<? extends i> a = com.bytedance.android.livesdk.chatroom.bl.a.a(baseProtoMessage.method);
                        Logger.d("LiveMessageClient", "method: " + baseProtoMessage.method);
                        if (a == null) {
                            a = ExternalMessageInject.getInstance().getMessageClass(baseProtoMessage.method);
                        }
                        if (a != null) {
                            com.bytedance.android.tools.pbadapter.a.b protoDecoder2 = ((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).getProtoDecoder(a);
                            if (protoDecoder2 == null) {
                                protoDecoder2 = ExternalMessageInject.getInstance().getDecoder(a);
                            }
                            if (protoDecoder2 != null) {
                                baseMessage = (BaseMessage) ZeusTransformUtils.preCheckCast(protoDecoder2.decode(this.p.a(com.bytedance.android.tools.pbadapter.a.d.a(baseProtoMessage.payload))), BaseMessage.class, "com.byted.broadcast.lite");
                            } else {
                                com.bytedance.android.livesdk.message.g.a(new Throwable("Failed to decode, message decoder is null!"), baseProtoMessage.method);
                            }
                            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(NetworkSettingKeys.USE_PB_OBJECT_JSON_PASS_THROUGH.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
                            if (intValue > 0) {
                                i a2 = a(baseMessage, baseProtoMessage.method);
                                if (intValue == 2) {
                                    baseMessage = a2;
                                }
                            }
                            if (baseMessage != null) {
                                baseMessage.setGeneralMessageType(baseProtoMessage.msgType);
                                baseMessage.timestamp = protoMessageFetchResult.now;
                                baseMessage.setCurrUserIsAnchor(this.b);
                                if (((IHostConfig) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostConfig.class), IHostConfig.class, "com.byted.broadcast.lite")).appConfig().isMessageJsonPrintEnable()) {
                                    Log.d("PB2JSON " + baseProtoMessage.method, GsonHelper.get().toJson(baseMessage));
                                }
                                if (this.m) {
                                    this.m = false;
                                    com.bytedance.android.livesdk.message.g.a("ON_FIRST_MSG_RECEIVED", baseProtoMessage.method, baseMessage.getMessageId());
                                }
                                if (this.n && ZeusTransformUtils.instanceOf(baseMessage, ex.class) && ((ex) ZeusTransformUtils.preCheckCast(baseMessage, ex.class, "com.byted.broadcast.lite")).a != null && TextUtils.equals(((ex) ZeusTransformUtils.preCheckCast(baseMessage, ex.class, "com.byted.broadcast.lite")).a.getId(), this.d)) {
                                    this.n = false;
                                    com.bytedance.android.livesdk.message.g.a("ON_SELF_ENTER_MSG_RECEIVED", "WebcastOpenEnterMessage", baseMessage.getMessageId());
                                }
                                baseMessage.checkValid();
                            }
                            if (baseMessage != null) {
                                eVar.d.add(baseMessage);
                            }
                        }
                    }
                } catch (Throwable th) {
                    j.b().a(6, th.getStackTrace());
                    com.bytedance.android.livesdk.message.g.a(th, baseProtoMessage.method);
                }
            }
        }
        this.k = protoMessageFetchResult.messages.size();
        this.l = eVar.d.size();
        return eVar;
    }

    public void a(long j) {
        if (d()) {
            Log.e("LiveMessageClient", "ws setServerTimeGap = " + j);
            br.c(j);
        }
    }

    public void a(Map<String, String> map, String str) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        String b = au.b();
        if (!TextUtils.isEmpty(this.x)) {
            b = this.x;
        }
        HashMap hashMap = new HashMap(g());
        if (map2 != null) {
            hashMap.putAll(map2);
        }
        hashMap.put("cursor", str);
        this.u.a();
        an.b(b);
        IHostNetwork iHostNetwork = (IHostNetwork) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostNetwork.class), IHostNetwork.class, "com.byted.broadcast.lite");
        this.w.a(i());
        com.bytedance.android.live.core.b.a.c("LiveWs", "connectToWebSocket: roomWs is " + b + ", push server is " + this.x);
        StringBuilder sb = new StringBuilder();
        sb.append("connectToWebSocket: actual ws is ");
        sb.append(a(b, hashMap));
        com.bytedance.android.live.core.b.a.c("LiveWs", sb.toString());
        d("before message ws connect");
        this.v = com.bytedance.android.live.core.utils.a.d.b(iHostNetwork.registerWsChannel(this.e, b, hashMap, this.w));
    }

    private String a(String str, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap(map2);
        try {
            Uri.Builder buildUpon = Uri.parse(str).buildUpon();
            Iterator it = hashMap.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                buildUpon.appendQueryParameter(str2, (String) ZeusTransformUtils.preCheckCast(map2.get(str2), String.class, "com.byted.broadcast.lite"));
            }
            return buildUpon.build().toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    private Map<String, String> g() {
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap(((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).getCommonParams());
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, this.c + "");
        hashMap.put("rid", this.c + "");
        hashMap.put("aid", iHostContext.appId() + "");
        hashMap.put("identity", this.h);
        hashMap.put("live_id", iHostContext.liveId() + "");
        hashMap.put("compress", "gzip");
        return hashMap;
    }

    public void c(final String str) {
        this.w.a((OnLiveWsMessageReceiveListener) null);
        this.v.a(new com.bytedance.android.live.core.utils.a.a() { // from class: com.bytedance.android.livesdk.message.a.-$$Lambda$a$qCT_6QCcwGlPrUHqePlXRnAUgiQ
            public final void accept(Object obj) {
                a.a(str, (LiveWsBridge) obj);
            }
        });
        if (TextUtils.equals(str, "ws_connect_timeout")) {
            this.u.a(this.c, -1, str);
        } else if (TextUtils.equals(str, "retry_count_over")) {
            this.u.a(this.c, -2, str);
        } else if (TextUtils.equals(str, "service_close_cmd")) {
            this.u.a(this.c, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(String str, LiveWsBridge liveWsBridge) {
        LiveWsBridge liveWsBridge2 = (LiveWsBridge) ZeusTransformUtils.wrapperContextForParams(liveWsBridge, LiveWsBridge.class, "com.byted.broadcast.lite");
        an.e(str);
        liveWsBridge2.unregisterChannel();
    }

    public boolean d() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(this.v.a(new com.bytedance.android.live.core.utils.a.b() { // from class: com.bytedance.android.livesdk.message.a.-$$Lambda$AM-U9mB5IvorOCFcMFetEQjYMa4
            public final Object apply(Object obj) {
                return Boolean.valueOf(((LiveWsBridge) obj).isConnected());
            }
        }).c(false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public String e() {
        return this.d;
    }

    private i a(BaseMessage baseMessage, String str) throws Exception {
        MessageJsonPassThroughModel messageJsonPassThroughModel = new MessageJsonPassThroughModel(str, GsonHelper.get().toJsonTree(baseMessage).getAsJsonObject());
        MessageJsonPassThroughModel messageJsonPassThroughModel2 = (MessageJsonPassThroughModel) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(new String(((HttpResponse) ZeusTransformUtils.preCheckCast(((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).post("https://board.bytedance.net/api/json/message/" + baseMessage.getBaseMessage().method, new ArrayList(), "application/json", GsonHelper.get().toJson(messageJsonPassThroughModel).getBytes()).execute(), HttpResponse.class, "com.byted.broadcast.lite")).getBody()), MessageJsonPassThroughModel.class), MessageJsonPassThroughModel.class, "com.byted.broadcast.lite");
        return (i) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(messageJsonPassThroughModel2.msg, com.bytedance.android.livesdk.chatroom.bl.a.a(messageJsonPassThroughModel2.method)), i.class, "com.byted.broadcast.lite");
    }

    private boolean h() {
        return k.a() && !TextUtils.isEmpty(bb.a().c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveMessageClient.java */
    /* renamed from: com.bytedance.android.livesdk.message.a.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass1 implements OnLiveWsMessageReceiveListener {
        private boolean b = false;

        AnonymousClass1() {
        }

        public void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject) {
            String str;
            int i;
            int i2 = AnonymousClass2.a[liveWsConnectState.ordinal()];
            if (i2 == 1) {
                an.c("CONNECTION_UNKNOWN");
                return;
            }
            if (i2 == 2) {
                an.c("CONNECTING");
                a.this.u.a();
                return;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        return;
                    }
                    an.c("CONNECTED");
                    if (a.this.a != null) {
                        this.b = true;
                        a.this.v.a(new com.bytedance.android.live.core.utils.a.a() { // from class: com.bytedance.android.livesdk.message.a.-$$Lambda$a$1$DNpdyB3tlPg0gNUyc123J2JN2Z4
                            public final void accept(Object obj) {
                                a.AnonymousClass1.a((LiveWsBridge) obj);
                            }
                        });
                        an.a();
                        a.this.u.a(a.this.c);
                        a.this.a.a();
                        return;
                    }
                    return;
                }
                an.c("CONNECT_CLOSED");
                if (a.this.a != null) {
                    if (jSONObject != null) {
                        String optString = jSONObject.optString("error", "");
                        if (!TextUtils.isEmpty(optString)) {
                            a.this.u.a(a.this.c, -4, optString);
                        }
                    }
                    an.b(this.b);
                    if (this.b) {
                        LiveWsManager.getInstance().disconnect();
                        a.this.a.b();
                    }
                    this.b = false;
                    return;
                }
                return;
            }
            an.c("CONNECT_FAILED");
            if (a.this.a != null) {
                if (jSONObject != null) {
                    i = jSONObject.optInt("error_code", -1);
                    str = jSONObject.toString();
                    String optString2 = jSONObject.optString("error", "");
                    int optInt = jSONObject.optInt("channel_type");
                    int optInt2 = jSONObject.optInt("type", 1);
                    if (optInt == 1 && optInt2 == 1 && TextUtils.isEmpty(optString2)) {
                        return;
                    }
                    Logger.d("LiveWs", "CONNECT_FAILED: " + jSONObject.toString());
                    a.this.d("on message ws connect failed");
                    com.bytedance.android.live.core.b.a.c("LiveWs", "CONNECT_FAILED: " + jSONObject.toString());
                    com.bytedance.android.live.core.b.a.c("LiveWs", "actual error is " + optString2);
                    if (!TextUtils.isEmpty(optString2)) {
                        str = optString2;
                    }
                } else {
                    str = "unknow";
                    i = 0;
                }
                an.d(str);
                a.this.u.a(a.this.c, i, str);
                LiveWsManager.getInstance().disconnect();
                a.this.a.b();
                this.b = false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(LiveWsBridge liveWsBridge) {
            LiveWsManager.getInstance().connect((LiveWsBridge) ZeusTransformUtils.wrapperContextForParams(liveWsBridge, LiveWsBridge.class, "com.byted.broadcast.lite"));
        }

        public void onReceiveMsg(LiveWsMessage liveWsMessage) {
            try {
                if (a.this.a != null) {
                    com.ss.ugc.live.b.a.a.d dVar = new com.ss.ugc.live.b.a.a.d(liveWsMessage.getPayloadType(), liveWsMessage.getPayload(), au.a(liveWsMessage), liveWsMessage.getLogId(), au.b(liveWsMessage));
                    a.this.a.a(dVar);
                    an.a(dVar);
                }
            } catch (Exception e) {
                an.f(e.getMessage());
            }
        }
    }

    private OnLiveWsMessageReceiveListener i() {
        return new AnonymousClass1();
    }

    /* compiled from: LiveMessageClient.java */
    /* renamed from: com.bytedance.android.livesdk.message.a.a$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LiveWsConnectState.values().length];
            a = iArr;
            try {
                iArr[LiveWsConnectState.CONNECTION_UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[LiveWsConnectState.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[LiveWsConnectState.CONNECT_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[LiveWsConnectState.CONNECT_CLOSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[LiveWsConnectState.CONNECTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        Context context = this.e;
        if (context == null) {
            return;
        }
        com.bytedance.android.live.core.b.a.c("LiveWs", str + " network available: " + NetworkUtils.isNetworkAvailable(context) + ", isWifi: " + NetworkUtils.isWifi(context));
    }
}
