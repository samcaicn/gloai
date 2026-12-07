package com.yunke.helper.ui.redenvelopes;
public final class RedEnvelopesWechatTagSelectionActivity$downloadCoverResources$1$onResourceReady$1 extends com.bumptech.glide.request.target.n {
    final synthetic com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity d;
    final synthetic android.graphics.Bitmap e;
    final synthetic com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity f;

    RedEnvelopesWechatTagSelectionActivity$downloadCoverResources$1$onResourceReady$1(com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity p1, android.graphics.Bitmap p2, com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity p3)
    {
        this.d = p1;
        this.e = p2;
        this.f = p3;
        super(-2147483648, -2147483648);
        return;
    }

    public void d(android.graphics.Bitmap p4, com.bumptech.glide.request.transition.f p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "resource");
        android.graphics.Bitmap v4_1 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.P(this.d, p4);
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity v5_2 = this.d;
        android.graphics.Bitmap v0 = this.e;
        String v1_1 = this.f.getNickName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "item.nickName");
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.N(v5_2, v0, v4_1, v1_1);
        return;
    }

    public bridge synthetic void k(Object p1, com.bumptech.glide.request.transition.f p2)
    {
        this.d(((android.graphics.Bitmap) p1), p2);
        return;
    }

    public void n(android.graphics.drawable.Drawable p4)
    {
        super.n(p4);
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity v4_1 = this.d;
        android.graphics.Bitmap v0 = this.e;
        String v1_1 = this.f.getNickName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "item.nickName");
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.N(v4_1, v0, 0, v1_1);
        return;
    }
}
