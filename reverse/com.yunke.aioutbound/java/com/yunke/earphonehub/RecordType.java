package com.yunke.earphonehub;
public final class RecordType {
    public static final int AMBIENT = 2;
    public static final int CALL = 1;
    public static final com.yunke.earphonehub.RecordType INSTANCE;

    static RecordType()
    {
        com.yunke.earphonehub.RecordType.INSTANCE = new com.yunke.earphonehub.RecordType();
        return;
    }

    private RecordType()
    {
        return;
    }

    public final boolean isValid(int p2)
    {
        this = 1;
        if ((p2 != 1) && (p2 != 2)) {
            this = 0;
        }
        return this;
    }

    public final String name(int p2)
    {
        if (p2 == 1) {
            return "CALL";
        } else {
            if (p2 == 2) {
                return "AMBIENT";
            } else {
                return qq0.f(p2, "UNKNOWN(", ")");
            }
        }
    }
}
