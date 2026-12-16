package com.bytedance.android.annie.websocket;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.websocket.SocketRequest;
import com.bytedance.android.openbroadcast.plugin.NetWorkUtilsHook;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;

/* compiled from: BaseWebSocketTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\r\b&\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001,B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0012\u001a\u00020\u000bH\u0014J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0014H\u0014J$\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u001b\u001a\u00020\u0016H\u0014J\u0010\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0011H\u0014J\u001a\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u000bH\u0016J\u0010\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020 H\u0014J\u0010\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0011H\u0014J\u0010\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u000bH\u0014J\u0012\u0010&\u001a\u00020\u00162\b\u0010'\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010(\u001a\u00020\u0016H\u0016J\b\u0010)\u001a\u00020\u0016H$J\b\u0010*\u001a\u00020\u0016H\u0016J\b\u0010+\u001a\u00020\u0016H$R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/bytedance/android/annie/websocket/BaseWebSocketTask;", "Lcom/bytedance/android/annie/websocket/IWebSocketTask;", "Lcom/bytedance/android/annie/websocket/OnStateChangeListener;", "context", "Landroid/content/Context;", "requestTask", "Lcom/bytedance/android/annie/websocket/SocketRequest$RequestTask;", "(Landroid/content/Context;Lcom/bytedance/android/annie/websocket/SocketRequest$RequestTask;)V", "getContext", "()Landroid/content/Context;", "mCurrentStatus", "", "mStatusListener", "Lcom/bytedance/android/annie/websocket/WsStatusListener;", "getRequestTask", "()Lcom/bytedance/android/annie/websocket/SocketRequest$RequestTask;", "url", "", "getCurrentStatus", "isConnect", "", "onClosed", "", "needCallBack", "onConnStateChange", "state", "jsonStr", "onConnected", "onFailed", "reason", "onMessage", "data", "", "type", "onReceivedMessage", NotificationCompat.CATEGORY_MESSAGE, "setCurrentStatus", "currentStatus", "setStatusListener", "listener", "startConnect", "startConnectReal", "stopConnect", "stopConnectReal", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.k.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseWebSocketTask implements IWebSocketTask, OnStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1604a = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private WsStatusListener f1605c;
    private int d;
    private final String e;
    private final Context f;
    private final SocketRequest.RequestTask g;

    public abstract void e();

    public abstract void f();

    public BaseWebSocketTask(Context context, SocketRequest.RequestTask requestTask) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(requestTask, "requestTask");
        this.f = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.g = requestTask;
        this.d = -1;
        this.e = requestTask.url;
    }

    /* renamed from: g, reason: from getter */
    public final SocketRequest.RequestTask getG() {
        return this.g;
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getF() {
        return this.f;
    }

    /* compiled from: BaseWebSocketTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/annie/websocket/BaseWebSocketTask$Companion;", "", "()V", "DATA_TYPE_BINARY", "", "DATA_TYPE_TEXT", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.k.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.annie.websocket.IWebSocketTask
    public void a(WsStatusListener wsStatusListener) {
        this.f1605c = (WsStatusListener) ZeusTransformUtils.wrapperContextForParams(wsStatusListener, WsStatusListener.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.annie.websocket.IWebSocketTask
    public void a() {
        if (!a(this.f)) {
            a("net error");
        } else {
            e();
        }
    }

    @Override // com.bytedance.android.annie.websocket.IWebSocketTask
    public void b() {
        if (d() != -1) {
            f();
            a(-1);
        }
    }

    @Override // com.bytedance.android.annie.websocket.OnStateChangeListener
    public void a(int i, String str, String str2) {
        if (i != 2) {
            if (i != 4) {
                return;
            }
            c();
        } else {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || charSequence.length() == 0) {
                a("unknown error");
            } else {
                a(str2);
            }
        }
    }

    @Override // com.bytedance.android.annie.websocket.OnStateChangeListener
    public void a(byte[] bArr, int i) {
        String str;
        if (1 == i) {
            if (bArr == null) {
                str = "";
            } else if (Build.VERSION.SDK_INT >= 19) {
                Charset charset = StandardCharsets.UTF_8;
                l.b(charset, "StandardCharsets.UTF_8");
                str = new String(bArr, charset);
            } else {
                str = "the android version is lower than 19";
            }
            b(str);
            return;
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        a(bArr);
    }

    public void c() {
        a(1);
        WsStatusListener wsStatusListener = this.f1605c;
        if (wsStatusListener != null) {
            wsStatusListener.a();
        }
    }

    public void a(boolean z) {
        WsStatusListener wsStatusListener = this.f1605c;
        if (wsStatusListener != null) {
            wsStatusListener.a(z);
        }
    }

    public void a(String str) {
        l.d(str, "reason");
        WsStatusListener wsStatusListener = this.f1605c;
        if (wsStatusListener != null) {
            wsStatusListener.b(str);
        }
    }

    public void b(String str) {
        l.d(str, NotificationCompat.CATEGORY_MESSAGE);
        WsStatusListener wsStatusListener = this.f1605c;
        if (wsStatusListener != null) {
            wsStatusListener.a(str);
        }
    }

    public void a(byte[] bArr) {
        l.d(bArr, NotificationCompat.CATEGORY_MESSAGE);
        WsStatusListener wsStatusListener = this.f1605c;
        if (wsStatusListener != null) {
            wsStatusListener.a(bArr);
        }
    }

    public synchronized int d() {
        return this.d;
    }

    public synchronized void a(int i) {
        this.d = i;
    }

    private final boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            o.a aVar = o.a;
            Object systemService = context2.getSystemService("connectivity");
            if (!ZeusTransformUtils.instanceOf(systemService, ConnectivityManager.class)) {
                systemService = null;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) ZeusTransformUtils.preCheckCast(systemService, ConnectivityManager.class, "com.byted.broadcast.lite");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? NetWorkUtilsHook.getActiveNetworkInfo(connectivityManager, "com.byted.broadcast.lite") : null;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getState() == NetworkInfo.State.CONNECTED) {
                return true;
            }
            o.f(ab.a);
            return false;
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
            return false;
        }
    }
}
