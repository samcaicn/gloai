package com.bytedance.android.livehostapi.business.depend.share;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IShareAble extends Serializable {
    int getDefaultTumb();

    String getSSLocalUrl();

    String getShareDesc(SharePlatform sharePlatform);

    long getShareGroupId(SharePlatform sharePlatform);

    ShareScene getShareScene();

    String getShareTargetUrl();

    String getShareThumbUrl(SharePlatform sharePlatform);

    String getShareTitle(SharePlatform sharePlatform);

    boolean isWeiBoTopic();

    boolean needVideoPlayIcon();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum SharePlatform {
        QQ,
        QZONE,
        WEIBO,
        WEIXIN,
        WEIXIN_MOMENT,
        ROCKET,
        ROCKET_TIMELINE,
        I18N;

        public static SharePlatform valueOf(String str) {
            return (SharePlatform) ZeusTransformUtils.preCheckCast(Enum.valueOf(SharePlatform.class, str), SharePlatform.class, "com.byted.broadcast.lite");
        }
    }
}
