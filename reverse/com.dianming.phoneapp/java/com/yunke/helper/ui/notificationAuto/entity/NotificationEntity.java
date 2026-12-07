package com.yunke.helper.ui.notificationAuto.entity;
public final class NotificationEntity {
    public static final int $stable = 8;
    private int cloneUserId;
    private String gorupName;
    private String instanceIdentifier;
    private boolean isCloneApp;
    private String message;
    private String sendTime;
    private String title;
    private Integer type;

    static NotificationEntity()
    {
        return;
    }

    public NotificationEntity()
    {
        this.title = "";
        this.message = "";
        this.type = Integer.valueOf(-1);
        this.gorupName = "";
        this.sendTime = "";
        this.instanceIdentifier = "";
        return;
    }

    public final int getCloneUserId()
    {
        return this.cloneUserId;
    }

    public final String getGorupName()
    {
        return this.gorupName;
    }

    public final String getInstanceIdentifier()
    {
        return this.instanceIdentifier;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final String getSendTime()
    {
        return this.sendTime;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final Integer getType()
    {
        return this.type;
    }

    public final boolean isCloneApp()
    {
        return this.isCloneApp;
    }

    public final void setCloneApp(boolean p1)
    {
        this.isCloneApp = p1;
        return;
    }

    public final void setCloneUserId(int p1)
    {
        this.cloneUserId = p1;
        return;
    }

    public final void setGorupName(String p1)
    {
        this.gorupName = p1;
        return;
    }

    public final void setInstanceIdentifier(String p1)
    {
        this.instanceIdentifier = p1;
        return;
    }

    public final void setMessage(String p1)
    {
        this.message = p1;
        return;
    }

    public final void setSendTime(String p1)
    {
        this.sendTime = p1;
        return;
    }

    public final void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public final void setType(Integer p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        return super.toString();
    }
}
