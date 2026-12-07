package com.yunke.home.ui.goods;
final class GoodsDetailActivity$setupMainPager$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.goods.GoodsDetailActivity this$0;

    public GoodsDetailActivity$setupMainPager$1(com.yunke.home.ui.goods.GoodsDetailActivity p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((android.widget.ImageView) p1), ((String) p2));
        return kotlin.l.a;
    }

    public final void invoke(android.widget.ImageView p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "iv");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        if (p3.length() <= 0) {
            p2.setImageResource(com.yunke.home.R$drawable.bg_ff_5);
            return;
        } else {
            ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(this.this$0).load(p3).centerCrop()).placeholder(com.yunke.home.R$drawable.bg_ff_5)).error(com.yunke.home.R$drawable.bg_ff_5)).transition(com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions.withCrossFade()).into(p2);
            return;
        }
    }
}
