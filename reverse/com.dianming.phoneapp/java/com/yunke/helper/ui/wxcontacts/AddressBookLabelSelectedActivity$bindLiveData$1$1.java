package com.yunke.helper.ui.wxcontacts;
public final class AddressBookLabelSelectedActivity$bindLiveData$1$1 extends androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity a;

    AddressBookLabelSelectedActivity$bindLiveData$1$1(com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity p1)
    {
        this.a = p1;
        return;
    }

    public int getSpanSize(int p3)
    {
        int v0_2 = com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity.K(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
        int v3_3 = v0_2.getItemViewType(p3);
        int v0_3 = com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.h;
        if ((v3_3 != v0_3.c()) && (v3_3 != v0_3.b())) {
            return 1;
        } else {
            return 3;
        }
    }
}
