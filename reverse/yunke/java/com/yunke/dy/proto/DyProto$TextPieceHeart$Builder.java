package com.yunke.dy.proto;
public final class DyProto$TextPieceHeart$Builder extends com.google.protobuf.GeneratedMessageLite$Builder implements com.yunke.dy.proto.DyProto$TextPieceHeartOrBuilder {

    private DyProto$TextPieceHeart$Builder()
    {
        super(com.yunke.dy.proto.DyProto$TextPieceHeart.d());
        return;
    }

    public synthetic DyProto$TextPieceHeart$Builder(com.yunke.dy.proto.a p1)
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$TextPieceHeart$Builder clearColor()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceHeart.a(((com.yunke.dy.proto.DyProto$TextPieceHeart) this.instance));
        return this;
    }

    public String getColor()
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceHeart) this.instance).getColor();
    }

    public com.google.protobuf.ByteString getColorBytes()
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceHeart) this.instance).getColorBytes();
    }

    public com.yunke.dy.proto.DyProto$TextPieceHeart$Builder setColor(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceHeart.b(((com.yunke.dy.proto.DyProto$TextPieceHeart) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextPieceHeart$Builder setColorBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceHeart.c(((com.yunke.dy.proto.DyProto$TextPieceHeart) this.instance), p2);
        return this;
    }
}
