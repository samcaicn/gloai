package com.yunke.helper.ui;
public final class CopyMoveLabelItemView$init11$5$1 implements com.yunke.helper.dialog.BreakUpLabelDialogFragment$OnSelectedListener {
    final synthetic com.yunke.helper.ui.CopyMoveLabelItemView a;

    CopyMoveLabelItemView$init11$5$1(com.yunke.helper.ui.CopyMoveLabelItemView p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "s");
        String v1_2 = new StringBuilder();
        v1_2.append("----------");
        v1_2.append(p5);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        com.yunke.common.net.entity.BreakUpLabelItemEntity v0_2 = com.yunke.helper.ui.CopyMoveLabelItemView.g(this.a);
        CharSequence v2_0 = 0;
        if (v0_2 != null) {
            int v3_2;
            int v3_1 = com.yunke.helper.ui.CopyMoveLabelItemView.g(this.a);
            if (v3_1 == 0) {
                v3_2 = 0;
            } else {
                v3_2 = v3_1.getText();
            }
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_2, "选择标签")) && (android.text.TextUtils.isEmpty(p5))) {
                int v3_5 = 0;
            } else {
                v3_5 = 1;
            }
            v0_2.setSelected(v3_5);
        }
        com.yunke.common.net.entity.BreakUpLabelItemEntity v0_5 = com.yunke.helper.ui.CopyMoveLabelItemView.g(this.a);
        if (v0_5 != null) {
            int v3_7 = com.yunke.helper.ui.CopyMoveLabelItemView.g(this.a);
            if (v3_7 != 0) {
                v2_0 = v3_7.getText();
            }
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_0, "选择标签")) || (!android.text.TextUtils.isEmpty(p5))) {
                String v1_5 = p5;
            } else {
                v1_5 = "请选择通讯录群组标签";
            }
            v0_5.setText(v1_5);
        }
        if (!android.text.TextUtils.isEmpty(p5)) {
            com.yunke.helper.ui.CopyMoveLabelItemView.e(this.a).setLabelName(p5);
        }
        return;
    }

    public void b()
    {
        com.yunke.helper.ui.CopyMoveLabelItemView$OnSelectedListener v0_1 = com.yunke.helper.ui.CopyMoveLabelItemView.f(this.a);
        if (v0_1 != null) {
            v0_1.c();
        }
        return;
    }
}
