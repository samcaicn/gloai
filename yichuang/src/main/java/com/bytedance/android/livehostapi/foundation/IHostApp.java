package com.bytedance.android.livehostapi.foundation;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.business.depend.feed.IHostAvatarBorderController;
import com.bytedance.android.livehostapi.business.depend.feed.IHostLiveCircleView;
import com.bytedance.android.livehostapi.business.depend.hashtag.ILiveHashTagCallback;
import com.bytedance.android.livehostapi.business.depend.hashtag.LiveHashTagParams;
import com.bytedance.android.livehostapi.foundation.base.IBaseHostApp;
import com.bytedance.android.livehostapi.foundation.depend.IHostAppMonitorListener;
import com.bytedance.android.livehostapi.foundation.depend.IWebViewContainer;
import com.bytedance.android.livehostapi.foundation.depend.OnBindPhoneListener;
import io.reactivex.Observable;
import java.io.File;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostApp extends IService, IBaseHostApp {
    public static final String HOST_EVENT_FLOW_FREE_CLICK = "host_event_flow_free_click";
    public static final String HOST_EVENT_FLOW_FREE_POPUPS = "host_event_flow_free_popups";

    IHostAvatarBorderController avatarBorderController();

    void centerIconToast(Context context, Map<String, Object> map);

    void centerToast(Context context, String str, int i);

    void centerToast(Context context, String str, int i, boolean z);

    void checkAndShowGuide(FragmentActivity fragmentActivity, String str, String str2);

    void checkBindHelpShow(FragmentActivity fragmentActivity, String str);

    IWebViewContainer createHostWebViewHolder(Activity activity);

    void enterRecorderActivity(Activity activity);

    List<Class> getAllLiveActivity();

    String getAudioAccessibilityServiceName();

    String getBgBroadcastServiceName();

    Activity getCurrentActivity();

    Class getHostActivity(int i);

    Typeface getHostTypeface(int i);

    Class getLiveActivityClass();

    Map<String, String> getNQEParams();

    Observable<String> getRecommendHashTag(LiveHashTagParams liveHashTagParams);

    String getSessionId();

    Activity getTopActivity();

    Uri getUriForFile(Context context, File file);

    Boolean isHostPlaying();

    IHostLiveCircleView liveCircleView(Context context);

    void openWallet(Activity activity);

    void registerLiveLifeCycleListener(IHostAppMonitorListener iHostAppMonitorListener);

    Dialog selectHashTag(Context context, LiveHashTagParams liveHashTagParams, ILiveHashTagCallback iLiveHashTagCallback);

    void sendHostLogEvent(String str, Bundle bundle);

    boolean shouldUseScopedStorage();

    void startBindMobileFullFragment(Activity activity, String str, String str2, OnBindPhoneListener onBindPhoneListener);

    void startBindPhoneDialogFragment(Activity activity, String str, String str2, OnBindPhoneListener onBindPhoneListener);

    boolean startVideoRecordActivity(Activity activity, String str);

    void systemToast(Context context, String str, int i);

    void transCloudControlCommand(JSONObject jSONObject);
}
