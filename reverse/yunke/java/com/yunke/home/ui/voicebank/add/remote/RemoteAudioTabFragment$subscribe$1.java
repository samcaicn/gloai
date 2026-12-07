package com.yunke.home.ui.voicebank.add.remote;
final class RemoteAudioTabFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment this$0;

    public RemoteAudioTabFragment$subscribe$1(com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment p1)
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
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment.z(this.this$0).clear();
                    if (((java.util.Collection) ((p.a) p3).c()).isEmpty()) {
                        com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment v3_6 = ((com.yunke.home.databinding.FragmentShowMediaTabBinding) this.this$0.getVb()).layoutTabEmpty.getRoot();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "getRoot(...)");
                        x.c.r(v3_6);
                    } else {
                        com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment.z(this.this$0).addAll(((java.util.Collection) ((p.a) p3).c()));
                        com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment v3_13 = ((com.yunke.home.databinding.FragmentShowMediaTabBinding) this.this$0.getVb()).layoutTabEmpty.getRoot();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_13, "getRoot(...)");
                        x.c.e(v3_13);
                    }
                    com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment.D(this.this$0);
                    com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment.A(this.this$0);
                    com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment.B(this.this$0);
                    return;
                }
            } else {
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment v2_5 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "requireContext(...)");
            com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment v3_18 = com.android.sdk.net.NetContext.Companion.get().createMessage(((p.b) p3).a());
            if (v3_18 == null) {
                v3_18 = "";
            }
            com.android.lib.base.utils.l.a.d(v2_5, v3_18);
            return;
        }
    }
}
