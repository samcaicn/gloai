package com.yunke.helper.action;
public class SendNewsReady {
    public static boolean a = False;

    static SendNewsReady()
    {
        return;
    }

    public SendNewsReady()
    {
        return;
    }

    public static boolean a()
    {
        com.yunke.helper.action.SendNewsReady.a = 1;
        return 1;
    }

    public static boolean b()
    {
        return com.yunke.helper.action.SendNewsReady.a;
    }

    public static boolean c()
    {
        com.yunke.helper.action.SendNewsReady.a = 0;
        return 0;
    }
}
