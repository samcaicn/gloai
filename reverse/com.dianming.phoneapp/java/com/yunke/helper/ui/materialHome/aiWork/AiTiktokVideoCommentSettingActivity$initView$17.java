package com.yunke.helper.ui.materialHome.aiWork;
public final class AiTiktokVideoCommentSettingActivity$initView$17 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity a;

    AiTiktokVideoCommentSettingActivity$initView$17(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p4)
    {
        android.widget.EditText v4_1;
        if (p4 == null) {
            v4_1 = 1;
        } else {
            android.widget.EditText v4_7 = p4.toString();
            if (v4_7 == null) {
            } else {
                android.widget.EditText v4_14 = kotlin.text.StringsKt.toIntOrNull(v4_7);
                if (v4_14 == null) {
                } else {
                    v4_1 = v4_14.intValue();
                }
            }
        }
        int v0_1 = kotlin.ranges.RangesKt.coerceIn(v4_1, 1, 365);
        if (v4_1 != v0_1) {
            android.widget.EditText v4_3 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.b0(this.a);
            com.yunke.helper.ui.databinding.ActivityAiTiktokVideoCommentSettingBinding v1_1 = 0;
            if (v4_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_3 = 0;
            }
            v4_3.etFilterDays.removeTextChangedListener(this);
            android.widget.EditText v4_6 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.b0(this.a);
            if (v4_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_6 = 0;
            }
            v4_6.etFilterDays.setText(String.valueOf(v0_1));
            android.widget.EditText v4_10 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.b0(this.a);
            if (v4_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_10 = 0;
            }
            android.widget.EditText v4_11 = v4_10.etFilterDays;
            int v0_4 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.b0(this.a);
            if (v0_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            int v0_7;
            int v0_6 = v0_4.etFilterDays.getText();
            if (v0_6 == 0) {
                v0_7 = 0;
            } else {
                v0_7 = v0_6.length();
            }
            v4_11.setSelection(v0_7);
            android.widget.EditText v4_13 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.b0(this.a);
            if (v4_13 != null) {
                v1_1 = v4_13;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_1.etFilterDays.addTextChangedListener(this);
        }
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}
