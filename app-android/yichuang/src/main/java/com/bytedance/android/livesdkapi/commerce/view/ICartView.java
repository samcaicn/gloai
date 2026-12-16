package com.bytedance.android.livesdkapi.commerce.view;

import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ICartView {
    public static final String FEATURE_WEBP_ANIMATION_VIEW = "feature_webp_animation_view";
    public static final String FEATURE_WEBP_ANIMATION_VIEW_CART = "feature_webp_animation_view_cart";
    public static final String FEATURE_WEBP_ANIMATION_VIEW_D3 = "feature_webp_animation_view_cart_d3";

    void addOnClickListener(View.OnClickListener onClickListener);

    Object getFeature();

    View getView();

    boolean isExpandedViewShow();
}
