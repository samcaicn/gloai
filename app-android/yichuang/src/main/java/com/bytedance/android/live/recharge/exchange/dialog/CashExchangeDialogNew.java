package com.bytedance.android.live.recharge.exchange.dialog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.appcompat.app.AppCompatDialog;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.api.IExchangeResultListener;
import com.bytedance.android.live.recharge.exchange.util.ExchangeUtils;
import com.bytedance.android.live.recharge.exchange.util.LiveCashExchangeLogHelper;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.live.recharge.util.LiveRechargeUtils;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: CashExchangeDialogNew.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 22\u00020\u0001:\u00012B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J*\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020%2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)J\u0018\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)J\b\u0010,\u001a\u00020 H\u0002J\u0010\u0010-\u001a\u00020 2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010.\u001a\u00020 H\u0016J\u0012\u0010/\u001a\u00020 2\b\u00100\u001a\u0004\u0018\u000101H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/dialog/CashExchangeDialogNew;", "Landroidx/appcompat/app/AppCompatDialog;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "themeResId", "", "(Landroid/content/Context;I)V", "mCancelButton", "Landroid/widget/TextView;", "mConfirmButton", "Landroid/widget/Button;", "mContentText", "mContentView", "Landroid/view/View;", "mContext", "mCostBalance", "mCurrency", "", "mExchangeReason", "mExchangeTipDialog", "Landroid/app/Dialog;", "mGiftIcon", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mImageClose", "Landroid/widget/ImageView;", "mRootView", "mTitle", "mToggleButton", "Landroid/widget/ToggleButton;", "mToggleButtonContainer", "adjustLayoutByImage", "", "image", "Lcom/bytedance/android/live/base/model/ImageModel;", "bindData", "type", "Lcom/bytedance/android/live/recharge/model/ExchangeType;", "needDiamond", "", "listener", "Lcom/bytedance/android/live/recharge/api/IExchangeResultListener;", "buyDiamond", "diamond", "checkboxData", "init", "show", "showCashExchangeIntroDialog", "throwable", "Lcom/bytedance/android/live/base/exception/ApiServerException;", "Companion", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.exchange.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CashExchangeDialogNew extends AppCompatDialog {
    public static final a a = new a(null);
    private Context b;
    private View c;
    private HSImageView d;
    private TextView e;
    private View f;
    private TextView g;
    private ToggleButton h;
    private View i;
    private TextView j;
    private Button k;
    private String l;
    private TextView m;
    private ImageView n;
    private int o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeDialogNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<Throwable> {
        final /* synthetic */ IExchangeResultListener a;

        g(IExchangeResultListener iExchangeResultListener) {
            this.a = (IExchangeResultListener) ZeusTransformUtils.wrapperContextForParams(iExchangeResultListener, IExchangeResultListener.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.live.recharge.api.c rechargeCenter;
            com.bytedance.android.live.wallet.b walletCenter;
            IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
            if (iWalletService != null && (walletCenter = iWalletService.walletCenter()) != null) {
                walletCenter.c();
            }
            IRechargeService iRechargeService = (IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite");
            if (iRechargeService != null && (rechargeCenter = iRechargeService.rechargeCenter()) != null) {
                rechargeCenter.syncExchangeInfo();
            }
            IExchangeResultListener iExchangeResultListener = this.a;
            if (iExchangeResultListener != null) {
                iExchangeResultListener.a(th);
            }
        }
    }

    /* compiled from: CashExchangeDialogNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/dialog/CashExchangeDialogNew$Companion;", "", "()V", "TOP_MARGIN_NO_IMAGE_TITLE", "", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CashExchangeDialogNew(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            int r0 = com.byted.broadcast.lite.R.style.ttlive_live_dialog
            java.lang.String r1 = "style"
            java.lang.String r2 = "ttlive_live_dialog"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r1, r2)
            r3.<init>(r4, r0)
            r3.a(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.exchange.dialog.CashExchangeDialogNew.<init>(android.content.Context):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CashExchangeDialogNew(android.content.Context r3, int r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4)
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.exchange.dialog.CashExchangeDialogNew.<init>(android.content.Context, int):void");
    }

    private final void a(Context context) {
        this.b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_cash_exchange_gift_new, "layout", "ttlive_dialog_cash_exchange_gift_new"), (ViewGroup) null, "com.byted.broadcast.lite");
        l.b(inflate, "LayoutInflater.from(getC…_exchange_gift_new, null)");
        this.c = inflate;
        if (inflate == null) {
            l.c("mRootView");
        }
        setContentView(inflate);
        View view = this.c;
        if (view == null) {
            l.c("mRootView");
        }
        this.d = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.gift_icon, "id", "gift_icon")), HSImageView.class, "com.byted.broadcast.lite");
        View view2 = this.c;
        if (view2 == null) {
            l.c("mRootView");
        }
        this.e = (TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE)), TextView.class, "com.byted.broadcast.lite");
        View view3 = this.c;
        if (view3 == null) {
            l.c("mRootView");
        }
        this.f = view3.findViewById(ZeusTransformUtils.mapRes(R.id.content_view, "id", "content_view"));
        View view4 = this.c;
        if (view4 == null) {
            l.c("mRootView");
        }
        this.g = (TextView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.content, "id", "content")), TextView.class, "com.byted.broadcast.lite");
        View view5 = this.c;
        if (view5 == null) {
            l.c("mRootView");
        }
        this.h = (ToggleButton) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.toggle_btn, "id", "toggle_btn")), ToggleButton.class, "com.byted.broadcast.lite");
        View view6 = this.c;
        if (view6 == null) {
            l.c("mRootView");
        }
        this.i = view6.findViewById(ZeusTransformUtils.mapRes(R.id.toggle_btn_container, "id", "toggle_btn_container"));
        View view7 = this.c;
        if (view7 == null) {
            l.c("mRootView");
        }
        this.j = (TextView) ZeusTransformUtils.preCheckCast(view7.findViewById(ZeusTransformUtils.mapRes(R.id.exchange_button_cancel, "id", "exchange_button_cancel")), TextView.class, "com.byted.broadcast.lite");
        View view8 = this.c;
        if (view8 == null) {
            l.c("mRootView");
        }
        this.k = (Button) ZeusTransformUtils.preCheckCast(view8.findViewById(ZeusTransformUtils.mapRes(R.id.exchange_button_confirm, "id", "exchange_button_confirm")), Button.class, "com.byted.broadcast.lite");
        View view9 = this.c;
        if (view9 == null) {
            l.c("mRootView");
        }
        this.m = (TextView) ZeusTransformUtils.preCheckCast(view9.findViewById(ZeusTransformUtils.mapRes(R.id.cost_balance, "id", "cost_balance")), TextView.class, "com.byted.broadcast.lite");
        View view10 = this.c;
        if (view10 == null) {
            l.c("mRootView");
        }
        this.n = (ImageView) ZeusTransformUtils.preCheckCast(view10.findViewById(ZeusTransformUtils.mapRes(R.id.exchange_img_close, "id", "exchange_img_close")), ImageView.class, "com.byted.broadcast.lite");
    }

    public final void a(ExchangeType exchangeType, ImageModel imageModel, long j, IExchangeResultListener iExchangeResultListener) {
        String a2;
        String a3;
        int i;
        int i2;
        IExchangeResultListener iExchangeResultListener2 = (IExchangeResultListener) ZeusTransformUtils.wrapperContextForParams(iExchangeResultListener, IExchangeResultListener.class, "com.byted.broadcast.lite");
        l.d(exchangeType, "type");
        a(imageModel);
        com.bytedance.android.live.recharge.api.c rechargeCenter = ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter();
        l.b(rechargeCenter, "ServiceManager.getServic…ss.java).rechargeCenter()");
        ExchangeInfo exchangeInfo = rechargeCenter.getExchangeInfo();
        String a4 = ExchangeUtils.a.a((int) (((float) j) * 10.0f));
        String a5 = ExchangeUtils.a.a(exchangeInfo.getExchangeBalance() - (((int) j) * ((int) 10.0f)));
        this.l = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_doubi, "string", "ttlive_cash_exchange_doubi"));
        switch (com.bytedance.android.live.recharge.exchange.dialog.d.a[exchangeType.ordinal()]) {
            case 1:
                a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_fansclub_send_title_new, "string", "ttlive_cash_exchange_fansclub_send_title_new"), new Object[]{this.l});
                l.b(a2, "ResUtil.getString(R.stri…end_title_new, mCurrency)");
                a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_fansclub_content_new, "string", "ttlive_cash_exchange_fansclub_content_new"), new Object[]{a4, String.valueOf(j), this.l});
                l.b(a3, "ResUtil.getString(R.stri…nd.toString(), mCurrency)");
                this.o = 3;
                i = 1;
                i2 = 2;
                break;
            case 2:
                a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_red_packet_send_title_new, "string", "ttlive_cash_exchange_red_packet_send_title_new"), new Object[]{this.l});
                l.b(a2, "ResUtil.getString(R.stri…end_title_new, mCurrency)");
                a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_red_packet_content_new, "string", "ttlive_cash_exchange_red_packet_content_new"), new Object[]{a4, String.valueOf(j), this.l});
                l.b(a3, "ResUtil.getString(R.stri…ond.toString(),mCurrency)");
                this.o = 2;
                i = 1;
                i2 = 2;
                break;
            case 3:
                a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_gift_send_title_new, "string", "ttlive_cash_exchange_gift_send_title_new"), new Object[]{this.l});
                l.b(a2, "ResUtil.getString(R.stri…end_title_new, mCurrency)");
                a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_lottery_content_new, "string", "ttlive_cash_exchange_lottery_content_new"), new Object[]{a4, String.valueOf(j), this.l});
                l.b(a3, "ResUtil.getString(R.stri…ond.toString(),mCurrency)");
                this.o = 2;
                i = 1;
                i2 = 2;
                break;
            case 4:
            case 5:
            case 6:
                a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_gift_send_title_new, "string", "ttlive_cash_exchange_gift_send_title_new"), new Object[]{this.l});
                l.b(a2, "ResUtil.getString(R.stri…end_title_new, mCurrency)");
                a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_gift_send_content_new, "string", "ttlive_cash_exchange_gift_send_content_new"), new Object[]{a4, String.valueOf(j), this.l});
                l.b(a3, "ResUtil.getString(R.stri…ond.toString(),mCurrency)");
                i = 1;
                i2 = 2;
                break;
            case 7:
                a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_barrage_send_title_new, "string", "ttlive_cash_exchange_barrage_send_title_new"), new Object[]{this.l});
                l.b(a2, "ResUtil.getString(R.stri…end_title_new, mCurrency)");
                a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_barrage_content_new, "string", "ttlive_cash_exchange_barrage_content_new"), new Object[]{a4, String.valueOf(j), this.l});
                l.b(a3, "ResUtil.getString(R.stri…ond.toString(),mCurrency)");
                this.o = 7;
                i = 1;
                i2 = 2;
                break;
            default:
                a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_gift_send_title_new, "string", "ttlive_cash_exchange_gift_send_title_new"), new Object[]{this.l});
                l.b(a2, "ResUtil.getString(R.stri…end_title_new, mCurrency)");
                i = 1;
                i2 = 2;
                a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_gift_send_content_new, "string", "ttlive_cash_exchange_gift_send_content_new"), new Object[]{a4, String.valueOf(j), this.l});
                l.b(a3, "ResUtil.getString(R.stri…ond.toString(),mCurrency)");
                this.o = 2;
                break;
        }
        int i3 = com.bytedance.android.live.recharge.exchange.dialog.d.b[exchangeType.ordinal()];
        if (i3 == i) {
            this.o = i2;
        } else if (i3 == i2) {
            this.o = 4;
        } else if (i3 == 3) {
            this.o = 5;
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(a3, CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView3 = this.m;
        if (textView3 != null) {
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_cost_balance, "string", "ttlive_cash_exchange_cost_balance"), new Object[]{ExchangeUtils.a.a(exchangeInfo.getExchangeBalance()), a5}), CharSequence.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.live.wallet.b walletCenter = ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).walletCenter();
        l.b(walletCenter, "ServiceManager.getServic…lass.java).walletCenter()");
        long b2 = walletCenter.b();
        TextView textView4 = this.j;
        if (textView4 != null) {
            textView4.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(this, b2, j, iExchangeResultListener2), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        ImageView imageView = this.n;
        if (imageView != null) {
            imageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(this, iExchangeResultListener2, b2, j), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        Button button = this.k;
        if (button != null) {
            button.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(this, b2, j, iExchangeResultListener2), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View view = this.i;
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(b2, j), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        LiveCashExchangeLogHelper.a.a(this.o);
    }

    /* compiled from: CashExchangeDialogNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        final /* synthetic */ CashExchangeDialogNew a;
        final /* synthetic */ long b;
        final /* synthetic */ long c;
        final /* synthetic */ IExchangeResultListener d;

        b(CashExchangeDialogNew cashExchangeDialogNew, long j, long j2, IExchangeResultListener iExchangeResultListener) {
            IExchangeResultListener iExchangeResultListener2 = (IExchangeResultListener) ZeusTransformUtils.wrapperContextForParams(iExchangeResultListener, IExchangeResultListener.class, "com.byted.broadcast.lite");
            this.a = cashExchangeDialogNew;
            this.b = j;
            this.c = j2;
            this.d = iExchangeResultListener2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveCashExchangeLogHelper liveCashExchangeLogHelper = LiveCashExchangeLogHelper.a;
            long j = this.b;
            long j2 = this.c;
            long j3 = j + j2;
            int i = this.a.o;
            ToggleButton toggleButton = this.a.h;
            liveCashExchangeLogHelper.b(j3, j2, i, 2, toggleButton != null ? Boolean.valueOf(toggleButton.isChecked()) : null);
            com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.df;
            l.b(cVar, "LivePluginProperties.CAS…GE_GIFT_SEND_SHOWN_NUMBER");
            if (l.a(((Number) ZeusTransformUtils.preCheckCast(cVar.getValue(), Number.class, "com.byted.broadcast.lite")).intValue(), 3) < 0) {
                com.bytedance.android.livesdk.ao.c<Integer> cVar2 = com.bytedance.android.livesdk.ao.b.df;
                l.b(cVar2, "LivePluginProperties.CAS…GE_GIFT_SEND_SHOWN_NUMBER");
                com.bytedance.android.livesdk.ao.c<Integer> cVar3 = com.bytedance.android.livesdk.ao.b.df;
                l.b(cVar3, "LivePluginProperties.CAS…GE_GIFT_SEND_SHOWN_NUMBER");
                cVar2.setValue(Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(cVar3.getValue(), Number.class, "com.byted.broadcast.lite")).intValue() + 1));
            }
            IExchangeResultListener iExchangeResultListener = this.d;
            if (iExchangeResultListener != null) {
                iExchangeResultListener.b();
            }
            this.a.dismiss();
        }
    }

    /* compiled from: CashExchangeDialogNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        final /* synthetic */ CashExchangeDialogNew a;
        final /* synthetic */ IExchangeResultListener b;
        final /* synthetic */ long c;
        final /* synthetic */ long d;

        c(CashExchangeDialogNew cashExchangeDialogNew, IExchangeResultListener iExchangeResultListener, long j, long j2) {
            IExchangeResultListener iExchangeResultListener2 = (IExchangeResultListener) ZeusTransformUtils.wrapperContextForParams(iExchangeResultListener, IExchangeResultListener.class, "com.byted.broadcast.lite");
            this.a = cashExchangeDialogNew;
            this.b = iExchangeResultListener2;
            this.c = j;
            this.d = j2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            IExchangeResultListener iExchangeResultListener = this.b;
            if (iExchangeResultListener != null) {
                iExchangeResultListener.b();
            }
            LiveCashExchangeLogHelper liveCashExchangeLogHelper = LiveCashExchangeLogHelper.a;
            long j = this.c;
            long j2 = this.d;
            long j3 = j + j2;
            int i = this.a.o;
            ToggleButton toggleButton = this.a.h;
            liveCashExchangeLogHelper.b(j3, j2, i, 3, toggleButton != null ? Boolean.valueOf(toggleButton.isChecked()) : null);
            com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.df;
            l.b(cVar, "LivePluginProperties.CAS…GE_GIFT_SEND_SHOWN_NUMBER");
            if (l.a(((Number) ZeusTransformUtils.preCheckCast(cVar.getValue(), Number.class, "com.byted.broadcast.lite")).intValue(), 3) < 0) {
                com.bytedance.android.livesdk.ao.c<Integer> cVar2 = com.bytedance.android.livesdk.ao.b.df;
                l.b(cVar2, "LivePluginProperties.CAS…GE_GIFT_SEND_SHOWN_NUMBER");
                com.bytedance.android.livesdk.ao.c<Integer> cVar3 = com.bytedance.android.livesdk.ao.b.df;
                l.b(cVar3, "LivePluginProperties.CAS…GE_GIFT_SEND_SHOWN_NUMBER");
                cVar2.setValue(Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(cVar3.getValue(), Number.class, "com.byted.broadcast.lite")).intValue() + 1));
            }
            this.a.dismiss();
        }
    }

    /* compiled from: CashExchangeDialogNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements View.OnClickListener {
        final /* synthetic */ CashExchangeDialogNew a;
        final /* synthetic */ long b;
        final /* synthetic */ long c;
        final /* synthetic */ IExchangeResultListener d;

        d(CashExchangeDialogNew cashExchangeDialogNew, long j, long j2, IExchangeResultListener iExchangeResultListener) {
            IExchangeResultListener iExchangeResultListener2 = (IExchangeResultListener) ZeusTransformUtils.wrapperContextForParams(iExchangeResultListener, IExchangeResultListener.class, "com.byted.broadcast.lite");
            this.a = cashExchangeDialogNew;
            this.b = j;
            this.c = j2;
            this.d = iExchangeResultListener2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveCashExchangeLogHelper liveCashExchangeLogHelper = LiveCashExchangeLogHelper.a;
            long j = this.b;
            long j2 = this.c;
            long j3 = j + j2;
            int i = this.a.o;
            ToggleButton toggleButton = this.a.h;
            liveCashExchangeLogHelper.b(j3, j2, i, 1, toggleButton != null ? Boolean.valueOf(toggleButton.isChecked()) : null);
            this.a.a(this.c, this.d);
            ToggleButton toggleButton2 = this.a.h;
            if (toggleButton2 != null && toggleButton2.isChecked() && !LiveRechargeUtils.a.g()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_gift_auto_toast, "string", "ttlive_cash_exchange_gift_auto_toast"));
            }
            this.a.a();
            this.a.dismiss();
        }
    }

    /* compiled from: CashExchangeDialogNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements View.OnClickListener {
        final /* synthetic */ long b;
        final /* synthetic */ long c;

        e(long j, long j2) {
            this.b = j;
            this.c = j2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ToggleButton toggleButton = CashExchangeDialogNew.this.h;
            if (toggleButton != null) {
                ToggleButton toggleButton2 = CashExchangeDialogNew.this.h;
                boolean z = true;
                if (toggleButton2 != null && toggleButton2.isChecked()) {
                    z = false;
                }
                toggleButton.setChecked(z);
            }
            LiveCashExchangeLogHelper liveCashExchangeLogHelper = LiveCashExchangeLogHelper.a;
            long j = this.b;
            long j2 = this.c;
            long j3 = j + j2;
            int i = CashExchangeDialogNew.this.o;
            ToggleButton toggleButton3 = CashExchangeDialogNew.this.h;
            liveCashExchangeLogHelper.b(j3, j2, i, 4, toggleButton3 != null ? Boolean.valueOf(toggleButton3.isChecked()) : null);
        }
    }

    private final void a(ImageModel imageModel) {
        if (imageModel != null) {
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(imageModel.getUrls(), Collection.class, "com.byted.broadcast.lite");
            if (!(collection == null || collection.isEmpty())) {
                com.bytedance.android.livesdk.chatroom.utils.l.a(this.d, imageModel);
                return;
            }
        }
        HSImageView hSImageView = this.d;
        if (hSImageView != null) {
            ay.a((View) ZeusTransformUtils.preCheckCast(hSImageView, View.class, "com.byted.broadcast.lite"));
        }
        View view = this.f;
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        if (ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
            ((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite")).topMargin = 0;
            View view2 = this.f;
            if (view2 != null) {
                view2.setLayoutParams(layoutParams);
            }
        }
        TextView textView = this.e;
        ViewGroup.LayoutParams layoutParams2 = textView != null ? textView.getLayoutParams() : null;
        if (ZeusTransformUtils.instanceOf(layoutParams2, ViewGroup.MarginLayoutParams.class)) {
            ((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite")).topMargin = an.a(24.0f);
            TextView textView2 = this.e;
            if (textView2 != null) {
                textView2.setLayoutParams(layoutParams2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        ToggleButton toggleButton = this.h;
        if (toggleButton != null && toggleButton.isChecked()) {
            LiveRechargeUtils.a.a(true);
            com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.df;
            l.b(cVar, "LivePluginProperties.CAS…GE_GIFT_SEND_SHOWN_NUMBER");
            if (l.a(((Number) ZeusTransformUtils.preCheckCast(cVar.getValue(), Number.class, "com.byted.broadcast.lite")).intValue(), 3) < 0) {
                com.bytedance.android.livesdk.ao.c<Integer> cVar2 = com.bytedance.android.livesdk.ao.b.df;
                l.b(cVar2, "LivePluginProperties.CAS…GE_GIFT_SEND_SHOWN_NUMBER");
                com.bytedance.android.livesdk.ao.c<Integer> cVar3 = com.bytedance.android.livesdk.ao.b.df;
                l.b(cVar3, "LivePluginProperties.CAS…GE_GIFT_SEND_SHOWN_NUMBER");
                cVar2.setValue(Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(cVar3.getValue(), Number.class, "com.byted.broadcast.lite")).intValue() + 1));
                return;
            }
            return;
        }
        LiveRechargeUtils.a.a(false);
    }

    public final void a(long j, IExchangeResultListener iExchangeResultListener) {
        IExchangeResultListener iExchangeResultListener2 = (IExchangeResultListener) ZeusTransformUtils.wrapperContextForParams(iExchangeResultListener, IExchangeResultListener.class, "com.byted.broadcast.lite");
        ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).rechargeCenter().createCashExchangeOrder(ak.c(new n[]{t.a("diamond_count", Long.valueOf(j)), t.a("given_diamond_count", 0L), t.a("currency", 0L), t.a("source", 0L)}), (Consumer) ZeusTransformUtils.preCheckCast(new f(j, iExchangeResultListener2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new g(iExchangeResultListener2), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CashExchangeDialogNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Consumer<Object> {
        final /* synthetic */ long a;
        final /* synthetic */ IExchangeResultListener b;

        f(long j, IExchangeResultListener iExchangeResultListener) {
            IExchangeResultListener iExchangeResultListener2 = (IExchangeResultListener) ZeusTransformUtils.wrapperContextForParams(iExchangeResultListener, IExchangeResultListener.class, "com.byted.broadcast.lite");
            this.a = j;
            this.b = iExchangeResultListener2;
        }

        public final void accept(Object obj) {
            com.bytedance.android.live.recharge.api.c rechargeCenter;
            com.bytedance.android.live.wallet.b walletCenter;
            com.bytedance.android.live.wallet.b walletCenter2;
            com.bytedance.android.live.wallet.b walletCenter3;
            IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
            long b = ((iWalletService == null || (walletCenter3 = iWalletService.walletCenter()) == null) ? 0L : walletCenter3.b()) + this.a;
            IWalletService iWalletService2 = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
            if (iWalletService2 != null && (walletCenter2 = iWalletService2.walletCenter()) != null) {
                walletCenter2.a(b);
            }
            IWalletService iWalletService3 = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
            if (iWalletService3 != null && (walletCenter = iWalletService3.walletCenter()) != null) {
                walletCenter.c();
            }
            IRechargeService iRechargeService = (IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite");
            if (iRechargeService != null && (rechargeCenter = iRechargeService.rechargeCenter()) != null) {
                rechargeCenter.syncExchangeInfo();
            }
            LiveCashExchangeLogHelper.a.b("live_detail", Long.valueOf(this.a));
            IExchangeResultListener iExchangeResultListener = this.b;
            if (iExchangeResultListener != null) {
                iExchangeResultListener.a();
            }
        }
    }

    public void show() {
        super.show();
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            layoutParams.width = an.a(280.0f);
            layoutParams.height = -2;
            window.setAttributes(layoutParams);
        }
    }
}
