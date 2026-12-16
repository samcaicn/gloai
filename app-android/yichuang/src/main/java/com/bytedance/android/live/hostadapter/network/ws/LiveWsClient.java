package com.bytedance.android.live.hostadapter.network.ws;

import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsClient;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import f.aa;
import f.ac;
import f.ag;
import f.ah;
import f.x;
import g.f;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveWsClient.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u001c\u001a\u00020\u0014H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00060\u0012R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/hostadapter/network/ws/LiveWsClient;", "Lcom/bytedance/android/livesdkapi/game_ws/ILiveWsClient;", "config", "Lcom/bytedance/android/live/hostadapter/network/ws/Config;", "(Lcom/bytedance/android/live/hostadapter/network/ws/Config;)V", "getConfig", "()Lcom/bytedance/android/live/hostadapter/network/ws/Config;", "manualClose", "", "okhttpClient", "Lokhttp3/OkHttpClient;", "retryTimes", "Ljava/util/concurrent/atomic/AtomicInteger;", NotificationCompat.CATEGORY_STATUS, "Lcom/bytedance/android/live/hostadapter/network/ws/Status;", "webSocket", "Lokhttp3/WebSocket;", "webSocketListener", "Lcom/bytedance/android/live/hostadapter/network/ws/LiveWsClient$WsListenerImpl;", "disconnect", "", "needRetry", "resultCode", "", "send", "content", "", "setStatus", "tryConnect", "Companion", "WsListenerImpl", "livehostadapter_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveWsClient implements ILiveWsClient {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int NORMAL_CLOSE = 1000;
    public static final String TAG = "LiveWsClient";
    private final Config config;
    private boolean manualClose;
    private x okhttpClient;
    private AtomicInteger retryTimes;
    private volatile Status status;
    private ag webSocket;
    private WsListenerImpl webSocketListener;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Status.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[Status.CONNECTED.ordinal()] = 1;
            iArr[Status.CONNECTING.ordinal()] = 2;
        }
    }

    @JvmStatic
    public static final LiveWsClient config(Context context, String str, ILiveWsListener iLiveWsListener) {
        return Companion.config$default(INSTANCE, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, (ILiveWsListener) ZeusTransformUtils.wrapperContextForParams(iLiveWsListener, ILiveWsListener.class, "com.byted.broadcast.lite"), null, null, null, 56, null);
    }

    @JvmStatic
    public static final LiveWsClient config(Context context, String str, ILiveWsListener iLiveWsListener, Long l) {
        return Companion.config$default(INSTANCE, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, (ILiveWsListener) ZeusTransformUtils.wrapperContextForParams(iLiveWsListener, ILiveWsListener.class, "com.byted.broadcast.lite"), l, null, null, 48, null);
    }

    @JvmStatic
    public static final LiveWsClient config(Context context, String str, ILiveWsListener iLiveWsListener, Long l, Boolean bool) {
        return Companion.config$default(INSTANCE, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, (ILiveWsListener) ZeusTransformUtils.wrapperContextForParams(iLiveWsListener, ILiveWsListener.class, "com.byted.broadcast.lite"), l, bool, null, 32, null);
    }

    @JvmStatic
    public static final LiveWsClient config(Context context, String str, ILiveWsListener iLiveWsListener, Long l, Boolean bool, Integer num) {
        return INSTANCE.config((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, (ILiveWsListener) ZeusTransformUtils.wrapperContextForParams(iLiveWsListener, ILiveWsListener.class, "com.byted.broadcast.lite"), l, bool, num);
    }

    private LiveWsClient(Config config) {
        this.config = config;
        x a2 = new x.a().d(config.getPingInterval(), TimeUnit.SECONDS).a();
        l.b(a2, "OkHttpClient.Builder()\n …NDS)\n            .build()");
        this.okhttpClient = a2;
        this.status = Status.DISCONNECTED;
        this.retryTimes = new AtomicInteger(0);
        this.webSocketListener = new WsListenerImpl();
        tryConnect();
    }

    public /* synthetic */ LiveWsClient(Config config, g gVar) {
        this(config);
    }

    public final Config getConfig() {
        return this.config;
    }

    /* compiled from: LiveWsClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JI\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/hostadapter/network/ws/LiveWsClient$Companion;", "", "()V", "NORMAL_CLOSE", "", "TAG", "", "config", "Lcom/bytedance/android/live/hostadapter/network/ws/LiveWsClient;", "context", "Landroid/content/Context;", "url", "listener", "Lcom/bytedance/android/livesdkapi/game_ws/ILiveWsListener;", "pingInterval", "", "retry", "", "retryTimes", "(Landroid/content/Context;Ljava/lang/String;Lcom/bytedance/android/livesdkapi/game_ws/ILiveWsListener;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/bytedance/android/live/hostadapter/network/ws/LiveWsClient;", "livehostadapter_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        @JvmStatic
        public final LiveWsClient config(Context context, String str, ILiveWsListener iLiveWsListener) {
            return config$default(this, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, (ILiveWsListener) ZeusTransformUtils.wrapperContextForParams(iLiveWsListener, ILiveWsListener.class, "com.byted.broadcast.lite"), null, null, null, 56, null);
        }

        @JvmStatic
        public final LiveWsClient config(Context context, String str, ILiveWsListener iLiveWsListener, Long l) {
            return config$default(this, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, (ILiveWsListener) ZeusTransformUtils.wrapperContextForParams(iLiveWsListener, ILiveWsListener.class, "com.byted.broadcast.lite"), l, null, null, 48, null);
        }

        @JvmStatic
        public final LiveWsClient config(Context context, String str, ILiveWsListener iLiveWsListener, Long l, Boolean bool) {
            return config$default(this, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, (ILiveWsListener) ZeusTransformUtils.wrapperContextForParams(iLiveWsListener, ILiveWsListener.class, "com.byted.broadcast.lite"), l, bool, null, 32, null);
        }

        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public static /* synthetic */ LiveWsClient config$default(Companion companion, Context context, String str, ILiveWsListener iLiveWsListener, Long l, Boolean bool, Integer num, int i, Object obj) {
            return companion.config((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, (ILiveWsListener) ZeusTransformUtils.wrapperContextForParams(iLiveWsListener, ILiveWsListener.class, "com.byted.broadcast.lite"), (i & 8) != 0 ? 10L : l, (i & 16) != 0 ? true : bool, (i & 32) != 0 ? 3 : num);
        }

        @JvmStatic
        public final LiveWsClient config(Context context, String url, ILiveWsListener listener, Long pingInterval, Boolean retry, Integer retryTimes) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            ILiveWsListener iLiveWsListener = (ILiveWsListener) ZeusTransformUtils.wrapperContextForParams(listener, ILiveWsListener.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(url, "url");
            l.d(iLiveWsListener, "listener");
            return new LiveWsClient(new Config(url, context2, iLiveWsListener, pingInterval != null ? pingInterval.longValue() : 10L, retry != null ? retry.booleanValue() : true, retryTimes != null ? retryTimes.intValue() : 3), null);
        }
    }

    public synchronized void send(String content) {
        l.d(content, "content");
        if (this.status == Status.CONNECTED) {
            Log.d(TAG, "send " + content);
            ag agVar = this.webSocket;
            if (agVar == null) {
                l.c("webSocket");
            }
            agVar.a(content);
        }
    }

    public void disconnect() {
        this.manualClose = true;
        this.retryTimes.set(0);
        synchronized (this) {
            int i = WhenMappings.$EnumSwitchMapping$0[this.status.ordinal()];
            if (i == 1) {
                ag agVar = this.webSocket;
                if (agVar == null) {
                    l.c("webSocket");
                }
                agVar.a(1000, "normal close");
            } else if (i == 2) {
                ag agVar2 = this.webSocket;
                if (agVar2 == null) {
                    l.c("webSocket");
                }
                agVar2.a();
            }
            setStatus(Status.DISCONNECTED);
            ab abVar = ab.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tryConnect() {
        synchronized (this) {
            if (this.status != Status.CONNECTING && this.status != Status.CONNECTED) {
                setStatus(Status.CONNECTING);
                ab abVar = ab.a;
                this.manualClose = false;
                ag a2 = this.okhttpClient.a(new aa.a().a(this.config.getUrl()).c(), (ah) ZeusTransformUtils.preCheckCast(this.webSocketListener, ah.class, "com.byted.broadcast.lite"));
                l.b(a2, "okhttpClient.newWebSocke…quest, webSocketListener)");
                this.webSocket = a2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void setStatus(Status status) {
        this.status = status;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean needRetry(int resultCode) {
        return this.config.getRetry() && resultCode != 1000 && this.retryTimes.getAndIncrement() < this.config.getRetryTimes();
    }

    /* compiled from: LiveWsClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J$\u0010\u000b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J&\u0010\f\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001c\u0010\u0011\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0016J\u001c\u0010\u0011\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001c\u0010\u0015\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/live/hostadapter/network/ws/LiveWsClient$WsListenerImpl;", "Lokhttp3/WebSocketListener;", "(Lcom/bytedance/android/live/hostadapter/network/ws/LiveWsClient;)V", "onClosed", "", "webSocket", "Lokhttp3/WebSocket;", "code", "", "reason", "", "onClosing", "onFailure", "t", "", "response", "Lokhttp3/Response;", "onMessage", NotificationCompat.CATEGORY_MESSAGE, "bytes", "Lokio/ByteString;", "onOpen", "livehostadapter_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class WsListenerImpl extends ah {
        public void onMessage(ag agVar, f fVar) {
        }

        public WsListenerImpl() {
        }

        public void onOpen(ag agVar, ac acVar) {
            Log.d(LiveWsClient.TAG, "ws open");
            LiveWsClient.this.setStatus(Status.CONNECTED);
            LiveWsClient.this.getConfig().getListener().onConnect();
        }

        public void onMessage(ag agVar, String str) {
            Log.d(LiveWsClient.TAG, "get message " + str);
            if (str != null) {
                LiveWsClient.this.getConfig().getListener().onMessage(str);
            }
        }

        public void onClosing(ag agVar, int i, String str) {
            Log.d(LiveWsClient.TAG, "ws closing");
        }

        public void onClosed(ag agVar, int i, String str) {
            Log.d(LiveWsClient.TAG, "ws closed");
            if (LiveWsClient.this.manualClose) {
                LiveWsClient.this.getConfig().getListener().onClosed(LiveWsClient.this.manualClose);
            } else if (LiveWsClient.this.needRetry(i)) {
                LiveWsClient.this.tryConnect();
            } else {
                LiveWsClient.this.getConfig().getListener().onClosed(LiveWsClient.this.manualClose);
            }
        }

        public void onFailure(ag agVar, Throwable th, ac acVar) {
            StringBuilder sb = new StringBuilder();
            sb.append("ws fail: ");
            sb.append(th != null ? th.getCause() : null);
            Log.d(LiveWsClient.TAG, sb.toString());
            LiveWsClient.this.setStatus(Status.FAILED);
            LiveWsClient.this.getConfig().getListener().onFailure();
        }
    }
}
