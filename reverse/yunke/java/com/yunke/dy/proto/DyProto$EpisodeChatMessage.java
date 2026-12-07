package com.yunke.dy.proto;
public final class DyProto$EpisodeChatMessage extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$EpisodeChatMessageOrBuilder {
    public static final int AGREEMSGID_FIELD_NUMBER = 8;
    public static final int COLORVALUELIST_FIELD_NUMBER = 9;
    public static final int COMMON_FIELD_NUMBER = 1;
    public static final int CONTENT_FIELD_NUMBER = 3;
    private static final com.yunke.dy.proto.DyProto$EpisodeChatMessage DEFAULT_INSTANCE = None;
    public static final int GIFTIMAGE_FIELD_NUMBER = 7;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int USER_FIELD_NUMBER = 2;
    public static final int VISIBLETOSENDE_FIELD_NUMBER = 4;
    private long agreeMsgId_;
    private int bitField0_;
    private com.google.protobuf.Internal$ProtobufList colorValueList_;
    private com.yunke.dy.proto.DyProto$Message common_;
    private String content_;
    private com.yunke.dy.proto.DyProto$Image giftImage_;
    private com.yunke.dy.proto.DyProto$User user_;
    private boolean visibleToSende_;

    static DyProto$EpisodeChatMessage()
    {
        com.yunke.dy.proto.DyProto$EpisodeChatMessage v0_1 = new com.yunke.dy.proto.DyProto$EpisodeChatMessage();
        com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$EpisodeChatMessage, v0_1);
        return;
    }

    private DyProto$EpisodeChatMessage()
    {
        this.content_ = "";
        this.colorValueList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0, Iterable p1)
    {
        p0.addAllColorValueList(p1);
        return;
    }

    private void addAllColorValueList(Iterable p1)
    {
        this.ensureColorValueListIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.colorValueList_);
        return;
    }

    private void addColorValueList(String p1)
    {
        p1.getClass();
        this.ensureColorValueListIsMutable();
        this.colorValueList_.add(p1);
        return;
    }

    private void addColorValueListBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.ensureColorValueListIsMutable();
        this.colorValueList_.add(p1.toStringUtf8());
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0, String p1)
    {
        p0.addColorValueList(p1);
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.addColorValueListBytes(p1);
        return;
    }

    private void clearAgreeMsgId()
    {
        this.agreeMsgId_ = 0;
        return;
    }

    private void clearColorValueList()
    {
        this.colorValueList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        return;
    }

    private void clearCommon()
    {
        this.common_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearContent()
    {
        this.content_ = com.yunke.dy.proto.DyProto$EpisodeChatMessage.getDefaultInstance().getContent();
        return;
    }

    private void clearGiftImage()
    {
        this.giftImage_ = 0;
        this.bitField0_ = (this.bitField0_ & -5);
        return;
    }

    private void clearUser()
    {
        this.user_ = 0;
        this.bitField0_ = (this.bitField0_ & -3);
        return;
    }

    private void clearVisibleToSende()
    {
        this.visibleToSende_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0)
    {
        p0.clearAgreeMsgId();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0)
    {
        p0.clearColorValueList();
        return;
    }

    private void ensureColorValueListIsMutable()
    {
        com.google.protobuf.Internal$ProtobufList v0_0 = this.colorValueList_;
        if (!v0_0.isModifiable()) {
            this.colorValueList_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0)
    {
        p0.clearCommon();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0)
    {
        p0.clearContent();
        return;
    }

    public static com.yunke.dy.proto.DyProto$EpisodeChatMessage getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0)
    {
        p0.clearGiftImage();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0)
    {
        p0.clearUser();
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0)
    {
        p0.clearVisibleToSende();
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0, com.yunke.dy.proto.DyProto$Message p1)
    {
        p0.mergeCommon(p1);
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeGiftImage(p1);
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.mergeUser(p1);
        return;
    }

    private void mergeCommon(com.yunke.dy.proto.DyProto$Message p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Message$Builder v0_0 = this.common_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Message.getDefaultInstance())) {
            this.common_ = p3;
        } else {
            this.common_ = ((com.yunke.dy.proto.DyProto$Message) ((com.yunke.dy.proto.DyProto$Message$Builder) com.yunke.dy.proto.DyProto$Message.newBuilder(this.common_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void mergeGiftImage(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.giftImage_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.giftImage_ = p3;
        } else {
            this.giftImage_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.giftImage_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void mergeUser(com.yunke.dy.proto.DyProto$User p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$User$Builder v0_0 = this.user_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$User.getDefaultInstance())) {
            this.user_ = p3;
        } else {
            this.user_ = ((com.yunke.dy.proto.DyProto$User) ((com.yunke.dy.proto.DyProto$User$Builder) com.yunke.dy.proto.DyProto$User.newBuilder(this.user_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0, long p1)
    {
        p0.setAgreeMsgId(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$EpisodeChatMessage$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$EpisodeChatMessage$Builder) com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$EpisodeChatMessage$Builder newBuilder(com.yunke.dy.proto.DyProto$EpisodeChatMessage p1)
    {
        return ((com.yunke.dy.proto.DyProto$EpisodeChatMessage$Builder) com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0, int p1, String p2)
    {
        p0.setColorValueList(p1, p2);
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0, com.yunke.dy.proto.DyProto$Message p1)
    {
        p0.setCommon(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$EpisodeChatMessage parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$EpisodeChatMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$EpisodeChatMessage parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$EpisodeChatMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$EpisodeChatMessage parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$EpisodeChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$EpisodeChatMessage parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$EpisodeChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$EpisodeChatMessage parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$EpisodeChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$EpisodeChatMessage parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$EpisodeChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$EpisodeChatMessage parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$EpisodeChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$EpisodeChatMessage parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$EpisodeChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$EpisodeChatMessage parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$EpisodeChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$EpisodeChatMessage parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$EpisodeChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$EpisodeChatMessage parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$EpisodeChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$EpisodeChatMessage parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$EpisodeChatMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0, String p1)
    {
        p0.setContent(p1);
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setContentBytes(p1);
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setGiftImage(p1);
        return;
    }

    private void setAgreeMsgId(long p1)
    {
        this.agreeMsgId_ = p1;
        return;
    }

    private void setColorValueList(int p1, String p2)
    {
        p2.getClass();
        this.ensureColorValueListIsMutable();
        this.colorValueList_.set(p1, p2);
        return;
    }

    private void setCommon(com.yunke.dy.proto.DyProto$Message p1)
    {
        p1.getClass();
        this.common_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setContent(String p1)
    {
        p1.getClass();
        this.content_ = p1;
        return;
    }

    private void setContentBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.content_ = p1.toStringUtf8();
        return;
    }

    private void setGiftImage(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.giftImage_ = p1;
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void setUser(com.yunke.dy.proto.DyProto$User p1)
    {
        p1.getClass();
        this.user_ = p1;
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    private void setVisibleToSende(boolean p1)
    {
        this.visibleToSende_ = p1;
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.setUser(p1);
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$EpisodeChatMessage p0, boolean p1)
    {
        p0.setVisibleToSende(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$EpisodeChatMessage v()
    {
        return com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p9, Object p10, Object p11)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p9.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_9 = new com.yunke.dy.proto.DyProto$EpisodeChatMessage;
                v8_9();
                return v8_9;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_8 = new com.yunke.dy.proto.DyProto$EpisodeChatMessage$Builder;
                v8_8(0);
                return v8_8;
            case 3:
                String v2 = "user_";
                String v4 = "visibleToSende_";
                String v6 = "agreeMsgId_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE, "  \t  ဉ ဉȈဉ\tȚ", new Object[] {"bitField0_", "colorValueList_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_1 = com.yunke.dy.proto.DyProto$EpisodeChatMessage.PARSER;
                if (v8_1 != null) {
                    return v8_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_2 = com.yunke.dy.proto.DyProto$EpisodeChatMessage.PARSER;
                    if (v8_2 == null) {
                        v8_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v8_2(com.yunke.dy.proto.DyProto$EpisodeChatMessage.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$EpisodeChatMessage.PARSER = v8_2;
                    }
                    return v8_2;
                }
            case 6:
                return Byte.valueOf(1);
            case 7:
                return 0;
            default:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_10 = new UnsupportedOperationException;
                v8_10();
                throw v8_10;
        }
    }

    public long getAgreeMsgId()
    {
        return this.agreeMsgId_;
    }

    public String getColorValueList(int p1)
    {
        return ((String) this.colorValueList_.get(p1));
    }

    public com.google.protobuf.ByteString getColorValueListBytes(int p1)
    {
        return com.google.protobuf.ByteString.copyFromUtf8(((String) this.colorValueList_.get(p1)));
    }

    public int getColorValueListCount()
    {
        return this.colorValueList_.size();
    }

    public java.util.List getColorValueListList()
    {
        return this.colorValueList_;
    }

    public com.yunke.dy.proto.DyProto$Message getCommon()
    {
        com.yunke.dy.proto.DyProto$Message v0_1 = this.common_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Message.getDefaultInstance();
        }
        return v0_1;
    }

    public String getContent()
    {
        return this.content_;
    }

    public com.google.protobuf.ByteString getContentBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.content_);
    }

    public com.yunke.dy.proto.DyProto$Image getGiftImage()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.giftImage_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$User getUser()
    {
        com.yunke.dy.proto.DyProto$User v0_1 = this.user_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$User.getDefaultInstance();
        }
        return v0_1;
    }

    public boolean getVisibleToSende()
    {
        return this.visibleToSende_;
    }

    public boolean hasCommon()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasGiftImage()
    {
        if ((this.bitField0_ & 4) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasUser()
    {
        if ((this.bitField0_ & 2) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
