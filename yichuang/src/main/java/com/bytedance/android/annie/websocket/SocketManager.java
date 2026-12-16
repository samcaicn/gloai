package com.bytedance.android.annie.websocket;

import android.content.Context;
import android.util.Base64;
import com.bytedance.android.annie.websocket.SocketRequest;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: SocketManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006J\b\u0010\t\u001a\u00020\u0006H\u0002J(\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0018\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J \u0010\u0018\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007J\u0018\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J \u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001cJ \u0010\u001d\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006¨\u0006!"}, d2 = {"Lcom/bytedance/android/annie/websocket/SocketManager;", "", "()V", "clearContainerRecordIfNecessary", "", "containerID", "", "closeSocket", "socketTaskID", "createSocketId", "createTask", "context", "Landroid/content/Context;", "requestTask", "Lcom/bytedance/android/annie/websocket/SocketRequest$RequestTask;", "callback", "Lcom/bytedance/android/annie/websocket/SocketRequest$Callback;", "createWsStatusListener", "Lcom/bytedance/android/annie/websocket/WsStatusListener;", "getSocketTask", "", "Lcom/bytedance/android/annie/websocket/IWebSocketTask;", "releaseContainerSocketTasks", "releaseSocketTask", "releaseSocketTasks", "removeSocketTask", "sendArrayBuffer", "byteData", "", "sendText", "txt", "Companion", "WsListener", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.k.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SocketManager {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1610a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final HashMap<String, HashMap<String, ? super IWebSocketTask>> f1611b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private static final g f1612c = h.a((Function0) ZeusTransformUtils.preCheckCast(b.f1613a, Function0.class, "com.byted.broadcast.lite"));

    /* compiled from: SocketManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007Rj\u0010\n\u001a^\u0012\u0004\u0012\u00020\f\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0006\b\u0000\u0012\u00020\r0\u000bj\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\b\u0000\u0012\u00020\r`\u000e0\u000bj.\u0012\u0004\u0012\u00020\f\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0006\b\u0000\u0012\u00020\r0\u000bj\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\b\u0000\u0012\u00020\r`\u000e`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/annie/websocket/SocketManager$Companion;", "", "()V", "instance", "Lcom/bytedance/android/annie/websocket/SocketManager;", "instance$annotations", "getInstance", "()Lcom/bytedance/android/annie/websocket/SocketManager;", "instance$delegate", "Lkotlin/Lazy;", "mWebSocketContainer", "Ljava/util/HashMap;", "", "Lcom/bytedance/android/annie/websocket/IWebSocketTask;", "Lkotlin/collections/HashMap;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.k.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        public final SocketManager a() {
            g gVar = SocketManager.f1612c;
            a aVar = SocketManager.f1610a;
            return (SocketManager) ZeusTransformUtils.preCheckCast(gVar.a(), SocketManager.class, "com.byted.broadcast.lite");
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    private SocketManager() {
    }

    public /* synthetic */ SocketManager(kotlin.jvm.internal.g gVar) {
        this();
    }

    /* compiled from: SocketManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/websocket/SocketManager;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.k.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<SocketManager> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f1613a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SocketManager invoke() {
            return new SocketManager(null);
        }
    }

    public final String a(Context context, String str, SocketRequest.RequestTask requestTask, SocketRequest.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        SocketRequest.a aVar2 = (SocketRequest.a) ZeusTransformUtils.wrapperContextForParams(aVar, SocketRequest.a.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(str, "containerID");
        l.d(requestTask, "requestTask");
        l.d(aVar2, "callback");
        TTNetWebSocketTask a2 = TTNetWebSocketTask.f1626c.a(context2, requestTask);
        if (a2 == null) {
            return null;
        }
        IWebSocketTask iWebSocketTask = (IWebSocketTask) ZeusTransformUtils.preCheckCast(a2, IWebSocketTask.class, "com.byted.broadcast.lite");
        String b2 = b();
        iWebSocketTask.a(a(str, b2, aVar2));
        HashMap<String, HashMap<String, ? super IWebSocketTask>> hashMap = f1611b;
        synchronized (hashMap) {
            if (hashMap.containsKey(str)) {
                HashMap hashMap2 = (HashMap) ZeusTransformUtils.preCheckCast(hashMap.get(str), HashMap.class, "com.byted.broadcast.lite");
                if (hashMap2 != null) {
                    hashMap2.put(b2, iWebSocketTask);
                }
            } else {
                HashMap<String, ? super IWebSocketTask> hashMap3 = new HashMap<>();
                hashMap3.put(b2, iWebSocketTask);
                hashMap.put(str, hashMap3);
            }
        }
        iWebSocketTask.a();
        return b2;
    }

    public final String a(String str, String str2, String str3) {
        IWebSocketTask iWebSocketTask;
        l.d(str, "containerID");
        l.d(str2, "socketTaskID");
        l.d(str3, "txt");
        List<IWebSocketTask> b2 = b(str, str2);
        return (b2 == null || (iWebSocketTask = (IWebSocketTask) ZeusTransformUtils.preCheckCast(b2.get(0), IWebSocketTask.class, "com.byted.broadcast.lite")) == null) ? "The socketTaskID doesn't exist" : iWebSocketTask.c(str3);
    }

    public final String a(String str, String str2, byte[] bArr) {
        IWebSocketTask iWebSocketTask;
        l.d(str, "containerID");
        l.d(str2, "socketTaskID");
        l.d(bArr, "byteData");
        List<IWebSocketTask> b2 = b(str, str2);
        return (b2 == null || (iWebSocketTask = (IWebSocketTask) ZeusTransformUtils.preCheckCast(b2.get(0), IWebSocketTask.class, "com.byted.broadcast.lite")) == null) ? "The socketTaskID doesn't exist" : iWebSocketTask.b(bArr);
    }

    public final String a(String str, String str2) {
        l.d(str, "containerID");
        List<IWebSocketTask> b2 = b(str, str2);
        if (b2 == null) {
            return str2 != null ? "The socketTaskID doesn't exist" : "The containerID doesn't exist";
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(b2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((IWebSocketTask) ZeusTransformUtils.preCheckCast(it.next(), IWebSocketTask.class, "com.byted.broadcast.lite")).b();
        }
        return null;
    }

    private final WsStatusListener a(String str, String str2, SocketRequest.a aVar) {
        return (WsStatusListener) ZeusTransformUtils.preCheckCast(new c(this, str, str2, (SocketRequest.a) ZeusTransformUtils.wrapperContextForParams(aVar, SocketRequest.a.class, "com.byted.broadcast.lite")), WsStatusListener.class, "com.byted.broadcast.lite");
    }

    private final String b() {
        String uuid = UUID.randomUUID().toString();
        l.b(uuid, "UUID.randomUUID().toString()");
        return uuid;
    }

    private final List<IWebSocketTask> b(String str, String str2) {
        HashMap<String, HashMap<String, ? super IWebSocketTask>> hashMap = f1611b;
        synchronized (hashMap) {
            List<IWebSocketTask> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            if (str2 != null) {
                HashMap hashMap2 = (HashMap) ZeusTransformUtils.preCheckCast(hashMap.get(str), HashMap.class, "com.byted.broadcast.lite");
                if (hashMap2 == null) {
                    return null;
                }
                Object obj = hashMap2.get(str2);
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type com.bytedance.android.annie.websocket.IWebSocketTask");
                }
                list.add((IWebSocketTask) ZeusTransformUtils.preCheckCast(obj, IWebSocketTask.class, "com.byted.broadcast.lite"));
            } else {
                HashMap hashMap3 = (HashMap) ZeusTransformUtils.preCheckCast(hashMap.get(str), HashMap.class, "com.byted.broadcast.lite");
                if (hashMap3 == null) {
                    return null;
                }
                for (Object obj2 : hashMap3.values()) {
                    if (obj2 == null) {
                        throw new u("null cannot be cast to non-null type com.bytedance.android.annie.websocket.IWebSocketTask");
                    }
                    list.add((IWebSocketTask) ZeusTransformUtils.preCheckCast(obj2, IWebSocketTask.class, "com.byted.broadcast.lite"));
                }
            }
            return list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str, String str2) {
        HashMap<String, HashMap<String, ? super IWebSocketTask>> hashMap = f1611b;
        synchronized (hashMap) {
            HashMap hashMap2 = (HashMap) ZeusTransformUtils.preCheckCast(hashMap.get(str), HashMap.class, "com.byted.broadcast.lite");
            if (hashMap2 != null) {
                hashMap2.remove(str2);
            }
            HashMap hashMap3 = (HashMap) ZeusTransformUtils.preCheckCast(hashMap.get(str), HashMap.class, "com.byted.broadcast.lite");
            if (hashMap3 != null && hashMap3.isEmpty()) {
                hashMap.remove(str);
            }
            ab abVar = ab.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SocketManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0003H\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0003H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/annie/websocket/SocketManager$WsListener;", "Lcom/bytedance/android/annie/websocket/WsStatusListener;", "containerID", "", "socketTaskID", "callback", "Lcom/bytedance/android/annie/websocket/SocketRequest$Callback;", "(Lcom/bytedance/android/annie/websocket/SocketManager;Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/android/annie/websocket/SocketRequest$Callback;)V", "getCallback", "()Lcom/bytedance/android/annie/websocket/SocketRequest$Callback;", "getContainerID", "()Ljava/lang/String;", "getSocketTaskID", "onClosed", "", "needCallBack", "", "onConnected", "onFailed", "reason", "onMessage", "bytes", "", "text", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.k.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class c implements WsStatusListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ SocketManager f1614a;

        /* renamed from: b, reason: collision with root package name */
        private final String f1615b;

        /* renamed from: c, reason: collision with root package name */
        private final String f1616c;
        private final SocketRequest.a d;

        public c(SocketManager socketManager, String str, String str2, SocketRequest.a aVar) {
            SocketRequest.a aVar2 = (SocketRequest.a) ZeusTransformUtils.wrapperContextForParams(aVar, SocketRequest.a.class, "com.byted.broadcast.lite");
            l.d(str, "containerID");
            l.d(str2, "socketTaskID");
            l.d(aVar2, "callback");
            this.f1614a = socketManager;
            this.f1615b = str;
            this.f1616c = str2;
            this.d = aVar2;
        }

        @Override // com.bytedance.android.annie.websocket.WsStatusListener
        public void a() {
            this.d.a(new SocketRequest.b.a("connected", this.f1616c).a());
        }

        @Override // com.bytedance.android.annie.websocket.WsStatusListener
        public void a(String str) {
            l.d(str, "text");
            this.d.a(new SocketRequest.b.a("onMessaged", this.f1616c).b(str).c("string").a());
        }

        @Override // com.bytedance.android.annie.websocket.WsStatusListener
        public void a(byte[] bArr) {
            l.d(bArr, "bytes");
            this.d.a(new SocketRequest.b.a("onMessaged", this.f1616c).b(Base64.encodeToString(bArr, 0)).c("base64").a());
        }

        @Override // com.bytedance.android.annie.websocket.WsStatusListener
        public void a(boolean z) {
            SocketRequest.b.a aVar = new SocketRequest.b.a("closed", this.f1616c);
            if (z) {
                this.d.a(aVar.a());
            }
            this.f1614a.c(this.f1615b, this.f1616c);
        }

        @Override // com.bytedance.android.annie.websocket.WsStatusListener
        public void b(String str) {
            l.d(str, "reason");
            this.d.a(new SocketRequest.b.a("failed", this.f1616c).a(str).a());
            this.f1614a.c(this.f1615b, this.f1616c);
        }
    }
}
