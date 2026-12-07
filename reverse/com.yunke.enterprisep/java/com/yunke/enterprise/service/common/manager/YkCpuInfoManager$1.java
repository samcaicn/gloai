package com.yunke.enterprise.service.common.manager;
 class YkCpuInfoManager$1 implements java.io.FileFilter {

    public YkCpuInfoManager$1()
    {
        return;
    }

    public boolean accept(java.io.File p2)
    {
        if (!java.util.regex.Pattern.matches("cpu[0-9]", p2.getName())) {
            return 0;
        } else {
            return 1;
        }
    }
}
