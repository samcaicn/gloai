package com.yunke.home.model.db.table;
public final class PasterMaterialEntity implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private int changeId;
    private java.util.Date createTime;
    private String endShowFileName;
    private String endShowFilePath;
    private String fileBgName;
    private String fileBgPath;
    private String fileContentJson;
    private String fileContentName;
    private String fileContentPath;
    private String fileName;
    private String filePath;
    private long groupId;
    private long id;
    private String materialJson;
    private int materialPasterCount;
    private int order;
    private String pasterName;
    private java.util.Date updateTime;

    static PasterMaterialEntity()
    {
        com.yunke.home.model.db.table.PasterMaterialEntity.CREATOR = new com.yunke.home.model.db.table.PasterMaterialEntity$Creator();
        return;
    }

    public PasterMaterialEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 262143, 0);
        return;
    }

    public PasterMaterialEntity(long p13, long p15, String p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, java.util.Date p27, java.util.Date p28, int p29, String p30, int p31, int p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "pasterName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "endShowFilePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "endShowFileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "filePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "fileContentName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "fileContentPath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "fileContentJson");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "fileBgName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "fileBgPath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "materialJson");
        this.id = p13;
        this.groupId = p15;
        this.pasterName = p17;
        this.endShowFilePath = p18;
        this.endShowFileName = p19;
        this.fileName = p20;
        this.filePath = p21;
        this.fileContentName = p22;
        this.fileContentPath = p23;
        this.fileContentJson = p24;
        this.fileBgName = p25;
        this.fileBgPath = p26;
        this.createTime = p27;
        this.updateTime = p28;
        this.materialPasterCount = p29;
        this.materialJson = p30;
        this.order = p31;
        this.changeId = p32;
        return;
    }

    public synthetic PasterMaterialEntity(long p20, long p22, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, java.util.Date p34, java.util.Date p35, int p36, String p37, int p38, int p39, int p40, kotlin.jvm.internal.DefaultConstructorMarker p41)
    {
        long v4;
        long v2 = 0;
        if ((p40 & 1) == 0) {
            v4 = p20;
        } else {
            v4 = 0;
        }
        if ((p40 & 2) == 0) {
            v2 = p22;
        }
        int v1_1;
        String v6 = "";
        if ((p40 & 4) == 0) {
            v1_1 = p24;
        } else {
            v1_1 = "";
        }
        String v7_1;
        if ((p40 & 8) == 0) {
            v7_1 = p25;
        } else {
            v7_1 = "";
        }
        String v8_1;
        if ((p40 & 16) == 0) {
            v8_1 = p26;
        } else {
            v8_1 = "";
        }
        String v9_1;
        if ((p40 & 32) == 0) {
            v9_1 = p27;
        } else {
            v9_1 = "";
        }
        String v10_1;
        if ((p40 & 64) == 0) {
            v10_1 = p28;
        } else {
            v10_1 = "";
        }
        String v11_1;
        if ((p40 & 128) == 0) {
            v11_1 = p29;
        } else {
            v11_1 = "";
        }
        String v12_1;
        if ((p40 & 256) == 0) {
            v12_1 = p30;
        } else {
            v12_1 = "";
        }
        String v13_1;
        if ((p40 & 512) == 0) {
            v13_1 = p31;
        } else {
            v13_1 = "";
        }
        String v14_1;
        if ((p40 & 1024) == 0) {
            v14_1 = p32;
        } else {
            v14_1 = "";
        }
        String v15_1;
        if ((p40 & 2048) == 0) {
            v15_1 = p33;
        } else {
            v15_1 = "";
        }
        int v1_3;
        java.util.Date v16 = 0;
        if ((p40 & 4096) == 0) {
            v1_3 = p34;
        } else {
            v1_3 = 0;
        }
        if ((p40 & 8192) == 0) {
            v16 = p35;
        }
        int v1_7;
        if ((p40 & 16384) == 0) {
            v1_7 = p36;
        } else {
            v1_7 = 0;
        }
        if ((p40 & 32768) == 0) {
            v6 = p37;
        }
        int v17_4;
        if ((p40 & 65536) == 0) {
            v17_4 = p38;
        } else {
            v17_4 = 99;
        }
        int v40_1;
        if ((p40 & 131072) == 0) {
            v40_1 = p39;
        } else {
            v40_1 = -1;
        }
        this(v4, v2, v1_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v1_3, v16, v1_7, v6, v17_4, v40_1);
        return;
    }

    public static synthetic com.yunke.home.model.db.table.PasterMaterialEntity copy$default(com.yunke.home.model.db.table.PasterMaterialEntity p19, long p20, long p22, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, java.util.Date p34, java.util.Date p35, int p36, String p37, int p38, int p39, int p40, Object p41)
    {
        int v2_1;
        if ((p40 & 1) == 0) {
            v2_1 = p20;
        } else {
            v2_1 = p19.id;
        }
        long v4_1;
        if ((p40 & 2) == 0) {
            v4_1 = p22;
        } else {
            v4_1 = p19.groupId;
        }
        String v6_1;
        if ((p40 & 4) == 0) {
            v6_1 = p24;
        } else {
            v6_1 = p19.pasterName;
        }
        String v7_1;
        if ((p40 & 8) == 0) {
            v7_1 = p25;
        } else {
            v7_1 = p19.endShowFilePath;
        }
        String v8_1;
        if ((p40 & 16) == 0) {
            v8_1 = p26;
        } else {
            v8_1 = p19.endShowFileName;
        }
        String v9_1;
        if ((p40 & 32) == 0) {
            v9_1 = p27;
        } else {
            v9_1 = p19.fileName;
        }
        String v10_1;
        if ((p40 & 64) == 0) {
            v10_1 = p28;
        } else {
            v10_1 = p19.filePath;
        }
        String v11_1;
        if ((p40 & 128) == 0) {
            v11_1 = p29;
        } else {
            v11_1 = p19.fileContentName;
        }
        String v12_1;
        if ((p40 & 256) == 0) {
            v12_1 = p30;
        } else {
            v12_1 = p19.fileContentPath;
        }
        String v13_1;
        if ((p40 & 512) == 0) {
            v13_1 = p31;
        } else {
            v13_1 = p19.fileContentJson;
        }
        String v14_1;
        if ((p40 & 1024) == 0) {
            v14_1 = p32;
        } else {
            v14_1 = p19.fileBgName;
        }
        String v15_1;
        if ((p40 & 2048) == 0) {
            v15_1 = p33;
        } else {
            v15_1 = p19.fileBgPath;
        }
        int v2_3;
        if ((p40 & 4096) == 0) {
            v2_3 = p34;
        } else {
            v2_3 = p19.createTime;
        }
        java.util.Date v3_1;
        if ((p40 & 8192) == 0) {
            v3_1 = p35;
        } else {
            v3_1 = p19.updateTime;
        }
        int v2_5;
        if ((p40 & 16384) == 0) {
            v2_5 = p36;
        } else {
            v2_5 = p19.materialPasterCount;
        }
        int v1_1;
        if ((p40 & 32768) == 0) {
            v1_1 = p37;
        } else {
            v1_1 = p19.materialJson;
        }
        int v1_2;
        if ((p40 & 65536) == 0) {
            v1_2 = p38;
        } else {
            v1_2 = p19.order;
        }
        int v40_1;
        int v39_1;
        if ((p40 & 131072) == 0) {
            v40_1 = p39;
            v39_1 = v1_2;
        } else {
            v39_1 = v1_2;
            v40_1 = p19.changeId;
        }
        return p19.copy(v2_1, v4_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v3_1, v2_5, v1_1, v39_1, v40_1);
    }

    public final long component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.fileContentJson;
    }

    public final String component11()
    {
        return this.fileBgName;
    }

    public final String component12()
    {
        return this.fileBgPath;
    }

    public final java.util.Date component13()
    {
        return this.createTime;
    }

    public final java.util.Date component14()
    {
        return this.updateTime;
    }

    public final int component15()
    {
        return this.materialPasterCount;
    }

    public final String component16()
    {
        return this.materialJson;
    }

    public final int component17()
    {
        return this.order;
    }

    public final int component18()
    {
        return this.changeId;
    }

    public final long component2()
    {
        return this.groupId;
    }

    public final String component3()
    {
        return this.pasterName;
    }

    public final String component4()
    {
        return this.endShowFilePath;
    }

    public final String component5()
    {
        return this.endShowFileName;
    }

    public final String component6()
    {
        return this.fileName;
    }

    public final String component7()
    {
        return this.filePath;
    }

    public final String component8()
    {
        return this.fileContentName;
    }

    public final String component9()
    {
        return this.fileContentPath;
    }

    public final com.yunke.home.model.db.table.PasterMaterialEntity copy(long p23, long p25, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, String p35, String p36, java.util.Date p37, java.util.Date p38, int p39, String p40, int p41, int p42)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "pasterName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "endShowFilePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "endShowFileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "filePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "fileContentName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "fileContentPath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "fileContentJson");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "fileBgName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "fileBgPath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "materialJson");
        return new com.yunke.home.model.db.table.PasterMaterialEntity(p23, p25, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.db.table.PasterMaterialEntity)) {
                if (this.id == ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).id) {
                    if (this.groupId == ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).groupId) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.pasterName, ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).pasterName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.endShowFilePath, ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).endShowFilePath)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.endShowFileName, ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).endShowFileName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileName, ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).fileName)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.filePath, ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).filePath)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileContentName, ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).fileContentName)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileContentPath, ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).fileContentPath)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileContentJson, ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).fileContentJson)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileBgName, ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).fileBgName)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileBgPath, ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).fileBgPath)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).createTime)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).updateTime)) {
                                                                        if (this.materialPasterCount == ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).materialPasterCount) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialJson, ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).materialJson)) {
                                                                                if (this.order == ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).order) {
                                                                                    if (this.changeId == ((com.yunke.home.model.db.table.PasterMaterialEntity) p8).changeId) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int getChangeId()
    {
        return this.changeId;
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final String getEndShowFileName()
    {
        return this.endShowFileName;
    }

    public final String getEndShowFilePath()
    {
        return this.endShowFilePath;
    }

    public final String getFileBgName()
    {
        return this.fileBgName;
    }

    public final String getFileBgPath()
    {
        return this.fileBgPath;
    }

    public final String getFileContentJson()
    {
        return this.fileContentJson;
    }

    public final String getFileContentName()
    {
        return this.fileContentName;
    }

    public final String getFileContentPath()
    {
        return this.fileContentPath;
    }

    public final String getFileName()
    {
        return this.fileName;
    }

    public final String getFilePath()
    {
        return this.filePath;
    }

    public final long getGroupId()
    {
        return this.groupId;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getMaterialJson()
    {
        return this.materialJson;
    }

    public final int getMaterialPasterCount()
    {
        return this.materialPasterCount;
    }

    public final int getOrder()
    {
        return this.order;
    }

    public final String getPasterName()
    {
        return this.pasterName;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        int v1_22;
        int v0_22 = (((((((((((((((((((((((Long.hashCode(this.id) * 31) + Long.hashCode(this.groupId)) * 31) + this.pasterName.hashCode()) * 31) + this.endShowFilePath.hashCode()) * 31) + this.endShowFileName.hashCode()) * 31) + this.fileName.hashCode()) * 31) + this.filePath.hashCode()) * 31) + this.fileContentName.hashCode()) * 31) + this.fileContentPath.hashCode()) * 31) + this.fileContentJson.hashCode()) * 31) + this.fileBgName.hashCode()) * 31) + this.fileBgPath.hashCode()) * 31);
        int v1_20 = this.createTime;
        int v2 = 0;
        if (v1_20 != 0) {
            v1_22 = v1_20.hashCode();
        } else {
            v1_22 = 0;
        }
        int v0_24 = ((v0_22 + v1_22) * 31);
        int v1_23 = this.updateTime;
        if (v1_23 != 0) {
            v2 = v1_23.hashCode();
        }
        return (((((((((v0_24 + v2) * 31) + Integer.hashCode(this.materialPasterCount)) * 31) + this.materialJson.hashCode()) * 31) + Integer.hashCode(this.order)) * 31) + Integer.hashCode(this.changeId));
    }

    public final void setChangeId(int p1)
    {
        this.changeId = p1;
        return;
    }

    public final void setCreateTime(java.util.Date p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setEndShowFileName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.endShowFileName = p2;
        return;
    }

    public final void setEndShowFilePath(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.endShowFilePath = p2;
        return;
    }

    public final void setFileBgName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.fileBgName = p2;
        return;
    }

    public final void setFileBgPath(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.fileBgPath = p2;
        return;
    }

    public final void setFileContentJson(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.fileContentJson = p2;
        return;
    }

    public final void setFileContentName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.fileContentName = p2;
        return;
    }

    public final void setFileContentPath(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.fileContentPath = p2;
        return;
    }

    public final void setFileName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.fileName = p2;
        return;
    }

    public final void setFilePath(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.filePath = p2;
        return;
    }

    public final void setGroupId(long p1)
    {
        this.groupId = p1;
        return;
    }

    public final void setId(long p1)
    {
        this.id = p1;
        return;
    }

    public final void setMaterialJson(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.materialJson = p2;
        return;
    }

    public final void setMaterialPasterCount(int p1)
    {
        this.materialPasterCount = p1;
        return;
    }

    public final void setOrder(int p1)
    {
        this.order = p1;
        return;
    }

    public final void setPasterName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.pasterName = p2;
        return;
    }

    public final void setUpdateTime(java.util.Date p1)
    {
        this.updateTime = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.id;
        long v3 = this.groupId;
        String v5 = this.pasterName;
        String v6 = this.endShowFilePath;
        String v7 = this.endShowFileName;
        String v8 = this.fileName;
        String v9 = this.filePath;
        String v10 = this.fileContentName;
        String v11 = this.fileContentPath;
        String v12 = this.fileContentJson;
        String v13 = this.fileBgName;
        String v14 = this.fileBgPath;
        java.util.Date v16 = this.createTime;
        java.util.Date v17 = this.updateTime;
        int v18 = this.materialPasterCount;
        String v19 = this.materialJson;
        String v15_4 = this.order;
        int v21_1 = this.changeId;
        String v0_3 = new StringBuilder();
        int v20 = v15_4;
        v0_3.append("PasterMaterialEntity(id=");
        v0_3.append(v1_0);
        v0_3.append(", groupId=");
        v0_3.append(v3);
        v0_3.append(", pasterName=");
        v0_3.append(v5);
        v0_3.append(", endShowFilePath=");
        v0_3.append(v6);
        v0_3.append(", endShowFileName=");
        v0_3.append(v7);
        v0_3.append(", fileName=");
        v0_3.append(v8);
        v0_3.append(", filePath=");
        v0_3.append(v9);
        v0_3.append(", fileContentName=");
        v0_3.append(v10);
        v0_3.append(", fileContentPath=");
        v0_3.append(v11);
        v0_3.append(", fileContentJson=");
        v0_3.append(v12);
        v0_3.append(", fileBgName=");
        v0_3.append(v13);
        v0_3.append(", fileBgPath=");
        v0_3.append(v14);
        v0_3.append(", createTime=");
        v0_3.append(v16);
        v0_3.append(", updateTime=");
        v0_3.append(v17);
        v0_3.append(", materialPasterCount=");
        v0_3.append(v18);
        v0_3.append(", materialJson=");
        v0_3.append(v19);
        v0_3.append(", order=");
        v0_3.append(v20);
        v0_3.append(", changeId=");
        v0_3.append(v21_1);
        v0_3.append(")");
        return v0_3.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeLong(this.id);
        p3.writeLong(this.groupId);
        p3.writeString(this.pasterName);
        p3.writeString(this.endShowFilePath);
        p3.writeString(this.endShowFileName);
        p3.writeString(this.fileName);
        p3.writeString(this.filePath);
        p3.writeString(this.fileContentName);
        p3.writeString(this.fileContentPath);
        p3.writeString(this.fileContentJson);
        p3.writeString(this.fileBgName);
        p3.writeString(this.fileBgPath);
        p3.writeSerializable(this.createTime);
        p3.writeSerializable(this.updateTime);
        p3.writeInt(this.materialPasterCount);
        p3.writeString(this.materialJson);
        p3.writeInt(this.order);
        p3.writeInt(this.changeId);
        return;
    }
}
