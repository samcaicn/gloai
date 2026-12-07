package com.yunke.common.utils;
 class d0$a implements com.elvishew.xlog.printer.file.naming.c {

    d0$a()
    {
        return;
    }

    public String a(int p1, long p2)
    {
        String v1_4 = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
        StringBuilder v2_4 = new StringBuilder();
        v2_4.append("yunke-helper-");
        v2_4.append(v1_4);
        v2_4.append(".log");
        return v2_4.toString();
    }

    public boolean b()
    {
        return 1;
    }
}
