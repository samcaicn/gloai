package com.bytedance.android.liveplugin.api;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.live.base.api.JavaCallsUtils;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.open.DefaultFeedActivity;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.open.DefaultLiveStartActivity;
import com.bytedance.android.livesdk.open.LiveDummyActivity;
import com.bytedance.android.livesdk.open.SimpleWebViewActivity;
import com.bytedance.android.livesdkapi.util.LiveBusinessHelper;
import com.bytedance.android.openlive.LiveInitWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DefaultHostActionParam {
    String BUNDLE_TITLE = IHostAction.BUNDLE_TITLE;
    String BUNDLE_URL = IHostAction.BUNDLE_URL;
    String BUNDLE_ROTATE = IHostAction.BUNDLE_ROTATE;
    String BUNDLE_HIDE_NAV_BAR = IHostAction.BUNDLE_HIDE_NAV_BAR;
    String BUNDLE_HIDE_STATUS_BAR = IHostAction.BUNDLE_HIDE_STATUS_BAR;
    String BUNDLE_HIDE_MORE = IHostAction.BUNDLE_HIDE_MORE;
    String BUNDLE_SHOW_PROGRESS = IHostAction.BUNDLE_SHOW_PROGRESS;

    public void finishLivePlayActivity() {
    }

    public Intent getScanQRIntent(Context context) {
        return null;
    }

    public void openLiveBrowser(String str, Bundle bundle, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Intent intent = new Intent(context2, (Class<?>) LiveDummyActivity.class);
        bundle.putString(this.BUNDLE_URL, str);
        bundle.putBoolean(this.BUNDLE_SHOW_PROGRESS, false);
        intent.putExtras(bundle);
        intent.putExtra(LiveDummyActivity.INTENT_TYPE, 1);
        ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
    }

    public void openLiveBrowser(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Intent intent = new Intent(context2, (Class<?>) SimpleWebViewActivity.class);
        intent.putExtra(this.BUNDLE_URL, str);
        ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
    }

    public void openLiveLynx(String str, Bundle bundle, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Intent intent = new Intent(context2, (Class<?>) LiveDummyActivity.class);
        bundle.putString(this.BUNDLE_URL, str);
        bundle.putBoolean(this.BUNDLE_SHOW_PROGRESS, false);
        intent.putExtras(bundle);
        intent.putExtra(LiveDummyActivity.INTENT_TYPE, 4);
        ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
    }

    public boolean isCanOpenHostProfilePage() {
        return LiveBusinessHelper.INSTANCE.isCanOpenHostProfilePage();
    }

    public void openUserProfilePage(String str, Map<String, String> map) {
        LiveBusinessHelper.INSTANCE.openUserProfilePage(str, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    public boolean handleSchema(Context context, String str, Bundle bundle) {
        try {
            Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(JavaCallsUtils.callStaticMethodWithClassLoader("com.bytedance.android.ecom.live.adapter.ECLiveAdapter", "handleSchema", LiveInitWrapper.class.getClassLoader(), new Object[]{(Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), Uri.parse(str)}), Boolean.class, "com.byted.broadcast.lite");
            if (bool != null) {
                if (bool.booleanValue()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public void startLive(Context context, long j, Bundle bundle) {
        DefaultLivePlayerActivity.start((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), j, bundle);
    }

    public void startBroadcast(Context context, Bundle bundle) {
        DefaultLiveStartActivity.start((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public void startFeed(Context context, String str) {
        DefaultFeedActivity.start((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str);
    }
}
