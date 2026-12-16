package com.bytedance.android.dy.saas.process.connect;

import android.os.Message;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;

/* compiled from: Connector.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/dy/saas/process/connect/Connector;", "", "ClientConnector", "ConnectListener", "ServerConnector", "ds_process_aidl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.dy.saas.process.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface Connector {

    /* compiled from: Connector.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0012\u0010\u0011\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&J\u001e\u0010\u0014\u001a\u00020\u00002\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0016H&J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\nH&¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/dy/saas/process/connect/Connector$ClientConnector;", "Lcom/bytedance/android/dy/saas/process/connect/Connector;", "connect", "serverClass", "Ljava/lang/Class;", "Lcom/bytedance/android/dy/saas/process/service/BaseAidlService;", "connectListener", "Lcom/bytedance/android/dy/saas/process/connect/Connector$ConnectListener;", "keepConnect", "keep", "", "reConnect", "", "sendMessage", NotificationCompat.CATEGORY_MESSAGE, "Landroid/os/Message;", "sendMessageWithReturn", "setExtraData", "extraData", "", "setServerMsg", "serverMsg", "Lkotlin/Function1;", "unConnect", "unbind", "ds_process_aidl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.dy.saas.process.c.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a extends Connector {
        Message a(Message message);
    }

    /* compiled from: Connector.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/dy/saas/process/connect/Connector$ServerConnector;", "Lcom/bytedance/android/dy/saas/process/connect/Connector;", "callBackClient", "", "message", "Landroid/os/Message;", "onReceiveMessage", NotificationCompat.CATEGORY_MESSAGE, "onReceiveMessageWithReturn", "ds_process_aidl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.dy.saas.process.c.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b extends Connector {
        void a(Message message);

        Message b(Message message);
    }
}
