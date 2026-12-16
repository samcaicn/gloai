package com.bytedance.android.live.effect.view;

import com.bytedance.android.live.effect.LiveSmallItemBeautyHelper;
import com.bytedance.android.live.effect.api.ILiveComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.live.effect.api.b;
import com.bytedance.android.live.effect.api.j;
import com.bytedance.android.live.effect.base.EffectEnterContext;
import com.bytedance.android.live.effect.composer.PreviewComposerHandler;
import com.bytedance.android.live.effect.h;
import com.bytedance.android.livesdk.ao.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: EffectLiveXTPreviewActivityProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0012\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0006\u0010\u0013\u001a\u00020\u000fJ\u0006\u0010\u0014\u001a\u00020\u000fJ\b\u0010\u0015\u001a\u00020\u000fH\u0014J\b\u0010\u0016\u001a\u00020\u000fH\u0014J\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\tJ\u0010\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\tH\u0016J\u000e\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/effect/view/EffectLiveXTPreviewActivityProxy;", "Lcom/bytedance/android/live/effect/view/LiveEffectActivityProxy;", "Lcom/bytedance/android/live/effect/LiveFilterManager$RemoteFilterGetListener;", "activity", "Landroidx/fragment/app/FragmentActivity;", "startLiveParamsListener", "Lcom/bytedance/android/live/effect/view/IEffectPreviewListener;", "(Landroid/support/v4/app/FragmentActivity;Lcom/bytedance/android/live/effect/view/IEffectPreviewListener;)V", "isStartLive", "", "mFilterDialog", "Lcom/bytedance/android/live/effect/LiveFilterDialogFragment;", "mOnFilterItemClick", "Lcom/bytedance/android/live/effect/adapter/LiveFilterAdapter$OnItemClickListener;", "initComposerManager", "", "isDialogFragmentShowing", "tag", "", "jumpToLive", "notifyEffectParams", "onCreate", "onDestroy", "onFilterClick", "broadcastLandscape", "onGet", "success", "setLiveFilterPos", "pos", "", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class EffectLiveXTPreviewActivityProxy extends LiveEffectActivityProxy implements h.b {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4168a = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private IEffectPreviewListener f4169c;
    private boolean d;

    /* compiled from: EffectLiveXTPreviewActivityProxy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/effect/view/EffectLiveXTPreviewActivityProxy$Companion;", "", "()V", "BEAUTY_DIALOG_TAG", "", "FILTER_DIALOG_TAG", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.live.effect.view.LiveEffectActivityProxy
    public void onCreate() {
        super.onCreate();
        a();
        LiveSmallItemBeautyHelper.a(LiveEffectContext.f3807a.c().b(), (LiveSmallItemBeautyHelper.c) null, (String) null, new EffectEnterContext(0L, 0, 3, null), 3, (Object) null);
        h.a().a((h.b) ZeusTransformUtils.preCheckCast(this, h.b.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.effect.view.LiveEffectActivityProxy
    public void onDestroy() {
        super.onDestroy();
        if (!this.d) {
            LiveEffectContext.f3807a.c().f();
            LiveEffectContext.f3807a.b().a();
        } else {
            this.d = false;
        }
        h.a().b((h.b) ZeusTransformUtils.preCheckCast(this, h.b.class, "com.byted.broadcast.lite"));
    }

    private final void a() {
        LiveEffectContext.f3807a.a().b().e().a(1, 0);
        ILiveComposerManager b2 = LiveEffectContext.f3807a.b();
        j.a b3 = new j.a().a(s.b(new String[]{StickerPanel.f3815b, StickerPanel.e, "beauty", StickerPanel.f})).b(s.a("effect_gift"));
        IEffectPreviewListener iEffectPreviewListener = this.f4169c;
        if (iEffectPreviewListener == null) {
            l.c("startLiveParamsListener");
        }
        j a2 = b3.a((b) ZeusTransformUtils.preCheckCast(new PreviewComposerHandler(iEffectPreviewListener), b.class, "com.byted.broadcast.lite")).a();
        l.b(a2, "LiveComposerConfig.Build…\n                .build()");
        b2.a(a2);
    }

    @Override // com.bytedance.android.live.effect.h.b
    public void c(boolean z) {
        if (z) {
            c<Integer> cVar = com.bytedance.android.live.effect.base.a.a.f3844a;
            l.b(cVar, "LivePluginProperties.LIVE_FILTER_ID");
            if (l.a(((Number) ZeusTransformUtils.preCheckCast(cVar.getValue(), Number.class, "com.byted.broadcast.lite")).intValue(), 0) > 0) {
                IEffectPreviewListener iEffectPreviewListener = this.f4169c;
                if (iEffectPreviewListener == null) {
                    l.c("startLiveParamsListener");
                }
                c<Integer> cVar2 = com.bytedance.android.live.effect.base.a.a.f3844a;
                l.b(cVar2, "LivePluginProperties.LIVE_FILTER_ID");
                Object value = cVar2.getValue();
                l.b(value, "LivePluginProperties.LIVE_FILTER_ID.value");
                iEffectPreviewListener.a(((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue());
            }
        }
    }
}
