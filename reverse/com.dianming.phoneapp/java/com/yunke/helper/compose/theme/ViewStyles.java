package com.yunke.helper.compose.theme;
public final class ViewStyles {
    public static final com.yunke.helper.compose.theme.ViewStyles a;
    private static final com.yunke.helper.compose.theme.ViewStyle$FunctionItemStyle b;
    private static final com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle c;
    private static final com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle d;
    public static final int e;

    static ViewStyles()
    {
        com.yunke.helper.compose.theme.ViewStyles.a = new com.yunke.helper.compose.theme.ViewStyles();
        com.yunke.helper.compose.theme.AppColors v0_2 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.compose.theme.AppDimensions v10 = com.yunke.helper.compose.theme.AppDimensions.a;
        com.yunke.helper.compose.theme.ViewStyles.b = new com.yunke.helper.compose.theme.ViewStyle$FunctionItemStyle(v0_2.G0(), v10.Se(), v10.Xe(), v10.We(), v10.Xe(), v10.We(), 0);
        androidx.compose.ui.text.font.FontWeight$Companion v1_1 = androidx.compose.ui.text.font.FontWeight.Companion;
        com.yunke.helper.compose.theme.ViewStyles.c = new com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle(v10.Ag(), v1_1.getBold(), v0_2.O3(), 0);
        com.yunke.helper.compose.theme.ViewStyles.d = new com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle(v10.wg(), v1_1.getNormal(), v0_2.N3(), 0);
        return;
    }

    private ViewStyles()
    {
        return;
    }

    public final com.yunke.helper.compose.theme.ViewStyle$FunctionItemStyle a()
    {
        return com.yunke.helper.compose.theme.ViewStyles.b;
    }

    public final com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle b()
    {
        return com.yunke.helper.compose.theme.ViewStyles.c;
    }

    public final com.yunke.helper.compose.theme.ViewStyle$FunctionTitleTextStyle c()
    {
        return com.yunke.helper.compose.theme.ViewStyles.d;
    }
}
