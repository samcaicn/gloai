package com.yunke.common.net.request;
public class ScriptGroupSettingBody implements com.yunke.common.net.request.Body {
    private java.util.List hideGroups;
    private java.util.List visibleGroups;

    public ScriptGroupSettingBody()
    {
        return;
    }

    public com.yunke.common.net.request.ScriptGroupSettingBody setHideGroups(java.util.List p1)
    {
        this.hideGroups = p1;
        return this;
    }

    public com.yunke.common.net.request.ScriptGroupSettingBody setVisibleGroups(java.util.List p1)
    {
        this.visibleGroups = p1;
        return this;
    }
}
