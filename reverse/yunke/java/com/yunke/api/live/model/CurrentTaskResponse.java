package com.yunke.api.live.model;
public final class CurrentTaskResponse {
    private final java.util.List audio;
    private final int audioSourceType;
    private final int autoStart;
    private final java.util.List backVideo;
    private final Integer countDown;
    private final String createTime;
    private int duration;
    private String end;
    private final com.yunke.api.live.model.ExecuteJob executeJob;
    private final int frameProportion;
    private final java.util.List frontVideo;
    private String humanRoomId;
    private String humanType;
    private final String id;
    private final int isLocalTask;
    private final int liveRadio;
    private final java.util.List materialKeywords;
    private final java.util.List musicAudio;
    private final String name;
    private final String platform;
    private final String portrait;
    private final java.util.List productKeywords;
    private final java.util.List productMaterials;
    private final java.util.List productTimes;
    private final Integer recordingVolume;
    private final java.util.List replyRules;
    private final com.yunke.api.live.model.RoomInfo room;
    private String start;
    private int status;
    private final com.yunke.api.live.model.Streamer streamer;
    private final com.yunke.api.live.model.TaskAgent taskAgent;
    private final com.yunke.api.live.model.TaskDialog taskDialog;
    private final long taskNumber;
    private final com.yunke.api.live.model.TaskPictureInPicture taskPictureInPicture;
    private final java.util.List taskSceneDetail;
    private final java.util.List taskSceneDetails;
    private final String taskType;
    private final String tiktokRoomId;
    private final int timeFollow;
    private final int timerTask;
    private final String title;
    private int type;
    private final String yunkeRoomId;

    public CurrentTaskResponse(String p2, long p3, String p5, String p6, String p7, String p8, String p9, String p10, int p11, int p12, int p13, int p14, int p15, String p16, String p17, int p18, Integer p19, com.yunke.api.live.model.Streamer p20, int p21, int p22, java.util.List p23, java.util.List p24, java.util.List p25, java.util.List p26, com.yunke.api.live.model.TaskPictureInPicture p27, java.util.List p28, java.util.List p29, java.util.List p30, com.yunke.api.live.model.TaskDialog p31, java.util.List p32, java.util.List p33, java.util.List p34, com.yunke.api.live.model.TaskAgent p35, com.yunke.api.live.model.ExecuteJob p36, java.util.List p37, String p38, Integer p39, int p40, String p41, com.yunke.api.live.model.RoomInfo p42, int p43, String p44, String p45)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "platform");
        this.taskType = p2;
        this.taskNumber = p3;
        this.id = p5;
        this.platform = p6;
        this.portrait = p7;
        this.title = p8;
        this.start = p9;
        this.end = p10;
        this.duration = p11;
        this.liveRadio = p12;
        this.autoStart = p13;
        this.type = p14;
        this.status = p15;
        this.name = p16;
        this.tiktokRoomId = p17;
        this.timeFollow = p18;
        this.countDown = p19;
        this.streamer = p20;
        this.audioSourceType = p21;
        this.isLocalTask = p22;
        this.backVideo = p23;
        this.frontVideo = p24;
        this.audio = p25;
        this.musicAudio = p26;
        this.taskPictureInPicture = p27;
        this.replyRules = p28;
        this.taskSceneDetail = p29;
        this.taskSceneDetails = p30;
        this.taskDialog = p31;
        this.productKeywords = p32;
        this.productTimes = p33;
        this.productMaterials = p34;
        this.taskAgent = p35;
        this.executeJob = p36;
        this.materialKeywords = p37;
        this.createTime = p38;
        this.recordingVolume = p39;
        this.frameProportion = p40;
        this.yunkeRoomId = p41;
        this.room = p42;
        this.timerTask = p43;
        this.humanType = p44;
        this.humanRoomId = p45;
        return;
    }

    public synthetic CurrentTaskResponse(String p49, long p50, String p52, String p53, String p54, String p55, String p56, String p57, int p58, int p59, int p60, int p61, int p62, String p63, String p64, int p65, Integer p66, com.yunke.api.live.model.Streamer p67, int p68, int p69, java.util.List p70, java.util.List p71, java.util.List p72, java.util.List p73, com.yunke.api.live.model.TaskPictureInPicture p74, java.util.List p75, java.util.List p76, java.util.List p77, com.yunke.api.live.model.TaskDialog p78, java.util.List p79, java.util.List p80, java.util.List p81, com.yunke.api.live.model.TaskAgent p82, com.yunke.api.live.model.ExecuteJob p83, java.util.List p84, String p85, Integer p86, int p87, String p88, com.yunke.api.live.model.RoomInfo p89, int p90, String p91, String p92, int p93, int p94, kotlin.jvm.internal.DefaultConstructorMarker p95)
    {
        String v4;
        if ((p93 & 1) == 0) {
            v4 = p49;
        } else {
            v4 = "live";
        }
        int v14;
        if ((p93 & 512) == 0) {
            v14 = p59;
        } else {
            v14 = 0;
        }
        int v15;
        if ((p93 & 1024) == 0) {
            v15 = p60;
        } else {
            v15 = 0;
        }
        int v16;
        if ((p93 & 2048) == 0) {
            v16 = p61;
        } else {
            v16 = 1;
        }
        int v23;
        if ((262144 & p93) == 0) {
            v23 = p68;
        } else {
            v23 = 1;
        }
        int v24;
        if ((524288 & p93) == 0) {
            v24 = p69;
        } else {
            v24 = 0;
        }
        java.util.List v25;
        if ((1048576 & p93) == 0) {
            v25 = p70;
        } else {
            v25 = 0;
        }
        java.util.List v26;
        if ((2097152 & p93) == 0) {
            v26 = p71;
        } else {
            v26 = 0;
        }
        java.util.List v27;
        if ((4194304 & p93) == 0) {
            v27 = p72;
        } else {
            v27 = 0;
        }
        java.util.List v28;
        if ((p93 & 8388608) == 0) {
            v28 = p73;
        } else {
            v28 = 0;
        }
        com.yunke.api.live.model.TaskAgent v37;
        if ((p94 & 1) == 0) {
            v37 = p82;
        } else {
            v37 = 0;
        }
        com.yunke.api.live.model.ExecuteJob v38;
        if ((p94 & 2) == 0) {
            v38 = p83;
        } else {
            v38 = 0;
        }
        java.util.List v39;
        if ((p94 & 4) == 0) {
            v39 = p84;
        } else {
            v39 = 0;
        }
        String v40;
        if ((p94 & 8) == 0) {
            v40 = p85;
        } else {
            v40 = 0;
        }
        Integer v41;
        if ((p94 & 16) == 0) {
            v41 = p86;
        } else {
            v41 = 0;
        }
        int v42;
        if ((p94 & 32) == 0) {
            v42 = p87;
        } else {
            v42 = 1;
        }
        String v43;
        if ((p94 & 64) == 0) {
            v43 = p88;
        } else {
            v43 = 0;
        }
        com.yunke.api.live.model.RoomInfo v44;
        if ((p94 & 128) == 0) {
            v44 = p89;
        } else {
            v44 = 0;
        }
        int v45;
        if ((p94 & 256) == 0) {
            v45 = p90;
        } else {
            v45 = 0;
        }
        String v46;
        if ((p94 & 512) == 0) {
            v46 = p91;
        } else {
            v46 = 0;
        }
        String v9;
        Integer v21;
        java.util.List v30;
        String v19;
        com.yunke.api.live.model.CurrentTaskResponse v3_0;
        String v11;
        long v5_0;
        String v8;
        java.util.List v32;
        String v10;
        int v13;
        String v18;
        java.util.List v34;
        int v17;
        com.yunke.api.live.model.TaskPictureInPicture v29;
        String v12;
        String v47;
        java.util.List v31;
        java.util.List v35;
        com.yunke.api.live.model.TaskDialog v33;
        int v20;
        java.util.List v36;
        String v7;
        com.yunke.api.live.model.Streamer v22;
        if ((p94 & 1024) == 0) {
            v47 = p92;
            v3_0 = this;
            v5_0 = p50;
            v7 = p52;
            v8 = p53;
            v9 = p54;
            v10 = p55;
            v11 = p56;
            v12 = p57;
            v13 = p58;
            v17 = p62;
            v18 = p63;
            v19 = p64;
            v20 = p65;
            v21 = p66;
            v22 = p67;
            v29 = p74;
            v30 = p75;
            v31 = p76;
            v32 = p77;
            v33 = p78;
            v34 = p79;
            v35 = p80;
            v36 = p81;
        } else {
            v47 = 0;
            v3_0 = this;
            v7 = p52;
            v8 = p53;
            v9 = p54;
            v10 = p55;
            v11 = p56;
            v12 = p57;
            v13 = p58;
            v17 = p62;
            v18 = p63;
            v19 = p64;
            v20 = p65;
            v21 = p66;
            v22 = p67;
            v29 = p74;
            v30 = p75;
            v31 = p76;
            v32 = p77;
            v33 = p78;
            v34 = p79;
            v35 = p80;
            v36 = p81;
            v5_0 = p50;
        }
        v3_0(v4, v5_0, v7, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41, v42, v43, v44, v45, v46, v47);
        return;
    }

    public final java.util.List getAudio()
    {
        return this.audio;
    }

    public final int getAudioSourceType()
    {
        return this.audioSourceType;
    }

    public final int getAutoStart()
    {
        return this.autoStart;
    }

    public final java.util.List getBackVideo()
    {
        return this.backVideo;
    }

    public final Integer getCountDown()
    {
        return this.countDown;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final int getDuration()
    {
        return this.duration;
    }

    public final String getEnd()
    {
        return this.end;
    }

    public final long getEndTime()
    {
        long v0 = 0;
        try {
            java.util.Date v3_2 = com.yunke.api.live.model.TaskInfo.Companion.getDateFormat().parse(this.end);
        } catch (Exception) {
            return v0;
        }
        if (v3_2 == null) {
            return v0;
        } else {
            v0 = v3_2.getTime();
            return v0;
        }
    }

    public final com.yunke.api.live.model.ExecuteJob getExecuteJob()
    {
        return this.executeJob;
    }

    public final int getFrameProportion()
    {
        return this.frameProportion;
    }

    public final java.util.List getFrontVideo()
    {
        return this.frontVideo;
    }

    public final String getHumanRoomId()
    {
        return this.humanRoomId;
    }

    public final String getHumanType()
    {
        return this.humanType;
    }

    public final String getId()
    {
        return this.id;
    }

    public final int getLiveRadio()
    {
        return this.liveRadio;
    }

    public final java.util.List getMaterialKeywords()
    {
        return this.materialKeywords;
    }

    public final java.util.List getMusicAudio()
    {
        return this.musicAudio;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final String getPortrait()
    {
        return this.portrait;
    }

    public final java.util.List getProductKeywords()
    {
        return this.productKeywords;
    }

    public final java.util.List getProductMaterials()
    {
        return this.productMaterials;
    }

    public final java.util.List getProductTimes()
    {
        return this.productTimes;
    }

    public final String getRealTaskType()
    {
        int v0_1;
        int v0_0 = this.executeJob;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.getExecuteType();
        }
        if (v0_1 == 0) {
            return this.taskType;
        } else {
            return this.executeJob.getExecuteType();
        }
    }

    public final Integer getRecordingVolume()
    {
        return this.recordingVolume;
    }

    public final java.util.List getReplyRules()
    {
        return this.replyRules;
    }

    public final com.yunke.api.live.model.RoomInfo getRoom()
    {
        return this.room;
    }

    public final String getStart()
    {
        return this.start;
    }

    public final long getStartTime()
    {
        if (this.start != null) {
            try {
                java.util.Date v3_2 = com.yunke.api.live.model.TaskInfo.Companion.getDateFormat().parse(this.start);
            } catch (Exception) {
                return 0;
            }
            if (v3_2 == null) {
                return 0;
            } else {
                return v3_2.getTime();
            }
        } else {
            return 0;
        }
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final com.yunke.api.live.model.Streamer getStreamer()
    {
        return this.streamer;
    }

    public final com.yunke.api.live.model.TaskAgent getTaskAgent()
    {
        return this.taskAgent;
    }

    public final com.yunke.api.live.model.TaskDialog getTaskDialog()
    {
        return this.taskDialog;
    }

    public final long getTaskNumber()
    {
        return this.taskNumber;
    }

    public final com.yunke.api.live.model.TaskPictureInPicture getTaskPictureInPicture()
    {
        return this.taskPictureInPicture;
    }

    public final java.util.List getTaskSceneDetail()
    {
        return this.taskSceneDetail;
    }

    public final java.util.List getTaskSceneDetails()
    {
        return this.taskSceneDetails;
    }

    public final String getTaskType()
    {
        return this.taskType;
    }

    public final String getTiktokRoomId()
    {
        return this.tiktokRoomId;
    }

    public final int getTimeFollow()
    {
        return this.timeFollow;
    }

    public final int getTimerTask()
    {
        return this.timerTask;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final int getType()
    {
        return this.type;
    }

    public final String getYunkeRoomId()
    {
        return this.yunkeRoomId;
    }

    public final boolean isLiveTask()
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskType, "live")) {
            boolean v0_1;
            boolean v0_4 = this.executeJob;
            String v1_1 = 0;
            if (!v0_4) {
                v0_1 = 0;
            } else {
                v0_1 = v0_4.getExecuteType();
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_1, "reply")) {
                int v3_1 = this.executeJob;
                if (v3_1 != 0) {
                    v1_1 = v3_1.getExecuteType();
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_1, "grab")) {
                    return 1;
                }
            }
        }
        return 0;
    }

    public final int isLocalTask()
    {
        return this.isLocalTask;
    }

    public final void setDuration(int p1)
    {
        this.duration = p1;
        return;
    }

    public final void setEnd(String p1)
    {
        this.end = p1;
        return;
    }

    public final void setHumanRoomId(String p1)
    {
        this.humanRoomId = p1;
        return;
    }

    public final void setHumanType(String p1)
    {
        this.humanType = p1;
        return;
    }

    public final void setStart(String p1)
    {
        this.start = p1;
        return;
    }

    public final void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }
}
