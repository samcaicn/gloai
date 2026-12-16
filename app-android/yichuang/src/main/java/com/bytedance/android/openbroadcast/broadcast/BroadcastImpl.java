package com.bytedance.android.openbroadcast.broadcast;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.android.live.base.api.IBroadcastLocationViewWrapper;
import com.bytedance.android.live.base.api.ILiveOuterBroadcastViewWrapper;
import com.bytedance.android.live.base.api.IOuterBroadcastServiceWrapper;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.monitor.lynx.jsb.LynxMonitorModule;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.wrapper.IAuthInfoDelegateWrapper;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastDialogCallbackWrapper;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastRoomCallbackWrapper;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastViewCallbackWrapper;
import com.bytedance.android.openbroadcast.wrapper.OnBroadcastCallbackWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.CamTypeWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.EndLiveRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.LiveAngleWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.ResumeLiveRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.RoomStatusRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.SendStatusRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.StartLiveRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.TokenWrapper;
import com.bytedance.android.openlive.OpenLiveBackdoor;
import com.bytedance.geckox.Constants;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;

/* compiled from: BroadcastImpl.kt */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u001f\u001a\u00020\u0012H\u0016J\u0017\u0010 \u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0002\u0010#J\u001e\u0010$\u001a\u0004\u0018\u00010%2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J$\u0010$\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020&H\u0016J,\u0010'\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020(H\u0016J,\u0010)\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020*H\u0016JL\u0010)\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010+\u001a\u00020\"2\u0016\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010-2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020*H\u0002JD\u0010)\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0016\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010-2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020*H\u0016J\u0012\u0010.\u001a\u0004\u0018\u00010%2\u0006\u0010/\u001a\u00020\"H\u0016J\u0018\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020&H\u0016J\u0018\u00100\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020*H\u0016J0\u00100\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0016\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010-2\u0006\u0010\u000f\u001a\u00020*H\u0016J\u0014\u00101\u001a\u0004\u0018\u0001022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016R\u0015\u0010\u0003\u001a\u00020\u00048Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u00063"}, d2 = {"Lcom/bytedance/android/openbroadcast/broadcast/BroadcastImpl;", "Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastApiWrapper;", "()V", "broadcastService", "Lcom/bytedance/android/live/base/api/IOuterBroadcastServiceWrapper;", "getBroadcastService", "()Lcom/bytedance/android/live/base/api/IOuterBroadcastServiceWrapper;", "createBroadcastView", "Lcom/bytedance/android/live/base/api/ILiveOuterBroadcastViewWrapper;", "activity", "Landroid/app/Activity;", "liveAngle", "Lcom/bytedance/android/openbroadcast/wrapper/model/LiveAngleWrapper;", "camType", "Lcom/bytedance/android/openbroadcast/wrapper/model/CamTypeWrapper;", "broadcastCallback", "Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastViewCallbackWrapper;", "exitBroadcastView", "", "getBroadcastLocationView", "Lcom/bytedance/android/live/base/api/IBroadcastLocationViewWrapper;", "getRoomStatus", "Lcom/bytedance/android/openbroadcast/wrapper/model/RoomStatusRespWrapper;", "openRoomId", "", "initBroadcastLocationView", "bundle", "Landroid/os/Bundle;", "pauseBroadcast", "Lcom/bytedance/android/openbroadcast/wrapper/model/SendStatusRespWrapper;", "resumeBroadcast", "showBroadcastView", "showBroadcastViewBg", "show", "", "(Ljava/lang/Boolean;)V", "startBroadcast", "Lcom/bytedance/android/openbroadcast/wrapper/model/StartLiveRespWrapper;", "Lcom/bytedance/android/openbroadcast/wrapper/OnBroadcastCallbackWrapper;", "startBroadcastPage", "Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastRoomCallbackWrapper;", "startBroadcastWithDialog", "Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastDialogCallbackWrapper;", "isGame", "hostConfigInfo", "", "startGameBroadcast", "liveAgreement", "startGameBroadcastWithDialog", "turnOffBroadcast", "Lcom/bytedance/android/openbroadcast/wrapper/model/EndLiveRespWrapper;", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* renamed from: com.bytedance.android.openbroadcast.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BroadcastImpl implements IBroadcastApiWrapper {
    public static final BroadcastImpl a = new BroadcastImpl();

    private BroadcastImpl() {
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public StartLiveRespWrapper startBroadcast(LiveAngleWrapper liveAngle, CamTypeWrapper camType) {
        return LiveRequestManager.a.a(liveAngle, camType);
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public void startBroadcast(LiveAngleWrapper liveAngle, CamTypeWrapper camType, OnBroadcastCallbackWrapper broadcastCallback) {
        l.e(broadcastCallback, "broadcastCallback");
        broadcastCallback.onResult(startBroadcast(liveAngle, camType));
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public StartLiveRespWrapper startGameBroadcast(boolean liveAgreement) {
        return LiveRequestManager.a.a(liveAgreement, (Map<String, String>) null, (Map<String, String>) null);
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public void startGameBroadcast(boolean liveAgreement, OnBroadcastCallbackWrapper broadcastCallback) {
        l.e(broadcastCallback, "broadcastCallback");
        broadcastCallback.onResult(startGameBroadcast(liveAgreement));
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public void startBroadcastWithDialog(Activity activity, LiveAngleWrapper liveAngle, CamTypeWrapper camType, IBroadcastDialogCallbackWrapper broadcastCallback) {
        l.e(activity, "activity");
        l.e(broadcastCallback, "broadcastCallback");
        a(activity, false, null, liveAngle, camType, broadcastCallback);
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public void startBroadcastWithDialog(Activity activity, Map<String, String> hostConfigInfo, LiveAngleWrapper liveAngle, CamTypeWrapper camType, IBroadcastDialogCallbackWrapper broadcastCallback) {
        l.e(activity, "activity");
        l.e(broadcastCallback, "broadcastCallback");
        a(activity, false, hostConfigInfo, liveAngle, camType, broadcastCallback);
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public void startGameBroadcastWithDialog(Activity activity, IBroadcastDialogCallbackWrapper broadcastCallback) {
        l.e(activity, "activity");
        l.e(broadcastCallback, "broadcastCallback");
        a(activity, true, null, null, null, broadcastCallback);
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public void startGameBroadcastWithDialog(Activity activity, Map<String, String> hostConfigInfo, IBroadcastDialogCallbackWrapper broadcastCallback) {
        l.e(activity, "activity");
        l.e(broadcastCallback, "broadcastCallback");
        a(activity, true, hostConfigInfo, null, null, broadcastCallback);
    }

    private final void a(Activity activity, boolean z, Map<String, String> map, LiveAngleWrapper liveAngleWrapper, CamTypeWrapper camTypeWrapper, IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper) {
        IAuthInfoDelegateWrapper authInfoDelegate = BroadcastPluginInitEntrance.INSTANCE.getBroadcastInitConfig().getAuthInfoDelegate();
        if (authInfoDelegate == null) {
            if (BroadcastAuth.a.isAuthorized()) {
                LiveDialogManager.a.a(activity, z, map, liveAngleWrapper, camTypeWrapper, iBroadcastDialogCallbackWrapper);
                return;
            } else {
                iBroadcastDialogCallbackWrapper.onError(4019002, "未授权");
                au.b("未授权");
                return;
            }
        }
        WeakReference weakReference = new WeakReference(activity);
        w.d dVar = new w.d();
        b bVar = new b(iBroadcastDialogCallbackWrapper, authInfoDelegate, dVar);
        dVar.a = new a(weakReference, z, map, liveAngleWrapper, camTypeWrapper, bVar, iBroadcastDialogCallbackWrapper);
        if (BroadcastAuth.a.isAuthorized()) {
            LiveDialogManager.a.a(activity, z, map, liveAngleWrapper, camTypeWrapper, bVar);
        } else {
            authInfoDelegate.getAuthInfo((IAuthInfoDelegateWrapper.IAuthCallbackWrapper) dVar.a);
        }
    }

    /* compiled from: BroadcastImpl.kt */
    @Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096\u0001J\t\u0010\b\u001a\u00020\tH\u0096\u0001J\t\u0010\n\u001a\u00020\tH\u0096\u0001J\u0011\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0096\u0001J\u0011\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000fH\u0096\u0001J\u001a\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0011\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0003H\u0096\u0001J\t\u0010\u0016\u001a\u00020\tH\u0096\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"com/bytedance/android/openbroadcast/broadcast/BroadcastImpl$startBroadcastWithDialog$broadcastCallbackWrapper$1", "Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastDialogCallbackWrapper;", "retryCount", "", "canAttach", "", "activity", "Landroid/app/Activity;", "onCancel", "", "onClose", "onContinueResult", "resp", "Lcom/bytedance/android/openbroadcast/wrapper/model/ResumeLiveRespWrapper;", "onCreateResult", "Lcom/bytedance/android/openbroadcast/wrapper/model/StartLiveRespWrapper;", LynxVideoManagerLite.EVENT_ON_ERROR, LynxMonitorModule.ERROR_CODE, "errorMsg", "", "onEvent", "code", "onMoreClick", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements IBroadcastDialogCallbackWrapper {
        final /* synthetic */ IBroadcastDialogCallbackWrapper a;
        final /* synthetic */ IAuthInfoDelegateWrapper b;
        final /* synthetic */ w.d<IAuthInfoDelegateWrapper.IAuthCallbackWrapper> c;
        private final /* synthetic */ IBroadcastDialogCallbackWrapper d;
        private int e = 3;

        @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastDialogCallbackWrapper
        public boolean canAttach(Activity activity) {
            l.e(activity, "activity");
            return this.d.canAttach(activity);
        }

        @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastDialogCallbackWrapper
        public void onCancel() {
            this.d.onCancel();
        }

        @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastDialogCallbackWrapper
        public void onClose() {
            this.d.onClose();
        }

        @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastDialogCallbackWrapper
        public void onContinueResult(ResumeLiveRespWrapper resp) {
            l.e(resp, "resp");
            this.d.onContinueResult(resp);
        }

        @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastDialogCallbackWrapper
        public void onCreateResult(StartLiveRespWrapper resp) {
            l.e(resp, "resp");
            this.d.onCreateResult(resp);
        }

        @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastDialogCallbackWrapper
        public void onEvent(int code) {
            this.d.onEvent(code);
        }

        @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastDialogCallbackWrapper
        public void onMoreClick() {
            this.d.onMoreClick();
        }

        b(IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper, IAuthInfoDelegateWrapper iAuthInfoDelegateWrapper, w.d<IAuthInfoDelegateWrapper.IAuthCallbackWrapper> dVar) {
            this.a = iBroadcastDialogCallbackWrapper;
            this.b = iAuthInfoDelegateWrapper;
            this.c = dVar;
            this.d = iBroadcastDialogCallbackWrapper;
        }

        @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastDialogCallbackWrapper
        public void onError(int errorCode, String errorMsg) {
            if (errorCode == 4019002 && this.e > 0) {
                IAuthInfoDelegateWrapper iAuthInfoDelegateWrapper = this.b;
                Object obj = this.c.a;
                l.a(obj);
                iAuthInfoDelegateWrapper.updateAuthInfo((IAuthInfoDelegateWrapper.IAuthCallbackWrapper) obj);
                this.e--;
                return;
            }
            this.a.onError(errorCode, errorMsg);
        }
    }

    /* compiled from: BroadcastImpl.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/openbroadcast/broadcast/BroadcastImpl$startBroadcastWithDialog$1", "Lcom/bytedance/android/openbroadcast/wrapper/IAuthInfoDelegateWrapper$IAuthCallbackWrapper;", "onFailed", "", LynxMonitorModule.ERROR_CODE, "", "errorMsg", "", "onSuccess", "token", "Lcom/bytedance/android/openbroadcast/wrapper/model/TokenWrapper;", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements IAuthInfoDelegateWrapper.IAuthCallbackWrapper {
        final /* synthetic */ WeakReference<Activity> a;
        final /* synthetic */ boolean b;
        final /* synthetic */ Map<String, String> c;
        final /* synthetic */ LiveAngleWrapper d;
        final /* synthetic */ CamTypeWrapper e;
        final /* synthetic */ b f;
        final /* synthetic */ IBroadcastDialogCallbackWrapper g;

        a(WeakReference<Activity> weakReference, boolean z, Map<String, String> map, LiveAngleWrapper liveAngleWrapper, CamTypeWrapper camTypeWrapper, b bVar, IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper) {
            this.a = weakReference;
            this.b = z;
            this.c = map;
            this.d = liveAngleWrapper;
            this.e = camTypeWrapper;
            this.f = bVar;
            this.g = iBroadcastDialogCallbackWrapper;
        }

        @Override // com.bytedance.android.openbroadcast.wrapper.IAuthInfoDelegateWrapper.IAuthCallbackWrapper
        public void onSuccess(TokenWrapper token) {
            l.e(token, "token");
            BroadcastAuth.a.a(token);
            Activity activity = this.a.get();
            if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
                LiveDialogManager.a.a(activity, this.b, this.c, this.d, this.e, this.f);
            } else {
                this.g.onError(-1, "activity is finished");
            }
        }

        @Override // com.bytedance.android.openbroadcast.wrapper.IAuthInfoDelegateWrapper.IAuthCallbackWrapper
        public void onFailed(int errorCode, String errorMsg) {
            this.g.onError(errorCode, errorMsg);
        }
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public ILiveOuterBroadcastViewWrapper createBroadcastView(Activity activity, LiveAngleWrapper liveAngle, CamTypeWrapper camType, IBroadcastViewCallbackWrapper broadcastCallback) {
        l.e(activity, "activity");
        l.e(broadcastCallback, "broadcastCallback");
        return LiveViewManager.a.a(activity, liveAngle, camType, broadcastCallback);
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public void startBroadcastPage(Activity activity, LiveAngleWrapper liveAngle, CamTypeWrapper camType, IBroadcastRoomCallbackWrapper broadcastCallback) {
        l.e(activity, "activity");
        l.e(broadcastCallback, "broadcastCallback");
        LiveRoomManager.a.a(activity, liveAngle, camType, broadcastCallback);
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public EndLiveRespWrapper turnOffBroadcast(String openRoomId) {
        EndLiveRespWrapper a2 = LiveRequestManager.a(LiveRequestManager.a, openRoomId, false, 2, (Object) null);
        if (!(a2 != null && a2.getStatusCode() == 0)) {
            String str = openRoomId;
            if (!(str == null || str.length() == 0)) {
                LiveDialogManager.a.a(openRoomId);
            }
        }
        return a2;
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public SendStatusRespWrapper pauseBroadcast(String openRoomId) {
        return LiveRequestManager.a.a(openRoomId, 3);
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public SendStatusRespWrapper resumeBroadcast(String openRoomId) {
        return LiveRequestManager.a.a(openRoomId, 2);
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public RoomStatusRespWrapper getRoomStatus(String openRoomId) {
        return LiveRequestManager.a.d(openRoomId);
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public void showBroadcastView() {
        IOuterBroadcastServiceWrapper outerBroadcastService = OpenLiveBackdoor.getOuterBroadcastService();
        l.c(outerBroadcastService, "getOuterBroadcastService()");
        outerBroadcastService.showBroadcastView();
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public void showBroadcastViewBg(Boolean show) {
        IOuterBroadcastServiceWrapper outerBroadcastService = OpenLiveBackdoor.getOuterBroadcastService();
        l.c(outerBroadcastService, "getOuterBroadcastService()");
        outerBroadcastService.showBroadcastViewBg(show);
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public void exitBroadcastView() {
        IOuterBroadcastServiceWrapper outerBroadcastService = OpenLiveBackdoor.getOuterBroadcastService();
        l.c(outerBroadcastService, "getOuterBroadcastService()");
        outerBroadcastService.exitView();
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public void initBroadcastLocationView(Activity activity, Bundle bundle) {
        l.e(activity, "activity");
        IOuterBroadcastServiceWrapper outerBroadcastService = OpenLiveBackdoor.getOuterBroadcastService();
        l.c(outerBroadcastService, "getOuterBroadcastService()");
        outerBroadcastService.initBroadcastLocationView(activity, bundle);
    }

    @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastApiWrapper
    public IBroadcastLocationViewWrapper getBroadcastLocationView() {
        IOuterBroadcastServiceWrapper outerBroadcastService = OpenLiveBackdoor.getOuterBroadcastService();
        l.c(outerBroadcastService, "getOuterBroadcastService()");
        IBroadcastLocationViewWrapper broadcastLocationView = outerBroadcastService.getBroadcastLocationView();
        l.c(broadcastLocationView, "broadcastService.broadcastLocationView");
        return broadcastLocationView;
    }
}
