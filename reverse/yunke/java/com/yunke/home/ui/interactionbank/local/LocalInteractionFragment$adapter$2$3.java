package com.yunke.home.ui.interactionbank.local;
final class LocalInteractionFragment$adapter$2$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.interactionbank.local.LocalInteractionFragment this$0;

    public LocalInteractionFragment$adapter$2$3(com.yunke.home.ui.interactionbank.local.LocalInteractionFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p4)
    {
        String v4_6 = ((com.yunke.home.model.vo.InteractionDetailVO) com.yunke.home.ui.interactionbank.local.LocalInteractionFragment.M(this.this$0).getItem(p4));
        if (v4_6 != null) {
            String v4_2 = ((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) kotlin.collections.CollectionsKt___CollectionsKt.d0(v4_6.getVoiceEntities()));
            if (v4_2 != null) {
                com.yunke.home.ui.videobank.play.VideoPlayFragment v0_2 = new com.yunke.home.ui.videobank.play.VideoPlayFragment();
                android.os.Bundle v1_1 = new android.os.Bundle();
                v1_1.putString("uri", v4_2.getUrl());
                v0_2.setArguments(v1_1);
                v0_2.show(this.this$0.getChildFragmentManager(), "VideoPlayFragment");
                return;
            }
        }
        return;
    }
}
