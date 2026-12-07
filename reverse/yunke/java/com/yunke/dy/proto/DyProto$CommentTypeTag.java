package com.yunke.dy.proto;
public final enum class DyProto$CommentTypeTag extends java.lang.Enum implements com.google.protobuf.Internal$EnumLite {
    private static final synthetic com.yunke.dy.proto.DyProto$CommentTypeTag[] $VALUES = None;
    public static final enum com.yunke.dy.proto.DyProto$CommentTypeTag COMMENTTYPETAGSTAR = None;
    public static final int COMMENTTYPETAGSTAR_VALUE = 1;
    public static final enum com.yunke.dy.proto.DyProto$CommentTypeTag COMMENTTYPETAGUNKNOWN;
    public static final int COMMENTTYPETAGUNKNOWN_VALUE;
    public static final enum com.yunke.dy.proto.DyProto$CommentTypeTag UNRECOGNIZED;
    private static final com.google.protobuf.Internal$EnumLiteMap internalValueMap;
    private final int value;

    private static synthetic com.yunke.dy.proto.DyProto$CommentTypeTag[] $values()
    {
        return new com.yunke.dy.proto.DyProto$CommentTypeTag[] {com.yunke.dy.proto.DyProto$CommentTypeTag.COMMENTTYPETAGUNKNOWN, com.yunke.dy.proto.DyProto$CommentTypeTag.COMMENTTYPETAGSTAR, com.yunke.dy.proto.DyProto$CommentTypeTag.UNRECOGNIZED});
    }

    static DyProto$CommentTypeTag()
    {
        com.yunke.dy.proto.DyProto$CommentTypeTag.COMMENTTYPETAGUNKNOWN = new com.yunke.dy.proto.DyProto$CommentTypeTag("COMMENTTYPETAGUNKNOWN", 0, 0);
        com.yunke.dy.proto.DyProto$CommentTypeTag.COMMENTTYPETAGSTAR = new com.yunke.dy.proto.DyProto$CommentTypeTag("COMMENTTYPETAGSTAR", 1, 1);
        com.yunke.dy.proto.DyProto$CommentTypeTag.UNRECOGNIZED = new com.yunke.dy.proto.DyProto$CommentTypeTag("UNRECOGNIZED", 2, -1);
        com.yunke.dy.proto.DyProto$CommentTypeTag.$VALUES = com.yunke.dy.proto.DyProto$CommentTypeTag.$values();
        com.yunke.dy.proto.DyProto$CommentTypeTag.internalValueMap = new com.yunke.dy.proto.DyProto$CommentTypeTag$1();
        return;
    }

    private DyProto$CommentTypeTag(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.value = p3;
        return;
    }

    public static com.yunke.dy.proto.DyProto$CommentTypeTag forNumber(int p1)
    {
        if (p1 == null) {
            return com.yunke.dy.proto.DyProto$CommentTypeTag.COMMENTTYPETAGUNKNOWN;
        } else {
            if (p1 == 1) {
                return com.yunke.dy.proto.DyProto$CommentTypeTag.COMMENTTYPETAGSTAR;
            } else {
                return 0;
            }
        }
    }

    public static com.google.protobuf.Internal$EnumLiteMap internalGetValueMap()
    {
        return com.yunke.dy.proto.DyProto$CommentTypeTag.internalValueMap;
    }

    public static com.google.protobuf.Internal$EnumVerifier internalGetVerifier()
    {
        return com.yunke.dy.proto.DyProto$CommentTypeTag$CommentTypeTagVerifier.INSTANCE;
    }

    public static com.yunke.dy.proto.DyProto$CommentTypeTag valueOf(int p0)
    {
        return com.yunke.dy.proto.DyProto$CommentTypeTag.forNumber(p0);
    }

    public static com.yunke.dy.proto.DyProto$CommentTypeTag valueOf(String p1)
    {
        return ((com.yunke.dy.proto.DyProto$CommentTypeTag) Enum.valueOf(com.yunke.dy.proto.DyProto$CommentTypeTag, p1));
    }

    public static com.yunke.dy.proto.DyProto$CommentTypeTag[] values()
    {
        return ((com.yunke.dy.proto.DyProto$CommentTypeTag[]) com.yunke.dy.proto.DyProto$CommentTypeTag.$VALUES.clone());
    }

    public final int getNumber()
    {
        if (this == com.yunke.dy.proto.DyProto$CommentTypeTag.UNRECOGNIZED) {
            IllegalArgumentException v1_1 = new IllegalArgumentException;
            v1_1("Can\'t get the number of an unknown enum value.");
            throw v1_1;
        } else {
            return this.value;
        }
    }
}
