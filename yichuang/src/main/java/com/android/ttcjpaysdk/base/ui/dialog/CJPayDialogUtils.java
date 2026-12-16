package com.android.ttcjpaysdk.base.ui.dialog;

import android.app.Activity;
import androidx.core.content.ContextCompat;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayDialogUtils {
    public static CJPayCommonDialog initDialog(CJPayDialogBuilder cJPayDialogBuilder) {
        if (cJPayDialogBuilder != null) {
            return cJPayDialogBuilder.build();
        }
        return null;
    }

    public static CJPayDialogBuilder getDefaultBuilder(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return null;
        }
        CJPayDialogBuilder cJPayDialogBuilder = new CJPayDialogBuilder();
        cJPayDialogBuilder.setLeftBtnStr("").setLeftBtnColor(ContextCompat.getColor(activity2, ZeusTransformUtils.mapRes(R.color.cj_pay_color_new_blue, "color", "cj_pay_color_new_blue"))).setLeftBtnBold(false).setLeftBtnListener(null).setRightBtnStr("").setRightBtnColor(ContextCompat.getColor(activity2, ZeusTransformUtils.mapRes(R.color.cj_pay_color_new_blue, "color", "cj_pay_color_new_blue"))).setRightBtnBold(false).setRightBtnListener(null).setSingleBtnStr("").setSingleBtnColor(ContextCompat.getColor(activity2, ZeusTransformUtils.mapRes(R.color.cj_pay_color_new_blue, "color", "cj_pay_color_new_blue"))).setSingleBtnBold(false).setSingleBtnListener(null).setWidth(272).setHeight(0).setThemeResId(ZeusTransformUtils.mapRes(R.style.CJ_Pay_Dialog_With_Layer, "style", "CJ_Pay_Dialog_With_Layer")).setTitle("").setSubTitle("").setSubtitleColor(-1).setContent("").setContentColor(-1).setActivity(activity2).setTitleBold(false);
        return cJPayDialogBuilder;
    }
}
