package com.bytedance.android.livehostapi.foundation.flavor.douyin;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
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
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostAppForDouyin extends IService, IBaseHostApp {
    IHostAvatarBorderController avatarBorderController();

    void centerIconToast(Context context, Map<String, Object> map);

    void centerToast(Context context, String str, int i);

    IWebViewContainer createHostWebViewHolder(Activity activity);

    List<Class> getAllLiveActivity();

    String getAudioAccessibilityServiceName();

    String getBgBroadcastServiceName();

    Activity getCurrentActivity();

    Class getHostActivity(int i);

    Observable<String> getRecommendHashTag(LiveHashTagParams liveHashTagParams);

    String getSessionId();

    Activity getTopActivity();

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
}
