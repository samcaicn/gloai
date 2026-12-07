package com.yunke.dy.proto;
public final class DyProto$TextEffect$Builder extends com.google.protobuf.GeneratedMessageLite$Builder implements com.yunke.dy.proto.DyProto$TextEffectOrBuilder {

    private DyProto$TextEffect$Builder()
    {
        super(com.yunke.dy.proto.DyProto$TextEffect.g());
        return;
    }

    public synthetic DyProto$TextEffect$Builder(com.yunke.dy.proto.a p1)
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$TextEffect$Builder clearLandscape()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextEffect.a(((com.yunke.dy.proto.DyProto$TextEffect) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextEffect$Builder clearPortrait()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextEffect.b(((com.yunke.dy.proto.DyProto$TextEffect) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextEffectDetail getLandscape()
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect) this.instance).getLandscape();
    }

    public com.yunke.dy.proto.DyProto$TextEffectDetail getPortrait()
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect) this.instance).getPortrait();
    }

    public boolean hasLandscape()
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect) this.instance).hasLandscape();
    }

    public boolean hasPortrait()
    {
        return ((com.yunke.dy.proto.DyProto$TextEffect) this.instance).hasPortrait();
    }

    public com.yunke.dy.proto.DyProto$TextEffect$Builder mergeLandscape(com.yunke.dy.proto.DyProto$TextEffectDetail p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextEffect.c(((com.yunke.dy.proto.DyProto$TextEffect) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextEffect$Builder mergePortrait(com.yunke.dy.proto.DyProto$TextEffectDetail p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextEffect.d(((com.yunke.dy.proto.DyProto$TextEffect) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextEffect$Builder setLandscape(com.yunke.dy.proto.DyProto$TextEffectDetail$Builder p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextEffect.e(((com.yunke.dy.proto.DyProto$TextEffect) this.instance), ((com.yunke.dy.proto.DyProto$TextEffectDetail) p2.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextEffect$Builder setLandscape(com.yunke.dy.proto.DyProto$TextEffectDetail p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextEffect.e(((com.yunke.dy.proto.DyProto$TextEffect) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextEffect$Builder setPortrait(com.yunke.dy.proto.DyProto$TextEffectDetail$Builder p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextEffect.f(((com.yunke.dy.proto.DyProto$TextEffect) this.instance), ((com.yunke.dy.proto.DyProto$TextEffectDetail) p2.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$TextEffect$Builder setPortrait(com.yunke.dy.proto.DyProto$TextEffectDetail p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$TextEffect.f(((com.yunke.dy.proto.DyProto$TextEffect) this.instance), p2);
        return this;
    }
}
