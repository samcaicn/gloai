package com.yunke.helper.card;
 class TimeLineCard$b implements android.view.View$OnClickListener {
    final synthetic com.yunke.common.net.entity.TimeLineEntity a;
    final synthetic com.yunke.helper.card.TimeLineCard b;

    TimeLineCard$b(com.yunke.helper.card.TimeLineCard p1, com.yunke.common.net.entity.TimeLineEntity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p4)
    {
        if ((android.text.TextUtils.isEmpty(this.a.getShowRecord())) || (!"1".equals(this.a.getShowRecord()))) {
            String v4_3 = com.yunke.login.l0.C().getToken();
            com.yunke.helper.ui.WindowWebview v0_1 = com.yunke.login.l0.C().getUserId();
            String v1_1 = new StringBuilder();
            v1_1.append(((com.yunke.common.net.entity.TimeLineEntity) this.b.a).getTalkerDetailUrl());
            v1_1.append("?wechatId=");
            v1_1.append(this.a.getWechatId());
            v1_1.append("&friendId=");
            v1_1.append(this.a.getTalker());
            v1_1.append("&start=");
            v1_1.append(this.a.getStartTime());
            v1_1.append("&end=");
            v1_1.append(this.a.getEndTime());
            v1_1.append("&sensitiveWords=");
            v1_1.append(this.a.getSensitiveWord());
            v1_1.append("&token=");
            v1_1.append(v4_3);
            v1_1.append("&userId=");
            v1_1.append(v0_1);
            String v4_8 = v1_1.toString();
            com.yunke.helper.ui.FloatWindowUtil.Q().B0("window_web_view");
            com.yunke.helper.ui.WindowWebview v0_3 = com.yhao.floatwindow.d.g("window_web_view");
            if (v0_3 != null) {
                ((com.yunke.helper.ui.WindowWebview) v0_3.c()).f(v4_8);
            }
        }
        return;
    }
}
