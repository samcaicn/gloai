package com.yunke.helper.ui.redenvelopes;
public final class RedEnvelopesCoverActivity$selectImg$1 implements com.luck.picture.lib.listener.OnResultCallbackListener {
    final synthetic com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity a;

    RedEnvelopesCoverActivity$selectImg$1(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onCancel()
    {
        return;
    }

    public void onResult(java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "result");
        com.yunke.util.GsonUtils.a.d(p3);
        if (p3.size() > 0) {
            String v3_1 = ((com.luck.picture.lib.entity.LocalMedia) p3.get(0));
            if (!v3_1.isCut()) {
                com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity v0_2 = this.a;
                String v3_2 = v3_1.getRealPath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "model.realPath");
                com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.V(v0_2, v3_2);
            } else {
                com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity v0_4 = this.a;
                String v3_3 = v3_1.getCutPath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "model.cutPath");
                com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.V(v0_4, v3_3);
                return;
            }
        }
        return;
    }
}
