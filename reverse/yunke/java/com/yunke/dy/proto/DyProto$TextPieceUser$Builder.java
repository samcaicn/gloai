package com.yunke.dy.proto;
public final class DyProto$TextPieceUser$Builder extends com.google.protobuf.GeneratedMessageLite$Builder implements com.yunke.dy.proto.DyProto$TextPieceUserOrBuilder {

    private DyProto$TextPieceUser$Builder()
    {
        super(com.yunke.dy.proto.DyProto$TextPieceUser.f());
        return;
    }

    public synthetic DyProto$TextPieceUser$Builder(com.yunke.dy.proto.a p1)
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$TextPieceUser$Builder clearUser()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceUser.a(((com.yunke.dy.proto.DyProto$TextPieceUser) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextPieceUser$Builder clearWithColon()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceUser.b(((com.yunke.dy.proto.DyProto$TextPieceUser) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$User getUser()
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceUser) this.instance).getUser();
    }

    public boolean getWithColon()
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceUser) this.instance).getWithColon();
    }

    public boolean hasUser()
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceUser) this.instance).hasUser();
    }

    public com.yunke.dy.proto.DyProto$TextPieceUser$Builder mergeUser(com.yunke.dy.proto.DyProto$User p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceUser.c(((com.yunke.dy.proto.DyProto$TextPieceUser) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextPieceUser$Builder setUser(com.yunke.dy.proto.DyProto$User$Builder p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceUser.d(((com.yunke.dy.proto.DyProto$TextPieceUser) this.instance), ((com.yunke.dy.proto.DyProto$User) p2.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextPieceUser$Builder setUser(com.yunke.dy.proto.DyProto$User p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceUser.d(((com.yunke.dy.proto.DyProto$TextPieceUser) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextPieceUser$Builder setWithColon(boolean p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextPieceUser.e(((com.yunke.dy.proto.DyProto$TextPieceUser) this.instance), p2);
        return this;
    }
}
