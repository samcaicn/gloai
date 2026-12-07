package com.yunke.helper.ui.redenvelopes;
public final class GiveRedEnvelopesActivity$mHandler$1 extends android.os.Handler {
    final synthetic com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity a;

    GiveRedEnvelopesActivity$mHandler$1(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p1)
    {
        this.a = p1;
        return;
    }

    public void handleMessage(android.os.Message p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msg");
        if (p3.arg1 == 1) {
            com.yunke.common.utils.f.a();
            String v3_1 = p3.getData().getString("filePath", "");
            if (android.text.TextUtils.isEmpty(v3_1)) {
                com.yunke.helper.util.f.a("文件上传失败,请稍后重试");
            } else {
                com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity v0_2 = this.a;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "filePath");
                com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.W(v0_2, v3_1, 0);
                return;
            }
        }
        return;
    }
}
