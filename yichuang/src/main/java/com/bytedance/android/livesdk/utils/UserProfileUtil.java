package com.bytedance.android.livesdk.utils;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.HostInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.XiguaParams;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: UserProfileUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0007\u001a\u00020\b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\rJ$\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u000fJ4\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00182\u0006\u0010\u0019\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/utils/UserProfileUtil;", "", "()V", "NONE", "", "SHOW_LYNX_PROFILE", "SHOW_NATIVE_PROFILE", "appendHostExtras", "", Api.COL_PARAM, "", "", "user", "Lcom/bytedance/android/live/base/model/user/User;", "canShowLynxProfile", "", "canShowNativeProfile", "getProfileType", "fromSource", "isAnchor", "openProfilePage", "context", "Landroid/content/Context;", "userId", "", "profileType", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.UserProfileUtil, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class UserProfileUtil {
    public static final UserProfileUtil a = new UserProfileUtil();

    private UserProfileUtil() {
    }

    public static /* synthetic */ int a(UserProfileUtil userProfileUtil, boolean z, String str, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "NONE";
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        return userProfileUtil.a(z, str, z2);
    }

    public final int a(boolean z, String str, boolean z2) {
        BDLiveSdk.appLog();
        return 0;
    }

    public final void a(Context context, String str, Map<String, String> map, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(str, "userId");
        kotlin.jvm.internal.l.d(map2, Api.COL_PARAM);
        if (i == 1) {
            TTLiveSDKContext.getHostService().f().openUserProfilePage(str, map2);
        } else {
            if (i != 2) {
                return;
            }
            ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).openHybridUserProfilePage(context2, str, map2);
        }
    }

    public final boolean a(User user) {
        IAppLog appLog = BDLiveSdk.appLog();
        if (appLog != null && appLog.isTob()) {
            IService a2 = com.bytedance.android.live.m.e.a(IHostAction.class);
            kotlin.jvm.internal.l.b(a2, "ServiceManager.getService(IHostAction::class.java)");
            if (((IHostAction) ZeusTransformUtils.preCheckCast(a2, IHostAction.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isCanOpenHostProfilePage()) {
                return true;
            }
        }
        if ((user != null ? user.getHostInfo() : null) != null) {
            return true;
        }
        if ((user != null ? user.getXiguaInfo() : null) != null) {
            XiguaParams xiguaInfo = user.getXiguaInfo();
            kotlin.jvm.internal.l.b(xiguaInfo, "user.xiguaInfo");
            if (xiguaInfo.getXiguaUid() > 0) {
                return true;
            }
        }
        return false;
    }

    public final void a(Map<String, String> map, User user) {
        HostInfo hostInfo;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(map2, Api.COL_PARAM);
        if (((user == null || (hostInfo = user.getHostInfo()) == null) ? null : hostInfo.getExtra()) != null) {
            HostInfo hostInfo2 = user.getHostInfo();
            kotlin.jvm.internal.l.b(hostInfo2, "user.hostInfo");
            Map extra = hostInfo2.getExtra();
            kotlin.jvm.internal.l.b(extra, "user.hostInfo.extra");
            map2.putAll(extra);
        }
        if ((user != null ? user.getXiguaInfo() : null) != null) {
            XiguaParams xiguaInfo = user.getXiguaInfo();
            kotlin.jvm.internal.l.b(xiguaInfo, "user.xiguaInfo");
            if (xiguaInfo.getXiguaUid() > 0) {
                XiguaParams xiguaInfo2 = user.getXiguaInfo();
                kotlin.jvm.internal.l.b(xiguaInfo2, "user.xiguaInfo");
                map2.put(Api.KEY_UID, String.valueOf(xiguaInfo2.getXiguaUid()));
            }
        }
    }
}
