package com.yunke.dy.proto;
public final class DyProto$HeadersList$Builder extends com.google.protobuf.GeneratedMessageLite$Builder implements com.yunke.dy.proto.DyProto$HeadersListOrBuilder {

    private DyProto$HeadersList$Builder()
    {
        super(com.yunke.dy.proto.DyProto$HeadersList.g());
        return;
    }

    public synthetic DyProto$HeadersList$Builder(com.yunke.dy.proto.a p1)
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$HeadersList$Builder clearKey()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$HeadersList.a(((com.yunke.dy.proto.DyProto$HeadersList) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$HeadersList$Builder clearValue()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$HeadersList.b(((com.yunke.dy.proto.DyProto$HeadersList) this.instance));
        return this;
    }

    public String getKey()
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) this.instance).getKey();
    }

    public com.google.protobuf.ByteString getKeyBytes()
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) this.instance).getKeyBytes();
    }

    public String getValue()
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) this.instance).getValue();
    }

    public com.google.protobuf.ByteString getValueBytes()
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) this.instance).getValueBytes();
    }

    public com.yunke.dy.proto.DyProto$HeadersList$Builder setKey(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$HeadersList.c(((com.yunke.dy.proto.DyProto$HeadersList) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$HeadersList$Builder setKeyBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$HeadersList.d(((com.yunke.dy.proto.DyProto$HeadersList) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$HeadersList$Builder setValue(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$HeadersList.e(((com.yunke.dy.proto.DyProto$HeadersList) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$HeadersList$Builder setValueBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$HeadersList.f(((com.yunke.dy.proto.DyProto$HeadersList) this.instance), p2);
        return this;
    }
}
