package com.bytedance.android.livesdk.gift.platform.business;

import android.content.Context;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: GiftInternalServiceImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010'\n\u0002\b\u0002\u0018\u0000 32\u00020\u0001:\u00013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u0016J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001eH\u0016J\u0010\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001eH\u0016J\u0014\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0!H\u0016J\n\u0010\"\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010#\u001a\u00020$H\u0016J\n\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010'\u001a\u00020\u001bH\u0016J\u0018\u0010(\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020,H\u0016J\b\u0010.\u001a\u00020\u001bH\u0016J\b\u0010/\u001a\u00020,H\u0016J,\u00100\u001a\u00020\u001b2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0015022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*H\u0002R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00150\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u00064"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/GiftInternalServiceImpl;", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftInternalService;", "giftViewModelManager", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "context", "Landroid/content/Context;", "(Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;Landroid/content/Context;)V", "getContext$livegift_impl_release", "()Landroid/content/Context;", "giftDialogInterceptors", "", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftDialogInterceptor;", "giftPluginMap", "", "Lcom/bytedance/android/livesdk/gift/platform/business/GiftPluginType;", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftPlugin;", "giftPluginViews", "Lcom/bytedance/android/livesdk/gift/platform/core/GiftPluginView;", "giftViewModelManagerRef", "Ljava/lang/ref/WeakReference;", "pluginFactoryMap", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftPlugin$IGiftPluginFactory;", "getPluginFactoryMap", "()Ljava/util/Map;", "setPluginFactoryMap", "(Ljava/util/Map;)V", "clearAll", "", "getContext", "getGiftDialogInterceptors", "", "getGiftPluginViews", "getGiftPlugins", "", "getGiftViewModelManager", "getSendScene", "", "getToUser", "Lcom/bytedance/android/live/base/model/user/User;", "hideGiftDialog", "initAllPlugin", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "isInLinkRoom", "", "isSendToOtherAnchor", "notifyPluginUnload", "preCheckSendGift", "registerPlugin", "entry", "", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftInternalServiceImpl implements IGiftInternalService {
    public static final a b = new a(null);
    private static final com.bytedance.android.livesdk.gift.platform.business.di.e i;

    @Inject
    public Map<GiftPluginType, IGiftPlugin.a> a;
    private final WeakReference<r> d;
    private final Map<GiftPluginType, IGiftPlugin> e;
    private final List<com.bytedance.android.livesdk.gift.platform.core.d> f;
    private final List<IGiftDialogInterceptor> g;
    private final Context h;

    public GiftInternalServiceImpl(r rVar, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(rVar, "giftViewModelManager");
        this.h = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.d = new WeakReference<>(rVar);
        this.e = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        this.f = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.g = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        i.a(this);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService
    public void a(Context context, com.bytedance.ies.sdk.widgets.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(aVar, "dataCenter");
        Map<GiftPluginType, IGiftPlugin.a> map = this.a;
        if (map == null) {
            l.c("pluginFactoryMap");
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(map.entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            a((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite"), context2, aVar);
        }
    }

    private final r j() {
        return (r) ZeusTransformUtils.preCheckCast(this.d.get(), r.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService
    public void a() {
        com.bytedance.android.livesdk.gift.util.a.a((GiftStateMachineConfig.b) ZeusTransformUtils.preCheckCast(new GiftStateMachineConfig.b.d(), GiftStateMachineConfig.b.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService
    public boolean b() {
        r j = j();
        if (j != null) {
            return j.a();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService
    public boolean c() {
        r j = j();
        if (j != null) {
            return j.p();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService
    public int d() {
        r j = j();
        if (j != null) {
            return j.n();
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a(Map.Entry<GiftPluginType, IGiftPlugin.a> entry, Context context, com.bytedance.ies.sdk.widgets.a aVar) {
        Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.wrapperContextForParams(entry, Map.Entry.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IGiftPlugin a2 = ((IGiftPlugin.a) ZeusTransformUtils.preCheckCast(entry2.getValue(), IGiftPlugin.a.class, "com.byted.broadcast.lite")).a(aVar, context2);
        a2.a(context2);
        this.e.put(entry2.getKey(), a2);
        if (a2.b() != null) {
            this.f.add(a2.b());
        }
        if (ZeusTransformUtils.instanceOf(a2, IGiftDialogInterceptor.class)) {
            this.g.add((IGiftDialogInterceptor) ZeusTransformUtils.preCheckCast(a2, IGiftDialogInterceptor.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService
    public Map<GiftPluginType, IGiftPlugin> e() {
        return this.e;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService
    public User f() {
        r j = j();
        if (j != null) {
            return j.f();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService
    public List<IGiftDialogInterceptor> g() {
        return this.g;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService
    public List<com.bytedance.android.livesdk.gift.platform.core.d> h() {
        return this.f;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService
    public void i() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.e.entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((IGiftPlugin) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), IGiftPlugin.class, "com.byted.broadcast.lite")).d();
        }
        this.e.clear();
        this.f.clear();
        this.d.clear();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftInternalService
    /* renamed from: getContext, reason: from getter */
    public Context getH() {
        return this.h;
    }

    /* compiled from: GiftInternalServiceImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/GiftInternalServiceImpl$Companion;", "", "()V", "diComponent", "Lcom/bytedance/android/livesdk/gift/platform/business/di/_GiftComponent;", "getDiComponent", "()Lcom/bytedance/android/livesdk/gift/platform/business/di/_GiftComponent;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    static {
        com.bytedance.android.livesdk.gift.platform.business.di.e a2 = com.bytedance.android.livesdk.gift.platform.business.di.a.a();
        l.b(a2, "Dagger_GiftComponent.create()");
        i = a2;
    }
}
