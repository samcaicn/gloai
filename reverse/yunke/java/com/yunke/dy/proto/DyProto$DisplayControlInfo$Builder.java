package com.yunke.dy.proto;
public final class DyProto$DisplayControlInfo$Builder extends com.google.protobuf.GeneratedMessageLite$Builder implements com.yunke.dy.proto.DyProto$DisplayControlInfoOrBuilder {

    private DyProto$DisplayControlInfo$Builder()
    {
        super(com.yunke.dy.proto.DyProto$DisplayControlInfo.e());
        return;
    }

    public synthetic DyProto$DisplayControlInfo$Builder(com.yunke.dy.proto.a p1)
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$DisplayControlInfo$Builder clearShowIcons()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DisplayControlInfo.a(((com.yunke.dy.proto.DyProto$DisplayControlInfo) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$DisplayControlInfo$Builder clearShowText()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DisplayControlInfo.b(((com.yunke.dy.proto.DyProto$DisplayControlInfo) this.instance));
        return this;
    }

    public boolean getShowIcons()
    {
        return ((com.yunke.dy.proto.DyProto$DisplayControlInfo) this.instance).getShowIcons();
    }

    public boolean getShowText()
    {
        return ((com.yunke.dy.proto.DyProto$DisplayControlInfo) this.instance).getShowText();
    }

    public com.yunke.dy.proto.DyProto$DisplayControlInfo$Builder setShowIcons(boolean p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DisplayControlInfo.c(((com.yunke.dy.proto.DyProto$DisplayControlInfo) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DisplayControlInfo$Builder setShowText(boolean p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DisplayControlInfo.d(((com.yunke.dy.proto.DyProto$DisplayControlInfo) this.instance), p2);
        return this;
    }
}
