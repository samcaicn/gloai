package com.yunke.helper.ui.redenvelopes;
public final class RedEnvelopesCoverActivity$uploadImage$1 extends com.yunke.net.a {
    final synthetic String a;
    final synthetic com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity b;

    RedEnvelopesCoverActivity$uploadImage$1(String p1, com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p2)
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
        com.yunke.helper.util.f.a(p2.getMessage());
        com.yunke.util.GsonUtils.a.d(p2);
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "failMessage");
        super.netFail(p2, p3);
        com.yunke.common.utils.f.a();
        com.yunke.helper.util.f.a(p3);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        com.yunke.common.utils.f.a();
        com.yunke.util.GsonUtils.a.d(p4);
        com.yunke.helper.dialog.RedEnvelopesCoverDialog v0_3 = new com.yunke.helper.dialog.RedEnvelopesCoverDialog();
        String v1_2 = new android.os.Bundle();
        v1_2.putSerializable("url", ((com.yunke.common.net.entity.FileEntity) p4.getData()).getFilePath());
        v1_2.putString("localPath", this.a);
        v1_2.putBoolean("iscreate", 1);
        v1_2.putInt("type", com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.S(this.b));
        v0_3.setArguments(v1_2);
        v0_3.show(this.b.getSupportFragmentManager(), "");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
