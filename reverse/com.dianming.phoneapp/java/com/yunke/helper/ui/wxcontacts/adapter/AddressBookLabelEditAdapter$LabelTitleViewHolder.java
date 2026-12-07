package com.yunke.helper.ui.wxcontacts.adapter;
final class AddressBookLabelEditAdapter$LabelTitleViewHolder extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    private final android.widget.TextView a;
    private final android.widget.TextView b;

    public AddressBookLabelEditAdapter$LabelTitleViewHolder(android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "itemView");
        super(p3);
        int v0_3 = p3.findViewById(2131366050);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3, "null cannot be cast to non-null type android.widget.TextView");
        super.a = ((android.widget.TextView) v0_3);
        android.widget.TextView v3_1 = p3.findViewById(2131365400);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1, "null cannot be cast to non-null type android.widget.TextView");
        super.b = ((android.widget.TextView) v3_1);
        return;
    }

    public final android.widget.TextView a()
    {
        return this.b;
    }

    public final android.widget.TextView b()
    {
        return this.a;
    }
}
