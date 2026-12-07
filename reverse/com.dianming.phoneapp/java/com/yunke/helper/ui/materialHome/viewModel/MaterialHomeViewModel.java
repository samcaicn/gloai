package com.yunke.helper.ui.materialHome.viewModel;
public final class MaterialHomeViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int e = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private final kotlin.Lazy c;
    private final kotlin.Lazy d;

    static MaterialHomeViewModel()
    {
        return;
    }

    public MaterialHomeViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = kotlin.LazyKt.lazy(com.yunke.helper.ui.materialHome.viewModel.MaterialHomeViewModel$mFunction$2.a);
        this.d = kotlin.LazyKt.lazy(com.yunke.helper.ui.materialHome.viewModel.MaterialHomeViewModel$mYxzToolData$2.a);
        return;
    }

    public final void a(java.util.List p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "rpaModel");
        java.util.ArrayList v1_2 = new java.util.ArrayList();
        com.yunke.helper.ui.ActivityIntentEntity v4_0 = new com.yunke.helper.ui.ActivityIntentEntity().m("发送图文").z(6).h(2131231471).a(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("转发视频号").z(148).h(2131231476).a(com.yunke.helper.ui.ChattingCardSendFriendActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("转发图片").z(42).h(2131231477).a(com.yunke.helper.ui.PhotoSendFriendActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("清理未读").z(21).h(2131231474).a(com.yunke.helper.ui.CleanUnreadMessageActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("小程序到好友").z(53).h(2131231472).a(com.yunke.helper.ui.GroupMiniProgramActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("点赞评论").z(142).h(2131231470).a(com.yunke.helper.ui.LikeCommentsActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("语音转发").z(56).h(2131231475).a(com.yunke.helper.ui.VoiceGroupActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("群发助手").z(4).h(2131231473).a(com.yunke.helper.ui.MassSendFriendSettingActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("发图文到群").z(5).h(2131232412).a(com.yunke.helper.ui.MassSendGroupSettingActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("转发9个好友").z(136).h(2131232404).k(2131232374).a(com.yunke.helper.ui.ChattingGroupSendFriendActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("转发9个群组").z(138).h(2131232405).k(2131232374).a(com.yunke.helper.ui.ChattingGroupSendGroupActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("文件分享").z(10).h(2131232411).a(com.yunke.helper.ui.FileMassSendFriendSettingActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("小程序到群组").z(61).h(2131232414).a(com.yunke.helper.ui.GroupMiniProgramSendGroupActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("发收藏到好友").z(8).h(2131232450).a(com.yunke.helper.ui.CollectionMassSendFriendSettingActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("发收藏到群组").z(63).h(2131232403).a(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("发名片到好友").z(9).h(2131232363).a(com.yunke.helper.ui.CardMassSendFriendSettingActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("发名片到群组").z(62).h(2131232410).a(com.yunke.helper.ui.CardMassSendGroupSettingActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("公众号到好友").z(55).h(2131232409).a(com.yunke.helper.ui.GroupPublicSendFriendActivity);
        java.util.Iterator v2_69 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.ActivityIntentEntity[] {v4_0, new com.yunke.helper.ui.ActivityIntentEntity().m("公众号到群组").z(60).h(2131232408).a(com.yunke.helper.ui.GroupPublicSendGroupActivity)}));
        com.yunke.helper.ui.ActivityIntentEntity v3_53 = new java.util.ArrayList();
        java.util.Iterator v2_70 = v2_69.iterator();
        while (v2_70.hasNext()) {
            com.yunke.helper.ui.ActivityIntentEntity v4_13 = v2_70.next();
            if (com.yunke.helper.utils.j.b(((com.yunke.helper.ui.ActivityIntentEntity) v4_13).e())) {
                v3_53.add(v4_13);
            }
        }
        java.util.Iterator v2_71 = v3_53.iterator();
        while (v2_71.hasNext()) {
            com.yunke.helper.ui.ActivityIntentEntity v3_56 = ((com.yunke.helper.ui.ActivityIntentEntity) v2_71.next());
            if (v1_2.size() < 8) {
                int v6_0 = p24.isEmpty();
                StringBuilder v7_1 = new StringBuilder();
                v7_1.append("---list.isEmpty()----");
                v7_1.append(v6_0);
                com.yunke.util.LogUtils.a.c(v7_1.toString());
                if ((p24.isEmpty()) || (p24.contains(Integer.valueOf(v3_56.e())))) {
                    v1_2.add(new com.yunke.helper.ui.ActivityIntentEntity().m(v3_56.c()).z(v3_56.e()).h(v3_56.b()).a(v3_56.g()));
                }
            }
        }
        this.c().setValue(v1_2);
        return;
    }

    public final void b(int p3)
    {
        com.yunke.common.net.d.witchNewWxz().a(new com.yunke.common.net.request.material.NameBody().setName("")).enqueue(new com.yunke.helper.ui.materialHome.viewModel.MaterialHomeViewModel$getGroupName$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return ((androidx.lifecycle.MutableLiveData) this.c.getValue());
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return ((androidx.lifecycle.MutableLiveData) this.d.getValue());
    }

    public final androidx.lifecycle.MutableLiveData e()
    {
        return this.a;
    }

    public final androidx.lifecycle.MutableLiveData f()
    {
        return this.b;
    }

    public final void g()
    {
        if (com.yunke.common.net.PrivateDomainAddress.a.a()) {
            com.yunke.common.net.d.F().p().enqueue(new com.yunke.helper.ui.materialHome.viewModel.MaterialHomeViewModel$getYxzTool$1(this));
            return;
        } else {
            com.yunke.util.j.d("--私有部署不获取云小智列表");
            return;
        }
    }

    public final void h(com.yunke.common.net.request.MaterialLabelSettingBody p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        com.yunke.common.net.d.witchNewWxz().h0(p2).enqueue(new com.yunke.helper.ui.materialHome.viewModel.MaterialHomeViewModel$updateMaterialLabel$1(this, p3));
        return;
    }
}
