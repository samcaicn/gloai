package com.yunke.dy.proto;
public final class DyProto$DyMessage$Builder extends com.google.protobuf.GeneratedMessageLite$Builder implements com.yunke.dy.proto.DyProto$DyMessageOrBuilder {

    private DyProto$DyMessage$Builder()
    {
        super(com.yunke.dy.proto.DyProto$DyMessage.F());
        return;
    }

    public synthetic DyProto$DyMessage$Builder(com.yunke.dy.proto.a p1)
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder addAllMessagesList(Iterable p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.a(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder addMessagesList(int p2, com.yunke.dy.proto.DyProto$Message$Builder p3)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.b(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2, ((com.yunke.dy.proto.DyProto$Message) p3.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder addMessagesList(int p2, com.yunke.dy.proto.DyProto$Message p3)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.b(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2, p3);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder addMessagesList(com.yunke.dy.proto.DyProto$Message$Builder p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.c(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), ((com.yunke.dy.proto.DyProto$Message) p2.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder addMessagesList(com.yunke.dy.proto.DyProto$Message p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.c(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder clearCursor()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.d(((com.yunke.dy.proto.DyProto$DyMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder clearFetchInterval()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.e(((com.yunke.dy.proto.DyProto$DyMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder clearFetchType()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.f(((com.yunke.dy.proto.DyProto$DyMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder clearHeartbeatDuration()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.g(((com.yunke.dy.proto.DyProto$DyMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder clearHistoryNoMore()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.h(((com.yunke.dy.proto.DyProto$DyMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder clearInternalExt()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.i(((com.yunke.dy.proto.DyProto$DyMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder clearLiveCursor()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.j(((com.yunke.dy.proto.DyProto$DyMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder clearMessagesList()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.k(((com.yunke.dy.proto.DyProto$DyMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder clearNeedAck()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.l(((com.yunke.dy.proto.DyProto$DyMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder clearNow()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.m(((com.yunke.dy.proto.DyProto$DyMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder clearPushServer()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.n(((com.yunke.dy.proto.DyProto$DyMessage) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder clearRouteParams()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.o(((com.yunke.dy.proto.DyProto$DyMessage) this.instance)).clear();
        return this;
    }

    public boolean containsRouteParams(String p1)
    {
        p1.getClass();
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getRouteParamsMap().containsKey(p1);
    }

    public String getCursor()
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getCursor();
    }

    public com.google.protobuf.ByteString getCursorBytes()
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getCursorBytes();
    }

    public long getFetchInterval()
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getFetchInterval();
    }

    public int getFetchType()
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getFetchType();
    }

    public long getHeartbeatDuration()
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getHeartbeatDuration();
    }

    public boolean getHistoryNoMore()
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getHistoryNoMore();
    }

    public String getInternalExt()
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getInternalExt();
    }

    public com.google.protobuf.ByteString getInternalExtBytes()
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getInternalExtBytes();
    }

    public String getLiveCursor()
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getLiveCursor();
    }

    public com.google.protobuf.ByteString getLiveCursorBytes()
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getLiveCursorBytes();
    }

    public com.yunke.dy.proto.DyProto$Message getMessagesList(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getMessagesList(p1);
    }

    public int getMessagesListCount()
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getMessagesListCount();
    }

    public java.util.List getMessagesListList()
    {
        return java.util.Collections.unmodifiableList(((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getMessagesListList());
    }

    public boolean getNeedAck()
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getNeedAck();
    }

    public long getNow()
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getNow();
    }

    public String getPushServer()
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getPushServer();
    }

    public com.google.protobuf.ByteString getPushServerBytes()
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getPushServerBytes();
    }

    public java.util.Map getRouteParams()
    {
        return this.getRouteParamsMap();
    }

    public int getRouteParamsCount()
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getRouteParamsMap().size();
    }

    public java.util.Map getRouteParamsMap()
    {
        return java.util.Collections.unmodifiableMap(((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getRouteParamsMap());
    }

    public String getRouteParamsOrDefault(String p2, String p3)
    {
        p2.getClass();
        String v1_5 = ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getRouteParamsMap();
        if (!v1_5.containsKey(p2)) {
            return p3;
        } else {
            return ((String) v1_5.get(p2));
        }
    }

    public String getRouteParamsOrThrow(String p2)
    {
        p2.getClass();
        IllegalArgumentException v1_5 = ((com.yunke.dy.proto.DyProto$DyMessage) this.instance).getRouteParamsMap();
        if (!v1_5.containsKey(p2)) {
            IllegalArgumentException v1_6 = new IllegalArgumentException;
            v1_6();
            throw v1_6;
        } else {
            return ((String) v1_5.get(p2));
        }
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder putAllRouteParams(java.util.Map p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.o(((com.yunke.dy.proto.DyProto$DyMessage) this.instance)).putAll(p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder putRouteParams(String p2, String p3)
    {
        p2.getClass();
        p3.getClass();
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.o(((com.yunke.dy.proto.DyProto$DyMessage) this.instance)).put(p2, p3);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder removeMessagesList(int p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.p(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder removeRouteParams(String p2)
    {
        p2.getClass();
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.o(((com.yunke.dy.proto.DyProto$DyMessage) this.instance)).remove(p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder setCursor(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.q(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder setCursorBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.r(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder setFetchInterval(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.s(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder setFetchType(int p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.t(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder setHeartbeatDuration(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.u(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder setHistoryNoMore(boolean p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.v(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder setInternalExt(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.w(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder setInternalExtBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.x(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder setLiveCursor(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.y(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder setLiveCursorBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.z(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder setMessagesList(int p2, com.yunke.dy.proto.DyProto$Message$Builder p3)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.A(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2, ((com.yunke.dy.proto.DyProto$Message) p3.build()));
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder setMessagesList(int p2, com.yunke.dy.proto.DyProto$Message p3)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.A(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2, p3);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder setNeedAck(boolean p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.B(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder setNow(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.C(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder setPushServer(String p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.D(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$DyMessage$Builder setPushServerBytes(com.google.protobuf.ByteString p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$DyMessage.E(((com.yunke.dy.proto.DyProto$DyMessage) this.instance), p2);
        return this;
    }
}
