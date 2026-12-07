package com.yunke.helper.ui.viewModel;
public final class CopyLabelViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int c = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;

    static CopyLabelViewModel()
    {
        return;
    }

    public CopyLabelViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final androidx.lifecycle.MutableLiveData a()
    {
        return this.a;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.b;
    }

    public final void c(String p13, android.app.Activity p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "activity");
        java.util.HashSet v5_1 = new java.util.HashSet();
        com.google.gson.Gson v0_2 = new String[0];
        v5_1.addAll(kotlin.collections.CollectionsKt.listOf(kotlin.collections.CollectionsKt.listOf(kotlin.text.StringsKt.split$default(p13, new String[] {","}), 0, 0, 6, 0).toArray(v0_2)).toString()));
        com.yunke.helper.ui.SelectLabel2Dialog v13_7 = com.yunke.common.utils.b0.h("key_wechat_only_labels", "");
        java.util.ArrayList v6_2 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v13_7)) {
            v6_2.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v13_7, new com.yunke.helper.ui.viewModel.CopyLabelViewModel$showMultiSelectLabel$1().getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", p14, v5_1, v6_2).g(new com.yunke.helper.ui.viewModel.CopyLabelViewModel$showMultiSelectLabel$2(this, p14)).show();
        return;
    }

    public final void d(String p2, android.app.Activity p3, androidx.fragment.app.FragmentManager p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "manager");
        new com.yunke.helper.dialog.BreakUpLabelDialogFragment().q(p2).r(new com.yunke.helper.ui.viewModel.CopyLabelViewModel$showRadioLabelDialog$1(p3, this)).show(p4, "");
        return;
    }
}
