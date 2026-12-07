package com.yunke.dy.proto;
public final class DyProto$CommonTextMessage$Builder extends com.google.protobuf.GeneratedMessageLite$Builder implements com.yunke.dy.proto.DyProto$CommonTextMessageOrBuilder {

    private DyProto$CommonTextMessage$Builder()
    {
        super(com.yunke.dy.proto.DyProto$CommonTextMessage.j());
        return;
    }

    public synthetic DyProto$CommonTextMessage$Builder(com.yunke.dy.proto.a p1)
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$CommonTextMessage$Builder clearCommon()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$CommonTextMessage.a(((com.yunke.dy.proto.DyProto$CommonTextMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$CommonTextMessage$Builder clearScene()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$CommonTextMessage.b(((com.yunke.dy.proto.DyProto$CommonTextMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$CommonTextMessage$Builder clearUser()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$CommonTextMessage.c(((com.yunke.dy.proto.DyProto$CommonTextMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$Common getCommon()
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) this.instance).getCommon();
    }

    public String getScene()
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) this.instance).getScene();
    }

    public com.google.protobuf.ByteString getSceneBytes()
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) this.instance).getSceneBytes();
    }

    public com.yunke.dy.proto.DyProto$User getUser()
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) this.instance).getUser();
    }

    public boolean hasCommon()
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) this.instance).hasCommon();
    }

    public boolean hasUser()
    {
        return ((com.yunke.dy.proto.DyProto$CommonTextMessage) this.instance).hasUser();
    }

    public com.yunke.dy.proto.DyProto$CommonTextMessage$Builder mergeCommon(com.yunke.dy.proto.DyProto$Common p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$CommonTextMessage.d(((com.yunke.dy.proto.DyProto$CommonTextMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$CommonTextMessage$Builder mergeUser(com.yunke.dy.proto.DyProto$User p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$CommonTextMessage.e(((com.yunke.dy.proto.DyProto$CommonTextMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$CommonTextMessage$Builder setCommon(com.yunke.dy.proto.DyProto$Common$Builder p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$CommonTextMessage.f(((com.yunke.dy.proto.DyProto$CommonTextMessage) this.instance), ((com.yunke.dy.proto.DyProto$Common) p2.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$CommonTextMessage$Builder setCommon(com.yunke.dy.proto.DyProto$Common p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$CommonTextMessage.f(((com.yunke.dy.proto.DyProto$CommonTextMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$CommonTextMessage$Builder setScene(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$CommonTextMessage.g(((com.yunke.dy.proto.DyProto$CommonTextMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$CommonTextMessage$Builder setSceneBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$CommonTextMessage.h(((com.yunke.dy.proto.DyProto$CommonTextMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$CommonTextMessage$Builder setUser(com.yunke.dy.proto.DyProto$User$Builder p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$CommonTextMessage.i(((com.yunke.dy.proto.DyProto$CommonTextMessage) this.instance), ((com.yunke.dy.proto.DyProto$User) p2.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$CommonTextMessage$Builder setUser(com.yunke.dy.proto.DyProto$User p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$CommonTextMessage.i(((com.yunke.dy.proto.DyProto$CommonTextMessage) this.instance), p2);
        return this;
    }
}
