package com.android.ttcjpaysdk.base.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.ttcjpaysdk.base.theme.widget.CJPayCustomButton;
import com.android.ttcjpaysdk.base.ui.Utils.SpannableTextUtils;
import com.android.ttcjpaysdk.base.ui.dialog.CombinePayLimitedDialog;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: CombinePayLimitedDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/dialog/CombinePayLimitedDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "themeResId", "", "(Landroid/content/Context;I)V", "btnConfirm", "Lcom/android/ttcjpaysdk/base/theme/widget/CJPayCustomButton;", "ivClose", "Landroid/widget/ImageView;", "onCombinePayDialogListener", "Lcom/android/ttcjpaysdk/base/ui/dialog/CombinePayLimitedDialog$OnCombinePayDialogListener;", "getOnCombinePayDialogListener", "()Lcom/android/ttcjpaysdk/base/ui/dialog/CombinePayLimitedDialog$OnCombinePayDialogListener;", "setOnCombinePayDialogListener", "(Lcom/android/ttcjpaysdk/base/ui/dialog/CombinePayLimitedDialog$OnCombinePayDialogListener;)V", "tvContent", "Landroid/widget/TextView;", "tvTitle", "init", "", "initClick", "setDialogInfo", "json", "Lorg/json/JSONObject;", "setListener", "listener", "OnCombinePayDialogListener", "base-ui_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CombinePayLimitedDialog extends Dialog {
    private CJPayCustomButton btnConfirm;
    private ImageView ivClose;
    private OnCombinePayDialogListener onCombinePayDialogListener;
    private TextView tvContent;
    private TextView tvTitle;

    /* compiled from: CombinePayLimitedDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/dialog/CombinePayLimitedDialog$OnCombinePayDialogListener;", "", "onCloseClick", "", "onConfirmClick", "btnName", "", "base-ui_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnCombinePayDialogListener {
        void onCloseClick();

        void onConfirmClick(String btnName);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CombinePayLimitedDialog(android.content.Context r3, int r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.dialog.CombinePayLimitedDialog.<init>(android.content.Context, int):void");
    }

    public /* synthetic */ CombinePayLimitedDialog(Context context, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? ZeusTransformUtils.mapRes(R.style.CJ_Pay_Dialog_With_Layer, "style", "CJ_Pay_Dialog_With_Layer") : i);
    }

    public static final /* synthetic */ CJPayCustomButton access$getBtnConfirm$p(CombinePayLimitedDialog combinePayLimitedDialog) {
        CJPayCustomButton cJPayCustomButton = combinePayLimitedDialog.btnConfirm;
        if (cJPayCustomButton == null) {
            l.c("btnConfirm");
        }
        return cJPayCustomButton;
    }

    public final OnCombinePayDialogListener getOnCombinePayDialogListener() {
        return this.onCombinePayDialogListener;
    }

    public final void setOnCombinePayDialogListener(OnCombinePayDialogListener onCombinePayDialogListener) {
        this.onCombinePayDialogListener = (OnCombinePayDialogListener) ZeusTransformUtils.wrapperContextForParams(onCombinePayDialogListener, OnCombinePayDialogListener.class, "com.byted.broadcast.lite");
    }

    private final void init() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.cj_pay_combine_pay_limited_dialog, "layout", "cj_pay_combine_pay_limited_dialog"), (ViewGroup) null, "com.byted.broadcast.lite");
        setContentView(inflate);
        setCancelable(false);
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_dialog_close, "id", "cj_pay_dialog_close"));
        l.b(findViewById, "view.findViewById(R.id.cj_pay_dialog_close)");
        this.ivClose = (ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite");
        View findViewById2 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_dialog_title, "id", "cj_pay_dialog_title"));
        l.b(findViewById2, "view.findViewById(R.id.cj_pay_dialog_title)");
        this.tvTitle = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
        View findViewById3 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_dialog_content, "id", "cj_pay_dialog_content"));
        l.b(findViewById3, "view.findViewById(R.id.cj_pay_dialog_content)");
        this.tvContent = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
        View findViewById4 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_dialog_confirm_btn, "id", "cj_pay_dialog_confirm_btn"));
        l.b(findViewById4, "view.findViewById(R.id.cj_pay_dialog_confirm_btn)");
        this.btnConfirm = (CJPayCustomButton) ZeusTransformUtils.preCheckCast(findViewById4, CJPayCustomButton.class, "com.byted.broadcast.lite");
        l.b(inflate, "view");
        ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 280.0f);
        }
        ViewGroup.LayoutParams layoutParams2 = inflate.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = -2;
        }
        initClick();
    }

    private final void initClick() {
        ImageView imageView = this.ivClose;
        if (imageView == null) {
            l.c("ivClose");
        }
        imageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.base.ui.dialog.CombinePayLimitedDialog$initClick$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CombinePayLimitedDialog.this.dismiss();
                CombinePayLimitedDialog.OnCombinePayDialogListener onCombinePayDialogListener = CombinePayLimitedDialog.this.getOnCombinePayDialogListener();
                if (onCombinePayDialogListener != null) {
                    onCombinePayDialogListener.onCloseClick();
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        CJPayCustomButton cJPayCustomButton = this.btnConfirm;
        if (cJPayCustomButton == null) {
            l.c("btnConfirm");
        }
        cJPayCustomButton.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.base.ui.dialog.CombinePayLimitedDialog$initClick$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (CJPayBasicUtils.isClickValid()) {
                    CombinePayLimitedDialog.this.dismiss();
                    CombinePayLimitedDialog.OnCombinePayDialogListener onCombinePayDialogListener = CombinePayLimitedDialog.this.getOnCombinePayDialogListener();
                    if (onCombinePayDialogListener != null) {
                        onCombinePayDialogListener.onConfirmClick(CombinePayLimitedDialog.access$getBtnConfirm$p(CombinePayLimitedDialog.this).getText().toString());
                    }
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    public final CombinePayLimitedDialog setListener(OnCombinePayDialogListener listener) {
        this.onCombinePayDialogListener = (OnCombinePayDialogListener) ZeusTransformUtils.wrapperContextForParams(listener, OnCombinePayDialogListener.class, "com.byted.broadcast.lite");
        return this;
    }

    public final CombinePayLimitedDialog setDialogInfo(JSONObject json) {
        if (json != null) {
            TextView textView = this.tvContent;
            if (textView == null) {
                l.c("tvContent");
            }
            SpannableTextUtils spannableTextUtils = SpannableTextUtils.INSTANCE;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            String optString = json.optString("page_desc");
            String optString2 = json.optString("high_light_desc");
            l.b(optString2, "optString(\"high_light_desc\")");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(spannableTextUtils.getSpannableText(context, optString, optString2, ZeusTransformUtils.mapRes(R.color.cj_pay_color_black_161823, "color", "cj_pay_color_black_161823")), CharSequence.class, "com.byted.broadcast.lite"));
            CJPayCustomButton cJPayCustomButton = this.btnConfirm;
            if (cJPayCustomButton == null) {
                l.c("btnConfirm");
            }
            cJPayCustomButton.setText((CharSequence) ZeusTransformUtils.preCheckCast(json.optString("button_desc"), CharSequence.class, "com.byted.broadcast.lite"));
            TextView textView2 = this.tvTitle;
            if (textView2 == null) {
                l.c("tvTitle");
            }
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(json.optString("page_title"), CharSequence.class, "com.byted.broadcast.lite"));
        }
        return this;
    }
}
