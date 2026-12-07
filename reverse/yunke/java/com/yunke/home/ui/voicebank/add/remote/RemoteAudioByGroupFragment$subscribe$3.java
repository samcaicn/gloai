package com.yunke.home.ui.voicebank.add.remote;
final class RemoteAudioByGroupFragment$subscribe$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.voicebank.add.remote.RemoteAudioByGroupFragment this$0;

    public RemoteAudioByGroupFragment$subscribe$3(com.yunke.home.ui.voicebank.add.remote.RemoteAudioByGroupFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p3)
    {
        if (!(p3 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, com.android.lib.base.data.a.a)) {
                if (!(p3 instanceof p.a)) {
                    if ((p3 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                } else {
                    this.this$0.dismissLoadingDialog();
                    int v0_5 = com.yunke.home.ui.voicebank.add.remote.RemoteAudioByGroupFragment.J(this.this$0).h(((p.a) p3).c());
                    if ((v0_5 >= 0) && (v0_5 < com.yunke.home.ui.voicebank.add.remote.RemoteAudioByGroupFragment.J(this.this$0).getItemCount())) {
                        com.yunke.home.ui.voicebank.add.remote.RemoteAudioByGroupFragment.J(this.this$0).k(v0_5, ((p.a) p3).c());
                        return;
                    }
                }
            }
            return;
        } else {
            this.this$0.dismissLoadingDialog();
            com.yunke.home.ui.voicebank.add.remote.RemoteAudioAdapter v2_5 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "requireContext(...)");
            Object v3_5 = ((p.b) p3).a().getMessage();
            if (v3_5 == null) {
                v3_5 = "操作失败";
            }
            com.android.lib.base.utils.l.a.d(v2_5, v3_5);
            return;
        }
    }
}
