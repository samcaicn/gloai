package com.yunke.helper.newScript.core;
public abstract class ScriptResult {
    public static final int a;

    static ScriptResult()
    {
        return;
    }

    private ScriptResult()
    {
        return;
    }

    public synthetic ScriptResult(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final String a()
    {
        if (!(this instanceof com.yunke.helper.newScript.core.ScriptResult$Success)) {
            if (!(this instanceof com.yunke.helper.newScript.core.ScriptResult$Cancelled)) {
                if (!(this instanceof com.yunke.helper.newScript.core.ScriptResult$Failed)) {
                    throw new kotlin.NoWhenBranchMatchedException();
                } else {
                    return ((com.yunke.helper.newScript.core.ScriptResult$Failed) this).g();
                }
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    public final boolean b()
    {
        return (this instanceof com.yunke.helper.newScript.core.ScriptResult$Success);
    }
}
