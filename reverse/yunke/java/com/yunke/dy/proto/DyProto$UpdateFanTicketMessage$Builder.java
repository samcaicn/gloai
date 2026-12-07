package com.yunke.dy.proto;
public final class DyProto$UpdateFanTicketMessage$Builder extends com.google.protobuf.GeneratedMessageLite$Builder implements com.yunke.dy.proto.DyProto$UpdateFanTicketMessageOrBuilder {

    private DyProto$UpdateFanTicketMessage$Builder()
    {
        super(com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.k());
        return;
    }

    public synthetic DyProto$UpdateFanTicketMessage$Builder(com.yunke.dy.proto.a p1)
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$UpdateFanTicketMessage$Builder clearCommon()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.a(((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$UpdateFanTicketMessage$Builder clearForceUpdate()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.b(((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$UpdateFanTicketMessage$Builder clearRoomFanTicketCount()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.c(((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$UpdateFanTicketMessage$Builder clearRoomFanTicketCountText()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.d(((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$Common getCommon()
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) this.instance).getCommon();
    }

    public boolean getForceUpdate()
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) this.instance).getForceUpdate();
    }

    public long getRoomFanTicketCount()
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) this.instance).getRoomFanTicketCount();
    }

    public String getRoomFanTicketCountText()
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) this.instance).getRoomFanTicketCountText();
    }

    public com.google.protobuf.ByteString getRoomFanTicketCountTextBytes()
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) this.instance).getRoomFanTicketCountTextBytes();
    }

    public boolean hasCommon()
    {
        return ((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) this.instance).hasCommon();
    }

    public com.yunke.dy.proto.DyProto$UpdateFanTicketMessage$Builder mergeCommon(com.yunke.dy.proto.DyProto$Common p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.e(((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$UpdateFanTicketMessage$Builder setCommon(com.yunke.dy.proto.DyProto$Common$Builder p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.f(((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) this.instance), ((com.yunke.dy.proto.DyProto$Common) p2.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$UpdateFanTicketMessage$Builder setCommon(com.yunke.dy.proto.DyProto$Common p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.f(((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$UpdateFanTicketMessage$Builder setForceUpdate(boolean p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.g(((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$UpdateFanTicketMessage$Builder setRoomFanTicketCount(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.h(((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$UpdateFanTicketMessage$Builder setRoomFanTicketCountText(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.i(((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$UpdateFanTicketMessage$Builder setRoomFanTicketCountTextBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$UpdateFanTicketMessage.j(((com.yunke.dy.proto.DyProto$UpdateFanTicketMessage) this.instance), p2);
        return this;
    }
}
