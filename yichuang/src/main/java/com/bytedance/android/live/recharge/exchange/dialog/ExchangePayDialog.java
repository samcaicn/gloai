package com.bytedance.android.live.recharge.exchange.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.model.VCDCoinBean;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ExchangePayDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J&\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aJ\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010\u001d\u001a\u00020\u0015H\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/dialog/ExchangePayDialog;", "Landroidx/appcompat/app/AppCompatDialog;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "themeResId", "", "(Landroid/content/Context;I)V", "mCancelButton", "Landroid/widget/Button;", "mCoinImage", "Landroid/widget/ImageView;", "mContentText", "Landroid/widget/TextView;", "mContext", "mDiamondText", "mOKButton", "mRootView", "Landroid/view/View;", "mTitleView", "bindData", "", "diamond", "description", "", "doneListener", "Landroid/content/DialogInterface$OnClickListener;", "cancelListener", "init", "show", "Companion", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.exchange.c.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ExchangePayDialog extends AppCompatDialog {
    public static final a a = new a(null);
    private Context b;
    private View c;
    private TextView d;
    private ImageView e;
    private TextView f;
    private TextView g;
    private Button h;
    private Button i;

    /* compiled from: ExchangePayDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/dialog/ExchangePayDialog$Companion;", "", "()V", "WIDTH", "", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ExchangePayDialog(android.content.Context r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.exchange.dialog.ExchangePayDialog.<init>(android.content.Context):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ExchangePayDialog(android.content.Context r3, int r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.exchange.dialog.ExchangePayDialog.<init>(android.content.Context, int):void");
    }

    private final void a(Context context) {
        this.b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_cash_exchange_pay, "layout", "ttlive_dialog_cash_exchange_pay"), (ViewGroup) null, "com.byted.broadcast.lite");
        l.b(inflate, "LayoutInflater.from(getC…_cash_exchange_pay, null)");
        this.c = inflate;
        if (inflate == null) {
            l.c("mRootView");
        }
        setContentView(inflate);
        View view = this.c;
        if (view == null) {
            l.c("mRootView");
        }
        this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE)), TextView.class, "com.byted.broadcast.lite");
        View view2 = this.c;
        if (view2 == null) {
            l.c("mRootView");
        }
        this.e = (ImageView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.iv_coin, "id", "iv_coin")), ImageView.class, "com.byted.broadcast.lite");
        View view3 = this.c;
        if (view3 == null) {
            l.c("mRootView");
        }
        this.f = (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.diamond, "id", "diamond")), TextView.class, "com.byted.broadcast.lite");
        View view4 = this.c;
        if (view4 == null) {
            l.c("mRootView");
        }
        this.g = (TextView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.content, "id", "content")), TextView.class, "com.byted.broadcast.lite");
        View view5 = this.c;
        if (view5 == null) {
            l.c("mRootView");
        }
        this.h = (Button) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.button_left, "id", "button_left")), Button.class, "com.byted.broadcast.lite");
        View view6 = this.c;
        if (view6 == null) {
            l.c("mRootView");
        }
        this.i = (Button) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.button_right, "id", "button_right")), Button.class, "com.byted.broadcast.lite");
    }

    public final void a(int i, String str, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        DialogInterface.OnClickListener onClickListener3 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
        DialogInterface.OnClickListener onClickListener4 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener2, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
        l.d(str, "description");
        l.d(onClickListener3, "doneListener");
        l.d(onClickListener4, "cancelListener");
        TextView textView = this.d;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_pay_dialog_title, "string", "ttlive_cash_exchange_pay_dialog_title")), CharSequence.class, "com.byted.broadcast.lite"));
        }
        ImageView imageView = this.e;
        SettingKey<VCDCoinBean> settingKey = LiveSettingKeys.LIVE_VCD_COIN_BEAN;
        l.b(settingKey, "LiveSettingKeys.LIVE_VCD_COIN_BEAN");
        Object value = settingKey.getValue();
        l.b(value, "LiveSettingKeys.LIVE_VCD_COIN_BEAN.value");
        com.bytedance.android.livesdk.chatroom.utils.l.a(imageView, ((VCDCoinBean) ZeusTransformUtils.preCheckCast(value, VCDCoinBean.class, "com.byted.broadcast.lite")).getCoinImageModel());
        TextView textView2 = this.f;
        if (textView2 != null) {
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(i), CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView3 = this.g;
        if (textView3 != null) {
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        }
        Button button = this.i;
        if (button != null) {
            button.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(this, onClickListener3), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        Button button2 = this.h;
        if (button2 != null) {
            button2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(this, onClickListener4), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: ExchangePayDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        final /* synthetic */ ExchangePayDialog a;
        final /* synthetic */ DialogInterface.OnClickListener b;

        b(ExchangePayDialog exchangePayDialog, DialogInterface.OnClickListener onClickListener) {
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            this.a = exchangePayDialog;
            this.b = onClickListener2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.b.onClick((DialogInterface) ZeusTransformUtils.preCheckCast(this.a, DialogInterface.class, "com.byted.broadcast.lite"), 1);
        }
    }

    /* compiled from: ExchangePayDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        final /* synthetic */ ExchangePayDialog a;
        final /* synthetic */ DialogInterface.OnClickListener b;

        c(ExchangePayDialog exchangePayDialog, DialogInterface.OnClickListener onClickListener) {
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            this.a = exchangePayDialog;
            this.b = onClickListener2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.b.onClick((DialogInterface) ZeusTransformUtils.preCheckCast(this.a, DialogInterface.class, "com.byted.broadcast.lite"), 2);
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
