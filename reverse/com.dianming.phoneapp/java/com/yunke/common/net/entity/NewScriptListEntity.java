package com.yunke.common.net.entity;
public class NewScriptListEntity implements x2.b {
    private boolean isNew;
    private com.yunke.common.net.entity.ScriptListEntity script;

    public NewScriptListEntity()
    {
        return;
    }

    public com.yunke.common.net.entity.ScriptListEntity getScript()
    {
        return this.script;
    }

    public boolean isNew()
    {
        return this.isNew;
    }

    public void setNew(boolean p1)
    {
        this.isNew = p1;
        return;
    }

    public void setScript(com.yunke.common.net.entity.ScriptListEntity p1)
    {
        this.script = p1;
        return;
    }
}
