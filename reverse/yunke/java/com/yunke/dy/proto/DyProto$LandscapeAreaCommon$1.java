package com.yunke.dy.proto;
 class DyProto$LandscapeAreaCommon$1 implements com.google.protobuf.Internal$ListAdapter$Converter {

    public DyProto$LandscapeAreaCommon$1()
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$CommentTypeTag convert(Integer p1)
    {
        com.yunke.dy.proto.DyProto$CommentTypeTag v0_1 = com.yunke.dy.proto.DyProto$CommentTypeTag.forNumber(p1.intValue());
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$CommentTypeTag.UNRECOGNIZED;
        }
        return v0_1;
    }

    public bridge synthetic Object convert(Object p1)
    {
        return this.convert(((Integer) p1));
    }
}
