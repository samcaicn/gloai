package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DailyRankMessage extends i {
    public static final int TYPE_CUSTOMIZED_HOUR_RANK = 9;
    public static final int TYPE_LOCATION = 5;
    public static final int TYPE_LOCATION_POPULARITY = 7;
    public static final int TYPE_LOCATION_RANK = 4;
    public static final int TYPE_LOCATION_V2 = 16;
    public static final int TYPE_NORMAL = 1;
    public static final int TYPE_RANK_NORMAL = 6;
    public static final int TYPE_RANK_V2 = 12;
    public static final int TYPE_SHOP_RANK = 8;
    public static final int TYPE_TOP_20 = 3;
    public static final int TYPE_TOP_3 = 2;
    public static final int TYPE_UNKNOWN = -1;

    @SerializedName("after_content")
    String afterContent;

    @SerializedName("after_display_text")
    Text afterDisplayText;

    @SerializedName("after_display_text_v2")
    public Text afterDisplayTextV2;

    @SerializedName("begin_time")
    public int beginTime;

    @SerializedName("city_code")
    String cityCode;

    @SerializedName("content")
    String content;

    @SerializedName("rich_content")
    String contentForDy;

    @SerializedName("content_type")
    long contentType;

    @SerializedName("delta_time")
    public int deltaTime;

    @SerializedName("display_text_v2")
    public Text displayTextV2;

    @SerializedName("duration")
    int duration;

    @SerializedName("duration_v2")
    public int durationV2;

    @SerializedName("entrance_appearing_text")
    public Text entranceAppearingText;

    @SerializedName("extra")
    ac extra;

    @SerializedName("message_type")
    int messageType;

    @SerializedName("rank")
    int rank;

    @SerializedName("ranks")
    public List<RankInfo> rankInfos = new ArrayList();

    @SerializedName("rank_stage")
    public int rankStage;

    @SerializedName("style")
    public String style;

    @SerializedName("trace_id")
    String traceId;

    @SerializedName("user_side_content")
    String userSideContent;

    public DailyRankMessage() {
        this.type = MessageType.DAILY_RANK;
    }

    public Text getEntranceAppearingText() {
        return this.entranceAppearingText;
    }

    public int getBeginTime() {
        return this.beginTime;
    }

    public int getDeltaTime() {
        return this.deltaTime;
    }

    public List<RankInfo> getRankInfos() {
        return this.rankInfos;
    }

    public String getContent() {
        String str = this.content;
        return str != null ? str : "";
    }

    public String getContentForDy() {
        String str = this.contentForDy;
        return str != null ? str : "";
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getAfterContent() {
        String str = this.afterContent;
        return str != null ? str : "";
    }

    public Text getAfterDisplayText() {
        return this.afterDisplayText;
    }

    public void setAfterDisplayText(Text text) {
        this.afterDisplayText = text;
    }

    public void setAfterContent(String str) {
        this.afterContent = str;
    }

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public int getRankMessageType() {
        return this.messageType;
    }

    public void setMessageType(int i) {
        this.messageType = i;
    }

    public ac getExtra() {
        return this.extra;
    }

    public void setExtra(ac acVar) {
        this.extra = acVar;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public void setTraceId(String str) {
        this.traceId = str;
    }

    public int getRank() {
        return this.rank;
    }

    public String getUserSideContent() {
        return this.userSideContent;
    }

    public void setUserSideContent(String str) {
        this.userSideContent = str;
    }

    public long getContentType() {
        return this.contentType;
    }

    public void setContentType(long j) {
        this.contentType = j;
    }

    public String getCityCode() {
        return this.cityCode;
    }

    public void setCityCode(String str) {
        this.cityCode = str;
    }

    public Text getDisplayTextV2() {
        return this.displayTextV2;
    }

    public Text getAfterDisplayTextV2() {
        return this.afterDisplayTextV2;
    }

    public int getDurationV2() {
        return this.durationV2;
    }

    public String toString() {
        return "DailyRankMessage{content='" + this.content + "', afterContent='" + this.afterContent + "', userSideContent='" + this.userSideContent + "', afterDisplayText=" + this.afterDisplayText + ", duration=" + this.duration + ", messageType=" + this.messageType + ", extra=" + this.extra + ", traceId='" + this.traceId + "', rank=" + this.rank + ", contentForDy='" + this.contentForDy + "', contentType=" + this.contentType + ", cityCode='" + this.cityCode + "', style='" + this.style + "', rankStage=" + this.rankStage + ", rankInfos=" + this.rankInfos + ", beginTime=" + this.beginTime + ", deltaTime=" + this.deltaTime + ", entranceAppearingText=" + this.entranceAppearingText + ", displayTextV2=" + this.displayTextV2 + ", afterDisplayTextV2=" + this.afterDisplayTextV2 + ", durationV2=" + this.durationV2 + ", isLocalInsertMsg=" + this.isLocalInsertMsg + ", type=" + this.type + ", timestamp=" + this.timestamp + ", localTimestamp=" + this.localTimestamp + ", baseMessage=" + this.baseMessage + '}';
    }

    @Override // com.bytedance.android.livesdk.message.model.i
    public boolean supportDisplayText() {
        return (getBaseMessage() == null || getBaseMessage().displayText == null) ? false : true;
    }
}
