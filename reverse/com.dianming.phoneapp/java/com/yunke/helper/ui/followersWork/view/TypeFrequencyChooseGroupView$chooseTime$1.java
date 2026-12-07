package com.yunke.helper.ui.followersWork.view;
public final class TypeFrequencyChooseGroupView$chooseTime$1 implements com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseOneTimeEmployDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView a;

    TypeFrequencyChooseGroupView$chooseTime$1(com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "leftText");
        com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.o(this.a, p2);
        android.widget.TextView v0_1 = com.yunke.helper.ui.followersWork.view.TypeFrequencyChooseGroupView.l(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        android.widget.TextView v0_2 = v0_1.tvDayTime;
        if (v0_2 != null) {
            v0_2.setText(p2);
            return;
        } else {
            return;
        }
    }
}
