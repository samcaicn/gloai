package com.yunke.dy.proto;
public final class DyProto$ControlMessage$Builder extends com.google.protobuf.GeneratedMessageLite$Builder implements com.yunke.dy.proto.DyProto$ControlMessageOrBuilder {

    private DyProto$ControlMessage$Builder()
    {
        super(com.yunke.dy.proto.DyProto$ControlMessage.f());
        return;
    }

    public synthetic DyProto$ControlMessage$Builder(com.yunke.dy.proto.a p1)
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$ControlMessage$Builder clearCommon()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$ControlMessage.a(((com.yunke.dy.proto.DyProto$ControlMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$ControlMessage$Builder clearStatus()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$ControlMessage.b(((com.yunke.dy.proto.DyProto$ControlMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$Common getCommon()
    {
        return ((com.yunke.dy.proto.DyProto$ControlMessage) this.instance).getCommon();
    }

    public int getStatus()
    {
        return ((com.yunke.dy.proto.DyProto$ControlMessage) this.instance).getStatus();
    }

    public boolean hasCommon()
    {
        return ((com.yunke.dy.proto.DyProto$ControlMessage) this.instance).hasCommon();
    }

    public com.yunke.dy.proto.DyProto$ControlMessage$Builder mergeCommon(com.yunke.dy.proto.DyProto$Common p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$ControlMessage.c(((com.yunke.dy.proto.DyProto$ControlMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$ControlMessage$Builder setCommon(com.yunke.dy.proto.DyProto$Common$Builder p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$ControlMessage.d(((com.yunke.dy.proto.DyProto$ControlMessage) this.instance), ((com.yunke.dy.proto.DyProto$Common) p2.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$ControlMessage$Builder setCommon(com.yunke.dy.proto.DyProto$Common p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$ControlMessage.d(((com.yunke.dy.proto.DyProto$ControlMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$ControlMessage$Builder setStatus(int p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$ControlMessage.e(((com.yunke.dy.proto.DyProto$ControlMessage) this.instance), p2);
        return this;
    }
}
