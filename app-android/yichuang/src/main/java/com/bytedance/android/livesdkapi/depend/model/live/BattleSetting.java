package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.server.Api;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BattleSetting {

    @SerializedName("banner_url")
    public String bannerUrl;

    @SerializedName(MetadataParser.ParserState.START_CONFIG)
    public String battleConfig;

    @SerializedName("battle_id")
    public long battleId;

    @SerializedName("blood_display_duration")
    public long bloodDisplayDuration;

    @SerializedName("channel_id")
    public long channelId;

    @SerializedName("toast")
    public String disconnectToastContent;

    @SerializedName("display_last_result")
    public boolean displayLastResult;

    @SerializedName(Api.KEY_DURATION)
    public int duration;

    @SerializedName("finished")
    public long finished;

    @SerializedName("hotsoon_notify_scheme_url")
    public String hotsoonNotifySchemeUrl;

    @SerializedName(ILiveRoomPlayFragment.EXTRA_LOG_MATCH_TYPE)
    public long matchType;

    @SerializedName("mode")
    public long mode;

    @SerializedName("need_close_linkmic")
    public boolean needCloseLinkmic;

    @SerializedName("notify_scheme_url")
    public String notifySchemeUrl;

    @SerializedName("punish_config")
    public BattleTitleConfig punishConfig;

    @SerializedName("punish_duration")
    public long punishDuration;

    @SerializedName("punish_optimize_on")
    public boolean punishOptimizeOn;

    @SerializedName("punish_start_time_ms")
    public long punishStartTimeMs;

    @SerializedName("start_time_ms")
    public long startTimeMs;

    @SerializedName("status_display_duration")
    public long statusDisplayDuration;

    @SerializedName("sub_type")
    public long subType;

    @SerializedName("theme")
    public String theme;

    @SerializedName("title_config")
    public BattleTitleConfig titleConfig;

    @SerializedName("unknwon_field1")
    public ImageModel unknwonField1;

    @SerializedName("unknwon_field2")
    public String unknwonField2;

    @SerializedName("unknwon_field3")
    public String unknwonField3;

    public long getBloodDisplayDuration() {
        return Math.min(this.bloodDisplayDuration, getOptimizePunishDuration());
    }

    public long getStatusDisplayDuration() {
        return Math.min(this.statusDisplayDuration, getOptimizePunishDuration());
    }

    public long getDefaultPunishDuration() {
        return this.punishOptimizeOn ? 60L : 180L;
    }

    public long getOptimizePunishDuration() {
        if (!this.punishOptimizeOn) {
            return this.punishDuration;
        }
        long j = this.punishDuration;
        if (j < 0) {
            return 0L;
        }
        return j == 0 ? getDefaultPunishDuration() : j;
    }

    public boolean needHide(long j, long j2) {
        if (!this.punishOptimizeOn) {
            return false;
        }
        if (this.punishDuration < 0 || j < 0) {
            return true;
        }
        if (j == 0) {
            j = 60;
        }
        return j2 < getOptimizePunishDuration() - j;
    }

    public boolean needSkipPenal() {
        return this.punishOptimizeOn && this.punishDuration < 0;
    }

    public boolean needShowLastResult() {
        return this.displayLastResult && !this.needCloseLinkmic;
    }

    public String toString() {
        return "BaseBattleSetting{channelId=" + this.channelId + ", duration=" + this.duration + ", startTimeMs=" + this.startTimeMs + ", theme='" + this.theme + "', battleId=" + this.battleId + ", matchType=" + this.matchType + ", bannerUrl='" + this.bannerUrl + "', battleConfig='" + this.battleConfig + "', mode=" + this.mode + ", notifySchemeUrl='" + this.notifySchemeUrl + "', hotsoonNotifySchemeUrl='" + this.hotsoonNotifySchemeUrl + "', titleConfig=" + this.titleConfig + ", punishConfig=" + this.punishConfig + ", punishDuration=" + this.punishDuration + ", punishStartTimeMs=" + this.punishStartTimeMs + ", punishOptimizeOn=" + this.punishOptimizeOn + ", bloodDisplayDuration=" + this.bloodDisplayDuration + ", statusDisplayDuration=" + this.statusDisplayDuration + ", disconnectToastContent='" + this.disconnectToastContent + "', needCloseLinkmic=" + this.needCloseLinkmic + ", displayLastResult=" + this.displayLastResult + '}';
    }
}
