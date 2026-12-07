package com.yunke.common.net.entity;
public class EnterpriseEntity implements x2.b {
    public static final String SZYG = "2";
    public static final String SZYG_AL = "3";
    public static final String SZYG_OTHER = "1";
    public static final String SZYG_TWO = "5";
    private String alert;
    private String avatar;
    private String create_user_id;
    private String description;
    private String icon;
    private String id;
    private String introduction;
    private boolean isChoose;
    private String name;
    private String robot_id;
    private String update_time;
    private int user_status;

    public EnterpriseEntity()
    {
        this.isChoose = 0;
        return;
    }

    public String getAlert()
    {
        if (!android.text.TextUtils.isEmpty(this.alert)) {
            return this.alert;
        } else {
            return this.description;
        }
    }

    public String getCreate_user_id()
    {
        return this.create_user_id;
    }

    public String getIcon()
    {
        if (!android.text.TextUtils.isEmpty(this.icon)) {
            return this.icon;
        } else {
            return this.avatar;
        }
    }

    public String getId()
    {
        if (!android.text.TextUtils.isEmpty(this.robot_id)) {
            return this.robot_id;
        } else {
            return this.id;
        }
    }

    public String getIntroduction()
    {
        return this.introduction;
    }

    public String getName()
    {
        return this.name;
    }

    public String getUpdate_time()
    {
        return this.update_time;
    }

    public int getUser_status()
    {
        return this.user_status;
    }

    public boolean isChoose()
    {
        return this.isChoose;
    }

    public void setAlert(String p1)
    {
        this.alert = p1;
        return;
    }

    public void setChoose(boolean p1)
    {
        this.isChoose = p1;
        return;
    }

    public void setCreate_user_id(String p1)
    {
        this.create_user_id = p1;
        return;
    }

    public void setIcon(String p1)
    {
        this.icon = p1;
        return;
    }

    public void setId(String p1)
    {
        this.robot_id = p1;
        return;
    }

    public void setIntroduction(String p1)
    {
        this.introduction = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public void setUpdate_time(String p1)
    {
        this.update_time = p1;
        return;
    }

    public void setUser_status(int p1)
    {
        this.user_status = p1;
        return;
    }
}
