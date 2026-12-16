package com.bytedance.android.dy.saas.process.service;

import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.android.dy.saas.process.a.b;
import com.bytedance.android.dy.saas.process.connect.Connector;
import com.volcengine.zeus.service.PluginService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BaseAidlService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/dy/saas/process/service/BaseAidlService;", "Landroid/app/Service;", "Lcom/bytedance/android/dy/saas/process/connect/Connector$ServerConnector;", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "mBinder", "Landroid/os/IBinder;", "mMessageListener", "Landroid/os/RemoteCallbackList;", "Lcom/bytedance/android/dy/saas/process/aidl/IDataChangeListener;", "callBackClient", "", "message", "Landroid/os/Message;", "onBind", "intent", "Landroid/content/Intent;", "onStartCommand", "", "flags", "startId", "ds_process_aidl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseAidlService extends PluginService implements Connector.b {

    /* renamed from: a, reason: collision with root package name */
    private final String f2042a = BaseAidlService.class.getCanonicalName();

    /* renamed from: b, reason: collision with root package name */
    private final RemoteCallbackList<com.bytedance.android.dy.saas.process.a.a> f2043b = new RemoteCallbackList<>();

    /* renamed from: c, reason: collision with root package name */
    private final IBinder f2044c = (IBinder) ZeusTransformUtils.preCheckCast(new a(this), IBinder.class, "com.byted.broadcast.lite");

    public int onStartCommand(Intent intent, int flags, int startId) {
        l.d(intent, "intent");
        return 3;
    }

    public static final /* synthetic */ RemoteCallbackList a(BaseAidlService baseAidlService) {
        return ((BaseAidlService) ZeusTransformUtils.wrapperContextForParams(baseAidlService, BaseAidlService.class, "com.byted.broadcast.lite")).f2043b;
    }

    public IBinder onBind(Intent intent) {
        l.d(intent, "intent");
        return this.f2044c;
    }

    /* compiled from: BaseAidlService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J*\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0013"}, d2 = {"com/bytedance/android/dy/saas/process/service/BaseAidlService$mBinder$1", "Lcom/bytedance/android/dy/saas/process/aidl/IMessageInterface$Stub;", "handleMessageWithReturn", "Landroid/os/Message;", "message", "handlerMessage", "", "onTransact", "", "code", "", "data", "Landroid/os/Parcel;", "reply", "flags", "registerListener", "listener", "Lcom/bytedance/android/dy/saas/process/aidl/IDataChangeListener;", "unregisterListener", "ds_process_aidl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends b.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ BaseAidlService f2045a;

        a(BaseAidlService baseAidlService) {
            this.f2045a = (BaseAidlService) ZeusTransformUtils.wrapperContextForParams(baseAidlService, BaseAidlService.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.dy.saas.process.a.b
        public void a(com.bytedance.android.dy.saas.process.a.a aVar) throws RemoteException {
            com.bytedance.android.dy.saas.process.a.a aVar2 = (com.bytedance.android.dy.saas.process.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.dy.saas.process.a.a.class, "com.byted.broadcast.lite");
            l.d(aVar2, "listener");
            BaseAidlService.a(this.f2045a).register((IInterface) ZeusTransformUtils.preCheckCast(aVar2, IInterface.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.dy.saas.process.a.b
        public void b(com.bytedance.android.dy.saas.process.a.a aVar) throws RemoteException {
            com.bytedance.android.dy.saas.process.a.a aVar2 = (com.bytedance.android.dy.saas.process.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.dy.saas.process.a.a.class, "com.byted.broadcast.lite");
            l.d(aVar2, "listener");
            BaseAidlService.a(this.f2045a).unregister((IInterface) ZeusTransformUtils.preCheckCast(aVar2, IInterface.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.dy.saas.process.a.b
        public void a(Message message) throws RemoteException {
            l.d(message, "message");
            this.f2045a.a(message);
        }

        @Override // com.bytedance.android.dy.saas.process.a.b
        public Message b(Message message) throws RemoteException {
            l.d(message, "message");
            return this.f2045a.b(message);
        }

        @Override // com.bytedance.android.dy.saas.process.a.b.a, android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            l.d(data, "data");
            try {
                return super.onTransact(code, data, reply, flags);
            } catch (RuntimeException e) {
                e.printStackTrace();
                return false;
            }
        }
    }
}
