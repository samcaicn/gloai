package com.yunke.home.ui.interactionbank.add;
public final class AddInteractionCommentVoiceAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.p c;

    public AddInteractionCommentVoiceAdapter(j4.l p3, j4.p p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onPlayListener");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onRemoveListener");
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.interactionbank.add.AddInteractionCommentVoiceAdapter p0, com.yunke.home.model.db.table.InteractionMaterialVoiceEntity p1, android.view.View p2)
    {
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentVoiceAdapter.x(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.interactionbank.add.AddInteractionCommentVoiceAdapter p0, com.yunke.home.model.db.table.InteractionMaterialVoiceEntity p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentVoiceAdapter.y(p0, p1, p2, p3);
        return;
    }

    public static final void x(com.yunke.home.ui.interactionbank.add.AddInteractionCommentVoiceAdapter p0, com.yunke.home.model.db.table.InteractionMaterialVoiceEntity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        p0.b.invoke(p1);
        return;
    }

    public static final void y(com.yunke.home.ui.interactionbank.add.AddInteractionCommentVoiceAdapter p0, com.yunke.home.model.db.table.InteractionMaterialVoiceEntity p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$viewHolder");
        p0.c.invoke(p1, Integer.valueOf(p2.getBindingAdapterPosition()));
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.w(p1, ((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.z(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p7, com.yunke.home.model.db.table.InteractionMaterialVoiceEntity p8)
    {
        com.yunke.home.ui.interactionbank.add.j v2_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        android.widget.ImageView v0_4 = ((com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding) p7.a());
        if (p8.getType() != 0) {
            v2_0 = com.yunke.home.R$drawable.icon_record_voice_icon;
        } else {
            v2_0 = com.yunke.home.R$drawable.icon_up_voice_icon;
        }
        com.yunke.home.ui.interactionbank.add.j v2_5;
        v0_4.ivUpFileImg.setImageResource(v2_0);
        v0_4.tvUpFileName.setText(p8.getFileName());
        com.yunke.home.ui.interactionbank.add.k v1_1 = v0_4.tvUpFileName;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "tvUpFileName");
        com.yunke.home.ui.interactionbank.add.j v2_3 = p8.getFileName();
        if ((v2_3 != null) && (v2_3.length() != 0)) {
            v2_5 = 0;
        } else {
            v2_5 = 1;
        }
        x.c.s(v1_1, (v2_5 ^ 1));
        com.yunke.home.ui.interactionbank.add.k v1_2 = v0_4.tvUpFileMsg;
        com.yunke.home.ui.interactionbank.add.j v2_9 = a3.k.b((p8.getDuration() / 1000));
        String v3_2 = a3.d.a.b(p8.getSize());
        StringBuilder v4_3 = new StringBuilder();
        v4_3.append(v2_9);
        v4_3.append(" ");
        v4_3.append(v3_2);
        v1_2.setText(v4_3.toString());
        v0_4.tvPlay.setOnClickListener(new com.yunke.home.ui.interactionbank.add.j(this, p8));
        v0_4.ivDelete.setOnClickListener(new com.yunke.home.ui.interactionbank.add.k(this, p8, p7));
        return;
    }

    public com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding z(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding v0_3 = com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }
}
