package com.yunke.home.ui.problem;
public final class ProblemFeedBackFragment$a implements java.util.Comparator {

    public ProblemFeedBackFragment$a()
    {
        return;
    }

    public final int compare(Object p3, Object p4)
    {
        return b4.a.a(Long.valueOf(((java.io.File) p4).lastModified()), Long.valueOf(((java.io.File) p3).lastModified()));
    }
}
