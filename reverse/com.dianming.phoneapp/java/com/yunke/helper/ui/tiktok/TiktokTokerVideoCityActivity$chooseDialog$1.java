package com.yunke.helper.ui.tiktok;
public final class TiktokTokerVideoCityActivity$chooseDialog$1 implements com.yunke.helper.ui.materialHome.aiNumericalEmployees.ChooseRecordStyleOrStatusDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity a;

    TiktokTokerVideoCityActivity$chooseDialog$1(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "choose");
        com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding v0_1 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, "1")) {
            android.widget.TextView v3_2 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
            if (v3_2 != null) {
                v0_1 = v3_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_1.etCommunicationStyleIndustry.setText(p4);
            return;
        } else {
            android.widget.TextView v3_5 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
            if (v3_5 != null) {
                v0_1 = v3_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_1.etStatusIndustry.setText(p4);
            return;
        }
    }
}
