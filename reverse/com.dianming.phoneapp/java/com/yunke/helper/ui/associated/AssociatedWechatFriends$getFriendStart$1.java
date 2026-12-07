package com.yunke.helper.ui.associated;
public final class AssociatedWechatFriends$getFriendStart$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.associated.AssociatedWechatFriends a;

    AssociatedWechatFriends$getFriendStart$1(com.yunke.helper.ui.associated.AssociatedWechatFriends p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        com.yunke.helper.util.f.a("onError！");
        com.yunke.common.utils.f.a();
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.helper.util.f.a("网络错误！");
        com.yunke.common.utils.f.a();
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        if ((p5 == null) || ((p5.getData() == null) || ((((com.yunke.entity.YunkePageListEntity) p5.getData()).getPage() == null) || ((((com.yunke.entity.YunkePageListEntity) p5.getData()).getPage().size() <= 0) || (((com.yunke.entity.YunkePageListEntity) p5.getData()).getTotalCount() <= 0))))) {
            com.yunke.helper.util.f.a("暂无数据！");
        } else {
            java.util.ArrayList v1_10 = ((com.yunke.entity.YunkePageListEntity) p5.getData()).getPage();
            int v2_0 = v1_10.iterator();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "mEntityList.iterator()");
            while (v2_0.hasNext()) {
                if (((com.yunke.common.net.entity.AssociatedEntity) v2_0.next()).getPhone() == null) {
                    v2_0.remove();
                }
            }
            if (v1_10.size() <= 0) {
                com.yunke.helper.util.f.a("暂无数据！");
            } else {
                int v2_5;
                if (((com.yunke.entity.YunkePageListEntity) p5.getData()).getTotalCount() >= com.yunke.helper.ui.associated.AssociatedWechatFriends.O(this.a)) {
                    v2_5 = 0;
                } else {
                    v2_5 = 1;
                }
                if (com.yunke.helper.task.m4.a5(this.a, v1_10, v2_5, ((com.yunke.entity.YunkePageListEntity) p5.getData()).isHidePhone())) {
                    this.a.finish();
                }
            }
        }
        com.yunke.common.utils.f.a();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
