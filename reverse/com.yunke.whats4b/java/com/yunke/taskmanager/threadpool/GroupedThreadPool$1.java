package com.yunke.taskmanager.threadpool;
 class GroupedThreadPool$1 implements java.io.FileFilter {

    GroupedThreadPool$1()
    {
        return;
    }

    public boolean accept(java.io.File p2)
    {
        return java.util.regex.Pattern.matches("cpu[0-9]", p2.getName());
    }
}
