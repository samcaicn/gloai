package com.bytedance.android.livehostapi.platform;

import android.app.Activity;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.business.depend.notification.NotificationData;
import com.bytedance.android.livehostapi.platform.base.IBaseHostAction;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostAction extends IService, IBaseHostAction {
    public static final String BUNDLE_HIDE_MORE = "hide_more";
    public static final String BUNDLE_HIDE_NAV_BAR = "hide_nav_bar";
    public static final String BUNDLE_HIDE_STATUS_BAR = "hide_status_bar";
    public static final String BUNDLE_IS_OUT_SCENE = "is_out_scene";
    public static final String BUNDLE_IS_OUT_URL = "is_out_url";
    public static final String BUNDLE_IS_OUT_URL_TRUE = "is_from_out_scene";
    public static final String BUNDLE_ROTATE = "bundle_rotate";
    public static final String BUNDLE_SHOW_PROGRESS = "show_progress";
    public static final String BUNDLE_TITLE = "title";
    public static final String BUNDLE_URL = "url";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface IBeautyValueChangeService {
        public static final String GENDER_ALL = "2";
        public static final String GENDER_FEMALE = "1";
        public static final String GENDER_MALE = "0";
        public static final int RESCODE_PARAMS_INVALID = 1;
        public static final int RESCODE_SUC = 0;

        boolean couldOpenDataSync();

        Integer getAdSettingGroup();

        float getComposerValue(String str, String str2, String str3, float f);

        String getSelectedChildResId(String str, String str2, String str3);

        int saveComposerValue(String str, String str2, String str3, float f);

        int saveSelectedChildResId(String str, String str2, String str3);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface IMConversationCallback {
        void onFailure(JSONObject jSONObject);

        void onSuccess(JSONObject jSONObject);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface SchemeCallback {
        void onCallBack(int i, JSONObject jSONObject);
    }

    void addGroupMemberListForFans(String str, String str2, Long l, Long l2, int i, IMConversationCallback iMConversationCallback);

    void clearGeckoFiles();

    int concatVideo(String[] strArr, String str);

    void configForeNoticeResult(boolean z);

    void createGroupConversationForFans(List<Long> list, IMConversationCallback iMConversationCallback);

    void finishLivePlayActivity();

    IBeautyValueChangeService getBeautyValueChangeService();

    String getGeckoVersionsString();

    Notification getLivePlayNotification(NotificationData notificationData, Context context);

    @Deprecated
    Intent getScanQRIntent(Context context);

    boolean handleSchema(Context context, String str, Bundle bundle);

    boolean handleSchemaWithCallback(Context context, String str, JSONObject jSONObject, SchemeCallback schemeCallback);

    void initLynxEnv();

    void initLynxHelium();

    void installHook();

    boolean isCanOpenHostProfilePage();

    void openFeedBack(String str, Context context);

    void openLiveBrowser(Context context, String str);

    void openLiveBrowser(String str, Bundle bundle, Context context);

    void openLiveLynx(String str, Bundle bundle, Context context);

    void openSignActivity(Context context, Intent intent);

    void openUserProfilePage(String str, Map<String, String> map);

    void reportTask(int i, int i2, String str, int i3);

    void requestBlockGc(Context context, int i);

    void startBroadcast(Context context, Bundle bundle);

    void startChat(Context context, String str, IMConversationCallback iMConversationCallback);

    void startFeed(Context context, String str);

    void startLive(Context context, long j, Bundle bundle);

    void startVBoost(int i, int i2);

    void switchToLiveTab(int i, String str);

    void updateGeckoForAll();

    void webViewDownload(Activity activity, WebView webView, String str, String str2, String str3, String str4, long j, boolean z);

    /* renamed from: com.bytedance.android.livehostapi.platform.IHostAction$-CC, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final /* synthetic */ class CC {
        public static boolean $default$isCanOpenHostProfilePage(IHostAction iHostAction) {
            return false;
        }
    }
}
