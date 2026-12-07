package com.yunke.home.ui.liveStream.interaction.local;
public final class ChooseCommentLocalViewModel extends androidx.lifecycle.ViewModel {
    public final int a;
    public final com.yunke.home.data.InteractionMaterialRepository b;
    public final androidx.lifecycle.MutableLiveData c;

    public ChooseCommentLocalViewModel()
    {
        this.a = 20;
        this.b = new com.yunke.home.data.InteractionMaterialRepository();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.InteractionMaterialRepository a(com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic int b(com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.api.live.model.InteractionAction d(com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel p0, com.yunke.home.model.db.table.InteractionMaterialEntity p1, java.util.List p2)
    {
        return p0.g(p1, p2);
    }

    public final androidx.lifecycle.LiveData e()
    {
        return this.c;
    }

    public final void f(java.util.List p10, com.yunke.api.live.model.LivePlatform p11, int p12, int p13, int p14, com.yunke.api.live.model.RoomType p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "selectedList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "roomType");
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel$getInteractionDetailList$1(this, p11, p12, p13, p14, p15, p10, 0), 3, 0);
        return;
    }

    public final com.yunke.api.live.model.InteractionAction g(com.yunke.home.model.db.table.InteractionMaterialEntity p18, java.util.List p19)
    {
        String v0_0 = p18.getType();
        boolean v1_0 = "incre_user";
        String v2_2 = "";
        if (v0_0 != null) {
            if (v0_0 == 1) {
                v1_0 = "incre_like";
            } else {
                if (v0_0 == 2) {
                    v1_0 = "incre_follow";
                } else {
                    if (v0_0 == 3) {
                        String v0_1 = p18.getKeyword();
                        if (v0_1 != null) {
                            v2_2 = v0_1;
                        }
                        v1_0 = "danmu";
                    } else {
                        if (v0_0 == 4) {
                            v1_0 = "incre_duration";
                        } else {
                            if (v0_0 == 5) {
                                v1_0 = "incre_before_close";
                            }
                        }
                    }
                }
            }
        }
        String v6 = v1_0;
        String v7 = v2_2;
        String v0_3 = new java.util.ArrayList();
        boolean v1_1 = p19.iterator();
        while (v1_1.hasNext()) {
            String v2_1 = ((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) v1_1.next());
            v0_3.add(new com.yunke.api.live.model.InteractionReplyDetail(v2_1.getUrl(), 0, Integer.valueOf(((int) (v2_1.getDuration() / ((long) 1000)))), v2_1.getFileName(), 2, 0));
        }
        java.util.ArrayList v9_5;
        String v4 = String.valueOf(p18.getId());
        String v5_1 = p18.getName();
        String v8_2 = com.yunke.api.live.model.LivePlatformKt.intToLivePlatform(p18.getLivePlatform()).getNameStr();
        boolean v1_5 = p18.getReply();
        if ((v1_5) && (v1_5.length() != 0)) {
            java.util.ArrayList v9_1 = p18.getReply();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v9_1);
            boolean v1_8 = kotlin.text.StringsKt__StringsKt.z0(v9_1, new String[] {"###"}), 0, 0, 6, 0);
            com.yunke.api.live.model.InteractionAction v3_8 = new java.util.ArrayList(kotlin.collections.p.t(v1_8, 10));
            boolean v1_9 = v1_8.iterator();
            while (v1_9.hasNext()) {
                v3_8.add(new com.yunke.api.live.model.InteractionReplyDetail(((String) v1_9.next()), 0, 0, 0, 14, 0));
            }
            v9_5 = v3_8;
        } else {
            v9_5 = 0;
        }
        com.yunke.api.live.model.InteractionReplyDetail v10_5;
        if (!v0_3.isEmpty()) {
            v10_5 = v0_3;
        } else {
            v10_5 = 0;
        }
        return new com.yunke.api.live.model.InteractionAction(v4, v5_1, v6, v7, v8_2, v9_5, v10_5, 0, 128, 0);
    }
}
