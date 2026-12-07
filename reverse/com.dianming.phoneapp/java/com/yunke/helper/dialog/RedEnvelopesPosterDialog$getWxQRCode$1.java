package com.yunke.helper.dialog;
public final class RedEnvelopesPosterDialog$getWxQRCode$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.dialog.RedEnvelopesPosterDialog a;

    RedEnvelopesPosterDialog$getWxQRCode$1(com.yunke.helper.dialog.RedEnvelopesPosterDialog p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        if ((p2.getMessage() != null) && ((!android.text.TextUtils.isEmpty(p2.getMessage())) && (!android.text.TextUtils.isEmpty(p2.getMessage())))) {
            com.bumptech.glide.l v2_3 = com.bumptech.glide.b.I(this.a.requireActivity()).O(com.yunke.common.utils.o.e(p2.getMessage()));
            android.widget.ImageView v0_7 = com.yunke.helper.dialog.RedEnvelopesPosterDialog.n(this.a);
            if (v0_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_7 = 0;
            }
            v2_3.p1(v0_7.ivQrCode);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
