package com.yunke.helper.ui.home.frag;
public final class HomeAddressFragment$initView$1 extends androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup {
    final synthetic com.yunke.helper.ui.home.frag.HomeAddressFragment a;

    HomeAddressFragment$initView$1(com.yunke.helper.ui.home.frag.HomeAddressFragment p1)
    {
        this.a = p1;
        return;
    }

    public int getSpanSize(int p8)
    {
        StringBuilder v0_4 = com.yunke.helper.ui.home.frag.HomeAddressFragment.v(this.a);
        String v1_0 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        int v3_0 = 2;
        if (v0_4.getViewByPosition(p8, 2131364588) == null) {
            StringBuilder v0_3 = com.yunke.helper.ui.home.frag.HomeAddressFragment.v(this.a);
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_3 = 0;
            }
            if (!android.text.TextUtils.isEmpty(((com.yunke.repository.db.table.WechatFriendLabelCountModel) v0_3.getItem((p8 - 1))).getLabelName())) {
                com.yunke.util.LogUtils.a.c("1111111111");
                v3_0 = 1;
            } else {
                com.yunke.util.LogUtils.a.c("TextUtils.isEmpty(mAdapter.getItem(position).labelName)");
            }
        } else {
            com.yunke.util.LogUtils.a.c("mAdapter.getViewByPosition(position, R.id.sl_contacts_count)!=null");
        }
        StringBuilder v0_13 = com.yunke.helper.ui.home.frag.HomeAddressFragment.v(this.a);
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_13 = 0;
        }
        StringBuilder v0_14 = v0_13.getItemViewType(p8);
        String v4_3 = com.yunke.util.LogUtils.a;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("itemViewType:  ");
        v5_1.append(v0_14);
        v4_3.c(v5_1.toString());
        StringBuilder v0_17 = com.yunke.helper.ui.home.frag.HomeAddressFragment.v(this.a);
        if (v0_17 != null) {
            v1_0 = v0_17;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        StringBuilder v0_19 = v1_0.getItemViewType((p8 - 1));
        String v1_2 = new StringBuilder();
        v1_2.append("itemViewTyp-1:  ");
        v1_2.append(v0_19);
        v4_3.c(v1_2.toString());
        StringBuilder v0_22 = new StringBuilder();
        v0_22.append("num:  ");
        v0_22.append(v3_0);
        v0_22.append("  ---- poss");
        v0_22.append(p8);
        v4_3.c(v0_22.toString());
        return v3_0;
    }
}
