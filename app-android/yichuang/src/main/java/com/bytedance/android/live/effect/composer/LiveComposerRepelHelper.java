package com.bytedance.android.live.effect.composer;

import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveComposerRepelHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\"\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/effect/composer/LiveComposerRepelHelper;", "Lcom/bytedance/android/live/effect/composer/ILiveComposerRepelHelper;", "()V", "halfBeautyRepelStats", "", "interceptorStatsChange", "repelStatsMap", "", "", "subscribe", "Lio/reactivex/disposables/Disposable;", "findRepelStats", "panel", "postChangeBeauty", "", "stats", "release", "repelIfNeed", "isAdd", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.d.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveComposerRepelHelper implements ILiveComposerRepelHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3955a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private Disposable f3956b;

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, Integer> f3957c = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
    private int d;
    private int e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveComposerRepelHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.d.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b<T> implements Consumer<Long> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3959b;

        b(int i) {
            this.f3959b = i;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            LiveComposerRepelHelper.this.f3957c.put(StickerPanel.e, Integer.valueOf(LiveComposerRepelHelper.this.d));
            LiveComposerRepelHelper.this.d = 0;
            com.bytedance.android.live.core.b.a.e("LiveComposerRepelHelper", "SMALL_ITEM_BEAUTY stats: " + this.f3959b);
            LiveEffectContext.f3807a.b().a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveComposerRepelHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.d.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f3960a = new c();

        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.live.core.b.a.b("LiveComposerRepelHelper", th);
        }
    }

    @Override // com.bytedance.android.live.effect.composer.ILiveComposerRepelHelper
    public int a(String str) {
        l.d(str, "panel");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.f3957c.get(str), Integer.class, "com.byted.broadcast.lite");
        int intValue = num != null ? num.intValue() : 0;
        com.bytedance.android.live.core.b.a.b("LiveComposerRepelHelper", str + " find repel stats " + intValue);
        return intValue;
    }

    @Override // com.bytedance.android.live.effect.composer.ILiveComposerRepelHelper
    public void a(boolean z, String str, Sticker sticker) {
        l.d(str, "panel");
        if (l.a(str, "livegame")) {
            if (z) {
                Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.f3957c.get(StickerPanel.f), Integer.class, "com.byted.broadcast.lite");
                int intValue = num != null ? num.intValue() : 0;
                if (((sticker != null ? sticker.getStickerFeature() : 0) & 2) > 0) {
                    this.f3957c.put(StickerPanel.f, Integer.valueOf(intValue + 1));
                }
            } else {
                Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(this.f3957c.get(StickerPanel.f), Integer.class, "com.byted.broadcast.lite");
                if (num2 != null) {
                    int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(num2, Number.class, "com.byted.broadcast.lite")).intValue();
                    if (((sticker != null ? sticker.getStickerFeature() : 0) & 2) > 0) {
                        this.f3957c.put(StickerPanel.f, Integer.valueOf(intValue2 - 1));
                    }
                }
            }
            LiveEffectContext.f3807a.c().e().c(z);
        } else if (l.a(str, StickerPanel.f3816c)) {
            if (z) {
                Integer num3 = (Integer) ZeusTransformUtils.preCheckCast(this.f3957c.get(StickerPanel.e), Integer.class, "com.byted.broadcast.lite");
                int intValue3 = num3 != null ? num3.intValue() : 0;
                if (((sticker != null ? sticker.getStickerFeature() : 0) & 4) > 0) {
                    a(intValue3 + 1);
                }
                Integer num4 = (Integer) ZeusTransformUtils.preCheckCast(this.f3957c.get(StickerPanel.f3815b), Integer.class, "com.byted.broadcast.lite");
                int intValue4 = num4 != null ? num4.intValue() : 0;
                if (((sticker != null ? sticker.getStickerFeature() : 0) & 8) > 0) {
                    this.f3957c.put(StickerPanel.f3815b, Integer.valueOf(intValue4 + 1));
                }
            } else {
                Integer num5 = (Integer) ZeusTransformUtils.preCheckCast(this.f3957c.get(StickerPanel.e), Integer.class, "com.byted.broadcast.lite");
                if (num5 != null) {
                    int intValue5 = ((Number) ZeusTransformUtils.preCheckCast(num5, Number.class, "com.byted.broadcast.lite")).intValue();
                    Disposable disposable = this.f3956b;
                    if (disposable != null && !disposable.isDisposed()) {
                        intValue5 = this.d;
                        Disposable disposable2 = this.f3956b;
                        if (disposable2 != null) {
                            disposable2.dispose();
                        }
                        this.f3956b = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
                    }
                    int i = intValue5 - 1;
                    if (((sticker != null ? sticker.getStickerFeature() : 0) & 4) > 0) {
                        a(i);
                    }
                }
                Integer num6 = (Integer) ZeusTransformUtils.preCheckCast(this.f3957c.get(StickerPanel.f3815b), Integer.class, "com.byted.broadcast.lite");
                if (num6 != null) {
                    int intValue6 = ((Number) ZeusTransformUtils.preCheckCast(num6, Number.class, "com.byted.broadcast.lite")).intValue();
                    if (((sticker != null ? sticker.getStickerFeature() : 0) & 8) > 0) {
                        this.f3957c.put(StickerPanel.f3815b, Integer.valueOf(intValue6 - 1));
                    }
                }
            }
        } else if (l.a(str, "effect_gift")) {
            if (z) {
                Disposable disposable3 = this.f3956b;
                if (disposable3 != null && !disposable3.isDisposed()) {
                    Disposable disposable4 = this.f3956b;
                    if (disposable4 != null) {
                        disposable4.dispose();
                    }
                    this.f3956b = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
                }
                a(0);
                this.e++;
            } else {
                this.e--;
                a(this.d);
            }
        }
        com.bytedance.android.live.core.b.a.b("LiveComposerRepelHelper", z + ' ' + str + " repel if need " + this.f3957c);
    }

    private final void a(int i) {
        this.d = i;
        if (this.e > 0) {
            com.bytedance.android.live.core.b.a.b("LiveComposerRepelHelper", "post change beauty interceptor stats:" + this.e);
            return;
        }
        if (i == 0) {
            this.f3957c.put(StickerPanel.e, Integer.valueOf(this.d));
            com.bytedance.android.live.core.b.a.e("LiveComposerRepelHelper", "SMALL_ITEM_BEAUTY stats: " + this.d);
            return;
        }
        Disposable disposable = this.f3956b;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.f3956b;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.f3956b = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
        }
        this.f3956b = Observable.timer(1L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(i), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(c.f3960a, Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.effect.composer.ILiveComposerRepelHelper
    public void a() {
        this.f3957c.clear();
        Disposable disposable = this.f3956b;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        Disposable disposable2 = this.f3956b;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.f3956b = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LiveComposerRepelHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/effect/composer/LiveComposerRepelHelper$Companion;", "", "()V", "TAG", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.d.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
