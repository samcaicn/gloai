package com.bytedance.android.livesdk.push;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.LruCache;
import com.bytedance.android.live.base.api.outer.ILiveProviderWrapper;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.base.api.push.PushCallbackWrapper;
import com.bytedance.android.live.base.api.push.PushInterceptorWrapper;
import com.bytedance.android.live.base.api.push.model.PushDataWrapper;
import com.bytedance.android.live.base.api.push.model.PushUIConfigWrapper;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdk.provider.TobArgsHelper;
import com.bytedance.android.livesdk.push.network.PushApi;
import com.bytedance.android.livesdk.push.ui.PushView;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LivePushImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 42\u00020\u0001:\u00014B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0016J\u0018\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0014H\u0016J\u001a\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020\u001eH\u0016J\u0014\u0010\"\u001a\u0004\u0018\u00010\u00182\b\u0010#\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010$\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0016J\u0018\u0010%\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0012\u0010)\u001a\u00020\u00142\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J4\u0010,\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020/2\u0006\u0010\u001f\u001a\u00020 2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u00100\u001a\u0004\u0018\u000101H\u0016J>\u0010,\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020/2\u0006\u0010\u001f\u001a\u00020 2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u00100\u001a\u0004\u0018\u0001012\b\u00102\u001a\u0004\u0018\u000103H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/bytedance/android/livesdk/push/LivePushImpl;", "Lcom/bytedance/android/live/base/api/push/ILivePushWrapper;", "()V", "count", "", "interceptorSet", "", "Lcom/bytedance/android/live/base/api/push/PushInterceptorWrapper;", "lastUid", "", "pushView", "Lcom/bytedance/android/livesdk/push/ui/PushView;", "getPushView", "()Lcom/bytedance/android/livesdk/push/ui/PushView;", "pushView$delegate", "Lkotlin/Lazy;", "roomIdCache", "Landroid/util/LruCache;", "", "addPushInterceptor", "", "pushIntercept", "clickPush", "pushData", "Lcom/bytedance/android/live/base/api/push/model/PushDataWrapper;", "context", "Landroid/content/Context;", "dismiss", "enterRoom", "isFrequencyControl", "", "pushType", "Lcom/bytedance/android/live/base/api/push/ILivePushWrapper$PushTypeWrapper;", "isShowing", "parsePushDataFromJson", "json", "removePushInterceptor", "reportPushClick", "clickType", "Lcom/bytedance/android/live/base/api/push/ILivePushWrapper$ClickTypeWrapper;", "reportShow", "requestPush", "pushCallback", "Lcom/bytedance/android/live/base/api/push/PushCallbackWrapper;", "requestPushAndShow", "needShow", "activity", "Landroid/app/Activity;", "pushUIConfig", "Lcom/bytedance/android/live/base/api/push/model/PushUIConfigWrapper;", "bundle", "Landroid/os/Bundle;", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.push.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePushImpl implements ILivePushWrapper {
    public static final a a = new a(null);
    private int b = 1;
    private String c = "";
    private LruCache<String, Long> d = new LruCache<>(2);
    private Set<PushInterceptorWrapper> e = (Set) ZeusTransformUtils.preCheckCast(new LinkedHashSet(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private final g f;

    /* JADX INFO: Access modifiers changed from: private */
    public final PushView a() {
        return (PushView) ZeusTransformUtils.preCheckCast(this.f.a(), PushView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LivePushImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.push.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c<T> implements Consumer<String> {
        final /* synthetic */ LivePushImpl a;
        final /* synthetic */ PushCallbackWrapper b;

        c(LivePushImpl livePushImpl, PushCallbackWrapper pushCallbackWrapper) {
            PushCallbackWrapper pushCallbackWrapper2 = (PushCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(pushCallbackWrapper, PushCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = livePushImpl;
            this.b = pushCallbackWrapper2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(String str) {
            PushDataWrapper a = this.a.a(str);
            if (a != null) {
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(a.getOpenRoomId(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!(charSequence == null || charSequence.length() == 0)) {
                    PushView.a.a(PushView.a, a, null, 2, null);
                    this.a.d.put(a.getOpenRoomId(), a.getRoomId());
                    a.setRoomId(0L);
                    PushCallbackWrapper pushCallbackWrapper = this.b;
                    if (pushCallbackWrapper != null) {
                        pushCallbackWrapper.onSuccess(a);
                        return;
                    }
                    return;
                }
            }
            if (a != null) {
                PushView.a.a(PushView.a, "frequency_control", a, "live_3rd", null, 8, null);
            }
            PushCallbackWrapper pushCallbackWrapper2 = this.b;
            if (pushCallbackWrapper2 != null) {
                pushCallbackWrapper2.onFailed((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("返回数据为 null"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    /* compiled from: LivePushImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.push.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d<T> implements Consumer<Throwable> {
        final /* synthetic */ PushCallbackWrapper a;

        d(PushCallbackWrapper pushCallbackWrapper) {
            this.a = (PushCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(pushCallbackWrapper, PushCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            PushCallbackWrapper pushCallbackWrapper = this.a;
            if (pushCallbackWrapper != null) {
                pushCallbackWrapper.onFailed(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePushImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.push.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e<T> implements Consumer<String> {
        final /* synthetic */ LivePushImpl a;
        final /* synthetic */ PushCallbackWrapper b;
        final /* synthetic */ boolean c;
        final /* synthetic */ Bundle d;
        final /* synthetic */ ILivePushWrapper.PushTypeWrapper e;
        final /* synthetic */ Activity f;
        final /* synthetic */ PushUIConfigWrapper g;

        e(LivePushImpl livePushImpl, PushCallbackWrapper pushCallbackWrapper, boolean z, Bundle bundle, ILivePushWrapper.PushTypeWrapper pushTypeWrapper, Activity activity, PushUIConfigWrapper pushUIConfigWrapper) {
            PushCallbackWrapper pushCallbackWrapper2 = (PushCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(pushCallbackWrapper, PushCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = livePushImpl;
            this.b = pushCallbackWrapper2;
            this.c = z;
            this.d = bundle;
            this.e = pushTypeWrapper;
            this.f = ZeusTransformUtils.wrapperContext2Activity(activity2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.g = pushUIConfigWrapper;
        }

        public /* synthetic */ void accept(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(String str) {
            PushDataWrapper a = this.a.a(str);
            if (a != null) {
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(a.getAnchorOpenId(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!(charSequence == null || charSequence.length() == 0)) {
                    if (this.c) {
                        Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a.e, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                        while (it.hasNext()) {
                            PushInterceptorWrapper.InterceptResultWrapper intercept = ((PushInterceptorWrapper) ZeusTransformUtils.preCheckCast(it.next(), PushInterceptorWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intercept();
                            if (intercept.intercept) {
                                PushView.a aVar = PushView.a;
                                String str2 = intercept.interceptReason;
                                l.b(str2, "interceptResult.interceptReason");
                                PushView.a.a(aVar, str2, a, null, this.d, 4, null);
                                PushCallbackWrapper pushCallbackWrapper = this.b;
                                if (pushCallbackWrapper != null) {
                                    pushCallbackWrapper.onFailed((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(intercept.interceptReason), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                                    return;
                                }
                                return;
                            }
                        }
                        if (this.a.a(this.e)) {
                            this.a.b++;
                            LivePushImpl livePushImpl = this.a;
                            String b = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().b();
                            l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
                            livePushImpl.c = b;
                        }
                        this.a.a().a(this.f, this.g, a, this.d);
                    }
                    PushCallbackWrapper pushCallbackWrapper2 = this.b;
                    if (pushCallbackWrapper2 != null) {
                        pushCallbackWrapper2.onSuccess((PushDataWrapper) null);
                        return;
                    }
                    return;
                }
            }
            PushCallbackWrapper pushCallbackWrapper3 = this.b;
            if (pushCallbackWrapper3 != null) {
                pushCallbackWrapper3.onFailed((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("返回数据为 null"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePushImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.push.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f<T> implements Consumer<Throwable> {
        final /* synthetic */ PushCallbackWrapper a;

        f(PushCallbackWrapper pushCallbackWrapper) {
            this.a = (PushCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(pushCallbackWrapper, PushCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            PushCallbackWrapper pushCallbackWrapper = this.a;
            if (pushCallbackWrapper != null) {
                pushCallbackWrapper.onFailed(th);
            }
        }
    }

    public LivePushImpl() {
        addPushInterceptor((PushInterceptorWrapper) ZeusTransformUtils.preCheckCast(new PushInterceptorWrapper() { // from class: com.bytedance.android.livesdk.push.a.1
            public PushInterceptorWrapper.InterceptResultWrapper intercept() {
                m mVar = (m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if ((mVar != null ? mVar.getCurrentRoom() : null) != null) {
                    return new PushInterceptorWrapper.InterceptResultWrapper(true, "livein");
                }
                return new PushInterceptorWrapper.InterceptResultWrapper(false);
            }
        }, PushInterceptorWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.f = h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: LivePushImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/push/LivePushImpl$Companion;", "", "()V", "MAX_SHOW_COUNT", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.push.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: LivePushImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/push/ui/PushView;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.push.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<PushView> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PushView invoke() {
            return new PushView();
        }
    }

    public void requestPushAndShow(boolean needShow, Activity activity, ILivePushWrapper.PushTypeWrapper pushType, PushCallbackWrapper pushCallback, PushUIConfigWrapper pushUIConfig) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        PushCallbackWrapper pushCallbackWrapper = (PushCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(pushCallback, PushCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(activity2, "activity");
        l.d(pushType, "pushType");
        requestPushAndShow(needShow, activity2, pushType, pushCallbackWrapper, pushUIConfig, null);
    }

    public void requestPushAndShow(boolean needShow, Activity activity, ILivePushWrapper.PushTypeWrapper pushType, PushCallbackWrapper pushCallback, PushUIConfigWrapper pushUIConfig, Bundle bundle) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        PushCallbackWrapper pushCallbackWrapper = (PushCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(pushCallback, PushCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(activity2, "activity");
        l.d(pushType, "pushType");
        if (!com.bytedance.android.live.uikit.a.a.a.j()) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new kotlin.m("暂未支持"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        if (!((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().d()) {
            if (pushCallbackWrapper != null) {
                pushCallbackWrapper.onFailed((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("未登录或未授权"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            }
            return;
        }
        if (a(pushType) && (!l.a(this.c, ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().b()))) {
            this.b = 1;
        }
        if (!a(pushType) || this.b <= 3) {
            TobArgsHelper.a.a(bundle);
            l.b(((PushApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(PushApi.class), PushApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).queryRecommend(pushType.getValue(), ay.a(false)).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(this, pushCallbackWrapper, needShow, bundle, pushType, activity2, pushUIConfig), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new f(pushCallbackWrapper), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), "LiveClient.get().getServ…Failed(it)\n            })");
        } else if (pushCallbackWrapper != null) {
            pushCallbackWrapper.onFailed((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("展示的次数超出最大限制"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public void requestPush(PushCallbackWrapper pushCallback) {
        PushCallbackWrapper pushCallbackWrapper = (PushCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(pushCallback, PushCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String valueOf = String.valueOf(iHostContext != null ? Integer.valueOf(iHostContext.appId()) : null);
        SettingKey settingKey = LiveConfigSettingKeys.CUSTOM_INSITE_PUSH_APPID_WHITELIST;
        l.b(settingKey, "LiveConfigSettingKeys.CU…SITE_PUSH_APPID_WHITELIST");
        if (((List) ZeusTransformUtils.preCheckCast(settingKey.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).contains(valueOf)) {
            l.b(((PushApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(PushApi.class), PushApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).queryRecommend(1, ay.a(true)).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(this, pushCallbackWrapper), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new d(pushCallbackWrapper), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), "LiveClient.get().getServ…Failed(it)\n            })");
        } else if (pushCallbackWrapper != null) {
            pushCallbackWrapper.onFailed((Throwable) ZeusTransformUtils.preCheckCast(new SecurityException("Not allowed to use this feature"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public void enterRoom(Context context, PushDataWrapper pushData) {
        ILiveProviderWrapper liveProvider;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(context2, "context");
        if (pushData != null) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(pushData.getOpenRoomId(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (charSequence == null || charSequence.length() == 0) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException(), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService == null || (liveProvider = liveService.getLiveProvider()) == null) {
                return;
            }
            String openRoomId = pushData.getOpenRoomId();
            Bundle bundle = new Bundle();
            bundle.putInt(ILiveRoomPlayFragment.EXTRA_ENTER_FROM_PUSH, 1);
            bundle.putString("anchor_id", pushData.getAnchorOpenId());
            bundle.putString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, pushData.getRequestId());
            Bundle bundle2 = new Bundle();
            bundle2.putString("enter_from_merge", "inner_push");
            bundle2.putString("enter_method", "live_3rd");
            bundle2.putString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, pushData.getRequestId());
            bundle2.putString("anchor_id", pushData.getAnchorOpenId());
            bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
            liveProvider.startLive(context2, 15, openRoomId, bundle);
            long j = (Long) ZeusTransformUtils.preCheckCast(this.d.get(pushData.getOpenRoomId()), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (j == null) {
                j = 0L;
            }
            pushData.setRoomId(j);
            PushView.a.a(PushView.a, pushData, new ILivePushWrapper.ClickTypeWrapper("live"), null, 4, null);
            pushData.setRoomId(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PushDataWrapper a(String str) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (charSequence == null || charSequence.length() == 0) {
            return null;
        }
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("data");
            if (optJSONObject == null) {
                return null;
            }
            PushDataWrapper pushDataWrapper = new PushDataWrapper();
            pushDataWrapper.setAvatar(optJSONObject.optString("avatar"));
            pushDataWrapper.setNickName(optJSONObject.optString("nickname"));
            pushDataWrapper.setInfoText(optJSONObject.optString(FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL));
            pushDataWrapper.setAnchorOpenId(optJSONObject.optString("anchor_open_id"));
            pushDataWrapper.setOpenRoomId(optJSONObject.optString("open_room_id"));
            pushDataWrapper.setRoomId(Long.valueOf(optJSONObject.optLong(IPerformanceManager.Params.room_id)));
            pushDataWrapper.setRequestId(optJSONObject.optString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID));
            pushDataWrapper.setLogPb(optJSONObject.optString(ILiveRoomPlayFragment.EXTRA_ENTER_LOG_PB));
            return pushDataWrapper;
        } catch (JSONException e2) {
            j.b().b("livePush", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return null;
        }
    }

    public void dismiss() {
        a().a();
    }

    public boolean isShowing() {
        return a().b();
    }

    public void addPushInterceptor(PushInterceptorWrapper pushIntercept) {
        PushInterceptorWrapper pushInterceptorWrapper = (PushInterceptorWrapper) ZeusTransformUtils.wrapperContextForParams(pushIntercept, PushInterceptorWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(pushInterceptorWrapper, "pushIntercept");
        this.e.add(pushInterceptorWrapper);
    }

    public void removePushInterceptor(PushInterceptorWrapper pushIntercept) {
        PushInterceptorWrapper pushInterceptorWrapper = (PushInterceptorWrapper) ZeusTransformUtils.wrapperContextForParams(pushIntercept, PushInterceptorWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(pushInterceptorWrapper, "pushIntercept");
        this.e.remove(pushInterceptorWrapper);
    }

    public void reportShow(PushDataWrapper pushData) {
        l.d(pushData, "pushData");
        PushView.a.a(PushView.a, pushData, null, 2, null);
    }

    public void reportPushClick(PushDataWrapper pushData, ILivePushWrapper.ClickTypeWrapper clickType) {
        l.d(pushData, "pushData");
        l.d(clickType, "clickType");
        PushView.a.a(PushView.a, pushData, clickType, null, 4, null);
    }

    public void clickPush(PushDataWrapper pushData, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(pushData, "pushData");
        l.d(context2, "context");
        a().a(pushData, context2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(ILivePushWrapper.PushTypeWrapper pushTypeWrapper) {
        return l.a(pushTypeWrapper, new ILivePushWrapper.PushTypeWrapper(3)) || l.a(pushTypeWrapper, new ILivePushWrapper.PushTypeWrapper(2));
    }
}
