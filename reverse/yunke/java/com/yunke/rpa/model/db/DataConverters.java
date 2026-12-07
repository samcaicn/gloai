package com.yunke.rpa.model.db;
public final class DataConverters {

    public DataConverters()
    {
        return;
    }

    public final Long dateToTimestamp(java.util.Date p1)
    {
        if (p1 == null) {
            return 0;
        } else {
            return Long.valueOf(p1.getTime());
        }
    }

    public final java.util.Date fromTimestamp(Long p2)
    {
        if (p2 == null) {
            return 0;
        } else {
            return new java.util.Date(p2.longValue());
        }
    }
}
