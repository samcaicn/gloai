package com.yunke.common.net.request;
public class TaskCompleteBody implements com.yunke.common.net.request.Body, java.io.Serializable {
    private java.util.List batchNews;
    private Integer collisionCount;
    private String cusId;
    private int cusIsFriend;
    private int cusStatus;
    private String cusWxHeadImg;
    private String cusWxId;
    private String cusWxNickName;
    private int doStatus;
    private String expendsItem1;
    private String friendKey;
    private String friendNickname;
    private String friendPhone;
    private String friendStatus;
    private String friendWxid;
    private java.util.List groupOperateLogs;
    public int id;
    public boolean isHosting;
    private String newId;
    public int newStatus;
    private int num;
    private String oldRemark;
    private String phone;
    private String qwFriendId;
    private String realExecuteTime;
    public String reason;
    private String remark;
    private String securityFriendKey;
    public int status;
    private String taskKey;
    private String userId;
    private String userWxId;
    private String wechat;
    private String wechatNumber;

    public TaskCompleteBody()
    {
        this.isHosting = 0;
        this.collisionCount = Integer.valueOf(0);
        this.realExecuteTime = com.yunke.common.net.request.TaskCompleteBody.safeGetRealExecuteTime();
        return;
    }

    private static String safeGetRealExecuteTime()
    {
        try {
        } catch (Exception) {
        }
        return com.yunke.common.utils.b0.h("key_real_execute_time", "");
    }

    public com.yunke.common.net.request.TaskCompleteBody collisionCount(Integer p1)
    {
        this.collisionCount = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody doStatus(int p1)
    {
        this.doStatus = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody friendKey(String p1)
    {
        this.friendKey = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody friendNickname(String p1)
    {
        this.friendNickname = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody friendStatus(String p1)
    {
        this.friendStatus = p1;
        return this;
    }

    public Integer getCollisionCount()
    {
        return this.collisionCount;
    }

    public int getCusIsFriend()
    {
        return this.cusIsFriend;
    }

    public int getCusStatus()
    {
        return this.cusStatus;
    }

    public String getCusWxHeadImg()
    {
        return this.cusWxHeadImg;
    }

    public String getCusWxId()
    {
        return this.cusWxId;
    }

    public String getCusWxNickName()
    {
        return this.cusWxNickName;
    }

    public int getDoStatus()
    {
        return this.doStatus;
    }

    public String getFriendKey()
    {
        return this.friendKey;
    }

    public java.util.List getGroupOperateLogs()
    {
        return this.groupOperateLogs;
    }

    public int getId()
    {
        return this.id;
    }

    public int getNum()
    {
        return this.num;
    }

    public String getRealExecuteTime()
    {
        return this.realExecuteTime;
    }

    public String getReason()
    {
        return this.reason;
    }

    public String getRemark()
    {
        return this.remark;
    }

    public int getStatus()
    {
        return this.status;
    }

    public String getTaskKey()
    {
        return this.taskKey;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public String getUserWxId()
    {
        return this.userWxId;
    }

    public String getWechatNumber()
    {
        return this.wechatNumber;
    }

    public boolean isHosting()
    {
        return this.isHosting;
    }

    public com.yunke.common.net.request.TaskCompleteBody materialKey(String p1)
    {
        this.expendsItem1 = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody newId(String p1)
    {
        this.newId = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody newStatus(int p1)
    {
        this.newStatus = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody num(int p1)
    {
        this.num = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody oldRemark(String p1)
    {
        this.oldRemark = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody realExecuteTime(String p1)
    {
        this.realExecuteTime = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody remark(String p1)
    {
        this.remark = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody securityFriendKey(String p1)
    {
        this.securityFriendKey = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody setBatchNews(java.util.List p1)
    {
        this.batchNews = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody setCusId(String p1)
    {
        this.cusId = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody setCusIsFriend(int p1)
    {
        this.cusIsFriend = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody setCusStatus(int p1)
    {
        this.cusStatus = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody setCusWxHeadImg(String p1)
    {
        this.cusWxHeadImg = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody setCusWxId(String p1)
    {
        this.cusWxId = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody setCusWxNickName(String p1)
    {
        this.cusWxNickName = p1;
        return this;
    }

    public void setDoStatus(int p1)
    {
        this.doStatus = p1;
        return;
    }

    public void setFriendPhone(String p1)
    {
        this.friendPhone = p1;
        return;
    }

    public void setFriendWxid(String p1)
    {
        this.friendWxid = p1;
        return;
    }

    public void setGroupOperateLogs(java.util.List p1)
    {
        this.groupOperateLogs = p1;
        return;
    }

    public com.yunke.common.net.request.TaskCompleteBody setHosting(boolean p1)
    {
        this.isHosting = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody setId(int p1)
    {
        this.id = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody setId(Integer p1)
    {
        this.id = p1.intValue();
        return this;
    }

    public void setNum(int p1)
    {
        this.num = p1;
        return;
    }

    public com.yunke.common.net.request.TaskCompleteBody setPhone(String p1)
    {
        this.phone = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody setQwFriendId(String p1)
    {
        this.qwFriendId = p1;
        return this;
    }

    public void setReason(String p1)
    {
        this.reason = p1;
        return;
    }

    public com.yunke.common.net.request.TaskCompleteBody setRemark(String p1)
    {
        this.remark = p1;
        return this;
    }

    public void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public void setTaskKey(String p1)
    {
        this.taskKey = p1;
        return;
    }

    public void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }

    public com.yunke.common.net.request.TaskCompleteBody setUserWxId(String p1)
    {
        this.userWxId = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody setWechat(String p1)
    {
        this.wechat = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody setWechatNumber(String p1)
    {
        this.wechatNumber = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody taskKey(String p1)
    {
        this.taskKey = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCompleteBody userId(String p1)
    {
        this.userId = p1;
        return this;
    }
}
