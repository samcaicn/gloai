package com.yunke.module_auxiliary.bean;
public final enum class CodeEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_auxiliary.bean.CodeEnum[] $VALUES;
    public static final enum com.yunke.module_auxiliary.bean.CodeEnum ASR_FAIL_TO_START;
    public static final enum com.yunke.module_auxiliary.bean.CodeEnum ASR_TOKEN_ERROR;
    public static final enum com.yunke.module_auxiliary.bean.CodeEnum INITIALIZATION_FAILED;

    private static final synthetic com.yunke.module_auxiliary.bean.CodeEnum[] $values()
    {
        com.yunke.module_auxiliary.bean.CodeEnum[] v0_1 = new com.yunke.module_auxiliary.bean.CodeEnum[3];
        v0_1[0] = com.yunke.module_auxiliary.bean.CodeEnum.INITIALIZATION_FAILED;
        v0_1[1] = com.yunke.module_auxiliary.bean.CodeEnum.ASR_TOKEN_ERROR;
        v0_1[2] = com.yunke.module_auxiliary.bean.CodeEnum.ASR_FAIL_TO_START;
        return v0_1;
    }

    public static CodeEnum()
    {
        com.yunke.module_auxiliary.bean.CodeEnum.INITIALIZATION_FAILED = new com.yunke.module_auxiliary.bean.CodeEnum("INITIALIZATION_FAILED", 0);
        com.yunke.module_auxiliary.bean.CodeEnum.ASR_TOKEN_ERROR = new com.yunke.module_auxiliary.bean.CodeEnum("ASR_TOKEN_ERROR", 1);
        com.yunke.module_auxiliary.bean.CodeEnum.ASR_FAIL_TO_START = new com.yunke.module_auxiliary.bean.CodeEnum("ASR_FAIL_TO_START", 2);
        kotlin.enums.EnumEntries v0_3 = com.yunke.module_auxiliary.bean.CodeEnum.$values();
        com.yunke.module_auxiliary.bean.CodeEnum.$VALUES = v0_3;
        com.yunke.module_auxiliary.bean.CodeEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_3);
        return;
    }

    private CodeEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_auxiliary.bean.CodeEnum.$ENTRIES;
    }

    public static com.yunke.module_auxiliary.bean.CodeEnum valueOf(String p1)
    {
        return ((com.yunke.module_auxiliary.bean.CodeEnum) Enum.valueOf(com.yunke.module_auxiliary.bean.CodeEnum, p1));
    }

    public static com.yunke.module_auxiliary.bean.CodeEnum[] values()
    {
        return ((com.yunke.module_auxiliary.bean.CodeEnum[]) com.yunke.module_auxiliary.bean.CodeEnum.$VALUES.clone());
    }
}
