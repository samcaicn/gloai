package com.yunke.helper.ui.wxcontacts.adapter;
final class AddressBookLabelEditAdapter$StarLabelViewHolder extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    private final android.widget.TextView a;
    private final android.widget.TextView b;
    private final androidx.constraintlayout.widget.ConstraintLayout c;
    private final android.widget.ImageView d;

    public AddressBookLabelEditAdapter$StarLabelViewHolder(android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "itemView");
        super(p3);
        String v0_10 = p3.findViewById(2131365449);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_10, "null cannot be cast to non-null type android.widget.TextView");
        super.a = ((android.widget.TextView) v0_10);
        String v0_2 = p3.findViewById(2131365448);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2, "null cannot be cast to non-null type android.widget.TextView");
        super.b = ((android.widget.TextView) v0_2);
        String v0_5 = p3.findViewById(2131362280);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        super.c = ((androidx.constraintlayout.widget.ConstraintLayout) v0_5);
        android.widget.ImageView v3_1 = p3.findViewById(2131363583);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1, "null cannot be cast to non-null type android.widget.ImageView");
        super.d = ((android.widget.ImageView) v3_1);
        return;
    }

    public final androidx.constraintlayout.widget.ConstraintLayout a()
    {
        return this.c;
    }

    public final android.widget.ImageView b()
    {
        return this.d;
    }

    public final android.widget.TextView c()
    {
        return this.b;
    }

    public final android.widget.TextView d()
    {
        return this.a;
    }
}
