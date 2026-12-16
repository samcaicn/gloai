package com.bytedance.android.livehostapi.business;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.e;
import com.bytedance.android.livehostapi.business.base.IBaseHostShare;
import com.bytedance.android.livehostapi.business.depend.share.IShareCallback;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostShare extends IService, IBaseHostShare {
    public static final String FACEBOOK = "facebook";
    public static final String FB_LITE = "facebook_lite";
    public static final String INSTAGRAM = "instagram";
    public static final String KAKAO_TALK = "kakao_talk";
    public static final String LINE = "line";
    public static final String MESSENGER = "messenger";
    public static final String QQ = "qq";
    public static final String QZONE = "qzone";
    public static final String ROCKET = "rocket";
    public static final String ROCKET_TIMELINE = "rocket_timeline";
    public static final String TWITTER = "twitter";
    public static final String VK = "vk";
    public static final String WEIBO = "weibo";
    public static final String WEIXIN = "weixin";
    public static final String WEIXIN_MOMENT = "weixin_moment";
    public static final String WHATS_APP = "whatsapp";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface ShareType {
        public static final String COMMAND = "command";
        public static final String LAUNCH_ONLY = "launch_only";
        public static final String LINK = "link";
        public static final String QR_CODE = "qr_code";
        public static final String SCREENSHOT = "screenshot";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface ValueCallback {
        void onFailed(Throwable th);

        void onSucceed(String str);
    }

    String getIMContactConversationId(e eVar);

    void getShortUrl(String str, ValueCallback valueCallback);

    boolean isShareAvailable(String str, Activity activity);

    boolean isSupportLiveShare();

    void promotion(Activity activity, ShareParams shareParams);

    void share(Activity activity, ShareParams shareParams, IShareCallback iShareCallback);

    void shareLive(Context context, e eVar, ShareParams shareParams, IShareCallback iShareCallback);

    void showNativeShareDialog(Activity activity, ShareParams shareParams, IShareCallback iShareCallback);

    void showReportDialog(Activity activity, ShareParams shareParams, String str);

    void showShareDialog(Activity activity, ShareParams shareParams, IShareCallback iShareCallback);
}
