package com.bytedance.android.live.recharge.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.api.ICashExchangeDelegate;
import com.bytedance.android.live.recharge.exchange.util.LiveCashExchangeLogHelper;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.util.LiveRechargeUtils;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CashExchangeDelegate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0002\u0010\fJ\b\u0010\u0018\u001a\u00020\u000bH\u0002J\b\u0010\u0019\u001a\u00020\u000bH\u0016J\b\u0010\u001a\u001a\u00020\u000bH\u0002J\b\u0010\u001b\u001a\u00020\u000bH\u0002J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/live/recharge/widget/CashExchangeDelegate;", "Lcom/bytedance/android/live/recharge/api/ICashExchangeDelegate;", "anchorView", "Landroid/view/View;", "actionViews", "", "updateView", "Landroid/widget/TextView;", "visibilityListener", "Lkotlin/Function1;", "", "", "(Landroid/view/View;Ljava/util/List;Landroid/widget/TextView;Lkotlin/jvm/functions/Function1;)V", "getActionViews", "()Ljava/util/List;", "getAnchorView", "()Landroid/view/View;", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "mDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mPopup", "Lcom/bytedance/android/livesdk/popup/LivePopup;", "onLoad", "onUnload", "openCashExchangeDialog", "showGuidePopupIfNeeded", "updateExchangeInfo", "info", "Lcom/bytedance/android/live/recharge/model/ExchangeInfo;", "Companion", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.widget.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CashExchangeDelegate implements ICashExchangeDelegate {
    public static final b a = new b(null);
    private com.bytedance.android.livesdk.popup.c b;
    private final CompositeDisposable c;
    private final Context d;
    private final View e;
    private final List<View> f;
    private final TextView g;
    private final Function1<Integer, ab> h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeDelegate.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "info", "Lcom/bytedance/android/live/recharge/model/ExchangeInfo;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.widget.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<ExchangeInfo> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((ExchangeInfo) ZeusTransformUtils.preCheckCast(obj, ExchangeInfo.class, "com.byted.broadcast.lite"));
        }

        public final void a(ExchangeInfo exchangeInfo) {
            CashExchangeDelegate cashExchangeDelegate = CashExchangeDelegate.this;
            l.b(exchangeInfo, "info");
            cashExchangeDelegate.a(exchangeInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeDelegate.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.widget.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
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

    public CashExchangeDelegate(View view, List<? extends View> list, TextView textView, Function1<? super Integer, ab> function1) {
        List<View> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Function1<Integer, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(list2, "actionViews");
        l.d(textView, "updateView");
        this.e = view;
        this.f = list2;
        this.g = textView;
        this.h = function12;
        this.c = new CompositeDisposable();
        this.d = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((View) ZeusTransformUtils.preCheckCast(it.next(), View.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        c();
    }

    /* renamed from: b, reason: from getter */
    public final View getE() {
        return this.e;
    }

    /* compiled from: CashExchangeDelegate.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/recharge/widget/CashExchangeDelegate$Companion;", "", "()V", "POPUP_GUIDE_SHOW_TIME", "", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.widget.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }
    }

    /* compiled from: CashExchangeDelegate.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/live/recharge/widget/CashExchangeDelegate$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.widget.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (!LiveRechargeUtils.a.f()) {
                CashExchangeDelegate.this.d();
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_income_not_enough_exchange_toast, "string", "ttlive_income_not_enough_exchange_toast"));
            }
        }
    }

    @Override // com.bytedance.android.live.recharge.api.ICashExchangeDelegate
    public void a() {
        com.bytedance.android.livesdk.popup.c cVar = this.b;
        if (cVar != null) {
            cVar.j();
        }
        this.c.clear();
    }

    private final void c() {
        this.c.add(((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter().observeExchangeInfo().compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, "com.byted.broadcast.lite")));
        com.bytedance.android.live.recharge.api.c rechargeCenter = ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter();
        l.b(rechargeCenter, "ServiceManager.getServic…ss.java).rechargeCenter()");
        ExchangeInfo exchangeInfo = rechargeCenter.getExchangeInfo();
        l.b(exchangeInfo, "ServiceManager.getServic…argeCenter().exchangeInfo");
        a(exchangeInfo);
        ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter().syncExchangeInfo();
        LiveCashExchangeLogHelper.a.a("gift");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0052, code lost:
    
        if (((java.lang.Boolean) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6.getValue(), java.lang.Boolean.class, "com.byted.broadcast.lite")).booleanValue() == false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.bytedance.android.live.recharge.model.ExchangeInfo r6) {
        /*
            r5 = this;
            android.widget.TextView r0 = r5.g
            int r1 = com.byted.broadcast.lite.R.string.ttlive_cash_exchange_num1
            java.lang.String r2 = "string"
            java.lang.String r3 = "ttlive_cash_exchange_num1"
            int r1 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r1, r2, r3)
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            com.bytedance.android.live.recharge.e.b r3 = com.bytedance.android.live.recharge.util.LiveRechargeUtils.a
            int r4 = r6.getExchangeDiamond()
            java.lang.String r3 = r3.a(r4)
            r4 = 0
            r2[r4] = r3
            java.lang.String r1 = com.bytedance.android.live.core.utils.an.a(r1, r2)
            java.lang.Class<java.lang.CharSequence> r2 = java.lang.CharSequence.class
            java.lang.String r3 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0.setText(r1)
            int r6 = r6.getExchangeDiamond()
            if (r6 <= 0) goto L77
            com.bytedance.android.live.recharge.e.b r6 = com.bytedance.android.live.recharge.util.LiveRechargeUtils.a
            boolean r6 = r6.e()
            if (r6 == 0) goto L55
            com.bytedance.android.livesdk.ao.c<java.lang.Boolean> r6 = com.bytedance.android.livesdk.ao.b.di
            java.lang.String r0 = "LivePluginProperties.INC…BALANCE_VISIBLE_AUTHORITY"
            kotlin.jvm.internal.l.b(r6, r0)
            java.lang.Object r6 = r6.getValue()
            java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r3)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L55
            goto L77
        L55:
            android.widget.TextView r6 = r5.g
            java.lang.Class<android.view.View> r0 = android.view.View.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r3)
            android.view.View r6 = (android.view.View) r6
            com.bytedance.android.live.core.utils.ay.c(r6)
            kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.ab> r6 = r5.h
            if (r6 == 0) goto L9a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Object r6 = r6.invoke(r0)
            java.lang.Class<kotlin.ab> r0 = kotlin.ab.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r3)
            kotlin.ab r6 = (kotlin.ab) r6
            goto L9a
        L77:
            android.widget.TextView r6 = r5.g
            java.lang.Class<android.view.View> r0 = android.view.View.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r3)
            android.view.View r6 = (android.view.View) r6
            com.bytedance.android.live.core.utils.ay.a(r6)
            kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.ab> r6 = r5.h
            if (r6 == 0) goto L9a
            r0 = 8
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r6 = r6.invoke(r0)
            java.lang.Class<kotlin.ab> r0 = kotlin.ab.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r3)
            kotlin.ab r6 = (kotlin.ab) r6
        L9a:
            r5.e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.widget.CashExchangeDelegate.a(com.bytedance.android.live.recharge.model.ExchangeInfo):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_REQUEST_PAGE", "gift");
        DialogFragment cashExchangeFragment = ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).getCashExchangeFragment(this.d, bundle);
        if (ZeusTransformUtils.instanceOf(cashExchangeFragment, LiveDialogFragment.class)) {
            ((LiveDialogFragment) ZeusTransformUtils.preCheckCast(cashExchangeFragment, LiveDialogFragment.class, "com.byted.broadcast.lite")).setOnDismissListener((DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast(e.a, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite"));
        }
        if (ZeusTransformUtils.instanceOf(this.d, FragmentActivity.class)) {
            ((IGiftCoreService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite")).closeGiftDialog();
            LiveDialogFragment.INSTANCE.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.d, FragmentActivity.class, "com.byted.broadcast.lite"), cashExchangeFragment);
        }
        LiveCashExchangeLogHelper.a.b("gift");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeDelegate.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onDismiss"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.widget.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements DialogInterface.OnDismissListener {
        public static final e a = new e();

        e() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            ((IGiftCoreService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite")).openGiftDialog("gift");
        }
    }

    private final void e() {
        View view;
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.bP;
        l.b(cVar, "LivePluginProperties.CAS…EXCHANGE_GIFT_GUIDE_SHOWN");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.CAS…GE_GIFT_GUIDE_SHOWN.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() || (view = this.e) == null) {
            return;
        }
        view.post((Runnable) ZeusTransformUtils.preCheckCast(new f(), Runnable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeDelegate.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.widget.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            CashExchangeDelegate cashExchangeDelegate = CashExchangeDelegate.this;
            cashExchangeDelegate.b = (com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cashExchangeDelegate.d, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(ZeusTransformUtils.mapRes(R.layout.ttlive_layout_gift_cash_exchange_guide, "layout", "ttlive_layout_gift_cash_exchange_guide")), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).d(true), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).c(), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.popup.c cVar = CashExchangeDelegate.this.b;
            if (cVar != null) {
                cVar.a(CashExchangeDelegate.this.getE(), 1, 3, 0, -an.a(4.0f));
            }
            CashExchangeDelegate.this.c.add(Observable.timer(5, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.recharge.widget.a.f.1
                public /* synthetic */ void accept(Object obj) {
                    a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }

                public final void a(Long l) {
                    com.bytedance.android.livesdk.popup.c cVar2 = CashExchangeDelegate.this.b;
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
