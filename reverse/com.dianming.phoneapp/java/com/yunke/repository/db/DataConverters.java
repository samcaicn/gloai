package com.yunke.repository.db;
public final class DataConverters {

    public DataConverters()
    {
        return;
    }

    public final Long dateToTimestamp(java.util.Date p3)
    {
        if (p3 == 0) {
            return 0;
        } else {
            return Long.valueOf(p3.getTime());
        }
    }

    public final java.util.Date fromTimestamp(Long p3)
    {
        if (p3 == 0) {
            return 0;
        } else {
            return new java.util.Date(p3.longValue());
        }
    }
}
