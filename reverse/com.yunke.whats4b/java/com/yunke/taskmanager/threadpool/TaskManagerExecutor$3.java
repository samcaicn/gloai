package com.yunke.taskmanager.threadpool;
 class TaskManagerExecutor$3 implements java.io.FileFilter {

    TaskManagerExecutor$3()
    {
        return;
    }

    public boolean accept(java.io.File p2)
    {
        return java.util.regex.Pattern.matches("cpu[0-9]", p2.getName());
    }
}
