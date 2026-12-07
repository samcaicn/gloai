package com.yunke.auxiliary.speech.niu;
public final enum class NiuAuth$GetTicketMethod extends java.lang.Enum {
    private static final synthetic com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod[] $VALUES;
    public static final enum com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES;
    public static final enum com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES;
    public static final enum com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_ACCESS_IN_CLIENT_FOR_MIXED_FEATURES;
    public static final enum com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_ACCESS_IN_CLIENT_FOR_OFFLINE_FEATURES;
    public static final enum com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_STS_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES;
    public static final enum com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_STS_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES;
    public static final enum com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_STS_ACCESS_FROM_SERVER_FOR_ONLINE_FEATURES;
    public static final enum com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_TOKEN_FROM_SERVER_FOR_ONLINE_FEATURES;
    public static final enum com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod GET_TOKEN_IN_CLIENT_FOR_ONLINE_FEATURES;

    private static synthetic com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod[] $values()
    {
        com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod v2 = com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_STS_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES;
        com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod v4 = com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES;
        com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod v6 = com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_TOKEN_IN_CLIENT_FOR_ONLINE_FEATURES;
        return new com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod[] {com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_STS_ACCESS_FROM_SERVER_FOR_ONLINE_FEATURES, com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_IN_CLIENT_FOR_MIXED_FEATURES});
    }

    static NiuAuth$GetTicketMethod()
    {
        com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_STS_ACCESS_FROM_SERVER_FOR_ONLINE_FEATURES = new com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_STS_ACCESS_FROM_SERVER_FOR_ONLINE_FEATURES", 0);
        com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_STS_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES = new com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_STS_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES", 1);
        com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_STS_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES = new com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_STS_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES", 2);
        com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_TOKEN_FROM_SERVER_FOR_ONLINE_FEATURES = new com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_TOKEN_FROM_SERVER_FOR_ONLINE_FEATURES", 3);
        com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES = new com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES", 4);
        com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES = new com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES", 5);
        com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_TOKEN_IN_CLIENT_FOR_ONLINE_FEATURES = new com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_TOKEN_IN_CLIENT_FOR_ONLINE_FEATURES", 6);
        com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_IN_CLIENT_FOR_OFFLINE_FEATURES = new com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_ACCESS_IN_CLIENT_FOR_OFFLINE_FEATURES", 7);
        com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_IN_CLIENT_FOR_MIXED_FEATURES = new com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod("GET_ACCESS_IN_CLIENT_FOR_MIXED_FEATURES", 8);
        com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.$VALUES = com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.$values();
        return;
    }

    private NiuAuth$GetTicketMethod(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod valueOf(String p1)
    {
        return ((com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod) Enum.valueOf(com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod, p1));
    }

    public static com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod[] values()
    {
        return ((com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod[]) com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.$VALUES.clone());
    }
}
