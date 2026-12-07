package com.yunke.helper.dialog;
public final class RedEnvelopesCoverDialog$addRedEnvelopesCover$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.dialog.RedEnvelopesCoverDialog a;

    RedEnvelopesCoverDialog$addRedEnvelopesCover$1(com.yunke.helper.dialog.RedEnvelopesCoverDialog p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        org.greenrobot.eventbus.EventBus.getDefault().postSticky(new com.yunke.common.event.RedEnvelopesConverEvent().setType(com.yunke.helper.dialog.RedEnvelopesCoverDialog.o(this.a)).setCover(new com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity().setId(p3.getMessage()).setUrl(com.yunke.helper.dialog.RedEnvelopesCoverDialog.p(this.a))));
        androidx.fragment.app.FragmentActivity v3_4 = this.a.getDialog();
        if (v3_4 != null) {
            v3_4.dismiss();
        }
        this.a.requireActivity().finish();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
