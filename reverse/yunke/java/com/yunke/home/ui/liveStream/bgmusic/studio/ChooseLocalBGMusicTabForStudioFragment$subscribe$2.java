package com.yunke.home.ui.liveStream.bgmusic.studio;
final class ChooseLocalBGMusicTabForStudioFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment this$0;

    public ChooseLocalBGMusicTabForStudioFragment$subscribe$2(com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment p1)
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
                    com.yunke.home.model.vo.GroupVO v0_17;
                    this.this$0.dismissLoadingDialog();
                    String v1_0 = 0;
                    if ((com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.B(this.this$0).isEmpty()) || (com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.A(this.this$0) >= com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.B(this.this$0).size())) {
                        v0_17 = 0;
                    } else {
                        v0_17 = ((com.yunke.home.model.vo.GroupVO) com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.B(this.this$0).get(com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.A(this.this$0))).getGroupId();
                    }
                    com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.B(this.this$0).clear();
                    if (((java.util.Collection) ((p.a) p6).c()).isEmpty()) {
                        com.yunke.home.model.vo.GroupVO v6_16 = ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.this$0.getVb()).layoutTabEmpty.getRoot();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_16, "getRoot(...)");
                        x.c.r(v6_16);
                        com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.E(this.this$0, 0);
                    } else {
                        com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.B(this.this$0).addAll(((java.util.Collection) ((p.a) p6).c()));
                        com.yunke.home.model.vo.GroupVO v6_24 = ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.this$0.getVb()).layoutTabEmpty.getRoot();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_24, "getRoot(...)");
                        x.c.e(v6_24);
                    }
                    com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.D(this.this$0);
                    if (!com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.B(this.this$0).isEmpty()) {
                        int v3_0;
                        if (v0_17 == null) {
                            v3_0 = 0;
                        } else {
                            java.util.Iterator v2_14 = com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.B(this.this$0).iterator();
                            v3_0 = 0;
                            while (v2_14.hasNext()) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.model.vo.GroupVO) v2_14.next()).getGroupId(), v0_17)) {
                                    v3_0++;
                                }
                            }
                            v3_0 = -1;
                        }
                        if ((v3_0 < 0) || (v3_0 >= com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.B(this.this$0).size())) {
                            com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.F(this.this$0, 0);
                            com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment v5_2 = this.this$0;
                            com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.H(v5_2, ((com.yunke.home.model.vo.GroupVO) com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.B(v5_2).get(0)), 0);
                            return;
                        } else {
                            com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.F(this.this$0, v3_0);
                            com.yunke.home.model.vo.GroupVO v6_3 = com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.C(this.this$0);
                            if (v6_3 != null) {
                                v1_0 = v6_3;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                            }
                            v1_0.z(v3_0);
                            com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment v5_3 = this.this$0;
                            com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.H(v5_3, ((com.yunke.home.model.vo.GroupVO) com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment.B(v5_3).get(v3_0)), v3_0);
                            return;
                        }
                    }
                }
                return;
            } else {
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            com.yunke.home.ui.liveStream.bgmusic.studio.ChooseLocalBGMusicTabForStudioFragment v5_6 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "requireContext(...)");
            com.yunke.home.model.vo.GroupVO v6_10 = com.android.sdk.net.NetContext.Companion.get().createMessage(((p.b) p6).a());
            if (v6_10 == null) {
                v6_10 = "";
            }
            com.android.lib.base.utils.l.a.d(v5_6, v6_10);
            return;
        }
    }
}
