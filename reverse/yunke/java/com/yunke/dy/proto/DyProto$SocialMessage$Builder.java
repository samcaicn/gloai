package com.yunke.dy.proto;
public final class DyProto$SocialMessage$Builder extends com.google.protobuf.GeneratedMessageLite$Builder implements com.yunke.dy.proto.DyProto$SocialMessageOrBuilder {

    private DyProto$SocialMessage$Builder()
    {
        super(com.yunke.dy.proto.DyProto$SocialMessage.s());
        return;
    }

    public synthetic DyProto$SocialMessage$Builder(com.yunke.dy.proto.a p1)
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder clearAction()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.a(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder clearCommon()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.b(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder clearFollowCount()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.c(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder clearPublicAreaCommon()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.d(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder clearShareTarget()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.e(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder clearShareType()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.f(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder clearUser()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.g(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance));
        return this;
    }

    public long getAction()
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) this.instance).getAction();
    }

    public com.yunke.dy.proto.DyProto$Common getCommon()
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) this.instance).getCommon();
    }

    public long getFollowCount()
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) this.instance).getFollowCount();
    }

    public com.yunke.dy.proto.DyProto$PublicAreaCommon getPublicAreaCommon()
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) this.instance).getPublicAreaCommon();
    }

    public String getShareTarget()
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) this.instance).getShareTarget();
    }

    public com.google.protobuf.ByteString getShareTargetBytes()
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) this.instance).getShareTargetBytes();
    }

    public long getShareType()
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) this.instance).getShareType();
    }

    public com.yunke.dy.proto.DyProto$User getUser()
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) this.instance).getUser();
    }

    public boolean hasCommon()
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) this.instance).hasCommon();
    }

    public boolean hasPublicAreaCommon()
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) this.instance).hasPublicAreaCommon();
    }

    public boolean hasUser()
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) this.instance).hasUser();
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder mergeCommon(com.yunke.dy.proto.DyProto$Common p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.h(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder mergePublicAreaCommon(com.yunke.dy.proto.DyProto$PublicAreaCommon p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.i(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder mergeUser(com.yunke.dy.proto.DyProto$User p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.j(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder setAction(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.k(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder setCommon(com.yunke.dy.proto.DyProto$Common$Builder p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.l(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance), ((com.yunke.dy.proto.DyProto$Common) p2.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder setCommon(com.yunke.dy.proto.DyProto$Common p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.l(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder setFollowCount(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.m(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder setPublicAreaCommon(com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.n(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance), ((com.yunke.dy.proto.DyProto$PublicAreaCommon) p2.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder setPublicAreaCommon(com.yunke.dy.proto.DyProto$PublicAreaCommon p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.n(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder setShareTarget(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.o(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder setShareTargetBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.p(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder setShareType(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.q(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder setUser(com.yunke.dy.proto.DyProto$User$Builder p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.r(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance), ((com.yunke.dy.proto.DyProto$User) p2.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SocialMessage$Builder setUser(com.yunke.dy.proto.DyProto$User p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SocialMessage.r(((com.yunke.dy.proto.DyProto$SocialMessage) this.instance), p2);
        return this;
    }
}
