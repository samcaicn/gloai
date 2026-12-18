package com.bytedance.android.live.recharge.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.recharge.ICashExchangeWidget;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.exchange.util.ExchangeUtils;
import com.bytedance.android.live.recharge.exchange.util.LiveCashExchangeLogHelper;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.util.LiveRechargeUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.ab;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.setting.HostSettingKey;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: CashExchangeWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 !2\u00020\u0001:\u0001!B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u001d\u0010\u0015\u001a\u00020\u00122\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0016¢\u0006\u0002\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u00122\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017H\u0016¢\u0006\u0002\u0010\u0019J\b\u0010\u001b\u001a\u00020\u0012H\u0016J\b\u0010\u001c\u001a\u00020\u0012H\u0002J\b\u0010\u001d\u001a\u00020\u0012H\u0002J\u0010\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/bytedance/android/live/recharge/widget/CashExchangeWidget;", "Lcom/bytedance/android/live/recharge/ICashExchangeWidget;", "()V", "mCashExchange", "Landroid/widget/TextView;", "mDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mExchangeContainer", "Landroid/view/View;", "mExchangeDesc", "mExchangeTitle", "mPopup", "Lcom/bytedance/android/livesdk/popup/LivePopup;", "getLayoutId", "", "isLogin", "", "onEvent", "", "event", "Lcom/bytedance/android/livesdk/chatroom/event/LiveLoginEvent;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "openCashExchangeDialog", "showGuidePopupIfNeeded", "updateExchangeInfo", "info", "Lcom/bytedance/android/live/recharge/model/ExchangeInfo;", "Companion", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CashExchangeWidget extends ICashExchangeWidget {
    public static final a a = new a(null);
    private View b;
    private TextView c;
    private TextView d;
    private TextView e;
    private com.bytedance.android.livesdk.popup.c f;
    private final CompositeDisposable g = new CompositeDisposable();

    /* compiled from: CashExchangeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "liveLoginEvent", "Lcom/bytedance/android/livesdk/chatroom/event/LiveLoginEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<ab> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((ab) ZeusTransformUtils.preCheckCast(obj, ab.class, "com.byted.broadcast.lite"));
        }

        public final void a(ab abVar) {
            CashExchangeWidget.this.a(abVar);
        }
    }

    /* compiled from: CashExchangeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Throwable> {
        public static final d a = new d();

        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            j.b();
        }
    }

    /* compiled from: CashExchangeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "info", "Lcom/bytedance/android/live/recharge/model/ExchangeInfo;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<ExchangeInfo> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((ExchangeInfo) ZeusTransformUtils.preCheckCast(obj, ExchangeInfo.class, "com.byted.broadcast.lite"));
        }

        public final void a(ExchangeInfo exchangeInfo) {
            CashExchangeWidget cashExchangeWidget = CashExchangeWidget.this;
            l.b(exchangeInfo, "info");
            cashExchangeWidget.a(exchangeInfo);
        }
    }

    /* compiled from: CashExchangeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<Throwable> {
        public static final f a = new f();

        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            j.b();
        }
    }

    /* compiled from: CashExchangeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/recharge/widget/CashExchangeWidget$Companion;", "", "()V", "POPUP_GUIDE_SHOW_TIME", "", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_gift_cash_exchange, "layout", "ttlive_layout_gift_cash_exchange");
    }

    public void a(Object[] objArr) {
        this.b = findViewById(ZeusTransformUtils.mapRes(R.id.exchange_container, "id", "exchange_container"));
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.exchange_title, "id", "exchange_title")), TextView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.exchange_desc, "id", "exchange_desc")), TextView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cash_exchange, "id", "cash_exchange")), TextView.class, "com.byted.broadcast.lite");
        View view = this.b;
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: CashExchangeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (!LiveRechargeUtils.a.f()) {
                CashExchangeWidget.this.b();
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_income_not_enough_exchange_toast, "string", "ttlive_income_not_enough_exchange_toast"));
            }
        }
    }

    public void b(Object[] objArr) {
        this.g.add(com.bytedance.android.livesdk.ak.a.a().a(ab.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, "com.byted.broadcast.lite")));
        this.g.add(((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter().observeExchangeInfo().compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(glide.a, Consumer.class, "com.byted.broadcast.lite")));
        if (!LiveRechargeUtils.a.a() || !d()) {
            ViewGroup viewGroup = this.containerView;
            l.b(viewGroup, "containerView");
            ay.a((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite"));
            return;
        }
        com.bytedance.android.live.recharge.api.c rechargeCenter = ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter();
        l.b(rechargeCenter, "ServiceManager.getServic…ss.java).rechargeCenter()");
        ExchangeInfo exchangeInfo = rechargeCenter.getExchangeInfo();
        l.b(exchangeInfo, "ServiceManager.getServic…argeCenter().exchangeInfo");
        a(exchangeInfo);
        ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter().syncExchangeInfo();
        LiveCashExchangeLogHelper.a.a("gift");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ExchangeInfo exchangeInfo) {
        if (exchangeInfo.getExchangeBalance() < 10 && !LiveRechargeUtils.a.d()) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                ay.a((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            ay.c((View) ZeusTransformUtils.preCheckCast(viewGroup2, View.class, "com.byted.broadcast.lite"));
        }
        if (!LiveRechargeUtils.a.d()) {
            TextView textView = this.c;
            if (textView != null) {
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_price_money, "string", "ttlive_cash_exchange_price_money"), new Object[]{ExchangeUtils.a.a(exchangeInfo.getExchangeBalance())}), CharSequence.class, "com.byted.broadcast.lite"));
            }
            TextView textView2 = this.d;
            if (textView2 != null) {
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_price_diamond, "string", "ttlive_cash_exchange_price_diamond"), new Object[]{Integer.valueOf(exchangeInfo.getExchangeDiamond())}), CharSequence.class, "com.byted.broadcast.lite"));
            }
        } else {
            TextView textView3 = this.c;
            if (textView3 != null) {
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.setting.HostSettingCache.a(HostSettingKey.LIVE_SAAS_CASH_EXCHANGE_ENTER_TEXT, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_tips, "string", "ttlive_cash_exchange_tips"))), CharSequence.class, "com.byted.broadcast.lite"));
            }
            TextView textView4 = this.d;
            if (textView4 != null) {
                ay.a((View) ZeusTransformUtils.preCheckCast(textView4, View.class, "com.byted.broadcast.lite"));
            }
            if (exchangeInfo.getExchangeBalance() < 10) {
                TextView textView5 = this.e;
                if (textView5 != null) {
                    textView5.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_income_not_enough_exchange, "string", "ttlive_income_not_enough_exchange")), CharSequence.class, "com.byted.broadcast.lite"));
                }
            } else {
                TextView textView6 = this.e;
                if (textView6 != null) {
                    textView6.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_price_diamond, "string", "ttlive_cash_exchange_price_diamond"), new Object[]{Integer.valueOf(exchangeInfo.getExchangeDiamond())}), CharSequence.class, "com.byted.broadcast.lite"));
                }
            }
        }
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_REQUEST_PAGE", "gift");
        DialogFragment cashExchangeFragment = ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).getCashExchangeFragment(this.context, bundle);
        if (ZeusTransformUtils.instanceOf(cashExchangeFragment, LiveDialogFragment.class)) {
            ((LiveDialogFragment) ZeusTransformUtils.preCheckCast(cashExchangeFragment, LiveDialogFragment.class, "com.byted.broadcast.lite")).setOnDismissListener((DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast(g.a, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite"));
        }
        if (ZeusTransformUtils.instanceOf(this.context, FragmentActivity.class)) {
            ((IGiftCoreService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite")).closeGiftDialog();
            LiveDialogFragment.Companion companion = LiveDialogFragment.INSTANCE;
            Context context = this.context;
            if (context == null) {
                throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
            }
            companion.a((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite"), cashExchangeFragment);
        }
        LiveCashExchangeLogHelper.a.b("gift");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onDismiss"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements DialogInterface.OnDismissListener {
        public static final g a = new g();

        g() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            ((IGiftCoreService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite")).openGiftDialog("gift");
        }
    }

    private final void c() {
        View view;
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.bP;
        l.b(cVar, "LivePluginProperties.CAS…EXCHANGE_GIFT_GUIDE_SHOWN");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.CAS…GE_GIFT_GUIDE_SHOWN.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() || (view = this.b) == null) {
            return;
        }
        view.post((Runnable) ZeusTransformUtils.preCheckCast(new h(view, this), Runnable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/live/recharge/widget/CashExchangeWidget$showGuidePopupIfNeeded$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ CashExchangeWidget b;

        h(View view, CashExchangeWidget cashExchangeWidget) {
            this.a = view;
            this.b = cashExchangeWidget;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context != null) {
                this.b.f = (com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b(context).a(ZeusTransformUtils.mapRes(R.layout.ttlive_layout_gift_cash_exchange_guide, "layout", "ttlive_layout_gift_cash_exchange_guide")), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).d(true), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c(), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.popup.c cVar = this.b.f;
                if (cVar != null) {
                    cVar.a(this.a, 1, 3, 0, -an.a(4.0f));
                }
                this.b.g.add(Observable.timer(5, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.recharge.widget.CashExchangeWidget.h.1
                    public /* synthetic */ void accept(Object obj) {
                        a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                    }

                    public final void a(Long l) {
                        com.bytedance.android.livesdk.popup.c cVar2 = h.this.b.f;
                        if (cVar2 != null) {
                            cVar2.j();
                        }
                    }
                }, Consumer.class, "com.byted.broadcast.lite"), j.b()));
                com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.bP;
                l.b(cVar2, "LivePluginProperties.CAS…EXCHANGE_GIFT_GUIDE_SHOWN");
                cVar2.setValue(true);
            }
        }
    }

    public void a_() {
        com.bytedance.android.livesdk.popup.c cVar = this.f;
        if (cVar != null) {
            cVar.j();
        }
        this.g.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ab abVar) {
        if ((abVar != null ? abVar.b : null) != null && abVar.a) {
            ViewGroup viewGroup = this.containerView;
            l.b(viewGroup, "containerView");
            ay.c((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite"));
            ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter().syncExchangeInfo();
            return;
        }
        ViewGroup viewGroup2 = this.containerView;
        l.b(viewGroup2, "containerView");
        ay.a((View) ZeusTransformUtils.preCheckCast(viewGroup2, View.class, "com.byted.broadcast.lite"));
    }

    private final boolean d() {
        return ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d();
    }
}
