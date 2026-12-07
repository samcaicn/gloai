package com.yunke.helper.ui.wxcontacts.viewmodel;
public final class AddressSyncViewModel$getWeChatFriends$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxcontacts.viewmodel.AddressSyncViewModel a;

    AddressSyncViewModel$getWeChatFriends$2(com.yunke.helper.ui.wxcontacts.viewmodel.AddressSyncViewModel p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void a(com.yunke.entity.DataEntity p0, com.yunke.helper.ui.wxcontacts.viewmodel.AddressSyncViewModel p1)
    {
        com.yunke.helper.ui.wxcontacts.viewmodel.AddressSyncViewModel$getWeChatFriends$2.b(p0, p1);
        return;
    }

    private static final void b(com.yunke.entity.DataEntity p5, com.yunke.helper.ui.wxcontacts.viewmodel.AddressSyncViewModel p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$body");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        java.util.Iterator v5_1 = ((com.yunke.entity.YunkePageListCountEntity) p5.getData()).getPageList().iterator();
        while (v5_1.hasNext()) {
            com.yunke.repository.db.table.WechatFriendInformationModel v0_3 = ((com.yunke.repository.db.table.WechatFriendInformationModel) v5_1.next());
            v0_3.setSyncTime(new java.util.Date());
            if ((v0_3.getCommunicationTime() != null) && (!android.text.TextUtils.isEmpty(v0_3.getCommunicationTime()))) {
                v0_3.setLocalCommunicationTime(com.yunke.common.utils.e.D(v0_3.getCommunicationTime()));
            }
            String v2_1 = com.yunke.util.GsonUtils.a.d(v0_3);
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("----- xxxxx onSuccess  ");
            v3_1.append(v2_1);
            com.yunke.util.LogUtils.a.c(v3_1.toString());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "item");
            com.yunke.helper.ui.wxcontacts.viewmodel.AddressSyncViewModel.b(p6, v0_3);
        }
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.util.j.c("wxz", "---AddressSyncViewModel---网络错误，请确定网络并重试:");
        com.yunke.helper.util.f.a("网络错误，请确定网络并重试");
        return;
    }

    public void onError(com.yunke.entity.DataEntity p2)
    {
        super.onError(p2);
        com.yunke.util.j.c("wxz", "---AddressSyncViewModel---获取失败请重新获取ERROR:");
        com.yunke.helper.util.f.a("获取失败请重新获取！");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "body");
        if (p5.getData() != null) {
            Integer v0_20 = com.yunke.util.GsonUtils.a.d(p5.getData());
            String v1_1 = new StringBuilder();
            v1_1.append("---AddressSyncViewModel---getWeChatFriends:");
            v1_1.append(v0_20);
            com.yunke.util.j.c("wxz", v1_1.toString());
            this.a.i(((com.yunke.entity.YunkePageListCountEntity) p5.getData()).getCount());
            if ((((com.yunke.entity.YunkePageListCountEntity) p5.getData()).getPageList() != null) && (((com.yunke.entity.YunkePageListCountEntity) p5.getData()).getPageList().size() > 0)) {
                com.yunke.repository.db.AppDB.Companion.get(this.a.getApplication()).runInTransaction(new com.yunke.helper.ui.wxcontacts.viewmodel.b(p5, this.a));
                Integer v0_14 = this.a;
                v0_14.j((v0_14.e() + ((com.yunke.entity.YunkePageListCountEntity) p5.getData()).getPageList().size()));
                this.a.f().setValue(Integer.valueOf(this.a.e()));
                Integer v0_18 = this.a.e();
                StringBuilder v2_13 = new StringBuilder();
                v2_13.append("---AddressSyncViewModel---progress:");
                v2_13.append(v0_18);
                com.yunke.util.j.c("wxz", v2_13.toString());
            }
            if (((com.yunke.entity.YunkePageListCountEntity) p5.getData()).getPageList().size() == 0) {
                com.yunke.util.j.c("wxz", "---AddressSyncViewModel---body.data.pageList.size == 0");
                this.a.f().setValue(Integer.valueOf(0));
            }
            com.yunke.helper.ui.wxcontacts.viewmodel.AddressSyncViewModel.a(this.a);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
