package com.bytedance.android.livesdk.log;

import com.bytedance.android.livesdk.log.model.j;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.log.IAuthLogHelper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.t;

/* compiled from: AuthLogHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\u0016\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u00020\u0004H\u0016J$\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0014\u001a\u00020\u0004H\u0016¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/log/AuthLogHelper;", "Lcom/bytedance/android/livesdkapi/log/IAuthLogHelper;", "()V", "authPopupClick", "", "buttonType", "Lcom/bytedance/android/livesdkapi/log/IAuthLogHelper$ButtonType;", "authPopupShow", "awemeAuthResult", "requestPage", "Lcom/bytedance/android/livesdkapi/log/IAuthLogHelper$RequestPage;", "status", "", "awemeAuthSwitch", "logCommon", "eventName", "", "map", "", "oneClickPopupClick", "oneClickPopupShow", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.u.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AuthLogHelper implements IAuthLogHelper {
    public static final AuthLogHelper a = new AuthLogHelper();

    private AuthLogHelper() {
    }

    private final void a(String str, Map<String, String> map) {
        h.a().a(str, (Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new s(), Room.class, LoginParams.class, j.a());
    }

    @Override // com.bytedance.android.livesdkapi.log.IAuthLogHelper
    public void authPopupShow() {
        a("livesdk_phone_authorization_popup_show", ak.a());
    }

    @Override // com.bytedance.android.livesdkapi.log.IAuthLogHelper
    public void authPopupClick(IAuthLogHelper.ButtonType buttonType) {
        l.d(buttonType, "buttonType");
        a("livesdk_phone_authorization_popup_click", ak.a(t.a("button_type", buttonType.getType())));
    }

    @Override // com.bytedance.android.livesdkapi.log.IAuthLogHelper
    public void oneClickPopupShow() {
        a("livesdk_phone_oneclick_login_popup_show", ak.a());
    }

    @Override // com.bytedance.android.livesdkapi.log.IAuthLogHelper
    public void oneClickPopupClick(IAuthLogHelper.ButtonType buttonType) {
        l.d(buttonType, "buttonType");
        a("livesdk_phone_oneclick_login_popup_click", ak.a(t.a("button_type", buttonType.getType())));
    }

    @Override // com.bytedance.android.livesdkapi.log.IAuthLogHelper
    public void awemeAuthSwitch() {
        a("livesdk_aweme_authorization_switch", ak.a());
    }
}
