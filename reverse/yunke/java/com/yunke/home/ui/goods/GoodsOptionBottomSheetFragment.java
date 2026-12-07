package com.yunke.home.ui.goods;
public final class GoodsOptionBottomSheetFragment extends com.google.android.material.bottomsheet.BottomSheetDialogFragment {
    public static final com.yunke.home.ui.goods.GoodsOptionBottomSheetFragment$Companion Companion;

    static GoodsOptionBottomSheetFragment()
    {
        com.yunke.home.ui.goods.GoodsOptionBottomSheetFragment.Companion = new com.yunke.home.ui.goods.GoodsOptionBottomSheetFragment$Companion(0);
        return;
    }

    public GoodsOptionBottomSheetFragment()
    {
        return;
    }

    public static synthetic void w(com.yunke.home.ui.goods.GoodsOptionBottomSheetFragment p0, int p1, android.view.View p2)
    {
        com.yunke.home.ui.goods.GoodsOptionBottomSheetFragment.z(p0, p1, p2);
        return;
    }

    public static synthetic void x(com.yunke.home.ui.goods.GoodsOptionBottomSheetFragment p0, int p1, android.view.View p2)
    {
        com.yunke.home.ui.goods.GoodsOptionBottomSheetFragment.y(p0, p1, p2);
        return;
    }

    public static final void y(com.yunke.home.ui.goods.GoodsOptionBottomSheetFragment p2, int p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        androidx.fragment.app.FragmentManager v4_1 = p2.getParentFragmentManager();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putInt("position", p3);
        v4_1.setFragmentResult("goods_option_request_edit", v0_1);
        p2.dismiss();
        return;
    }

    public static final void z(com.yunke.home.ui.goods.GoodsOptionBottomSheetFragment p2, int p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        androidx.fragment.app.FragmentManager v4_1 = p2.getParentFragmentManager();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putInt("position", p3);
        v4_1.setFragmentResult("goods_option_request_delete", v0_1);
        p2.dismiss();
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setStyle(1, com.yunke.home.R$style.BottomDialog);
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p2, android.view.ViewGroup p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        String v2_2 = com.yunke.home.databinding.BottomSheetGoodsOptionBinding.inflate(p2, p3, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "inflate(...)");
        android.widget.TextView v3_4 = this.getArguments();
        int v4_1 = -1;
        if (v3_4 != null) {
            v4_1 = v3_4.getInt("position", -1);
        }
        v2_2.tvEdit.setOnClickListener(new com.yunke.home.ui.goods.j(this, v4_1));
        v2_2.tvDelete.setOnClickListener(new com.yunke.home.ui.goods.k(this, v4_1));
        androidx.constraintlayout.widget.ConstraintLayout v1_1 = v2_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getRoot(...)");
        return v1_1;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        int v1_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        int v1_0 = p2.getParent();
        if (!(v1_0 instanceof android.view.View)) {
            v1_1 = 0;
        } else {
            v1_1 = ((android.view.View) v1_0);
        }
        if (v1_1 != 0) {
            v1_1.setBackground(0);
            return;
        } else {
            return;
        }
    }
}
