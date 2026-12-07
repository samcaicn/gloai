package com.yunke.common.net.entity.material;
public class MaterialEntity implements x2.b, java.io.Serializable {
    private String companyId;
    private String content;
    private String createTime;
    private String createUserId;
    private String effectiveTime;
    private String headerImg;
    private String id;
    private String imagePath;
    private int isAutoTran;
    private Integer isDel;
    private int isEffectiveTime;
    private String labels;
    private String labelsValue;
    private String lastShareTime;
    private String lastShareTimeSelf;
    private String phone;
    private String remark;
    private String replyTitle;
    private int spaceType;
    private int status;
    private String title;
    private int type;
    private String userName;

    public MaterialEntity()
    {
        return;
    }

    public com.yunke.common.net.entity.material.MaterialEntity content(String p1)
    {
        this.content = p1;
        return this;
    }

    public String getCompanyId()
    {
        return this.companyId;
    }

    public String getContent()
    {
        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_TEXT.getType() != this.type) {
            return this.remark;
        } else {
            return this.content;
        }
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public String getCreateUserId()
    {
        return this.createUserId;
    }

    public String getEffectiveTime()
    {
        return this.effectiveTime;
    }

    public String getFileUrl()
    {
        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_FILE != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.type)) {
            return 0;
        } else {
            return this.content;
        }
    }

    public String getHeaderImg()
    {
        return this.headerImg;
    }

    public String getId()
    {
        return this.id;
    }

    public String getImagePath()
    {
        return this.imagePath;
    }

    public int getIsAutoTran()
    {
        return this.isAutoTran;
    }

    public Integer getIsDel()
    {
        return this.isDel;
    }

    public int getIsEffectiveTime()
    {
        return this.isEffectiveTime;
    }

    public String getLabels()
    {
        return this.labels;
    }

    public String getLabelsValue()
    {
        return this.labelsValue;
    }

    public String getLastShareTime()
    {
        return this.lastShareTime;
    }

    public String getLastShareTimeSelf()
    {
        return this.lastShareTimeSelf;
    }

    public String getLinkUrl()
    {
        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.type)) {
            return 0;
        } else {
            return this.content;
        }
    }

    public String getPhone()
    {
        return this.phone;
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

    public String getReplyTitle()
    {
        return this.replyTitle;
    }

    public int getSpaceType()
    {
        return this.spaceType;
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

    public String getUserName()
    {
        return this.userName;
    }

    public String getVideoUrl()
    {
        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.type)) {
            return 0;
        } else {
            return this.content;
        }
    }

    public void setCompanyId(String p1)
    {
        this.companyId = p1;
        return;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public void setCreateUserId(String p1)
    {
        this.createUserId = p1;
        return;
    }

    public void setEffectiveTime(String p1)
    {
        this.effectiveTime = p1;
        return;
    }

    public void setHeaderImg(String p1)
    {
        this.headerImg = p1;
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

    public void setIsAutoTran(int p1)
    {
        this.isAutoTran = p1;
        return;
    }

    public void setIsEffectiveTime(int p1)
    {
        this.isEffectiveTime = p1;
        return;
    }

    public void setLabels(String p1)
    {
        this.labels = p1;
        return;
    }

    public void setLabelsValue(String p1)
    {
        this.labelsValue = p1;
        return;
    }

    public void setLastShareTime(String p1)
    {
        this.lastShareTime = p1;
        return;
    }

    public void setLastShareTimeSelf(String p1)
    {
        this.lastShareTimeSelf = p1;
        return;
    }

    public void setPhone(String p1)
    {
        this.phone = p1;
        return;
    }

    public void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }

    public void setReplyTitle(String p1)
    {
        this.replyTitle = p1;
        return;
    }

    public void setSpaceType(int p1)
    {
        this.spaceType = p1;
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

    public void setUserName(String p1)
    {
        this.userName = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("MaterialEntity{type=");
        v0_1.append(this.type);
        v0_1.append(", id=\'");
        v0_1.append(this.id);
        v0_1.append(39);
        v0_1.append(", content=\'");
        v0_1.append(this.content);
        v0_1.append(39);
        v0_1.append(", companyId=\'");
        v0_1.append(this.companyId);
        v0_1.append(39);
        v0_1.append(", createUserId=\'");
        v0_1.append(this.createUserId);
        v0_1.append(39);
        v0_1.append(", userName=\'");
        v0_1.append(this.userName);
        v0_1.append(39);
        v0_1.append(", headerImg=\'");
        v0_1.append(this.headerImg);
        v0_1.append(39);
        v0_1.append(", phone=\'");
        v0_1.append(this.phone);
        v0_1.append(39);
        v0_1.append(", spaceType=");
        v0_1.append(this.spaceType);
        v0_1.append(", labels=\'");
        v0_1.append(this.labels);
        v0_1.append(39);
        v0_1.append(", labelsValue=\'");
        v0_1.append(this.labelsValue);
        v0_1.append(39);
        v0_1.append(", remark=\'");
        v0_1.append(this.remark);
        v0_1.append(39);
        v0_1.append(", createTime=\'");
        v0_1.append(this.createTime);
        v0_1.append(39);
        v0_1.append(", lastShareTime=\'");
        v0_1.append(this.lastShareTime);
        v0_1.append(39);
        v0_1.append(", lastShareTimeSelf=\'");
        v0_1.append(this.lastShareTimeSelf);
        v0_1.append(39);
        v0_1.append(", status=");
        v0_1.append(this.status);
        v0_1.append(", isAutoTran=");
        v0_1.append(this.isAutoTran);
        v0_1.append(", isEffectiveTime=");
        v0_1.append(this.isEffectiveTime);
        v0_1.append(", effectiveTime=\'");
        v0_1.append(this.effectiveTime);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }

    public com.yunke.common.net.entity.material.MaterialEntity type(int p1)
    {
        this.type = p1;
        return this;
    }
}
