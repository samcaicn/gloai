package com.yunke.helper.ui.notificationAuto.entity;
public final class TiktokNotificationEntity {
    public static final int $stable = 8;
    private String message;
    private String sendTime;
    private String title;
    private Integer type;

    static TiktokNotificationEntity()
    {
        return;
    }

    public TiktokNotificationEntity()
    {
        this.title = "";
        this.message = "";
        this.type = Integer.valueOf(-1);
        this.sendTime = "";
        return;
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
