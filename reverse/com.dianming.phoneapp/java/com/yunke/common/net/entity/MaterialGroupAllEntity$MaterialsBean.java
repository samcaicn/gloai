package com.yunke.common.net.entity;
public class MaterialGroupAllEntity$MaterialsBean implements java.io.Serializable, x2.b {
    private String content;
    private int end;
    private String fileType;
    private int groupId;
    private int groupType;
    private String id;
    private String imagePath;
    private long intervalTime;
    private String intervalType;
    private String isAutoTran;
    private int isCompanyMaterial;
    private String isEffectiveTime;
    private String isLimitRange;
    private String materialKey;
    private int pageNum;
    private int pageSize;
    private String remark;
    private int spaceType;
    private int start;
    private int status;
    private String title;
    private int type;
    private int updateTimeL;

    public MaterialGroupAllEntity$MaterialsBean()
    {
        return;
    }

    public String getContent()
    {
        return this.content;
    }

    public int getEnd()
    {
        return this.end;
    }

    public String getFileType()
    {
        return this.fileType;
    }

    public int getGroupId()
    {
        return this.groupId;
    }

    public int getGroupType()
    {
        return this.groupType;
    }

    public String getId()
    {
        return this.id;
    }

    public String getImagePath()
    {
        return this.imagePath;
    }

    public long getIntervalTime()
    {
        return this.intervalTime;
    }

    public String getIntervalType()
    {
        return this.intervalType;
    }

    public String getIsAutoTran()
    {
        return this.isAutoTran;
    }

    public int getIsCompanyMaterial()
    {
        return this.isCompanyMaterial;
    }

    public String getIsEffectiveTime()
    {
        return this.isEffectiveTime;
    }

    public String getIsLimitRange()
    {
        return this.isLimitRange;
    }

    public String getLinkUrl()
    {
        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.type)) {
            return 0;
        } else {
            return this.content;
        }
    }

    public String getMaterialKey()
    {
        return this.materialKey;
    }

    public int getPageNum()
    {
        return this.pageNum;
    }

    public int getPageSize()
    {
        return this.pageSize;
    }

    public java.util.List getPics()
    {
        if ((com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.type)) || (android.text.TextUtils.isEmpty(this.content))) {
            return 0;
        } else {
            return java.util.Arrays.asList(this.content.split(","));
        }
    }

    public String getRemark()
    {
        return this.remark;
    }

    public int getSpaceType()
    {
        return this.spaceType;
    }

    public int getStart()
    {
        return this.start;
    }

    public int getStatus()
    {
        return this.status;
    }

    public String getTitle()
    {
        return this.title;
    }

    public int getType()
    {
        return this.type;
    }

    public int getUpdateTimeL()
    {
        return this.updateTimeL;
    }

    public String getVideoUrl()
    {
        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.type)) {
            return 0;
        } else {
            return this.content;
        }
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setEnd(int p1)
    {
        this.end = p1;
        return;
    }

    public void setFileType(String p1)
    {
        this.fileType = p1;
        return;
    }

    public void setGroupId(int p1)
    {
        this.groupId = p1;
        return;
    }

    public void setGroupType(int p1)
    {
        this.groupType = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setImagePath(String p1)
    {
        this.imagePath = p1;
        return;
    }

    public void setIntervalTime(long p1)
    {
        this.intervalTime = p1;
        return;
    }

    public void setIntervalType(String p1)
    {
        this.intervalType = p1;
        return;
    }

    public void setIsAutoTran(String p1)
    {
        this.isAutoTran = p1;
        return;
    }

    public void setIsCompanyMaterial(int p1)
    {
        this.isCompanyMaterial = p1;
        return;
    }

    public void setIsEffectiveTime(String p1)
    {
        this.isEffectiveTime = p1;
        return;
    }

    public void setIsLimitRange(String p1)
    {
        this.isLimitRange = p1;
        return;
    }

    public void setMaterialKey(String p1)
    {
        this.materialKey = p1;
        return;
    }

    public void setPageNum(int p1)
    {
        this.pageNum = p1;
        return;
    }

    public void setPageSize(int p1)
    {
        this.pageSize = p1;
        return;
    }

    public void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }

    public void setSpaceType(int p1)
    {
        this.spaceType = p1;
        return;
    }

    public void setStart(int p1)
    {
        this.start = p1;
        return;
    }

    public void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public void setUpdateTimeL(int p1)
    {
        this.updateTimeL = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("MaterialsBean{id=\'");
        v0_1.append(this.id);
        v0_1.append(39);
        v0_1.append(", content=\'");
        v0_1.append(this.content);
        v0_1.append(39);
        v0_1.append(", type=");
        v0_1.append(this.type);
        v0_1.append(", fileType=\'");
        v0_1.append(this.fileType);
        v0_1.append(39);
        v0_1.append(", spaceType=");
        v0_1.append(this.spaceType);
        v0_1.append(", status=");
        v0_1.append(this.status);
        v0_1.append(", updateTimeL=");
        v0_1.append(this.updateTimeL);
        v0_1.append(", isCompanyMaterial=");
        v0_1.append(this.isCompanyMaterial);
        v0_1.append(", pageNum=");
        v0_1.append(this.pageNum);
        v0_1.append(", pageSize=");
        v0_1.append(this.pageSize);
        v0_1.append(", start=");
        v0_1.append(this.start);
        v0_1.append(", end=");
        v0_1.append(this.end);
        v0_1.append(", groupType=");
        v0_1.append(this.groupType);
        v0_1.append(", groupId=");
        v0_1.append(this.groupId);
        v0_1.append(", imagePath=\'");
        v0_1.append(this.imagePath);
        v0_1.append(39);
        v0_1.append(", title=\'");
        v0_1.append(this.title);
        v0_1.append(39);
        v0_1.append(", isEffectiveTime=\'");
        v0_1.append(this.isEffectiveTime);
        v0_1.append(39);
        v0_1.append(", isAutoTran=\'");
        v0_1.append(this.isAutoTran);
        v0_1.append(39);
        v0_1.append(", isLimitRange=\'");
        v0_1.append(this.isLimitRange);
        v0_1.append(39);
        v0_1.append(", materialKey=\'");
        v0_1.append(this.materialKey);
        v0_1.append(39);
        v0_1.append(", remark=\'");
        v0_1.append(this.remark);
        v0_1.append(39);
        v0_1.append(", intervalTime=");
        v0_1.append(this.intervalTime);
        v0_1.append(", intervalType=\'");
        v0_1.append(this.intervalType);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }
}
