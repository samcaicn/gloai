package com.yunke.helper.ui;
 class RestoreSettingSendMessageActivity$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.RestoreSettingSendMessageActivity a;

    RestoreSettingSendMessageActivity$2(com.yunke.helper.ui.RestoreSettingSendMessageActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p4)
    {
        java.util.Iterator v4_2 = p4.getData().iterator();
        while (v4_2.hasNext()) {
            String v0_0 = ((com.yunke.common.net.entity.FriendSetMessageEntity) v4_2.next());
            if (v0_0.getType().equals("3")) {
                com.yunke.helper.ui.RestoreSettingSendMessageActivity.L(this.a, v0_0.getId());
                com.yunke.helper.ui.RestoreSettingSendMessageActivity.K(this.a);
                v0_0.getContent();
                if (!android.text.TextUtils.isEmpty(v0_0.getContent())) {
                    com.yunke.helper.ui.RestoreSettingSendMessageActivity.J(this.a).setText(v0_0.getContent());
                }
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
