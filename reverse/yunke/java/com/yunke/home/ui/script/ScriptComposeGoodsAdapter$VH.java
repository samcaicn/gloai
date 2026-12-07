package com.yunke.home.ui.script;
public final class ScriptComposeGoodsAdapter$VH extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    public final com.yunke.home.databinding.ItemScriptComposeGoodsBinding a;
    public final synthetic com.yunke.home.ui.script.ScriptComposeGoodsAdapter b;

    public ScriptComposeGoodsAdapter$VH(com.yunke.home.ui.script.ScriptComposeGoodsAdapter p3, com.yunke.home.databinding.ItemScriptComposeGoodsBinding p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "vb");
        this.b = p3;
        super(p4.getRoot());
        super.a = p4;
        p4.getRoot().setOnClickListener(new com.yunke.home.ui.script.m(super, p3));
        p4.ivMore.setOnClickListener(new com.yunke.home.ui.script.n(super, p3));
        return;
    }

    public static synthetic void a(com.yunke.home.ui.script.ScriptComposeGoodsAdapter$VH p0, com.yunke.home.ui.script.ScriptComposeGoodsAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.script.ScriptComposeGoodsAdapter$VH.c(p0, p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.script.ScriptComposeGoodsAdapter$VH p0, com.yunke.home.ui.script.ScriptComposeGoodsAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.script.ScriptComposeGoodsAdapter$VH.d(p0, p1, p2);
        return;
    }

    public static final void c(com.yunke.home.ui.script.ScriptComposeGoodsAdapter$VH p1, com.yunke.home.ui.script.ScriptComposeGoodsAdapter p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$1");
        Integer v1_2 = p1.getBindingAdapterPosition();
        if ((v1_2 >= null) && (v1_2 < p2.getItemCount())) {
            p2.j(v1_2);
            j4.p v3_1 = com.yunke.home.ui.script.ScriptComposeGoodsAdapter.f(p2);
            com.yunke.home.model.response.GoodsBean v2_1 = com.yunke.home.ui.script.ScriptComposeGoodsAdapter.e(p2, v1_2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "access$getItem(...)");
            v3_1.invoke(v2_1, Integer.valueOf(v1_2));
        }
        return;
    }

    public static final void d(com.yunke.home.ui.script.ScriptComposeGoodsAdapter$VH p1, com.yunke.home.ui.script.ScriptComposeGoodsAdapter p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$1");
        Integer v1_2 = p1.getBindingAdapterPosition();
        if ((v1_2 >= null) && (v1_2 < p2.getItemCount())) {
            j4.p v3_1 = com.yunke.home.ui.script.ScriptComposeGoodsAdapter.g(p2);
            com.yunke.home.model.response.GoodsBean v2_1 = com.yunke.home.ui.script.ScriptComposeGoodsAdapter.e(p2, v1_2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "access$getItem(...)");
            v3_1.invoke(v2_1, Integer.valueOf(v1_2));
        }
        return;
    }

    public final void e(com.yunke.home.model.response.GoodsBean p2, int p3, boolean p4)
    {
        int v4_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "item");
        this.a.tvName.setText(p2.getName());
        this.a.getRoot().setSelected(p4);
        androidx.constraintlayout.widget.ConstraintLayout vtmp3 = this.a.getRoot();
        if (p4 == 0) {
            v4_1 = 17170445;
        } else {
            v4_1 = com.yunke.home.R$drawable.bg_f7f8fa_5;
        }
        com.bumptech.glide.RequestBuilder v2_2;
        vtmp3.setBackgroundResource(v4_1);
        com.bumptech.glide.RequestBuilder v2_1 = p2.getMainPicPaths();
        if (v2_1 == null) {
            v2_2 = 0;
        } else {
            v2_2 = ((String) kotlin.collections.CollectionsKt___CollectionsKt.d0(v2_1));
        }
        if ((v2_2 != null) && (v2_2.length() != 0)) {
            ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(this.a.getRoot().getContext()).load(v2_2).placeholder(com.yunke.home.R$drawable.bg_ff_5)).error(com.yunke.home.R$drawable.bg_ff_5)).transition(com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions.withCrossFade()).into(this.a.ivThumb);
            return;
        } else {
            this.a.ivThumb.setImageResource(0);
            this.a.ivThumb.setBackgroundResource(com.yunke.home.R$drawable.bg_ff_5);
            return;
        }
    }
}
