package com.yunke.dy.proto;
public final class DyProto$PreMessage extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$PreMessageOrBuilder {
    public static final int AA_FIELD_NUMBER = 9;
    public static final int ACCESS_FIELD_NUMBER = 22;
    public static final int AUTHTYPE_FIELD_NUMBER = 18;
    public static final int BIZ_FIELD_NUMBER = 21;
    public static final int BUILDNUMBER_FIELD_NUMBER = 7;
    public static final int CMD_FIELD_NUMBER = 1;
    private static final com.yunke.dy.proto.DyProto$PreMessage DEFAULT_INSTANCE = None;
    public static final int DEVICEPLATFORM_FIELD_NUMBER = 11;
    public static final int HEADERS_FIELD_NUMBER = 15;
    public static final int INBOXTYPE_FIELD_NUMBER = 6;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int REFER_FIELD_NUMBER = 5;
    public static final int SDKVERSION_FIELD_NUMBER = 3;
    public static final int SENDMESSAGEBODY_FIELD_NUMBER = 8;
    public static final int SEQUENCEID_FIELD_NUMBER = 2;
    public static final int TOKEN_FIELD_NUMBER = 4;
    private String aa_;
    private String access_;
    private int authType_;
    private int bitField0_;
    private String biz_;
    private String buildNumber_;
    private int cmd_;
    private String devicePlatform_;
    private com.google.protobuf.Internal$ProtobufList headers_;
    private int inboxType_;
    private int refer_;
    private String sdkVersion_;
    private com.yunke.dy.proto.DyProto$SendMessageBody sendMessageBody_;
    private int sequenceId_;
    private String token_;

    static DyProto$PreMessage()
    {
        com.yunke.dy.proto.DyProto$PreMessage v0_1 = new com.yunke.dy.proto.DyProto$PreMessage();
        com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$PreMessage, v0_1);
        return;
    }

    private DyProto$PreMessage()
    {
        this.sdkVersion_ = "";
        this.token_ = "";
        this.buildNumber_ = "";
        this.aa_ = "";
        this.devicePlatform_ = "";
        this.headers_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        this.biz_ = "";
        this.access_ = "";
        return;
    }

    public static bridge synthetic void A(com.yunke.dy.proto.DyProto$PreMessage p0, String p1)
    {
        p0.setBuildNumber(p1);
        return;
    }

    public static bridge synthetic void B(com.yunke.dy.proto.DyProto$PreMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setBuildNumberBytes(p1);
        return;
    }

    public static bridge synthetic void C(com.yunke.dy.proto.DyProto$PreMessage p0, int p1)
    {
        p0.setCmd(p1);
        return;
    }

    public static bridge synthetic void D(com.yunke.dy.proto.DyProto$PreMessage p0, String p1)
    {
        p0.setDevicePlatform(p1);
        return;
    }

    public static bridge synthetic void E(com.yunke.dy.proto.DyProto$PreMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setDevicePlatformBytes(p1);
        return;
    }

    public static bridge synthetic void F(com.yunke.dy.proto.DyProto$PreMessage p0, int p1, com.yunke.dy.proto.DyProto$HeadersList p2)
    {
        p0.setHeaders(p1, p2);
        return;
    }

    public static bridge synthetic void G(com.yunke.dy.proto.DyProto$PreMessage p0, int p1)
    {
        p0.setInboxType(p1);
        return;
    }

    public static bridge synthetic void H(com.yunke.dy.proto.DyProto$PreMessage p0, int p1)
    {
        p0.setRefer(p1);
        return;
    }

    public static bridge synthetic void I(com.yunke.dy.proto.DyProto$PreMessage p0, String p1)
    {
        p0.setSdkVersion(p1);
        return;
    }

    public static bridge synthetic void J(com.yunke.dy.proto.DyProto$PreMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setSdkVersionBytes(p1);
        return;
    }

    public static bridge synthetic void K(com.yunke.dy.proto.DyProto$PreMessage p0, com.yunke.dy.proto.DyProto$SendMessageBody p1)
    {
        p0.setSendMessageBody(p1);
        return;
    }

    public static bridge synthetic void L(com.yunke.dy.proto.DyProto$PreMessage p0, int p1)
    {
        p0.setSequenceId(p1);
        return;
    }

    public static bridge synthetic void M(com.yunke.dy.proto.DyProto$PreMessage p0, String p1)
    {
        p0.setToken(p1);
        return;
    }

    public static bridge synthetic void N(com.yunke.dy.proto.DyProto$PreMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setTokenBytes(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$PreMessage O()
    {
        return com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$PreMessage p0, Iterable p1)
    {
        p0.addAllHeaders(p1);
        return;
    }

    private void addAllHeaders(Iterable p1)
    {
        this.ensureHeadersIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.headers_);
        return;
    }

    private void addHeaders(int p1, com.yunke.dy.proto.DyProto$HeadersList p2)
    {
        p2.getClass();
        this.ensureHeadersIsMutable();
        this.headers_.add(p1, p2);
        return;
    }

    private void addHeaders(com.yunke.dy.proto.DyProto$HeadersList p1)
    {
        p1.getClass();
        this.ensureHeadersIsMutable();
        this.headers_.add(p1);
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$PreMessage p0, int p1, com.yunke.dy.proto.DyProto$HeadersList p2)
    {
        p0.addHeaders(p1, p2);
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$PreMessage p0, com.yunke.dy.proto.DyProto$HeadersList p1)
    {
        p0.addHeaders(p1);
        return;
    }

    private void clearAa()
    {
        this.aa_ = com.yunke.dy.proto.DyProto$PreMessage.getDefaultInstance().getAa();
        return;
    }

    private void clearAccess()
    {
        this.access_ = com.yunke.dy.proto.DyProto$PreMessage.getDefaultInstance().getAccess();
        return;
    }

    private void clearAuthType()
    {
        this.authType_ = 0;
        return;
    }

    private void clearBiz()
    {
        this.biz_ = com.yunke.dy.proto.DyProto$PreMessage.getDefaultInstance().getBiz();
        return;
    }

    private void clearBuildNumber()
    {
        this.buildNumber_ = com.yunke.dy.proto.DyProto$PreMessage.getDefaultInstance().getBuildNumber();
        return;
    }

    private void clearCmd()
    {
        this.cmd_ = 0;
        return;
    }

    private void clearDevicePlatform()
    {
        this.devicePlatform_ = com.yunke.dy.proto.DyProto$PreMessage.getDefaultInstance().getDevicePlatform();
        return;
    }

    private void clearHeaders()
    {
        this.headers_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        return;
    }

    private void clearInboxType()
    {
        this.inboxType_ = 0;
        return;
    }

    private void clearRefer()
    {
        this.refer_ = 0;
        return;
    }

    private void clearSdkVersion()
    {
        this.sdkVersion_ = com.yunke.dy.proto.DyProto$PreMessage.getDefaultInstance().getSdkVersion();
        return;
    }

    private void clearSendMessageBody()
    {
        this.sendMessageBody_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearSequenceId()
    {
        this.sequenceId_ = 0;
        return;
    }

    private void clearToken()
    {
        this.token_ = com.yunke.dy.proto.DyProto$PreMessage.getDefaultInstance().getToken();
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$PreMessage p0)
    {
        p0.clearAa();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$PreMessage p0)
    {
        p0.clearAccess();
        return;
    }

    private void ensureHeadersIsMutable()
    {
        com.google.protobuf.Internal$ProtobufList v0_0 = this.headers_;
        if (!v0_0.isModifiable()) {
            this.headers_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$PreMessage p0)
    {
        p0.clearAuthType();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$PreMessage p0)
    {
        p0.clearBiz();
        return;
    }

    public static com.yunke.dy.proto.DyProto$PreMessage getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$PreMessage p0)
    {
        p0.clearBuildNumber();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$PreMessage p0)
    {
        p0.clearCmd();
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$PreMessage p0)
    {
        p0.clearDevicePlatform();
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$PreMessage p0)
    {
        p0.clearHeaders();
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$PreMessage p0)
    {
        p0.clearInboxType();
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$PreMessage p0)
    {
        p0.clearRefer();
        return;
    }

    private void mergeSendMessageBody(com.yunke.dy.proto.DyProto$SendMessageBody p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$SendMessageBody$Builder v0_0 = this.sendMessageBody_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$SendMessageBody.getDefaultInstance())) {
            this.sendMessageBody_ = p3;
        } else {
            this.sendMessageBody_ = ((com.yunke.dy.proto.DyProto$SendMessageBody) ((com.yunke.dy.proto.DyProto$SendMessageBody$Builder) com.yunke.dy.proto.DyProto$SendMessageBody.newBuilder(this.sendMessageBody_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$PreMessage p0)
    {
        p0.clearSdkVersion();
        return;
    }

    public static com.yunke.dy.proto.DyProto$PreMessage$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$PreMessage$Builder) com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$PreMessage$Builder newBuilder(com.yunke.dy.proto.DyProto$PreMessage p1)
    {
        return ((com.yunke.dy.proto.DyProto$PreMessage$Builder) com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$PreMessage p0)
    {
        p0.clearSendMessageBody();
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$PreMessage p0)
    {
        p0.clearSequenceId();
        return;
    }

    public static com.yunke.dy.proto.DyProto$PreMessage parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$PreMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PreMessage parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PreMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PreMessage parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$PreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PreMessage parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PreMessage parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$PreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PreMessage parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PreMessage parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$PreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PreMessage parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PreMessage parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$PreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PreMessage parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PreMessage parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$PreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PreMessage parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PreMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$PreMessage p0)
    {
        p0.clearToken();
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$PreMessage p0, com.yunke.dy.proto.DyProto$SendMessageBody p1)
    {
        p0.mergeSendMessageBody(p1);
        return;
    }

    private void removeHeaders(int p1)
    {
        this.ensureHeadersIsMutable();
        this.headers_.remove(p1);
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$PreMessage p0, int p1)
    {
        p0.removeHeaders(p1);
        return;
    }

    private void setAa(String p1)
    {
        p1.getClass();
        this.aa_ = p1;
        return;
    }

    private void setAaBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.aa_ = p1.toStringUtf8();
        return;
    }

    private void setAccess(String p1)
    {
        p1.getClass();
        this.access_ = p1;
        return;
    }

    private void setAccessBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.access_ = p1.toStringUtf8();
        return;
    }

    private void setAuthType(int p1)
    {
        this.authType_ = p1;
        return;
    }

    private void setBiz(String p1)
    {
        p1.getClass();
        this.biz_ = p1;
        return;
    }

    private void setBizBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.biz_ = p1.toStringUtf8();
        return;
    }

    private void setBuildNumber(String p1)
    {
        p1.getClass();
        this.buildNumber_ = p1;
        return;
    }

    private void setBuildNumberBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.buildNumber_ = p1.toStringUtf8();
        return;
    }

    private void setCmd(int p1)
    {
        this.cmd_ = p1;
        return;
    }

    private void setDevicePlatform(String p1)
    {
        p1.getClass();
        this.devicePlatform_ = p1;
        return;
    }

    private void setDevicePlatformBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.devicePlatform_ = p1.toStringUtf8();
        return;
    }

    private void setHeaders(int p1, com.yunke.dy.proto.DyProto$HeadersList p2)
    {
        p2.getClass();
        this.ensureHeadersIsMutable();
        this.headers_.set(p1, p2);
        return;
    }

    private void setInboxType(int p1)
    {
        this.inboxType_ = p1;
        return;
    }

    private void setRefer(int p1)
    {
        this.refer_ = p1;
        return;
    }

    private void setSdkVersion(String p1)
    {
        p1.getClass();
        this.sdkVersion_ = p1;
        return;
    }

    private void setSdkVersionBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.sdkVersion_ = p1.toStringUtf8();
        return;
    }

    private void setSendMessageBody(com.yunke.dy.proto.DyProto$SendMessageBody p1)
    {
        p1.getClass();
        this.sendMessageBody_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setSequenceId(int p1)
    {
        this.sequenceId_ = p1;
        return;
    }

    private void setToken(String p1)
    {
        p1.getClass();
        this.token_ = p1;
        return;
    }

    private void setTokenBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.token_ = p1.toStringUtf8();
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$PreMessage p0, String p1)
    {
        p0.setAa(p1);
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$PreMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setAaBytes(p1);
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$PreMessage p0, String p1)
    {
        p0.setAccess(p1);
        return;
    }

    public static bridge synthetic void w(com.yunke.dy.proto.DyProto$PreMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setAccessBytes(p1);
        return;
    }

    public static bridge synthetic void x(com.yunke.dy.proto.DyProto$PreMessage p0, int p1)
    {
        p0.setAuthType(p1);
        return;
    }

    public static bridge synthetic void y(com.yunke.dy.proto.DyProto$PreMessage p0, String p1)
    {
        p0.setBiz(p1);
        return;
    }

    public static bridge synthetic void z(com.yunke.dy.proto.DyProto$PreMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setBizBytes(p1);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p19, Object p20, Object p21)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p19.ordinal()]) {
            case 1:
                return new com.yunke.dy.proto.DyProto$PreMessage();
            case 2:
                return new com.yunke.dy.proto.DyProto$PreMessage$Builder(0);
            case 3:
                String v4 = "sequenceId_";
                String v6 = "token_";
                String v8 = "inboxType_";
                String v10 = "sendMessageBody_";
                String v12 = "devicePlatform_";
                Class v14 = com.yunke.dy.proto.DyProto$HeadersList;
                String v16 = "biz_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE, "    ȈȈȈဉ \tȈȈȈȈ", new Object[] {"bitField0_", "access_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$PreMessage.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$PreMessage.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser(com.yunke.dy.proto.DyProto$PreMessage.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$PreMessage.PARSER = v0_2;
                    }
                    return v0_2;
                }
            case 6:
                return Byte.valueOf(1);
            case 7:
                return 0;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public String getAa()
    {
        return this.aa_;
    }

    public com.google.protobuf.ByteString getAaBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.aa_);
    }

    public String getAccess()
    {
        return this.access_;
    }

    public com.google.protobuf.ByteString getAccessBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.access_);
    }

    public int getAuthType()
    {
        return this.authType_;
    }

    public String getBiz()
    {
        return this.biz_;
    }

    public com.google.protobuf.ByteString getBizBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.biz_);
    }

    public String getBuildNumber()
    {
        return this.buildNumber_;
    }

    public com.google.protobuf.ByteString getBuildNumberBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.buildNumber_);
    }

    public int getCmd()
    {
        return this.cmd_;
    }

    public String getDevicePlatform()
    {
        return this.devicePlatform_;
    }

    public com.google.protobuf.ByteString getDevicePlatformBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.devicePlatform_);
    }

    public com.yunke.dy.proto.DyProto$HeadersList getHeaders(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$HeadersList) this.headers_.get(p1));
    }

    public int getHeadersCount()
    {
        return this.headers_.size();
    }

    public java.util.List getHeadersList()
    {
        return this.headers_;
    }

    public com.yunke.dy.proto.DyProto$HeadersListOrBuilder getHeadersOrBuilder(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$HeadersListOrBuilder) this.headers_.get(p1));
    }

    public java.util.List getHeadersOrBuilderList()
    {
        return this.headers_;
    }

    public int getInboxType()
    {
        return this.inboxType_;
    }

    public int getRefer()
    {
        return this.refer_;
    }

    public String getSdkVersion()
    {
        return this.sdkVersion_;
    }

    public com.google.protobuf.ByteString getSdkVersionBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.sdkVersion_);
    }

    public com.yunke.dy.proto.DyProto$SendMessageBody getSendMessageBody()
    {
        com.yunke.dy.proto.DyProto$SendMessageBody v0_1 = this.sendMessageBody_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$SendMessageBody.getDefaultInstance();
        }
        return v0_1;
    }

    public int getSequenceId()
    {
        return this.sequenceId_;
    }

    public String getToken()
    {
        return this.token_;
    }

    public com.google.protobuf.ByteString getTokenBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.token_);
    }

    public boolean hasSendMessageBody()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
