package com.yunke.base.utils;
public final enum class RootUtils$RootMethod extends java.lang.Enum {
    private static final synthetic com.yunke.base.utils.RootUtils$RootMethod[] $VALUES;
    public static final enum com.yunke.base.utils.RootUtils$RootMethod KLOGD;
    public static final enum com.yunke.base.utils.RootUtils$RootMethod NONE;
    public static final enum com.yunke.base.utils.RootUtils$RootMethod SU;
    private final String command;

    private static synthetic com.yunke.base.utils.RootUtils$RootMethod[] $values()
    {
        return new com.yunke.base.utils.RootUtils$RootMethod[] {com.yunke.base.utils.RootUtils$RootMethod.SU, com.yunke.base.utils.RootUtils$RootMethod.KLOGD, com.yunke.base.utils.RootUtils$RootMethod.NONE});
    }

    static RootUtils$RootMethod()
    {
        com.yunke.base.utils.RootUtils$RootMethod.SU = new com.yunke.base.utils.RootUtils$RootMethod("SU", 0, "su");
        com.yunke.base.utils.RootUtils$RootMethod.KLOGD = new com.yunke.base.utils.RootUtils$RootMethod("KLOGD", 1, "klogd");
        com.yunke.base.utils.RootUtils$RootMethod.NONE = new com.yunke.base.utils.RootUtils$RootMethod("NONE", 2, "none");
        com.yunke.base.utils.RootUtils$RootMethod.$VALUES = com.yunke.base.utils.RootUtils$RootMethod.$values();
        return;
    }

    private RootUtils$RootMethod(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.command = p3;
        return;
    }

    public static com.yunke.base.utils.RootUtils$RootMethod valueOf(String p1)
    {
        return ((com.yunke.base.utils.RootUtils$RootMethod) Enum.valueOf(com.yunke.base.utils.RootUtils$RootMethod, p1));
    }

    public static com.yunke.base.utils.RootUtils$RootMethod[] values()
    {
        return ((com.yunke.base.utils.RootUtils$RootMethod[]) com.yunke.base.utils.RootUtils$RootMethod.$VALUES.clone());
    }

    public String getCommand()
    {
        return this.command;
    }

    public String getMethod()
    {
        return this.command;
    }
}
