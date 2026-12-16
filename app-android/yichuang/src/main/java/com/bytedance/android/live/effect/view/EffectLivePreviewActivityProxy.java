package com.bytedance.android.live.effect.view;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.effect.LiveEffectSQLHelper;
import com.bytedance.android.live.effect.LiveSmallItemBeautyHelper;
import com.bytedance.android.live.effect.api.ILiveComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.live.effect.api.j;
import com.bytedance.android.live.effect.base.EffectEnterContext;
import com.bytedance.android.live.effect.base.setting.HookSettingKey;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettingKeys;
import com.bytedance.android.live.effect.composer.PreviewComposerHandler;
import com.bytedance.android.live.effect.cukaie.BeautyPanelHelper;
import com.bytedance.android.live.effect.cukaie.IBeautyPanelHelper;
import com.bytedance.android.live.effect.h;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.g;
import kotlin.jvm.internal.l;

/* compiled from: EffectLivePreviewActivityProxy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002*\u0002\u001e!\u0018\u0000 82\u00020\u00012\u00020\u0002:\u00018B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020'H\u0002J\b\u0010)\u001a\u00020'H\u0002J\b\u0010*\u001a\u00020'H\u0002J\b\u0010+\u001a\u00020'H\u0002J\u000e\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020\u000fJ\u0006\u0010.\u001a\u00020'J\u000e\u0010/\u001a\u00020'2\u0006\u00100\u001a\u00020\tJ\b\u00101\u001a\u00020'H\u0014J\b\u00102\u001a\u00020'H\u0014J\u0010\u00103\u001a\u00020'2\u0006\u00104\u001a\u00020\u000fH\u0016J\u000e\u00105\u001a\u00020'2\u0006\u00106\u001a\u000207R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0017\u001a\u0004\b\"\u0010#R\u000e\u0010%\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/bytedance/android/live/effect/view/EffectLivePreviewActivityProxy;", "Lcom/bytedance/android/live/effect/view/LiveEffectActivityProxy;", "Lcom/bytedance/android/live/effect/LiveFilterManager$RemoteFilterGetListener;", "activity", "Landroidx/fragment/app/FragmentActivity;", "startLiveParamsListener", "Lcom/bytedance/android/live/effect/view/IEffectPreviewListener;", "(Landroid/support/v4/app/FragmentActivity;Lcom/bytedance/android/live/effect/view/IEffectPreviewListener;)V", "beautyDismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "beautyHelper", "Lcom/bytedance/android/live/effect/cukaie/BeautyPanelHelper;", "insertEffect", "Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "isStartLive", "", "liveBeautyDialog", "Lcom/bytedance/android/live/effect/LiveBeautyFilterDialogFragment;", "liveEffectSQLHelper", "Lcom/bytedance/android/live/effect/LiveEffectSQLHelper;", "getLiveEffectSQLHelper", "()Lcom/bytedance/android/live/effect/LiveEffectSQLHelper;", "liveEffectSQLHelper$delegate", "Lkotlin/Lazy;", "onItemClickListener", "Lcom/bytedance/android/live/effect/adapter/LiveFilterAdapter$OnItemClickListener;", "getOnItemClickListener", "()Lcom/bytedance/android/live/effect/adapter/LiveFilterAdapter$OnItemClickListener;", "onItemClickListener$delegate", "panelShowListener", "com/bytedance/android/live/effect/view/EffectLivePreviewActivityProxy$panelShowListener$1", "Lcom/bytedance/android/live/effect/view/EffectLivePreviewActivityProxy$panelShowListener$1;", "stickerPreloadListener", "com/bytedance/android/live/effect/view/EffectLivePreviewActivityProxy$stickerPreloadListener$2$1", "getStickerPreloadListener", "()Lcom/bytedance/android/live/effect/view/EffectLivePreviewActivityProxy$stickerPreloadListener$2$1;", "stickerPreloadListener$delegate", "toolBeautyDialogShowing", "beautyDismiss", "", "clearInsertStickerTimeRecord", "handleStickerHop", "initComposerManager", "injectMonitor", "jumpToLive", "isVideo", "notifyEffectParams", "onBeautyClick", "listener", "onCreate", "onDestroy", "onGet", "success", "setLiveFilterPost", "pos", "", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class EffectLivePreviewActivityProxy extends LiveEffectActivityProxy implements h.b {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4165a = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private boolean f4166c;
    private IEffectPreviewListener d;
    private BeautyPanelHelper e;
    private final g f;
    private c g;

    /* compiled from: EffectLivePreviewActivityProxy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/live/effect/view/EffectLivePreviewActivityProxy$panelShowListener$1", "Lcom/bytedance/android/live/effect/cukaie/IBeautyPanelHelper$OnPanelShowListener;", "onDismiss", "", "onShow", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements IBeautyPanelHelper.a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveEffectSQLHelper a() {
        return (LiveEffectSQLHelper) ZeusTransformUtils.preCheckCast(this.f.a(), LiveEffectSQLHelper.class, "com.byted.broadcast.lite");
    }

    /* compiled from: EffectLivePreviewActivityProxy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/effect/view/EffectLivePreviewActivityProxy$Companion;", "", "()V", "STICKER_TAG_ICON_INSERT", "", "STICKER_TAG_ICON_RANDOM", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.live.effect.view.LiveEffectActivityProxy
    public void onCreate() {
        SettingKey<Boolean> settingKey = LiveEffectSettingKeys.ENABLE_EFFECT_TOOL_DIALOG;
        l.b(settingKey, "LiveEffectSettingKeys.ENABLE_EFFECT_TOOL_DIALOG");
        Boolean value = settingKey.getValue();
        l.b(value, "LiveEffectSettingKeys.EN…_EFFECT_TOOL_DIALOG.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !com.bytedance.android.live.m.b.b()) {
            BeautyPanelHelper beautyPanelHelper = new BeautyPanelHelper();
            this.e = beautyPanelHelper;
            if (beautyPanelHelper != null) {
                FragmentActivity fragmentActivity = this.f4170b;
                l.b(fragmentActivity, "mActivity");
                beautyPanelHelper.a(fragmentActivity);
            }
            BeautyPanelHelper beautyPanelHelper2 = this.e;
            if (beautyPanelHelper2 != null) {
                beautyPanelHelper2.a((IBeautyPanelHelper.a) ZeusTransformUtils.preCheckCast(this.g, IBeautyPanelHelper.a.class, "com.byted.broadcast.lite"));
            }
            BeautyPanelHelper beautyPanelHelper3 = this.e;
            if (beautyPanelHelper3 != null) {
                IEffectPreviewListener iEffectPreviewListener = this.d;
                if (iEffectPreviewListener == null) {
                    l.c("startLiveParamsListener");
                }
                beautyPanelHelper3.a(iEffectPreviewListener);
            }
        }
        h.a().c();
        h.a().a((h.b) ZeusTransformUtils.preCheckCast(this, h.b.class, "com.byted.broadcast.lite"));
        super.onCreate();
        b();
        SettingKey<Boolean> settingKey2 = LiveEffectSettingKeys.LIVE_STICKER_FAVORITE_ENABLE;
        l.b(settingKey2, "LiveEffectSettingKeys.LIVE_STICKER_FAVORITE_ENABLE");
        Boolean value2 = settingKey2.getValue();
        l.b(value2, "LiveEffectSettingKeys.LI…KER_FAVORITE_ENABLE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.live.effect.base.a.a.j.setValue(1);
        } else {
            com.bytedance.android.live.effect.base.a.a.j.setValue(0);
        }
        SettingKey<Boolean> settingKey3 = LiveEffectSettingKeys.ENABLE_EFFECT_TOOL_DIALOG;
        l.b(settingKey3, "LiveEffectSettingKeys.ENABLE_EFFECT_TOOL_DIALOG");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || com.bytedance.android.live.m.b.b()) {
            LiveSmallItemBeautyHelper.a(LiveEffectContext.f3807a.c().b(), (LiveSmallItemBeautyHelper.c) null, (String) null, new EffectEnterContext(0L, 0, 3, null), 3, (Object) null);
        }
        SettingKey<Boolean> settingKey4 = LiveEffectSettingKeys.ENABLE_EFFECT_TOOL_DIALOG;
        l.b(settingKey4, "LiveEffectSettingKeys.ENABLE_EFFECT_TOOL_DIALOG");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(settingKey4.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || com.bytedance.android.live.m.b.b()) {
            LiveEffectContext.f3807a.c().c().a(new EffectEnterContext(0L, 0, 3, null));
        }
        LiveEffectContext.f3807a.b().a((ILiveComposerManager.b) ZeusTransformUtils.preCheckCast(new b(), ILiveComposerManager.b.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: EffectLivePreviewActivityProxy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/effect/view/EffectLivePreviewActivityProxy$onCreate$1", "Lcom/bytedance/android/live/effect/api/ILiveComposerManager$CurrentStickerChangeListener;", "onChange", "", "isAdd", "", "panel", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements ILiveComposerManager.b {
        b() {
        }

        @Override // com.bytedance.android.live.effect.api.ILiveComposerManager.b
        public void a(boolean z, String str, Sticker sticker) {
            if (!z || sticker == null || !sticker.getGame() || StringUtils.isEmpty(sticker.getEffectId())) {
                return;
            }
            LiveEffectSQLHelper a2 = EffectLivePreviewActivityProxy.this.a();
            String effectId = sticker.getEffectId();
            if (effectId == null) {
                effectId = "";
            }
            int a3 = a2.a(effectId);
            LiveEffectSQLHelper a4 = EffectLivePreviewActivityProxy.this.a();
            String effectId2 = sticker.getEffectId();
            a4.a(effectId2 != null ? effectId2 : "", a3 + 1);
        }
    }

    @Override // com.bytedance.android.live.effect.view.LiveEffectActivityProxy
    public void onDestroy() {
        super.onDestroy();
        if (!this.f4166c) {
            LiveEffectContext.f3807a.b().c(StickerPanel.f3816c);
            LiveEffectContext.f3807a.c().f();
            LiveEffectContext.f3807a.b().a();
        } else {
            this.f4166c = false;
        }
        h.a().b((h.b) ZeusTransformUtils.preCheckCast(this, h.b.class, "com.byted.broadcast.lite"));
        BeautyPanelHelper beautyPanelHelper = this.e;
        if (beautyPanelHelper != null) {
            beautyPanelHelper.a();
        }
        this.e = (BeautyPanelHelper) ZeusTransformUtils.preCheckCast((Object) null, BeautyPanelHelper.class, "com.byted.broadcast.lite");
    }

    private final void b() {
        c();
        LiveEffectContext.f3807a.a().b().e().a(1, 0);
        ILiveComposerManager b2 = LiveEffectContext.f3807a.b();
        j.a b3 = new j.a().a(s.b(new String[]{StickerPanel.f3815b, StickerPanel.e, "beauty", StickerPanel.f3816c, StickerPanel.f})).b(s.a("effect_gift"));
        IEffectPreviewListener iEffectPreviewListener = this.d;
        if (iEffectPreviewListener == null) {
            l.c("startLiveParamsListener");
        }
        j a2 = b3.a((com.bytedance.android.live.effect.api.b) ZeusTransformUtils.preCheckCast(new PreviewComposerHandler(iEffectPreviewListener), com.bytedance.android.live.effect.api.b.class, "com.byted.broadcast.lite")).a(false).a();
        l.b(a2, "LiveComposerConfig.Build…\n                .build()");
        b2.a(a2);
    }

    private final void c() {
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.live.effect.base.a.a.m;
        l.b(cVar, "LivePluginProperties.LIVE_BEAUTY_SHARE_DATA_ENABLE");
        cVar.setValue(false);
        LiveEffectSettingKeys.LIVE_SMALL_BEAUTY_AB_GROUP.setHookValue(null);
        IEffectPreviewListener iEffectPreviewListener = this.d;
        if (iEffectPreviewListener == null) {
            l.c("startLiveParamsListener");
        }
        com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.live.effect.base.a.a.m;
        l.b(cVar2, "LivePluginProperties.LIVE_BEAUTY_SHARE_DATA_ENABLE");
        cVar2.setValue(iEffectPreviewListener.b());
        HookSettingKey<Integer> hookSettingKey = LiveEffectSettingKeys.LIVE_SMALL_BEAUTY_AB_GROUP;
        Integer c2 = iEffectPreviewListener.c();
        hookSettingKey.setHookValue((c2 == null || c2.intValue() != 0) ? iEffectPreviewListener.c() : null);
    }

    @Override // com.bytedance.android.live.effect.h.b
    public void c(boolean z) {
        IEffectPreviewListener iEffectPreviewListener = this.d;
        if (iEffectPreviewListener == null) {
            l.c("startLiveParamsListener");
        }
        if (iEffectPreviewListener.a()) {
            IEffectPreviewListener iEffectPreviewListener2 = this.d;
            if (iEffectPreviewListener2 == null) {
                l.c("startLiveParamsListener");
            }
            com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.live.effect.base.a.a.f3844a;
            l.b(cVar, "LivePluginProperties.LIVE_FILTER_ID");
            Object value = cVar.getValue();
            l.b(value, "LivePluginProperties.LIVE_FILTER_ID.value");
            iEffectPreviewListener2.a(((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue());
        }
    }
}
