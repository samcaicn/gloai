package com.android.ttcjpaysdk.base.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.ttcjpaysdk.base.theme.widget.CJPayCustomButton;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayKeepDialog;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: CJPayKeepDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001!B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001aJ\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001aJ\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/dialog/CJPayKeepDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "themeResId", "", "(Landroid/content/Context;I)V", "actionListener", "Lcom/android/ttcjpaysdk/base/ui/dialog/CJPayKeepDialog$KeepDialogActionListener;", "getActionListener", "()Lcom/android/ttcjpaysdk/base/ui/dialog/CJPayKeepDialog$KeepDialogActionListener;", "setActionListener", "(Lcom/android/ttcjpaysdk/base/ui/dialog/CJPayKeepDialog$KeepDialogActionListener;)V", "anotherVerifyType", "Landroid/widget/TextView;", "closeImage", "Landroid/widget/ImageView;", "contentTextView", "singleBtn", "Lcom/android/ttcjpaysdk/base/theme/widget/CJPayCustomButton;", "titleTextView", "init", "", "setAnotherVerifyType", "verifyDesc", "", "setButtonText", "buttonDesc", "setMsg", "contentText", "setTitle", "title", "KeepDialogActionListener", "base-ui_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayKeepDialog extends Dialog {
    private KeepDialogActionListener actionListener;
    private TextView anotherVerifyType;
    private ImageView closeImage;
    private TextView contentTextView;
    private CJPayCustomButton singleBtn;
    private TextView titleTextView;

    /* compiled from: CJPayKeepDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/dialog/CJPayKeepDialog$KeepDialogActionListener;", "", "onAnotherVerify", "", "onClose", "onContinue", "base-ui_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface KeepDialogActionListener {
        void onAnotherVerify();

        void onClose();

        void onContinue();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayKeepDialog(android.content.Context r3, int r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4)
            r2.init()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.dialog.CJPayKeepDialog.<init>(android.content.Context, int):void");
    }

    public /* synthetic */ CJPayKeepDialog(Context context, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? ZeusTransformUtils.mapRes(R.style.CJ_Pay_Dialog_With_Layer, "style", "CJ_Pay_Dialog_With_Layer") : i);
    }

    public final KeepDialogActionListener getActionListener() {
        return this.actionListener;
    }

    public final void setActionListener(KeepDialogActionListener keepDialogActionListener) {
        this.actionListener = (KeepDialogActionListener) ZeusTransformUtils.wrapperContextForParams(keepDialogActionListener, KeepDialogActionListener.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayKeepDialog(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            int r0 = com.byted.broadcast.lite.R.style.CJ_Pay_Dialog_With_Layer
            java.lang.String r1 = "style"
            java.lang.String r2 = "CJ_Pay_Dialog_With_Layer"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r1, r2)
            r3.<init>(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.dialog.CJPayKeepDialog.<init>(android.content.Context):void");
    }

    private final void init() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.cj_pay_view_keep_dialog_layout, "layout", "cj_pay_view_keep_dialog_layout"), (ViewGroup) null, "com.byted.broadcast.lite");
        setContentView(inflate);
        setCancelable(false);
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.keep_dialog_close_image, "id", "keep_dialog_close_image"));
        l.b(findViewById, "view.findViewById(R.id.keep_dialog_close_image)");
        this.closeImage = (ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite");
        View findViewById2 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.keep_dialog_title, "id", "keep_dialog_title"));
        l.b(findViewById2, "view.findViewById(R.id.keep_dialog_title)");
        this.titleTextView = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
        View findViewById3 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.keep_dialog_text, "id", "keep_dialog_text"));
        l.b(findViewById3, "view.findViewById(R.id.keep_dialog_text)");
        this.contentTextView = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
        View findViewById4 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.keep_dialog_btn, "id", "keep_dialog_btn"));
        l.b(findViewById4, "view.findViewById(R.id.keep_dialog_btn)");
        this.singleBtn = (CJPayCustomButton) ZeusTransformUtils.preCheckCast(findViewById4, CJPayCustomButton.class, "com.byted.broadcast.lite");
        View findViewById5 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.keep_dialog_another_verify_type, "id", "keep_dialog_another_verify_type"));
        l.b(findViewById5, "view.findViewById(R.id.k…alog_another_verify_type)");
        this.anotherVerifyType = (TextView) ZeusTransformUtils.preCheckCast(findViewById5, TextView.class, "com.byted.broadcast.lite");
        ImageView imageView = this.closeImage;
        if (imageView == null) {
            l.c("closeImage");
        }
        imageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.base.ui.dialog.CJPayKeepDialog$init$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CJPayKeepDialog.KeepDialogActionListener actionListener = CJPayKeepDialog.this.getActionListener();
                if (actionListener != null) {
                    actionListener.onClose();
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        CJPayCustomButton cJPayCustomButton = this.singleBtn;
        if (cJPayCustomButton == null) {
            l.c("singleBtn");
        }
        cJPayCustomButton.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.base.ui.dialog.CJPayKeepDialog$init$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CJPayKeepDialog.KeepDialogActionListener actionListener = CJPayKeepDialog.this.getActionListener();
                if (actionListener != null) {
                    actionListener.onContinue();
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        TextView textView = this.anotherVerifyType;
        if (textView == null) {
            l.c("anotherVerifyType");
        }
        DialogExtensionsKt.setDebouncingOnClickListener((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new CJPayKeepDialog$init$3(this), Function1.class, "com.byted.broadcast.lite"));
        l.b(inflate, "view");
        inflate.getLayoutParams().width = CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 280.0f);
        inflate.getLayoutParams().height = -2;
    }

    public final CJPayKeepDialog setTitle(String title) {
        l.d(title, "title");
        TextView textView = this.titleTextView;
        if (textView == null) {
            l.c("titleTextView");
        }
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(title, CharSequence.class, "com.byted.broadcast.lite"));
        return this;
    }

    public final CJPayKeepDialog setButtonText(String buttonDesc) {
        l.d(buttonDesc, "buttonDesc");
        CJPayCustomButton cJPayCustomButton = this.singleBtn;
        if (cJPayCustomButton == null) {
            l.c("singleBtn");
        }
        cJPayCustomButton.setText((CharSequence) ZeusTransformUtils.preCheckCast(buttonDesc, CharSequence.class, "com.byted.broadcast.lite"));
        return this;
    }

    public final CJPayKeepDialog setAnotherVerifyType(String verifyDesc) {
        l.d(verifyDesc, "verifyDesc");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(verifyDesc, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            TextView textView = this.anotherVerifyType;
            if (textView == null) {
                l.c("anotherVerifyType");
            }
            if (textView != null) {
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(verifyDesc, CharSequence.class, "com.byted.broadcast.lite"));
                textView.setVisibility(0);
                CJPayCustomButton cJPayCustomButton = this.singleBtn;
                if (cJPayCustomButton == null) {
                    l.c("singleBtn");
                }
                ViewGroup.LayoutParams layoutParams = cJPayCustomButton.getLayoutParams();
                if (layoutParams == null) {
                    throw new u("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                }
                ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).bottomMargin = CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 10.0f);
            }
        } else {
            TextView textView2 = this.anotherVerifyType;
            if (textView2 == null) {
                l.c("anotherVerifyType");
            }
            textView2.setVisibility(8);
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.ttcjpaysdk.base.ui.dialog.CJPayKeepDialog setMsg(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.dialog.CJPayKeepDialog.setMsg(java.lang.String):com.android.ttcjpaysdk.base.ui.dialog.CJPayKeepDialog");
    }
}
