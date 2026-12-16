package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TeamTask {

    @SerializedName(MetadataParser.ParserState.START_CONFIG)
    public TeamTaskConfig teamTaskConfig;

    @SerializedName(PlayerMonitorEvent.LEVEL_INFO)
    public Map<String, TeamTaskInfo> teamTaskInfoMap;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum Type {
        TypeUndefined,
        TypeUserCount,
        TypeScoreCount,
        TypeInstantKill,
        TypeFansClubUserCount,
        TypeSpecialGiftCount,
        TypeTaskCard,
        TypeSummitInstantKill;

        public static Type valueOf(String str) {
            return (Type) ZeusTransformUtils.preCheckCast(Enum.valueOf(Type.class, str), Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum Result {
        ResultUndefined,
        ResultSuccess,
        ResultFailed;

        public static Result valueOf(String str) {
            return (Result) ZeusTransformUtils.preCheckCast(Enum.valueOf(Result.class, str), Result.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum Period {
        PeriodUndefined,
        PeriodTips,
        PeriodNotice,
        PeriodTask;

        public static Period valueOf(String str) {
            return (Period) ZeusTransformUtils.preCheckCast(Enum.valueOf(Period.class, str), Period.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum Role {
        RoleUndefined,
        RoleAttacker,
        RoleDefender;

        public static Role valueOf(String str) {
            return (Role) ZeusTransformUtils.preCheckCast(Enum.valueOf(Role.class, str), Role.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }
}
