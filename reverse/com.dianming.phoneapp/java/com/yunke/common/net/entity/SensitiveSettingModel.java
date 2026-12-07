package com.yunke.common.net.entity;
public class SensitiveSettingModel implements x2.b {
    private boolean appwxzservice;
    private int isEnableSensitive;
    private String sensitiveAction;
    private int sensitiveWord;

    public SensitiveSettingModel()
    {
        return;
    }

    public int getIsEnableSensitive()
    {
        return this.isEnableSensitive;
    }

    public String getSensitiveAction()
    {
        return this.sensitiveAction;
    }

    public int getSensitiveWord()
    {
        return this.sensitiveWord;
    }

    public boolean isAppwxzservice()
    {
        return this.appwxzservice;
    }

    public void setAppwxzservice(boolean p1)
    {
        this.appwxzservice = p1;
        return;
    }

    public void setIsEnableSensitive(int p1)
    {
        this.isEnableSensitive = p1;
        return;
    }

    public void setSensitiveAction(String p1)
    {
        this.sensitiveAction = p1;
        return;
    }

    public void setSensitiveWord(int p1)
    {
        this.sensitiveWord = p1;
        return;
    }
}
