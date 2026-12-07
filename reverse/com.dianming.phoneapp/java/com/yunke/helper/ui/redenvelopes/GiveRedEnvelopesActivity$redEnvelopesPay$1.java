package com.yunke.helper.ui.redenvelopes;
public final class GiveRedEnvelopesActivity$redEnvelopesPay$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity a;

    GiveRedEnvelopesActivity$redEnvelopesPay$1(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        if (p1 != null) {
            com.yunke.helper.util.f.a(p1.getMessage());
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        com.yunke.helper.vip.c.d(this.a).f(((com.yunke.common.net.entity.redenvelopes.RedEnvelopesPayDataEntity) p2.getData()).getWechatResult().getPrepayId());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
