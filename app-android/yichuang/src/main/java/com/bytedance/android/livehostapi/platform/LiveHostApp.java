package com.bytedance.android.livehostapi.platform;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.hostadapter.image.FrescoHelper;
import com.bytedance.android.live.m.d;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.business.depend.feed.IHostAvatarBorderController;
import com.bytedance.android.livehostapi.business.depend.feed.IHostLiveCircleView;
import com.bytedance.android.livehostapi.business.depend.hashtag.ILiveHashTagCallback;
import com.bytedance.android.livehostapi.business.depend.hashtag.LiveHashTagParams;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.depend.IHostAppMonitorListener;
import com.bytedance.android.livehostapi.foundation.depend.IWebViewContainer;
import com.bytedance.android.livehostapi.foundation.depend.OnBindPhoneListener;
import com.bytedance.android.livehostapi.wrap.AbsHostApp;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveHostApp extends AbsHostApp {
    private int toastTextViewId;

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public IHostAvatarBorderController avatarBorderController() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public void centerIconToast(Context context, Map<String, Object> map) {
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public IWebViewContainer createHostWebViewHolder(Activity activity) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public List<Class> getAllLiveActivity() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public String getAudioAccessibilityServiceName() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public String getBgBroadcastServiceName() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public Activity getCurrentActivity() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public Class getHostActivity(int i) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public Observable<String> getRecommendHashTag(LiveHashTagParams liveHashTagParams) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public String getSessionId() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public Activity getTopActivity() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public Boolean isHostPlaying() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public IHostLiveCircleView liveCircleView(Context context) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public void openWallet(Activity activity) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public void registerLiveLifeCycleListener(IHostAppMonitorListener iHostAppMonitorListener) {
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public Dialog selectHashTag(Context context, LiveHashTagParams liveHashTagParams, ILiveHashTagCallback iLiveHashTagCallback) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public void sendHostLogEvent(String str, Bundle bundle) {
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public void startBindMobileFullFragment(Activity activity, String str, String str2, OnBindPhoneListener onBindPhoneListener) {
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public void startBindPhoneDialogFragment(Activity activity, String str, String str2, OnBindPhoneListener onBindPhoneListener) {
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public boolean startVideoRecordActivity(Activity activity, String str) {
        return false;
    }

    public LiveHostApp() {
        e.a((Class<IService>) IHostApp.class, (IService) ZeusTransformUtils.preCheckCast(d.a(this, IHostApp.class), IService.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public void centerToast(Context context, String str, int i) {
        Toast makeText;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || TextUtils.isEmpty(str) || (makeText = Toast.makeText(context2, str, i)) == null) {
            return;
        }
        makeText.setGravity(17, 0, 0);
        makeText.show();
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public void systemToast(Context context, String str, int i) {
        centerToast((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, i);
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostApp, com.bytedance.android.livehostapi.foundation.IHostApp
    public boolean shouldUseScopedStorage() {
        return Build.VERSION.SDK_INT >= 30;
    }

    private static boolean isDownloaded(Uri uri) {
        if (uri == null) {
            return false;
        }
        return FrescoHelper.isDownloaded(uri);
    }
}
