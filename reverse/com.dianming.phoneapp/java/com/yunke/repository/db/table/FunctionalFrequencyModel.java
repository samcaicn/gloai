package com.yunke.repository.db.table;
public final class FunctionalFrequencyModel implements java.io.Serializable {
    private final int addFriendBatchIntervalLeft;
    private final int addFriendBatchIntervalRight;
    private int addFriendBatchSearchCount;
    private final int addFriendCountBatch;
    private final int addFriendCountDay;
    private final int addFriendSwitch;
    private final int assFriendCountDay;
    private final int assFriendCountHour;
    private final int assFriendIntervalLeft;
    private final int assFriendIntervalRight;
    private final int autoVerifyCountDay;
    private final int autoVerifySwitch;
    private final int batchMsgCountDay;
    private final int batchMsgCountHour;
    private final int batchMsgIntervalLeft;
    private final int batchMsgIntervalRight;
    private final int batchMsgReceiverIntervalLeft;
    private final int batchMsgReceiverIntervalRight;
    private final int batchMsgSwitch;
    private Integer company_daily_user_ai_quota;
    private Integer frequencyUnified;
    private final int friendCircleLikeMaxDay;
    private Integer isUpdateAiQuota;
    private String key;

    public FunctionalFrequencyModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2097151, 0);
        return;
    }

    public FunctionalFrequencyModel(String p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10, int p11, int p12, int p13, int p14, int p15, int p16, int p17, int p18, int p19, int p20, int p21, int p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        this.key = p2;
        this.addFriendSwitch = p3;
        this.addFriendCountDay = p4;
        this.addFriendCountBatch = p5;
        this.addFriendBatchSearchCount = p6;
        this.addFriendBatchIntervalLeft = p7;
        this.addFriendBatchIntervalRight = p8;
        this.autoVerifySwitch = p9;
        this.autoVerifyCountDay = p10;
        this.batchMsgSwitch = p11;
        this.batchMsgCountDay = p12;
        this.batchMsgCountHour = p13;
        this.batchMsgIntervalLeft = p14;
        this.batchMsgIntervalRight = p15;
        this.batchMsgReceiverIntervalLeft = p16;
        this.batchMsgReceiverIntervalRight = p17;
        this.assFriendCountDay = p18;
        this.assFriendCountHour = p19;
        this.assFriendIntervalLeft = p20;
        this.assFriendIntervalRight = p21;
        this.friendCircleLikeMaxDay = p22;
        this.frequencyUnified = Integer.valueOf(1);
        Integer v2_11 = Integer.valueOf(0);
        this.isUpdateAiQuota = v2_11;
        this.company_daily_user_ai_quota = v2_11;
        return;
    }

    public synthetic FunctionalFrequencyModel(String p23, int p24, int p25, int p26, int p27, int p28, int p29, int p30, int p31, int p32, int p33, int p34, int p35, int p36, int p37, int p38, int p39, int p40, int p41, int p42, int p43, int p44, kotlin.jvm.internal.DefaultConstructorMarker p45)
    {
        String v1_1;
        if ((p44 & 1) == 0) {
            v1_1 = p23;
        } else {
            v1_1 = "";
        }
        int v2_1;
        if ((p44 & 2) == 0) {
            v2_1 = p24;
        } else {
            v2_1 = 0;
        }
        int v4_0;
        if ((p44 & 4) == 0) {
            v4_0 = p25;
        } else {
            v4_0 = 0;
        }
        int v5_1;
        if ((p44 & 8) == 0) {
            v5_1 = p26;
        } else {
            v5_1 = 0;
        }
        int v6_1;
        if ((p44 & 16) == 0) {
            v6_1 = p27;
        } else {
            v6_1 = 0;
        }
        int v7_1;
        if ((p44 & 32) == 0) {
            v7_1 = p28;
        } else {
            v7_1 = 0;
        }
        int v8_1;
        if ((p44 & 64) == 0) {
            v8_1 = p29;
        } else {
            v8_1 = 0;
        }
        int v9_1;
        if ((p44 & 128) == 0) {
            v9_1 = p30;
        } else {
            v9_1 = 0;
        }
        int v10_1;
        if ((p44 & 256) == 0) {
            v10_1 = p31;
        } else {
            v10_1 = 0;
        }
        int v11_1;
        if ((p44 & 512) == 0) {
            v11_1 = p32;
        } else {
            v11_1 = 0;
        }
        int v12_1;
        if ((p44 & 1024) == 0) {
            v12_1 = p33;
        } else {
            v12_1 = 0;
        }
        int v13_1;
        if ((p44 & 2048) == 0) {
            v13_1 = p34;
        } else {
            v13_1 = 0;
        }
        int v14_1;
        if ((p44 & 4096) == 0) {
            v14_1 = p35;
        } else {
            v14_1 = 0;
        }
        int v15_1;
        if ((p44 & 8192) == 0) {
            v15_1 = p36;
        } else {
            v15_1 = 0;
        }
        int v3_1;
        if ((p44 & 16384) == 0) {
            v3_1 = p37;
        } else {
            v3_1 = 0;
        }
        int v16_2;
        if ((p44 & 32768) == 0) {
            v16_2 = p38;
        } else {
            v16_2 = 0;
        }
        int v17_2;
        if ((p44 & 65536) == 0) {
            v17_2 = p39;
        } else {
            v17_2 = 0;
        }
        int v18_2;
        if ((p44 & 131072) == 0) {
            v18_2 = p40;
        } else {
            v18_2 = 0;
        }
        int v19_2;
        if ((p44 & 262144) == 0) {
            v19_2 = p41;
        } else {
            v19_2 = 0;
        }
        int v20_2;
        if ((p44 & 524288) == 0) {
            v20_2 = p42;
        } else {
            v20_2 = 0;
        }
        int v44_1;
        if ((p44 & 1048576) == 0) {
            v44_1 = p43;
        } else {
            v44_1 = 0;
        }
        this(v1_1, v2_1, v4_0, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v3_1, v16_2, v17_2, v18_2, v19_2, v20_2, v44_1);
        return;
    }

    public final int getAddFriendBatchIntervalLeft()
    {
        return this.addFriendBatchIntervalLeft;
    }

    public final int getAddFriendBatchIntervalRight()
    {
        return this.addFriendBatchIntervalRight;
    }

    public final int getAddFriendBatchSearchCount()
    {
        return this.addFriendBatchSearchCount;
    }

    public final int getAddFriendCountBatch()
    {
        return this.addFriendCountBatch;
    }

    public final int getAddFriendCountDay()
    {
        return this.addFriendCountDay;
    }

    public final int getAddFriendSwitch()
    {
        return this.addFriendSwitch;
    }

    public final int getAssFriendCountDay()
    {
        return this.assFriendCountDay;
    }

    public final int getAssFriendCountHour()
    {
        return this.assFriendCountHour;
    }

    public final int getAssFriendIntervalLeft()
    {
        return this.assFriendIntervalLeft;
    }

    public final int getAssFriendIntervalRight()
    {
        return this.assFriendIntervalRight;
    }

    public final int getAutoVerifyCountDay()
    {
        return this.autoVerifyCountDay;
    }

    public final int getAutoVerifySwitch()
    {
        return this.autoVerifySwitch;
    }

    public final int getBatchMsgCountDay()
    {
        return this.batchMsgCountDay;
    }

    public final int getBatchMsgCountHour()
    {
        return this.batchMsgCountHour;
    }

    public final int getBatchMsgIntervalLeft()
    {
        return this.batchMsgIntervalLeft;
    }

    public final int getBatchMsgIntervalRight()
    {
        return this.batchMsgIntervalRight;
    }

    public final int getBatchMsgReceiverIntervalLeft()
    {
        return this.batchMsgReceiverIntervalLeft;
    }

    public final int getBatchMsgReceiverIntervalRight()
    {
        return this.batchMsgReceiverIntervalRight;
    }

    public final int getBatchMsgSwitch()
    {
        return this.batchMsgSwitch;
    }

    public final Integer getCompany_daily_user_ai_quota()
    {
        return this.company_daily_user_ai_quota;
    }

    public final Integer getFrequencyUnified()
    {
        return this.frequencyUnified;
    }

    public final int getFriendCircleLikeMaxDay()
    {
        return this.friendCircleLikeMaxDay;
    }

    public final String getKey()
    {
        return this.key;
    }

    public final Integer isUpdateAiQuota()
    {
        return this.isUpdateAiQuota;
    }

    public final void setAddFriendBatchSearchCount(int p1)
    {
        this.addFriendBatchSearchCount = p1;
        return;
    }

    public final void setCompany_daily_user_ai_quota(Integer p1)
    {
        this.company_daily_user_ai_quota = p1;
        return;
    }

    public final void setFrequencyUnified(Integer p1)
    {
        this.frequencyUnified = p1;
        return;
    }

    public final void setKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.key = p2;
        return;
    }

    public final void setUpdateAiQuota(Integer p1)
    {
        this.isUpdateAiQuota = p1;
        return;
    }
}
