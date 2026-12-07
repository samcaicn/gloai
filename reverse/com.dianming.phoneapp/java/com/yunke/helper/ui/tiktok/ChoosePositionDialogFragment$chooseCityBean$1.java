package com.yunke.helper.ui.tiktok;
public final class ChoosePositionDialogFragment$chooseCityBean$1 implements com.yunke.helper.citypicker.adapter.b {
    final synthetic com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment a;
    final synthetic int b;

    ChoosePositionDialogFragment$chooseCityBean$1(com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(int p7, y2.a p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "data");
        com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter v7_3 = p8.b();
        if (!android.text.TextUtils.isEmpty(v7_3)) {
            java.util.List v8_5 = this.a;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "inputContent");
            com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter v7_1 = v8_5.d0(v7_3);
            java.util.List v8_2 = com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment.X(this.a);
            com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter v0_0 = 0;
            if (v8_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v8_2 = 0;
            }
            v8_2.getData().add((this.b + 1), new com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity(3, v7_1));
            com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment.Y(this.a, 1);
            com.yunke.helper.ui.tiktok.adapter.ChoosePositionLabelAdapter v7_5 = com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment.X(this.a);
            if (v7_5 != null) {
                v0_0 = v7_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v0_0.notifyDataSetChanged();
        }
        return;
    }

    public void b()
    {
        return;
    }

    public void onCancel()
    {
        return;
    }
}
