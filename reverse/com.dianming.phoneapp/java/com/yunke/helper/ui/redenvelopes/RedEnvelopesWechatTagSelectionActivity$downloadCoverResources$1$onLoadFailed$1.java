package com.yunke.helper.ui.redenvelopes;
public final class RedEnvelopesWechatTagSelectionActivity$downloadCoverResources$1$onLoadFailed$1 extends com.bumptech.glide.request.target.n {
    final synthetic com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity d;
    final synthetic com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity e;

    RedEnvelopesWechatTagSelectionActivity$downloadCoverResources$1$onLoadFailed$1(com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity p1, com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity p2)
    {
        this.d = p1;
        this.e = p2;
        super(-2147483648, -2147483648);
        return;
    }

    public void d(android.graphics.Bitmap p3, com.bumptech.glide.request.transition.f p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "resource");
        android.graphics.Bitmap v3_1 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.P(this.d, p3);
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity v4_2 = this.d;
        String v0_1 = this.e.getNickName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "item.nickName");
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.N(v4_2, 0, v3_1, v0_1);
        return;
    }

    public bridge synthetic void k(Object p1, com.bumptech.glide.request.transition.f p2)
    {
        this.d(((android.graphics.Bitmap) p1), p2);
        return;
    }

    public void n(android.graphics.drawable.Drawable p3)
    {
        super.n(p3);
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity v3_1 = this.d;
        String v0_1 = this.e.getNickName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "item.nickName");
        com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.N(v3_1, 0, 0, v0_1);
        return;
    }
}
