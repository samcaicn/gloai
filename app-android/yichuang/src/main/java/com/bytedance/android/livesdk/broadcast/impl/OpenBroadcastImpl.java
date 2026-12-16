package com.bytedance.android.livesdk.broadcast.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.base.api.IBroadcastCallbackWrapper;
import com.bytedance.android.live.base.api.IBroadcastLocationViewWrapper;
import com.bytedance.android.live.base.api.IBroadcastPageCallbackWrapper;
import com.bytedance.android.live.base.api.ILiveOuterBroadcastViewWrapper;
import com.bytedance.android.live.base.api.IOuterBroadcastDialog;
import com.bytedance.android.live.base.api.IOuterBroadcastDialogCallback;
import com.bytedance.android.live.emoji.api.IAwemeEmojiProxy;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.broadcast.OpenBroadcastActivity;
import com.bytedance.android.livesdk.broadcast.OpenPortraitInteractionView;
import com.bytedance.android.livesdk.broadcast.game.LiveBroadcastDialog;
import com.bytedance.android.livesdk.broadcast.view.PreviewLocationView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultSettingActivity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: OpenBroadcastImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J/\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0016\u0010\u0007\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\b\"\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0016J\u0010\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010$\u001a\u00020\u0011H\u0016J\u0010\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u0017H\u0016J\u0018\u0010'\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020(H\u0016¨\u0006)"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/impl/OpenBroadcastImpl;", "Lcom/bytedance/android/livesdk/openbroadcast/IOpenBroadcast;", "()V", "callExpandMethod", "", "methodName", "", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", "createBroadcastView", "Lcom/bytedance/android/live/base/api/ILiveOuterBroadcastViewWrapper;", "context", "Landroid/content/Context;", "cb", "Lcom/bytedance/android/live/base/api/IBroadcastCallbackWrapper;", "exitView", "", "getBroadcastDialog", "Lcom/bytedance/android/live/base/api/IOuterBroadcastDialog;", "activity", "Landroid/app/Activity;", "isGame", "", "callback", "Lcom/bytedance/android/live/base/api/IOuterBroadcastDialogCallback;", "getBroadcastLocationView", "Lcom/bytedance/android/live/base/api/IBroadcastLocationViewWrapper;", "initBroadcastLocationView", "bundle", "Landroid/os/Bundle;", "onAnotherDeviceStartBroadcast", "onCreateConfig", "config", "Lorg/json/JSONObject;", "onCreateViewConfig", "showBroadcastView", "showBroadcastViewBg", "show", "startBroadcast", "Lcom/bytedance/android/live/base/api/IBroadcastPageCallbackWrapper;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenBroadcastImpl implements com.bytedance.android.livesdk.z.a {
    public void a(Context context, IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IBroadcastPageCallbackWrapper iBroadcastPageCallbackWrapper2 = (IBroadcastPageCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(iBroadcastPageCallbackWrapper, IBroadcastPageCallbackWrapper.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(iBroadcastPageCallbackWrapper2, "cb");
        OpenBroadcastActivity.a.a(context2, iBroadcastPageCallbackWrapper2);
        ((IAwemeEmojiProxy) ZeusTransformUtils.preCheckCast(e.a(IAwemeEmojiProxy.class), IAwemeEmojiProxy.class, "com.byted.broadcast.lite")).preloadOnlineEmoji();
    }

    public void a(JSONObject jSONObject) {
        l.d(jSONObject, "config");
        OpenBroadcastActivity.a.a(jSONObject);
    }

    public ILiveOuterBroadcastViewWrapper a(Context context, IBroadcastCallbackWrapper iBroadcastCallbackWrapper) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IBroadcastCallbackWrapper iBroadcastCallbackWrapper2 = (IBroadcastCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(iBroadcastCallbackWrapper, IBroadcastCallbackWrapper.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(iBroadcastCallbackWrapper2, "cb");
        return OpenPortraitInteractionView.c.a(context2, iBroadcastCallbackWrapper2);
    }

    public void b(JSONObject jSONObject) {
        l.d(jSONObject, "config");
        OpenPortraitInteractionView.c.a(jSONObject);
    }

    public void a() {
        OpenPortraitInteractionView.c.a();
    }

    public void a(boolean z) {
        OpenPortraitInteractionView.c.a(z);
    }

    public void b() {
        OpenPortraitInteractionView.c.b();
    }

    public Object a(String str, Object... objArr) {
        l.d(str, "methodName");
        l.d(objArr, "args");
        if (str.hashCode() != -1721333389 || !str.equals("open_setting_activity") || !ZeusTransformUtils.instanceOf(objArr[0], Context.class)) {
            return null;
        }
        Object obj = objArr[0];
        if (obj == null) {
            throw new u("null cannot be cast to non-null type android.content.Context");
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(obj, Context.class, "com.byted.broadcast.lite");
        Intent intent = new Intent(context, (Class<?>) DefaultSettingActivity.class);
        intent.addFlags(268435456);
        ZeusTransformUtils.startActivity(context, intent, "com.byted.broadcast.lite");
        return null;
    }

    public void c() {
        OpenPortraitInteractionView.c.d();
    }

    public void a(Activity activity, Bundle bundle) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        if (PreviewLocationView.b.a() != null) {
            return;
        }
        PreviewLocationView previewLocationView = new PreviewLocationView((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"));
        previewLocationView.setBundle(bundle);
        previewLocationView.f();
        PreviewLocationView.b.a(previewLocationView);
    }

    /* compiled from: OpenBroadcastImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/broadcast/impl/OpenBroadcastImpl$getBroadcastLocationView$1", "Lcom/bytedance/android/live/base/api/IBroadcastLocationViewWrapper;", "getCurrentLocation", "Landroid/os/Bundle;", "getView", "Landroid/view/View;", "release", "", "updateLocation", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.c.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements IBroadcastLocationViewWrapper {
        final /* synthetic */ PreviewLocationView a;

        a(PreviewLocationView previewLocationView) {
            this.a = previewLocationView;
        }

        public View getView() {
            PreviewLocationView previewLocationView = this.a;
            if (previewLocationView != null) {
                return previewLocationView.getView();
            }
            return null;
        }

        public void updateLocation() {
            PreviewLocationView previewLocationView = this.a;
            if (previewLocationView != null) {
                previewLocationView.g();
            }
        }

        public void release() {
            PreviewLocationView previewLocationView = this.a;
            if (previewLocationView != null) {
                previewLocationView.h();
            }
        }

        public Bundle getCurrentLocation() {
            Bundle currentLocation;
            PreviewLocationView previewLocationView = this.a;
            return (previewLocationView == null || (currentLocation = previewLocationView.getCurrentLocation()) == null) ? new Bundle() : currentLocation;
        }
    }

    public IBroadcastLocationViewWrapper d() {
        return (IBroadcastLocationViewWrapper) ZeusTransformUtils.preCheckCast(new a(PreviewLocationView.b.a()), IBroadcastLocationViewWrapper.class, "com.byted.broadcast.lite");
    }

    public IOuterBroadcastDialog a(Activity activity, boolean z, IOuterBroadcastDialogCallback iOuterBroadcastDialogCallback) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IOuterBroadcastDialogCallback iOuterBroadcastDialogCallback2 = (IOuterBroadcastDialogCallback) ZeusTransformUtils.wrapperContextForParams(iOuterBroadcastDialogCallback, IOuterBroadcastDialogCallback.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        l.d(iOuterBroadcastDialogCallback2, "callback");
        return (IOuterBroadcastDialog) ZeusTransformUtils.preCheckCast(new LiveBroadcastDialog(activity2, z, iOuterBroadcastDialogCallback2), IOuterBroadcastDialog.class, "com.byted.broadcast.lite");
    }
}
