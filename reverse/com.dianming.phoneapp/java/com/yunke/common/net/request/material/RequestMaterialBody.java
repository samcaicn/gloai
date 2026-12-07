package com.yunke.common.net.request.material;
public class RequestMaterialBody implements com.yunke.common.net.request.Body {
    private String content;
    private String createUserId;
    private String customerInfo;
    private String groupId;
    private String groupType;
    private String labels;
    private Integer materialType;
    private int pageNum;
    private int pageSize;
    private int quickAnlyse;
    private String status;
    private int type;
    private String updateTime;

    public RequestMaterialBody()
    {
        return;
    }

    public com.yunke.common.net.request.material.RequestMaterialBody content(String p1)
    {
        this.content = p1;
        return this;
    }

    public com.yunke.common.net.request.material.RequestMaterialBody createUserId(String p1)
    {
        this.createUserId = p1;
        return this;
    }

    public com.yunke.common.net.request.material.RequestMaterialBody customerInfo(String p1)
    {
        this.customerInfo = p1;
        return this;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getCreateUserId()
    {
        return this.createUserId;
    }

    public String getLabels()
    {
        return this.labels;
    }

    public Integer getMaterialType()
    {
        return this.materialType;
    }

    public int getPageNum()
    {
        return this.pageNum;
    }

    public int getPageSize()
    {
        return this.pageSize;
    }

    public String getStatus()
    {
        return this.status;
    }

    public int getType()
    {
        return this.type;
    }

    public com.yunke.common.net.request.material.RequestMaterialBody groupId(String p1)
    {
        this.groupId = p1;
        return this;
    }

    public com.yunke.common.net.request.material.RequestMaterialBody groupType(String p1)
    {
        this.groupType = p1;
        return this;
    }

    public com.yunke.common.net.request.material.RequestMaterialBody labels(String p1)
    {
        this.labels = p1;
        return this;
    }

    public com.yunke.common.net.request.material.RequestMaterialBody materialType(Integer p1)
    {
        this.materialType = p1;
        return this;
    }

    public com.yunke.common.net.request.material.RequestMaterialBody pageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.material.RequestMaterialBody pageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }

    public com.yunke.common.net.request.material.RequestMaterialBody quickAnlyse(int p1)
    {
        this.quickAnlyse = p1;
        return this;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setCreateUserId(String p1)
    {
        this.createUserId = p1;
        return;
    }

    public void setLabels(String p1)
    {
        this.labels = p1;
        return;
    }

    public void setMaterialType(Integer p1)
    {
        this.materialType = p1;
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

    public void setStatus(String p1)
    {
        this.status = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public com.yunke.common.net.request.material.RequestMaterialBody status(String p1)
    {
        this.status = p1;
        return this;
    }

    public com.yunke.common.net.request.material.RequestMaterialBody type(int p1)
    {
        this.type = p1;
        return this;
    }

    public com.yunke.common.net.request.material.RequestMaterialBody updateTime(String p1)
    {
        this.updateTime = p1;
        return this;
    }
}
