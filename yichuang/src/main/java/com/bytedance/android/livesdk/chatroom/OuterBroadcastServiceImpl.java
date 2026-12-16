package com.bytedance.android.livesdk.chatroom;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.api.IBroadcastCallbackWrapper;
import com.bytedance.android.live.base.api.IBroadcastLocationViewWrapper;
import com.bytedance.android.live.base.api.IBroadcastPageCallbackWrapper;
import com.bytedance.android.live.base.api.ILiveOuterBroadcastViewWrapper;
import com.bytedance.android.live.base.api.IOuterBroadcastDialog;
import com.bytedance.android.live.base.api.IOuterBroadcastDialogCallback;
import com.bytedance.android.live.base.api.IOuterBroadcastServiceWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class OuterBroadcastServiceImpl implements IOuterBroadcastServiceWrapper {
    public void startBroadcast(Context context, IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper) {
        com.bytedance.android.livesdk.z.b.a.a().a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (IBroadcastPageCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(iBroadcastPageCallbackWrapper, IBroadcastPageCallbackWrapper.class, "com.byted.broadcast.lite"));
    }

    public void onCreateConfig(JSONObject jSONObject) {
        com.bytedance.android.livesdk.z.b.a.a().a(jSONObject);
    }

    public ILiveOuterBroadcastViewWrapper createBroadcastView(Context context, IBroadcastCallbackWrapper iBroadcastCallbackWrapper) {
        return com.bytedance.android.livesdk.z.b.a.a().a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (IBroadcastCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(iBroadcastCallbackWrapper, IBroadcastCallbackWrapper.class, "com.byted.broadcast.lite"));
    }

    public void onCreateViewConfig(JSONObject jSONObject) {
        com.bytedance.android.livesdk.z.b.a.a().b(jSONObject);
    }

    public void showBroadcastView() {
        com.bytedance.android.livesdk.z.b.a.a().a();
    }

    public void showBroadcastViewBg(Boolean bool) {
        com.bytedance.android.livesdk.z.b.a.a().a(bool.booleanValue());
    }

    public void onAnotherDeviceStartBroadcast() {
        com.bytedance.android.livesdk.z.b.a.a().b();
    }

    public Object callExpandMethod(String str, Object... objArr) {
        return com.bytedance.android.livesdk.z.b.a.a().a(str, objArr);
    }

    public void exitView() {
        com.bytedance.android.livesdk.z.b.a.a().c();
    }

    public void initBroadcastLocationView(Activity activity, Bundle bundle) {
        com.bytedance.android.livesdk.z.b.a.a().a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), bundle);
    }

    public IBroadcastLocationViewWrapper getBroadcastLocationView() {
        return com.bytedance.android.livesdk.z.b.a.a().d();
    }

    public IOuterBroadcastDialog getBroadcastDialog(Activity activity, boolean z, IOuterBroadcastDialogCallback iOuterBroadcastDialogCallback) {
        return com.bytedance.android.livesdk.z.b.a.a().a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), z, (IOuterBroadcastDialogCallback) ZeusTransformUtils.wrapperContextForParams(iOuterBroadcastDialogCallback, IOuterBroadcastDialogCallback.class, "com.byted.broadcast.lite"));
    }
}
