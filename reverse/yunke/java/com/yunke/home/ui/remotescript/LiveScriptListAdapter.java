package com.yunke.home.ui.remotescript;
public final class LiveScriptListAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;

    public LiveScriptListAdapter(j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onItemClick");
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public static synthetic void u(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.remotescript.LiveScriptListAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.remotescript.LiveScriptListAdapter.w(p0, p1, p2);
        return;
    }

    public static final void w(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.remotescript.LiveScriptListAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.model.response.LiveScriptResponse v0_3 = p0.getBindingAdapterPosition();
        if (v0_3 != -1) {
            com.yunke.home.model.response.LiveScriptResponse v0_2 = ((com.yunke.home.model.response.LiveScriptResponse) p1.getItem(v0_3));
            if (v0_2 != null) {
                p1.b.invoke(v0_2);
            }
        }
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.v(p1, ((com.yunke.home.model.response.LiveScriptResponse) p2));
        return;
    }

    public void s(com.android.lib.base.adapter.recycler.BindingViewHolder p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        super.s(p3);
        p3.itemView.setOnClickListener(new com.yunke.home.ui.remotescript.a(p3, this));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.x(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p2, com.yunke.home.model.response.LiveScriptResponse p3)
    {
        com.google.android.material.imageview.ShapeableImageView v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        super.n(p2, p3);
        android.widget.TextView v1_3 = ((com.yunke.home.databinding.ItemLiveScriptBinding) p2.a());
        com.bumptech.glide.RequestBuilder v2_8 = v1_3.tvGoodsName;
        com.google.android.material.imageview.ShapeableImageView v0_1 = p3.getGoods();
        if (v0_1 == null) {
            v0_2 = "云端剧本";
        } else {
            v0_2 = v0_1.getName();
            if (v0_2 == null) {
            }
        }
        v2_8.setText(v0_2);
        com.bumptech.glide.RequestBuilder v2_1 = v1_3.tvContent;
        com.google.android.material.imageview.ShapeableImageView v0_3 = p3.getContentOmit();
        if (v0_3 == null) {
            v0_3 = "";
        }
        com.bumptech.glide.RequestBuilder v2_4;
        v2_1.setText(v0_3);
        com.bumptech.glide.RequestBuilder v2_2 = p3.getGoods();
        if (v2_2 == null) {
            v2_4 = 0;
        } else {
            com.bumptech.glide.RequestBuilder v2_3 = v2_2.getMainPicPaths();
            if (v2_3 == null) {
            } else {
                v2_4 = ((String) kotlin.collections.CollectionsKt___CollectionsKt.d0(v2_3));
            }
        }
        if ((v2_4 != null) && (v2_4.length() != 0)) {
            com.bumptech.glide.Glide.with(v1_3.ivGoodsPic).load(v2_4).into(v1_3.ivGoodsPic);
            android.widget.TextView v1_0 = v1_3.tvGoodsPicEmpty;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "tvGoodsPicEmpty");
            x.c.e(v1_0);
            return;
        } else {
            v1_3.ivGoodsPic.setImageResource(17170432);
            android.widget.TextView v1_1 = v1_3.tvGoodsPicEmpty;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "tvGoodsPicEmpty");
            x.c.r(v1_1);
            return;
        }
    }

    public com.yunke.home.databinding.ItemLiveScriptBinding x(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemLiveScriptBinding v0_1 = com.yunke.home.databinding.ItemLiveScriptBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }
}
