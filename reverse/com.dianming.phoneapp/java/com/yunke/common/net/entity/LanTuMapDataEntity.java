package com.yunke.common.net.entity;
public class LanTuMapDataEntity implements x2.b {
    private String code;
    private java.util.Map data;
    private String message;
    private boolean success;

    public LanTuMapDataEntity()
    {
        return;
    }

    public String getCode()
    {
        return this.code;
    }

    public java.util.Map getData()
    {
        return this.data;
    }

    public String getMessage()
    {
        return this.message;
    }

    public boolean isApiSuccess()
    {
        if ((!this.success) || ((!"200".equals(this.code)) || (this.data == null))) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean isSuccess()
    {
        return this.success;
    }

    public void setCode(String p1)
    {
        this.code = p1;
        return;
    }

    public void setData(java.util.Map p1)
    {
        this.data = p1;
        return;
    }

    public void setMessage(String p1)
    {
        this.message = p1;
        return;
    }

    public void setSuccess(boolean p1)
    {
        this.success = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("LanTuMapDataEntity{success=");
        v0_1.append(this.success);
        v0_1.append(", code=\'");
        v0_1.append(this.code);
        v0_1.append(39);
        v0_1.append(", message=\'");
        v0_1.append(this.message);
        v0_1.append(39);
        v0_1.append(", data=");
        v0_1.append(this.data);
        v0_1.append(125);
        return v0_1.toString();
    }
}
