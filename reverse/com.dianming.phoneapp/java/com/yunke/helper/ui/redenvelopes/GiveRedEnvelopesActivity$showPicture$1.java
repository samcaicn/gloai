package com.yunke.helper.ui.redenvelopes;
public final class GiveRedEnvelopesActivity$showPicture$1 implements com.luck.picture.lib.listener.OnResultCallbackListener {
    final synthetic com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity a;

    GiveRedEnvelopesActivity$showPicture$1(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onCancel()
    {
        return;
    }

    public void onResult(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "result");
        com.yunke.util.GsonUtils.a.d(p6);
        if (p6.size() > 0) {
            com.bumptech.glide.l v6_1 = ((com.luck.picture.lib.entity.LocalMedia) p6.get(0));
            com.yunke.helper.ui.databinding.ActivityGiveRedEnvelopesBinding v2 = 0;
            if (!v6_1.getMimeType().equals("video/mp4")) {
                com.bumptech.glide.l v6_2;
                if (!v6_1.isCut()) {
                    v6_2 = v6_1.getRealPath();
                } else {
                    v6_2 = v6_1.getCutPath();
                }
                com.yunke.helper.widget.RoundCornerImageView v0_5 = this.a;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "filePath");
                com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.W(v0_5, v6_2, 0);
                com.bumptech.glide.l v6_3 = com.bumptech.glide.b.I(this.a).O(v6_2);
                com.yunke.helper.widget.RoundCornerImageView v0_9 = com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.O(this.a);
                if (v0_9 != null) {
                    v2 = v0_9;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v6_3.p1(v2.ivMediaContainer);
            } else {
                com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.P(this.a, new java.io.File(v6_1.getRealPath()));
                v6_1.toString();
                if (((com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.P(this.a, new java.io.File(v6_1.getRealPath())) / 1024) / 1024) <= 90) {
                    com.yunke.helper.widget.RoundCornerImageView v0_17 = this.a;
                    String v3_6 = v6_1.getRealPath();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "model.realPath");
                    com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.W(v0_17, v3_6, 0);
                } else {
                    com.yunke.common.utils.f.b();
                    com.yunke.helper.widget.RoundCornerImageView v0_18 = this.a;
                    String v3_7 = v6_1.getRealPath();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "model.realPath");
                    com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.X(v0_18, v3_7);
                }
                com.bumptech.glide.l v6_5 = com.bumptech.glide.b.I(this.a).O(v6_1.getRealPath());
                com.yunke.helper.widget.RoundCornerImageView v0_23 = com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.O(this.a);
                if (v0_23 != null) {
                    v2 = v0_23;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v6_5.p1(v2.ivMediaContainer);
                return;
            }
        }
        return;
    }
}
