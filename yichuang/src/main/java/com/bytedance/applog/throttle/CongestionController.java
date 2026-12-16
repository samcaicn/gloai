package com.bytedance.applog.throttle;

import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.applog.manager.ConfigManager;
import com.bytedance.applog.priority.EventPriorityItem;
import java.lang.reflect.Array;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CongestionController {
    private static final long MAX_INTERVAL_DOWN_GRADE = 10800000;
    private static final long MAX_INTERVAL_UP_GRADE = 1800000;
    public static final int MAX_REQUEST_FREQUENCY_DEFAULT = 12;
    public static final int MAX_REQUEST_FREQUENCY_OTEHERS = 60;
    public static final int MAX_REQUEST_FREQUENCY_REALTIME = Integer.MAX_VALUE;
    protected static final long[][] TABLE_CONGESTION_DEFAULT = {new long[]{60000, 0, 12}, new long[]{AppConstants.BLOCK_WV_NETWORK_DELAY_MILLIS, 5, 1}, new long[]{240000, 5, 1}, new long[]{480000, 4, 1}, new long[]{960000, 2, 1}};
    private boolean enabled = true;
    private ConfigManager mConfig;
    private long[][] mCongestionTable;
    private int mContinueSuccSendCount;
    private EventPriorityItem mEventPriorityItem;
    private int mHasSendCount;
    private long mLastGradeChangeTime;
    private long mLastSendTime;
    private String mPrefix;
    private int mTableIndex;

    public CongestionController(String str, ConfigManager configManager, EventPriorityItem eventPriorityItem) {
        this.mConfig = configManager;
        this.mPrefix = str;
        this.mEventPriorityItem = eventPriorityItem;
        init();
    }

    public void init() {
        this.mTableIndex = 0;
        if (System.currentTimeMillis() - this.mConfig.getStatSp().getLong(this.mPrefix + "downgrade_time", 0L) < MAX_INTERVAL_DOWN_GRADE) {
            this.mTableIndex = this.mConfig.getStatSp().getInt(this.mPrefix + "downgrade_index", 0);
        } else {
            this.mConfig.getStatSp().edit().remove(this.mPrefix + "downgrade_time").remove(this.mPrefix + "downgrade_index").apply();
        }
        long[][] jArr = TABLE_CONGESTION_DEFAULT;
        this.mCongestionTable = (long[][]) Array.newInstance((Class<?>) long.class, jArr.length, jArr[0].length);
        int i = 0;
        while (true) {
            long[][] jArr2 = TABLE_CONGESTION_DEFAULT;
            if (i >= jArr2.length) {
                break;
            }
            System.arraycopy(jArr2[i], 0, this.mCongestionTable[i], 0, jArr2[i].length);
            i++;
        }
        EventPriorityItem eventPriorityItem = this.mEventPriorityItem;
        if (eventPriorityItem == null) {
            return;
        }
        int priority = eventPriorityItem.getPriority();
        if (priority == 0) {
            this.mCongestionTable[0][2] = 2147483647L;
        } else if (-1 != priority) {
            this.mCongestionTable[0][2] = 60;
        }
        long eventInterval = this.mEventPriorityItem.getEventInterval();
        if (eventInterval <= 0) {
            return;
        }
        int i2 = 1;
        while (true) {
            long[][] jArr3 = this.mCongestionTable;
            if (i2 >= jArr3.length) {
                return;
            }
            if (i2 == 1) {
                jArr3[i2][0] = 2 * eventInterval;
            } else {
                jArr3[i2][0] = jArr3[i2 - 1][0] * 2;
            }
            i2++;
        }
    }

    public boolean isCanSend() {
        if (!enable()) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.mLastSendTime;
        long[][] jArr = this.mCongestionTable;
        int i = this.mTableIndex;
        if (j >= jArr[i][0]) {
            this.mHasSendCount = 1;
            this.mLastSendTime = currentTimeMillis;
        } else {
            int i2 = this.mHasSendCount;
            if (i2 >= jArr[i][2]) {
                return false;
            }
            this.mHasSendCount = i2 + 1;
        }
        return true;
    }

    public void handleException() {
        if (enable()) {
            if (this.mTableIndex < this.mCongestionTable.length - 1) {
                downgrade();
            } else {
                this.mContinueSuccSendCount = 0;
            }
        }
    }

    public void handleSuccess() {
        if (enable()) {
            long currentTimeMillis = System.currentTimeMillis();
            int i = this.mContinueSuccSendCount;
            long j = i;
            long[][] jArr = this.mCongestionTable;
            int i2 = this.mTableIndex;
            if (j < jArr[i2][1] && currentTimeMillis - this.mLastGradeChangeTime <= MAX_INTERVAL_UP_GRADE) {
                this.mContinueSuccSendCount = i + 1;
            } else if (i2 > 0) {
                upgrade();
            }
        }
    }

    private void upgrade() {
        long currentTimeMillis = System.currentTimeMillis();
        this.mTableIndex--;
        this.mHasSendCount = 1;
        this.mContinueSuccSendCount = 1;
        this.mLastSendTime = currentTimeMillis;
        this.mLastGradeChangeTime = currentTimeMillis;
        this.mConfig.getStatSp().edit().putLong(this.mPrefix + "downgrade_time", currentTimeMillis).putInt(this.mPrefix + "downgrade_index", this.mTableIndex).apply();
    }

    private void downgrade() {
        long currentTimeMillis = System.currentTimeMillis();
        this.mTableIndex++;
        this.mHasSendCount = 1;
        this.mContinueSuccSendCount = 0;
        this.mLastSendTime = currentTimeMillis;
        this.mLastGradeChangeTime = currentTimeMillis;
        this.mConfig.getStatSp().edit().putLong(this.mPrefix + "downgrade_time", currentTimeMillis).putInt(this.mPrefix + "downgrade_index", this.mTableIndex).apply();
    }

    private boolean enable() {
        return this.enabled && this.mConfig.getInitConfig().isCongestionControlEnable();
    }

    public void updateMaxRequestFrequency(int i) {
        this.mCongestionTable[0][2] = i;
    }

    public void setEnable(boolean z) {
        this.enabled = z;
    }
}
