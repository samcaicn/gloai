package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.j;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.model.VCDCoinBean;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AirdropGiftBottomWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001$B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0012\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0016J\u001f\u0010\u001b\u001a\u00020\u00162\u0010\u0010\u001c\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001e\u0018\u00010\u001dH\u0016¢\u0006\u0002\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00162\u0010\u0010\u001c\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001e\u0018\u00010\u001dH\u0016¢\u0006\u0002\u0010\u001fJ\b\u0010!\u001a\u00020\u0016H\u0016J\b\u0010\"\u001a\u00020\u0016H\u0016J\b\u0010#\u001a\u00020\u0016H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/AirdropGiftBottomWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroid/view/View$OnClickListener;", "viewModelManager", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftViewModelManager;", "(Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftViewModelManager;)V", "airdropGiftConfig", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/AirdropGiftConfig;", "chargeArrow", "Landroid/view/View;", "chargeLayout", "iconView", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mWebDialog", "Lcom/bytedance/android/live/core/widget/BaseDialogFragment;", "questionIcon", "rechargeView", "Landroid/widget/TextView;", "tipView", "getLayoutId", "", "handleStateChange", "", "state", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftDialogState;", "onClick", v.a, "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onResume", "onUnload", "updateRechargeButton", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AirdropGiftBottomWidget extends LiveRecyclableWidget implements View.OnClickListener {
    public static final a a = new a(null);
    private TextView b;
    private HSImageView c;
    private View d;
    private View e;
    private TextView f;
    private View g;
    private com.bytedance.android.livesdk.gift.platform.airdropgift.a h;
    private com.bytedance.android.live.core.widget.a i;
    private final com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i j;

    /* compiled from: AirdropGiftBottomWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "t", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftDialogState;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Observer<com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c> {
        c() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c cVar) {
            AirdropGiftBottomWidget.this.a(cVar);
        }
    }

    public AirdropGiftBottomWidget(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i iVar) {
        l.d(iVar, "viewModelManager");
        this.j = iVar;
    }

    /* compiled from: AirdropGiftBottomWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/AirdropGiftBottomWidget$Companion;", "", "()V", "TAG", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void a(Object[] objArr) {
        this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.recharge_view, "id", "recharge_view")), TextView.class, "com.byted.broadcast.lite");
        this.e = findViewById(ZeusTransformUtils.mapRes(R.id.recharge_arrow, "id", "recharge_arrow"));
        this.c = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.coin_icon, "id", "coin_icon")), HSImageView.class, "com.byted.broadcast.lite");
        this.d = findViewById(ZeusTransformUtils.mapRes(R.id.charge_layout, "id", "charge_layout"));
        this.f = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tip_tv, "id", "tip_tv")), TextView.class, "com.byted.broadcast.lite");
        this.g = findViewById(ZeusTransformUtils.mapRes(R.id.iv_question, "id", "iv_question"));
    }

    public void b(Object[] objArr) {
        b();
        this.j.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer<com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c>) ZeusTransformUtils.preCheckCast(new c(), Observer.class, "com.byted.broadcast.lite"));
        View view = this.d;
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View view2 = this.g;
        if (view2 != null) {
            view2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar = (com.bytedance.android.livesdk.gift.platform.airdropgift.a) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_airdrop_gift_config"), com.bytedance.android.livesdk.gift.platform.airdropgift.a.class, "com.byted.broadcast.lite");
        this.h = aVar;
        if (aVar != null) {
            TextView textView = this.f;
            if (textView != null) {
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(aVar.f, CharSequence.class, "com.byted.broadcast.lite"));
            }
            View view3 = this.g;
            if (view3 != null) {
                view3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(aVar, this), View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* compiled from: AirdropGiftBottomWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/AirdropGiftBottomWidget$onLoad$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        final /* synthetic */ com.bytedance.android.livesdk.gift.platform.airdropgift.a a;
        final /* synthetic */ AirdropGiftBottomWidget b;

        b(com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar, AirdropGiftBottomWidget airdropGiftBottomWidget) {
            this.a = aVar;
            this.b = airdropGiftBottomWidget;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.a.b() != null) {
                ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).actionHandler().handle(this.b.context, this.a.b());
            }
        }
    }

    public void a_() {
        this.j.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.core.widget.a aVar = this.i;
        if (aVar != null) {
            aVar.dismissAllowingStateLoss();
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_airdrop_gift_bottom_widget, "layout", "ttlive_airdrop_gift_bottom_widget");
    }

    public void onResume() {
        super.onResume();
        this.j.a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(9, null));
    }

    private final void b() {
        com.bytedance.android.live.wallet.b walletCenter;
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        long b2 = (iWalletService == null || (walletCenter = iWalletService.walletCenter()) == null) ? 0L : walletCenter.b();
        boolean d = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d();
        if (b2 <= 0 || !d) {
            TextView textView = this.b;
            if (textView != null) {
                textView.setText(ZeusTransformUtils.mapRes(R.string.ttlive_title_charge, "string", "ttlive_title_charge"));
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context, "context");
                textView.setTextColor(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_gift_bottom_recharge_color, "color", "ttlive_gift_bottom_recharge_color")));
                textView.setTextSize(1, 14.0f);
            }
            HSImageView hSImageView = this.c;
            if (hSImageView != null) {
                hSImageView.setVisibility(8);
            }
            View view = this.e;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(j.i(b2), CharSequence.class, "com.byted.broadcast.lite"));
            Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context2, "context");
            textView2.setTextColor(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_gift_bottom_diamond_color, "color", "ttlive_gift_bottom_diamond_color")));
            textView2.setTextSize(1, 16.0f);
        }
        HSImageView hSImageView2 = this.c;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(0);
        }
        if (ZeusTransformUtils.instanceOf(this.c, ImageView.class)) {
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(this.c, ImageView.class, "com.byted.broadcast.lite");
            SettingKey<VCDCoinBean> settingKey = LiveSettingKeys.LIVE_VCD_COIN_BEAN;
            l.b(settingKey, "LiveSettingKeys.LIVE_VCD_COIN_BEAN");
            Object value = settingKey.getValue();
            l.b(value, "LiveSettingKeys.LIVE_VCD_COIN_BEAN.value");
            com.bytedance.android.livesdk.chatroom.utils.l.a(imageView, ((VCDCoinBean) ZeusTransformUtils.preCheckCast(value, VCDCoinBean.class, "com.byted.broadcast.lite")).getCoinImageModel());
        }
        View view2 = this.e;
        if (view2 != null) {
            view2.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c cVar) {
        if (cVar != null) {
            b();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Integer valueOf = v != null ? Integer.valueOf(v.getId()) : null;
        int mapRes = ZeusTransformUtils.mapRes(R.id.charge_layout, "id", "charge_layout");
        if (valueOf != null && valueOf.intValue() == mapRes) {
            this.j.a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(8, null));
        }
    }
}
