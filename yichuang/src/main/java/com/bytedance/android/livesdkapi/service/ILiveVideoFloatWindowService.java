package com.bytedance.android.livesdkapi.service;

import android.app.Activity;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ILiveVideoFloatWindowService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\tH&J$\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\rH&J \u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\rH&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\tH&¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdkapi/service/ILiveVideoFloatWindowService;", "Lcom/bytedance/android/live/base/IService;", "hideFloatWindow", "", "fragment", "Landroidx/fragment/app/Fragment;", "rootView", "Landroid/widget/FrameLayout;", "isFloatOpen", "", "isPipOpen", "showFloatWindow", "extra", "Lcom/bytedance/android/livesdkapi/model/InnerContextEntity$InnerFloatExtra;", "startShowFloat", "activity", "Landroid/app/Activity;", "Landroidx/fragment/app/DialogFragment;", "startShowFloatInNextLifecycle", "stopShowFloat", "stopShowFloatInNextLifecycle", "stopShowNow", "toggleLiveAudio", "open", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveVideoFloatWindowService extends IService {
    void hideFloatWindow(Fragment fragment, FrameLayout rootView);

    boolean isFloatOpen();

    boolean isPipOpen();

    void showFloatWindow(Fragment fragment, FrameLayout rootView, InnerContextEntity.InnerFloatExtra extra);

    void startShowFloat(Activity activity, InnerContextEntity.InnerFloatExtra extra);

    void startShowFloat(DialogFragment fragment, FrameLayout rootView, InnerContextEntity.InnerFloatExtra extra);

    void startShowFloatInNextLifecycle(Activity activity, InnerContextEntity.InnerFloatExtra extra);

    void startShowFloatInNextLifecycle(DialogFragment fragment, InnerContextEntity.InnerFloatExtra extra);

    void stopShowFloat();

    void stopShowFloatInNextLifecycle();

    void stopShowNow();

    void toggleLiveAudio(boolean open);

    /* compiled from: ILiveVideoFloatWindowService.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void showFloatWindow$default(ILiveVideoFloatWindowService iLiveVideoFloatWindowService, Fragment fragment, FrameLayout frameLayout, InnerContextEntity.InnerFloatExtra innerFloatExtra, int i, Object obj) {
            ILiveVideoFloatWindowService iLiveVideoFloatWindowService2 = (ILiveVideoFloatWindowService) ZeusTransformUtils.wrapperContextForParams(iLiveVideoFloatWindowService, ILiveVideoFloatWindowService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showFloatWindow");
            }
            if ((i & 4) != 0) {
                innerFloatExtra = (InnerContextEntity.InnerFloatExtra) ZeusTransformUtils.preCheckCast((Object) null, InnerContextEntity.InnerFloatExtra.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            iLiveVideoFloatWindowService2.showFloatWindow(fragment, frameLayout, innerFloatExtra);
        }
    }
}
