package com.yunke.helper.ui.wxcontacts.frag;
final class PersonalInformationFragment$bindLiveDate$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment a;

    PersonalInformationFragment$bindLiveDate$3(com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.GenjinEntity p19)
    {
        if (p19 != null) {
            String v1_0 = p19.getFollowUpInfo();
            if (v1_0 != null) {
                android.widget.TextView v2_0 = com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment.m(this.a);
                com.yunke.helper.ui.databinding.AddressBookPersonalInformationFragmentBinding v3 = 0;
                if (v2_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_0 = 0;
                }
                v2_0.tvFollowUpPeople.setText(v1_0.getFollowUp());
                if ((v1_0.getEditorNameList() != null) && (v1_0.getEditorNameList().size() > 0)) {
                    android.widget.TextView v2_6 = com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment.m(this.a);
                    if (v2_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_6 = 0;
                    }
                    v2_6.tvAssociatesPeople.setText(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(v1_0.getEditorNameList().toString(), "[", "", 0, 4, 0), "]", "", 0, 4, 0));
                }
                android.widget.TextView v2_10 = com.yunke.helper.ui.wxcontacts.frag.PersonalInformationFragment.m(this.a);
                if (v2_10 != null) {
                    v3 = v2_10;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v3.tvCallerloc.setText(v1_0.getLocationName());
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.GenjinEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
