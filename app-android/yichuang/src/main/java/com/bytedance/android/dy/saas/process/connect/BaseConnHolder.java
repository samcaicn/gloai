package com.bytedance.android.dy.saas.process.connect;

import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.dy.saas.process.connect.Connector;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BaseConnHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0015\"\u0006\b\u0001\u0010\u0001\u0018\u0001H\u0082\bJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000eJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u000eJ\u000e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u000eJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010 \u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000eH\u0016J\b\u0010!\u001a\u00020\u000fH\u0016J\u0010\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0017H\u0016J\u0010\u0010$\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0017H\u0016J\u000e\u0010%\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000eJ\u0010\u0010&\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006'"}, d2 = {"Lcom/bytedance/android/dy/saas/process/connect/BaseConnHolder;", "BaseAidlService", "Lcom/bytedance/android/dy/saas/process/connect/Connector$ConnectListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "mClient", "Lcom/bytedance/android/dy/saas/process/connect/Connector$ClientConnector;", "getMClient", "()Lcom/bytedance/android/dy/saas/process/connect/Connector$ClientConnector;", "setMClient", "(Lcom/bytedance/android/dy/saas/process/connect/Connector$ClientConnector;)V", "mServerMsg", "Lkotlin/Function1;", "Landroid/os/Message;", "", "getMServerMsg", "()Lkotlin/jvm/functions/Function1;", "setMServerMsg", "(Lkotlin/jvm/functions/Function1;)V", "getGenericType", "Ljava/lang/Class;", "getMsgBoolean", "", NotificationCompat.CATEGORY_MESSAGE, "what", "", "getMsgDoubleArray", "", "getMsgInt", "getMsgString", "", "getServerMessage", "onConnectDied", "onConnected", "reConnect", "onDisconnected", "sendMsg", "sendMsgWithReturn", "ds_process_aidl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.process.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseConnHolder<BaseAidlService> {

    /* renamed from: a, reason: collision with root package name */
    private Connector.a f2034a;

    public final Message a(Message message) {
        l.d(message, NotificationCompat.CATEGORY_MESSAGE);
        Connector.a aVar = this.f2034a;
        if (aVar != null) {
            return aVar.a(message);
        }
        return null;
    }
}
