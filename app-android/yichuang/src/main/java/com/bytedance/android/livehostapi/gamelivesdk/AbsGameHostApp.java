package com.bytedance.android.livehostapi.gamelivesdk;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livehostapi.business.depend.feed.IHostAvatarBorderController;
import com.bytedance.android.livehostapi.business.depend.feed.IHostLiveCircleView;
import com.bytedance.android.livehostapi.business.depend.hashtag.ILiveHashTagCallback;
import com.bytedance.android.livehostapi.business.depend.hashtag.LiveHashTagParams;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.depend.IHostAppMonitorListener;
import com.bytedance.android.livehostapi.foundation.depend.IWebViewContainer;
import com.bytedance.android.livehostapi.foundation.depend.OnBindPhoneListener;
import io.reactivex.Observable;
import java.io.File;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class AbsGameHostApp implements IHostApp {
    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public final IHostAvatarBorderController avatarBorderController() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public final void checkAndShowGuide(FragmentActivity fragmentActivity, String str, String str2) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public final void checkBindHelpShow(FragmentActivity fragmentActivity, String str) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public IWebViewContainer createHostWebViewHolder(Activity activity) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public void enterRecorderActivity(Activity activity) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public final List<Class> getAllLiveActivity() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public final String getAudioAccessibilityServiceName() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public final String getBgBroadcastServiceName() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public final Class getHostActivity(int i) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public Typeface getHostTypeface(int i) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public final Class getLiveActivityClass() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public Observable<String> getRecommendHashTag(LiveHashTagParams liveHashTagParams) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public String getSessionId() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public Activity getTopActivity() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public Uri getUriForFile(Context context, File file) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public final Boolean isHostPlaying() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public final IHostLiveCircleView liveCircleView(Context context) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public final void openWallet(Activity activity) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public void registerLiveLifeCycleListener(IHostAppMonitorListener iHostAppMonitorListener) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public Dialog selectHashTag(Context context, LiveHashTagParams liveHashTagParams, ILiveHashTagCallback iLiveHashTagCallback) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public void sendHostLogEvent(String str, Bundle bundle) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public final boolean shouldUseScopedStorage() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public final void startBindMobileFullFragment(Activity activity, String str, String str2, OnBindPhoneListener onBindPhoneListener) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public final void startBindPhoneDialogFragment(Activity activity, String str, String str2, OnBindPhoneListener onBindPhoneListener) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public final boolean startVideoRecordActivity(Activity activity, String str) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostApp
    public final void transCloudControlCommand(JSONObject jSONObject) {
    }
}
