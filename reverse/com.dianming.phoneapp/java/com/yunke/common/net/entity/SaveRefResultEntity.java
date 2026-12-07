package com.yunke.common.net.entity;
public class SaveRefResultEntity implements x2.b {
    private String refStatus;
    private String taskRemark;

    public SaveRefResultEntity()
    {
        return;
    }

    public String getRefStatus()
    {
        return this.refStatus;
    }

    public String getTaskRemark()
    {
        return this.taskRemark;
    }

    public void setRefStatus(String p1)
    {
        this.refStatus = p1;
        return;
    }

    public void setTaskRemark(String p1)
    {
        this.taskRemark = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("SaveRefResultEntity{refStatus=\'");
        v0_1.append(this.refStatus);
        v0_1.append(39);
        v0_1.append(", taskRemark=\'");
        v0_1.append(this.taskRemark);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }
}
