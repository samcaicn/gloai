package com.yunke.base.probe;
public final class h$a implements java.util.Comparator {

    public h$a()
    {
        return;
    }

    public final int compare(Object p1, Object p2)
    {
        return b4.a.a(Long.valueOf(((java.io.File) p1).lastModified()), Long.valueOf(((java.io.File) p2).lastModified()));
    }
}
