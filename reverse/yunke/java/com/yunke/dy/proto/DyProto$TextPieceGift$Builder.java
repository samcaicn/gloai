package com.yunke.dy.proto;
public final class DyProto$TextPieceGift$Builder extends com.google.protobuf.GeneratedMessageLite$Builder implements com.yunke.dy.proto.DyProto$TextPieceGiftOrBuilder {

    private DyProto$TextPieceGift$Builder()
    {
        super(com.yunke.dy.proto.DyProto$TextPieceGift.f());
        return;
    }

    public synthetic DyProto$TextPieceGift$Builder(com.yunke.dy.proto.a p1)
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$TextPieceGift$Builder clearGiftId()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceGift.a(((com.yunke.dy.proto.DyProto$TextPieceGift) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextPieceGift$Builder clearNameRef()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceGift.b(((com.yunke.dy.proto.DyProto$TextPieceGift) this.instance));
        return this;
    }

    public long getGiftId()
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceGift) this.instance).getGiftId();
    }

    public com.yunke.dy.proto.DyProto$PatternRef getNameRef()
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceGift) this.instance).getNameRef();
    }

    public boolean hasNameRef()
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceGift) this.instance).hasNameRef();
    }

    public com.yunke.dy.proto.DyProto$TextPieceGift$Builder mergeNameRef(com.yunke.dy.proto.DyProto$PatternRef p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceGift.c(((com.yunke.dy.proto.DyProto$TextPieceGift) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextPieceGift$Builder setGiftId(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceGift.d(((com.yunke.dy.proto.DyProto$TextPieceGift) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextPieceGift$Builder setNameRef(com.yunke.dy.proto.DyProto$PatternRef$Builder p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceGift.e(((com.yunke.dy.proto.DyProto$TextPieceGift) this.instance), ((com.yunke.dy.proto.DyProto$PatternRef) p2.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextPieceGift$Builder setNameRef(com.yunke.dy.proto.DyProto$PatternRef p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceGift.e(((com.yunke.dy.proto.DyProto$TextPieceGift) this.instance), p2);
        return this;
    }
}
