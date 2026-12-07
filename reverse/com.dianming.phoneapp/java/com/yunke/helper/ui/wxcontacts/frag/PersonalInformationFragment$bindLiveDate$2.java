package com.yunke.helper.ui.wxcontacts.frag;
final class PersonalInformationFragment$bindLiveDate$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment a;

    PersonalInformationFragment$bindLiveDate$2(com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p14)
    {
        String v1_3 = com.yunke.util.GsonUtils.a.d(p14);
        String v2_2 = new StringBuilder();
        v2_2.append("--------数据2222222 frag=");
        v2_2.append(v1_3);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        if ((p14 != null) && (!p14.isEmpty())) {
            android.widget.TextView v0_3 = com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment.m(this.a);
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_3 = 0;
            }
            v0_3.tvWechatIds.setText(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(p14.toString(), "[", "", 0, 4, 0), "]", "", 0, 4, 0));
        }
        return;
    }
}
