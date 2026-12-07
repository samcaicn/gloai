package com.yunke.home.ui.liveStream.interaction.remote;
final class ChooseRemoteInteractionTabFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment this$0;

    public ChooseRemoteInteractionTabFragment$subscribe$1(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p1)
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
        if ((p6 instanceof p.a)) {
            com.yunke.home.model.vo.GroupVO v0_2;
            String v1 = 0;
            if ((com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.C(this.this$0).isEmpty()) || (com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.B(this.this$0) >= com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.C(this.this$0).size())) {
                v0_2 = 0;
            } else {
                v0_2 = ((com.yunke.home.model.vo.GroupVO) com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.C(this.this$0).get(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.B(this.this$0))).getGroupId();
            }
            com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.C(this.this$0).clear();
            if (!((java.util.Collection) ((p.a) p6).c()).isEmpty()) {
                com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.C(this.this$0).addAll(((java.util.Collection) ((p.a) p6).c()));
            }
            com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.F(this.this$0);
            if (com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.C(this.this$0).isEmpty()) {
                com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.H(this.this$0, 0);
            } else {
                int v3;
                if (v0_2 == null) {
                    v3 = 0;
                } else {
                    java.util.Iterator v2_14 = com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.C(this.this$0).iterator();
                    v3 = 0;
                    while (v2_14.hasNext()) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.model.vo.GroupVO) v2_14.next()).getGroupId(), v0_2)) {
                            v3++;
                        }
                    }
                    v3 = -1;
                }
                if ((v3 < 0) || (v3 >= com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.C(this.this$0).size())) {
                    com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.I(this.this$0, 0);
                    com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment v5_3 = this.this$0;
                    com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.K(v5_3, ((com.yunke.home.model.vo.GroupVO) com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.C(v5_3).get(0)), 0);
                    return;
                } else {
                    com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.I(this.this$0, v3);
                    com.yunke.home.model.vo.GroupVO v6_2 = com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.D(this.this$0);
                    if (v6_2 != null) {
                        v1 = v6_2;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                    }
                    v1.z(v3);
                    com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment v5_1 = this.this$0;
                    com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.K(v5_1, ((com.yunke.home.model.vo.GroupVO) com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.C(v5_1).get(v3)), v3);
                    return;
                }
            }
        }
        return;
    }
}
