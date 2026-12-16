package com.ss.android.ugc.effectmanager.knadapt;

import com.ss.android.ugc.effectmanager.effect.b.f;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.listener.IFetchEffectListener;
import com.ss.ugc.effectplatform.listener.IUpdateTagListener;
import com.ss.ugc.effectplatform.model.EffectChannelResponse;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ListenerAdaptExt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¢\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u0004\u0018\u00010\u0003\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0005\u001a\u0014\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0001*\u0004\u0018\u00010\u0007\u001a\u0014\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0001*\u0004\u0018\u00010\t\u001a\u0014\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0001*\u0004\u0018\u00010\u000b\u001a\u0014\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0001*\u0004\u0018\u00010\f\u001a\u001a\u0010\u0000\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\u0001*\u0004\u0018\u00010\u000f\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0010*\u0004\u0018\u00010\u0011\u001a\u0014\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0001*\u0004\u0018\u00010\u0013\u001a\u0014\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0001*\u0004\u0018\u00010\u0015\u001a\u0014\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0001*\u0004\u0018\u00010\u0017\u001a\u0014\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0001*\u0004\u0018\u00010\u0019\u001a\u0014\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0001*\u0004\u0018\u00010\u001b\u001a\u0014\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u0004\u0018\u00010\u001c\u001a\u001a\u0010\u0000\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\r\u0018\u00010\u0001*\u0004\u0018\u00010\u001e\u001a\u0014\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0001*\u0004\u0018\u00010\u001f\u001a\u0014\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u0001*\u0004\u0018\u00010!\u001a\u0014\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u0001*\u0004\u0018\u00010#\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010$*\u0004\u0018\u00010%\u001a\n\u0010&\u001a\u00020'*\u00020(¨\u0006)"}, d2 = {"toKNListener", "Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;", "", "Lcom/ss/android/ugc/effectmanager/effect/listener/ICheckChannelListener;", "Lcom/ss/ugc/effectplatform/listener/IDownloadProviderEffectProgressListener;", "Lcom/ss/android/ugc/effectmanager/effect/listener/IDownloadProviderEffectListener;", "Lcom/ss/ugc/effectplatform/model/net/EffectListResponse;", "Lcom/ss/android/ugc/effectmanager/effect/listener/IEffectListResponseListener;", "Lcom/ss/ugc/effectplatform/model/CategoryPageModel;", "Lcom/ss/android/ugc/effectmanager/effect/listener/IFetchCategoryEffectListener;", "Lcom/ss/ugc/effectplatform/model/EffectChannelResponse;", "Lcom/ss/android/ugc/effectmanager/effect/listener/IFetchEffectChannelListener;", "Lcom/ss/android/ugc/effectmanager/effect/listener/IFetchEffectListByIdsListener;", "", "Lcom/ss/ugc/effectplatform/model/Effect;", "Lcom/ss/android/ugc/effectmanager/effect/listener/IFetchEffectListListener;", "Lcom/ss/ugc/effectplatform/listener/IFetchEffectListener;", "Lcom/ss/android/ugc/effectmanager/effect/listener/IFetchEffectListener;", "Lcom/ss/ugc/effectplatform/model/net/FetchFavoriteListResponse;", "Lcom/ss/android/ugc/effectmanager/effect/listener/IFetchFavoriteList;", "Lcom/ss/ugc/effectplatform/model/net/FetchHotEffectResponse;", "Lcom/ss/android/ugc/effectmanager/effect/listener/IFetchHotEffectListener;", "Lcom/ss/ugc/effectplatform/model/PanelInfoModel;", "Lcom/ss/android/ugc/effectmanager/effect/listener/IFetchPanelInfoListener;", "Lcom/ss/ugc/effectplatform/model/ProviderEffectModel;", "Lcom/ss/android/ugc/effectmanager/effect/listener/IFetchProviderEffect;", "Lcom/ss/ugc/effectplatform/model/ResourceListModel;", "Lcom/ss/android/ugc/effectmanager/effect/listener/IFetchResourceListener;", "Lcom/ss/android/ugc/effectmanager/effect/listener/IIsTagNeedUpdatedListener;", "", "Lcom/ss/android/ugc/effectmanager/effect/listener/IModFavoriteList;", "Lcom/ss/android/ugc/effectmanager/effect/listener/IScanQRCodeListener;", "Lcom/ss/ugc/effectplatform/model/net/SearchEffectResponse;", "Lcom/ss/android/ugc/effectmanager/effect/listener/ISearchEffectListener;", "Lcom/ss/ugc/effectplatform/model/net/SearchEffectResponseV2;", "Lcom/ss/android/ugc/effectmanager/effect/listener/ISearchEffectListenerV2;", "Lcom/ss/ugc/effectplatform/listener/IUpdateTagListener;", "Lcom/ss/android/ugc/effectmanager/effect/listener/IUpdateTagListener;", "toOldExceptionResult", "Lcom/ss/android/ugc/effectmanager/common/task/ExceptionResult;", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "effectmanager_release"}, k = 2, mv = {1, 1, 15})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class e {

    /* compiled from: ListenerAdaptExt.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\"\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"com/ss/android/ugc/effectmanager/knadapt/ListenerAdaptExtKt$toKNListener$1", "Lcom/ss/ugc/effectplatform/listener/IFetchEffectListener;", "oldEffect", "Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "onFail", "", "failedResult", "Lcom/ss/ugc/effectplatform/model/Effect;", "exception", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onProgress", "effect", "progress", "", "contentLength", "", "onStart", "onSuccess", "response", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a implements IFetchEffectListener {
        final /* synthetic */ com.ss.android.ugc.effectmanager.effect.b.d a;
        private Effect b;

        a(com.ss.android.ugc.effectmanager.effect.b.d dVar) {
            this.a = (com.ss.android.ugc.effectmanager.effect.b.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.android.ugc.effectmanager.effect.b.d.class, "com.byted.broadcast.lite");
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(com.ss.ugc.effectplatform.model.Effect effect) {
            b((com.ss.ugc.effectplatform.model.Effect) ZeusTransformUtils.preCheckCast(effect, com.ss.ugc.effectplatform.model.Effect.class, "com.byted.broadcast.lite"));
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(com.ss.ugc.effectplatform.model.Effect effect, ExceptionResult exceptionResult) {
            a2((com.ss.ugc.effectplatform.model.Effect) ZeusTransformUtils.preCheckCast(effect, com.ss.ugc.effectplatform.model.Effect.class, "com.byted.broadcast.lite"), exceptionResult);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.ss.ugc.effectplatform.listener.IFetchEffectListener
        public void a(com.ss.ugc.effectplatform.model.Effect effect) {
            if (this.b == null) {
                this.b = new Effect(effect);
            }
            this.a.b(this.b);
        }

        @Override // com.ss.ugc.effectplatform.listener.IFetchEffectListener
        public void a(com.ss.ugc.effectplatform.model.Effect effect, int i, long j) {
            if (this.b == null) {
                this.b = new Effect(effect);
            }
            if (ZeusTransformUtils.instanceOf(this.a, com.ss.android.ugc.effectmanager.effect.b.b.class)) {
                ((com.ss.android.ugc.effectmanager.effect.b.b) ZeusTransformUtils.preCheckCast(this.a, com.ss.android.ugc.effectmanager.effect.b.b.class, "com.byted.broadcast.lite")).a(this.b, i, j);
            }
        }

        public void b(com.ss.ugc.effectplatform.model.Effect effect) {
            if (this.b == null) {
                this.b = new Effect(effect);
            }
            this.a.a(this.b);
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(com.ss.ugc.effectplatform.model.Effect effect, ExceptionResult exception) {
            l.d(exception, "exception");
            if (this.b == null) {
                this.b = new Effect(effect);
            }
            this.a.a(this.b, e.a(exception));
        }
    }

    public static final IFetchEffectListener a(com.ss.android.ugc.effectmanager.effect.b.d dVar) {
        com.ss.android.ugc.effectmanager.effect.b.d dVar2 = (com.ss.android.ugc.effectmanager.effect.b.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.android.ugc.effectmanager.effect.b.d.class, "com.byted.broadcast.lite");
        if (dVar2 != null) {
            return (IFetchEffectListener) ZeusTransformUtils.preCheckCast(new a(dVar2), IFetchEffectListener.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    /* compiled from: ListenerAdaptExt.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/ss/android/ugc/effectmanager/knadapt/ListenerAdaptExtKt$toKNListener$2", "Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;", "Lcom/ss/ugc/effectplatform/model/EffectChannelResponse;", "onFail", "", "failedResult", "exception", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onSuccess", "response", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b implements IEffectPlatformBaseListener<EffectChannelResponse> {
        final /* synthetic */ com.ss.android.ugc.effectmanager.effect.b.c a;

        b(com.ss.android.ugc.effectmanager.effect.b.c cVar) {
            this.a = (com.ss.android.ugc.effectmanager.effect.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.ss.android.ugc.effectmanager.effect.b.c.class, "com.byted.broadcast.lite");
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(EffectChannelResponse effectChannelResponse) {
            a2((EffectChannelResponse) ZeusTransformUtils.preCheckCast(effectChannelResponse, EffectChannelResponse.class, "com.byted.broadcast.lite"));
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(EffectChannelResponse effectChannelResponse, ExceptionResult exceptionResult) {
            a2((EffectChannelResponse) ZeusTransformUtils.preCheckCast(effectChannelResponse, EffectChannelResponse.class, "com.byted.broadcast.lite"), exceptionResult);
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(EffectChannelResponse response) {
            l.d(response, "response");
            this.a.a((com.ss.android.ugc.effectmanager.effect.b.c) new com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse(response));
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(EffectChannelResponse effectChannelResponse, ExceptionResult exception) {
            l.d(exception, "exception");
            this.a.a(e.a(exception));
        }
    }

    public static final IEffectPlatformBaseListener<EffectChannelResponse> a(com.ss.android.ugc.effectmanager.effect.b.c cVar) {
        com.ss.android.ugc.effectmanager.effect.b.c cVar2 = (com.ss.android.ugc.effectmanager.effect.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.ss.android.ugc.effectmanager.effect.b.c.class, "com.byted.broadcast.lite");
        if (cVar2 != null) {
            return (IEffectPlatformBaseListener) ZeusTransformUtils.preCheckCast(new b(cVar2), IEffectPlatformBaseListener.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    /* compiled from: ListenerAdaptExt.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/ss/android/ugc/effectmanager/knadapt/ListenerAdaptExtKt$toKNListener$5", "Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;", "", "onFail", "", "failedResult", "exception", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "(Ljava/lang/Boolean;Lcom/ss/ugc/effectplatform/model/ExceptionResult;)V", "onSuccess", "response", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class c implements IEffectPlatformBaseListener<Boolean> {
        final /* synthetic */ com.ss.android.ugc.effectmanager.effect.b.a a;

        c(com.ss.android.ugc.effectmanager.effect.b.a aVar) {
            this.a = (com.ss.android.ugc.effectmanager.effect.b.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.android.ugc.effectmanager.effect.b.a.class, "com.byted.broadcast.lite");
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(Boolean bool) {
            a(((Boolean) ZeusTransformUtils.preCheckCast(bool, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(Boolean bool, ExceptionResult exceptionResult) {
            a2((Boolean) ZeusTransformUtils.preCheckCast(bool, Boolean.class, "com.byted.broadcast.lite"), exceptionResult);
        }

        public void a(boolean z) {
            this.a.a(z);
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(Boolean bool, ExceptionResult exception) {
            l.d(exception, "exception");
            this.a.a(e.a(exception));
        }
    }

    public static final IEffectPlatformBaseListener<Boolean> a(com.ss.android.ugc.effectmanager.effect.b.a aVar) {
        com.ss.android.ugc.effectmanager.effect.b.a aVar2 = (com.ss.android.ugc.effectmanager.effect.b.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.android.ugc.effectmanager.effect.b.a.class, "com.byted.broadcast.lite");
        if (aVar2 != null) {
            return (IEffectPlatformBaseListener) ZeusTransformUtils.preCheckCast(new c(aVar2), IEffectPlatformBaseListener.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    /* compiled from: ListenerAdaptExt.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/ss/android/ugc/effectmanager/knadapt/ListenerAdaptExtKt$toKNListener$8", "Lcom/ss/ugc/effectplatform/listener/IUpdateTagListener;", "onFinally", "", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class d implements IUpdateTagListener {
        final /* synthetic */ f a;

        d(f fVar) {
            this.a = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, "com.byted.broadcast.lite");
        }

        @Override // com.ss.ugc.effectplatform.listener.IUpdateTagListener
        public void a() {
            this.a.a();
        }
    }

    public static final IUpdateTagListener a(f fVar) {
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, "com.byted.broadcast.lite");
        if (fVar2 != null) {
            return (IUpdateTagListener) ZeusTransformUtils.preCheckCast(new d(fVar2), IUpdateTagListener.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    /* compiled from: ListenerAdaptExt.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/ss/android/ugc/effectmanager/knadapt/ListenerAdaptExtKt$toKNListener$9", "Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;", "", "onFail", "", "failedResult", "exception", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "(Ljava/lang/Boolean;Lcom/ss/ugc/effectplatform/model/ExceptionResult;)V", "onSuccess", "response", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.android.ugc.effectmanager.a.e$e, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class C0016e implements IEffectPlatformBaseListener<Boolean> {
        final /* synthetic */ com.ss.android.ugc.effectmanager.effect.b.e a;

        C0016e(com.ss.android.ugc.effectmanager.effect.b.e eVar) {
            this.a = (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite");
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(Boolean bool) {
            a(((Boolean) ZeusTransformUtils.preCheckCast(bool, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(Boolean bool, ExceptionResult exceptionResult) {
            a2((Boolean) ZeusTransformUtils.preCheckCast(bool, Boolean.class, "com.byted.broadcast.lite"), exceptionResult);
        }

        public void a(boolean z) {
            if (z) {
                this.a.b();
            } else {
                this.a.a();
            }
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(Boolean bool, ExceptionResult exception) {
            l.d(exception, "exception");
            this.a.a();
        }
    }

    public static final IEffectPlatformBaseListener<Boolean> a(com.ss.android.ugc.effectmanager.effect.b.e eVar) {
        com.ss.android.ugc.effectmanager.effect.b.e eVar2 = (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite");
        if (eVar2 != null) {
            return (IEffectPlatformBaseListener) ZeusTransformUtils.preCheckCast(new C0016e(eVar2), IEffectPlatformBaseListener.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public static final com.ss.android.ugc.effectmanager.common.task.a a(ExceptionResult toOldExceptionResult) {
        l.d(toOldExceptionResult, "$this$toOldExceptionResult");
        com.ss.android.ugc.effectmanager.common.task.a aVar = new com.ss.android.ugc.effectmanager.common.task.a(toOldExceptionResult.getA(), toOldExceptionResult.getC());
        aVar.a(toOldExceptionResult.getB());
        return aVar;
    }
}
