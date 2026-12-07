package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeWorkBenchesViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int c = 8;
    private final kotlin.Lazy a;
    private final androidx.lifecycle.MutableLiveData b;

    static HomeWorkBenchesViewModel()
    {
        return;
    }

    public HomeWorkBenchesViewModel()
    {
        this.a = kotlin.LazyKt.lazy(com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel$mFunction$2.a);
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void a(java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel$getCount$1 v0_4 = new com.yunke.common.net.request.StatusTypeBody();
        v0_4.setTypes(p3);
        v0_4.setDate(com.blankj.utilcode.util.p1.c(com.blankj.utilcode.util.p1.K(), "yyyy-MM-dd"));
        com.yunke.common.net.d.witchNewWxz().L1(v0_4).enqueue(new com.yunke.helper.ui.materialHome.viewModel.HomeWorkBenchesViewModel$getCount$1(this));
        return;
    }

    public final void b(java.util.List p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "rpaModel");
        java.util.ArrayList v1_2 = new java.util.ArrayList();
        com.yunke.helper.ui.ActivityIntentEntity v4_0 = new com.yunke.helper.ui.ActivityIntentEntity().m("发图文到好友").z(6).h(2131232215).a(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("发图文到群").z(5).h(2131232412).a(com.yunke.helper.ui.MassSendGroupSettingActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("群发助手").z(4).h(2131232418).a(com.yunke.helper.ui.MassSendFriendSettingActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("转发9个好友").z(136).h(2131232404).k(2131232374).a(com.yunke.helper.ui.ChattingGroupSendFriendActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("转发9个群组").z(138).h(2131232405).k(2131232374).a(com.yunke.helper.ui.ChattingGroupSendGroupActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("转发视频号").z(148).h(2131232612).k(2131232374).a(com.yunke.helper.ui.ChattingCardSendFriendActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("文件分享").z(10).h(2131232411).a(com.yunke.helper.ui.FileMassSendFriendSettingActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("小程序到好友").z(53).h(2131232413).a(com.yunke.helper.ui.GroupMiniProgramActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("小程序到群组").z(61).h(2131232414).a(com.yunke.helper.ui.GroupMiniProgramSendGroupActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("发收藏到好友").z(8).h(2131232450).a(com.yunke.helper.ui.CollectionMassSendFriendSettingActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("发收藏到群组").z(63).h(2131232403).a(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("发名片到好友").z(9).h(2131232363).a(com.yunke.helper.ui.CardMassSendFriendSettingActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("发名片到群组").z(62).h(2131232410).a(com.yunke.helper.ui.CardMassSendGroupSettingActivity);
        new com.yunke.helper.ui.ActivityIntentEntity().m("公众号到好友").z(55).h(2131232409).a(com.yunke.helper.ui.GroupPublicSendFriendActivity);
        Class v2_48 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.ActivityIntentEntity[] {v4_0, new com.yunke.helper.ui.ActivityIntentEntity().m("公众号到群组").z(60).h(2131232408).a(com.yunke.helper.ui.GroupPublicSendGroupActivity)}));
        com.yunke.helper.ui.ActivityIntentEntity v3_40 = new java.util.ArrayList();
        Class v2_49 = v2_48.iterator();
        while (v2_49.hasNext()) {
            com.yunke.helper.ui.ActivityIntentEntity v4_11 = v2_49.next();
            if (com.yunke.helper.utils.j.b(((com.yunke.helper.ui.ActivityIntentEntity) v4_11).e())) {
                v3_40.add(v4_11);
            }
        }
        Class v2_51 = v3_40.iterator();
        while (v2_51.hasNext()) {
            com.yunke.helper.ui.ActivityIntentEntity v3_44 = ((com.yunke.helper.ui.ActivityIntentEntity) v2_51.next());
            if ((v1_2.size() < 7) && (p20.contains(Integer.valueOf(v3_44.e())))) {
                v1_2.add(new com.yunke.helper.ui.ActivityIntentEntity().m(v3_44.c()).z(v3_44.e()).h(v3_44.b()).a(v3_44.g()));
            }
        }
        v1_2.add(new com.yunke.helper.ui.ActivityIntentEntity().m("全部工具").h(2131232409).a(com.yunke.helper.ui.home.HomeFunctionActivity));
        this.c().setValue(v1_2);
        return;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return ((androidx.lifecycle.MutableLiveData) this.a.getValue());
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return this.b;
    }
}
