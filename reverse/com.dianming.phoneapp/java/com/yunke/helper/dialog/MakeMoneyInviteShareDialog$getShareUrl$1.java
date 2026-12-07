package com.yunke.helper.dialog;
public final class MakeMoneyInviteShareDialog$getShareUrl$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.dialog.MakeMoneyInviteShareDialog a;

    MakeMoneyInviteShareDialog$getShareUrl$1(com.yunke.helper.dialog.MakeMoneyInviteShareDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        if (p5 != null) {
            com.bumptech.glide.l v0_0 = this.a;
            android.graphics.Bitmap v1_5 = ((com.yunke.common.net.entity.InvitationInformationEntity) p5.getData()).getInviteUrl();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "body.data.inviteUrl");
            com.yunke.helper.dialog.MakeMoneyInviteShareDialog.d0(v0_0, v1_5);
            com.bumptech.glide.l v0_1 = this.a;
            android.widget.ImageView v5_3 = ((com.yunke.common.net.entity.InvitationInformationEntity) p5.getData()).getInviteNewUrl();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "body.data.inviteNewUrl");
            com.yunke.helper.dialog.MakeMoneyInviteShareDialog.c0(v0_1, v5_3);
            if (!android.text.TextUtils.isEmpty(com.yunke.helper.dialog.MakeMoneyInviteShareDialog.b0(this.a))) {
                android.widget.ImageView v5_9 = ((android.widget.ImageView) this.a.findViewById(2131363702));
                com.bumptech.glide.l v0_5 = com.bumptech.glide.b.F(this.a.getContext());
                android.graphics.Bitmap v1_2 = this.a;
                android.content.Context v2_0 = v1_2.getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "context");
                v0_5.I(v1_2.e0(v2_0)).p1(v5_9);
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
