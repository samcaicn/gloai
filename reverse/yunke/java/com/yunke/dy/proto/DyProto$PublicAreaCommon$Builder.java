package com.yunke.dy.proto;
public final class DyProto$PublicAreaCommon$Builder extends com.google.protobuf.GeneratedMessageLite$Builder implements com.yunke.dy.proto.DyProto$PublicAreaCommonOrBuilder {

    private DyProto$PublicAreaCommon$Builder()
    {
        super(com.yunke.dy.proto.DyProto$PublicAreaCommon.h());
        return;
    }

    public synthetic DyProto$PublicAreaCommon$Builder(com.yunke.dy.proto.a p1)
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder clearUserConsumeInRoom()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PublicAreaCommon.a(((com.yunke.dy.proto.DyProto$PublicAreaCommon) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder clearUserLabel()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PublicAreaCommon.b(((com.yunke.dy.proto.DyProto$PublicAreaCommon) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder clearUserSendGiftCntInRoom()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PublicAreaCommon.c(((com.yunke.dy.proto.DyProto$PublicAreaCommon) this.instance));
        return this;
    }

    public long getUserConsumeInRoom()
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon) this.instance).getUserConsumeInRoom();
    }

    public com.yunke.dy.proto.DyProto$Image getUserLabel()
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon) this.instance).getUserLabel();
    }

    public long getUserSendGiftCntInRoom()
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon) this.instance).getUserSendGiftCntInRoom();
    }

    public boolean hasUserLabel()
    {
        return ((com.yunke.dy.proto.DyProto$PublicAreaCommon) this.instance).hasUserLabel();
    }

    public com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder mergeUserLabel(com.yunke.dy.proto.DyProto$Image p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PublicAreaCommon.d(((com.yunke.dy.proto.DyProto$PublicAreaCommon) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder setUserConsumeInRoom(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PublicAreaCommon.e(((com.yunke.dy.proto.DyProto$PublicAreaCommon) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder setUserLabel(com.yunke.dy.proto.DyProto$Image$Builder p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PublicAreaCommon.f(((com.yunke.dy.proto.DyProto$PublicAreaCommon) this.instance), ((com.yunke.dy.proto.DyProto$Image) p2.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder setUserLabel(com.yunke.dy.proto.DyProto$Image p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PublicAreaCommon.f(((com.yunke.dy.proto.DyProto$PublicAreaCommon) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder setUserSendGiftCntInRoom(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PublicAreaCommon.g(((com.yunke.dy.proto.DyProto$PublicAreaCommon) this.instance), p2);
        return this;
    }
}
