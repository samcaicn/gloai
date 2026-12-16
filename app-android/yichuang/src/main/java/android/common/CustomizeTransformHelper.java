package android.common;

import android.common.OplusFeatureList;
import android.convert.ICustomizeTransformHelper;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class CustomizeTransformHelper implements ICustomizeTransformHelper {
    public static final String TAG = "CustomizeTransformHelper1";
    private static CustomizeTransformHelper sInstance;

    public CustomizeTransformHelper() {
        init();
    }

    public static CustomizeTransformHelper getInstance() {
        if (sInstance == null) {
            synchronized (CustomizeTransformHelper.class) {
                if (sInstance == null) {
                    sInstance = new CustomizeTransformHelper();
                }
            }
        }
        return sInstance;
    }

    private void init() {
        mTransfromCache.put(ICustomizeTransformHelper.CUSTOMIZE_VERSION_ROOT_PATH, "/oppo_version");
        mTransfromCache.put(ICustomizeTransformHelper.CUSTOMIZE_FLIPED_FONT_FILE_NAME, "ColorOS-Regular.ttf");
        HashMap<String, String> themeIconPkgs = new HashMap<>();
        themeIconPkgs.put("ic_launcher_bbs.png", "com.coloros.bbs");
        themeIconPkgs.put("ic_launcher_calender.png", "com.coloros.calendar");
        themeIconPkgs.put("ic_launcher_encryptiont.png", "com.coloros.encryptiont");
        themeIconPkgs.put("ic_launcher_findmyphone.png", "com.coloros.findmyphone");
        themeIconPkgs.put("ic_launcher_gamespace.png", "com.coloros.gamespaceui");
        themeIconPkgs.put("ic_launcher_shortcuts.png", "com.coloros.shortcuts");
        themeIconPkgs.put("ic_launcher_videoeditor.png", "com.coloros.videoeditor");
        themeIconPkgs.put("ic_launcher_browser.png", "com.heytap.browser");
        themeIconPkgs.put("ic_launcher_book_store.png", "com.heytap.book");
        themeIconPkgs.put("ic_launcher_health.png", "com.heytap.health");
        themeIconPkgs.put("ic_launcher_nearme_market.png", "com.heytap.market");
        themeIconPkgs.put("ic_launcher_nearme_reader.png", "com.heytap.reader");
        themeIconPkgs.put("ic_launcher_ohome.png", "com.heytap.smarthome");
        themeIconPkgs.put("ic_launcher_speechassist.png", "com.heytap.speechassist");
        themeIconPkgs.put("ic_launcher_themespace.png", "com.heytap.themestore");
        themeIconPkgs.put("ic_launcher_nearme_usercenter.png", "com.heytap.usercenter");
        themeIconPkgs.put("ic_launcher_yoli.png", "com.heytap.yoli");
        themeIconPkgs.put("ic_launcher_store.png", "com.oppo.store");
        themeIconPkgs.put("ic_launcher_music.png", "com.heytap.music");
        mTransfromCache.put(ICustomizeTransformHelper.CUSTOMIZE_THEME_ICON_PKG_NAME, themeIconPkgs);
        mTransfromCache.put(ICustomizeTransformHelper.CUSTOMIZE_LAUNCHER_PKG_NAME, "com.oppo.launcher");
        mTransfromCache.put(ICustomizeTransformHelper.LEGACY_PREFIX, "oppo");
        String[] directApps = {"com.coloros.directui", "com.coloros.colordirectservice"};
        mTransfromCache.put(ICustomizeTransformHelper.OPLUS_WINDOW_UTILS_DIRECT_APPS, directApps);
        mTransfromCache.put(ICustomizeTransformHelper.OPLUS_PACKAGE_FLOATASSISTANT, "com.coloros.floatassistant");
        mTransfromCache.put(ICustomizeTransformHelper.CHILDREN_SPACE_PKG, "com.coloros.childrenspace");
        mTransfromCache.put(ICustomizeTransformHelper.TITLE_EDGE_FLOATBAR, "ColorOSEdgeFloatBar");
        mTransfromCache.put(ICustomizeTransformHelper.TITLE_EDGE_PANEL, "ColorOSEdgePanel");
        mTransfromCache.put(ICustomizeTransformHelper.SOS_ACTIVITY1, "com.oppo.sos.ui.EmergencyCallDetailActivity");
        mTransfromCache.put(ICustomizeTransformHelper.SOS_ACTIVITY2, "com.oppo.sos.ui.EmergencyAutoCallActivity");
        mTransfromCache.put(ICustomizeTransformHelper.SOS_ACTIVITY3, "com.oppo.sos.ui.MessageSendConfirmActivity");
        mTransfromCache.put(ICustomizeTransformHelper.OLD_ACTION_KEY_LOCK, "com.oppo.intent.action.KEY_LOCK_MODE");
        mTransfromCache.put(ICustomizeTransformHelper.QUICK_LAUNCH_CAMERA_KEY, "com.oppo.camera quick launch");
        mTransfromCache.put(ICustomizeTransformHelper.WAKEUP_NUM, "oppo.dt.wakeupnum");
        mTransfromCache.put(ICustomizeTransformHelper.ALARMCLOCK_PKG, "com.coloros.alarmclock");
        mTransfromCache.put(ICustomizeTransformHelper.CAMERA_PKG, "com.oppo.camera");
        mTransfromCache.put(ICustomizeTransformHelper.STR_POWER_BUTTON_ENDS_ALARMCLOCK, "oppo_power_button_ends_alarm_clock");
        mTransfromCache.put(ICustomizeTransformHelper.ACTION_POWER_BUTTON_ENDS_ALARMCLOCK, "oppo.intent.action.POWER_BUTTON_ENDS_ALARMCLOCK");
        mTransfromCache.put(ICustomizeTransformHelper.SILENCE_ACTION_FOR_OPLUS_SPEECH, "SILENCE_ACTION_FOR_OPPO_SPEECH");
        mTransfromCache.put(ICustomizeTransformHelper.SHOW_DEVICE_LOCKED, "oppo_show_device_locked");
        mTransfromCache.put(ICustomizeTransformHelper.OPLUS_INCALL_SCREEN, "com.android.incallui/com.android.incallui.OppoInCallActivity");
        mTransfromCache.put(ICustomizeTransformHelper.OPLUS_INCALL_ACTION, "oppo.intent.action.incallui.HIDE_INCOMING_FULL_UI");
        mTransfromCache.put(ICustomizeTransformHelper.OEM_PACKAGE_CTAUTOREGIST, "com.oppo.ctautoregist");
        mTransfromCache.put(ICustomizeTransformHelper.OEM_PACKAGE_REGSERVICE, "com.coloros.regservice");
        mTransfromCache.put(ICustomizeTransformHelper.OPLUS_WIFISECUREDETECT, "com.coloros.wifisecuredetect");
        mTransfromCache.put(ICustomizeTransformHelper.OPLUS_BROWSER, "com.coloros.browser");
        mTransfromCache.put(ICustomizeTransformHelper.OPLUS_BACKUPRESTORE, "com.coloros.backuprestore");
        mTransfromCache.put(ICustomizeTransformHelper.OPLUS_OSHARE, "com.coloros.oshare");
        String[] defaultNoShowInSmsUI = {"com.color.safecenter", "com.oppo.trafficmonitor", "com.oppo.activation", "com.nxp.wallet.oppo", "com.oppo.yellowpage", "com.oppo.systemhelper", "com.heytap.usercenter", "com.coloros.activation", "com.coloros.findmyphone", "com.oppo.oppopowermonitor", "com.oppo.usercenter", "com.oplus.vip", "com.heytap.vip"};
        mTransfromCache.put(ICustomizeTransformHelper.OEM_PACKAGE_MO_SMS_NOT_SHOW_IN_UI, defaultNoShowInSmsUI);
        mTransfromCache.put(ICustomizeTransformHelper.OEM_PACKAGE_HEALTHCHECK, "com.coloros.healthcheck");
        mTransfromCache.put(ICustomizeTransformHelper.OEM_PACKAGE_CTAUTOREGIST, "com.oppo.ctautoregist");
        mTransfromCache.put(ICustomizeTransformHelper.OEM_PACKAGE_BLACKLISTAPP, "com.coloros.blacklistapp");
        mTransfromCache.put(ICustomizeTransformHelper.OEM_PACKAGE_REGSERVICE, "com.coloros.regservice");
        mTransfromCache.put(ICustomizeTransformHelper.OEM_PACKAGE_FINDMYPHONE, "com.coloros.findmyphone");
        mTransfromCache.put(ICustomizeTransformHelper.OEM_DDS_SWITCH_NO_TRIGGER_PKGS, "com.android.launcher;com.android.phone;com.redteamobile.roaming;com.oplus.logkit;com.android.stk;com.oplus.engineernetwork;com.android.systemui;com.coloros.bootreg;NotificationShade;com.oplus.engineermode;com.oplus.games;com.oplus.wirelesssettings;com.oplus.notificationmanager;com.oplus.trafficmonitor;com.android.settings");
    }

    @Override // android.convert.ICustomizeTransformHelper, android.common.IOplusCommonFeature
    public OplusFeatureList.OplusIndex index() {
        return super.index();
    }

    @Override // android.convert.ICustomizeTransformHelper
    public Object getTransfromCacheFeature(String transformKey) {
        return mTransfromCache.get(transformKey);
    }
}
