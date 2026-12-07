package com.yunke.auxiliary.bean;
public final enum class CodeEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.auxiliary.bean.CodeEnum[] $VALUES;
    public static final enum com.yunke.auxiliary.bean.CodeEnum ASR_ERROR_TO_HANDLE;
    public static final enum com.yunke.auxiliary.bean.CodeEnum ASR_FAIL_TO_START;
    public static final enum com.yunke.auxiliary.bean.CodeEnum ASR_TOKEN_ERROR;
    public static final enum com.yunke.auxiliary.bean.CodeEnum INITIALIZATION_FAILED;

    private static final synthetic com.yunke.auxiliary.bean.CodeEnum[] $values()
    {
        return new com.yunke.auxiliary.bean.CodeEnum[] {com.yunke.auxiliary.bean.CodeEnum.INITIALIZATION_FAILED, com.yunke.auxiliary.bean.CodeEnum.ASR_TOKEN_ERROR, com.yunke.auxiliary.bean.CodeEnum.ASR_FAIL_TO_START, com.yunke.auxiliary.bean.CodeEnum.ASR_ERROR_TO_HANDLE});
    }

    static CodeEnum()
    {
        com.yunke.auxiliary.bean.CodeEnum.INITIALIZATION_FAILED = new com.yunke.auxiliary.bean.CodeEnum("INITIALIZATION_FAILED", 0);
        com.yunke.auxiliary.bean.CodeEnum.ASR_TOKEN_ERROR = new com.yunke.auxiliary.bean.CodeEnum("ASR_TOKEN_ERROR", 1);
        com.yunke.auxiliary.bean.CodeEnum.ASR_FAIL_TO_START = new com.yunke.auxiliary.bean.CodeEnum("ASR_FAIL_TO_START", 2);
        com.yunke.auxiliary.bean.CodeEnum.ASR_ERROR_TO_HANDLE = new com.yunke.auxiliary.bean.CodeEnum("ASR_ERROR_TO_HANDLE", 3);
        kotlin.enums.EnumEntries v0_5 = com.yunke.auxiliary.bean.CodeEnum.$values();
        com.yunke.auxiliary.bean.CodeEnum.$VALUES = v0_5;
        com.yunke.auxiliary.bean.CodeEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(((Enum[]) v0_5));
        return;
    }

    private CodeEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.auxiliary.bean.CodeEnum.$ENTRIES;
    }

    public static com.yunke.auxiliary.bean.CodeEnum valueOf(String p1)
    {
        return ((com.yunke.auxiliary.bean.CodeEnum) Enum.valueOf(com.yunke.auxiliary.bean.CodeEnum, p1));
    }

    public static com.yunke.auxiliary.bean.CodeEnum[] values()
    {
        return ((com.yunke.auxiliary.bean.CodeEnum[]) com.yunke.auxiliary.bean.CodeEnum.$VALUES.clone());
    }
}
