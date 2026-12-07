package com.yunke.home.ui.interactionbank.choosegroup;
public final class ChooseGroupAdapter$VH extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    public final com.yunke.home.databinding.ItemChooseGroupBinding a;

    public ChooseGroupAdapter$VH(android.view.ViewGroup p2, com.yunke.home.databinding.ItemChooseGroupBinding p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "binding");
        super(p3.getRoot());
        super.a = p3;
        return;
    }

    public synthetic ChooseGroupAdapter$VH(android.view.ViewGroup p1, com.yunke.home.databinding.ItemChooseGroupBinding p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = com.yunke.home.databinding.ItemChooseGroupBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "inflate(...)");
        }
        this(p1, p2);
        return;
    }

    public final com.yunke.home.databinding.ItemChooseGroupBinding a()
    {
        return this.a;
    }
}
