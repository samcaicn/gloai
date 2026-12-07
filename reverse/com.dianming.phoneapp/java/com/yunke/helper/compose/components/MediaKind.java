package com.yunke.helper.compose.components;
public final enum class MediaKind extends java.lang.Enum {
    public static final enum com.yunke.helper.compose.components.MediaKind a;
    public static final enum com.yunke.helper.compose.components.MediaKind b;
    public static final enum com.yunke.helper.compose.components.MediaKind c;
    private static final synthetic com.yunke.helper.compose.components.MediaKind[] d;

    static MediaKind()
    {
        com.yunke.helper.compose.components.MediaKind.a = new com.yunke.helper.compose.components.MediaKind("IMAGE", 0);
        com.yunke.helper.compose.components.MediaKind.b = new com.yunke.helper.compose.components.MediaKind("VIDEO", 1);
        com.yunke.helper.compose.components.MediaKind.c = new com.yunke.helper.compose.components.MediaKind("FILE", 2);
        com.yunke.helper.compose.components.MediaKind.d = com.yunke.helper.compose.components.MediaKind.a();
        return;
    }

    private MediaKind(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.compose.components.MediaKind[] a()
    {
        return new com.yunke.helper.compose.components.MediaKind[] {com.yunke.helper.compose.components.MediaKind.a, com.yunke.helper.compose.components.MediaKind.b, com.yunke.helper.compose.components.MediaKind.c});
    }

    public static com.yunke.helper.compose.components.MediaKind valueOf(String p1)
    {
        return ((com.yunke.helper.compose.components.MediaKind) Enum.valueOf(com.yunke.helper.compose.components.MediaKind, p1));
    }

    public static com.yunke.helper.compose.components.MediaKind[] values()
    {
        return ((com.yunke.helper.compose.components.MediaKind[]) com.yunke.helper.compose.components.MediaKind.d.clone());
    }
}
