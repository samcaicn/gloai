package com.bytedance.android.livesdk.provideservices;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.liveplugin.api.IStartLiveListener;
import com.bytedance.android.livesdk.api.AccessTokenValidityCheckApi;
import com.bytedance.android.livesdk.api.BroadcastSignAnchorCheckApi;
import com.bytedance.android.livesdk.api.PreBroadcastApi;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.bk;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.auth.IAuthRoutine;
import com.bytedance.android.livesdkapi.base.ILiveBrowserFragment;
import com.bytedance.android.livesdkapi.depend.live.IEventService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPageFragment;
import com.bytedance.android.livesdkapi.depend.live.gift.ILiveGiftPlayControllerManager;
import com.bytedance.android.livesdkapi.eventbus.ChangeBindSuccessEvent;
import com.bytedance.android.livesdkapi.service.ILiveAudienceSDKService;
import com.bytedance.android.livesdkapi.service.ILiveCallback;
import com.bytedance.android.livesdkapi.service.ISaaSInternalService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SaaSInternalServiceImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J \u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\n\u0010\u001f\u001a\u0004\u0018\u00010\u001aH\u0016J\u0014\u0010 \u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J&\u0010!\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\n\u0010$\u001a\u0004\u0018\u00010%H\u0016J\n\u0010&\u001a\u0004\u0018\u00010'H\u0016J \u0010(\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010\u00112\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\b\u0010+\u001a\u00020\fH\u0016J\u001a\u0010,\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J8\u0010-\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u00142\u000e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0013H\u0016J\b\u00101\u001a\u00020\u0014H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u00062"}, d2 = {"Lcom/bytedance/android/livesdk/provideservices/SaaSInternalServiceImpl;", "Lcom/bytedance/android/livesdkapi/service/ISaaSInternalService;", "()V", "mServiceApiSubscribe", "Lio/reactivex/disposables/Disposable;", "getMServiceApiSubscribe", "()Lio/reactivex/disposables/Disposable;", "setMServiceApiSubscribe", "(Lio/reactivex/disposables/Disposable;)V", "authRoutine", "Lcom/bytedance/android/livesdkapi/auth/IAuthRoutine;", "beforeHostStartLivePlayerActivity", "", "context", "Landroid/content/Context;", "checkAccessTokenValid", "token", "", "isValidILiveCallback", "Lcom/bytedance/android/livesdkapi/service/ILiveCallback;", "", "createLiveBrowserFragment", "Lcom/bytedance/android/livesdkapi/base/ILiveBrowserFragment;", "bundle", "Landroid/os/Bundle;", "createLiveLynxFragment", "Landroidx/fragment/app/Fragment;", "createLiveRoomFragment", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRoomPageFragment;", "roomId", "", "createLiveSettingFragment", "createSimpleBrowserFragment", "createStartLiveFragment", "listener", "Lcom/bytedance/android/liveplugin/api/IStartLiveListener;", "eventService", "Lcom/bytedance/android/livesdkapi/depend/live/IEventService;", "getLiveGiftPlayControllerManager", "Lcom/bytedance/android/livesdkapi/depend/live/gift/ILiveGiftPlayControllerManager;", "isBroadcastSignAnchor", "ticket", "isSignILiveCallback", "notifyChangeBindSuccess", "prePullStream", "preStartBroadcast", "scene", "isBindDouyin", "preStartILiveCallback", "runInLiveProcess", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.provideservices.SaaSInternalServiceImpl, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class SaaSInternalServiceImpl implements ISaaSInternalService {
    private Disposable a;

    /* compiled from: SaaSInternalServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/api/AccessTokenValidityResponse;", "test"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provideservices.SaaSInternalServiceImpl$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a<T> implements Predicate<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.api.a>> {
        public static final a a = new a();

        a() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final boolean a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.api.a> dVar) {
            l.d(dVar, "response");
            return dVar.data != null;
        }
    }

    /* compiled from: SaaSInternalServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/api/AccessTokenValidityResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provideservices.SaaSInternalServiceImpl$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.api.a>> {
        final /* synthetic */ ILiveCallback a;

        b(ILiveCallback iLiveCallback) {
            this.a = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.api.a> dVar) {
            this.a.onSuccess(Boolean.valueOf(((com.bytedance.android.livesdk.api.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.api.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a() == 0));
        }
    }

    /* compiled from: SaaSInternalServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provideservices.SaaSInternalServiceImpl$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        final /* synthetic */ ILiveCallback a;

        c(ILiveCallback iLiveCallback) {
            this.a = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            ILiveCallback iLiveCallback = this.a;
            l.b(th, "throwable");
            iLiveCallback.onFailed(th);
        }
    }

    /* compiled from: SaaSInternalServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/api/BroadcastSignAnchorResponse;", "test"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provideservices.SaaSInternalServiceImpl$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d<T> implements Predicate<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.api.b>> {
        public static final d a = new d();

        d() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final boolean a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.api.b> dVar) {
            l.d(dVar, "response");
            return dVar.data != null;
        }
    }

    /* compiled from: SaaSInternalServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/api/BroadcastSignAnchorResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provideservices.SaaSInternalServiceImpl$SaaSInternalServiceImpl */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class SaaSInternalServiceImpl<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.api.b>> {
        final /* synthetic */ ILiveCallback a;

        SaaSInternalServiceImpl(ILiveCallback iLiveCallback) {
            this.a = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.api.b> dVar) {
            this.a.onSuccess(Boolean.valueOf(((com.bytedance.android.livesdk.api.b) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.api.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a()));
        }
    }

    /* compiled from: SaaSInternalServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provideservices.SaaSInternalServiceImpl$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class f<T> implements Consumer<Throwable> {
        final /* synthetic */ ILiveCallback a;

        f(ILiveCallback iLiveCallback) {
            this.a = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            ILiveCallback iLiveCallback = this.a;
            l.b(th, "throwable");
            iLiveCallback.onFailed(th);
        }
    }

    /* compiled from: SaaSInternalServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/api/PreConditionResponse;", "test"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provideservices.SaaSInternalServiceImpl$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class g<T> implements Predicate<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.api.d>> {
        public static final g a = new g();

        g() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final boolean a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.api.d> dVar) {
            l.d(dVar, "response");
            return dVar.data != null;
        }
    }

    /* compiled from: SaaSInternalServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/api/PreConditionResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provideservices.SaaSInternalServiceImpl$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class h<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.api.d>> {
        final /* synthetic */ ILiveCallback a;

        h(ILiveCallback iLiveCallback) {
            this.a = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.api.d> dVar) {
            this.a.onSuccess(((com.bytedance.android.livesdk.api.d) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.api.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a());
        }
    }

    /* compiled from: SaaSInternalServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provideservices.SaaSInternalServiceImpl$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class i<T> implements Consumer<Throwable> {
        final /* synthetic */ ILiveCallback a;

        i(ILiveCallback iLiveCallback) {
            this.a = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            ILiveCallback iLiveCallback = this.a;
            l.b(th, "throwable");
            iLiveCallback.onFailed(th);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ISaaSInternalService
    public boolean prePullStream(long roomId, Bundle bundle) {
        IService a2 = com.bytedance.android.live.m.SaaSInternalServiceImpl.a(IPullStreamService.class);
        l.b(a2, "ServiceManager.getServic…ice::class.java\n        )");
        return ((IPullStreamService) ZeusTransformUtils.preCheckCast(a2, IPullStreamService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLivePlayerOptimizer().prePullStream(roomId, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ISaaSInternalService
    public ILiveGiftPlayControllerManager getLiveGiftPlayControllerManager() {
        IGiftService iGiftService = (IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.SaaSInternalServiceImpl.a(IGiftService.class), IGiftService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iGiftService != null) {
            return iGiftService.giftPlayControllerManager();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.ISaaSInternalService
    public Fragment createLiveSettingFragment() {
        return (Fragment) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.core.setting.g(), Fragment.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.service.ISaaSInternalService
    public ILiveRoomPageFragment createLiveRoomFragment(long roomId, Bundle bundle) {
        return ((ILiveAudienceSDKService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.SaaSInternalServiceImpl.a(ILiveAudienceSDKService.class), ILiveAudienceSDKService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).createLiveRoomFragment(roomId, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ISaaSInternalService
    public void createStartLiveFragment(Context context, Bundle bundle, IStartLiveListener listener) {
        ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.SaaSInternalServiceImpl.a(IBroadcastService.class), IBroadcastService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).createStartLiveFragment((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (IStartLiveListener) ZeusTransformUtils.wrapperContextForParams(listener, IStartLiveListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.service.ISaaSInternalService
    public IEventService eventService() {
        return (IEventService) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.provideservices.a.a(), IEventService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.service.ISaaSInternalService
    public ILiveBrowserFragment createLiveBrowserFragment(Bundle bundle) {
        if (k.a()) {
            if (bundle == null) {
                l.a();
            }
            bundle.putBoolean(AppConstants.BUNDLE_WEBVIEW_DEBUG_ENABLE, false);
            bundle.putBoolean(AppConstants.BUNDLE_WEBVIEW_DEBUG_INJECT, false);
        }
        IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.SaaSInternalServiceImpl.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bundle == null) {
            l.a();
        }
        return iBrowserService.createBrowserFragment(bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ISaaSInternalService
    public ILiveBrowserFragment createSimpleBrowserFragment(Bundle bundle) {
        if (k.a()) {
            if (bundle == null) {
                l.a();
            }
            bundle.putBoolean(AppConstants.BUNDLE_WEBVIEW_DEBUG_ENABLE, false);
            bundle.putBoolean(AppConstants.BUNDLE_WEBVIEW_DEBUG_INJECT, false);
        }
        IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.SaaSInternalServiceImpl.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bundle == null) {
            l.a();
        }
        return iBrowserService.createSimpleBrowserFragment(bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ISaaSInternalService
    public Fragment createLiveLynxFragment(Context context, Bundle bundle) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.SaaSInternalServiceImpl.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            l.a();
        }
        if (bundle == null) {
            l.a();
        }
        return iBrowserService.createLynxFragment(context2, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ISaaSInternalService
    public IAuthRoutine authRoutine() {
        return (IAuthRoutine) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.SaaSInternalServiceImpl.a(IAuthRoutine.class), IAuthRoutine.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.service.ISaaSInternalService
    public void preStartBroadcast(Context context, String ticket, String scene, boolean isBindDouyin, ILiveCallback<String> preStartILiveCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILiveCallback iLiveCallback = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(preStartILiveCallback, ILiveCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        l.d(ticket, "ticket");
        l.d(scene, "scene");
        l.d(iLiveCallback, "preStartILiveCallback");
        ((PreBroadcastApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(PreBroadcastApi.class), PreBroadcastApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPrecondition(ticket, scene, isBindDouyin).filter((Predicate) ZeusTransformUtils.preCheckCast(g.a, Predicate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new h(iLiveCallback), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new i(iLiveCallback), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.service.ISaaSInternalService
    public void isBroadcastSignAnchor(String ticket, ILiveCallback<Boolean> isSignILiveCallback) {
        ILiveCallback iLiveCallback = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(isSignILiveCallback, ILiveCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iLiveCallback, "isSignILiveCallback");
        this.a = ((BroadcastSignAnchorCheckApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(BroadcastSignAnchorCheckApi.class), BroadcastSignAnchorCheckApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBroadcastSignAnchorInfo(ticket).filter((Predicate) ZeusTransformUtils.preCheckCast(d.a, Predicate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new SaaSInternalServiceImpl(iLiveCallback), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new f(iLiveCallback), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.service.ISaaSInternalService
    public void checkAccessTokenValid(String token, ILiveCallback<Boolean> isValidILiveCallback) {
        ILiveCallback iLiveCallback = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(isValidILiveCallback, ILiveCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iLiveCallback, "isValidILiveCallback");
        this.a = ((AccessTokenValidityCheckApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(AccessTokenValidityCheckApi.class), AccessTokenValidityCheckApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isAccessTokenValid(token).filter((Predicate) ZeusTransformUtils.preCheckCast(a.a, Predicate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(iLiveCallback), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new c(iLiveCallback), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.service.ISaaSInternalService
    public void notifyChangeBindSuccess() {
        com.bytedance.android.livesdk.ak.a.a().a(new ChangeBindSuccessEvent());
    }

    @Override // com.bytedance.android.livesdkapi.service.ISaaSInternalService
    public boolean runInLiveProcess() {
        return BDLiveSdk.getAppInfo().runInLiveProcess();
    }

    @Override // com.bytedance.android.livesdkapi.service.ISaaSInternalService
    public void beforeHostStartLivePlayerActivity(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        IAppLog appLog = BDLiveSdk.appLog();
        if (appLog == null || !appLog.isTob()) {
            return;
        }
        SettingKey settingKey = LiveSettingKeys.LIVE_VBOOST_OPT;
        l.b(settingKey, "LiveSettingKeys.LIVE_VBOOST_OPT");
        if (((bk) ZeusTransformUtils.preCheckCast(settingKey.getValue(), bk.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a) {
            IHostAction action = TTLiveSDK.hostService().action();
            SettingKey settingKey2 = LiveSettingKeys.LIVE_VBOOST_OPT;
            l.b(settingKey2, "LiveSettingKeys.LIVE_VBOOST_OPT");
            action.startVBoost(0, ((bk) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), bk.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b);
        }
        SettingKey settingKey3 = LiveSettingKeys.LIVE_ENABLE_GC_INHIBITION;
        l.b(settingKey3, "LiveSettingKeys.LIVE_ENABLE_GC_INHIBITION");
        int i2 = ((com.bytedance.android.livesdk.config.j) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), com.bytedance.android.livesdk.config.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a;
        if (i2 > 0) {
            TTLiveSDK.hostService().action().requestBlockGc(context2, i2);
        }
    }
}
