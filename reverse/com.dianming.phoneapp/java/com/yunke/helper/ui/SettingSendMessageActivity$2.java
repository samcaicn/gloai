package com.yunke.helper.ui;
 class SettingSendMessageActivity$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.SettingSendMessageActivity a;

    SettingSendMessageActivity$2(com.yunke.helper.ui.SettingSendMessageActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p5)
    {
        java.util.Iterator v5_2 = p5.getData().iterator();
        while (v5_2.hasNext()) {
            String v0_0 = ((com.yunke.common.net.entity.FriendSetMessageEntity) v5_2.next());
            if (("1".equals(v0_0.getType())) && (!android.text.TextUtils.isEmpty(v0_0.getId()))) {
                com.yunke.helper.ui.SettingSendMessageActivity.P(this.a, v0_0.getId());
                if (v0_0.getSelected().equals("2")) {
                    com.yunke.helper.ui.SettingSendMessageActivity.J(this.a).setText(v0_0.getContent());
                }
            }
            if (("2".equals(v0_0.getType())) && (!com.yunke.helper.ui.SettingSendMessageActivity.K(this.a).contains(v0_0.getId()))) {
                com.yunke.helper.ui.SettingSendMessageActivity.K(this.a).add(v0_0.getId());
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
