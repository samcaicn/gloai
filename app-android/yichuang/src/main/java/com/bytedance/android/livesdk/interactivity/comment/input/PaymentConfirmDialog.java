package com.bytedance.android.livesdk.interactivity.comment.input;

import android.app.Dialog;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PaymentConfirmDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J$\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010%\u001a\u0004\u0018\u00010#J\b\u0010&\u001a\u00020!H\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0015X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u0010¨\u0006'"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/input/PaymentConfirmDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "checkBox", "Landroid/widget/CheckBox;", "getCheckBox", "()Landroid/widget/CheckBox;", "setCheckBox", "(Landroid/widget/CheckBox;)V", "checkedText", "Landroid/widget/TextView;", "getCheckedText", "()Landroid/widget/TextView;", "setCheckedText", "(Landroid/widget/TextView;)V", "contentText", "getContentText", "setContentText", "leftButton", "Landroid/widget/Button;", "getLeftButton", "()Landroid/widget/Button;", "setLeftButton", "(Landroid/widget/Button;)V", "rightButton", "getRightButton", "setRightButton", "titleText", "getTitleText", "setTitleText", "bindData", "", IHostAction.BUNDLE_TITLE, "", "content", "checkedContent", "initView", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.interactivity.comment.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PaymentConfirmDialog extends Dialog {
    public TextView a;
    public TextView b;
    public CheckBox c;
    public TextView d;
    public Button e;
    public Button f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PaymentConfirmDialog(android.content.Context r4) {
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
            int r4 = com.byted.broadcast.lite.R.layout.ttlive_payment_confirm_dialog_layout
            java.lang.String r0 = "layout"
            java.lang.String r1 = "ttlive_payment_confirm_dialog_layout"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r0, r1)
            r3.setContentView(r4)
            r4 = 1
            r3.setCanceledOnTouchOutside(r4)
            r3.setCancelable(r4)
            r3.d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.input.PaymentConfirmDialog.<init>(android.content.Context):void");
    }

    public final CheckBox a() {
        CheckBox checkBox = this.c;
        if (checkBox == null) {
            l.c("checkBox");
        }
        return checkBox;
    }

    public final Button b() {
        Button button = this.e;
        if (button == null) {
            l.c("leftButton");
        }
        return button;
    }

    public final Button c() {
        Button button = this.f;
        if (button == null) {
            l.c("rightButton");
        }
        return button;
    }

    private final void d() {
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.center_title, "id", "center_title"));
        l.b(findViewById, "findViewById(R.id.center_title)");
        this.a = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.center_content, "id", "center_content"));
        l.b(findViewById2, "findViewById(R.id.center_content)");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
        View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.center_checkbox, "id", "center_checkbox"));
        l.b(findViewById3, "findViewById(R.id.center_checkbox)");
        this.c = (CheckBox) ZeusTransformUtils.preCheckCast(findViewById3, CheckBox.class, "com.byted.broadcast.lite");
        View findViewById4 = findViewById(ZeusTransformUtils.mapRes(R.id.center_checked_text, "id", "center_checked_text"));
        l.b(findViewById4, "findViewById(R.id.center_checked_text)");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById4, TextView.class, "com.byted.broadcast.lite");
        this.d = textView;
        if (textView == null) {
            l.c("checkedText");
        }
        textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        View findViewById5 = findViewById(ZeusTransformUtils.mapRes(R.id.left_button, "id", "left_button"));
        l.b(findViewById5, "findViewById(R.id.left_button)");
        this.e = (Button) ZeusTransformUtils.preCheckCast(findViewById5, Button.class, "com.byted.broadcast.lite");
        View findViewById6 = findViewById(ZeusTransformUtils.mapRes(R.id.right_button, "id", "right_button"));
        l.b(findViewById6, "findViewById(R.id.right_button)");
        this.f = (Button) ZeusTransformUtils.preCheckCast(findViewById6, Button.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PaymentConfirmDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.interactivity.comment.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PaymentConfirmDialog.this.a().setChecked(!PaymentConfirmDialog.this.a().isChecked());
        }
    }

    public final void a(String str, String str2, String str3) {
        TextView textView = this.a;
        if (textView == null) {
            l.c("titleText");
        }
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView2 = this.b;
        if (textView2 == null) {
            l.c("contentText");
        }
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView3 = this.d;
        if (textView3 == null) {
            l.c("checkedText");
        }
        textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, "com.byted.broadcast.lite"));
    }
}
