package com.bytedance.android.annie.websocket;

import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: WsClientHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\"\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001J\"\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u001d\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020 H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u000e\u0010\u0010\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/bytedance/android/annie/websocket/WsClientHelper;", "", "()V", "CRONET_CHANNEL_IMPL_CLASS", "", "KEY_LOG", "getKEY_LOG", "()Ljava/lang/String;", "setKEY_LOG", "(Ljava/lang/String;)V", "KEY_RESP_HEADER", "getKEY_RESP_HEADER", "setKEY_RESP_HEADER", "KEY_TRANSPORT_PROTOCOL", "getKEY_TRANSPORT_PROTOCOL", "setKEY_TRANSPORT_PROTOCOL", "TRANSPORT_PROTOCOL_QUIC", "TRANSPORT_PROTOCOL_TCP", "createWsClient", "Lcom/bytedance/frameworks/baselib/network/http/cronet/websocket/IWsClient;", "listener", "Lcom/bytedance/android/annie/websocket/OnStateChangeListener;", "safePutObj", "", "jsonOb", "Lorg/json/JSONObject;", "key", "value", "safePutStr", "safeToJsonObj", "json", "tryResolveWsClient", "Lcom/bytedance/frameworks/baselib/network/http/cronet/websocket/IMessageReceiveListener;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.k.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WsClientHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final WsClientHelper f1627a = new WsClientHelper();

    /* renamed from: b, reason: collision with root package name */
    private static final String f1628b = f1628b;

    /* renamed from: b, reason: collision with root package name */
    private static final String f1628b = f1628b;

    /* renamed from: c, reason: collision with root package name */
    private static final String f1629c = f1629c;

    /* renamed from: c, reason: collision with root package name */
    private static final String f1629c = f1629c;
    private static final String d = d;
    private static final String d = d;
    private static String e = "__MP_RESP_HEADER";
    private static String f = "__MP_TRANSPORT_PROTOCOL";
    private static String g = "__MP_LOG";

    private WsClientHelper() {
    }

    public static final /* synthetic */ String a(WsClientHelper wsClientHelper) {
        return d;
    }

    public static final /* synthetic */ String b(WsClientHelper wsClientHelper) {
        return f1629c;
    }

    public final String a() {
        return e;
    }

    public final String b() {
        return f;
    }

    public final String c() {
        return g;
    }

    public final IWsClient a(OnStateChangeListener onStateChangeListener) {
        OnStateChangeListener onStateChangeListener2 = (OnStateChangeListener) ZeusTransformUtils.wrapperContextForParams(onStateChangeListener, OnStateChangeListener.class, "com.byted.broadcast.lite");
        try {
            return a((IMessageReceiveListener) ZeusTransformUtils.preCheckCast(new a(onStateChangeListener2), IMessageReceiveListener.class, "com.byted.broadcast.lite"));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* compiled from: WsClientHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"com/bytedance/android/annie/websocket/WsClientHelper$createWsClient$1", "Lcom/bytedance/frameworks/baselib/network/http/cronet/websocket/IMessageReceiveListener;", "STATE_CLOSED", "", "STATE_CONNECTED", "STATE_FAILED", "mJSON", "", "mURL", "onConnection", "", "state", "url", "json", "Lorg/json/JSONObject;", "onFeedBackLog", "log", "onMessage", "data", "", "type", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.k.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements IMessageReceiveListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ OnStateChangeListener f1630a;

        /* renamed from: b, reason: collision with root package name */
        private final int f1631b = 4;

        /* renamed from: c, reason: collision with root package name */
        private final int f1632c = 3;
        private final int d = 2;
        private String e;
        private String f;

        a(OnStateChangeListener onStateChangeListener) {
            this.f1630a = (OnStateChangeListener) ZeusTransformUtils.wrapperContextForParams(onStateChangeListener, OnStateChangeListener.class, "com.byted.broadcast.lite");
        }

        public void onConnection(int state, String url, JSONObject json) {
            String str;
            if (this.f1630a == null) {
                return;
            }
            if (json == null || (str = json.toString()) == null) {
                str = "{}";
            }
            l.b(str, "json?.toString() ?: \"{}\"");
            if (state == this.f1631b || state == this.f1632c || state == this.d) {
                this.e = url;
                this.f = str;
            } else {
                this.f1630a.a(state, url, str);
            }
        }

        public void onMessage(byte[] data, int type) {
            OnStateChangeListener onStateChangeListener = this.f1630a;
            if (onStateChangeListener == null) {
                return;
            }
            onStateChangeListener.a(data, type);
        }

        public void onFeedBackLog(String log) {
            JSONObject a2;
            int optInt;
            if (this.f1630a == null || (optInt = (a2 = WsClientHelper.f1627a.a(log)).optInt("ws_state", -1)) == -1) {
                return;
            }
            if (optInt != 0) {
                if (optInt == 1) {
                    this.f1630a.a(this.f1632c, this.e, a2.optString("ws_error"));
                }
            } else {
                String a3 = a2.optBoolean("using_quic") ? WsClientHelper.a(WsClientHelper.f1627a) : WsClientHelper.b(WsClientHelper.f1627a);
                JSONObject a4 = WsClientHelper.f1627a.a(this.f);
                WsClientHelper.f1627a.a(a4, WsClientHelper.f1627a.a(), a2.optString("response_header"));
                WsClientHelper.f1627a.a(a4, WsClientHelper.f1627a.b(), a3);
                WsClientHelper.f1627a.a(a4, WsClientHelper.f1627a.c(), a2);
                this.f1630a.a(this.f1631b, this.e, a4.toString());
            }
        }
    }

    private final IWsClient a(IMessageReceiveListener iMessageReceiveListener) {
        Class cls;
        IMessageReceiveListener iMessageReceiveListener2 = (IMessageReceiveListener) ZeusTransformUtils.wrapperContextForParams(iMessageReceiveListener, IMessageReceiveListener.class, "com.byted.broadcast.lite");
        try {
            cls = ZeusTransformUtils.forName(f1628b, "com.byted.broadcast.lite");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        Object newInstance = cls.getDeclaredConstructor(IMessageReceiveListener.class).newInstance(iMessageReceiveListener2);
        if (ZeusTransformUtils.instanceOf(newInstance, IWsClient.class)) {
            return (IWsClient) ZeusTransformUtils.preCheckCast(newInstance, IWsClient.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public final void a(JSONObject jSONObject, String str, String str2) {
        l.d(jSONObject, "jsonOb");
        try {
            jSONObject.put(str, str2);
        } catch (Exception unused) {
        }
    }

    public final void a(JSONObject jSONObject, String str, Object obj) {
        l.d(jSONObject, "jsonOb");
        try {
            jSONObject.put(str, obj);
        } catch (JSONException unused) {
        }
    }

    public final JSONObject a(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }
}
