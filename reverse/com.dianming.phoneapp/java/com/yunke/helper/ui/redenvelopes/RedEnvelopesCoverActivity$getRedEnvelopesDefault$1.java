package com.yunke.helper.ui.redenvelopes;
public final class RedEnvelopesCoverActivity$getRedEnvelopesDefault$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity a;

    RedEnvelopesCoverActivity$getRedEnvelopesDefault$1(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        com.yunke.helper.ui.redenvelopes.adapter.ReadPacketCoverAdapter v0_2 = this.a;
        com.yunke.helper.ui.redenvelopes.adapter.ReadPacketCoverAdapter v4_8 = ((com.yunke.common.net.entity.redenvelopes.RedEnvelopeDefalutEntity) p4.getData()).getCover().getId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "body.data.cover.id");
        com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.T(v0_2, v4_8);
        com.yunke.helper.ui.redenvelopes.adapter.ReadPacketCoverAdapter v4_2 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
        com.yunke.helper.ui.redenvelopes.adapter.ReadPacketCoverAdapter v0_1 = 0;
        if (v4_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v4_2 = 0;
        }
        v4_2.updateSelected(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.O(this.a));
        com.yunke.helper.ui.redenvelopes.adapter.ReadPacketCoverAdapter v4_4 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
        if (v4_4 != null) {
            v0_1 = v4_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_1.notifyDataSetChanged();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
