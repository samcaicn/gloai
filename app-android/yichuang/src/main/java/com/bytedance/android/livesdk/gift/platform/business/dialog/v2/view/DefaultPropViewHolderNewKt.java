package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.LiveGiftComboViewNew;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.u;

/* compiled from: DefaultPropViewHolderNewKt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0014\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\u0010H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u000e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\bR\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/DefaultPropViewHolderNewKt;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/DefaultGiftViewHolderNewKt;", "itemView", "Landroid/view/View;", "viewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "(Landroid/view/View;Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;)V", "diamondCount", "", "getDiamondCount", "()I", "mProp", "Lcom/bytedance/android/livesdk/gift/model/Prop;", "mPropCountTv", "Landroid/widget/TextView;", "bindView", "", "absPanel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "handleComboCount", "initOperation", "onSingleClick", "source", "setGuideHintHasShown", "shouldShowGuide", "", "toggleSelected", "type", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel$GiftPanelSelectType;", "updateCount", "count", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DefaultPropViewHolderNewKt extends DefaultGiftViewHolderNewKt {
    private Prop b;
    private final TextView c;

    /* compiled from: DefaultPropViewHolderNewKt.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<ab> {
        a() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            DefaultPropViewHolderNewKt.this.getO().setAlpha(0.32f);
            DefaultPropViewHolderNewKt.this.a(false);
        }
    }

    /* compiled from: DefaultPropViewHolderNewKt.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<ab> {
        b() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            DefaultPropViewHolderNewKt.this.getO().setAlpha(0.32f);
            DefaultPropViewHolderNewKt.this.a(false);
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.DefaultGiftViewHolderNewKt, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.n, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b
    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        Boolean bool;
        Prop prop;
        q<Map<Long, Long>> q;
        Map map;
        q<Map<Long, Long>> q2;
        Map map2;
        kotlin.jvm.internal.l.d(bVar, "absPanel");
        if (ZeusTransformUtils.instanceOf(bVar.y(), Prop.class)) {
            Object y = bVar.y();
            if (y == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.Prop");
            }
            this.b = (Prop) ZeusTransformUtils.preCheckCast(y, Prop.class, "com.byted.broadcast.lite");
            GiftContext a2 = com.bytedance.android.livesdk.gift.util.a.a();
            if (a2 == null || (q2 = a2.q()) == null || (map2 = (Map) ZeusTransformUtils.preCheckCast(q2.c(), Map.class, "com.byted.broadcast.lite")) == null) {
                bool = null;
            } else {
                Prop prop2 = this.b;
                if (prop2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                bool = Boolean.valueOf(map2.containsKey(Long.valueOf(prop2.id)));
            }
            if (bool == null) {
                kotlin.jvm.internal.l.a();
            }
            if (bool.booleanValue() && (prop = this.b) != null) {
                GiftContext a3 = com.bytedance.android.livesdk.gift.util.a.a();
                if (a3 != null && (q = a3.q()) != null && (map = (Map) ZeusTransformUtils.preCheckCast(q.c(), Map.class, "com.byted.broadcast.lite")) != null) {
                    Prop prop3 = this.b;
                    r1 = (Long) ZeusTransformUtils.preCheckCast(map.get(prop3 != null ? Long.valueOf(prop3.id) : null), Long.class, "com.byted.broadcast.lite");
                }
                prop.nextExpire = r1.longValue();
            }
        }
        super.a(bVar);
    }

    public final void a(int i) {
        Prop prop = this.b;
        if ((prop != null ? prop.count : 0) > i) {
            Prop prop2 = this.b;
            if (prop2 != null) {
                prop2.count = i;
            }
            TextView textView = this.c;
            View view = this.itemView;
            kotlin.jvm.internal.l.b(view, "itemView");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_num, "string", "ttlive_live_gift_prop_num");
            Object[] objArr = new Object[1];
            Prop prop3 = this.b;
            objArr[0] = prop3 != null ? Integer.valueOf(prop3.count) : null;
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(context.getString(mapRes, objArr), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.DefaultGiftViewHolderNewKt
    public int j() {
        Prop prop = this.b;
        if (prop != null) {
            return prop.diamond;
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.DefaultGiftViewHolderNewKt
    public void a(b.a aVar) {
        kotlin.jvm.internal.l.d(aVar, "type");
        LiveGiftComboViewNew h = h();
        if ((h == null || h.d()) && aVar != b.a.IDLE) {
            return;
        }
        super.a(aVar);
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.c, View.class, "com.byted.broadcast.lite"), aVar == b.a.IDLE ? 0 : 8);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.DefaultGiftViewHolderNewKt
    public void i() {
        boolean z;
        if (this.b == null) {
            return;
        }
        getP().a();
        TextView textView = this.c;
        View view = this.itemView;
        kotlin.jvm.internal.l.b(view, "itemView");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_num, "string", "ttlive_live_gift_prop_num");
        Object[] objArr = new Object[1];
        Prop prop = this.b;
        if (prop == null) {
            kotlin.jvm.internal.l.a();
        }
        objArr[0] = Integer.valueOf(prop.count);
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(context.getString(mapRes, objArr), CharSequence.class, "com.byted.broadcast.lite"));
        this.c.setVisibility(0);
        View view2 = this.itemView;
        kotlin.jvm.internal.l.b(view2, "itemView");
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_GIFT_LABEL_AND_TAB_SCROLL_OPTIMIZE;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_GIF…L_AND_TAB_SCROLL_OPTIMIZE");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_GIF…TAB_SCROLL_OPTIMIZE.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                Prop prop2 = this.b;
                if (prop2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (prop2.nextExpire > 0) {
                    Prop prop3 = this.b;
                    if (prop3 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    long j = prop3.nextExpire;
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    Prop prop4 = this.b;
                    if (prop4 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    long nowTimeDiff = j - (currentTimeMillis + prop4.getNowTimeDiff());
                    z = nowTimeDiff <= 0;
                    GiftLabelTextView c = getN();
                    Prop prop5 = this.b;
                    if (prop5 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    long j2 = prop5.nextExpire;
                    Prop prop6 = this.b;
                    if (prop6 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    c.b(j2, prop6.getNowTimeDiff(), (Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, "com.byted.broadcast.lite"));
                    getN().setVisibility(0);
                    SettingKey<Integer> settingKey2 = LiveSettingKeys.LIVE_GIFTPANEL_PROPERTY_EXPIRE_REMIND_II;
                    kotlin.jvm.internal.l.b(settingKey2, "LiveSettingKeys.LIVE_GIF…PROPERTY_EXPIRE_REMIND_II");
                    if (kotlin.jvm.internal.l.a(((Number) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Number.class, "com.byted.broadcast.lite")).intValue(), 0) > 0 && nowTimeDiff < 86400) {
                        getN().setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_gift_highlight_label_text, "drawable", "ttlive_bg_gift_highlight_label_text")));
                    }
                } else {
                    getN().setVisibility(8);
                    z = false;
                }
            } else {
                Prop prop7 = this.b;
                if (prop7 == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (prop7.nextExpire > 0) {
                    Prop prop8 = this.b;
                    if (prop8 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    long j3 = prop8.nextExpire;
                    long currentTimeMillis2 = System.currentTimeMillis() / 1000;
                    Prop prop9 = this.b;
                    if (prop9 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    z = j3 - (currentTimeMillis2 + prop9.getNowTimeDiff()) <= 0;
                    GiftCountDownTextView e = getP();
                    Prop prop10 = this.b;
                    if (prop10 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    long j4 = prop10.nextExpire;
                    Prop prop11 = this.b;
                    if (prop11 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    e.b(j4, prop11.getNowTimeDiff(), (Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, "com.byted.broadcast.lite"));
                    getP().setVisibility(0);
                } else {
                    getP().setVisibility(8);
                    z = false;
                }
            }
            Prop prop12 = this.b;
            if (prop12 == null) {
                kotlin.jvm.internal.l.a();
            }
            if (prop12.count <= 0 || z) {
                getO().setAlpha(0.32f);
                a(false);
            } else {
                getO().setAlpha(1.0f);
                a(true);
            }
        }
    }
}
