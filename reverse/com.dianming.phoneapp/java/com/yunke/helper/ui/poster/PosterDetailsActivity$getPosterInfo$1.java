package com.yunke.helper.ui.poster;
public final class PosterDetailsActivity$getPosterInfo$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.poster.PosterDetailsActivity a;

    PosterDetailsActivity$getPosterInfo$1(com.yunke.helper.ui.poster.PosterDetailsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "body");
        android.widget.TextView v0_39 = com.bumptech.glide.b.I(this.a).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().w0(-2147483648, com.yunke.helper.ui.DpUtil.a(this.a, 427))).x(2131231034)).x0(2131231034))).O(com.yunke.common.utils.o.e(((com.yunke.common.net.entity.PosterInfoDataEntity) p7.getData()).getPoster().getAliossUrl()));
        long v1_28 = com.yunke.helper.ui.poster.PosterDetailsActivity.N(this.a);
        com.yunke.helper.ui.databinding.ActivityPosterDetailsBinding v2_2 = 0;
        if (v1_28 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_28 = 0;
        }
        v0_39.p1(v1_28.ivContent);
        com.yunke.helper.ui.poster.PosterDetailsActivity.T(this.a, ((com.yunke.common.net.entity.PosterInfoDataEntity) p7.getData()).getPoster().getId());
        com.yunke.helper.ui.poster.PosterDetailsActivity.V(this.a, ((com.yunke.common.net.entity.PosterInfoDataEntity) p7.getData()).getPoster().getIsShowCard());
        com.yunke.helper.ui.poster.PosterDetailsActivity.S(this.a, ((com.yunke.common.net.entity.PosterInfoDataEntity) p7.getData()).getPoster().getDesignId());
        if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.PosterInfoDataEntity) p7.getData()).getUserName())) {
            android.widget.TextView v0_49 = com.yunke.helper.ui.poster.PosterDetailsActivity.N(this.a);
            if (v0_49 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_49 = 0;
            }
            v0_49.tvUserName.setText(((com.yunke.common.net.entity.PosterInfoDataEntity) p7.getData()).getUserName());
        }
        if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.PosterInfoDataEntity) p7.getData()).getUserMajor())) {
            android.widget.TextView v0_2 = com.yunke.helper.ui.poster.PosterDetailsActivity.N(this.a);
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            v0_2.tvMajor.setText(((com.yunke.common.net.entity.PosterInfoDataEntity) p7.getData()).getUserMajor());
        }
        if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.PosterInfoDataEntity) p7.getData()).getUserPhone())) {
            android.widget.TextView v0_9 = com.yunke.helper.ui.poster.PosterDetailsActivity.N(this.a);
            if (v0_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_9 = 0;
            }
            v0_9.clPhone.setVisibility(8);
        } else {
            android.widget.TextView v0_12 = com.yunke.helper.ui.poster.PosterDetailsActivity.N(this.a);
            if (v0_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_12 = 0;
            }
            v0_12.clPhone.setVisibility(0);
            android.widget.TextView v0_15 = com.yunke.helper.ui.poster.PosterDetailsActivity.N(this.a);
            if (v0_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_15 = 0;
            }
            v0_15.tvPhone.setText(((com.yunke.common.net.entity.PosterInfoDataEntity) p7.getData()).getUserPhone());
        }
        if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.PosterInfoDataEntity) p7.getData()).getUserCompanyName())) {
            android.widget.TextView v0_22 = com.yunke.helper.ui.poster.PosterDetailsActivity.N(this.a);
            if (v0_22 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_22 = 0;
            }
            v0_22.clCompany.setVisibility(8);
        } else {
            android.widget.TextView v0_25 = com.yunke.helper.ui.poster.PosterDetailsActivity.N(this.a);
            if (v0_25 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_25 = 0;
            }
            v0_25.clCompany.setVisibility(0);
            android.widget.TextView v0_28 = com.yunke.helper.ui.poster.PosterDetailsActivity.N(this.a);
            if (v0_28 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_28 = 0;
            }
            v0_28.tvCompany.setText(((com.yunke.common.net.entity.PosterInfoDataEntity) p7.getData()).getUserCompanyName());
        }
        android.widget.TextView v0_31 = com.yunke.helper.ui.poster.PosterDetailsActivity.N(this.a);
        if (v0_31 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_31 = 0;
        }
        v0_31.tvPosterName.setText(((com.yunke.common.net.entity.PosterInfoDataEntity) p7.getData()).getPoster().getName());
        android.widget.TextView v0_34 = this.a;
        long v1_20 = ((com.yunke.common.net.entity.PosterInfoDataEntity) p7.getData()).getPoster().getName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_20, "body.data.poster.name");
        com.yunke.helper.ui.poster.PosterDetailsActivity.U(v0_34, v1_20);
        android.widget.TextView v0_36 = com.yunke.helper.ui.poster.PosterDetailsActivity.N(this.a);
        if (v0_36 != null) {
            v2_2 = v0_36;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_2.tvTime.setText(com.yunke.common.utils.e.K(((com.yunke.common.net.entity.PosterInfoDataEntity) p7.getData()).getPoster().getCreateTime()));
        com.yunke.helper.ui.poster.PosterDetailsActivity.L(this.a);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
