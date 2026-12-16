package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CommonMessageData {
    public static final long FOLD_TYPE_ABSOLUTELY = 1;
    public static final long FOLD_TYPE_DEFAULT = 0;
    public static final long FOLD_TYPE_ON_HOT_ROOM = 2;
    public static final int MONITOR_ACK = 1;
    public static final int MONITOR_NONE = 0;
    public static final int MONITOR_RETRY = 2;
    public static final int NEED_FOLD = 1;
    public static final int UNFOLD = 0;

    @SerializedName("anchor_fold_type")
    public long anchorFoldType;

    @SerializedName("create_time")
    public long createTime;

    @SerializedName("describe")
    public String describe;

    @SerializedName("display_text")
    public Text displayText;

    @SerializedName("fold_type")
    public long foldType;

    @SerializedName("log_id")
    public String logId;

    @SerializedName("msg_id")
    public long messageId;

    @SerializedName("method")
    public String method;

    @SerializedName("monitor")
    public int monitor;

    @SerializedName("msg_process_filter_k")
    public String msgProcessFilterK;

    @SerializedName("msg_process_filter_v")
    public String msgProcessFilterV;

    @SerializedName("priority_score")
    public long priorityScore;

    @SerializedName(IPerformanceManager.Params.room_id)
    public long roomId;

    @SerializedName("is_show_msg")
    public boolean showMsg;

    public String getDescribe() {
        return this.describe;
    }

    public void setDescribe(String str) {
        this.describe = str;
    }

    public static CommonMessageData fake(long j, boolean z) {
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.createTime = System.currentTimeMillis();
        commonMessageData.roomId = j;
        commonMessageData.messageId = -1L;
        commonMessageData.showMsg = z;
        return commonMessageData;
    }

    public String toString() {
        return "CommonMessageData{createTime=" + this.createTime + ", roomId=" + this.roomId + ", messageId=" + this.messageId + ", method='" + this.method + "', describe='" + this.describe + "', showMsg=" + this.showMsg + ", monitor=" + this.monitor + ", displayText=" + this.displayText + ", foldType=" + this.foldType + ", anchorFoldType=" + this.anchorFoldType + ", priorityScore=" + this.priorityScore + '}';
    }
}
