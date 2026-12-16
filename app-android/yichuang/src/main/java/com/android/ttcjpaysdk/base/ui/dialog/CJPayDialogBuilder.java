package com.android.ttcjpaysdk.base.ui.dialog;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.ui.data.CJPayButtonInfo;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog;
import com.android.ttcjpaysdk.integrated.counter.data.UserInfo;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayDialogBuilder {
    int backgroundRes = -1;
    CJPayButtonInfo buttonInfo;
    String content;
    int contentColor;
    int height;
    boolean isLeftBtnBold;
    boolean isRightBtnBold;
    boolean isSingleBtnBold;
    boolean isTitleBold;
    int leftBtnColor;
    View.OnClickListener leftBtnListener;
    String leftBtnStr;
    int rightBtnColor;
    View.OnClickListener rightBtnListener;
    String rightBtnStr;
    int singleBtnColor;
    View.OnClickListener singleBtnListener;
    String singleBtnStr;
    String subTitle;
    int subTitleColor;
    SpannableString subTitleSpannableString;
    int themeResId;
    String title;
    WeakReference<Activity> weakRef;
    int width;

    public CJPayCommonDialog build() {
        int i;
        String str;
        WeakReference<Activity> weakReference = this.weakRef;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(this.weakRef.get(), Activity.class, "com.byted.broadcast.lite");
        String str2 = CJPayHostInfo.languageTypeStr;
        LayoutInflater layoutInflater = activity.getLayoutInflater();
        if (CJPayConstant.TT_CJ_PAY_ENGLISH_LANGUAGE.equals(str2)) {
            i = R.layout.cj_pay_view_common_en_dialog_layout;
            str = "cj_pay_view_common_en_dialog_layout";
        } else {
            i = R.layout.cj_pay_view_common_dialog_layout;
            str = "cj_pay_view_common_dialog_layout";
        }
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(i, "layout", str), (ViewGroup) null, "com.byted.broadcast.lite");
        CJPayCommonDialog build = new CJPayCommonDialog.DialogBuilder(activity, this.themeResId).setContentView(inflate).setCancelable(true).setCanceledOnTouchOutside(false).setDialogWidth(this.width).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.android.ttcjpaysdk.base.ui.dialog.CJPayDialogBuilder.1
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
            }
        }).build();
        int i2 = this.backgroundRes;
        if (i2 != -1) {
            inflate.setBackgroundResource(i2);
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_common_dialog_title_view, "id", "cj_pay_common_dialog_title_view")), TextView.class, "com.byted.broadcast.lite");
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_common_dialog_sub_title_view, "id", "cj_pay_common_dialog_sub_title_view")), TextView.class, "com.byted.broadcast.lite");
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_common_dialog_content_view, "id", "cj_pay_common_dialog_content_view")), TextView.class, "com.byted.broadcast.lite");
        TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_common_dialog_confirm_btn_view, "id", "cj_pay_common_dialog_confirm_btn_view")), TextView.class, "com.byted.broadcast.lite");
        TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_common_dialog_cancel_btn_view, "id", "cj_pay_common_dialog_cancel_btn_view")), TextView.class, "com.byted.broadcast.lite");
        TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_common_dialog_single_btn_view, "id", "cj_pay_common_dialog_single_btn_view")), TextView.class, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_common_dialog_vertical_divider, "id", "cj_pay_common_dialog_vertical_divider"));
        if (!TextUtils.isEmpty(this.title)) {
            textView.setText(this.title);
            textView.setVisibility(0);
            if (this.isTitleBold) {
                textView.setTypeface(Typeface.defaultFromStyle(1));
            } else {
                textView.setTypeface(Typeface.defaultFromStyle(0));
            }
        } else {
            textView.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.subTitle)) {
            textView2.setText(this.subTitle);
            textView2.setVisibility(0);
            int i3 = this.subTitleColor;
            if (i3 != -1) {
                textView2.setTextColor(i3);
            }
        } else {
            textView2.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.content)) {
            textView3.setText(this.content);
            textView3.setVisibility(0);
            int i4 = this.contentColor;
            if (i4 != -1) {
                textView3.setTextColor(i4);
            }
        } else {
            textView3.setVisibility(8);
        }
        SpannableString spannableString = this.subTitleSpannableString;
        if (spannableString != null && !TextUtils.isEmpty(spannableString.toString())) {
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
            textView2.setHighlightColor(ZeusTransformUtils.getResources(activity, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_trans, "color", "cj_pay_color_trans")));
            textView2.setText(this.subTitleSpannableString);
            textView2.setVisibility(0);
        }
        initButton(textView4, this.rightBtnStr, Boolean.valueOf(this.isRightBtnBold), this.rightBtnColor);
        initButton(textView5, this.leftBtnStr, Boolean.valueOf(this.isLeftBtnBold), this.leftBtnColor);
        initButton(textView6, this.singleBtnStr, Boolean.valueOf(this.isSingleBtnBold), this.singleBtnColor);
        findViewById.setVisibility(TextUtils.isEmpty(this.singleBtnStr) ? 0 : 8);
        textView4.setOnClickListener(this.rightBtnListener);
        textView5.setOnClickListener(this.leftBtnListener);
        textView6.setOnClickListener(this.singleBtnListener);
        build.setCanceledOnTouchOutside(false);
        build.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.android.ttcjpaysdk.base.ui.dialog.CJPayDialogBuilder.2
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i5, KeyEvent keyEvent) {
                return i5 == 4 && keyEvent.getRepeatCount() == 0;
            }
        });
        return build;
    }

    private void initButton(TextView textView, String str, Boolean bool, int i) {
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
            if (bool.booleanValue()) {
                textView.setTypeface(Typeface.defaultFromStyle(1));
            } else {
                textView.setTypeface(Typeface.defaultFromStyle(0));
            }
            textView.setTextColor(i);
            textView.setVisibility(0);
            return;
        }
        textView.setVisibility(8);
    }

    public CJPayDialogBuilder setTitle(String str) {
        this.title = str;
        return this;
    }

    public CJPayDialogBuilder setSubTitle(String str) {
        this.subTitle = str;
        return this;
    }

    public CJPayDialogBuilder setContent(String str) {
        this.content = str;
        return this;
    }

    public CJPayDialogBuilder setSpanSubTitle(SpannableString spannableString) {
        this.subTitleSpannableString = spannableString;
        return this;
    }

    public CJPayDialogBuilder setLeftBtnStr(String str) {
        this.leftBtnStr = str;
        return this;
    }

    public CJPayDialogBuilder setRightBtnStr(String str) {
        this.rightBtnStr = str;
        return this;
    }

    public CJPayDialogBuilder setSingleBtnStr(String str) {
        this.singleBtnStr = str;
        return this;
    }

    public CJPayDialogBuilder setLeftBtnColor(int i) {
        this.leftBtnColor = i;
        return this;
    }

    public CJPayDialogBuilder setRightBtnColor(int i) {
        this.rightBtnColor = i;
        return this;
    }

    public CJPayDialogBuilder setSingleBtnColor(int i) {
        this.singleBtnColor = i;
        return this;
    }

    public CJPayDialogBuilder setAllButtonColor(int i) {
        return setLeftBtnColor(i).setRightBtnColor(i).setSingleBtnColor(i);
    }

    public CJPayDialogBuilder setSubtitleColor(int i) {
        this.subTitleColor = i;
        return this;
    }

    public CJPayDialogBuilder setContentColor(int i) {
        this.contentColor = i;
        return this;
    }

    public CJPayDialogBuilder setLeftBtnBold(boolean z) {
        this.isLeftBtnBold = z;
        return this;
    }

    public CJPayDialogBuilder setRightBtnBold(boolean z) {
        this.isRightBtnBold = z;
        return this;
    }

    public CJPayDialogBuilder setSingleBtnBold(boolean z) {
        this.isSingleBtnBold = z;
        return this;
    }

    public CJPayDialogBuilder setTitleBold(boolean z) {
        this.isTitleBold = z;
        return this;
    }

    public CJPayDialogBuilder setThemeResId(int i) {
        this.themeResId = i;
        return this;
    }

    public CJPayDialogBuilder setWidth(int i) {
        this.width = i;
        return this;
    }

    public CJPayDialogBuilder setHeight(int i) {
        this.height = i;
        return this;
    }

    public CJPayDialogBuilder setLeftBtnListener(View.OnClickListener onClickListener) {
        this.leftBtnListener = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        return this;
    }

    public CJPayDialogBuilder setRightBtnListener(View.OnClickListener onClickListener) {
        this.rightBtnListener = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        return this;
    }

    public CJPayDialogBuilder setSingleBtnListener(View.OnClickListener onClickListener) {
        this.singleBtnListener = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        return this;
    }

    public CJPayDialogBuilder setActivity(Activity activity) {
        this.weakRef = new WeakReference<>((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"));
        return this;
    }

    public void setButtonInfo(CJPayButtonInfo cJPayButtonInfo) {
        this.buttonInfo = cJPayButtonInfo;
        if (cJPayButtonInfo != null) {
            setTitle(cJPayButtonInfo.page_desc).setRightBtnStr(cJPayButtonInfo.right_button_desc).setLeftBtnStr(cJPayButtonInfo.left_button_desc).setSingleBtnStr(cJPayButtonInfo.button_desc);
            String str = cJPayButtonInfo.button_type;
            char c2 = 65535;
            int hashCode = str.hashCode();
            if (hashCode != 50) {
                if (hashCode != 51) {
                    if (hashCode == 53 && str.equals("5")) {
                        c2 = 1;
                    }
                } else if (str.equals(UserInfo.PWD_NOT_CHECK_PWD)) {
                    c2 = 2;
                }
            } else if (str.equals("2")) {
                c2 = 0;
            }
            if (c2 == 0) {
                setSingleBtnStr("");
                return;
            }
            if (c2 == 1) {
                this.backgroundRes = ZeusTransformUtils.mapRes(R.drawable.cj_pay_bg_common_dialog_radius_2, "drawable", "cj_pay_bg_common_dialog_radius_2");
                setSingleBtnStr("");
                setLeftBtnColor(-15329245);
                setRightBtnColor(-15043329);
                setLeftBtnBold(false);
                setRightBtnBold(true);
                this.isTitleBold = true;
                return;
            }
            setLeftBtnStr("");
            setRightBtnStr("");
        }
    }
}
