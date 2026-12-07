package com.yunke.rpa.model.db;
public final class MatchingRuleRecordEntity {
    private String action;
    private String actionType;
    private final int id;
    private int match_rule_replay_duration;
    private String match_rule_reply_id;
    private String match_rule_reply_url;
    private String match_rule_result_id;
    private String msg;
    private String nickname;
    private boolean playState;
    private final java.util.Date record_time;
    private final String replayContent;
    private int replayInterval;
    private final long taskId;
    private final String uid;

    public MatchingRuleRecordEntity(int p3, long p4, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13, int p14, boolean p15, int p16, String p17, java.util.Date p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "action");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "actionType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "match_rule_reply_url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "record_time");
        this.id = p3;
        this.taskId = p4;
        this.action = p6;
        this.actionType = p7;
        this.nickname = p8;
        this.msg = p9;
        this.uid = p10;
        this.match_rule_result_id = p11;
        this.match_rule_reply_id = p12;
        this.match_rule_reply_url = p13;
        this.match_rule_replay_duration = p14;
        this.playState = p15;
        this.replayInterval = p16;
        this.replayContent = p17;
        this.record_time = p18;
        return;
    }

    public synthetic MatchingRuleRecordEntity(int p21, long p22, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, int p32, boolean p33, int p34, String p35, java.util.Date p36, int p37, kotlin.jvm.internal.DefaultConstructorMarker p38)
    {
        int v4;
        if ((p37 & 1) == 0) {
            v4 = p21;
        } else {
            v4 = 0;
        }
        String v7;
        if ((p37 & 4) == 0) {
            v7 = p24;
        } else {
            v7 = "";
        }
        String v8;
        if ((p37 & 8) == 0) {
            v8 = p25;
        } else {
            v8 = "";
        }
        String v9;
        if ((p37 & 16) == 0) {
            v9 = p26;
        } else {
            v9 = "";
        }
        String v10;
        if ((p37 & 32) == 0) {
            v10 = p27;
        } else {
            v10 = "";
        }
        String v11;
        if ((p37 & 64) == 0) {
            v11 = p28;
        } else {
            v11 = "";
        }
        String v14;
        if ((p37 & 512) == 0) {
            v14 = p31;
        } else {
            v14 = "";
        }
        int v15;
        if ((p37 & 1024) == 0) {
            v15 = p32;
        } else {
            v15 = 0;
        }
        boolean v16;
        if ((p37 & 2048) == 0) {
            v16 = p33;
        } else {
            v16 = 0;
        }
        int v17;
        if ((p37 & 4096) == 0) {
            v17 = p34;
        } else {
            v17 = 5;
        }
        String v18;
        if ((p37 & 8192) == 0) {
            v18 = p35;
        } else {
            v18 = 0;
        }
        java.util.Date v19;
        if ((p37 & 16384) == 0) {
            v19 = p36;
        } else {
            v19 = new java.util.Date();
        }
        this(v4, p22, v7, v8, v9, v10, v11, p29, p30, v14, v15, v16, v17, v18, v19);
        return;
    }

    public static synthetic com.yunke.rpa.model.db.MatchingRuleRecordEntity copy$default(com.yunke.rpa.model.db.MatchingRuleRecordEntity p16, int p17, long p18, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, int p28, boolean p29, int p30, String p31, java.util.Date p32, int p33, Object p34)
    {
        String v2_1;
        if ((p33 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.id;
        }
        long v3_1;
        if ((p33 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.taskId;
        }
        String v5_1;
        if ((p33 & 4) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.action;
        }
        String v6_1;
        if ((p33 & 8) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.actionType;
        }
        String v7_1;
        if ((p33 & 16) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.nickname;
        }
        String v8_1;
        if ((p33 & 32) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.msg;
        }
        String v9_1;
        if ((p33 & 64) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.uid;
        }
        String v10_1;
        if ((p33 & 128) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.match_rule_result_id;
        }
        String v11_1;
        if ((p33 & 256) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.match_rule_reply_id;
        }
        String v12_1;
        if ((p33 & 512) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.match_rule_reply_url;
        }
        int v13_1;
        if ((p33 & 1024) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.match_rule_replay_duration;
        }
        boolean v14_1;
        if ((p33 & 2048) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.playState;
        }
        int v15_1;
        if ((p33 & 4096) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.replayInterval;
        }
        String v2_3;
        if ((p33 & 8192) == 0) {
            v2_3 = p31;
        } else {
            v2_3 = p16.replayContent;
        }
        java.util.Date v33_1;
        if ((p33 & 16384) == 0) {
            v33_1 = p32;
        } else {
            v33_1 = p16.record_time;
        }
        return p16.copy(v2_1, v3_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v33_1);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.match_rule_reply_url;
    }

    public final int component11()
    {
        return this.match_rule_replay_duration;
    }

    public final boolean component12()
    {
        return this.playState;
    }

    public final int component13()
    {
        return this.replayInterval;
    }

    public final String component14()
    {
        return this.replayContent;
    }

    public final java.util.Date component15()
    {
        return this.record_time;
    }

    public final long component2()
    {
        return this.taskId;
    }

    public final String component3()
    {
        return this.action;
    }

    public final String component4()
    {
        return this.actionType;
    }

    public final String component5()
    {
        return this.nickname;
    }

    public final String component6()
    {
        return this.msg;
    }

    public final String component7()
    {
        return this.uid;
    }

    public final String component8()
    {
        return this.match_rule_result_id;
    }

    public final String component9()
    {
        return this.match_rule_reply_id;
    }

    public final com.yunke.rpa.model.db.MatchingRuleRecordEntity copy(int p19, long p20, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, int p30, boolean p31, int p32, String p33, java.util.Date p34)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "action");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "actionType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "match_rule_reply_url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "record_time");
        return new com.yunke.rpa.model.db.MatchingRuleRecordEntity(p19, p20, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.rpa.model.db.MatchingRuleRecordEntity)) {
                if (this.id == ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) p8).id) {
                    if (this.taskId == ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) p8).taskId) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.action, ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) p8).action)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.actionType, ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) p8).actionType)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickname, ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) p8).nickname)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.msg, ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) p8).msg)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.uid, ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) p8).uid)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.match_rule_result_id, ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) p8).match_rule_result_id)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.match_rule_reply_id, ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) p8).match_rule_reply_id)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.match_rule_reply_url, ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) p8).match_rule_reply_url)) {
                                                        if (this.match_rule_replay_duration == ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) p8).match_rule_replay_duration) {
                                                            if (this.playState == ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) p8).playState) {
                                                                if (this.replayInterval == ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) p8).replayInterval) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.replayContent, ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) p8).replayContent)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.record_time, ((com.yunke.rpa.model.db.MatchingRuleRecordEntity) p8).record_time)) {
                                                                            return 1;
                                                                        } else {
                                                                            return 0;
                                                                        }
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    return 0;
                                                                }
                                                            } else {
                                                                return 0;
                                                            }
                                                        } else {
                                                            return 0;
                                                        }
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getAction()
    {
        return this.action;
    }

    public final String getActionType()
    {
        return this.actionType;
    }

    public final int getId()
    {
        return this.id;
    }

    public final int getMatch_rule_replay_duration()
    {
        return this.match_rule_replay_duration;
    }

    public final String getMatch_rule_reply_id()
    {
        return this.match_rule_reply_id;
    }

    public final String getMatch_rule_reply_url()
    {
        return this.match_rule_reply_url;
    }

    public final String getMatch_rule_result_id()
    {
        return this.match_rule_result_id;
    }

    public final String getMsg()
    {
        return this.msg;
    }

    public final String getNickname()
    {
        return this.nickname;
    }

    public final boolean getPlayState()
    {
        return this.playState;
    }

    public final java.util.Date getRecord_time()
    {
        return this.record_time;
    }

    public final String getReplayContent()
    {
        return this.replayContent;
    }

    public final int getReplayInterval()
    {
        return this.replayInterval;
    }

    public final long getTaskId()
    {
        return this.taskId;
    }

    public final String getUid()
    {
        return this.uid;
    }

    public int hashCode()
    {
        String v2_2;
        int v0_2 = b.a.a(b.a.a(com.yunke.live.business.avsync.j.a(this.taskId, (Integer.hashCode(this.id) * 31), 31), this.action, 31), this.actionType, 31);
        String v2_1 = this.nickname;
        int v3 = 0;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        String v2_4;
        int v0_5 = ((v0_2 + v2_2) * 31);
        String v2_3 = this.msg;
        if (v2_3 != null) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        String v2_6;
        int v0_7 = ((v0_5 + v2_4) * 31);
        String v2_5 = this.uid;
        if (v2_5 != null) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        String v2_8;
        int v0_9 = ((v0_7 + v2_6) * 31);
        String v2_7 = this.match_rule_result_id;
        if (v2_7 != null) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        String v2_10;
        int v0_12 = ((v0_9 + v2_8) * 31);
        String v2_9 = this.match_rule_reply_id;
        if (v2_9 != null) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v0_18 = com.yunke.live.business.avsync.i.a(this.replayInterval, ((Boolean.hashCode(this.playState) + com.yunke.live.business.avsync.i.a(this.match_rule_replay_duration, b.a.a(((v0_12 + v2_10) * 31), this.match_rule_reply_url, 31), 31)) * int v1), 31);
        String v2_18 = this.replayContent;
        if (v2_18 != null) {
            v3 = v2_18.hashCode();
        }
        return (this.record_time.hashCode() + ((v0_18 + v3) * 31));
    }

    public final void setAction(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.action = p2;
        return;
    }

    public final void setActionType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.actionType = p2;
        return;
    }

    public final void setMatch_rule_replay_duration(int p1)
    {
        this.match_rule_replay_duration = p1;
        return;
    }

    public final void setMatch_rule_reply_id(String p1)
    {
        this.match_rule_reply_id = p1;
        return;
    }

    public final void setMatch_rule_reply_url(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.match_rule_reply_url = p2;
        return;
    }

    public final void setMatch_rule_result_id(String p1)
    {
        this.match_rule_result_id = p1;
        return;
    }

    public final void setMsg(String p1)
    {
        this.msg = p1;
        return;
    }

    public final void setNickname(String p1)
    {
        this.nickname = p1;
        return;
    }

    public final void setPlayState(boolean p1)
    {
        this.playState = p1;
        return;
    }

    public final void setReplayInterval(int p1)
    {
        this.replayInterval = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.id;
        long v2 = this.taskId;
        String v4 = this.action;
        String v5 = this.actionType;
        String v6 = this.nickname;
        String v7 = this.msg;
        String v8 = this.uid;
        String v9 = this.match_rule_result_id;
        String v10 = this.match_rule_reply_id;
        String v11 = this.match_rule_reply_url;
        int v12 = this.match_rule_replay_duration;
        boolean v13 = this.playState;
        int v14 = this.replayInterval;
        String v15_0 = this.replayContent;
        java.util.Date v17_1 = this.record_time;
        String v0_3 = new StringBuilder();
        String v16 = v15_0;
        v0_3.append("MatchingRuleRecordEntity(id=");
        v0_3.append(v1_0);
        v0_3.append(", taskId=");
        v0_3.append(v2);
        v0_3.append(", action=");
        v0_3.append(v4);
        v0_3.append(", actionType=");
        v0_3.append(v5);
        v0_3.append(", nickname=");
        v0_3.append(v6);
        v0_3.append(", msg=");
        v0_3.append(v7);
        v0_3.append(", uid=");
        v0_3.append(v8);
        v0_3.append(", match_rule_result_id=");
        v0_3.append(v9);
        v0_3.append(", match_rule_reply_id=");
        v0_3.append(v10);
        v0_3.append(", match_rule_reply_url=");
        v0_3.append(v11);
        v0_3.append(", match_rule_replay_duration=");
        v0_3.append(v12);
        v0_3.append(", playState=");
        v0_3.append(v13);
        v0_3.append(", replayInterval=");
        v0_3.append(v14);
        v0_3.append(", replayContent=");
        v0_3.append(v16);
        v0_3.append(", record_time=");
        v0_3.append(v17_1);
        v0_3.append(")");
        return v0_3.toString();
    }
}
