package com.yunke.dy.proto;
public final class DyProto$ExtList$Builder extends com.google.protobuf.GeneratedMessageLite$Builder implements com.yunke.dy.proto.DyProto$ExtListOrBuilder {

    private DyProto$ExtList$Builder()
    {
        super(com.yunke.dy.proto.DyProto$ExtList.g());
        return;
    }

    public synthetic DyProto$ExtList$Builder(com.yunke.dy.proto.a p1)
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$ExtList$Builder clearKey()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$ExtList.a(((com.yunke.dy.proto.DyProto$ExtList) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$ExtList$Builder clearValue()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$ExtList.b(((com.yunke.dy.proto.DyProto$ExtList) this.instance));
        return this;
    }

    public String getKey()
    {
        return ((com.yunke.dy.proto.DyProto$ExtList) this.instance).getKey();
    }

    public com.google.protobuf.ByteString getKeyBytes()
    {
        return ((com.yunke.dy.proto.DyProto$ExtList) this.instance).getKeyBytes();
    }

    public String getValue()
    {
        return ((com.yunke.dy.proto.DyProto$ExtList) this.instance).getValue();
    }

    public com.google.protobuf.ByteString getValueBytes()
    {
        return ((com.yunke.dy.proto.DyProto$ExtList) this.instance).getValueBytes();
    }

    public com.yunke.dy.proto.DyProto$ExtList$Builder setKey(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$ExtList.c(((com.yunke.dy.proto.DyProto$ExtList) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$ExtList$Builder setKeyBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$ExtList.d(((com.yunke.dy.proto.DyProto$ExtList) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$ExtList$Builder setValue(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$ExtList.e(((com.yunke.dy.proto.DyProto$ExtList) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$ExtList$Builder setValueBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$ExtList.f(((com.yunke.dy.proto.DyProto$ExtList) this.instance), p2);
        return this;
    }
}
