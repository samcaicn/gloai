package com.bytedance.android.annie.websocket;

import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.websocket.SocketRequest;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;

/* compiled from: TTNetWebSocketTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\fH\u0016J$\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0011j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f`\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0014R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/annie/websocket/TTNetWebSocketTask;", "Lcom/bytedance/android/annie/websocket/BaseWebSocketTask;", "context", "Landroid/content/Context;", "requestTask", "Lcom/bytedance/android/annie/websocket/SocketRequest$RequestTask;", "(Landroid/content/Context;Lcom/bytedance/android/annie/websocket/SocketRequest$RequestTask;)V", "wsClient", "Lcom/bytedance/frameworks/baselib/network/http/cronet/websocket/IWsClient;", "isWsConnected", "", "sendMessage", "", "byteData", "", NotificationCompat.CATEGORY_MESSAGE, "setupHeader", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "startConnectReal", "", "stopConnectReal", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.k.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class TTNetWebSocketTask extends BaseWebSocketTask {

    /* renamed from: c, reason: collision with root package name */
    public static final a f1626c = new a(null);
    private IWsClient d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TTNetWebSocketTask(android.content.Context r3, com.bytedance.android.annie.websocket.SocketRequest.RequestTask r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "requestTask"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.websocket.TTNetWebSocketTask.<init>(android.content.Context, com.bytedance.android.annie.k.e$c):void");
    }

    public static final /* synthetic */ void a(TTNetWebSocketTask tTNetWebSocketTask, IWsClient iWsClient) {
        tTNetWebSocketTask.d = (IWsClient) ZeusTransformUtils.wrapperContextForParams(iWsClient, IWsClient.class, "com.byted.broadcast.lite");
    }

    /* compiled from: TTNetWebSocketTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/websocket/TTNetWebSocketTask$Companion;", "", "()V", "tryNewInst", "Lcom/bytedance/android/annie/websocket/TTNetWebSocketTask;", "context", "Landroid/content/Context;", "requestTask", "Lcom/bytedance/android/annie/websocket/SocketRequest$RequestTask;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.k.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final TTNetWebSocketTask a(Context context, SocketRequest.RequestTask requestTask) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(requestTask, "requestTask");
            TTNetWebSocketTask tTNetWebSocketTask = new TTNetWebSocketTask(context2, requestTask);
            IWsClient a2 = WsClientHelper.f1627a.a((OnStateChangeListener) ZeusTransformUtils.preCheckCast(tTNetWebSocketTask, OnStateChangeListener.class, "com.byted.broadcast.lite"));
            if (a2 == null) {
                return null;
            }
            TTNetWebSocketTask.a(tTNetWebSocketTask, a2);
            return tTNetWebSocketTask;
        }
    }

    @Override // com.bytedance.android.annie.websocket.BaseWebSocketTask
    public void e() {
        IWsClient iWsClient;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(getG().url, CharSequence.class, "com.byted.broadcast.lite");
        if ((charSequence == null || n.a(charSequence)) || (iWsClient = this.d) == null) {
            return;
        }
        iWsClient.openConnection((Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.preCheckCast(i(), Map.class, "com.byted.broadcast.lite"), s.a(getG().url), false, false);
    }

    private final HashMap<String, String> i() {
        ab abVar;
        String str;
        HashMap<String, String> hashMap = new HashMap<>();
        ab abVar2 = null;
        try {
            o.a aVar = o.a;
            JsonObject jsonObject = getG().header;
            if (jsonObject != null) {
                Iterator it = jsonObject.keySet().iterator();
                while (it.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                    if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")).length() == 0)) {
                        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                        JsonElement jsonElement = jsonObject.get(str2);
                        if (jsonElement == null || (str = jsonElement.toString()) == null) {
                            str = "";
                        }
                        map.put(str2, str);
                    }
                }
                abVar = ab.a;
            } else {
                abVar = null;
            }
            o.f(abVar);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
        }
        try {
            o.a aVar3 = o.a;
            List<String> list = getG().protocols;
            if (list != null) {
                int size = list.size();
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < size; i++) {
                    sb.append((String) ZeusTransformUtils.preCheckCast(list.get(i), String.class, "com.byted.broadcast.lite"));
                    if (i != size - 1) {
                        sb.append(",");
                    }
                }
                String sb2 = sb.toString();
                l.b(sb2, "protocolBuilder.toString()");
                if (((CharSequence) ZeusTransformUtils.preCheckCast(sb2, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("Sec-WebSocket-Protocol", sb2);
                }
                abVar2 = ab.a;
            }
            o.f(abVar2);
        } catch (Throwable th2) {
            o.a aVar4 = o.a;
            o.f(p.a(th2));
        }
        return hashMap;
    }

    @Override // com.bytedance.android.annie.websocket.BaseWebSocketTask
    public void f() {
        try {
            IWsClient iWsClient = this.d;
            if (iWsClient != null) {
                iWsClient.stopConnection();
            }
        } catch (Throwable unused) {
        }
        a(true);
    }

    public boolean h() {
        IWsClient iWsClient = this.d;
        return iWsClient != null && iWsClient.isConnected() && d() == 1;
    }

    @Override // com.bytedance.android.annie.websocket.IWebSocketTask
    public String c(String str) {
        Boolean bool;
        l.d(str, NotificationCompat.CATEGORY_MESSAGE);
        if (!h()) {
            return "the socket is disconnected";
        }
        if (Build.VERSION.SDK_INT < 19) {
            return "the android version is lower than 19";
        }
        try {
            o.a aVar = o.a;
            IWsClient iWsClient = this.d;
            if (iWsClient != null) {
                Charset charset = StandardCharsets.UTF_8;
                l.b(charset, "StandardCharsets.UTF_8");
                byte[] bytes = str.getBytes(charset);
                l.c(bytes, "(this as java.lang.String).getBytes(charset)");
                bool = Boolean.valueOf(iWsClient.sendMessage(bytes, 1));
            } else {
                bool = null;
            }
            o.f(bool);
            return null;
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
            return null;
        }
    }

    @Override // com.bytedance.android.annie.websocket.IWebSocketTask
    public String b(byte[] bArr) {
        l.d(bArr, "byteData");
        if (!h()) {
            return "the socket is disconnected";
        }
        try {
            o.a aVar = o.a;
            IWsClient iWsClient = this.d;
            o.f(iWsClient != null ? Boolean.valueOf(iWsClient.sendMessage(bArr, 2)) : null);
            return null;
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
            return null;
        }
    }
}
