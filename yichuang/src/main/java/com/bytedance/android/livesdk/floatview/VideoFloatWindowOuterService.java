package com.bytedance.android.livesdk.floatview;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: VideoFloatWindowOuterService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\"\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J \u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\b\u0010\u0018\u001a\u00020\u0006H\u0016J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\fH\u0016¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowOuterService;", "Lcom/bytedance/android/livesdkapi/service/ILiveVideoFloatWindowService;", "()V", "getFloatManager", "Lcom/bytedance/android/livesdk/floatview/NewVideoInnerFloatManager;", "hideFloatWindow", "", "fragment", "Landroidx/fragment/app/Fragment;", "rootView", "Landroid/widget/FrameLayout;", "isFloatOpen", "", "isPipOpen", "showFloatWindow", "extra", "Lcom/bytedance/android/livesdkapi/model/InnerContextEntity$InnerFloatExtra;", "startShowFloat", "activity", "Landroid/app/Activity;", "Landroidx/fragment/app/DialogFragment;", "startShowFloatInNextLifecycle", "stopShowFloat", "stopShowFloatInNextLifecycle", "stopShowNow", "toggleLiveAudio", "mute", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class VideoFloatWindowOuterService implements ILiveVideoFloatWindowService {
    private final NewVideoInnerFloatManager getFloatManager() {
        if (TTLiveSDK.hostService() == null) {
            return null;
        }
        return NewVideoInnerFloatManager.a.b();
    }

    public void showFloatWindow(Fragment fragment, FrameLayout rootView, InnerContextEntity.InnerFloatExtra extra) {
        kotlin.jvm.internal.l.d(fragment, "fragment");
        kotlin.jvm.internal.l.d(rootView, "rootView");
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            floatManager.a(fragment, rootView, extra);
        }
    }

    public void hideFloatWindow(Fragment fragment, FrameLayout rootView) {
        kotlin.jvm.internal.l.d(fragment, "fragment");
        kotlin.jvm.internal.l.d(rootView, "rootView");
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            floatManager.a(fragment, rootView);
        }
    }

    public void startShowFloat(DialogFragment fragment, FrameLayout rootView, InnerContextEntity.InnerFloatExtra extra) {
        kotlin.jvm.internal.l.d(fragment, "fragment");
        kotlin.jvm.internal.l.d(rootView, "rootView");
        kotlin.jvm.internal.l.d(extra, "extra");
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            floatManager.a(fragment, rootView, extra);
        }
    }

    public void startShowFloat(Activity activity, InnerContextEntity.InnerFloatExtra extra) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(extra, "extra");
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            floatManager.b(activity2, extra);
        }
    }

    public void startShowFloatInNextLifecycle(Activity activity, InnerContextEntity.InnerFloatExtra extra) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(extra, "extra");
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            floatManager.a(activity2, extra);
        }
    }

    public void startShowFloatInNextLifecycle(DialogFragment fragment, InnerContextEntity.InnerFloatExtra extra) {
        kotlin.jvm.internal.l.d(fragment, "fragment");
        kotlin.jvm.internal.l.d(extra, "extra");
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            floatManager.a((Fragment) ZeusTransformUtils.preCheckCast(fragment, Fragment.class, "com.byted.broadcast.lite"), extra);
        }
    }

    public void stopShowFloatInNextLifecycle() {
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            floatManager.c();
        }
    }

    public void stopShowFloat() {
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            floatManager.a();
        }
    }

    public void stopShowNow() {
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            floatManager.b();
        }
    }

    public boolean isPipOpen() {
        return VideoFloatWindowHelper.a.i();
    }

    public boolean isFloatOpen() {
        return VideoFloatWindowHelper.a.a((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
    }

    public void toggleLiveAudio(boolean mute) {
        NewVideoInnerFloatManager floatManager = getFloatManager();
        if (floatManager != null) {
            floatManager.a(mute);
        }
    }
}
