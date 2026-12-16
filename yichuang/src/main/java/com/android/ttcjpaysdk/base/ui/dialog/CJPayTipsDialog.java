package com.android.ttcjpaysdk.base.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.ttcjpaysdk.base.theme.widget.CJPayCustomButton;
import com.android.ttcjpaysdk.base.ui.data.IconTips;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayTipsDialog;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.base.utils.CJPayFakeBoldUtils;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CJPayTipsDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\bJ\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/dialog/CJPayTipsDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "themeResId", "", "(Landroid/content/Context;I)V", "actionListener", "Lcom/android/ttcjpaysdk/base/ui/dialog/CJPayTipsDialog$OnActionListener;", "closeIcon", "Landroid/widget/ImageView;", "contentLayout", "Landroid/widget/LinearLayout;", "singleBtn", "Lcom/android/ttcjpaysdk/base/theme/widget/CJPayCustomButton;", "titleTextView", "Landroid/widget/TextView;", "init", "", "setActionListener", "listener", "setData", "tips", "Lcom/android/ttcjpaysdk/base/ui/data/IconTips;", "OnActionListener", "base-ui_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayTipsDialog extends Dialog {
    private OnActionListener actionListener;
    private ImageView closeIcon;
    private LinearLayout contentLayout;
    private CJPayCustomButton singleBtn;
    private TextView titleTextView;

    /* compiled from: CJPayTipsDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/dialog/CJPayTipsDialog$OnActionListener;", "", "onClickClose", "", "base-ui_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnActionListener {
        void onClickClose();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayTipsDialog(android.content.Context r3, int r4) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.dialog.CJPayTipsDialog.<init>(android.content.Context, int):void");
    }

    public /* synthetic */ CJPayTipsDialog(Context context, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? ZeusTransformUtils.mapRes(R.style.CJ_Pay_Dialog_With_Layer, "style", "CJ_Pay_Dialog_With_Layer") : i);
    }

    private final void init() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.cj_pay_view_tips_dialog_layout, "layout", "cj_pay_view_tips_dialog_layout"), (ViewGroup) null, "com.byted.broadcast.lite");
        setContentView(inflate);
        setCancelable(false);
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_tips_dialog_title, "id", "cj_pay_tips_dialog_title"));
        l.b(findViewById, "view.findViewById(R.id.cj_pay_tips_dialog_title)");
        this.titleTextView = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        View findViewById2 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_tips_dialog_content, "id", "cj_pay_tips_dialog_content"));
        l.b(findViewById2, "view.findViewById(R.id.cj_pay_tips_dialog_content)");
        this.contentLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById2, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById3 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_tips_dialog_single_btn_view, "id", "cj_pay_tips_dialog_single_btn_view"));
        l.b(findViewById3, "view.findViewById(R.id.c…s_dialog_single_btn_view)");
        this.singleBtn = (CJPayCustomButton) ZeusTransformUtils.preCheckCast(findViewById3, CJPayCustomButton.class, "com.byted.broadcast.lite");
        View findViewById4 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_tips_dialog_close_icon, "id", "cj_pay_tips_dialog_close_icon"));
        l.b(findViewById4, "view.findViewById(R.id.c…y_tips_dialog_close_icon)");
        this.closeIcon = (ImageView) ZeusTransformUtils.preCheckCast(findViewById4, ImageView.class, "com.byted.broadcast.lite");
        CJPayCustomButton cJPayCustomButton = this.singleBtn;
        if (cJPayCustomButton == null) {
            l.c("singleBtn");
        }
        cJPayCustomButton.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.base.ui.dialog.CJPayTipsDialog$init$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CJPayTipsDialog.OnActionListener onActionListener;
                CJPayTipsDialog.this.dismiss();
                onActionListener = CJPayTipsDialog.this.actionListener;
                if (onActionListener != null) {
                    onActionListener.onClickClose();
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        ImageView imageView = this.closeIcon;
        if (imageView == null) {
            l.c("closeIcon");
        }
        imageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.base.ui.dialog.CJPayTipsDialog$init$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CJPayTipsDialog.OnActionListener onActionListener;
                CJPayTipsDialog.this.dismiss();
                onActionListener = CJPayTipsDialog.this.actionListener;
                if (onActionListener != null) {
                    onActionListener.onClickClose();
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        l.b(inflate, "view");
        ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 272.0f);
        }
        TextView textView = this.titleTextView;
        if (textView == null) {
            l.c("titleTextView");
        }
        CJPayFakeBoldUtils.fakeBold(textView);
    }

    public final CJPayTipsDialog setData(IconTips tips) {
        if (tips != null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(tips.title, CharSequence.class, "com.byted.broadcast.lite")) && !tips.content_list.isEmpty()) {
            TextView textView = this.titleTextView;
            if (textView == null) {
                l.c("titleTextView");
            }
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(tips.title, CharSequence.class, "com.byted.broadcast.lite"));
            LinearLayout linearLayout = this.contentLayout;
            if (linearLayout == null) {
                l.c("contentLayout");
            }
            linearLayout.removeAllViews();
            ArrayList<IconTips.ContentInfo> arrayList = tips.content_list;
            l.b(arrayList, "tips.content_list");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                IconTips.ContentInfo contentInfo = (IconTips.ContentInfo) ZeusTransformUtils.preCheckCast(it.next(), IconTips.ContentInfo.class, "com.byted.broadcast.lite");
                View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.cj_pay_item_tips_dialog_layout, "layout", "cj_pay_item_tips_dialog_layout"), (ViewGroup) null, "com.byted.broadcast.lite");
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_tips_item_title, "id", "cj_pay_tips_item_title")), TextView.class, "com.byted.broadcast.lite");
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_tips_item_content, "id", "cj_pay_tips_item_content")), TextView.class, "com.byted.broadcast.lite");
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.setMargins(0, CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 10.0f), 0, 0);
                l.b(inflate, "root");
                inflate.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(contentInfo.sub_title, CharSequence.class, "com.byted.broadcast.lite"))) {
                    l.b(textView2, "title");
                    textView2.setVisibility(0);
                    textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(contentInfo.sub_title, CharSequence.class, "com.byted.broadcast.lite"));
                    CJPayFakeBoldUtils.fakeBold(textView2);
                }
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(contentInfo.sub_content, CharSequence.class, "com.byted.broadcast.lite"))) {
                    l.b(textView3, "content");
                    textView3.setVisibility(0);
                    textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(contentInfo.sub_content, CharSequence.class, "com.byted.broadcast.lite"));
                }
                LinearLayout linearLayout2 = this.contentLayout;
                if (linearLayout2 == null) {
                    l.c("contentLayout");
                }
                linearLayout2.addView(inflate);
            }
        }
        return this;
    }

    public final CJPayTipsDialog setActionListener(OnActionListener listener) {
        OnActionListener onActionListener = (OnActionListener) ZeusTransformUtils.wrapperContextForParams(listener, OnActionListener.class, "com.byted.broadcast.lite");
        l.d(onActionListener, "listener");
        this.actionListener = onActionListener;
        return this;
    }
}
