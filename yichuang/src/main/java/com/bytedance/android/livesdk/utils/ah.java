package com.bytedance.android.livesdk.utils;

import android.content.Context;
import android.graphics.Bitmap;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.OnCompositionLoadedListener;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.SingleSubject;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: LiveAssetUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u001a\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00012\u0006\u0010\t\u001a\u00020\u0002\u001a\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\f\u001a\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012\u001a\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00012\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0016\u001a\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u0002¨\u0006\u0019"}, d2 = {"downloadAssets", "Lio/reactivex/Single;", "", "assetId", "", "occasion", "", "downloadImage", "Landroid/graphics/Bitmap;", "url", "lazyAssetRoot", "getAssetId", "Lkotlin/Function0;", "loadLottieComposition", "Lcom/airbnb/lottie/LottieComposition;", "context", "Landroid/content/Context;", "entity", "Lcom/bytedance/android/livesdk/liveres/LocalLottieResourceEntity;", "loadLottieResourceEntity", "assetRoot", "res", "Lcom/bytedance/android/livesdk/utils/LottieResourceModel;", "prefetchImage", "", "livesdk_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ah {
    public static final Single<String> a(long j, int i) {
        if (com.bytedance.android.live.m.e.a(IGiftService.class) == null) {
            Single<String> error = Single.error((Throwable) ZeusTransformUtils.preCheckCast(new Exception("asset not available, id=" + j), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            kotlin.jvm.internal.l.b(error, "Single.error(Exception(\"…available, id=$assetId\"))");
            return error;
        }
        com.bytedance.android.livesdk.log.j.b().a("ttlive_gift", "downloadAssets id=" + j);
        IService a2 = com.bytedance.android.live.m.e.a(IGiftService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IGiftService::class.java)");
        com.bytedance.android.livesdk.gift.platform.business.effect.assets.f assetsManager = ((IGiftService) ZeusTransformUtils.preCheckCast(a2, IGiftService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAssetsManager();
        if (assetsManager.c(j) == null) {
            Single<String> error2 = Single.error((Throwable) ZeusTransformUtils.preCheckCast(new Exception("asset not available, id=" + j), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            kotlin.jvm.internal.l.b(error2, "Single.error(Exception(\"…available, id=$assetId\"))");
            return error2;
        }
        SingleSubject create = SingleSubject.create();
        kotlin.jvm.internal.l.b(create, "SingleSubject.create<String>()");
        Single.fromCallable((Callable) ZeusTransformUtils.preCheckCast(new a(assetsManager, j, new b(create), i), Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribeOn(AndroidSchedulers.mainThread()).subscribe();
        return (Single) ZeusTransformUtils.preCheckCast(create, Single.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: LiveAssetUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/livesdk/utils/LiveAssetUtilsKt$downloadAssets$callback$1", "Lcom/bytedance/android/livesdk/gift/platform/business/effect/assets/SimpleGetResourceResult;", "onCancel", "", "resourceId", "", "onFailed", "t", "", "onResult", "path", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends com.bytedance.android.livesdk.gift.platform.business.effect.assets.g {
        final /* synthetic */ SingleSubject a;

        b(SingleSubject singleSubject) {
            this.a = singleSubject;
        }

        public void a(long j, String str) {
            if (str != null) {
                this.a.onSuccess(str);
                return;
            }
            this.a.onError((Throwable) ZeusTransformUtils.preCheckCast(new Exception("result path is null, id=" + j), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(long j) {
            this.a.onError((Throwable) ZeusTransformUtils.preCheckCast(new Exception("operation canceled, id=" + j), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(Throwable th) {
            SingleSubject singleSubject = this.a;
            if (th == null) {
                th = (Throwable) ZeusTransformUtils.preCheckCast(new Exception("unknown exception in AssetsManager"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            singleSubject.onError(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: LiveAssetUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "call"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a<V, T> implements Callable<T> {
        final /* synthetic */ com.bytedance.android.livesdk.gift.platform.business.effect.assets.f a;
        final /* synthetic */ long b;
        final /* synthetic */ b c;
        final /* synthetic */ int d;

        a(com.bytedance.android.livesdk.gift.platform.business.effect.assets.f fVar, long j, b bVar, int i) {
            this.a = (com.bytedance.android.livesdk.gift.platform.business.effect.assets.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.livesdk.gift.platform.business.effect.assets.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = j;
            this.c = bVar;
            this.d = i;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            call();
            return kotlin.ab.a;
        }

        @Override // java.util.concurrent.Callable
        public final void call() {
            this.a.a(this.b, (com.bytedance.android.livesdk.gift.platform.business.effect.assets.e) ZeusTransformUtils.preCheckCast(this.c, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.d);
        }
    }

    public static final Single<String> a(Function0<Long> function0) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(function02, "getAssetId");
        Single<String> create = Single.create((SingleOnSubscribe) ZeusTransformUtils.preCheckCast(new d(new AtomicReference(), function02), SingleOnSubscribe.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        kotlin.jvm.internal.l.b(create, "Single.create { emitter …cess(cur)\n        }\n    }");
        return create;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveAssetUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "emitter", "Lio/reactivex/SingleEmitter;", "", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d<T> implements SingleOnSubscribe<T> {
        final /* synthetic */ AtomicReference a;
        final /* synthetic */ Function0 b;

        d(AtomicReference atomicReference, Function0 function0) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = atomicReference;
            this.b = function02;
        }

        public final void subscribe(SingleEmitter<String> singleEmitter) {
            String b;
            SingleEmitter singleEmitter2 = (SingleEmitter) ZeusTransformUtils.wrapperContextForParams(singleEmitter, SingleEmitter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.d(singleEmitter2, "emitter");
            String str = (String) ZeusTransformUtils.preCheckCast(this.a.get(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str == null) {
                if (com.bytedance.android.live.m.e.a(IGiftService.class) == null) {
                    return;
                }
                IService a = com.bytedance.android.live.m.e.a(IGiftService.class);
                kotlin.jvm.internal.l.b(a, "ServiceManager.getServic…IGiftService::class.java)");
                com.bytedance.android.livesdk.gift.platform.business.effect.assets.f assetsManager = ((IGiftService) ZeusTransformUtils.preCheckCast(a, IGiftService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAssetsManager();
                long longValue = ((Number) ZeusTransformUtils.preCheckCast(this.b.invoke(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
                if (assetsManager.a(longValue) && (b = assetsManager.b(longValue)) != null) {
                    com.bytedance.android.livesdk.log.j.b().a("ttlive_gift", "assets already present, id=" + longValue + ", path=" + b);
                    singleEmitter2.onSuccess(b);
                    return;
                }
                kotlin.jvm.internal.l.b(ah.a(longValue, 4).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<String>(this, longValue, singleEmitter2) { // from class: com.bytedance.android.livesdk.utils.ah.d.1
                    final /* synthetic */ d a;
                    final /* synthetic */ long b;
                    final /* synthetic */ SingleEmitter c;

                    {
                        SingleEmitter singleEmitter3 = (SingleEmitter) ZeusTransformUtils.wrapperContextForParams(singleEmitter2, SingleEmitter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.a = this;
                        this.c = singleEmitter3;
                    }

                    public /* synthetic */ void accept(Object obj) {
                        a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }

                    public final void a(String str2) {
                        com.bytedance.android.livesdk.log.j.b().a("ttlive_gift", "assets downloaded, id=" + this.b + ", path=" + str2);
                        this.a.a.compareAndSet(null, str2);
                        this.c.onSuccess(str2);
                    }
                }, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>(singleEmitter2, longValue) { // from class: com.bytedance.android.livesdk.utils.ah.d.2
                    final /* synthetic */ SingleEmitter a;
                    final /* synthetic */ long b;

                    {
                        this.a = (SingleEmitter) ZeusTransformUtils.wrapperContextForParams(singleEmitter2, SingleEmitter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.b = longValue;
                    }

                    public /* synthetic */ void accept(Object obj) {
                        a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }

                    public final void a(Throwable th) {
                        this.a.tryOnError((Throwable) ZeusTransformUtils.preCheckCast(new Exception("failed to download assets, id=" + this.b, th), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }
                }, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), "downloadAssets(assetId, …etId\", t))\n            })");
                return;
            }
            singleEmitter2.onSuccess(str);
        }
    }

    public static final Single<com.bytedance.android.livesdk.t.b> a(String str, LottieResourceModel lottieResourceModel) {
        LottieResourceModel lottieResourceModel2 = (LottieResourceModel) ZeusTransformUtils.wrapperContextForParams(lottieResourceModel, LottieResourceModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(str, "assetRoot");
        kotlin.jvm.internal.l.d(lottieResourceModel2, "res");
        Single<com.bytedance.android.livesdk.t.b> subscribeOn = Single.create((SingleOnSubscribe) ZeusTransformUtils.preCheckCast(new f(str, lottieResourceModel2), SingleOnSubscribe.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribeOn(Schedulers.io());
        kotlin.jvm.internal.l.b(subscribeOn, "Single.create<LocalLotti…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    /* compiled from: LiveAssetUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "emitter", "Lio/reactivex/SingleEmitter;", "Lcom/bytedance/android/livesdk/liveres/LocalLottieResourceEntity;", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class f<T> implements SingleOnSubscribe<T> {
        final /* synthetic */ String a;
        final /* synthetic */ LottieResourceModel b;

        f(String str, LottieResourceModel lottieResourceModel) {
            LottieResourceModel lottieResourceModel2 = (LottieResourceModel) ZeusTransformUtils.wrapperContextForParams(lottieResourceModel, LottieResourceModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = str;
            this.b = lottieResourceModel2;
        }

        public final void subscribe(SingleEmitter<com.bytedance.android.livesdk.t.b> singleEmitter) {
            SingleEmitter singleEmitter2 = (SingleEmitter) ZeusTransformUtils.wrapperContextForParams(singleEmitter, SingleEmitter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.d(singleEmitter2, "emitter");
            try {
                Object a = com.bytedance.android.livesdk.t.a.a(this.a + this.b.a(), this.b.b());
                if (!ZeusTransformUtils.instanceOf(a, com.bytedance.android.livesdk.t.b.class)) {
                    a = null;
                }
                com.bytedance.android.livesdk.t.b bVar = (com.bytedance.android.livesdk.t.b) ZeusTransformUtils.preCheckCast(a, com.bytedance.android.livesdk.t.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (bVar != null) {
                    singleEmitter2.onSuccess(bVar);
                } else {
                    singleEmitter2.tryOnError((Throwable) ZeusTransformUtils.preCheckCast(new Exception("lottie resource entity is null"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            } catch (Throwable th) {
                singleEmitter2.tryOnError(th);
            }
        }
    }

    /* compiled from: LiveAssetUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "emitter", "Lio/reactivex/SingleEmitter;", "Lcom/airbnb/lottie/LottieComposition;", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class e<T> implements SingleOnSubscribe<T> {
        final /* synthetic */ Context a;
        final /* synthetic */ com.bytedance.android.livesdk.t.b b;

        e(Context context, com.bytedance.android.livesdk.t.b bVar) {
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = bVar;
        }

        public final void subscribe(SingleEmitter<LottieComposition> singleEmitter) {
            SingleEmitter singleEmitter2 = (SingleEmitter) ZeusTransformUtils.wrapperContextForParams(singleEmitter, SingleEmitter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.d(singleEmitter2, "emitter");
            ((com.bytedance.android.livesdk.livebuild.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.livebuild.a.a(com.bytedance.android.livesdk.livebuild.c.class), com.bytedance.android.livesdk.livebuild.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.a, this.b.c, (OnCompositionLoadedListener) ZeusTransformUtils.preCheckCast(new OnCompositionLoadedListener(singleEmitter2) { // from class: com.bytedance.android.livesdk.utils.ah.e.1
                final /* synthetic */ SingleEmitter a;

                {
                    this.a = (SingleEmitter) ZeusTransformUtils.wrapperContextForParams(singleEmitter2, SingleEmitter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }

                public final void onCompositionLoaded(LottieComposition lottieComposition) {
                    if (lottieComposition != null) {
                        this.a.onSuccess(lottieComposition);
                    } else {
                        this.a.tryOnError((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("lottie composition is null"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }
                }
            }, OnCompositionLoadedListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public static final Single<LottieComposition> a(Context context, com.bytedance.android.livesdk.t.b bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(bVar, "entity");
        Single<LottieComposition> subscribeOn = Single.create((SingleOnSubscribe) ZeusTransformUtils.preCheckCast(new e(context2, bVar), SingleOnSubscribe.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribeOn(Schedulers.io());
        kotlin.jvm.internal.l.b(subscribeOn, "Single.create<LottieComp…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    /* compiled from: LiveAssetUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "emitter", "Lio/reactivex/SingleEmitter;", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c<T> implements SingleOnSubscribe<T> {
        final /* synthetic */ String a;

        c(String str) {
            this.a = str;
        }

        public final void subscribe(SingleEmitter<Bitmap> singleEmitter) {
            SingleEmitter singleEmitter2 = (SingleEmitter) ZeusTransformUtils.wrapperContextForParams(singleEmitter, SingleEmitter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.d(singleEmitter2, "emitter");
            com.bytedance.android.live.core.utils.x.a(this.a, 0, 0, (z.b) ZeusTransformUtils.preCheckCast(new z.b(this, singleEmitter2) { // from class: com.bytedance.android.livesdk.utils.ah.c.1
                final /* synthetic */ c a;
                final /* synthetic */ SingleEmitter b;

                {
                    SingleEmitter singleEmitter3 = (SingleEmitter) ZeusTransformUtils.wrapperContextForParams(singleEmitter2, SingleEmitter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.a = this;
                    this.b = singleEmitter3;
                }

                public void a(Bitmap bitmap) {
                    if (bitmap != null) {
                        this.b.onSuccess(bitmap);
                        return;
                    }
                    this.b.tryOnError((Throwable) ZeusTransformUtils.preCheckCast(new Exception("bitmap is null, url=" + this.a.a), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }

                public void a(Exception exc) {
                    if (exc != null) {
                        this.b.tryOnError((Throwable) ZeusTransformUtils.preCheckCast(exc, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                        return;
                    }
                    this.b.tryOnError((Throwable) ZeusTransformUtils.preCheckCast(new Exception("unknown error while loading bitmap, url=" + this.a.a), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }, z.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public static final Single<Bitmap> a(String str) {
        kotlin.jvm.internal.l.d(str, "url");
        Single<Bitmap> subscribeOn = Single.create((SingleOnSubscribe) ZeusTransformUtils.preCheckCast(new c(str), SingleOnSubscribe.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribeOn(Schedulers.io());
        kotlin.jvm.internal.l.b(subscribeOn, "Single.create<Bitmap> { …scribeOn(Schedulers.io())");
        return subscribeOn;
    }
}
