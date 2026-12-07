package com.yunke.helper.ui.wxWindows;
public final class WindowFunctionType {
    public static final com.yunke.helper.ui.wxWindows.WindowFunctionType a = None;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 5;
    public static final int g = 7;
    public static final int h = 8;
    public static final int i = 9;
    public static final int j = 10;
    public static final int k;

    static WindowFunctionType()
    {
        com.yunke.helper.ui.wxWindows.WindowFunctionType.a = new com.yunke.helper.ui.wxWindows.WindowFunctionType();
        return;
    }

    private WindowFunctionType()
    {
        return;
    }

    public final boolean a(int p2)
    {
        if ((p2 != 2) && ((p2 != 3) && (p2 != 4))) {
            return 0;
        } else {
            return 1;
        }
    }
}
