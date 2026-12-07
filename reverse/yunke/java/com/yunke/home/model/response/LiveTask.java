package com.yunke.home.model.response;
public final class LiveTask implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private java.util.List audioGroups;
    private boolean createByUser;
    private int downloadProgress;
    private final double duration;
    private final String end;
    private final String id;
    private final String name;
    private final String platform;
    private String portrait;
    private final String start;
    private final int status;
    private long task_id;
    private String tiktokRoomId;
    private String title;
    private final int type;
    private java.util.List videoGroups;

    static LiveTask()
    {
        com.yunke.home.model.response.LiveTask.CREATOR = new com.yunke.home.model.response.LiveTask$Creator();
        return;
    }

    public LiveTask(String p2, int p3, String p4, String p5, String p6, String p7, double p8, int p10, int p11, long p12, String p14, java.util.List p15, java.util.List p16, String p17, String p18, boolean p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "start");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "end");
        this.id = p2;
        this.type = p3;
        this.platform = p4;
        this.name = p5;
        this.start = p6;
        this.end = p7;
        this.duration = p8;
        this.status = p10;
        this.downloadProgress = p11;
        this.task_id = p12;
        this.tiktokRoomId = p14;
        this.videoGroups = p15;
        this.audioGroups = p16;
        this.title = p17;
        this.portrait = p18;
        this.createByUser = p19;
        return;
    }

    public synthetic LiveTask(String p23, int p24, String p25, String p26, String p27, String p28, double p29, int p31, int p32, long p33, String p35, java.util.List p36, java.util.List p37, String p38, String p39, boolean p40, int p41, kotlin.jvm.internal.DefaultConstructorMarker p42)
    {
        int v13;
        if ((p41 & 256) == 0) {
            v13 = p32;
        } else {
            v13 = 0;
        }
        java.util.List v17;
        if ((p41 & 2048) == 0) {
            v17 = p36;
        } else {
            v17 = 0;
        }
        java.util.List v18;
        if ((p41 & 4096) == 0) {
            v18 = p37;
        } else {
            v18 = 0;
        }
        String v19;
        if ((p41 & 8192) == 0) {
            v19 = p38;
        } else {
            v19 = 0;
        }
        String v20;
        if ((p41 & 16384) == 0) {
            v20 = p39;
        } else {
            v20 = 0;
        }
        boolean v21;
        if ((p41 & 32768) == 0) {
            v21 = p40;
        } else {
            v21 = 0;
        }
        this(p23, p24, p25, p26, p27, p28, p29, p31, v13, p33, p35, v17, v18, v19, v20, v21);
        return;
    }

    public static synthetic com.yunke.home.model.response.LiveTask copy$default(com.yunke.home.model.response.LiveTask p17, String p18, int p19, String p20, String p21, String p22, String p23, double p24, int p26, int p27, long p28, String p30, java.util.List p31, java.util.List p32, String p33, String p34, boolean p35, int p36, Object p37)
    {
        String v2_1;
        if ((p36 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        int v3_1;
        if ((p36 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.type;
        }
        String v4_1;
        if ((p36 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.platform;
        }
        String v5_1;
        if ((p36 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.name;
        }
        String v6_1;
        if ((p36 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.start;
        }
        String v7_1;
        if ((p36 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.end;
        }
        double v8_1;
        if ((p36 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.duration;
        }
        int v10_1;
        if ((p36 & 128) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.status;
        }
        int v11_1;
        if ((p36 & 256) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.downloadProgress;
        }
        long v12_1;
        if ((p36 & 512) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.task_id;
        }
        String v14_1;
        if ((p36 & 1024) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.tiktokRoomId;
        }
        java.util.List v15_1;
        if ((p36 & 2048) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.videoGroups;
        }
        String v2_3;
        if ((p36 & 4096) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.audioGroups;
        }
        String v2_5;
        if ((p36 & 8192) == 0) {
            v2_5 = p33;
        } else {
            v2_5 = p17.title;
        }
        String v2_7;
        if ((p36 & 16384) == 0) {
            v2_7 = p34;
        } else {
            v2_7 = p17.portrait;
        }
        boolean v36_1;
        if ((p36 & 32768) == 0) {
            v36_1 = p35;
        } else {
            v36_1 = p17.createByUser;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v10_1, v11_1, v12_1, v14_1, v15_1, v2_3, v2_5, v2_7, v36_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final long component10()
    {
        return this.task_id;
    }

    public final String component11()
    {
        return this.tiktokRoomId;
    }

    public final java.util.List component12()
    {
        return this.videoGroups;
    }

    public final java.util.List component13()
    {
        return this.audioGroups;
    }

    public final String component14()
    {
        return this.title;
    }

    public final String component15()
    {
        return this.portrait;
    }

    public final boolean component16()
    {
        return this.createByUser;
    }

    public final int component2()
    {
        return this.type;
    }

    public final String component3()
    {
        return this.platform;
    }

    public final String component4()
    {
        return this.name;
    }

    public final String component5()
    {
        return this.start;
    }

    public final String component6()
    {
        return this.end;
    }

    public final double component7()
    {
        return this.duration;
    }

    public final int component8()
    {
        return this.status;
    }

    public final int component9()
    {
        return this.downloadProgress;
    }

    public final com.yunke.home.model.response.LiveTask copy(String p21, int p22, String p23, String p24, String p25, String p26, double p27, int p29, int p30, long p31, String p33, java.util.List p34, java.util.List p35, String p36, String p37, boolean p38)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "start");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "end");
        return new com.yunke.home.model.response.LiveTask(p21, p22, p23, p24, p25, p26, p27, p29, p30, p31, p33, p34, p35, p36, p37, p38);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.response.LiveTask)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.response.LiveTask) p8).id)) {
                    if (this.type == ((com.yunke.home.model.response.LiveTask) p8).type) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.home.model.response.LiveTask) p8).platform)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.response.LiveTask) p8).name)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.start, ((com.yunke.home.model.response.LiveTask) p8).start)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.end, ((com.yunke.home.model.response.LiveTask) p8).end)) {
                                        if (Double.compare(this.duration, ((com.yunke.home.model.response.LiveTask) p8).duration) == 0) {
                                            if (this.status == ((com.yunke.home.model.response.LiveTask) p8).status) {
                                                if (this.downloadProgress == ((com.yunke.home.model.response.LiveTask) p8).downloadProgress) {
                                                    if (this.task_id == ((com.yunke.home.model.response.LiveTask) p8).task_id) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.tiktokRoomId, ((com.yunke.home.model.response.LiveTask) p8).tiktokRoomId)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.videoGroups, ((com.yunke.home.model.response.LiveTask) p8).videoGroups)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.audioGroups, ((com.yunke.home.model.response.LiveTask) p8).audioGroups)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.home.model.response.LiveTask) p8).title)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.portrait, ((com.yunke.home.model.response.LiveTask) p8).portrait)) {
                                                                            if (this.createByUser == ((com.yunke.home.model.response.LiveTask) p8).createByUser) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final java.util.List getAudioGroups()
    {
        return this.audioGroups;
    }

    public final boolean getCreateByUser()
    {
        return this.createByUser;
    }

    public final int getDownloadProgress()
    {
        return this.downloadProgress;
    }

    public final double getDuration()
    {
        return this.duration;
    }

    public final String getEnd()
    {
        return this.end;
    }

    public final String getId()
    {
        return this.id;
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

    public final String getStart()
    {
        return this.start;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final long getTask_id()
    {
        return this.task_id;
    }

    public final String getTiktokRoomId()
    {
        return this.tiktokRoomId;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final int getType()
    {
        return this.type;
    }

    public final java.util.List getVideoGroups()
    {
        return this.videoGroups;
    }

    public int hashCode()
    {
        String v1_17;
        int v0_18 = (((((((((((((((((((this.id.hashCode() * 31) + Integer.hashCode(this.type)) * 31) + this.platform.hashCode()) * 31) + this.name.hashCode()) * 31) + this.start.hashCode()) * 31) + this.end.hashCode()) * 31) + Double.hashCode(this.duration)) * 31) + Integer.hashCode(this.status)) * 31) + Integer.hashCode(this.downloadProgress)) * 31) + Long.hashCode(this.task_id)) * 31);
        String v1_16 = this.tiktokRoomId;
        int v2 = 0;
        if (v1_16 != null) {
            v1_17 = v1_16.hashCode();
        } else {
            v1_17 = 0;
        }
        String v1_20;
        int v0_20 = ((v0_18 + v1_17) * 31);
        String v1_18 = this.videoGroups;
        if (v1_18 != null) {
            v1_20 = v1_18.hashCode();
        } else {
            v1_20 = 0;
        }
        String v1_22;
        int v0_22 = ((v0_20 + v1_20) * 31);
        String v1_21 = this.audioGroups;
        if (v1_21 != null) {
            v1_22 = v1_21.hashCode();
        } else {
            v1_22 = 0;
        }
        String v1_24;
        int v0_25 = ((v0_22 + v1_22) * 31);
        String v1_23 = this.title;
        if (v1_23 != null) {
            v1_24 = v1_23.hashCode();
        } else {
            v1_24 = 0;
        }
        int v0_27 = ((v0_25 + v1_24) * 31);
        String v1_25 = this.portrait;
        if (v1_25 != null) {
            v2 = v1_25.hashCode();
        }
        return (((v0_27 + v2) * 31) + Boolean.hashCode(this.createByUser));
    }

    public final void setAudioGroups(java.util.List p1)
    {
        this.audioGroups = p1;
        return;
    }

    public final void setCreateByUser(boolean p1)
    {
        this.createByUser = p1;
        return;
    }

    public final void setDownloadProgress(int p1)
    {
        this.downloadProgress = p1;
        return;
    }

    public final void setPortrait(String p1)
    {
        this.portrait = p1;
        return;
    }

    public final void setTask_id(long p1)
    {
        this.task_id = p1;
        return;
    }

    public final void setTiktokRoomId(String p1)
    {
        this.tiktokRoomId = p1;
        return;
    }

    public final void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public final void setVideoGroups(java.util.List p1)
    {
        this.videoGroups = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.id;
        int v2 = this.type;
        String v3 = this.platform;
        String v4 = this.name;
        String v5 = this.start;
        String v6 = this.end;
        double v7 = this.duration;
        int v9 = this.status;
        int v10 = this.downloadProgress;
        long v11 = this.task_id;
        String v13 = this.tiktokRoomId;
        java.util.List v14 = this.videoGroups;
        java.util.List v16 = this.audioGroups;
        String v17 = this.title;
        String v15_2 = this.portrait;
        boolean v19_1 = this.createByUser;
        String v0_3 = new StringBuilder();
        String v18 = v15_2;
        v0_3.append("LiveTask(id=");
        v0_3.append(v1_0);
        v0_3.append(", type=");
        v0_3.append(v2);
        v0_3.append(", platform=");
        v0_3.append(v3);
        v0_3.append(", name=");
        v0_3.append(v4);
        v0_3.append(", start=");
        v0_3.append(v5);
        v0_3.append(", end=");
        v0_3.append(v6);
        v0_3.append(", duration=");
        v0_3.append(v7);
        v0_3.append(", status=");
        v0_3.append(v9);
        v0_3.append(", downloadProgress=");
        v0_3.append(v10);
        v0_3.append(", task_id=");
        v0_3.append(v11);
        v0_3.append(", tiktokRoomId=");
        v0_3.append(v13);
        v0_3.append(", videoGroups=");
        v0_3.append(v14);
        v0_3.append(", audioGroups=");
        v0_3.append(v16);
        v0_3.append(", title=");
        v0_3.append(v17);
        v0_3.append(", portrait=");
        v0_3.append(v18);
        v0_3.append(", createByUser=");
        v0_3.append(v19_1);
        v0_3.append(")");
        return v0_3.toString();
    }

    public void writeToParcel(android.os.Parcel p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "out");
        p5.writeString(this.id);
        p5.writeInt(this.type);
        p5.writeString(this.platform);
        p5.writeString(this.name);
        p5.writeString(this.start);
        p5.writeString(this.end);
        p5.writeDouble(this.duration);
        p5.writeInt(this.status);
        p5.writeInt(this.downloadProgress);
        p5.writeLong(this.task_id);
        p5.writeString(this.tiktokRoomId);
        java.util.Iterator v0_9 = this.videoGroups;
        if (v0_9 != null) {
            p5.writeInt(1);
            p5.writeInt(v0_9.size());
            java.util.Iterator v0_10 = v0_9.iterator();
            while (v0_10.hasNext()) {
                ((com.yunke.home.model.response.VideoLibrary) v0_10.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_12 = this.audioGroups;
        if (v0_12 != null) {
            p5.writeInt(1);
            p5.writeInt(v0_12.size());
            java.util.Iterator v0_13 = v0_12.iterator();
            while (v0_13.hasNext()) {
                ((com.yunke.home.model.response.AudioLibrary) v0_13.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeString(this.title);
        p5.writeString(this.portrait);
        p5.writeInt(this.createByUser);
        return;
    }
}
