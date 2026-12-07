package com.yunke.helper.ui.redenvelopes;
public final class RedEnvelopesWechatTagSelectionActivity$downloadCoverResources$1 extends com.bumptech.glide.request.target.n {
    final synthetic com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity d;
    final synthetic com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity e;

    RedEnvelopesWechatTagSelectionActivity$downloadCoverResources$1(com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity p1, com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity p2)
    {
        this.d = p1;
        this.e = p2;
        super(-2147483648, -2147483648);
        return;
    }

    public void d(android.graphics.Bitmap p4, com.bumptech.glide.request.transition.f p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "resource");
        p4.getWidth();
        p4.getHeight();
        if ((p4.getWidth() != 660) || (p4.getHeight() != 528)) {
            p4 = com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity.R(this.d, p4, 660, 528);
        }
        com.bumptech.glide.b.I(this.d).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().w0(-2147483648, -2147483648)).m())).u().y1(this.e.getHeaderUrl()).m1(new com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity$downloadCoverResources$1$onResourceReady$1(this.d, p4, this.e));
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
        com.bumptech.glide.b.I(this.d).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().w0(-2147483648, -2147483648)).m())).u().y1(this.e.getHeaderUrl()).m1(new com.yunke.helper.ui.redenvelopes.RedEnvelopesWechatTagSelectionActivity$downloadCoverResources$1$onLoadFailed$1(this.d, this.e));
        return;
    }
}
