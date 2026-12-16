package com.bytedance.android.livesdk.floatview;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;

/* compiled from: VideoFloatWindowHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0013\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0005J\u0006\u0010\u0016\u001a\u00020\tJ\u0006\u0010\u0017\u001a\u00020\tJ\u0010\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0006\u0010\u001b\u001a\u00020\tJ\u0006\u0010\u001c\u001a\u00020\tJ\u0006\u0010\u001d\u001a\u00020\tJ\u0006\u0010\u001e\u001a\u00020\tJ\u0010\u0010\u001f\u001a\u00020 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0006\u0010!\u001a\u00020 J\u0010\u0010\u000b\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010#J\u0006\u0010$\u001a\u00020 J\u0006\u0010%\u001a\u00020\tJ\u0006\u0010&\u001a\u00020\tJ\u0006\u0010'\u001a\u00020\tJ\u0006\u0010(\u001a\u00020\tJ\u000e\u0010)\u001a\u00020*2\u0006\u0010\"\u001a\u00020#R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001a\u0010\u0010\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006+"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowHelper;", "", "()V", "commerceList", "", "", "getCommerceList", "()Ljava/util/List;", "isNavBarVisible", "", "()Z", "setNavBarVisible", "(Z)V", "jumpToOverlayPage", "getJumpToOverlayPage", "setJumpToOverlayPage", "liveBackToDeskTop", "getLiveBackToDeskTop", "setLiveBackToDeskTop", "hasPipFeature", "isFloatInsideWindowEnable", "page", "isFloatInsideWindowOpen", "isFloatWindowEnable", "isFloatWindowOpen", "context", "Landroid/content/Context;", "isInnerFloatWindowEnable", "isPipBrandEnable", "isPipModeEnable", "isPipModeOpen", "jumpOverlayPermissionPage", "", "setGuidePopUpShow", "activity", "Landroid/app/Activity;", "setSettingRedDot", "shouldShowGuideDialog", "shouldShowGuidePopup", "shouldShowRedDot", "shouldShowSettingRedDot", "showGuideDialog", "Landroid/app/Dialog;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.floatview.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoFloatWindowHelper {
    private static boolean b;
    private static boolean d;
    public static final VideoFloatWindowHelper a = new VideoFloatWindowHelper();
    private static final List<String> c = s.c(new String[]{"ecom_order", "ecom_consulting", "ecom_product_detail"});

    public final boolean g() {
        return false;
    }

    public final boolean h() {
        return false;
    }

    public final boolean i() {
        return false;
    }

    public final boolean j() {
        return false;
    }

    private VideoFloatWindowHelper() {
    }

    public final void a(boolean z) {
        b = z;
    }

    public final boolean a() {
        if (!g()) {
            return false;
        }
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.cm;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_FLOAT_WINDOW_GUIDE");
        if (((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return false;
        }
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_FLOAT_WINDOW_GUIDE_TYPE;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_FLOAT_WINDOW_GUIDE_TYPE");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num == null || num.intValue() != 0 || !b) {
            return false;
        }
        com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.co;
        kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LIVE_FLOAT_WINDOW_OPEN");
        return !((Boolean) ZeusTransformUtils.preCheckCast(cVar2.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public final boolean b() {
        if (!g() || com.bytedance.android.livesdk.slideuptip.b.d()) {
            return false;
        }
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.cm;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_FLOAT_WINDOW_GUIDE");
        if (((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return false;
        }
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_FLOAT_WINDOW_GUIDE_TYPE;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_FLOAT_WINDOW_GUIDE_TYPE");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        return num != null && num.intValue() == 1;
    }

    public final void c() {
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.cm;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_FLOAT_WINDOW_GUIDE");
        cVar.setValue(true);
    }

    public final boolean d() {
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.cn;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_PLAY_SETTING_GUIDE");
        return !((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (g() || j() || h());
    }

    public final boolean e() {
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.cn;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_PLAY_SETTING_GUIDE");
        return !((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (g() || j() || h());
    }

    public final void f() {
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.cn;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_PLAY_SETTING_GUIDE");
        cVar.setValue(true);
        com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.cm;
        kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LIVE_FLOAT_WINDOW_GUIDE");
        cVar2.setValue(true);
    }

    public final boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (g()) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.co;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_FLOAT_WINDOW_OPEN");
            Boolean value = cVar.getValue();
            kotlin.jvm.internal.l.b(value, "LivePluginProperties.LIVE_FLOAT_WINDOW_OPEN.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && com.bytedance.android.livesdk.floatwindow.h.a(context2)) {
                return true;
            }
        }
        return false;
    }

    public final boolean k() {
        SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_FLOAT_WINDOW_INSIDE_ENABLE;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_FLOAT_WINDOW_INSIDE_ENABLE");
        Object value = settingKey.getValue();
        kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_FLO…INDOW_INSIDE_ENABLE.value");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            SettingKey<Boolean> settingKey2 = LiveSettingKeys.LIVE_COMMERCE_WINDOW_INSIDE_ENABLE;
            kotlin.jvm.internal.l.b(settingKey2, "LiveSettingKeys.LIVE_COMMERCE_WINDOW_INSIDE_ENABLE");
            Object value2 = settingKey2.getValue();
            kotlin.jvm.internal.l.b(value2, "LiveSettingKeys.LIVE_COM…INDOW_INSIDE_ENABLE.value");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public final List<String> l() {
        return c;
    }

    public final boolean a(String str) {
        com.bytedance.android.livesdk.user.f user;
        Room currentRoom;
        User owner;
        kotlin.jvm.internal.l.d(str, "page");
        if (!k()) {
            return false;
        }
        com.bytedance.android.live.room.m mVar = (com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite");
        String str2 = null;
        String id = (mVar == null || (currentRoom = mVar.getCurrentRoom()) == null || (owner = currentRoom.getOwner()) == null) ? null : owner.getId();
        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
        if (iUserService != null && (user = iUserService.user()) != null) {
            str2 = user.b();
        }
        if (kotlin.jvm.internal.l.a(id, str2)) {
            return false;
        }
        if (c.contains(str)) {
            SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_COMMERCE_WINDOW_INSIDE_ENABLE;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_COMMERCE_WINDOW_INSIDE_ENABLE");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_COM…INDOW_INSIDE_ENABLE.value");
            return ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        SettingKey<Boolean> settingKey2 = LiveSettingKeys.LIVE_FLOAT_WINDOW_INSIDE_ENABLE;
        kotlin.jvm.internal.l.b(settingKey2, "LiveSettingKeys.LIVE_FLOAT_WINDOW_INSIDE_ENABLE");
        Object value2 = settingKey2.getValue();
        kotlin.jvm.internal.l.b(value2, "LiveSettingKeys.LIVE_FLO…INDOW_INSIDE_ENABLE.value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public final Dialog a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        VideoFloatWindowGuideDialog videoFloatWindowGuideDialog = new VideoFloatWindowGuideDialog((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"));
        videoFloatWindowGuideDialog.show();
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.cm;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_FLOAT_WINDOW_GUIDE");
        cVar.setValue(true);
        VideoFloatWindowLogger.a.a().c();
        return (Dialog) ZeusTransformUtils.preCheckCast(videoFloatWindowGuideDialog, Dialog.class, "com.byted.broadcast.lite");
    }

    public final void b(boolean z) {
        d = z;
    }

    public final boolean m() {
        return d;
    }

    public final void b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        d = true;
        com.bytedance.android.livesdk.floatwindow.h.b(context2);
    }
}
