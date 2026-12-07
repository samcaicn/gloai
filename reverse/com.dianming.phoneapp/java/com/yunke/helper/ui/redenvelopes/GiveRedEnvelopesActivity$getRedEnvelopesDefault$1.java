package com.yunke.helper.ui.redenvelopes;
public final class GiveRedEnvelopesActivity$getRedEnvelopesDefault$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity a;

    GiveRedEnvelopesActivity$getRedEnvelopesDefault$1(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "body");
        com.yunke.helper.widget.RoundCornerImageView v0_1 = com.yunke.util.GsonUtils.a;
        v0_1.d(p8);
        int v1_0 = com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.O(this.a);
        int v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        v1_0.etName.setText(((com.yunke.common.net.entity.redenvelopes.RedEnvelopeDefalutEntity) p8.getData()).getSenderName());
        if (!com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.Q(this.a)) {
            com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.T(this.a, 1);
            return;
        } else {
            v0_1.d(p8);
            com.yunke.helper.widget.RoundCornerImageView v0_3 = this.a;
            int v1_6 = ((com.yunke.common.net.entity.redenvelopes.RedEnvelopeDefalutEntity) p8.getData()).getCover();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "body.data.cover");
            com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.S(v0_3, v1_6);
            com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity v8_9 = ((com.bumptech.glide.l) com.bumptech.glide.b.I(this.a).X(((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().w0(com.yunke.helper.ui.DpUtil.a(this.a, 30), com.yunke.helper.ui.DpUtil.a(this.a, 42)))).O(((com.yunke.common.net.entity.redenvelopes.RedEnvelopeDefalutEntity) p8.getData()).getCover().getUrl()).i()).V0(com.bumptech.glide.request.i.U0(new com.bumptech.glide.load.resource.bitmap.g0(20)));
            com.yunke.helper.widget.RoundCornerImageView v0_11 = com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.O(this.a);
            if (v0_11 != null) {
                v2 = v0_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v8_9.p1(v2.ivCover);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
