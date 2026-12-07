package com.yunke.versioncontrol.utils;
public final enum class RootUtils$RootMethod extends java.lang.Enum {
    private static final synthetic com.yunke.versioncontrol.utils.RootUtils$RootMethod[] $VALUES;
    public static final enum com.yunke.versioncontrol.utils.RootUtils$RootMethod KLOGD;
    public static final enum com.yunke.versioncontrol.utils.RootUtils$RootMethod NONE;
    public static final enum com.yunke.versioncontrol.utils.RootUtils$RootMethod SU;
    private final String command;

    private static synthetic com.yunke.versioncontrol.utils.RootUtils$RootMethod[] $values()
    {
        return new com.yunke.versioncontrol.utils.RootUtils$RootMethod[] {com.yunke.versioncontrol.utils.RootUtils$RootMethod.SU, com.yunke.versioncontrol.utils.RootUtils$RootMethod.KLOGD, com.yunke.versioncontrol.utils.RootUtils$RootMethod.NONE});
    }

    static RootUtils$RootMethod()
    {
        com.yunke.versioncontrol.utils.RootUtils$RootMethod.SU = new com.yunke.versioncontrol.utils.RootUtils$RootMethod("SU", 0, "su");
        com.yunke.versioncontrol.utils.RootUtils$RootMethod.KLOGD = new com.yunke.versioncontrol.utils.RootUtils$RootMethod("KLOGD", 1, "klogd");
        com.yunke.versioncontrol.utils.RootUtils$RootMethod.NONE = new com.yunke.versioncontrol.utils.RootUtils$RootMethod("NONE", 2, "none");
        com.yunke.versioncontrol.utils.RootUtils$RootMethod.$VALUES = com.yunke.versioncontrol.utils.RootUtils$RootMethod.$values();
        return;
    }

    private RootUtils$RootMethod(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.command = p3;
        return;
    }

    public static com.yunke.versioncontrol.utils.RootUtils$RootMethod valueOf(String p1)
    {
        return ((com.yunke.versioncontrol.utils.RootUtils$RootMethod) Enum.valueOf(com.yunke.versioncontrol.utils.RootUtils$RootMethod, p1));
    }

    public static com.yunke.versioncontrol.utils.RootUtils$RootMethod[] values()
    {
        return ((com.yunke.versioncontrol.utils.RootUtils$RootMethod[]) com.yunke.versioncontrol.utils.RootUtils$RootMethod.$VALUES.clone());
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
