package com.yunke.dy.proto;
public final class DyProto$SendMessageBody$Builder extends com.google.protobuf.GeneratedMessageLite$Builder implements com.yunke.dy.proto.DyProto$SendMessageBodyOrBuilder {

    private DyProto$SendMessageBody$Builder()
    {
        super(com.yunke.dy.proto.DyProto$SendMessageBody.y());
        return;
    }

    public synthetic DyProto$SendMessageBody$Builder(com.yunke.dy.proto.a p1)
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder addAllExt(Iterable p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.a(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder addExt(int p2, com.yunke.dy.proto.DyProto$ExtList$Builder p3)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.b(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2, ((com.yunke.dy.proto.DyProto$ExtList) p3.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder addExt(int p2, com.yunke.dy.proto.DyProto$ExtList p3)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.b(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2, p3);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder addExt(com.yunke.dy.proto.DyProto$ExtList$Builder p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.c(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), ((com.yunke.dy.proto.DyProto$ExtList) p2.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder addExt(com.yunke.dy.proto.DyProto$ExtList p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.c(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder clearClientMessageId()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.d(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder clearContent()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.e(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder clearConversationId()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.f(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder clearConversationShortId()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.g(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder clearConversationType()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.h(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder clearExt()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.i(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder clearMessageType()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.j(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder clearTicket()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.k(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance));
        return this;
    }

    public String getClientMessageId()
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance).getClientMessageId();
    }

    public com.google.protobuf.ByteString getClientMessageIdBytes()
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance).getClientMessageIdBytes();
    }

    public String getContent()
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance).getContent();
    }

    public com.google.protobuf.ByteString getContentBytes()
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance).getContentBytes();
    }

    public String getConversationId()
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance).getConversationId();
    }

    public com.google.protobuf.ByteString getConversationIdBytes()
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance).getConversationIdBytes();
    }

    public long getConversationShortId()
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance).getConversationShortId();
    }

    public int getConversationType()
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance).getConversationType();
    }

    public com.yunke.dy.proto.DyProto$ExtList getExt(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance).getExt(p1);
    }

    public int getExtCount()
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance).getExtCount();
    }

    public java.util.List getExtList()
    {
        return java.util.Collections.unmodifiableList(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance).getExtList());
    }

    public int getMessageType()
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance).getMessageType();
    }

    public String getTicket()
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance).getTicket();
    }

    public com.google.protobuf.ByteString getTicketBytes()
    {
        return ((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance).getTicketBytes();
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder removeExt(int p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.l(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder setClientMessageId(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.m(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder setClientMessageIdBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.n(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder setContent(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.o(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder setContentBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.p(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder setConversationId(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.q(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder setConversationIdBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.r(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder setConversationShortId(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.s(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder setConversationType(int p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.t(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder setExt(int p2, com.yunke.dy.proto.DyProto$ExtList$Builder p3)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.u(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2, ((com.yunke.dy.proto.DyProto$ExtList) p3.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder setExt(int p2, com.yunke.dy.proto.DyProto$ExtList p3)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.u(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2, p3);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder setMessageType(int p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.v(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder setTicket(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.w(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody$Builder setTicketBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$SendMessageBody.x(((com.yunke.dy.proto.DyProto$SendMessageBody) this.instance), p2);
        return this;
    }
}
