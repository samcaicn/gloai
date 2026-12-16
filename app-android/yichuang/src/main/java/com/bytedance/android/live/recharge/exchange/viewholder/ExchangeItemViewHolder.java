package com.bytedance.android.live.recharge.exchange.viewholder;

import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.recharge.exchange.adapter.OnDealHolderSelectedListener;
import com.bytedance.android.live.recharge.exchange.util.ExchangeUtils;
import com.bytedance.android.live.recharge.util.LiveRechargeUtils;
import com.bytedance.android.live.recharge.view.DiamondFitTextView;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.bytedance.android.livesdkapi.model.VCDCoinBean;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ExchangeItemViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/viewholder/ExchangeItemViewHolder;", "Lcom/bytedance/android/live/recharge/exchange/viewholder/AbsRechargeViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "mDiamond", "Lcom/bytedance/android/live/recharge/view/DiamondFitTextView;", "mExchangeItemLayout", "Landroid/widget/RelativeLayout;", "mPrice", "Landroid/widget/TextView;", "mTopDesc", "mTopDescNew", "bind", "", "chargeDeal", "Lcom/bytedance/android/livesdkapi/depend/model/ChargeDeal;", "position", "", "initSelectId", "", "onViewSelected", "onViewUnSelected", "Companion", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.exchange.f.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ExchangeItemViewHolder extends AbsRechargeViewHolder {
    public static final a a = new a(null);
    private TextView b;
    private DiamondFitTextView c;
    private TextView d;
    private RelativeLayout e;
    private TextView f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExchangeItemViewHolder(View view) {
        super(view);
        l.d(view, "itemView");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.top_desc, "id", "top_desc")), TextView.class, "com.byted.broadcast.lite");
        this.c = (DiamondFitTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.diamond, "id", "diamond")), DiamondFitTextView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.discount_price, "id", "discount_price")), TextView.class, "com.byted.broadcast.lite");
        this.e = (RelativeLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.exchange_item_Layout, "id", "exchange_item_Layout")), RelativeLayout.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.top_desc_new, "id", "top_desc_new")), TextView.class, "com.byted.broadcast.lite");
    }

    /* compiled from: ExchangeItemViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/viewholder/ExchangeItemViewHolder$Companion;", "", "()V", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.f.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.live.recharge.exchange.viewholder.AbsRechargeViewHolder
    public void a(ChargeDeal chargeDeal, int i, long j) {
        l.d(chargeDeal, "chargeDeal");
        super.a(chargeDeal, i, j);
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(chargeDeal.getDescribe(), CharSequence.class, "com.byted.broadcast.lite"))) {
            if (LiveRechargeUtils.a.d()) {
                TextView textView = this.f;
                if (textView != null) {
                    ay.c((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"));
                }
                TextView textView2 = this.f;
                if (textView2 != null) {
                    textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(chargeDeal.getDescribe(), CharSequence.class, "com.byted.broadcast.lite"));
                }
            } else {
                TextView textView3 = this.b;
                if (textView3 != null) {
                    ay.c((View) ZeusTransformUtils.preCheckCast(textView3, View.class, "com.byted.broadcast.lite"));
                }
                TextView textView4 = this.b;
                if (textView4 != null) {
                    textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(chargeDeal.getDescribe(), CharSequence.class, "com.byted.broadcast.lite"));
                }
            }
        } else {
            TextView textView5 = this.b;
            if (textView5 != null) {
                ay.a((View) ZeusTransformUtils.preCheckCast(textView5, View.class, "com.byted.broadcast.lite"));
            }
            TextView textView6 = this.f;
            if (textView6 != null) {
                ay.a((View) ZeusTransformUtils.preCheckCast(textView6, View.class, "com.byted.broadcast.lite"));
            }
        }
        SettingKey<VCDCoinBean> settingKey = LiveSettingKeys.LIVE_VCD_COIN_BEAN;
        l.b(settingKey, "LiveSettingKeys.LIVE_VCD_COIN_BEAN");
        Object value = settingKey.getValue();
        l.b(value, "LiveSettingKeys.LIVE_VCD_COIN_BEAN.value");
        String shortCoin = ((VCDCoinBean) ZeusTransformUtils.preCheckCast(value, VCDCoinBean.class, "com.byted.broadcast.lite")).getShortCoin();
        RelativeLayout relativeLayout = this.e;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_cash_exchange_item, "drawable", "ttlive_bg_cash_exchange_item"));
        }
        if (LiveRechargeUtils.a.d()) {
            DiamondFitTextView diamondFitTextView = this.c;
            if (diamondFitTextView != null) {
                diamondFitTextView.a(String.valueOf(chargeDeal.getDiamondCount()), shortCoin, ZeusTransformUtils.mapRes(R.color.ttlive_cash_exchange_panel_cell_text_new, "color", "ttlive_cash_exchange_panel_cell_text_new"), false);
            }
            TextView textView7 = this.d;
            if (textView7 != null) {
                textView7.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_price_new, "string", "ttlive_cash_exchange_price_new"), new Object[]{ExchangeUtils.a.a(chargeDeal.getPrice())}), CharSequence.class, "com.byted.broadcast.lite"));
            }
        } else {
            DiamondFitTextView diamondFitTextView2 = this.c;
            if (diamondFitTextView2 != null) {
                diamondFitTextView2.a(String.valueOf(chargeDeal.getDiamondCount()), shortCoin, ZeusTransformUtils.mapRes(R.color.ttlive_cash_exchange_panel_cell_text, "color", "ttlive_cash_exchange_panel_cell_text"), true);
            }
            TextView textView8 = this.d;
            if (textView8 != null) {
                textView8.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_price, "string", "ttlive_cash_exchange_price"), new Object[]{ExchangeUtils.a.a(chargeDeal.getPrice())}), CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        this.itemView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        if (chargeDeal.getId() == j) {
            d();
        }
    }

    /* compiled from: ExchangeItemViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.f.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ExchangeItemViewHolder.this.d();
        }
    }

    public void d() {
        View view = this.itemView;
        l.b(view, "itemView");
        view.setSelected(true);
        OnDealHolderSelectedListener b2 = getC();
        if (b2 != null) {
            b2.a((AbsRechargeViewHolder) ZeusTransformUtils.preCheckCast(this, AbsRechargeViewHolder.class, "com.byted.broadcast.lite"), getB());
        }
    }

    @Override // com.bytedance.android.live.recharge.exchange.viewholder.AbsRechargeViewHolder
    public void c() {
        View view = this.itemView;
        l.b(view, "itemView");
        view.setSelected(false);
    }
}
