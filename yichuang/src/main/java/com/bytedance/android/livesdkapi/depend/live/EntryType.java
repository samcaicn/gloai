package com.bytedance.android.livesdkapi.depend.live;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum EntryType {
    FEED_WITH_PREVIEW("feed_with_preview"),
    FEED("feed"),
    FEED_SHORTCUT("feed_shortcut"),
    MOMENT("moment"),
    SLIDE("slide"),
    LIVE_END("live_end"),
    PUSH("push"),
    WEB(HotsoonAd.AdType.TYPE_WEB),
    OTHER("other");

    public final String typeName;

    public static EntryType valueOf(String str) {
        return (EntryType) ZeusTransformUtils.preCheckCast(Enum.valueOf(EntryType.class, str), EntryType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    EntryType(String str) {
        this.typeName = str;
    }

    public static EntryType convert(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1068531200:
                if (str.equals("moment")) {
                    c = 0;
                    break;
                }
                break;
            case 117588:
                if (str.equals(HotsoonAd.AdType.TYPE_WEB)) {
                    c = 1;
                    break;
                }
                break;
            case 3138974:
                if (str.equals("feed")) {
                    c = 2;
                    break;
                }
                break;
            case 3452698:
                if (str.equals("push")) {
                    c = 3;
                    break;
                }
                break;
            case 106069776:
                if (str.equals("other")) {
                    c = 4;
                    break;
                }
                break;
            case 109526449:
                if (str.equals("slide")) {
                    c = 5;
                    break;
                }
                break;
            case 758159815:
                if (str.equals("feed_shortcut")) {
                    c = 6;
                    break;
                }
                break;
            case 1418007304:
                if (str.equals("live_end")) {
                    c = 7;
                    break;
                }
                break;
            case 1595681360:
                if (str.equals("feed_with_preview")) {
                    c = '\b';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return MOMENT;
            case 1:
                return WEB;
            case 2:
                return FEED;
            case 3:
                return PUSH;
            case 4:
                return OTHER;
            case 5:
                return SLIDE;
            case 6:
                return FEED_SHORTCUT;
            case 7:
                return LIVE_END;
            case '\b':
                return FEED_WITH_PREVIEW;
            default:
                return null;
        }
    }
}
