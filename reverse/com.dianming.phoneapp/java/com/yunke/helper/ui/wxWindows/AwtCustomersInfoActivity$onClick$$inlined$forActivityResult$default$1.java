package com.yunke.helper.ui.wxWindows;
public final class AwtCustomersInfoActivity$onClick$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity a;

    public AwtCustomersInfoActivity$onClick$$inlined$forActivityResult$default$1(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p8)
    {
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v8_2;
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v8_1 = p8.getData();
        if (v8_1 == null) {
            v8_2 = 0;
        } else {
            v8_2 = Integer.valueOf(v8_1.getIntExtra("type", 0));
        }
        android.widget.TextView v2_1 = new StringBuilder();
        v2_1.append("-----forActivityResult---");
        v2_1.append(v8_2);
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        if ((v8_2 != null) && (v8_2.intValue() == 1)) {
            com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v8_5 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.L(this.a);
            if (v8_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v8_5 = 0;
            }
            com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v8_7 = v8_5.getData().iterator();
            while (v8_7.hasNext()) {
                android.widget.TextView v2_6 = ((com.yunke.common.net.entity.AwtPhoneListEntity) v8_7.next());
                if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.M(this.a), v2_6.getClueDetailUrl())) {
                    v2_6.setRefType(2);
                    com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.U(this.a, "");
                    android.widget.TextView v2_10 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.K(this.a);
                    if (v2_10 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_10 = 0;
                    }
                    v2_10.btn.setVisibility(8);
                }
            }
            com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v8_9 = com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.L(this.a);
            if (v8_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v8_9 = 0;
            }
            v8_9.notifyDataSetChanged();
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$onClick$2$2(this.a, 0), 3, 0);
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
