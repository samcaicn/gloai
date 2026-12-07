package com.yunke.home.ui.interactionbank.remote;
final class RemoteInteractionTabFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment this$0;

    public RemoteInteractionTabFragment$subscribe$1(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p6)
    {
        if (!(p6 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p6, com.android.lib.base.data.a.a)) {
                if (!(p6 instanceof p.a)) {
                    if ((p6 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                } else {
                    com.yunke.home.model.vo.GroupVO v0_18;
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment v1_1 = 0;
                    if ((com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.A(this.this$0).isEmpty()) || (com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.z(this.this$0) >= com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.A(this.this$0).size())) {
                        v0_18 = 0;
                    } else {
                        v0_18 = ((com.yunke.home.model.vo.GroupVO) com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.A(this.this$0).get(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.z(this.this$0))).getGroupId();
                    }
                    com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.A(this.this$0).clear();
                    if (((java.util.Collection) ((p.a) p6).c()).isEmpty()) {
                        com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment v6_15 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.this$0.getVb()).layoutTabEmpty.getRoot();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_15, "getRoot(...)");
                        x.c.r(v6_15);
                        com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.D(this.this$0, 0);
                    } else {
                        com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.A(this.this$0).addAll(((java.util.Collection) ((p.a) p6).c()));
                        com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment v6_23 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.this$0.getVb()).layoutTabEmpty.getRoot();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_23, "getRoot(...)");
                        x.c.e(v6_23);
                    }
                    com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.C(this.this$0);
                    if (!com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.A(this.this$0).isEmpty()) {
                        int v3_0;
                        if (v0_18 == null) {
                            v3_0 = 0;
                        } else {
                            com.yunke.home.model.vo.GroupVO v2_17 = com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.A(this.this$0).iterator();
                            v3_0 = 0;
                            while (v2_17.hasNext()) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.model.vo.GroupVO) v2_17.next()).getGroupId(), v0_18)) {
                                    v3_0++;
                                }
                            }
                            v3_0 = -1;
                        }
                        if ((v3_0 < 0) || (v3_0 >= com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.A(this.this$0).size())) {
                            com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.E(this.this$0, 0);
                            com.yunke.home.model.vo.GroupVO v0_6 = this.this$0;
                            com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.F(v0_6, ((com.yunke.home.model.vo.GroupVO) com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.A(v0_6).get(0)), 0);
                        } else {
                            com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.E(this.this$0, v3_0);
                            com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment v6_3 = com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.B(this.this$0);
                            if (v6_3 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                                v6_3 = 0;
                            }
                            v6_3.z(v3_0);
                            com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment v6_5 = this.this$0;
                            com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.F(v6_5, ((com.yunke.home.model.vo.GroupVO) com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.A(v6_5).get(v3_0)), v3_0);
                        }
                    }
                    androidx.fragment.app.Fragment v5_3 = this.this$0.getParentFragment();
                    if ((v5_3 instanceof com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment)) {
                        v1_1 = ((com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment) v5_3);
                    }
                    if (v1_1 != null) {
                        v1_1.J();
                        return;
                    }
                }
                return;
            } else {
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            androidx.fragment.app.Fragment v5_6 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "requireContext(...)");
            com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment v6_9 = com.android.sdk.net.NetContext.Companion.get().createMessage(((p.b) p6).a());
            if (v6_9 == null) {
                v6_9 = "";
            }
            com.android.lib.base.utils.l.a.d(v5_6, v6_9);
            return;
        }
    }
}
