package com.yunke.dy.proto;
public final class DyProto$DyMessage extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$DyMessageOrBuilder {
    public static final int CURSOR_FIELD_NUMBER = 2;
    private static final com.yunke.dy.proto.DyProto$DyMessage DEFAULT_INSTANCE = None;
    public static final int FETCHINTERVAL_FIELD_NUMBER = 3;
    public static final int FETCHTYPE_FIELD_NUMBER = 6;
    public static final int HEARTBEATDURATION_FIELD_NUMBER = 8;
    public static final int HISTORYNOMORE_FIELD_NUMBER = 12;
    public static final int INTERNALEXT_FIELD_NUMBER = 5;
    public static final int LIVECURSOR_FIELD_NUMBER = 11;
    public static final int MESSAGESLIST_FIELD_NUMBER = 1;
    public static final int NEEDACK_FIELD_NUMBER = 9;
    public static final int NOW_FIELD_NUMBER = 4;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int PUSHSERVER_FIELD_NUMBER = 10;
    public static final int ROUTEPARAMS_FIELD_NUMBER = 7;
    private String cursor_;
    private long fetchInterval_;
    private int fetchType_;
    private long heartbeatDuration_;
    private boolean historyNoMore_;
    private String internalExt_;
    private String liveCursor_;
    private com.google.protobuf.Internal$ProtobufList messagesList_;
    private boolean needAck_;
    private long now_;
    private String pushServer_;
    private com.google.protobuf.MapFieldLite routeParams_;

    static DyProto$DyMessage()
    {
        com.yunke.dy.proto.DyProto$DyMessage v0_1 = new com.yunke.dy.proto.DyProto$DyMessage();
        com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$DyMessage, v0_1);
        return;
    }

    private DyProto$DyMessage()
    {
        this.routeParams_ = com.google.protobuf.MapFieldLite.emptyMapField();
        this.messagesList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        this.cursor_ = "";
        this.internalExt_ = "";
        this.pushServer_ = "";
        this.liveCursor_ = "";
        return;
    }

    public static bridge synthetic void A(com.yunke.dy.proto.DyProto$DyMessage p0, int p1, com.yunke.dy.proto.DyProto$Message p2)
    {
        p0.setMessagesList(p1, p2);
        return;
    }

    public static bridge synthetic void B(com.yunke.dy.proto.DyProto$DyMessage p0, boolean p1)
    {
        p0.setNeedAck(p1);
        return;
    }

    public static bridge synthetic void C(com.yunke.dy.proto.DyProto$DyMessage p0, long p1)
    {
        p0.setNow(p1);
        return;
    }

    public static bridge synthetic void D(com.yunke.dy.proto.DyProto$DyMessage p0, String p1)
    {
        p0.setPushServer(p1);
        return;
    }

    public static bridge synthetic void E(com.yunke.dy.proto.DyProto$DyMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setPushServerBytes(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$DyMessage F()
    {
        return com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$DyMessage p0, Iterable p1)
    {
        p0.addAllMessagesList(p1);
        return;
    }

    private void addAllMessagesList(Iterable p1)
    {
        this.ensureMessagesListIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.messagesList_);
        return;
    }

    private void addMessagesList(int p1, com.yunke.dy.proto.DyProto$Message p2)
    {
        p2.getClass();
        this.ensureMessagesListIsMutable();
        this.messagesList_.add(p1, p2);
        return;
    }

    private void addMessagesList(com.yunke.dy.proto.DyProto$Message p1)
    {
        p1.getClass();
        this.ensureMessagesListIsMutable();
        this.messagesList_.add(p1);
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$DyMessage p0, int p1, com.yunke.dy.proto.DyProto$Message p2)
    {
        p0.addMessagesList(p1, p2);
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$DyMessage p0, com.yunke.dy.proto.DyProto$Message p1)
    {
        p0.addMessagesList(p1);
        return;
    }

    private void clearCursor()
    {
        this.cursor_ = com.yunke.dy.proto.DyProto$DyMessage.getDefaultInstance().getCursor();
        return;
    }

    private void clearFetchInterval()
    {
        this.fetchInterval_ = 0;
        return;
    }

    private void clearFetchType()
    {
        this.fetchType_ = 0;
        return;
    }

    private void clearHeartbeatDuration()
    {
        this.heartbeatDuration_ = 0;
        return;
    }

    private void clearHistoryNoMore()
    {
        this.historyNoMore_ = 0;
        return;
    }

    private void clearInternalExt()
    {
        this.internalExt_ = com.yunke.dy.proto.DyProto$DyMessage.getDefaultInstance().getInternalExt();
        return;
    }

    private void clearLiveCursor()
    {
        this.liveCursor_ = com.yunke.dy.proto.DyProto$DyMessage.getDefaultInstance().getLiveCursor();
        return;
    }

    private void clearMessagesList()
    {
        this.messagesList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        return;
    }

    private void clearNeedAck()
    {
        this.needAck_ = 0;
        return;
    }

    private void clearNow()
    {
        this.now_ = 0;
        return;
    }

    private void clearPushServer()
    {
        this.pushServer_ = com.yunke.dy.proto.DyProto$DyMessage.getDefaultInstance().getPushServer();
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$DyMessage p0)
    {
        p0.clearCursor();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$DyMessage p0)
    {
        p0.clearFetchInterval();
        return;
    }

    private void ensureMessagesListIsMutable()
    {
        com.google.protobuf.Internal$ProtobufList v0_0 = this.messagesList_;
        if (!v0_0.isModifiable()) {
            this.messagesList_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$DyMessage p0)
    {
        p0.clearFetchType();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$DyMessage p0)
    {
        p0.clearHeartbeatDuration();
        return;
    }

    public static com.yunke.dy.proto.DyProto$DyMessage getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE;
    }

    private java.util.Map getMutableRouteParamsMap()
    {
        return this.internalGetMutableRouteParams();
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$DyMessage p0)
    {
        p0.clearHistoryNoMore();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$DyMessage p0)
    {
        p0.clearInternalExt();
        return;
    }

    private com.google.protobuf.MapFieldLite internalGetMutableRouteParams()
    {
        if (!this.routeParams_.isMutable()) {
            this.routeParams_ = this.routeParams_.mutableCopy();
        }
        return this.routeParams_;
    }

    private com.google.protobuf.MapFieldLite internalGetRouteParams()
    {
        return this.routeParams_;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$DyMessage p0)
    {
        p0.clearLiveCursor();
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$DyMessage p0)
    {
        p0.clearMessagesList();
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$DyMessage p0)
    {
        p0.clearNeedAck();
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$DyMessage p0)
    {
        p0.clearNow();
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$DyMessage p0)
    {
        p0.clearPushServer();
        return;
    }

    public static com.yunke.dy.proto.DyProto$DyMessage$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage$Builder) com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$DyMessage$Builder newBuilder(com.yunke.dy.proto.DyProto$DyMessage p1)
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage$Builder) com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic java.util.Map o(com.yunke.dy.proto.DyProto$DyMessage p0)
    {
        return p0.getMutableRouteParamsMap();
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$DyMessage p0, int p1)
    {
        p0.removeMessagesList(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$DyMessage parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$DyMessage parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$DyMessage parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$DyMessage parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$DyMessage parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$DyMessage parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$DyMessage parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$DyMessage parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$DyMessage parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$DyMessage parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$DyMessage parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$DyMessage parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$DyMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$DyMessage p0, String p1)
    {
        p0.setCursor(p1);
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$DyMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setCursorBytes(p1);
        return;
    }

    private void removeMessagesList(int p1)
    {
        this.ensureMessagesListIsMutable();
        this.messagesList_.remove(p1);
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$DyMessage p0, long p1)
    {
        p0.setFetchInterval(p1);
        return;
    }

    private void setCursor(String p1)
    {
        p1.getClass();
        this.cursor_ = p1;
        return;
    }

    private void setCursorBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.cursor_ = p1.toStringUtf8();
        return;
    }

    private void setFetchInterval(long p1)
    {
        this.fetchInterval_ = p1;
        return;
    }

    private void setFetchType(int p1)
    {
        this.fetchType_ = p1;
        return;
    }

    private void setHeartbeatDuration(long p1)
    {
        this.heartbeatDuration_ = p1;
        return;
    }

    private void setHistoryNoMore(boolean p1)
    {
        this.historyNoMore_ = p1;
        return;
    }

    private void setInternalExt(String p1)
    {
        p1.getClass();
        this.internalExt_ = p1;
        return;
    }

    private void setInternalExtBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.internalExt_ = p1.toStringUtf8();
        return;
    }

    private void setLiveCursor(String p1)
    {
        p1.getClass();
        this.liveCursor_ = p1;
        return;
    }

    private void setLiveCursorBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.liveCursor_ = p1.toStringUtf8();
        return;
    }

    private void setMessagesList(int p1, com.yunke.dy.proto.DyProto$Message p2)
    {
        p2.getClass();
        this.ensureMessagesListIsMutable();
        this.messagesList_.set(p1, p2);
        return;
    }

    private void setNeedAck(boolean p1)
    {
        this.needAck_ = p1;
        return;
    }

    private void setNow(long p1)
    {
        this.now_ = p1;
        return;
    }

    private void setPushServer(String p1)
    {
        p1.getClass();
        this.pushServer_ = p1;
        return;
    }

    private void setPushServerBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.pushServer_ = p1.toStringUtf8();
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$DyMessage p0, int p1)
    {
        p0.setFetchType(p1);
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$DyMessage p0, long p1)
    {
        p0.setHeartbeatDuration(p1);
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$DyMessage p0, boolean p1)
    {
        p0.setHistoryNoMore(p1);
        return;
    }

    public static bridge synthetic void w(com.yunke.dy.proto.DyProto$DyMessage p0, String p1)
    {
        p0.setInternalExt(p1);
        return;
    }

    public static bridge synthetic void x(com.yunke.dy.proto.DyProto$DyMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setInternalExtBytes(p1);
        return;
    }

    public static bridge synthetic void y(com.yunke.dy.proto.DyProto$DyMessage p0, String p1)
    {
        p0.setLiveCursor(p1);
        return;
    }

    public static bridge synthetic void z(com.yunke.dy.proto.DyProto$DyMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setLiveCursorBytes(p1);
        return;
    }

    public boolean containsRouteParams(String p1)
    {
        p1.getClass();
        return this.internalGetRouteParams().containsKey(p1);
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p15, Object p16, Object p17)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p15.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v14_9 = new com.yunke.dy.proto.DyProto$DyMessage;
                v14_9();
                return v14_9;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v14_8 = new com.yunke.dy.proto.DyProto$DyMessage$Builder;
                v14_8(0);
                return v14_8;
            case 3:
                String v2 = "cursor_";
                String v4 = "now_";
                String v6 = "fetchType_";
                com.google.protobuf.MapEntryLite v8 = com.yunke.dy.proto.DyProto$DyMessage$RouteParamsDefaultEntryHolder.defaultEntry;
                String v10 = "needAck_";
                String v12 = "liveCursor_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE, "    ȈȈ2\t\nȈȈ", new Object[] {"messagesList_", "historyNoMore_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v14_1 = com.yunke.dy.proto.DyProto$DyMessage.PARSER;
                if (v14_1 != null) {
                    return v14_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v14_2 = com.yunke.dy.proto.DyProto$DyMessage.PARSER;
                    if (v14_2 == null) {
                        v14_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v14_2(com.yunke.dy.proto.DyProto$DyMessage.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$DyMessage.PARSER = v14_2;
                    }
                    return v14_2;
                }
            case 6:
                return Byte.valueOf(1);
            case 7:
                return 0;
            default:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v14_10 = new UnsupportedOperationException;
                v14_10();
                throw v14_10;
        }
    }

    public String getCursor()
    {
        return this.cursor_;
    }

    public com.google.protobuf.ByteString getCursorBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.cursor_);
    }

    public long getFetchInterval()
    {
        return this.fetchInterval_;
    }

    public int getFetchType()
    {
        return this.fetchType_;
    }

    public long getHeartbeatDuration()
    {
        return this.heartbeatDuration_;
    }

    public boolean getHistoryNoMore()
    {
        return this.historyNoMore_;
    }

    public String getInternalExt()
    {
        return this.internalExt_;
    }

    public com.google.protobuf.ByteString getInternalExtBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.internalExt_);
    }

    public String getLiveCursor()
    {
        return this.liveCursor_;
    }

    public com.google.protobuf.ByteString getLiveCursorBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.liveCursor_);
    }

    public com.yunke.dy.proto.DyProto$Message getMessagesList(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$Message) this.messagesList_.get(p1));
    }

    public int getMessagesListCount()
    {
        return this.messagesList_.size();
    }

    public java.util.List getMessagesListList()
    {
        return this.messagesList_;
    }

    public com.yunke.dy.proto.DyProto$MessageOrBuilder getMessagesListOrBuilder(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$MessageOrBuilder) this.messagesList_.get(p1));
    }

    public java.util.List getMessagesListOrBuilderList()
    {
        return this.messagesList_;
    }

    public boolean getNeedAck()
    {
        return this.needAck_;
    }

    public long getNow()
    {
        return this.now_;
    }

    public String getPushServer()
    {
        return this.pushServer_;
    }

    public com.google.protobuf.ByteString getPushServerBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.pushServer_);
    }

    public java.util.Map getRouteParams()
    {
        return this.getRouteParamsMap();
    }

    public int getRouteParamsCount()
    {
        return this.internalGetRouteParams().size();
    }

    public java.util.Map getRouteParamsMap()
    {
        return java.util.Collections.unmodifiableMap(this.internalGetRouteParams());
    }

    public String getRouteParamsOrDefault(String p2, String p3)
    {
        p2.getClass();
        String v1_1 = this.internalGetRouteParams();
        if (!v1_1.containsKey(p2)) {
            return p3;
        } else {
            return ((String) v1_1.get(p2));
        }
    }

    public String getRouteParamsOrThrow(String p2)
    {
        p2.getClass();
        IllegalArgumentException v1_3 = this.internalGetRouteParams();
        if (!v1_3.containsKey(p2)) {
            IllegalArgumentException v1_4 = new IllegalArgumentException;
            v1_4();
            throw v1_4;
        } else {
            return ((String) v1_3.get(p2));
        }
    }
}
