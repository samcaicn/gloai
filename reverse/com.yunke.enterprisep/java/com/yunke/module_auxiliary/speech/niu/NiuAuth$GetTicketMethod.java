package com.yunke.module_auxiliary.speech.niu;
public final enum class NiuAuth$GetTicketMethod extends java.lang.Enum {
    private static final synthetic com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod[] $VALUES;
    public static final enum com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES;
    public static final enum com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES;
    public static final enum com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_ACCESS_IN_CLIENT_FOR_MIXED_FEATURES;
    public static final enum com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_ACCESS_IN_CLIENT_FOR_OFFLINE_FEATURES;
    public static final enum com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_STS_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES;
    public static final enum com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_STS_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES;
    public static final enum com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_STS_ACCESS_FROM_SERVER_FOR_ONLINE_FEATURES;
    public static final enum com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_TOKEN_FROM_SERVER_FOR_ONLINE_FEATURES;
    public static final enum com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_TOKEN_IN_CLIENT_FOR_ONLINE_FEATURES;

    private static synthetic com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod[] $values()
    {
        com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod[] v0_1 = new com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod[9];
        v0_1[0] = com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_STS_ACCESS_FROM_SERVER_FOR_ONLINE_FEATURES;
        v0_1[1] = com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_STS_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES;
        v0_1[2] = com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_STS_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES;
        v0_1[3] = com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_TOKEN_FROM_SERVER_FOR_ONLINE_FEATURES;
        v0_1[4] = com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES;
        v0_1[5] = com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES;
        v0_1[6] = com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_TOKEN_IN_CLIENT_FOR_ONLINE_FEATURES;
        v0_1[7] = com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_IN_CLIENT_FOR_OFFLINE_FEATURES;
        v0_1[8] = com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_IN_CLIENT_FOR_MIXED_FEATURES;
        return v0_1;
    }

    public static NiuAuth$GetTicketMethod()
    {
        com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_STS_ACCESS_FROM_SERVER_FOR_ONLINE_FEATURES = new com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_STS_ACCESS_FROM_SERVER_FOR_ONLINE_FEATURES", 0);
        com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_STS_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES = new com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_STS_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES", 1);
        com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_STS_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES = new com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_STS_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES", 2);
        com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_TOKEN_FROM_SERVER_FOR_ONLINE_FEATURES = new com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_TOKEN_FROM_SERVER_FOR_ONLINE_FEATURES", 3);
        com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES = new com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES", 4);
        com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES = new com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES", 5);
        com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_TOKEN_IN_CLIENT_FOR_ONLINE_FEATURES = new com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_TOKEN_IN_CLIENT_FOR_ONLINE_FEATURES", 6);
        com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_IN_CLIENT_FOR_OFFLINE_FEATURES = new com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_ACCESS_IN_CLIENT_FOR_OFFLINE_FEATURES", 7);
        com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_IN_CLIENT_FOR_MIXED_FEATURES = new com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_ACCESS_IN_CLIENT_FOR_MIXED_FEATURES", 8);
        com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.$VALUES = com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.$values();
        return;
    }

    private NiuAuth$GetTicketMethod(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod valueOf(String p1)
    {
        return ((com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod) Enum.valueOf(com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod, p1));
    }

    public static com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod[] values()
    {
        return ((com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod[]) com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.$VALUES.clone());
    }
}
