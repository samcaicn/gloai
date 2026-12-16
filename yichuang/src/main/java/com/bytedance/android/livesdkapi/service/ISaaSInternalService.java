package com.bytedance.android.livesdkapi.service;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.liveplugin.api.IStartLiveListener;
import com.bytedance.android.livesdkapi.auth.IAuthRoutine;
import com.bytedance.android.livesdkapi.base.ILiveBrowserFragment;
import com.bytedance.android.livesdkapi.depend.live.IEventService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPageFragment;
import com.bytedance.android.livesdkapi.depend.live.gift.ILiveGiftPlayControllerManager;
import kotlin.Metadata;

/* compiled from: ISaaSInternalService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J \u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0013H&J\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J&\u0010\u001a\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH&J\n\u0010\u001d\u001a\u0004\u0018\u00010\u001eH&J\n\u0010\u001f\u001a\u0004\u0018\u00010 H&J \u0010!\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010\n2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J\b\u0010$\u001a\u00020\u0005H&J\u001a\u0010%\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J8\u0010&\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\n2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\r2\u000e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\fH&J\b\u0010*\u001a\u00020\rH&¨\u0006+"}, d2 = {"Lcom/bytedance/android/livesdkapi/service/ISaaSInternalService;", "", "authRoutine", "Lcom/bytedance/android/livesdkapi/auth/IAuthRoutine;", "beforeHostStartLivePlayerActivity", "", "context", "Landroid/content/Context;", "checkAccessTokenValid", "token", "", "isValidILiveCallback", "Lcom/bytedance/android/livesdkapi/service/ILiveCallback;", "", "createLiveBrowserFragment", "Lcom/bytedance/android/livesdkapi/base/ILiveBrowserFragment;", "bundle", "Landroid/os/Bundle;", "createLiveLynxFragment", "Landroidx/fragment/app/Fragment;", "createLiveRoomFragment", "Lcom/bytedance/android/livesdkapi/depend/live/ILiveRoomPageFragment;", "roomId", "", "createLiveSettingFragment", "createSimpleBrowserFragment", "createStartLiveFragment", "listener", "Lcom/bytedance/android/liveplugin/api/IStartLiveListener;", "eventService", "Lcom/bytedance/android/livesdkapi/depend/live/IEventService;", "getLiveGiftPlayControllerManager", "Lcom/bytedance/android/livesdkapi/depend/live/gift/ILiveGiftPlayControllerManager;", "isBroadcastSignAnchor", "ticket", "isSignILiveCallback", "notifyChangeBindSuccess", "prePullStream", "preStartBroadcast", "scene", "isBindDouyin", "preStartILiveCallback", "runInLiveProcess", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ISaaSInternalService {
    IAuthRoutine authRoutine();

    void beforeHostStartLivePlayerActivity(Context context);

    void checkAccessTokenValid(String token, ILiveCallback<Boolean> isValidILiveCallback);

    ILiveBrowserFragment createLiveBrowserFragment(Bundle bundle);

    Fragment createLiveLynxFragment(Context context, Bundle bundle);

    ILiveRoomPageFragment createLiveRoomFragment(long roomId, Bundle bundle);

    Fragment createLiveSettingFragment();

    ILiveBrowserFragment createSimpleBrowserFragment(Bundle bundle);

    void createStartLiveFragment(Context context, Bundle bundle, IStartLiveListener listener);

    IEventService eventService();

    ILiveGiftPlayControllerManager getLiveGiftPlayControllerManager();

    void isBroadcastSignAnchor(String ticket, ILiveCallback<Boolean> isSignILiveCallback);

    void notifyChangeBindSuccess();

    boolean prePullStream(long roomId, Bundle bundle);

    void preStartBroadcast(Context context, String ticket, String scene, boolean isBindDouyin, ILiveCallback<String> preStartILiveCallback);

    boolean runInLiveProcess();
}
