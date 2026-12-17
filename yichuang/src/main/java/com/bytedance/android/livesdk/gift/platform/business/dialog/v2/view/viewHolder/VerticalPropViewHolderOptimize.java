package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.LiveGiftComboViewNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: VerticalPropViewHolderOptimize.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0014\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\bH\u0016J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u000e\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\bR\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/viewHolder/VerticalPropViewHolderOptimize;", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/viewHolder/VerticalGiftViewHolderOptimize;", "itemView", "Landroid/view/View;", "viewModel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;", "(Landroid/view/View;Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftViewModelManager;)V", "diamondCount", "", "getDiamondCount", "()I", "mProp", "Lcom/bytedance/android/livesdk/gift/model/Prop;", "mPropCountTv", "Landroid/widget/TextView;", "bindView", "", "absPanel", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel;", "handleComboCount", "initOperation", "onSendMultiGift", "onSingleClick", "source", "setGuideHintHasShown", "shouldShowGuide", "", "toggleSelected", "type", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/ui/panel/AbsPanel$GiftPanelSelectType;", "updateCount", "count", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VerticalPropViewHolderOptimize extends VerticalGiftViewHolderOptimize {
    private Prop b;
    private final TextView c;

    /* compiled from: VerticalPropViewHolderOptimize.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends m implements Function0<ab> {
        a() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            VerticalPropViewHolderOptimize.this.getP().setAlpha(0.32f);
            VerticalPropViewHolderOptimize.this.a(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalPropViewHolderOptimize(View view, r rVar) {
        super(view, rVar);
        l.d(view, "itemView");
        l.d(rVar, "viewModel");
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.prop_count, "id", "prop_count"));
        l.b(findViewById, "itemView.findViewById(R.id.prop_count)");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalGiftViewHolderOptimize, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.n, com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b
    public void a(b<?> bVar) {
        Boolean bool;
        Prop prop;
        q<Map<Long, Long>> q;
        Map map;
        q<Map<Long, Long>> q2;
        Map map2;
        l.d(bVar, "absPanel");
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
                    l.a();
                }
                bool = Boolean.valueOf(map2.containsKey(Long.valueOf(prop2.id)));
            }
            if (bool == null) {
                l.a();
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

    public final void b(int i) {
        Prop prop = this.b;
        if (prop != null) {
            prop.count = i;
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalGiftViewHolderOptimize
    public int j() {
        Prop prop = this.b;
        if (prop != null) {
            return prop.diamond;
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalGiftViewHolderOptimize
    public void a(b.a aVar) {
        l.d(aVar, "type");
        LiveGiftComboViewNew e = e();
        if ((e == null || e.d()) && aVar != b.a.IDLE) {
            return;
        }
        super.a(aVar);
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.c, View.class, "com.byted.broadcast.lite"), aVar == b.a.IDLE ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0116  */
    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalGiftViewHolderOptimize
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i() {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalPropViewHolderOptimize.i():void");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalGiftViewHolderOptimize
    public void a(int i) {
        LiveGiftComboViewNew e = e();
        if (e != null && e.c()) {
            super.a(i);
        } else {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_prop_count_error_title, "string", "ttlive_live_prop_count_error_title"));
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalGiftViewHolderOptimize
    public boolean o() {
        if (m()) {
            c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.al;
            l.b(cVar, "LivePluginProperties.GROUP_GIFT_PROP_GUIDE_HINT");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalGiftViewHolderOptimize
    public void l() {
        super.l();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalGiftViewHolderOptimize
    public void p() {
        Prop prop = this.b;
        if (prop != null && prop.count > 0) {
            prop.count--;
        }
        TextView textView = this.c;
        View view = this.itemView;
        l.b(view, "itemView");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_prop_num, "string", "ttlive_live_gift_prop_num");
        Object[] objArr = new Object[1];
        Prop prop2 = this.b;
        if (prop2 == null) {
            l.a();
        }
        objArr[0] = Integer.valueOf(prop2.count);
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(context.getString(mapRes, objArr), CharSequence.class, "com.byted.broadcast.lite"));
        this.c.setVisibility(0);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.viewHolder.VerticalGiftViewHolderOptimize
    public void n() {
        c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.al;
        l.b(cVar, "LivePluginProperties.GROUP_GIFT_PROP_GUIDE_HINT");
        cVar.setValue(true);
    }
}
