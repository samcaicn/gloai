package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiMoreIdSettingActivity$initRv$1 extends androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity a;

    AiMoreIdSettingActivity$initRv$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public int getSpanSize(int p2)
    {
        int v0_1 = com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiMoreIdSettingActivity.M(this.a);
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_1 = 0;
        }
        if (v0_1.getItemViewType(p2) != 1) {
            return 1;
        } else {
            return 3;
        }
    }
}
