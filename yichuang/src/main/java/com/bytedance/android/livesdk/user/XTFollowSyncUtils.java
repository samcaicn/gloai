package com.bytedance.android.livesdk.user;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ad;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.customize.api.RelationSyncSwitch;
import com.bytedance.android.livesdk.customize.api.UserSettingApi;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.model.SubscriberJsEvent;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.subjects.PublishSubject;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;

/* compiled from: XTFollowSyncUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u00020\fH\u0002J\u0006\u0010\u000e\u001a\u00020\u000fJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004J\u001c\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00160\u00112\u0006\u0010\u0014\u001a\u00020\u0004J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004J\b\u0010\u001b\u001a\u00020\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/user/XTFollowSyncUtils;", "", "()V", "AUTH_API", "", "AUTH_SCOPE", "SCENE_CREATE", "SCENE_WATCH", "TAG", "jsEventDisposable", "Lio/reactivex/disposables/Disposable;", "canShowAnchorDialog", "", "canShowFollowDialog", "checkShowFollowToast", "", "checkXTFollowSync", "Lio/reactivex/Observable;", "context", "Landroid/content/Context;", "userOpenId", "getFollowSyncSwitch", "Lcom/bytedance/android/live/core/utils/functional/Optional;", "Lcom/bytedance/android/livesdk/customize/api/RelationSyncSwitch;", "openFollowSyncDialog", "scene", "authType", "skipFreq", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.user.XTFollowSyncUtils, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class XTFollowSyncUtils {
    public static final XTFollowSyncUtils a = new XTFollowSyncUtils();
    private static Disposable b;

    /* compiled from: XTFollowSyncUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a*\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0014\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u00012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lio/reactivex/ObservableSource;", "", "kotlin.jvm.PlatformType", "it", "Lcom/bytedance/android/live/core/utils/functional/Optional;", "Lcom/bytedance/android/livesdk/customize/api/RelationSyncSwitch;", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.user.XTFollowSyncUtils$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a<T, R> implements Function<T, ObservableSource<? extends R>> {
        final /* synthetic */ Context a;

        a(Context context) {
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.live.core.utils.a.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.core.utils.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final ObservableSource<? extends Boolean> a(com.bytedance.android.live.core.utils.a.d<RelationSyncSwitch> dVar) {
            Observable<Boolean> just;
            kotlin.jvm.internal.l.d(dVar, "it");
            RelationSyncSwitch relationSyncSwitch = (RelationSyncSwitch) ZeusTransformUtils.preCheckCast(ad.a(dVar), RelationSyncSwitch.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (relationSyncSwitch == null) {
                return (ObservableSource) ZeusTransformUtils.preCheckCast(Observable.just(false), ObservableSource.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if (relationSyncSwitch.getFollowedSync() && !relationSyncSwitch.getFollowerSync() && XTFollowSyncUtils.a.d()) {
                just = XTFollowSyncUtils.a.a(this.a, "watch", relationSyncSwitch.getFollowerScope() ? "api" : "scope");
            } else {
                if (relationSyncSwitch.getFollowedSync() && relationSyncSwitch.getFollowerSync()) {
                    just = Observable.just(true);
                } else {
                    just = Observable.just(false);
                }
                kotlin.jvm.internal.l.b(just, "if (switch.followedSync …just(false)\n            }");
            }
            return (ObservableSource) ZeusTransformUtils.preCheckCast(just, ObservableSource.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: XTFollowSyncUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0002 \u0003*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00010\u00012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/core/utils/functional/Optional;", "Lcom/bytedance/android/livesdk/customize/api/RelationSyncSwitch;", "kotlin.jvm.PlatformType", "it", "Lcom/bytedance/android/live/network/response/Response;", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.user.XTFollowSyncUtils$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b<T, R> implements Function<T, R> {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final com.bytedance.android.live.core.utils.a.d<RelationSyncSwitch> a(com.bytedance.android.live.network.response.d<RelationSyncSwitch> dVar) {
            kotlin.jvm.internal.l.d(dVar, "it");
            if (dVar.statusCode == 0 && dVar.data != null) {
                return com.bytedance.android.live.core.utils.a.d.b(dVar.data);
            }
            return com.bytedance.android.live.core.utils.a.d.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: XTFollowSyncUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", Api.KEY_V1, "Lcom/bytedance/android/livesdkapi/model/SubscriberJsEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.user.XTFollowSyncUtils$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c<T> implements Consumer<SubscriberJsEvent> {
        final /* synthetic */ PublishSubject a;
        final /* synthetic */ Function0 b;

        c(PublishSubject publishSubject, Function0 function0) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = publishSubject;
            this.b = function02;
        }

        public /* synthetic */ void accept(Object obj) {
            a((SubscriberJsEvent) ZeusTransformUtils.preCheckCast(obj, SubscriberJsEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(SubscriberJsEvent subscriberJsEvent) {
            Map<String, Object> params;
            com.bytedance.android.live.core.b_.a.c("XTFollowSyncUtils", "onJsEvent:" + subscriberJsEvent);
            if (kotlin.jvm.internal.l.a((subscriberJsEvent == null || (params = subscriberJsEvent.getParams()) == null) ? null : params.get("result"), "success")) {
                this.a.onNext(true);
            } else {
                this.a.onNext(false);
            }
            this.b.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: XTFollowSyncUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.user.XTFollowSyncUtils$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d extends kotlin.jvm.internal.m implements Function0<ab> {
        public static final d a = new d();

        d() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            Disposable b = XTFollowSyncUtils.b(XTFollowSyncUtils.a);
            if (b == null || b.isDisposed()) {
                return;
            }
            Disposable b2 = XTFollowSyncUtils.b(XTFollowSyncUtils.a);
            if (b2 != null) {
                b2.dispose();
            }
            XTFollowSyncUtils.a(XTFollowSyncUtils.a, (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private XTFollowSyncUtils() {
    }

    public static final /* synthetic */ void a(XTFollowSyncUtils xTFollowSyncUtils, Disposable disposable) {
        b = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static final /* synthetic */ Disposable b(XTFollowSyncUtils xTFollowSyncUtils) {
        return b;
    }

    public final Observable<Boolean> a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(str, "userOpenId");
        Observable<Boolean> flatMap = a(str).flatMap((Function) ZeusTransformUtils.preCheckCast(new a(context2), Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        kotlin.jvm.internal.l.b(flatMap, "getFollowSyncSwitch(user…)\n            }\n        }");
        return flatMap;
    }

    private final boolean c() {
        if (com.bytedance.android.livesdk.utils.k.a()) {
            SettingKey settingKey = LiveConfigSettingKeys.SAAS_FOLLOW_AUTH_FREQ_DISABLE;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.SA…_FOLLOW_AUTH_FREQ_DISABLE");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.SA…W_AUTH_FREQ_DISABLE.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final void a() {
        if (XTFollowSyncPrefs.b.b() < 3 || c()) {
            XTFollowSyncPrefs xTFollowSyncPrefs = XTFollowSyncPrefs.b;
            xTFollowSyncPrefs.a(xTFollowSyncPrefs.b() + 1);
            SettingKey settingKey = LiveConfigSettingKeys.INTERNAL_FOLLOW_SYNC_CONTENT_CONFIG_SETTING_KEY;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.IN…ONTENT_CONFIG_SETTING_KEY");
            String d2 = ((com.bytedance.android.livesdk.config.n) ZeusTransformUtils.preCheckCast(settingKey.getValue(), com.bytedance.android.livesdk.config.n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d();
            String d3 = e.a.a.a.a_.a.d((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            kotlin.jvm.internal.l.b(d3, "ToolUtils.getApplicationName(ResUtil.getContext())");
            au.a(kotlin.e.n.a(d2, "{host}", d3, false, 4, (Object) null));
        }
    }

    public final boolean b() {
        com.bytedance.android.live.core.b_.a.b("XTFollowSyncUtils", "canShowAnchorDialog today:" + XTFollowSyncPrefs.b.c() + " total:" + XTFollowSyncPrefs.b.d());
        if (c()) {
            return true;
        }
        if (XTFollowSyncPrefs.b.c() >= 1 || XTFollowSyncPrefs.b.d() >= 3) {
            return false;
        }
        XTFollowSyncPrefs xTFollowSyncPrefs = XTFollowSyncPrefs.b;
        xTFollowSyncPrefs.b(xTFollowSyncPrefs.c() + 1);
        XTFollowSyncPrefs xTFollowSyncPrefs2 = XTFollowSyncPrefs.b;
        xTFollowSyncPrefs2.c(xTFollowSyncPrefs2.d() + 1);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean d() {
        com.bytedance.android.live.core.b_.a.b("XTFollowSyncUtils", "canShowFollowDialog today:" + XTFollowSyncPrefs.b.e() + " total:" + XTFollowSyncPrefs.b.f() + " week:" + XTFollowSyncPrefs.b.g());
        if (c()) {
            return true;
        }
        if (XTFollowSyncPrefs.b.e() >= 1 || XTFollowSyncPrefs.b.f() >= 5 || XTFollowSyncPrefs.b.g() >= 2) {
            return false;
        }
        XTFollowSyncPrefs xTFollowSyncPrefs = XTFollowSyncPrefs.b;
        xTFollowSyncPrefs.d(xTFollowSyncPrefs.e() + 1);
        XTFollowSyncPrefs xTFollowSyncPrefs2 = XTFollowSyncPrefs.b;
        xTFollowSyncPrefs2.e(xTFollowSyncPrefs2.f() + 1);
        XTFollowSyncPrefs xTFollowSyncPrefs3 = XTFollowSyncPrefs.b;
        xTFollowSyncPrefs3.f(xTFollowSyncPrefs3.g() + 1);
        return true;
    }

    public final Observable<com.bytedance.android.live.core.utils.a.d<RelationSyncSwitch>> a(String str) {
        kotlin.jvm.internal.l.d(str, "userOpenId");
        Observable<com.bytedance.android.live.core.utils.a.d<RelationSyncSwitch>> observeOn = ((UserSettingApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(UserSettingApi.class), UserSettingApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getUserRelationSyncSwitch(str).map((Function) ZeusTransformUtils.preCheckCast(b.a, Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onErrorReturnItem(com.bytedance.android.live.core.utils.a.d.a()).observeOn(AndroidSchedulers.mainThread());
        kotlin.jvm.internal.l.b(observeOn, "LiveClient.get().getServ…dSchedulers.mainThread())");
        return observeOn;
    }

    public final Observable<Boolean> a(Context context, String str, String str2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(str, "scene");
        kotlin.jvm.internal.l.d(str2, "authType");
        try {
            SettingKey settingKey = LiveConfigSettingKeys.SAAS_FOLLOW_AUTH_SCHEMA;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.SAAS_FOLLOW_AUTH_SCHEMA");
            Uri parse = Uri.parse(((String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) + "%3Fscene%3D" + str + "%26auth%3D" + str2);
            com.bytedance.android.live.core.b_.a.c("XTFollowSyncUtils", "openUrl " + parse);
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null && liveService.handleSchema(context2, parse)) {
                Function0 function0 = (Function0) ZeusTransformUtils.preCheckCast(d.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                function0.invoke();
                PublishSubject create = PublishSubject.create();
                kotlin.jvm.internal.l.b(create, "PublishSubject.create<Boolean>()");
                b = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).registerJsEventSubscriber("saas_follow_auth.auth_result").observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(create, function0), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return (Observable) ZeusTransformUtils.preCheckCast(create, Observable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            Observable<Boolean> just = PublishSubject.just(false);
            kotlin.jvm.internal.l.b(just, "PublishSubject.just(false)");
            return just;
        } catch (Exception unused) {
            Observable<Boolean> just2 = PublishSubject.just(false);
            kotlin.jvm.internal.l.b(just2, "PublishSubject.just(false)");
            return just2;
        }
    }
}
