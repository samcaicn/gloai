package com.yunke.home.ui.newai.dataset;
public final class DatasetChooseFragment$initView$2 extends androidx.recyclerview.widget.RecyclerView$OnScrollListener {
    public final synthetic com.yunke.home.ui.newai.dataset.DatasetChooseFragment a;

    public DatasetChooseFragment$initView$2(com.yunke.home.ui.newai.dataset.DatasetChooseFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onScrolled(androidx.recyclerview.widget.RecyclerView p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "recyclerView");
        super.onScrolled(p2, p3, p4);
        if ((p4 > null) && ((com.yunke.home.ui.newai.dataset.DatasetChooseFragment.B(this.a)) && (!com.yunke.home.ui.newai.dataset.DatasetChooseFragment.D(this.a)))) {
            int v2_2;
            int v2_1 = p2.getLayoutManager();
            String v4_1 = 0;
            if (!(v2_1 instanceof androidx.recyclerview.widget.LinearLayoutManager)) {
                v2_2 = 0;
            } else {
                v2_2 = ((androidx.recyclerview.widget.LinearLayoutManager) v2_1);
            }
            if (v2_2 != 0) {
                int v3_4 = com.yunke.home.ui.newai.dataset.DatasetChooseFragment.A(this.a);
                if (v3_4 != 0) {
                    v4_1 = v3_4;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                int v3_6 = v4_1.getItemCount();
                int v2_3 = v2_2.findLastVisibleItemPosition();
                if ((v3_6 > 0) && (v2_3 >= (v3_6 - 3))) {
                    com.yunke.home.ui.newai.dataset.DatasetChooseFragment.C(this.a).l();
                }
            }
        }
        return;
    }
}
