package com.bytedance.android.live.effect.beauty.makeups;

import com.bytedance.android.live.effect.LiveComposerUtils;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.live.effect.api.i;
import com.bytedance.android.live.effect.base.EffectEnterContext;
import com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper;
import com.bytedance.android.live.effect.sticker.e;
import com.bytedance.android.live.effect.utils.EffectLogHelper;
import com.bytedance.android.live.effect.utils.LiveEffectExtraHelper;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveMakeupsBeautyHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 22\u00020\u0001:\u00012B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J\u0012\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0012\u0010\u001e\u001a\u00020\u00102\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u001c\u0010\u001e\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010!2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J \u0010\"\u001a\u00020\u00102\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0$2\b\u0010\u0011\u001a\u0004\u0018\u00010!H\u0016J\u001a\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u0010'\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\b\u0010*\u001a\u00020\u0010H\u0016J\u0010\u0010+\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J\u0010\u0010,\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\bH\u0016J\u0010\u0010-\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u000eH\u0016J\u0010\u0010.\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\nH\u0016J\b\u0010/\u001a\u00020\u0010H\u0002J \u00100\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\u0016H\u0016R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0004j\b\u0012\u0004\u0012\u00020\n`\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyHelper;", "Lcom/bytedance/android/live/effect/beauty/makeups/ILiveMakeupsBeautyHelper;", "()V", "downloadCallbackList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/live/effect/beauty/makeups/ILiveMakeupsBeautyHelper$LiveBeautyDownloadCallback;", "Lkotlin/collections/ArrayList;", "liveParamsListener", "Lcom/bytedance/android/live/effect/beauty/makeups/ILiveMakeupsBeautyHelper$LiveFilterChangerListener;", "makeupsStickerList", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "getMakeupsStickerList", "()Ljava/util/ArrayList;", "onConflictListener", "Lcom/bytedance/android/live/effect/beauty/makeups/ILiveMakeupsBeautyHelper$OnConflictListener;", "addDownloadCallback", "", "callback", "changeSelectMakeups", "sticker", "getSelectMakeups", "getTagValue", "", "effectId", "", "composerConfig", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker$ComposerConfig;", "handleSmallItemBeautyEffect", "effect", "Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "loadMakeupsBeautyData", "enterContext", "Lcom/bytedance/android/live/effect/base/EffectEnterContext;", "Lcom/bytedance/android/live/effect/beauty/makeups/ILiveMakeupsBeautyHelper$LiveBeautyLoadCallback;", "loadMakeupsSuccess", "list", "", "makeupsRepelIfNeed", "stickerPanel", "redPointShow", "listener", "Lcom/ss/android/ugc/effectmanager/effect/listener/IIsTagNeedUpdatedListener;", "release", "removeDownloadCallback", "setLiveParamsListener", "setOnConflictListener", "tryDownloadSticker", "updateLocalTagValue", "updateTagValue", "value", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.c.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LiveMakeupsBeautyHelper implements ILiveMakeupsBeautyHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3874a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList<Sticker> f3875b = new ArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList<ILiveMakeupsBeautyHelper.a> f3876c = new ArrayList<>();
    private ILiveMakeupsBeautyHelper.c d;
    private ILiveMakeupsBeautyHelper.d e;

    @Override // com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper
    public void a(ILiveMakeupsBeautyHelper.a aVar) {
        ILiveMakeupsBeautyHelper.a aVar2 = (ILiveMakeupsBeautyHelper.a) ZeusTransformUtils.wrapperContextForParams(aVar, ILiveMakeupsBeautyHelper.a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "callback");
        if (this.f3876c.contains(aVar2)) {
            return;
        }
        this.f3876c.add(aVar2);
    }

    @Override // com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper
    public void b(ILiveMakeupsBeautyHelper.a aVar) {
        ILiveMakeupsBeautyHelper.a aVar2 = (ILiveMakeupsBeautyHelper.a) ZeusTransformUtils.wrapperContextForParams(aVar, ILiveMakeupsBeautyHelper.a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "callback");
        if (this.f3876c.contains(aVar2)) {
            this.f3876c.remove(aVar2);
        }
    }

    @Override // com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper
    public void a(EffectEnterContext effectEnterContext) {
        a((ILiveMakeupsBeautyHelper.b) null, effectEnterContext);
    }

    @Override // com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper
    public void a(ILiveMakeupsBeautyHelper.b bVar, EffectEnterContext effectEnterContext) {
        LiveEffectContext.f3807a.c().a().a(StickerPanel.f, (i.c) ZeusTransformUtils.preCheckCast(new b(this, (ILiveMakeupsBeautyHelper.b) ZeusTransformUtils.wrapperContextForParams(bVar, ILiveMakeupsBeautyHelper.b.class, "com.byted.broadcast.lite"), effectEnterContext, System.currentTimeMillis()), i.c.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveMakeupsBeautyHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyHelper$loadMakeupsBeautyData$1", "Lcom/bytedance/android/live/effect/api/ILiveStickerPresenter$SyncStickerListenerWrapper;", "onSyncStickersFailed", "", "onSyncStickersSuccess", "effectCategoryResponseList", "Lcom/ss/android/ugc/effectmanager/effect/model/EffectChannelResponse;", "isFromNetwork", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.a.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements i.d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LiveMakeupsBeautyHelper f3877a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ILiveMakeupsBeautyHelper.b f3878b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ EffectEnterContext f3879c;
        final /* synthetic */ long d;

        @Override // com.bytedance.android.live.effect.b.i.c
        public void a(EffectChannelResponse effectChannelResponse) {
        }

        b(LiveMakeupsBeautyHelper liveMakeupsBeautyHelper, ILiveMakeupsBeautyHelper.b bVar, EffectEnterContext effectEnterContext, long j) {
            ILiveMakeupsBeautyHelper.b bVar2 = (ILiveMakeupsBeautyHelper.b) ZeusTransformUtils.wrapperContextForParams(bVar, ILiveMakeupsBeautyHelper.b.class, "com.byted.broadcast.lite");
            this.f3877a = liveMakeupsBeautyHelper;
            this.f3878b = bVar2;
            this.f3879c = effectEnterContext;
            this.d = j;
        }

        @Override // com.bytedance.android.live.effect.b.i.d
        public void a(EffectChannelResponse effectChannelResponse, boolean z) {
            EffectEnterContext effectEnterContext;
            if (effectChannelResponse == null || Lists.isEmpty(effectChannelResponse.getAllCategoryEffects())) {
                ILiveMakeupsBeautyHelper.b bVar = this.f3878b;
                if (bVar != null) {
                    bVar.a();
                    return;
                }
                return;
            }
            this.f3877a.a(effectChannelResponse.getAllCategoryEffects(), this.f3878b);
            if (!z || (effectEnterContext = this.f3879c) == null) {
                return;
            }
            EffectLogHelper.c(this.d, effectEnterContext.getF3843c());
        }

        @Override // com.bytedance.android.live.effect.b.i.c
        public void a() {
            ILiveMakeupsBeautyHelper.b bVar = this.f3878b;
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public void a(List<? extends Effect> list, ILiveMakeupsBeautyHelper.b bVar) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ILiveMakeupsBeautyHelper.b bVar2 = (ILiveMakeupsBeautyHelper.b) ZeusTransformUtils.wrapperContextForParams(bVar, ILiveMakeupsBeautyHelper.b.class, "com.byted.broadcast.lite");
        l.d(list2, "list");
        this.f3875b.clear();
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(a((Effect) ZeusTransformUtils.preCheckCast(it.next(), Effect.class, "com.byted.broadcast.lite")));
        }
        Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite");
        Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable2) {
            Sticker sticker = (Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite");
            if ((Lists.isEmpty(sticker.getComposerConfigList()) && CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(sticker.getSubStickers(), Collection.class, "com.byted.broadcast.lite"))) ? false : true) {
                collection2.add(obj);
            }
        }
        List<Sticker> l = s.l((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection2, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"));
        if (Lists.isEmpty(l)) {
            if (bVar2 != null) {
                bVar2.a();
            }
        } else {
            this.f3875b.addAll((Collection) ZeusTransformUtils.preCheckCast(l, Collection.class, "com.byted.broadcast.lite"));
            c();
            if (bVar2 != null) {
                bVar2.a(l);
            }
        }
    }

    private final Sticker a(Effect effect) {
        Sticker a2 = e.a(effect);
        LiveEffectExtraHelper liveEffectExtraHelper = LiveEffectExtraHelper.f4033a;
        l.b(a2, "stickerBean");
        return liveEffectExtraHelper.a(effect, a2);
    }

    @Override // com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper
    public void a(Sticker sticker) {
        l.d(sticker, "sticker");
        if (LiveEffectContext.f3807a.c().a().a(sticker)) {
            c();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f3876c, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((ILiveMakeupsBeautyHelper.a) ZeusTransformUtils.preCheckCast(it.next(), ILiveMakeupsBeautyHelper.a.class, "com.byted.broadcast.lite")).a(sticker);
            }
            return;
        }
        LiveEffectContext.f3807a.c().a().a(StickerPanel.e, sticker, (i.a) ZeusTransformUtils.preCheckCast(new c(), i.a.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveMakeupsBeautyHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyHelper$tryDownloadSticker$2", "Lcom/bytedance/android/live/effect/api/ILiveStickerPresenter$StickerDownloadListener;", "onDownloadFail", "", "panel", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "e", "Lcom/ss/android/ugc/effectmanager/common/task/ExceptionResult;", "onDownloadStart", "onDownloadSuccess", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.a.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements i.a {
        @Override // com.bytedance.android.live.effect.b.i.a
        public void a(String str, Sticker sticker) {
        }

        c() {
        }

        @Override // com.bytedance.android.live.effect.b.i.a
        public void a(String str, Sticker sticker, com.ss.android.ugc.effectmanager.common.c.a aVar) {
            if (StringUtils.equal(StickerPanel.f, str)) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LiveMakeupsBeautyHelper.this.f3876c, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    ((ILiveMakeupsBeautyHelper.a) ZeusTransformUtils.preCheckCast(it.next(), ILiveMakeupsBeautyHelper.a.class, "com.byted.broadcast.lite")).a();
                }
            }
        }

        @Override // com.bytedance.android.live.effect.b.i.a
        public void b(String str, Sticker sticker) {
            if (StringUtils.equal(StickerPanel.f, str)) {
                if (sticker != null) {
                    LiveMakeupsBeautyHelper.this.c();
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LiveMakeupsBeautyHelper.this.f3876c, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it.hasNext()) {
                        ((ILiveMakeupsBeautyHelper.a) ZeusTransformUtils.preCheckCast(it.next(), ILiveMakeupsBeautyHelper.a.class, "com.byted.broadcast.lite")).a(sticker);
                    }
                    return;
                }
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(LiveMakeupsBeautyHelper.this.f3876c, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it2.hasNext()) {
                    ((ILiveMakeupsBeautyHelper.a) ZeusTransformUtils.preCheckCast(it2.next(), ILiveMakeupsBeautyHelper.a.class, "com.byted.broadcast.lite")).a();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        Sticker a2 = a();
        if (a2 != null) {
            b(a2);
        }
    }

    @Override // com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper
    public Sticker a() {
        return (Sticker) ZeusTransformUtils.preCheckCast(s.h(LiveEffectContext.f3807a.b().b(StickerPanel.f)), Sticker.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper
    public void b(Sticker sticker) {
        Object obj;
        if (sticker == null) {
            LiveEffectContext.f3807a.b().c(StickerPanel.f);
            return;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LiveEffectContext.f3807a.b().b(StickerPanel.f), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite")).equals(sticker)) {
                    break;
                }
            }
        }
        if (((Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite")) != null) {
            return;
        }
        LiveEffectContext.f3807a.b().c(StickerPanel.f);
        LiveEffectContext.f3807a.b().a(StickerPanel.f, sticker);
        ab abVar = ab.a;
    }

    @Override // com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper
    public void a(String str, Sticker sticker) {
        l.d(str, "stickerPanel");
        Object obj = null;
        if (l.a(str, StickerPanel.f3814a)) {
            com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.live.effect.base.a.a.f3844a;
            l.b(cVar, "LivePluginProperties.LIVE_FILTER_ID");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (num != null && num.intValue() == 0) {
                return;
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LiveEffectContext.f3807a.b().b(StickerPanel.f), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                if ((((Sticker) ZeusTransformUtils.preCheckCast(it.next(), Sticker.class, "com.byted.broadcast.lite")).getStickerFeature() & 1) > 0) {
                    b((Sticker) null);
                    ILiveMakeupsBeautyHelper.d dVar = this.e;
                    if (dVar != null) {
                        dVar.a(StickerPanel.f3814a);
                    }
                }
            }
            return;
        }
        if (!l.a(str, StickerPanel.f3816c)) {
            if (l.a(str, StickerPanel.f)) {
                if (((sticker != null ? sticker.getStickerFeature() : 0) & 1) > 0) {
                    com.bytedance.android.livesdk.ao.c<Integer> cVar2 = com.bytedance.android.live.effect.base.a.a.f3844a;
                    l.b(cVar2, "LivePluginProperties.LIVE_FILTER_ID");
                    Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(cVar2.getValue(), Integer.class, "com.byted.broadcast.lite");
                    if (num2 == null || num2.intValue() != 0) {
                        if (this.d == null) {
                            com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.live.effect.event.a(0));
                            LiveEffectContext.f3807a.c().d().a(0);
                        } else {
                            com.bytedance.android.livesdk.ao.c<Integer> cVar3 = com.bytedance.android.live.effect.base.a.a.f3844a;
                            l.b(cVar3, "LivePluginProperties.LIVE_FILTER_ID");
                            cVar3.setValue(0);
                            com.bytedance.android.livesdk.ao.c<Long> cVar4 = com.bytedance.android.live.effect.base.a.a.f3846c;
                            l.b(cVar4, "LivePluginProperties.LIVE_FILTER_CHANGE_TIME");
                            cVar4.setValue(Long.valueOf(System.currentTimeMillis()));
                            ILiveMakeupsBeautyHelper.c cVar5 = this.d;
                            if (cVar5 != null) {
                                cVar5.a(0);
                            }
                        }
                    }
                }
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(LiveEffectContext.f3807a.b().b(StickerPanel.f3816c), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if ((((Sticker) ZeusTransformUtils.preCheckCast(next, Sticker.class, "com.byted.broadcast.lite")).getStickerFeature() & (sticker != null ? sticker.getStickerFeature() : 0)) > 0) {
                        obj = next;
                        break;
                    }
                }
                Sticker sticker2 = (Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite");
                if (sticker2 != null) {
                    LiveEffectContext.f3807a.b().b(StickerPanel.f3816c, sticker2);
                    return;
                }
                return;
            }
            return;
        }
        Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(LiveEffectContext.f3807a.b().b(StickerPanel.f), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it3.hasNext()) {
            if ((((Sticker) ZeusTransformUtils.preCheckCast(it3.next(), Sticker.class, "com.byted.broadcast.lite")).getStickerFeature() & (sticker != null ? sticker.getStickerFeature() : 0)) > 0) {
                b((Sticker) null);
                ILiveMakeupsBeautyHelper.d dVar2 = this.e;
                if (dVar2 != null) {
                    dVar2.a(StickerPanel.f3816c);
                }
            }
        }
    }

    @Override // com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper
    public void a(Sticker sticker, Sticker.ComposerConfig composerConfig, int i) {
        l.d(sticker, "sticker");
        l.d(composerConfig, "composerConfig");
        LiveEffectContext.f3807a.b().a(StickerPanel.e, sticker, composerConfig.getTag(), LiveComposerUtils.a(composerConfig, i));
    }

    @Override // com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper
    public int a(String str, Sticker.ComposerConfig composerConfig) {
        l.d(str, "effectId");
        l.d(composerConfig, "composerConfig");
        Float a2 = LiveEffectContext.f3807a.b().a(str, composerConfig.getTag());
        if (a2 == null) {
            return composerConfig.getDefaultValue();
        }
        return LiveComposerUtils.a(composerConfig, a2.floatValue());
    }

    @Override // com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper
    public void a(Effect effect, com.ss.android.ugc.effectmanager.effect.b.e eVar) {
        com.ss.android.ugc.effectmanager.effect.b.e eVar2 = (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite");
        l.d(effect, "effect");
        if (eVar2 == null) {
            return;
        }
        List tags = effect.getTags();
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(tags, Collection.class, "com.byted.broadcast.lite");
        if ((collection == null || collection.isEmpty()) || !tags.contains("new")) {
            eVar2.a();
        } else {
            LiveEffectContext.f3807a.c().a().a(effect.getId(), effect.getTagsUpdatedAt(), eVar2);
        }
    }

    @Override // com.bytedance.android.live.effect.beauty.makeups.ILiveMakeupsBeautyHelper
    public void b() {
        this.d = (ILiveMakeupsBeautyHelper.c) ZeusTransformUtils.preCheckCast((Object) null, ILiveMakeupsBeautyHelper.c.class, "com.byted.broadcast.lite");
        this.f3875b.clear();
        this.f3876c.clear();
    }

    /* compiled from: LiveMakeupsBeautyHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/makeups/LiveMakeupsBeautyHelper$Companion;", "", "()V", "AB_GROUP", "", "BEAUTY_CONFIG", "ITEMS", "MAKEUPS_TYPE", "TAG", "TAG_RED_DOT", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
