package com.bytedance.android.live.effect.template;

import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.effect.base.EffectEnterContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: BeautyTemplate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/effect/template/BeautyTemplate;", "", "resetView", "Landroid/view/View;", "beautySeekBar", "Lcom/bytedance/android/live/effect/base/AdjustPercentBar;", "itemLayoutId", "", "subItemLayoutId", "(Landroid/view/View;Lcom/bytedance/android/live/effect/base/AdjustPercentBar;II)V", "getBeautySeekBar", "()Lcom/bytedance/android/live/effect/base/AdjustPercentBar;", "enterContext", "Lcom/bytedance/android/live/effect/base/EffectEnterContext;", "getEnterContext", "()Lcom/bytedance/android/live/effect/base/EffectEnterContext;", "setEnterContext", "(Lcom/bytedance/android/live/effect/base/EffectEnterContext;)V", "getItemLayoutId", "()I", "getResetView", "()Landroid/view/View;", "getSubItemLayoutId", "setEnterSourceContext", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.i.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class BeautyTemplate {

    /* renamed from: a, reason: collision with root package name */
    private EffectEnterContext f4009a;

    /* renamed from: b, reason: collision with root package name */
    private final View f4010b;

    /* renamed from: c, reason: collision with root package name */
    private final AdjustPercentBar f4011c;
    private final int d;
    private final int e;

    public BeautyTemplate() {
        this(null, null, 0, 0, 15, null);
    }

    public BeautyTemplate(View view, AdjustPercentBar adjustPercentBar, int i, int i2) {
        this.f4010b = view;
        this.f4011c = adjustPercentBar;
        this.d = i;
        this.e = i2;
    }

    public /* synthetic */ BeautyTemplate(View view, AdjustPercentBar adjustPercentBar, int i, int i2, int i3, g gVar) {
        this((i3 & 1) != 0 ? (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite") : view, (i3 & 2) != 0 ? (AdjustPercentBar) ZeusTransformUtils.preCheckCast((Object) null, AdjustPercentBar.class, "com.byted.broadcast.lite") : adjustPercentBar, (i3 & 4) != 0 ? ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_external_beauty_small_item, "layout", "ttlive_effect_item_external_beauty_small_item") : i, (i3 & 8) != 0 ? ZeusTransformUtils.mapRes(R.layout.ttlive_effect_item_beauty_small_item, "layout", "ttlive_effect_item_beauty_small_item") : i2);
    }

    /* renamed from: b, reason: from getter */
    public final View getF4010b() {
        return this.f4010b;
    }

    /* renamed from: c, reason: from getter */
    public final AdjustPercentBar getF4011c() {
        return this.f4011c;
    }

    /* renamed from: d, reason: from getter */
    public final int getD() {
        return this.d;
    }

    /* renamed from: e, reason: from getter */
    public final int getE() {
        return this.e;
    }

    /* renamed from: a, reason: from getter */
    public final EffectEnterContext getF4009a() {
        return this.f4009a;
    }

    public final BeautyTemplate a(EffectEnterContext effectEnterContext) {
        this.f4009a = effectEnterContext;
        return this;
    }
}
