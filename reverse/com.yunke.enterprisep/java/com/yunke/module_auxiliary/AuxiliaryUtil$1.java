package com.yunke.module_auxiliary;
 class AuxiliaryUtil$1 implements com.elvishew.xlog.printer.file.naming.FileNameGenerator {

    public AuxiliaryUtil$1()
    {
        return;
    }

    public String generateFileName(int p2, long p3)
    {
        String v2_2 = new StringBuilder("log_");
        v2_2.append(com.yunke.module_auxiliary.util.DateUtil.timeStampToDate(Long.valueOf(p3), new String[] {"yyyy-MM-dd"})));
        return v2_2.toString();
    }

    public boolean isFileNameChangeable()
    {
        return 1;
    }
}
