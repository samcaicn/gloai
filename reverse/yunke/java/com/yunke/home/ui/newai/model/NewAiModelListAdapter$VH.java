package com.yunke.home.ui.newai.model;
public final class NewAiModelListAdapter$VH extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    private final com.yunke.home.databinding.ItemChooseAiNumericalEmployeesBinding binding;

    public NewAiModelListAdapter$VH(android.view.ViewGroup p2, com.yunke.home.databinding.ItemChooseAiNumericalEmployeesBinding p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "binding");
        super(p3.getRoot());
        super.binding = p3;
        return;
    }

    public synthetic NewAiModelListAdapter$VH(android.view.ViewGroup p1, com.yunke.home.databinding.ItemChooseAiNumericalEmployeesBinding p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = com.yunke.home.databinding.ItemChooseAiNumericalEmployeesBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "inflate(...)");
        }
        this(p1, p2);
        return;
    }

    public final com.yunke.home.databinding.ItemChooseAiNumericalEmployeesBinding getBinding()
    {
        return this.binding;
    }
}
