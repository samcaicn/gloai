package com.bytedance.android.live.saas.middleware;

import com.bytedance.android.live.saas.middleware.di.Dagger_BDComponent;
import com.bytedance.android.live.saas.middleware.di._BDComponent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;

/* compiled from: BDLiveSdkHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fJ3\u0010\r\u001a\u00020\f\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u000f\u001a\u0002H\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016R)\u0010\u0003\u001a\r\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u00060\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/BDLiveSdkHelper;", "", "()V", "providers", "", "Lcom/bytedance/android/live/saas/middleware/IBDLiveSdkInit;", "Lkotlin/jvm/JvmSuppressWildcards;", "getProviders", "()Ljava/util/Set;", "setProviders", "(Ljava/util/Set;)V", "doInitTask", "", "initialize", "T", "context", "sdkConfig", "Lcom/bytedance/android/live/saas/middleware/BDLiveSdkConfig;", "appInfo", "Lcom/bytedance/android/live/saas/middleware/IAppInfo;", "async", "", "(Ljava/lang/Object;Lcom/bytedance/android/live/saas/middleware/BDLiveSdkConfig;Lcom/bytedance/android/live/saas/middleware/IAppInfo;Z)V", "Companion", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BDLiveSdkHelper {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final _BDComponent diComponent;
    private static final g inst$delegate;

    @Inject
    public Set<IBDLiveSdkInit> providers;

    public static final BDLiveSdkHelper getInst() {
        return INSTANCE.getInst();
    }

    private BDLiveSdkHelper() {
        diComponent.inject(this);
    }

    public /* synthetic */ BDLiveSdkHelper(kotlin.jvm.internal.g gVar) {
        this();
    }

    /* compiled from: BDLiveSdkHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R!\u0010\u0007\u001a\u00020\b8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/BDLiveSdkHelper$Companion;", "", "()V", "diComponent", "Lcom/bytedance/android/live/saas/middleware/di/_BDComponent;", "getDiComponent", "()Lcom/bytedance/android/live/saas/middleware/di/_BDComponent;", "inst", "Lcom/bytedance/android/live/saas/middleware/BDLiveSdkHelper;", "inst$annotations", "getInst", "()Lcom/bytedance/android/live/saas/middleware/BDLiveSdkHelper;", "inst$delegate", "Lkotlin/Lazy;", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void inst$annotations() {
        }

        public final BDLiveSdkHelper getInst() {
            g gVar = BDLiveSdkHelper.inst$delegate;
            Companion companion = BDLiveSdkHelper.INSTANCE;
            return (BDLiveSdkHelper) ZeusTransformUtils.preCheckCast(gVar.a(), BDLiveSdkHelper.class, "com.byted.broadcast.lite");
        }

        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final _BDComponent getDiComponent() {
            return BDLiveSdkHelper.diComponent;
        }
    }

    static {
        _BDComponent create = Dagger_BDComponent.create();
        l.b(create, "Dagger_BDComponent.create()");
        diComponent = create;
        inst$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(BDLiveSdkHelper$Companion$inst$2.INSTANCE, Function0.class, "com.byted.broadcast.lite"));
    }

    public final Set<IBDLiveSdkInit> getProviders() {
        Set<IBDLiveSdkInit> set = this.providers;
        if (set == null) {
            l.c("providers");
        }
        return set;
    }

    public final void setProviders(Set<IBDLiveSdkInit> set) {
        Set<IBDLiveSdkInit> set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        l.d(set2, "<set-?>");
        this.providers = set2;
    }

    public static /* synthetic */ void initialize$default(BDLiveSdkHelper bDLiveSdkHelper, Object obj, BDLiveSdkConfig bDLiveSdkConfig, IAppInfo iAppInfo, boolean z, int i, Object obj2) {
        IAppInfo iAppInfo2 = (IAppInfo) ZeusTransformUtils.wrapperContextForParams(iAppInfo, IAppInfo.class, "com.byted.broadcast.lite");
        if ((i & 8) != 0) {
            z = false;
        }
        bDLiveSdkHelper.initialize(obj, bDLiveSdkConfig, iAppInfo2, z);
    }

    public final <T> void initialize(T context, BDLiveSdkConfig sdkConfig, IAppInfo appInfo, boolean async) {
        IAppInfo iAppInfo = (IAppInfo) ZeusTransformUtils.wrapperContextForParams(appInfo, IAppInfo.class, "com.byted.broadcast.lite");
        l.d(sdkConfig, "sdkConfig");
        l.d(iAppInfo, "appInfo");
        Set<IBDLiveSdkInit> set = this.providers;
        if (set == null) {
            l.c("providers");
        }
        IBDLiveSdkInit iBDLiveSdkInit = (IBDLiveSdkInit) ZeusTransformUtils.preCheckCast(s.d((Iterable) ZeusTransformUtils.preCheckCast(set, Iterable.class, "com.byted.broadcast.lite")), IBDLiveSdkInit.class, "com.byted.broadcast.lite");
        if (iBDLiveSdkInit == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("inhouse use AppContext, tob use Context"), Throwable.class, "com.byted.broadcast.lite"));
        }
        iBDLiveSdkInit.initialize(context, sdkConfig, iAppInfo, async);
    }

    public final void doInitTask() {
        BDLiveSdk.doInitTask();
    }
}
