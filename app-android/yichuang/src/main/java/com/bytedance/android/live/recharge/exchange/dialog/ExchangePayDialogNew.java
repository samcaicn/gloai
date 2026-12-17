package com.bytedance.android.live.recharge.exchange.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.r;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.setting.HostSettingKey;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ExchangePayDialogNew.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J.\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aJ\u0010\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010\u001e\u001a\u00020\u0015H\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/dialog/ExchangePayDialogNew;", "Landroidx/appcompat/app/AppCompatDialog;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "themeResId", "", "(Landroid/content/Context;I)V", "mCancelButton", "Landroid/widget/Button;", "mContentText", "Landroid/widget/TextView;", "mContext", "mNotRemindLayout", "Landroid/view/View;", "mOKButton", "mRootView", "mSelectButton", "Landroidx/appcompat/widget/AppCompatRadioButton;", "mTitleView", "bindData", "", "diamond", "description", "", "doneListener", "Landroid/content/DialogInterface$OnClickListener;", "cancelListener", "notRemindListener", "init", "show", "Companion", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.exchange.c.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ExchangePayDialogNew extends AppCompatDialog {
    public static final a a = new a(null);
    private Context b;
    private View c;
    private TextView d;
    private TextView e;
    private Button f;
    private Button g;
    private AppCompatRadioButton h;
    private View i;

    /* compiled from: ExchangePayDialogNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/dialog/ExchangePayDialogNew$Companion;", "", "()V", "ONCLICK_CANCEL", "", "ONCLICK_CONFIRM", "ONCLICK_NOT_REMIND", "WIDTH", "", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c.f$a */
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
    public ExchangePayDialogNew(android.content.Context r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.exchange.dialog.ExchangePayDialogNew.<init>(android.content.Context):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ExchangePayDialogNew(android.content.Context r3, int r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.exchange.dialog.ExchangePayDialogNew.<init>(android.content.Context, int):void");
    }

    private final void a(Context context) {
        this.b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_cash_exchange_pay_new, "layout", "ttlive_dialog_cash_exchange_pay_new"), (ViewGroup) null, "com.byted.broadcast.lite");
        l.b(inflate, "LayoutInflater.from(getC…h_exchange_pay_new, null)");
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
        this.e = (TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.content, "id", "content")), TextView.class, "com.byted.broadcast.lite");
        View view3 = this.c;
        if (view3 == null) {
            l.c("mRootView");
        }
        this.f = (Button) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.button_left, "id", "button_left")), Button.class, "com.byted.broadcast.lite");
        View view4 = this.c;
        if (view4 == null) {
            l.c("mRootView");
        }
        this.g = (Button) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.button_right, "id", "button_right")), Button.class, "com.byted.broadcast.lite");
        View view5 = this.c;
        if (view5 == null) {
            l.c("mRootView");
        }
        this.h = (AppCompatRadioButton) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.select_button, "id", "select_button")), AppCompatRadioButton.class, "com.byted.broadcast.lite");
        View view6 = this.c;
        if (view6 == null) {
            l.c("mRootView");
        }
        this.i = view6.findViewById(ZeusTransformUtils.mapRes(R.id.not_remind_layout, "id", "not_remind_layout"));
    }

    public final void a(int i, String str, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnClickListener onClickListener3) {
        DialogInterface.OnClickListener onClickListener4 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
        DialogInterface.OnClickListener onClickListener5 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener2, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
        DialogInterface.OnClickListener onClickListener6 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener3, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
        l.d(str, "description");
        l.d(onClickListener4, "doneListener");
        l.d(onClickListener5, "cancelListener");
        l.d(onClickListener6, "notRemindListener");
        TextView textView = this.d;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(r.a((String) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.setting.HostSettingCache.a(HostSettingKey.LIVE_SAAS_CASH_EXCHANGE_PAY_DIALOG_TITLE, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cash_exchange_pay_dialog_title_new, "string", "ttlive_cash_exchange_pay_dialog_title_new"))), String.class, "com.byted.broadcast.lite"), new Object[]{String.valueOf(i)}), CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        }
        Button button = this.g;
        if (button != null) {
            button.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(this, onClickListener4), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        Button button2 = this.f;
        if (button2 != null) {
            button2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(this, onClickListener5), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View view = this.i;
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(this, onClickListener6), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: ExchangePayDialogNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        final /* synthetic */ ExchangePayDialogNew a;
        final /* synthetic */ DialogInterface.OnClickListener b;

        b(ExchangePayDialogNew exchangePayDialogNew, DialogInterface.OnClickListener onClickListener) {
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            this.a = exchangePayDialogNew;
            this.b = onClickListener2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.b.onClick((DialogInterface) ZeusTransformUtils.preCheckCast(this.a, DialogInterface.class, "com.byted.broadcast.lite"), 1);
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.dh;
            l.b(cVar, "LivePluginProperties.SHO…GE_DIAMOND_CONFIRM_DIALOG");
            cVar.setValue(Boolean.valueOf(!(this.a.h != null ? r0.isChecked() : true)));
        }
    }

    /* compiled from: ExchangePayDialogNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c.f$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        final /* synthetic */ ExchangePayDialogNew a;
        final /* synthetic */ DialogInterface.OnClickListener b;

        c(ExchangePayDialogNew exchangePayDialogNew, DialogInterface.OnClickListener onClickListener) {
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            this.a = exchangePayDialogNew;
            this.b = onClickListener2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.b.onClick((DialogInterface) ZeusTransformUtils.preCheckCast(this.a, DialogInterface.class, "com.byted.broadcast.lite"), 2);
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.dh;
            l.b(cVar, "LivePluginProperties.SHO…GE_DIAMOND_CONFIRM_DIALOG");
            cVar.setValue(true);
        }
    }

    /* compiled from: ExchangePayDialogNew.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.exchange.c.f$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements View.OnClickListener {
        final /* synthetic */ ExchangePayDialogNew a;
        final /* synthetic */ DialogInterface.OnClickListener b;

        d(ExchangePayDialogNew exchangePayDialogNew, DialogInterface.OnClickListener onClickListener) {
            DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
            this.a = exchangePayDialogNew;
            this.b = onClickListener2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.b.onClick((DialogInterface) ZeusTransformUtils.preCheckCast(this.a, DialogInterface.class, "com.byted.broadcast.lite"), 3);
            AppCompatRadioButton appCompatRadioButton = this.a.h;
            if (appCompatRadioButton != null) {
                AppCompatRadioButton appCompatRadioButton2 = this.a.h;
                if ((appCompatRadioButton2 != null ? Boolean.valueOf(appCompatRadioButton2.isChecked()) : null) == null) {
                    l.a();
                }
                appCompatRadioButton.setChecked(!r0.booleanValue());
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
