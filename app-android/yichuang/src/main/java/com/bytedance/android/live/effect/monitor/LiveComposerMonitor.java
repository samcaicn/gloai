package com.bytedance.android.live.effect.monitor;

import com.bytedance.android.live.effect.LiveComposerUtils;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.live.effect.base.a.a;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettingKeys;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LiveComposerMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\bJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u000bJ\u0016\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0015\u001a\u00020\u000bH\u0007J\b\u0010\u0016\u001a\u00020\u000bH\u0007¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/effect/monitor/LiveComposerMonitor;", "", "()V", "getCurrentStickerVideoValue", "", "panel", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "effectValue", "isSubStickerUsed", "", "parentResId", "resId", "saveSelectedChildResId", "", "updateCurrentSticker", "value", "", "updateSubSelected", "updateStickerSelectedStatus", "useNewStyle", "useShareData", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.h.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveComposerMonitor {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveComposerMonitor f4001a = new LiveComposerMonitor();

    private LiveComposerMonitor() {
    }

    public static /* synthetic */ void a(LiveComposerMonitor liveComposerMonitor, String str, Sticker sticker, int i, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        liveComposerMonitor.a(str, sticker, i, z);
    }

    public final void a(String str, Sticker sticker, int i, boolean z) {
        IHostAction iHostAction;
        IHostAction.IBeautyValueChangeService beautyValueChangeService;
        IHostAction.IBeautyValueChangeService beautyValueChangeService2;
        l.d(str, "panel");
        l.d(sticker, "sticker");
        if (a() && !(!l.a(str, StickerPanel.e))) {
            float b2 = LiveComposerUtils.b(sticker.getSmallItemConfig(), i);
            IHostAction iHostAction2 = (IHostAction) ZeusTransformUtils.preCheckCast(e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite");
            if (iHostAction2 != null && (beautyValueChangeService2 = iHostAction2.getBeautyValueChangeService()) != null) {
                Effect effect = sticker.getEffect();
                beautyValueChangeService2.saveComposerValue((String) null, effect != null ? effect.getResourceId() : null, sticker.getVideoTag(), b2);
            }
            if (!sticker.isSubItem() || !z || (iHostAction = (IHostAction) ZeusTransformUtils.preCheckCast(e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")) == null || (beautyValueChangeService = iHostAction.getBeautyValueChangeService()) == null) {
                return;
            }
            String parentResId = sticker.getParentResId();
            Effect effect2 = sticker.getEffect();
            beautyValueChangeService.saveSelectedChildResId((String) null, parentResId, effect2 != null ? effect2.getResourceId() : null);
        }
    }

    public final void a(Sticker sticker) {
        IHostAction iHostAction;
        IHostAction.IBeautyValueChangeService beautyValueChangeService;
        l.d(sticker, "sticker");
        if (a()) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(sticker.getParentResId(), CharSequence.class, "com.byted.broadcast.lite");
            if ((charSequence == null || charSequence.length() == 0) || (iHostAction = (IHostAction) ZeusTransformUtils.preCheckCast(e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")) == null || (beautyValueChangeService = iHostAction.getBeautyValueChangeService()) == null) {
                return;
            }
            String parentResId = sticker.getParentResId();
            Effect effect = sticker.getEffect();
            beautyValueChangeService.saveSelectedChildResId((String) null, parentResId, effect != null ? effect.getResourceId() : null);
        }
    }

    public final float a(String str, Sticker sticker, float f) {
        IHostAction.IBeautyValueChangeService beautyValueChangeService;
        l.d(str, "panel");
        l.d(sticker, "sticker");
        if ((!l.a(str, StickerPanel.e)) || !a()) {
            return f;
        }
        float c2 = LiveComposerUtils.c(sticker.getSmallItemConfig(), LiveComposerUtils.a(sticker.getSmallItemConfig(), f));
        IHostAction iHostAction = (IHostAction) ZeusTransformUtils.preCheckCast(e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite");
        if (iHostAction != null && (beautyValueChangeService = iHostAction.getBeautyValueChangeService()) != null) {
            Effect effect = sticker.getEffect();
            c2 = beautyValueChangeService.getComposerValue((String) null, effect != null ? effect.getResourceId() : null, sticker.getVideoTag(), c2);
        }
        return LiveComposerUtils.a(sticker, LiveComposerUtils.c(sticker.getSmallItemConfig(), c2));
    }

    @JvmStatic
    public static final boolean a() {
        c<Boolean> cVar = a.m;
        l.b(cVar, "LivePluginProperties.LIVE_BEAUTY_SHARE_DATA_ENABLE");
        Object value = cVar.getValue();
        l.b(value, "LivePluginProperties.LIV…Y_SHARE_DATA_ENABLE.value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    @JvmStatic
    public static final boolean b() {
        c<Boolean> cVar = a.m;
        l.b(cVar, "LivePluginProperties.LIVE_BEAUTY_SHARE_DATA_ENABLE");
        if (((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return false;
        }
        LiveEffectSettingKeys.LIVE_SMALL_BEAUTY_AB_GROUP.getHookValue();
        return false;
    }
}
