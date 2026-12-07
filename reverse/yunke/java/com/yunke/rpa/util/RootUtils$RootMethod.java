package com.yunke.rpa.util;
public final enum class RootUtils$RootMethod extends java.lang.Enum {
    private static final synthetic com.yunke.rpa.util.RootUtils$RootMethod[] $VALUES;
    public static final enum com.yunke.rpa.util.RootUtils$RootMethod KLOGD;
    public static final enum com.yunke.rpa.util.RootUtils$RootMethod NONE;
    public static final enum com.yunke.rpa.util.RootUtils$RootMethod SU;
    private final String command;

    private static synthetic com.yunke.rpa.util.RootUtils$RootMethod[] $values()
    {
        return new com.yunke.rpa.util.RootUtils$RootMethod[] {com.yunke.rpa.util.RootUtils$RootMethod.SU, com.yunke.rpa.util.RootUtils$RootMethod.KLOGD, com.yunke.rpa.util.RootUtils$RootMethod.NONE});
    }

    static RootUtils$RootMethod()
    {
        com.yunke.rpa.util.RootUtils$RootMethod.SU = new com.yunke.rpa.util.RootUtils$RootMethod("SU", 0, "su");
        com.yunke.rpa.util.RootUtils$RootMethod.KLOGD = new com.yunke.rpa.util.RootUtils$RootMethod("KLOGD", 1, "klogd");
        com.yunke.rpa.util.RootUtils$RootMethod.NONE = new com.yunke.rpa.util.RootUtils$RootMethod("NONE", 2, "none");
        com.yunke.rpa.util.RootUtils$RootMethod.$VALUES = com.yunke.rpa.util.RootUtils$RootMethod.$values();
        return;
    }

    private RootUtils$RootMethod(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.command = p3;
        return;
    }

    public static com.yunke.rpa.util.RootUtils$RootMethod valueOf(String p1)
    {
        return ((com.yunke.rpa.util.RootUtils$RootMethod) Enum.valueOf(com.yunke.rpa.util.RootUtils$RootMethod, p1));
    }

    public static com.yunke.rpa.util.RootUtils$RootMethod[] values()
    {
        return ((com.yunke.rpa.util.RootUtils$RootMethod[]) com.yunke.rpa.util.RootUtils$RootMethod.$VALUES.clone());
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
