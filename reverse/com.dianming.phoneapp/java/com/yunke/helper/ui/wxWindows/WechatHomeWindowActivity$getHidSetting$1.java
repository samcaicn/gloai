package com.yunke.helper.ui.wxWindows;
public final class WechatHomeWindowActivity$getHidSetting$1 extends com.yunke.net.a {

    WechatHomeWindowActivity$getHidSetting$1()
    {
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p9)
    {
        if ((p9) && (p9.getData() != null)) {
            if ((!((com.yunke.common.net.entity.SensitiveSettingModel) p9.getData()).isAppwxzservice()) || (((com.yunke.common.net.entity.SensitiveSettingModel) p9.getData()).getIsEnableSensitive() != 1)) {
                com.yunke.common.utils.b0.q("key_service_wxid_setting", 0);
                com.yunke.common.utils.b0.q("key_service_phone_setting", 0);
            } else {
                if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.SensitiveSettingModel) p9.getData()).getSensitiveAction())) {
                    String v0_10 = ((com.yunke.common.net.entity.SensitiveSettingModel) p9.getData()).getSensitiveAction();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "body.data.sensitiveAction");
                    com.yunke.common.utils.b0.q("key_service_wxid_setting", kotlin.text.StringsKt.contains$default(v0_10, "12", 0, 2, 0));
                    boolean v9_3 = ((com.yunke.common.net.entity.SensitiveSettingModel) p9.getData()).getSensitiveAction();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "body.data.sensitiveAction");
                    com.yunke.common.utils.b0.q("key_service_phone_setting", kotlin.text.StringsKt.contains$default(v9_3, "14", 0, 2, 0));
                    return;
                }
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
