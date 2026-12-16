package com.bytedance.android.openbroadcast.plugin;

import android.content.Context;
import com.bytedance.android.openbroadcast.wrapper.model.BroadcastPrivacyConfigWrapper;
import com.bytedance.applog.server.Api;
import com.bytedance.bdinstall.ai;
import com.bytedance.geckox.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import me.ele.lancet.base.a;
import me.ele.lancet.base.annotations.ImplementedInterface;
import me.ele.lancet.base.annotations.Insert;
import me.ele.lancet.base.annotations.Proxy;
import me.ele.lancet.base.annotations.TargetClass;
import me.ele.lancet.base.b;

/* compiled from: PrivacyHookUtils.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J\t\u0010\t\u001a\u00020\nH\u0082\bJ\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\r"}, d2 = {"Lcom/bytedance/android/openbroadcast/plugin/PrivacyHookUtils;", "", "()V", "bdTrackerGetSerial", "", "context", "Landroid/content/Context;", Api.KEY_OPTIONS, "Lcom/bytedance/bdinstall/InstallOptions;", "checkUseOAID", "", "supportOAID", "supportOAID1", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PrivacyHookUtils {
    public final boolean checkUseOAID() {
        BroadcastPrivacyConfigWrapper privacyConfig = BroadcastPluginInitEntrance.INSTANCE.getBroadcastInitConfig().getPrivacyConfig();
        if (privacyConfig == null || privacyConfig.getIsCanUseOaId()) {
            Object call = a.call();
            l.a(call, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) call).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @TargetClass("com.bytedance.bdinstall.SstInfoCompat$DefaultProvider")
    @Insert("getSerial")
    public final String bdTrackerGetSerial(Context context, ai aiVar) {
        return SystemHookUtils.getSerial("");
    }

    @Proxy("support")
    @ImplementedInterface(scope = b.ALL_SELF, value = {"com.bytedance.bdinstall.oaid.OaidApi"})
    public final boolean supportOAID(Context context) {
        l.e(context, "context");
        BroadcastPrivacyConfigWrapper privacyConfig = BroadcastPluginInitEntrance.INSTANCE.getBroadcastInitConfig().getPrivacyConfig();
        if (privacyConfig == null || privacyConfig.getIsCanUseOaId()) {
            Object call = a.call();
            l.a(call, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) call).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Proxy("b")
    @ImplementedInterface(scope = b.ALL_SELF, value = {"ca.da.da.n"})
    public final boolean supportOAID1(Context context) {
        l.e(context, "context");
        BroadcastPrivacyConfigWrapper privacyConfig = BroadcastPluginInitEntrance.INSTANCE.getBroadcastInitConfig().getPrivacyConfig();
        if (privacyConfig == null || privacyConfig.getIsCanUseOaId()) {
            Object call = a.call();
            l.a(call, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) call).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
