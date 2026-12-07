package com.yunke.common.net.entity;
public final enum class MaterialTypeEnum extends java.lang.Enum {
    private static final synthetic com.yunke.common.net.entity.MaterialTypeEnum[] $VALUES;
    public static final enum com.yunke.common.net.entity.MaterialTypeEnum TYPE_ALL;
    public static final enum com.yunke.common.net.entity.MaterialTypeEnum TYPE_FILE;
    public static final enum com.yunke.common.net.entity.MaterialTypeEnum TYPE_LINK;
    public static final enum com.yunke.common.net.entity.MaterialTypeEnum TYPE_PIC;
    public static final enum com.yunke.common.net.entity.MaterialTypeEnum TYPE_TEXT;
    public static final enum com.yunke.common.net.entity.MaterialTypeEnum TYPE_VIDEO;
    private int type;
    private String typeName;

    private static synthetic com.yunke.common.net.entity.MaterialTypeEnum[] $values()
    {
        com.yunke.common.net.entity.MaterialTypeEnum v2 = com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC;
        com.yunke.common.net.entity.MaterialTypeEnum v4 = com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK;
        return new com.yunke.common.net.entity.MaterialTypeEnum[] {com.yunke.common.net.entity.MaterialTypeEnum.TYPE_ALL, com.yunke.common.net.entity.MaterialTypeEnum.TYPE_FILE});
    }

    static MaterialTypeEnum()
    {
        com.yunke.common.net.entity.MaterialTypeEnum.TYPE_ALL = new com.yunke.common.net.entity.MaterialTypeEnum("TYPE_ALL", 0, 0, "全部");
        com.yunke.common.net.entity.MaterialTypeEnum.TYPE_TEXT = new com.yunke.common.net.entity.MaterialTypeEnum("TYPE_TEXT", 1, 1, "文本");
        com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC = new com.yunke.common.net.entity.MaterialTypeEnum("TYPE_PIC", 2, 2, "图片");
        com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO = new com.yunke.common.net.entity.MaterialTypeEnum("TYPE_VIDEO", 3, 3, "视频");
        com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK = new com.yunke.common.net.entity.MaterialTypeEnum("TYPE_LINK", 4, 4, "链接");
        com.yunke.common.net.entity.MaterialTypeEnum.TYPE_FILE = new com.yunke.common.net.entity.MaterialTypeEnum("TYPE_FILE", 5, 5, "文件");
        com.yunke.common.net.entity.MaterialTypeEnum.$VALUES = com.yunke.common.net.entity.MaterialTypeEnum.$values();
        return;
    }

    private MaterialTypeEnum(String p1, int p2, int p3, String p4)
    {
        super(p1, p2);
        super.type = p3;
        super.typeName = p4;
        return;
    }

    public static com.yunke.common.net.entity.MaterialTypeEnum obtainByType(int p5)
    {
        com.yunke.common.net.entity.MaterialTypeEnum[] v0 = com.yunke.common.net.entity.MaterialTypeEnum.values();
        int v2 = 0;
        while (v2 < v0.length) {
            int v3_1 = v0[v2];
            if (v3_1.getType() != p5) {
                if (p5 != 8) {
                    v2++;
                } else {
                    return com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK;
                }
            } else {
                return v3_1;
            }
        }
        return com.yunke.common.net.entity.MaterialTypeEnum.TYPE_TEXT;
    }

    public static com.yunke.common.net.entity.MaterialTypeEnum valueOf(String p1)
    {
        return ((com.yunke.common.net.entity.MaterialTypeEnum) Enum.valueOf(com.yunke.common.net.entity.MaterialTypeEnum, p1));
    }

    public static com.yunke.common.net.entity.MaterialTypeEnum[] values()
    {
        return ((com.yunke.common.net.entity.MaterialTypeEnum[]) com.yunke.common.net.entity.MaterialTypeEnum.$VALUES.clone());
    }

    public int getType()
    {
        return this.type;
    }

    public String getTypeName()
    {
        return this.typeName;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public void setTypeName(String p1)
    {
        this.typeName = p1;
        return;
    }
}
