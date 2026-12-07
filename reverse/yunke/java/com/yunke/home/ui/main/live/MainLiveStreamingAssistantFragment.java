package com.yunke.home.ui.main.live;
public final class MainLiveStreamingAssistantFragment extends com.android.lib.base.fragment.BaseUIFragment implements android.view.View$OnClickListener {
    public final com.yunke.home.ui.main.live.LiveAssistantEntryAdapter a;

    public MainLiveStreamingAssistantFragment()
    {
        this.a = new com.yunke.home.ui.main.live.LiveAssistantEntryAdapter(new com.yunke.home.ui.main.live.MainLiveStreamingAssistantFragment$materialAdapter$1(this));
        return;
    }

    private final void initView()
    {
        ((com.yunke.home.databinding.FragmentLiveStreamingAssistantBinding) this.getVb()).rvMaterial.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.requireContext(), 2));
        androidx.appcompat.widget.LinearLayoutCompat v0_3 = ((com.yunke.home.databinding.FragmentLiveStreamingAssistantBinding) this.getVb()).rvMaterial;
        int v2_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext(...)");
        v0_3.addItemDecoration(new com.luck.picture.lib.decoration.GridSpacingItemDecoration(2, com.android.lib.base.utils.j.b(v2_0, 15), 0));
        ((com.yunke.home.databinding.FragmentLiveStreamingAssistantBinding) this.getVb()).rvMaterial.setAdapter(this.a);
        ((com.yunke.home.databinding.FragmentLiveStreamingAssistantBinding) this.getVb()).rvMaterial.setItemAnimator(0);
        ((com.yunke.home.databinding.FragmentLiveStreamingAssistantBinding) this.getVb()).slDigitalVideo.setOnClickListener(this);
        return;
    }

    public static final synthetic void z(com.yunke.home.ui.main.live.MainLiveStreamingAssistantFragment p0, com.yunke.home.ui.main.live.LiveAssistantEntry p1)
    {
        p0.A(p1);
        return;
    }

    public final void A(com.yunke.home.ui.main.live.LiveAssistantEntry p9)
    {
        switch (com.yunke.home.ui.main.live.MainLiveStreamingAssistantFragment$a.a[p9.ordinal()]) {
            case 1:
                kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.main.live.MainLiveStreamingAssistantFragment$onMaterialEntryClick$1(this, 0), 3, 0);
                return;
            case 2:
                this.startActivity(new android.content.Intent(this.getContext(), com.yunke.home.ui.remotescript.cloud.CloudScriptListActivity));
                return;
            case 3:
                android.content.Context v8_6 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "requireContext(...)");
                com.yunke.home.ui.goods.GoodsListActivity.Companion.to(v8_6);
                return;
            case 4:
                android.content.Context v8_5 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_5, "requireContext(...)");
                com.yunke.home.ui.videobank.add.ShowVideoBankActivity.Companion.to(v8_5);
                return;
            case 5:
                android.content.Context v8_4 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "requireContext(...)");
                com.yunke.home.ui.voicebank.add.ShowVoiceBankActivity.Companion.to(v8_4);
                return;
            case 6:
                android.content.Context v8_3 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "requireContext(...)");
                com.yunke.home.ui.interactionbank.InteractionActivity$Companion.to$default(com.yunke.home.ui.interactionbank.InteractionActivity.Companion, v8_3, 0, 2, 0);
                return;
            case 7:
                android.content.Context v8_2 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "requireContext(...)");
                com.yunke.home.ui.timbre.ShowTimbreListActivity.Companion.to(v8_2);
                return;
            case 8:
                android.content.Context v8_1 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "requireContext(...)");
                com.yunke.home.ui.bgmusic.ShowBGMusicBankActivity.Companion.to(v8_1, 0);
                return;
            case 9:
                this.startActivity(new android.content.Intent(this.requireContext(), com.yunke.home.ui.keyword.KeywordActivity));
                return;
            default:
                return;
        }
    }

    public final void B()
    {
        boolean v0_1 = com.yunke.api.home.e.a.n();
        java.util.Iterator v1_0 = com.yunke.home.ui.main.live.LiveAssistantEntry.getEntries();
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        java.util.Iterator v1_1 = v1_0.iterator();
        while (v1_1.hasNext()) {
            Object v3_1 = v1_1.next();
            if ((!((com.yunke.home.ui.main.live.LiveAssistantEntry) v3_1).getRequiresScriptLive()) || (v0_1)) {
                v2_1.add(v3_1);
            }
        }
        this.a.h(v2_1);
        return;
    }

    public void onClick(android.view.View p3)
    {
        com.yunke.home.ui.digitalperson.ShowDigitalPersonActivity$Companion v3_4;
        if (p3 == null) {
            v3_4 = 0;
        } else {
            v3_4 = Integer.valueOf(p3.getId());
        }
        int v1_1 = ((com.yunke.home.databinding.FragmentLiveStreamingAssistantBinding) this.getVb()).slDigitalVideo.getId();
        if ((v3_4 != null) && (v3_4.intValue() == v1_1)) {
            if (com.yunke.api.home.DigitalPersonConfigManager.a.h()) {
                android.content.Context v2_1 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
                com.yunke.home.ui.digitalperson.ShowDigitalPersonActivity$Companion.to$default(com.yunke.home.ui.digitalperson.ShowDigitalPersonActivity.Companion, v2_1, 0, 2, 0);
            } else {
                android.content.Context v2_2 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v2_2, "您暂未开启数字人，请联系管理员");
                return;
            }
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.B();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.initView();
        this.B();
        return;
    }
}
