package com.bytedance.android.live.core.setting;

import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.LoginGuideConfig;
import com.bytedance.android.live.core.utils.an;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CoreSettingUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c {
    public static String a() {
        LoginGuideConfig loginGuideConfig = (LoginGuideConfig) ZeusTransformUtils.preCheckCast(CoreSettingKeys.LOGIN_GUIDE.getValue(), LoginGuideConfig.class, "com.byted.broadcast.lite");
        if (loginGuideConfig != null && !TextUtils.isEmpty(loginGuideConfig.getFromFollow())) {
            return loginGuideConfig.getFromFollow();
        }
        return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_login_prompt_default_follow, "string", "ttlive_core_login_prompt_default_follow"));
    }

    public static String b() {
        LoginGuideConfig loginGuideConfig = (LoginGuideConfig) ZeusTransformUtils.preCheckCast(CoreSettingKeys.LOGIN_GUIDE.getValue(), LoginGuideConfig.class, "com.byted.broadcast.lite");
        if (loginGuideConfig == null) {
            return null;
        }
        return loginGuideConfig.getImageUrlFromFollow();
    }
}
