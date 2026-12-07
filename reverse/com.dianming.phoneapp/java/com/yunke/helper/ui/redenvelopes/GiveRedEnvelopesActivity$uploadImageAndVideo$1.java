package com.yunke.helper.ui.redenvelopes;
public final class GiveRedEnvelopesActivity$uploadImageAndVideo$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity a;
    final synthetic com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody b;

    GiveRedEnvelopesActivity$uploadImageAndVideo$1(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p1, com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        super.onError(p2);
        com.yunke.common.utils.f.a();
        com.yunke.helper.util.f.a("上传失败,请稍后重试");
        com.yunke.util.GsonUtils.a.d(p2);
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "failMessage");
        super.netFail(p2, p3);
        com.yunke.common.utils.f.a();
        com.yunke.helper.util.f.a("网络异常,请稍后重试");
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
        com.yunke.util.GsonUtils.a.d(p2);
        com.yunke.common.utils.f.a();
        com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.U(this.a, ((com.yunke.common.net.entity.FileEntity) p2.getData()).getFilePath());
        com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody v2_2 = this.b;
        if (v2_2 != null) {
            com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.R(this.a, v2_2);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
