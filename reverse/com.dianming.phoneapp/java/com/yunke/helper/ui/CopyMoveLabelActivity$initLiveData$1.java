package com.yunke.helper.ui;
final class CopyMoveLabelActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.CopyMoveLabelActivity a;

    CopyMoveLabelActivity$initLiveData$1(com.yunke.helper.ui.CopyMoveLabelActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p6)
    {
        android.widget.TextView v0_1 = com.yunke.helper.ui.CopyMoveLabelActivity.M(this.a);
        boolean v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        android.widget.TextView v0_5 = v0_1.tvLabel;
        com.yunke.helper.ui.databinding.ActivityCopyMoveLabelBinding v3_0 = com.yunke.helper.ui.CopyMoveLabelActivity.M(this.a);
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_0.tvLabel.getText(), "请选择通讯录群组标签")) && (android.text.TextUtils.isEmpty(p6))) {
            com.yunke.helper.ui.databinding.ActivityCopyMoveLabelBinding v3_5 = 0;
        } else {
            v3_5 = 1;
        }
        v0_5.setSelected(v3_5);
        android.widget.TextView v0_3 = com.yunke.helper.ui.CopyMoveLabelActivity.M(this.a);
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        android.widget.TextView v0_4 = v0_3.tvLabel;
        com.yunke.helper.ui.databinding.ActivityCopyMoveLabelBinding v3_7 = com.yunke.helper.ui.CopyMoveLabelActivity.M(this.a);
        if (v3_7 != null) {
            v1_0 = v3_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_0.tvLabel.getText(), "请选择通讯录群组标签")) && (android.text.TextUtils.isEmpty(p6))) {
            p6 = "请选择通讯录群组标签";
        }
        v0_4.setText(p6);
        return;
    }
}
