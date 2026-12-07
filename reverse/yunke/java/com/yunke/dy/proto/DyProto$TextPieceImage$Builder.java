package com.yunke.dy.proto;
public final class DyProto$TextPieceImage$Builder extends com.google.protobuf.GeneratedMessageLite$Builder implements com.yunke.dy.proto.DyProto$TextPieceImageOrBuilder {

    private DyProto$TextPieceImage$Builder()
    {
        super(com.yunke.dy.proto.DyProto$TextPieceImage.f());
        return;
    }

    public synthetic DyProto$TextPieceImage$Builder(com.yunke.dy.proto.a p1)
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$TextPieceImage$Builder clearImage()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceImage.a(((com.yunke.dy.proto.DyProto$TextPieceImage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextPieceImage$Builder clearScalingRate()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceImage.b(((com.yunke.dy.proto.DyProto$TextPieceImage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$Image getImage()
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceImage) this.instance).getImage();
    }

    public float getScalingRate()
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceImage) this.instance).getScalingRate();
    }

    public boolean hasImage()
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceImage) this.instance).hasImage();
    }

    public com.yunke.dy.proto.DyProto$TextPieceImage$Builder mergeImage(com.yunke.dy.proto.DyProto$Image p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceImage.c(((com.yunke.dy.proto.DyProto$TextPieceImage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextPieceImage$Builder setImage(com.yunke.dy.proto.DyProto$Image$Builder p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceImage.d(((com.yunke.dy.proto.DyProto$TextPieceImage) this.instance), ((com.yunke.dy.proto.DyProto$Image) p2.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextPieceImage$Builder setImage(com.yunke.dy.proto.DyProto$Image p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceImage.d(((com.yunke.dy.proto.DyProto$TextPieceImage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextPieceImage$Builder setScalingRate(float p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceImage.e(((com.yunke.dy.proto.DyProto$TextPieceImage) this.instance), p2);
        return this;
    }
}
