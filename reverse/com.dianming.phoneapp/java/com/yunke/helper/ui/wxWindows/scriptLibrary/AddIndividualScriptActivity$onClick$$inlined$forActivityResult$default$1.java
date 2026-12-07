package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class AddIndividualScriptActivity$onClick$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity a;

    public AddIndividualScriptActivity$onClick$$inlined$forActivityResult$default$1(com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p7)
    {
        android.widget.TextView v7_8;
        android.widget.TextView v7_1 = p7.getData();
        if (v7_1 == null) {
            v7_8 = "";
        } else {
            v7_8 = v7_1.getStringExtra("message");
            if (v7_8 == null) {
            }
        }
        String v0_2 = v7_8;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "it?.getStringExtra(\"message\") ?: \"\"");
        String v1_1 = new StringBuilder();
        v1_1.append("跳转页面返回值0000：");
        v1_1.append(v0_2);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        if (!android.text.TextUtils.isEmpty(v0_2)) {
            android.widget.TextView v7_5 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity.L(this.a);
            if (v7_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_5 = 0;
            }
            v7_5.tvKey.setText(kotlin.text.StringsKt.replace$default(v0_2, "\n", ",", 0, 4, 0));
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
