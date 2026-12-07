package com.yunke.helper.ui.materialHome.adapter;
public final class RoundedBannerAdapter extends com.youth.banner.adapter.BannerAdapter {
    public static final int b = 8;
    private final java.util.List a;

    static RoundedBannerAdapter()
    {
        return;
    }

    public RoundedBannerAdapter(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        super(p2);
        super.a = p2;
        return;
    }

    public void c(com.yunke.helper.ui.materialHome.adapter.RoundedBannerAdapter$BannerViewHolder p2, com.yunke.repository.model.AppADSettingItemModel p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "data");
        if ((!android.text.TextUtils.isEmpty(p3.getContent())) && (!android.text.TextUtils.isEmpty(p3.getImageUrl()))) {
            p5 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "mContext");
            com.yunke.common.util.GlideUtils.a.m(p5, p3.getImageUrl(), p2.a());
        }
        return;
    }

    public com.yunke.helper.ui.materialHome.adapter.RoundedBannerAdapter$BannerViewHolder d(android.view.ViewGroup p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNull(p3);
        android.view.View v3_1 = android.view.LayoutInflater.from(p3.getContext()).inflate(2131559603, p3, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "view");
        return new com.yunke.helper.ui.materialHome.adapter.RoundedBannerAdapter$BannerViewHolder(this, v3_1);
    }

    public bridge synthetic void onBindView(Object p1, Object p2, int p3, int p4)
    {
        this.c(((com.yunke.helper.ui.materialHome.adapter.RoundedBannerAdapter$BannerViewHolder) p1), ((com.yunke.repository.model.AppADSettingItemModel) p2), p3, p4);
        return;
    }

    public bridge synthetic Object onCreateHolder(android.view.ViewGroup p1, int p2)
    {
        return this.d(p1, p2);
    }
}
