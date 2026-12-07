package com.yunke.helper.action;
public class SyncLableMem {
    public static java.util.ArrayList a;
    public static boolean b;
    public static boolean c;

    static SyncLableMem()
    {
        com.yunke.helper.action.SyncLableMem.a = new java.util.ArrayList();
        com.yunke.helper.action.SyncLableMem.b = 0;
        com.yunke.helper.action.SyncLableMem.c = 0;
        return;
    }

    public SyncLableMem()
    {
        return;
    }

    public static void a(java.util.List p1, boolean p2)
    {
        com.yunke.helper.action.SyncLableMem.a.clear();
        com.yunke.helper.action.SyncLableMem.a.addAll(p1);
        com.yunke.helper.action.SyncLableMem.c = p2;
        com.yunke.helper.action.SyncLableMem.b = 0;
        return;
    }
}
