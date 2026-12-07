package com.yunke.helper.ui;
 class RestoreFriendsActivity$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.RestoreFriendsActivity a;

    RestoreFriendsActivity$1(com.yunke.helper.ui.RestoreFriendsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p5)
    {
        String v1 = "";
        if (p5.getData() != null) {
            int v5_12 = p5.getData().iterator();
            while (v5_12.hasNext()) {
                int v0_10 = ((com.yunke.common.net.entity.FriendSetMessageEntity) v5_12.next());
                if (v0_10.getType().equals("3")) {
                    v1 = v0_10.getContent();
                }
            }
        }
        int v5_2 = new java.util.ArrayList();
        int v0_4 = com.yunke.helper.ui.RestoreFriendsActivity.M(this.a).a().iterator();
        while (v0_4.hasNext()) {
            String v2_2 = ((com.yunke.common.net.entity.RecoverFriendListEntity) v0_4.next());
            if (v2_2.isSelect()) {
                v5_2.add(v2_2.getCustomerWechatAlias());
            }
        }
        com.yunke.common.utils.f.a();
        if (v5_2.size() <= 0) {
            com.yunke.helper.util.f.a("请选择需要恢复的好友");
            return;
        } else {
            if (com.yunke.helper.task.m4.k4(this.a, v5_2, v1)) {
                if ((!com.yunke.common.utils.b0.n()) && (com.yunke.helper.ui.RestoreFriendsActivity.O(this.a) == 1)) {
                    com.yunke.helper.task.data.b0.b(79, com.yunke.helper.ui.RestoreFriendsActivity.N(this.a));
                }
                this.a.finish();
            }
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
