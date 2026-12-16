package android.os;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class TheiaResolverEventState {
    private static final int RULE_0 = 0;
    private static final int RULE_1 = 1;
    private static final int RULE_2 = 2;
    private static final int RULE_3 = 3;
    private static final int RULE_DATA_LONG = 4;
    private long mIsFinish;
    private List<Long> mLinkEventIds;
    private List<String> mLinkEventLogIds;
    private List<Long> mResultCode;
    private List<String> mResultName;
    private long mRuleId;
    private long mTriggerEventId;
    private long mWin;
    private long mDefaultRuleId = 0;
    private long mDefaultWin = 0;
    private long mDefaultTriggerEventId = 0;
    private long mDefaultIsFinish = 0;

    public TheiaResolverEventState(List<Long> ruleData, List<Long> linkEventIds, List<String> linkEventLogIds, List<Long> resultCode, List<String> resultName) {
        this.mLinkEventIds = linkEventIds;
        this.mLinkEventLogIds = linkEventLogIds;
        this.mResultCode = resultCode;
        this.mResultName = resultName;
        initializeStateFromRuleData(ruleData);
    }

    private void initializeStateFromRuleData(List<Long> ruleData) {
        if (ruleData != null && ruleData.size() >= 4) {
            this.mRuleId = ruleData.get(0).longValue();
            this.mWin = ruleData.get(1).longValue();
            this.mTriggerEventId = ruleData.get(2).longValue();
            this.mIsFinish = ruleData.get(3).longValue();
            return;
        }
        initializeDefaultState();
    }

    private void initializeDefaultState() {
        this.mRuleId = this.mDefaultRuleId;
        this.mWin = this.mDefaultWin;
        this.mTriggerEventId = this.mDefaultTriggerEventId;
        this.mIsFinish = this.mDefaultIsFinish;
    }

    public long getRuleId() {
        return this.mRuleId;
    }

    public long getWin() {
        return this.mWin;
    }

    public long getIsFinish() {
        return this.mIsFinish;
    }

    public long getTriggerEventId() {
        return this.mTriggerEventId;
    }

    public String getEventIdsAsString() {
        StringBuilder sb = new StringBuilder();
        if (this.mLinkEventIds != null) {
            for (Long eventId : this.mLinkEventIds) {
                sb.append(eventId).append(", ");
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 2);
            }
            return sb.toString();
        }
        return "";
    }

    public String getEventLogIdsAsString() {
        StringBuilder sb = new StringBuilder();
        if (this.mLinkEventLogIds != null) {
            for (String eventId : this.mLinkEventLogIds) {
                sb.append(eventId).append(", ");
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 2);
            }
            return sb.toString();
        }
        return "";
    }

    public String getResultCodeAsString() {
        StringBuilder sb = new StringBuilder();
        if (this.mResultCode != null) {
            for (Long code : this.mResultCode) {
                sb.append(code).append(", ");
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 2);
            }
            return sb.toString();
        }
        return "";
    }

    public String getResultNameAsString() {
        StringBuilder sb = new StringBuilder();
        if (this.mResultName != null) {
            for (String code : this.mResultName) {
                sb.append(code).append(", ");
            }
            if (sb.length() > 0) {
                sb.setLength(sb.length() - 2);
            }
            return sb.toString();
        }
        return "";
    }

    public String toString() {
        return "TheiaResolver{ruleId=" + this.mRuleId + ",win=" + this.mWin + ",triggerEventId=" + this.mTriggerEventId + ",linkEventIds=" + this.mLinkEventIds + ",resultCode=" + this.mResultCode + ",misFinish=" + this.mIsFinish + "}";
    }
}
