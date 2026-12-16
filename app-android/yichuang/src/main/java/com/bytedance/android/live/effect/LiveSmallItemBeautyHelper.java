package com.bytedance.android.live.effect;

import android.os.Looper;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.effect.api.ILiveComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.live.effect.api.i;
import com.bytedance.android.live.effect.base.EffectEnterContext;
import com.bytedance.android.live.effect.monitor.LiveComposerMonitor;
import com.bytedance.android.live.effect.utils.EffectLogHelper;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LiveSmallItemBeautyHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 '2\u00020\u0001:\u0003'()B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u0005J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014J\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006J \u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010J*\u0010\u001c\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0007J \u0010!\u001a\u00020\u000b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00180\u00142\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u001dJ\u0006\u0010#\u001a\u00020\u000bJ\u000e\u0010$\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tJ$\u0010%\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\tH\u0007J\u0010\u0010&\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0005H\u0007R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0004j\b\u0012\u0004\u0012\u00020\t`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/bytedance/android/live/effect/LiveSmallItemBeautyHelper;", "", "()V", "beautyDefaultSelectedStickerList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "Lkotlin/collections/ArrayList;", "beautyStickerList", "downloadCallbackList", "Lcom/bytedance/android/live/effect/LiveSmallItemBeautyHelper$LiveBeautyDownloadCallback;", "addDownloadCallback", "", "callback", "composerConfigForTag", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker$ComposerConfig;", "tag", "", "findBeautyForSticker", "sticker", "getBeautyDefaultSelectedSticks", "", "getBeautyStickerList", "handleSmallItemBeautyEffect", "effect", "Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "immediateAdd", "", "parentResId", "loadSmallItemBeautyData", "Lcom/bytedance/android/live/effect/LiveSmallItemBeautyHelper$LiveBeautyLoadCallback;", "panel", "enterContext", "Lcom/bytedance/android/live/effect/base/EffectEnterContext;", "loadSmallItemBeautySuccess", "list", "release", "removeDownloadCallback", "tryDownloadSticker", "updateLocalTagValue", "Companion", "LiveBeautyDownloadCallback", "LiveBeautyLoadCallback", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveSmallItemBeautyHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4003a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList<Sticker> f4004b = new ArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList<Sticker> f4005c = new ArrayList<>();
    private final ArrayList<b> d = new ArrayList<>();

    /* compiled from: LiveSmallItemBeautyHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/effect/LiveSmallItemBeautyHelper$LiveBeautyDownloadCallback;", "", "onError", "", "onSuccess", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a();

        void a(Sticker sticker);
    }

    /* compiled from: LiveSmallItemBeautyHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/effect/LiveSmallItemBeautyHelper$LiveBeautyLoadCallback;", "", "onError", "", "onSuccess", "stickerList", "", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.i$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface c {
        void a();

        void a(List<Sticker> list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSmallItemBeautyHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"notifyDownloadResultUiThread", "", "callback", "Lcom/bytedance/android/live/effect/LiveSmallItemBeautyHelper$LiveBeautyDownloadCallback;", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.i$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g extends m implements Function2<b, Sticker, ab> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f4019a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(boolean z) {
            super(2);
            this.f4019a = z;
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite"), (Sticker) ZeusTransformUtils.preCheckCast(obj2, Sticker.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(b bVar, Sticker sticker) {
            b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
            if (!this.f4019a) {
                AndroidSchedulers.mainThread().scheduleDirect((Runnable) ZeusTransformUtils.preCheckCast(new Runnable(sticker, bVar2) { // from class: com.bytedance.android.live.effect.i.g.1

                    /* renamed from: a, reason: collision with root package name */
                    final /* synthetic */ Sticker f4020a;

                    /* renamed from: b, reason: collision with root package name */
                    final /* synthetic */ b f4021b;

                    {
                        this.f4021b = (b) ZeusTransformUtils.wrapperContextForParams(bVar2, b.class, "com.byted.broadcast.lite");
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Sticker sticker2 = this.f4020a;
                        if (sticker2 != null) {
                            b bVar3 = this.f4021b;
                            if (bVar3 != null) {
                                bVar3.a(sticker2);
                                return;
                            }
                            return;
                        }
                        b bVar4 = this.f4021b;
                        if (bVar4 != null) {
                            bVar4.a();
                        }
                    }
                }, Runnable.class, "com.byted.broadcast.lite"));
                return;
            }
            if (sticker != null) {
                if (bVar2 != null) {
                    bVar2.a(sticker);
                }
            } else if (bVar2 != null) {
                bVar2.a();
            }
        }
    }

    public final void a(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "callback");
        if (this.d.contains(bVar2)) {
            return;
        }
        this.d.add(bVar2);
    }

    public final void b(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "callback");
        if (this.d.contains(bVar2)) {
            this.d.remove(bVar2);
        }
    }

    public static /* synthetic */ void a(LiveSmallItemBeautyHelper liveSmallItemBeautyHelper, c cVar, String str, EffectEnterContext effectEnterContext, int i, Object obj) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        if ((i & 1) != 0) {
            cVar2 = (c) ZeusTransformUtils.preCheckCast((Object) null, c.class, "com.byted.broadcast.lite");
        }
        if ((i & 2) != 0) {
            str = StickerPanel.e;
        }
        liveSmallItemBeautyHelper.a(cVar2, str, effectEnterContext);
    }

    public final void a(c cVar, String str, EffectEnterContext effectEnterContext) {
        LiveEffectContext.f3807a.c().a().a(str, (i.c) ZeusTransformUtils.preCheckCast(new e(this, (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite"), effectEnterContext, System.currentTimeMillis()), i.c.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveSmallItemBeautyHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/effect/LiveSmallItemBeautyHelper$loadSmallItemBeautyData$1", "Lcom/bytedance/android/live/effect/api/ILiveStickerPresenter$SyncStickerListenerWrapper;", "onSyncStickersFailed", "", "onSyncStickersSuccess", "effectCategoryResponseList", "Lcom/ss/android/ugc/effectmanager/effect/model/EffectChannelResponse;", "isFromNetwork", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.i$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements i.d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LiveSmallItemBeautyHelper f4014a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f4015b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ EffectEnterContext f4016c;
        final /* synthetic */ long d;

        @Override // com.bytedance.android.live.effect.b.i.c
        public void a(EffectChannelResponse effectChannelResponse) {
        }

        e(LiveSmallItemBeautyHelper liveSmallItemBeautyHelper, c cVar, EffectEnterContext effectEnterContext, long j) {
            c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
            this.f4014a = liveSmallItemBeautyHelper;
            this.f4015b = cVar2;
            this.f4016c = effectEnterContext;
            this.d = j;
        }

        @Override // com.bytedance.android.live.effect.b.i.d
        public void a(EffectChannelResponse effectChannelResponse, boolean z) {
            EffectEnterContext effectEnterContext;
            if (effectChannelResponse == null || Lists.isEmpty(effectChannelResponse.getAllCategoryEffects())) {
                c cVar = this.f4015b;
                if (cVar != null) {
                    cVar.a();
                    return;
                }
                return;
            }
            this.f4014a.a(effectChannelResponse.getAllCategoryEffects(), this.f4015b);
            if (!z || (effectEnterContext = this.f4016c) == null) {
                return;
            }
            EffectLogHelper.b(this.d, effectEnterContext.getF3843c());
        }

        @Override // com.bytedance.android.live.effect.b.i.c
        public void a() {
            c cVar = this.f4015b;
            if (cVar != null) {
                cVar.a();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02ca A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x026d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0178 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.util.List<? extends com.ss.android.ugc.effectmanager.effect.model.Effect> r17, com.bytedance.android.live.effect.LiveSmallItemBeautyHelper.c r18) {
        /*
            Method dump skipped, instructions count: 830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.LiveSmallItemBeautyHelper.a(java.util.List, com.bytedance.android.live.effect.i$c):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSmallItemBeautyHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/live/effect/LiveSmallItemBeautyHelper$loadSmallItemBeautySuccess$4$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.i$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f4017a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f4018b;

        f(List list, c cVar) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
            this.f4017a = list2;
            this.f4018b = cVar2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(this.f4017a, Collection.class, "com.byted.broadcast.lite");
            if (collection == null || collection.isEmpty()) {
                this.f4018b.a();
            } else {
                this.f4018b.a(this.f4017a);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0056, code lost:
    
        if (r12.intValue() != r0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livesdkapi.depend.model.Sticker a(com.ss.android.ugc.effectmanager.effect.model.Effect r10, boolean r11, java.lang.String r12) {
        /*
            r9 = this;
            java.lang.String r0 = "ab_group"
            java.lang.String r1 = "stickerBean"
            java.lang.String r2 = "effect"
            kotlin.jvm.internal.l.d(r10, r2)
            com.bytedance.android.livesdkapi.depend.model.Sticker r2 = com.bytedance.android.live.effect.sticker.e.a(r10)
            r2.setParentResId(r12)
            com.google.gson.JsonParser r12 = new com.google.gson.JsonParser     // Catch: java.lang.Throwable -> Lfd
            r12.<init>()     // Catch: java.lang.Throwable -> Lfd
            java.lang.String r10 = r10.getExtra()     // Catch: java.lang.Throwable -> Lfd
            com.google.gson.JsonElement r10 = r12.parse(r10)     // Catch: java.lang.Throwable -> Lfd
            java.lang.String r12 = "JsonParser().parse(effect.extra)"
            kotlin.jvm.internal.l.b(r10, r12)     // Catch: java.lang.Throwable -> Lfd
            com.google.gson.JsonObject r10 = r10.getAsJsonObject()     // Catch: java.lang.Throwable -> Lfd
            boolean r12 = r10.has(r0)     // Catch: java.lang.Throwable -> Lfd
            java.lang.String r3 = "com.byted.broadcast.lite"
            if (r12 == 0) goto L5c
            com.bytedance.android.live.effect.base.setting.HookSettingKey<java.lang.Integer> r12 = com.bytedance.android.live.effect.base.setting.LiveEffectSettingKeys.LIVE_SMALL_BEAUTY_AB_GROUP     // Catch: java.lang.Throwable -> Lfd
            java.lang.String r4 = "LiveEffectSettingKeys.LIVE_SMALL_BEAUTY_AB_GROUP"
            kotlin.jvm.internal.l.b(r12, r4)     // Catch: java.lang.Throwable -> Lfd
            java.lang.Object r12 = r12.getValue()     // Catch: java.lang.Throwable -> Lfd
            java.lang.Class<java.lang.Integer> r4 = java.lang.Integer.class
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, r4, r3)     // Catch: java.lang.Throwable -> Lfd
            java.lang.Integer r12 = (java.lang.Integer) r12     // Catch: java.lang.Throwable -> Lfd
            com.google.gson.JsonElement r0 = r10.get(r0)     // Catch: java.lang.Throwable -> Lfd
            java.lang.String r4 = "jsonObject.get(AB_GROUP)"
            kotlin.jvm.internal.l.b(r0, r4)     // Catch: java.lang.Throwable -> Lfd
            int r0 = r0.getAsInt()     // Catch: java.lang.Throwable -> Lfd
            if (r12 != 0) goto L52
            goto L58
        L52:
            int r12 = r12.intValue()     // Catch: java.lang.Throwable -> Lfd
            if (r12 == r0) goto L5c
        L58:
            kotlin.jvm.internal.l.b(r2, r1)     // Catch: java.lang.Throwable -> Lfd
            return r2
        L5c:
            java.lang.String r12 = "video_tag"
            com.google.gson.JsonElement r12 = r10.get(r12)     // Catch: java.lang.Throwable -> Lfd
            if (r12 == 0) goto L6c
            java.lang.String r12 = r12.getAsString()     // Catch: java.lang.Throwable -> Lfd
            if (r12 == 0) goto L6c
            goto L6e
        L6c:
            java.lang.String r12 = ""
        L6e:
            java.lang.String r0 = "beautyConfig"
            com.google.gson.JsonElement r10 = r10.get(r0)     // Catch: java.lang.Throwable -> Lfd
            java.lang.String r0 = "jsonObject.get(BEAUTY_CONFIG)"
            kotlin.jvm.internal.l.b(r10, r0)     // Catch: java.lang.Throwable -> Lfd
            java.lang.String r10 = r10.getAsString()     // Catch: java.lang.Throwable -> Lfd
            com.google.gson.JsonParser r0 = new com.google.gson.JsonParser     // Catch: java.lang.Throwable -> Lfd
            r0.<init>()     // Catch: java.lang.Throwable -> Lfd
            com.google.gson.JsonElement r10 = r0.parse(r10)     // Catch: java.lang.Throwable -> Lfd
            java.lang.String r0 = "JsonParser().parse(beautyConfig)"
            kotlin.jvm.internal.l.b(r10, r0)     // Catch: java.lang.Throwable -> Lfd
            com.google.gson.JsonObject r10 = r10.getAsJsonObject()     // Catch: java.lang.Throwable -> Lfd
            java.lang.String r0 = "items"
            com.google.gson.JsonArray r10 = r10.getAsJsonArray(r0)     // Catch: java.lang.Throwable -> Lfd
            com.bytedance.android.live.effect.i$d r0 = new com.bytedance.android.live.effect.i$d     // Catch: java.lang.Throwable -> Lfd
            r0.<init>()     // Catch: java.lang.Throwable -> Lfd
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Throwable -> Lfd
            com.google.gson.Gson r4 = com.bytedance.android.live.GsonHelper.get()     // Catch: java.lang.Throwable -> Lfd
            java.lang.Class<com.google.gson.JsonElement> r5 = com.google.gson.JsonElement.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r5, r3)     // Catch: java.lang.Throwable -> Lfd
            com.google.gson.JsonElement r10 = (com.google.gson.JsonElement) r10     // Catch: java.lang.Throwable -> Lfd
            java.lang.Object r10 = r4.fromJson(r10, r0)     // Catch: java.lang.Throwable -> Lfd
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r0, r3)     // Catch: java.lang.Throwable -> Lfd
            java.util.List r10 = (java.util.List) r10     // Catch: java.lang.Throwable -> Lfd
            java.lang.String r0 = "configList"
            kotlin.jvm.internal.l.b(r10, r0)     // Catch: java.lang.Throwable -> Lfd
            r2.setComposerConfigList(r10)     // Catch: java.lang.Throwable -> Lfd
            r2.setVideoTag(r12)     // Catch: java.lang.Throwable -> Lfd
            java.lang.Class<java.lang.Iterable> r12 = java.lang.Iterable.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r12, r3)     // Catch: java.lang.Throwable -> Lfd
            java.lang.Iterable r10 = (java.lang.Iterable) r10     // Catch: java.lang.Throwable -> Lfd
            java.util.Iterator r10 = r10.iterator()     // Catch: java.lang.Throwable -> Lfd
        Lcd:
            boolean r12 = r10.hasNext()     // Catch: java.lang.Throwable -> Lfd
            if (r12 == 0) goto Leb
            java.lang.Object r12 = r10.next()     // Catch: java.lang.Throwable -> Lfd
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.Sticker$ComposerConfig> r0 = com.bytedance.android.livesdkapi.depend.model.Sticker.ComposerConfig.class
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, r0, r3)     // Catch: java.lang.Throwable -> Lfd
            com.bytedance.android.livesdkapi.depend.model.Sticker$ComposerConfig r12 = (com.bytedance.android.livesdkapi.depend.model.Sticker.ComposerConfig) r12     // Catch: java.lang.Throwable -> Lfd
            java.util.ArrayList r0 = r2.getUpdateKeys()     // Catch: java.lang.Throwable -> Lfd
            java.lang.String r12 = r12.getTag()     // Catch: java.lang.Throwable -> Lfd
            r0.add(r12)     // Catch: java.lang.Throwable -> Lfd
            goto Lcd
        Leb:
            java.util.ArrayList<com.bytedance.android.livesdkapi.depend.model.Sticker> r10 = r9.f4005c     // Catch: java.lang.Throwable -> Lfd
            r10.add(r2)     // Catch: java.lang.Throwable -> Lfd
            kotlin.jvm.internal.l.b(r2, r1)     // Catch: java.lang.Throwable -> Lfd
            r6 = 0
            r7 = 4
            r8 = 0
            r3 = r9
            r4 = r2
            r5 = r11
            a(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Lfd
            goto L103
        Lfd:
            r10 = move-exception
            java.lang.String r11 = "LiveSmallItemBeautyDialogFragment"
            com.bytedance.android.live.core.b.a.b(r11, r10)
        L103:
            kotlin.jvm.internal.l.b(r2, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.LiveSmallItemBeautyHelper.a(com.ss.android.ugc.effectmanager.effect.model.Effect, boolean, java.lang.String):com.bytedance.android.livesdkapi.depend.model.Sticker");
    }

    /* compiled from: LiveSmallItemBeautyHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/effect/LiveSmallItemBeautyHelper$handleSmallItemBeautyEffect$type$1", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker$ComposerConfig;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.i$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d extends TypeToken<List<? extends Sticker.ComposerConfig>> {
        d() {
        }
    }

    public static /* synthetic */ void a(LiveSmallItemBeautyHelper liveSmallItemBeautyHelper, Sticker sticker, boolean z, b bVar, int i, Object obj) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if ((i & 4) != 0) {
            bVar2 = (b) ZeusTransformUtils.preCheckCast((Object) null, b.class, "com.byted.broadcast.lite");
        }
        liveSmallItemBeautyHelper.a(sticker, z, bVar2);
    }

    public final void a(Sticker sticker, boolean z, b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        l.d(sticker, "sticker");
        Thread currentThread = Thread.currentThread();
        Looper mainLooper = Looper.getMainLooper();
        l.b(mainLooper, "Looper.getMainLooper()");
        g gVar = new g(l.a(currentThread, mainLooper.getThread()));
        if (!LiveEffectContext.f3807a.c().a().a(sticker)) {
            LiveEffectContext.f3807a.c().a().a(StickerPanel.e, sticker, (i.a) ZeusTransformUtils.preCheckCast(new h(this, gVar, bVar2, z), i.a.class, "com.byted.broadcast.lite"));
            return;
        }
        if (z) {
            a(sticker);
        }
        if (bVar2 != null) {
            bVar2.a(sticker);
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite")).a(sticker);
        }
    }

    /* compiled from: LiveSmallItemBeautyHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/live/effect/LiveSmallItemBeautyHelper$tryDownloadSticker$3", "Lcom/bytedance/android/live/effect/api/ILiveStickerPresenter$StickerDownloadListener;", "onDownloadFail", "", "panel", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "e", "Lcom/ss/android/ugc/effectmanager/common/task/ExceptionResult;", "onDownloadStart", "onDownloadSuccess", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.i$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h implements i.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LiveSmallItemBeautyHelper f4022a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ g f4023b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f4024c;
        final /* synthetic */ boolean d;

        @Override // com.bytedance.android.live.effect.b.i.a
        public void a(String str, Sticker sticker) {
        }

        h(LiveSmallItemBeautyHelper liveSmallItemBeautyHelper, g gVar, b bVar, boolean z) {
            b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
            this.f4022a = liveSmallItemBeautyHelper;
            this.f4023b = gVar;
            this.f4024c = bVar2;
            this.d = z;
        }

        @Override // com.bytedance.android.live.effect.b.i.a
        public void a(String str, Sticker sticker, com.ss.android.ugc.effectmanager.common.c.a aVar) {
            if (l.a(StickerPanel.e, str)) {
                this.f4023b.a(this.f4024c, null);
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f4022a.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    this.f4023b.a((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite"), null);
                }
            }
        }

        @Override // com.bytedance.android.live.effect.b.i.a
        public void b(String str, Sticker sticker) {
            if (l.a(StickerPanel.e, str)) {
                if (sticker != null && this.d) {
                    this.f4022a.a(sticker);
                }
                this.f4023b.a(this.f4024c, sticker);
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f4022a.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    this.f4023b.a((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite"), sticker);
                }
            }
        }
    }

    @Deprecated(message = "")
    public final void a(Sticker sticker) {
        l.d(sticker, "sticker");
        ILiveComposerManager b2 = LiveEffectContext.f3807a.b();
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.f4005c, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            if (StringUtils.equal(((Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite")).getUnzipPath(), sticker.getUnzipPath())) {
                collection.add(obj);
            }
        }
        Iterator it = ((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Sticker sticker2 = (Sticker) ZeusTransformUtils.preCheckCast(it.next(), Sticker.class, "com.byted.broadcast.lite");
            Sticker.ComposerConfig smallItemConfig = sticker2.getSmallItemConfig();
            if (smallItemConfig != null) {
                Float a2 = b2.a(sticker2.getEffectId(), smallItemConfig.getTag());
                if (a2 == null) {
                    b2.a(StickerPanel.e, sticker2);
                    b2.a(StickerPanel.e, sticker2, smallItemConfig.getTag(), LiveComposerMonitor.f4001a.a(StickerPanel.e, sticker2, LiveComposerUtils.a(sticker2, LiveComposerUtils.c(smallItemConfig, smallItemConfig.getDefaultValue()))));
                } else {
                    LiveComposerMonitor.f4001a.a(StickerPanel.e, sticker2, LiveComposerUtils.a(sticker2, LiveComposerUtils.a(smallItemConfig, a2.floatValue())));
                }
            }
        }
    }

    public final ArrayList<Sticker> a() {
        return this.f4005c;
    }

    public final List<Sticker> b() {
        return (List) ZeusTransformUtils.preCheckCast(this.f4004b, List.class, "com.byted.broadcast.lite");
    }

    public final void c() {
        this.f4005c.clear();
        this.d.clear();
    }

    /* compiled from: LiveSmallItemBeautyHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/effect/LiveSmallItemBeautyHelper$Companion;", "", "()V", "AB_GROUP", "", "BEAUTY_CONFIG", "ITEMS", "VIDEO_TAG", "convertToConfigList", "", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker$ComposerConfig;", "extra", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final List<Sticker.ComposerConfig> a(String str) {
            JsonElement jsonElement;
            JsonElement jsonElement2;
            List<Sticker.ComposerConfig> list = (List) ZeusTransformUtils.preCheckCast((Object) null, List.class, "com.byted.broadcast.lite");
            if (str != null) {
                try {
                    JsonElement parse = new JsonParser().parse(str);
                    JsonObject asJsonObject = parse != null ? parse.getAsJsonObject() : null;
                    if (asJsonObject != null && (jsonElement2 = asJsonObject.get("video_tag")) != null) {
                        jsonElement2.getAsString();
                    }
                    String asString = (asJsonObject == null || (jsonElement = asJsonObject.get("beautyConfig")) == null) ? null : jsonElement.getAsString();
                    if (asString == null) {
                        com.bytedance.android.live.core.b.a.e("LiveSmallItemBeautyDialogFragment", "BEAUTY_CONFIG is empty");
                        return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                    }
                    JsonElement parse2 = new JsonParser().parse(asString);
                    JsonObject asJsonObject2 = parse2 != null ? parse2.getAsJsonObject() : null;
                    list = (List) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson((JsonElement) ZeusTransformUtils.preCheckCast(asJsonObject2 != null ? asJsonObject2.getAsJsonArray("items") : null, JsonElement.class, "com.byted.broadcast.lite"), new C0106a().getType()), List.class, "com.byted.broadcast.lite");
                } catch (Throwable th) {
                    com.bytedance.android.live.core.b.a.b("LiveSmallItemBeautyDialogFragment", th);
                }
            }
            return list != null ? list : (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        }

        /* compiled from: LiveSmallItemBeautyHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/effect/LiveSmallItemBeautyHelper$Companion$convertToConfigList$1$type$1", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker$ComposerConfig;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.effect.i$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class C0106a extends TypeToken<List<? extends Sticker.ComposerConfig>> {
            C0106a() {
            }
        }
    }
}
