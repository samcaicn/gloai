package com.yunke.common.net.entity;
public class AddFriendItemEntity implements x2.b {
    private Integer addFriendId;
    private String detail;
    private String friendCompany;
    private String friendKey;
    private String friendPhone;
    private String label;
    private String message;
    private String messageType;
    private String mobileCountryCode;
    private int pageNum;
    private int pageSize;
    private String remark;
    private int repeat;
    private String securityFriendKey;
    private String status;
    private String taskKey;

    public AddFriendItemEntity()
    {
        return;
    }

    public com.yunke.common.net.entity.AddFriendItemEntity detail(String p1)
    {
        this.detail = p1;
        return this;
    }

    public com.yunke.common.net.entity.AddFriendItemEntity friendKey(String p1)
    {
        this.friendKey = p1;
        return this;
    }

    public Integer getAddFriendId()
    {
        return this.addFriendId;
    }

    public java.util.List getAddMessage()
    {
        if ((!android.text.TextUtils.equals("1", this.messageType)) || (android.text.TextUtils.isEmpty(this.message))) {
            if ((android.text.TextUtils.equals("1", this.messageType)) || (android.text.TextUtils.isEmpty(this.remark))) {
                return java.util.Collections.EMPTY_LIST;
            } else {
                return java.util.Arrays.asList(this.remark.split("；；"));
            }
        } else {
            return java.util.Arrays.asList(this.message.split("；；"));
        }
    }

    public String getAddRemark()
    {
        if (!android.text.TextUtils.equals("1", this.messageType)) {
            return this.friendKey;
        } else {
            return this.remark;
        }
    }

    public String getDetail()
    {
        return this.detail;
    }

    public String getFriendCompany()
    {
        return this.friendCompany;
    }

    public String getFriendKey()
    {
        return this.friendKey;
    }

    public String getFriendPhone()
    {
        return this.friendPhone;
    }

    public String getLabel()
    {
        return this.label;
    }

    public String getMessage()
    {
        return this.message;
    }

    public String getMessageType()
    {
        return this.messageType;
    }

    public String getMobileCountryCode()
    {
        return this.mobileCountryCode;
    }

    public int getPageNum()
    {
        return this.pageNum;
    }

    public int getPageSize()
    {
        return this.pageSize;
    }

    public int getPicOrVideoCount()
    {
        if ((!android.text.TextUtils.isEmpty(this.message)) && (!android.text.TextUtils.equals("1", this.messageType))) {
            if (!this.message.isEmpty()) {
                return this.message.split(",").length;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public String getRemark()
    {
        return this.remark;
    }

    public int getRepeat()
    {
        return this.repeat;
    }

    public String getSecurityFriendKey()
    {
        return this.securityFriendKey;
    }

    public String getStatus()
    {
        return this.status;
    }

    public String getTaskKey()
    {
        return this.taskKey;
    }

    public com.yunke.common.net.entity.AddFriendItemEntity label(String p1)
    {
        this.label = p1;
        return this;
    }

    public com.yunke.common.net.entity.AddFriendItemEntity message(String p1)
    {
        this.message = p1;
        return this;
    }

    public com.yunke.common.net.entity.AddFriendItemEntity pageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.entity.AddFriendItemEntity pageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }

    public com.yunke.common.net.entity.AddFriendItemEntity remark(String p1)
    {
        this.remark = p1;
        return this;
    }

    public com.yunke.common.net.entity.AddFriendItemEntity securityFriendKey(String p1)
    {
        this.securityFriendKey = p1;
        return this;
    }

    public void setAddFriendId(Integer p1)
    {
        this.addFriendId = p1;
        return;
    }

    public void setDetail(String p1)
    {
        this.detail = p1;
        return;
    }

    public void setFriendCompany(String p1)
    {
        this.friendCompany = p1;
        return;
    }

    public void setFriendKey(String p1)
    {
        this.friendKey = p1;
        return;
    }

    public void setFriendPhone(String p1)
    {
        this.friendPhone = p1;
        return;
    }

    public void setLabel(String p1)
    {
        this.label = p1;
        return;
    }

    public void setMessage(String p1)
    {
        this.message = p1;
        return;
    }

    public void setMessageType(String p1)
    {
        this.messageType = p1;
        return;
    }

    public void setMobileCountryCode(String p1)
    {
        this.mobileCountryCode = p1;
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

    public void setRepeat(int p1)
    {
        this.repeat = p1;
        return;
    }

    public void setSecurityFriendKey(String p1)
    {
        this.securityFriendKey = p1;
        return;
    }

    public void setStatus(String p1)
    {
        this.status = p1;
        return;
    }

    public void setTaskKey(String p1)
    {
        this.taskKey = p1;
        return;
    }

    public com.yunke.common.net.entity.AddFriendItemEntity status(String p1)
    {
        this.status = p1;
        return this;
    }

    public com.yunke.common.net.entity.AddFriendItemEntity taskKey(String p1)
    {
        this.taskKey = p1;
        return this;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AddFriendItemEntity{taskKey=\'");
        v0_1.append(this.taskKey);
        v0_1.append(39);
        v0_1.append(", friendKey=\'");
        v0_1.append(this.friendKey);
        v0_1.append(39);
        v0_1.append(", securityFriendKey=\'");
        v0_1.append(this.securityFriendKey);
        v0_1.append(39);
        v0_1.append(", message=\'");
        v0_1.append(this.message);
        v0_1.append(39);
        v0_1.append(", remark=\'");
        v0_1.append(this.remark);
        v0_1.append(39);
        v0_1.append(", label=\'");
        v0_1.append(this.label);
        v0_1.append(39);
        v0_1.append(", detail=\'");
        v0_1.append(this.detail);
        v0_1.append(39);
        v0_1.append(", friendCompany=\'");
        v0_1.append(this.friendCompany);
        v0_1.append(39);
        v0_1.append(", friendPhone=\'");
        v0_1.append(this.friendPhone);
        v0_1.append(39);
        v0_1.append(", status=\'");
        v0_1.append(this.status);
        v0_1.append(39);
        v0_1.append(", pageNum=");
        v0_1.append(this.pageNum);
        v0_1.append(", pageSize=");
        v0_1.append(this.pageSize);
        v0_1.append(125);
        return v0_1.toString();
    }
}
