package com.yunke.helper.ui.home.viewmodel;
public final class MainViewModel$getWxOpenId$1 extends com.yunke.net.a {

    MainViewModel$getWxOpenId$1()
    {
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        if ((p5 != null) && (p5.getData() != null)) {
            if (((com.yunke.common.net.entity.WechatInfoEntity) p5.getData()).getOpenId() != null) {
                String v0_2 = ((com.yunke.common.net.entity.WechatInfoEntity) p5.getData()).getOpenId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "body.data.openId");
                if (v0_2.length() > 0) {
                    com.yunke.common.utils.b0.s("key_wx_open_id", ((com.yunke.common.net.entity.WechatInfoEntity) p5.getData()).getOpenId());
                }
            }
            if ((((com.yunke.common.net.entity.WechatInfoEntity) p5.getData()).getHeadImg() != null) && (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.WechatInfoEntity) p5.getData()).getHeadImg()))) {
                String v1_4 = ((com.yunke.common.net.entity.WechatInfoEntity) p5.getData()).getHeadImg();
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("设置的url：");
                v2_1.append(v1_4);
                com.yunke.util.LogUtils.a.c(v2_1.toString());
                com.yunke.common.utils.b0.s("key_wechat_head_url", ((com.yunke.common.net.entity.WechatInfoEntity) p5.getData()).getHeadImg());
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
