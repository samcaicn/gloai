package com.yunke.dy.proto;
final class DyProto$CommentTypeTag$CommentTypeTagVerifier implements com.google.protobuf.Internal$EnumVerifier {
    static final com.google.protobuf.Internal$EnumVerifier INSTANCE;

    static DyProto$CommentTypeTag$CommentTypeTagVerifier()
    {
        com.yunke.dy.proto.DyProto$CommentTypeTag$CommentTypeTagVerifier.INSTANCE = new com.yunke.dy.proto.DyProto$CommentTypeTag$CommentTypeTagVerifier();
        return;
    }

    private DyProto$CommentTypeTag$CommentTypeTagVerifier()
    {
        return;
    }

    public boolean isInRange(int p1)
    {
        if (com.yunke.dy.proto.DyProto$CommentTypeTag.forNumber(p1) == null) {
            return 0;
        } else {
            return 1;
        }
    }
}
