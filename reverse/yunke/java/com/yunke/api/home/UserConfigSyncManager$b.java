package com.yunke.api.home;
public abstract synthetic class UserConfigSyncManager$b {
    public static final synthetic int[] a;

    static UserConfigSyncManager$b()
    {
        int[] v0_2 = new int[com.yunke.api.home.UserConfigSyncManager$Type.values().length];
        com.yunke.api.home.UserConfigSyncManager$Type.BOOL.ordinal()[int v1_4] = 1;
        com.yunke.api.home.UserConfigSyncManager$Type.INT.ordinal()[int v1_0] = 2;
        try {
            com.yunke.api.home.UserConfigSyncManager$Type.STRING.ordinal()[int v1_2] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.api.home.UserConfigSyncManager$b.a = v0_2;
        return;
    }
}
