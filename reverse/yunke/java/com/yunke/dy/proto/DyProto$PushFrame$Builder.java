package com.yunke.dy.proto;
public final class DyProto$PushFrame$Builder extends com.google.protobuf.GeneratedMessageLite$Builder implements com.yunke.dy.proto.DyProto$PushFrameOrBuilder {

    private DyProto$PushFrame$Builder()
    {
        super(com.yunke.dy.proto.DyProto$PushFrame.w());
        return;
    }

    public synthetic DyProto$PushFrame$Builder(com.yunke.dy.proto.a p1)
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder addAllHeadersList(Iterable p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.a(((com.yunke.dy.proto.DyProto$PushFrame) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder addHeadersList(int p2, com.yunke.dy.proto.DyProto$HeadersList$Builder p3)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.b(((com.yunke.dy.proto.DyProto$PushFrame) this.instance), p2, ((com.yunke.dy.proto.DyProto$HeadersList) p3.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder addHeadersList(int p2, com.yunke.dy.proto.DyProto$HeadersList p3)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.b(((com.yunke.dy.proto.DyProto$PushFrame) this.instance), p2, p3);
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder addHeadersList(com.yunke.dy.proto.DyProto$HeadersList$Builder p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.c(((com.yunke.dy.proto.DyProto$PushFrame) this.instance), ((com.yunke.dy.proto.DyProto$HeadersList) p2.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder addHeadersList(com.yunke.dy.proto.DyProto$HeadersList p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.c(((com.yunke.dy.proto.DyProto$PushFrame) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder clearHeadersList()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.d(((com.yunke.dy.proto.DyProto$PushFrame) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder clearLogId()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.e(((com.yunke.dy.proto.DyProto$PushFrame) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder clearMethod()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.f(((com.yunke.dy.proto.DyProto$PushFrame) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder clearPayload()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.g(((com.yunke.dy.proto.DyProto$PushFrame) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder clearPayloadEncoding()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.h(((com.yunke.dy.proto.DyProto$PushFrame) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder clearPayloadType()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.i(((com.yunke.dy.proto.DyProto$PushFrame) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder clearSeqId()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.j(((com.yunke.dy.proto.DyProto$PushFrame) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder clearService()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.k(((com.yunke.dy.proto.DyProto$PushFrame) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$HeadersList getHeadersList(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) this.instance).getHeadersList(p1);
    }

    public int getHeadersListCount()
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) this.instance).getHeadersListCount();
    }

    public java.util.List getHeadersListList()
    {
        return java.util.Collections.unmodifiableList(((com.yunke.dy.proto.DyProto$PushFrame) this.instance).getHeadersListList());
    }

    public long getLogId()
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) this.instance).getLogId();
    }

    public long getMethod()
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) this.instance).getMethod();
    }

    public com.google.protobuf.ByteString getPayload()
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) this.instance).getPayload();
    }

    public String getPayloadEncoding()
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) this.instance).getPayloadEncoding();
    }

    public com.google.protobuf.ByteString getPayloadEncodingBytes()
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) this.instance).getPayloadEncodingBytes();
    }

    public String getPayloadType()
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) this.instance).getPayloadType();
    }

    public com.google.protobuf.ByteString getPayloadTypeBytes()
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) this.instance).getPayloadTypeBytes();
    }

    public long getSeqId()
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) this.instance).getSeqId();
    }

    public long getService()
    {
        return ((com.yunke.dy.proto.DyProto$PushFrame) this.instance).getService();
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder removeHeadersList(int p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.l(((com.yunke.dy.proto.DyProto$PushFrame) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder setHeadersList(int p2, com.yunke.dy.proto.DyProto$HeadersList$Builder p3)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.m(((com.yunke.dy.proto.DyProto$PushFrame) this.instance), p2, ((com.yunke.dy.proto.DyProto$HeadersList) p3.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder setHeadersList(int p2, com.yunke.dy.proto.DyProto$HeadersList p3)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.m(((com.yunke.dy.proto.DyProto$PushFrame) this.instance), p2, p3);
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder setLogId(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.n(((com.yunke.dy.proto.DyProto$PushFrame) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder setMethod(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.o(((com.yunke.dy.proto.DyProto$PushFrame) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder setPayload(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.p(((com.yunke.dy.proto.DyProto$PushFrame) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder setPayloadEncoding(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.q(((com.yunke.dy.proto.DyProto$PushFrame) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder setPayloadEncodingBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.r(((com.yunke.dy.proto.DyProto$PushFrame) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder setPayloadType(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.s(((com.yunke.dy.proto.DyProto$PushFrame) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder setPayloadTypeBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.t(((com.yunke.dy.proto.DyProto$PushFrame) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder setSeqId(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.u(((com.yunke.dy.proto.DyProto$PushFrame) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$PushFrame$Builder setService(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$PushFrame.v(((com.yunke.dy.proto.DyProto$PushFrame) this.instance), p2);
        return this;
    }
}
