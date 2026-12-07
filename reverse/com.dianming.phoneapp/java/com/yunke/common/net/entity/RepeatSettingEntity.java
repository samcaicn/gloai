package com.yunke.common.net.entity;
public class RepeatSettingEntity implements x2.b {
    private int isInheritSet;
    private int repeatFriendSet;

    public RepeatSettingEntity()
    {
        return;
    }

    public int getIsInheritSet()
    {
        return this.isInheritSet;
    }

    public int getRepeatFriendSet()
    {
        return this.repeatFriendSet;
    }

    public void setIsInheritSet(int p1)
    {
        this.isInheritSet = p1;
        return;
    }

    public void setRepeatFriendSet(int p1)
    {
        this.repeatFriendSet = p1;
        return;
    }
}
