package com.yunke.home.model.request;
public final class AddTaskRequest {
    private final java.util.List audio;
    private final int audioSourceType;
    private final java.util.List backVideo;
    private final Integer baiduRoomId;
    private final Integer countDown;
    private int duration;
    private final String end;
    private final long endTimestamp;
    private final int forceStartTask;
    private final int frameProportion;
    private final java.util.List frontVideo;
    private final String humanRoomId;
    private final String humanType;
    private final int liveRadio;
    private final java.util.List materialKeywords;
    private final java.util.List musicAudio;
    private final String name;
    private final String platform;
    private final String portrait;
    private final java.util.List productKeywords;
    private final java.util.List productMaterials;
    private final java.util.List productTimes;
    private final java.util.List replyRules;
    private final String start;
    private final long startTimestamp;
    private final com.yunke.api.live.model.Streamer streamer;
    private final com.yunke.api.live.model.TaskDialog taskDialog;
    private final com.yunke.api.live.model.TaskPictureInPicture taskPictureInPicture;
    private final java.util.List taskSceneDetails;
    private final String tiktokRoomId;
    private final int timeFollow;
    private int timerTask;
    private final String title;
    private final int type;
    private final String yunkeRoomId;

    public AddTaskRequest(String p2, String p3, String p4, String p5, String p6, long p7, long p9, int p11, int p12, int p13, String p14, String p15, int p16, Integer p17, int p18, java.util.List p19, java.util.List p20, java.util.List p21, java.util.List p22, com.yunke.api.live.model.TaskPictureInPicture p23, int p24, java.util.List p25, java.util.List p26, com.yunke.api.live.model.TaskDialog p27, java.util.List p28, java.util.List p29, java.util.List p30, com.yunke.api.live.model.Streamer p31, java.util.List p32, int p33, Integer p34, String p35, String p36, String p37, int p38)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "start");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "end");
        this.platform = p2;
        this.portrait = p3;
        this.title = p4;
        this.start = p5;
        this.end = p6;
        this.startTimestamp = p7;
        this.endTimestamp = p9;
        this.duration = p11;
        this.liveRadio = p12;
        this.type = p13;
        this.name = p14;
        this.tiktokRoomId = p15;
        this.timeFollow = p16;
        this.countDown = p17;
        this.audioSourceType = p18;
        this.backVideo = p19;
        this.frontVideo = p20;
        this.audio = p21;
        this.musicAudio = p22;
        this.taskPictureInPicture = p23;
        this.forceStartTask = p24;
        this.replyRules = p25;
        this.taskSceneDetails = p26;
        this.taskDialog = p27;
        this.productKeywords = p28;
        this.productTimes = p29;
        this.productMaterials = p30;
        this.streamer = p31;
        this.materialKeywords = p32;
        this.frameProportion = p33;
        this.baiduRoomId = p34;
        this.yunkeRoomId = p35;
        this.humanType = p36;
        this.humanRoomId = p37;
        this.timerTask = p38;
        return;
    }

    public synthetic AddTaskRequest(String p42, String p43, String p44, String p45, String p46, long p47, long p49, int p51, int p52, int p53, String p54, String p55, int p56, Integer p57, int p58, java.util.List p59, java.util.List p60, java.util.List p61, java.util.List p62, com.yunke.api.live.model.TaskPictureInPicture p63, int p64, java.util.List p65, java.util.List p66, com.yunke.api.live.model.TaskDialog p67, java.util.List p68, java.util.List p69, java.util.List p70, com.yunke.api.live.model.Streamer p71, java.util.List p72, int p73, Integer p74, String p75, String p76, String p77, int p78, int p79, int p80, kotlin.jvm.internal.DefaultConstructorMarker p81)
    {
        int v14;
        if ((p79 & 256) == 0) {
            v14 = p52;
        } else {
            v14 = 0;
        }
        int v15;
        if ((p79 & 512) == 0) {
            v15 = p53;
        } else {
            v15 = 1;
        }
        int v20;
        if ((p79 & 16384) == 0) {
            v20 = p58;
        } else {
            v20 = 1;
        }
        java.util.List v21;
        if ((32768 & p79) == 0) {
            v21 = p59;
        } else {
            v21 = 0;
        }
        java.util.List v22;
        if ((65536 & p79) == 0) {
            v22 = p60;
        } else {
            v22 = 0;
        }
        java.util.List v23;
        if ((131072 & p79) == 0) {
            v23 = p61;
        } else {
            v23 = 0;
        }
        java.util.List v24;
        if ((262144 & p79) == 0) {
            v24 = p62;
        } else {
            v24 = 0;
        }
        int v26;
        if ((1048576 & p79) == 0) {
            v26 = p64;
        } else {
            v26 = 1;
        }
        com.yunke.api.live.model.Streamer v33;
        if ((134217728 & p79) == 0) {
            v33 = p71;
        } else {
            v33 = 0;
        }
        java.util.List v34;
        if ((268435456 & p79) == 0) {
            v34 = p72;
        } else {
            v34 = 0;
        }
        int v35;
        if ((536870912 & p79) == 0) {
            v35 = p73;
        } else {
            v35 = 1;
        }
        Integer v36;
        if ((1073741824 & p79) == 0) {
            v36 = p74;
        } else {
            v36 = 0;
        }
        String v37;
        if ((p79 & -2147483648) == 0) {
            v37 = p75;
        } else {
            v37 = 0;
        }
        String v38;
        if ((p80 & 1) == 0) {
            v38 = p76;
        } else {
            v38 = 0;
        }
        String v39;
        if ((p80 & 2) == 0) {
            v39 = p77;
        } else {
            v39 = 0;
        }
        int v40;
        if ((p80 & 4) == 0) {
            v40 = p78;
        } else {
            v40 = 0;
        }
        this(p42, p43, p44, p45, p46, p47, p49, p51, v14, v15, p54, p55, p56, p57, v20, v21, v22, v23, v24, p63, v26, p65, p66, p67, p68, p69, p70, v33, v34, v35, v36, v37, v38, v39, v40);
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

    public final java.util.List getBackVideo()
    {
        return this.backVideo;
    }

    public final Integer getBaiduRoomId()
    {
        return this.baiduRoomId;
    }

    public final Integer getCountDown()
    {
        return this.countDown;
    }

    public final int getDuration()
    {
        return this.duration;
    }

    public final String getEnd()
    {
        return this.end;
    }

    public final long getEndTimestamp()
    {
        return this.endTimestamp;
    }

    public final int getForceStartTask()
    {
        return this.forceStartTask;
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

    public final java.util.List getReplyRules()
    {
        return this.replyRules;
    }

    public final String getStart()
    {
        return this.start;
    }

    public final long getStartTimestamp()
    {
        return this.startTimestamp;
    }

    public final com.yunke.api.live.model.Streamer getStreamer()
    {
        return this.streamer;
    }

    public final com.yunke.api.live.model.TaskDialog getTaskDialog()
    {
        return this.taskDialog;
    }

    public final com.yunke.api.live.model.TaskPictureInPicture getTaskPictureInPicture()
    {
        return this.taskPictureInPicture;
    }

    public final java.util.List getTaskSceneDetails()
    {
        return this.taskSceneDetails;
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

    public final void setDuration(int p1)
    {
        this.duration = p1;
        return;
    }

    public final void setTimerTask(int p1)
    {
        this.timerTask = p1;
        return;
    }
}
