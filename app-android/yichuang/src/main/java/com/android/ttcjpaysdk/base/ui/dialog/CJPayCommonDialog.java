package com.android.ttcjpaysdk.base.ui.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayCommonDialog extends Dialog {
    private String content;
    private int contentColor;
    private int height;
    private boolean isContentBold;
    private boolean isLeftBold;
    private boolean isRightBold;
    private boolean isSingleBold;
    private boolean isSubTitleBold;
    private boolean isTitleBold;
    private int leftColor;
    private View.OnClickListener leftListener;
    private String leftText;
    private DialogInterface.OnCancelListener mCancelListener;
    private boolean mCanceledOnTouchOutside;
    private View mContentContainer;
    private boolean mIsCancelable;
    private int rightColor;
    private View.OnClickListener rightListener;
    private String rightText;
    private int singleColor;
    private View.OnClickListener singleListener;
    private String singleText;
    private String subTitle;
    private int subTitleColor;
    private String title;
    private int titleColor;
    private int width;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class Builder {
        public abstract CJPayCommonDialog build();

        public abstract Builder setCancelable(Boolean bool);

        public abstract Builder setCanceledOnTouchOutside(Boolean bool);

        public abstract Builder setContent(String str);

        public abstract Builder setContentColor(int i);

        public abstract Builder setContentIsBold(boolean z);

        public abstract Builder setContentView(View view);

        public abstract Builder setDialogWidth(int i);

        public abstract Builder setLeftColor(int i);

        public abstract Builder setLeftIsBold(boolean z);

        public abstract Builder setLeftListener(View.OnClickListener onClickListener);

        public abstract Builder setLeftText(String str);

        public abstract Builder setOnCancelListener(DialogInterface.OnCancelListener onCancelListener);

        public abstract Builder setRightColor(int i);

        public abstract Builder setRightIsBold(boolean z);

        public abstract Builder setRightListener(View.OnClickListener onClickListener);

        public abstract Builder setRightText(String str);

        public abstract Builder setSingleColor(int i);

        public abstract Builder setSingleIsBold(boolean z);

        public abstract Builder setSingleListener(View.OnClickListener onClickListener);

        public abstract Builder setSingleText(String str);

        public abstract Builder setSubTitle(String str);

        public abstract Builder setSubTitleColor(int i);

        public abstract Builder setTitle(String str);

        public abstract Builder setTitleIsBold(boolean z);
    }

    static /* synthetic */ View.OnClickListener access$2002(CJPayCommonDialog cJPayCommonDialog, View.OnClickListener onClickListener) {
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        cJPayCommonDialog.leftListener = onClickListener2;
        return onClickListener2;
    }

    static /* synthetic */ View.OnClickListener access$2102(CJPayCommonDialog cJPayCommonDialog, View.OnClickListener onClickListener) {
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        cJPayCommonDialog.rightListener = onClickListener2;
        return onClickListener2;
    }

    static /* synthetic */ View.OnClickListener access$2202(CJPayCommonDialog cJPayCommonDialog, View.OnClickListener onClickListener) {
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        cJPayCommonDialog.singleListener = onClickListener2;
        return onClickListener2;
    }

    static /* synthetic */ void access$2400(CJPayCommonDialog cJPayCommonDialog, Context context) {
        cJPayCommonDialog.init((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ DialogInterface.OnCancelListener access$302(CJPayCommonDialog cJPayCommonDialog, DialogInterface.OnCancelListener onCancelListener) {
        DialogInterface.OnCancelListener onCancelListener2 = (DialogInterface.OnCancelListener) ZeusTransformUtils.wrapperContextForParams(onCancelListener, DialogInterface.OnCancelListener.class, "com.byted.broadcast.lite");
        cJPayCommonDialog.mCancelListener = onCancelListener2;
        return onCancelListener2;
    }

    public CJPayCommonDialog(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.style.CJ_Pay_Dialog_With_Layer, "style", "CJ_Pay_Dialog_With_Layer"));
        this.isLeftBold = false;
        this.isRightBold = false;
        this.isSingleBold = false;
        this.isTitleBold = false;
        this.isSubTitleBold = false;
        this.isContentBold = false;
        this.width = 270;
        this.height = -2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayCommonDialog(android.content.Context r5, int r6) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            r4.<init>(r5, r6)
            r6 = 0
            r4.isLeftBold = r6
            r4.isRightBold = r6
            r4.isSingleBold = r6
            r4.isTitleBold = r6
            r4.isSubTitleBold = r6
            r4.isContentBold = r6
            r6 = 270(0x10e, float:3.78E-43)
            r4.width = r6
            r6 = -2
            r4.height = r6
            android.content.res.Resources r6 = com.volcengine.zeus.transform.ZeusTransformUtils.getResources(r5, r1)
            int r0 = com.byted.broadcast.lite.R.color.cj_pay_color_new_blue
            java.lang.String r2 = "color"
            java.lang.String r3 = "cj_pay_color_new_blue"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            int r6 = r6.getColor(r0)
            r4.singleColor = r6
            r4.leftColor = r6
            r4.rightColor = r6
            android.content.res.Resources r6 = com.volcengine.zeus.transform.ZeusTransformUtils.getResources(r5, r1)
            int r0 = com.byted.broadcast.lite.R.color.cj_pay_color_black_34
            java.lang.String r3 = "cj_pay_color_black_34"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            int r6 = r6.getColor(r0)
            r4.subTitleColor = r6
            r4.titleColor = r6
            android.content.res.Resources r5 = com.volcengine.zeus.transform.ZeusTransformUtils.getResources(r5, r1)
            int r6 = com.byted.broadcast.lite.R.color.cj_pay_color_black_161823
            java.lang.String r0 = "cj_pay_color_black_161823"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r2, r0)
            int r5 = r5.getColor(r6)
            r4.contentColor = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.<init>(android.content.Context, int):void");
    }

    public View getDefaultDialogView(Activity activity) {
        int i;
        String str;
        LayoutInflater layoutInflater = ((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")).getLayoutInflater();
        if (CJPayConstant.TT_CJ_PAY_ENGLISH_LANGUAGE.equals(CJPayHostInfo.languageTypeStr)) {
            i = R.layout.cj_pay_view_common_en_dialog_layout;
            str = "cj_pay_view_common_en_dialog_layout";
        } else {
            i = R.layout.cj_pay_view_common_dialog_layout;
            str = "cj_pay_view_common_dialog_layout";
        }
        return ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(i, "layout", str), (ViewGroup) null, "com.byted.broadcast.lite");
    }

    private boolean initRootView(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (this.mContentContainer == null && ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            this.mContentContainer = getDefaultDialogView((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"));
        }
        return this.mContentContainer != null;
    }

    private int getDialogWidth(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (i <= 0) {
            return i;
        }
        return (int) ((CJPayBasicUtils.dipToPX(context2, i) / CJPayBasicUtils.dipToPX(context2, 375.0f)) * CJPayBasicUtils.getScreenWidth(context2));
    }

    private void setContainerLayoutParams(Context context, int i, View view) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (i > 375 || i < 0) {
            i = 272;
        }
        int dialogWidth = getDialogWidth(context2, i);
        if (dialogWidth > 0) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.width = dialogWidth;
            layoutParams.height = -2;
            view.setLayoutParams(layoutParams);
        }
    }

    private void init(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (initRootView(context2)) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(this.mContentContainer.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_common_dialog_title_view, "id", "cj_pay_common_dialog_title_view")), TextView.class, "com.byted.broadcast.lite");
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(this.mContentContainer.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_common_dialog_sub_title_view, "id", "cj_pay_common_dialog_sub_title_view")), TextView.class, "com.byted.broadcast.lite");
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(this.mContentContainer.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_common_dialog_content_view, "id", "cj_pay_common_dialog_content_view")), TextView.class, "com.byted.broadcast.lite");
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(this.mContentContainer.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_common_dialog_confirm_btn_view, "id", "cj_pay_common_dialog_confirm_btn_view")), TextView.class, "com.byted.broadcast.lite");
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(this.mContentContainer.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_common_dialog_cancel_btn_view, "id", "cj_pay_common_dialog_cancel_btn_view")), TextView.class, "com.byted.broadcast.lite");
            TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(this.mContentContainer.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_common_dialog_single_btn_view, "id", "cj_pay_common_dialog_single_btn_view")), TextView.class, "com.byted.broadcast.lite");
            View findViewById = this.mContentContainer.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_common_dialog_vertical_divider, "id", "cj_pay_common_dialog_vertical_divider"));
            initTitleStyle(textView, this.title, this.titleColor, this.isTitleBold);
            initTitleStyle(textView2, this.subTitle, this.subTitleColor, this.isSubTitleBold);
            initTitleStyle(textView3, this.content, this.contentColor, this.isContentBold);
            initBtn(textView5, this.leftText, this.leftColor, this.isLeftBold, this.leftListener);
            initBtn(textView4, this.rightText, this.rightColor, this.isRightBold, this.rightListener);
            initBtn(textView6, this.singleText, this.singleColor, this.isSingleBold, this.singleListener);
            initDivider(findViewById);
            setContentView(this.mContentContainer);
            setCancelable(this.mIsCancelable);
            setCanceledOnTouchOutside(this.mCanceledOnTouchOutside);
            setOnCancelListener(this.mCancelListener);
            setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.1
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return i == 4 && keyEvent.getRepeatCount() == 0;
                }
            });
            setContainerLayoutParams(context2, this.width, this.mContentContainer);
        }
    }

    private void initDivider(View view) {
        if (view != null) {
            if (!TextUtils.isEmpty(this.singleText)) {
                view.setVisibility(8);
            } else {
                view.setVisibility(0);
            }
        }
    }

    private void initBtn(TextView textView, String str, int i, boolean z, View.OnClickListener onClickListener) {
        View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        if (textView != null) {
            if (!TextUtils.isEmpty(str)) {
                textView.setVisibility(0);
                textView.setText(str);
                textView.setTextColor(i);
                if (z) {
                    textView.setTypeface(Typeface.defaultFromStyle(1));
                } else {
                    textView.setTypeface(Typeface.defaultFromStyle(0));
                }
                textView.setOnClickListener(onClickListener2);
                return;
            }
            textView.setVisibility(8);
        }
    }

    private void initTitleStyle(TextView textView, String str, int i, boolean z) {
        if (textView != null) {
            if (!TextUtils.isEmpty(str)) {
                textView.setText(str);
                textView.setVisibility(0);
                textView.setTextColor(i);
                if (z) {
                    textView.setTypeface(Typeface.defaultFromStyle(1));
                    return;
                } else {
                    textView.setTypeface(Typeface.defaultFromStyle(0));
                    return;
                }
            }
            textView.setVisibility(8);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class DialogBuilder extends Builder {
        private Context mContext;
        private CJPayCommonDialog mDialog;

        public DialogBuilder(Context context) {
            this.mContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            this.mDialog = new CJPayCommonDialog(this.mContext);
        }

        public DialogBuilder(Context context, int i) {
            this.mContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            this.mDialog = new CJPayCommonDialog(this.mContext, i);
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setContentView(View view) {
            this.mDialog.mContentContainer = view;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setCancelable(Boolean bool) {
            this.mDialog.mIsCancelable = bool.booleanValue();
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setCanceledOnTouchOutside(Boolean bool) {
            this.mDialog.mCanceledOnTouchOutside = bool.booleanValue();
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
            CJPayCommonDialog.access$302(this.mDialog, (DialogInterface.OnCancelListener) ZeusTransformUtils.wrapperContextForParams(onCancelListener, DialogInterface.OnCancelListener.class, "com.byted.broadcast.lite"));
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setTitle(String str) {
            this.mDialog.title = str;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setLeftText(String str) {
            this.mDialog.leftText = str;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setRightText(String str) {
            this.mDialog.rightText = str;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setSingleText(String str) {
            this.mDialog.singleText = str;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setSubTitle(String str) {
            this.mDialog.subTitle = str;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setContent(String str) {
            this.mDialog.content = str;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setLeftColor(int i) {
            this.mDialog.leftColor = i;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setRightColor(int i) {
            this.mDialog.rightColor = i;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setSingleColor(int i) {
            this.mDialog.singleColor = i;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setSubTitleColor(int i) {
            this.mDialog.subTitleColor = i;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setContentColor(int i) {
            this.mDialog.contentColor = i;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setLeftIsBold(boolean z) {
            this.mDialog.isLeftBold = z;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setRightIsBold(boolean z) {
            this.mDialog.isRightBold = z;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setSingleIsBold(boolean z) {
            this.mDialog.isSingleBold = z;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setTitleIsBold(boolean z) {
            this.mDialog.isTitleBold = z;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setContentIsBold(boolean z) {
            this.mDialog.isContentBold = z;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setLeftListener(View.OnClickListener onClickListener) {
            CJPayCommonDialog.access$2002(this.mDialog, (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite"));
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setRightListener(View.OnClickListener onClickListener) {
            CJPayCommonDialog.access$2102(this.mDialog, (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite"));
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setSingleListener(View.OnClickListener onClickListener) {
            CJPayCommonDialog.access$2202(this.mDialog, (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite"));
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public Builder setDialogWidth(int i) {
            this.mDialog.width = i;
            return this;
        }

        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog.Builder
        public CJPayCommonDialog build() {
            CJPayCommonDialog.access$2400(this.mDialog, this.mContext);
            return this.mDialog;
        }
    }
}
