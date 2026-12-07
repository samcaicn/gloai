package com.yunke.dy.proto;
public final class DyProto$SocialMessage extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$SocialMessageOrBuilder {
    public static final int ACTION_FIELD_NUMBER = 4;
    public static final int COMMON_FIELD_NUMBER = 1;
    private static final com.yunke.dy.proto.DyProto$SocialMessage DEFAULT_INSTANCE = None;
    public static final int FOLLOWCOUNT_FIELD_NUMBER = 6;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int PUBLICAREACOMMON_FIELD_NUMBER = 7;
    public static final int SHARETARGET_FIELD_NUMBER = 5;
    public static final int SHARETYPE_FIELD_NUMBER = 3;
    public static final int USER_FIELD_NUMBER = 2;
    private long action_;
    private int bitField0_;
    private com.yunke.dy.proto.DyProto$Common common_;
    private long followCount_;
    private com.yunke.dy.proto.DyProto$PublicAreaCommon publicAreaCommon_;
    private String shareTarget_;
    private long shareType_;
    private com.yunke.dy.proto.DyProto$User user_;

    static DyProto$SocialMessage()
    {
        com.yunke.dy.proto.DyProto$SocialMessage v0_1 = new com.yunke.dy.proto.DyProto$SocialMessage();
        com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$SocialMessage, v0_1);
        return;
    }

    private DyProto$SocialMessage()
    {
        this.shareTarget_ = "";
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$SocialMessage p0)
    {
        p0.clearAction();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$SocialMessage p0)
    {
        p0.clearCommon();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$SocialMessage p0)
    {
        p0.clearFollowCount();
        return;
    }

    private void clearAction()
    {
        this.action_ = 0;
        return;
    }

    private void clearCommon()
    {
        this.common_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearFollowCount()
    {
        this.followCount_ = 0;
        return;
    }

    private void clearPublicAreaCommon()
    {
        this.publicAreaCommon_ = 0;
        this.bitField0_ = (this.bitField0_ & -5);
        return;
    }

    private void clearShareTarget()
    {
        this.shareTarget_ = com.yunke.dy.proto.DyProto$SocialMessage.getDefaultInstance().getShareTarget();
        return;
    }

    private void clearShareType()
    {
        this.shareType_ = 0;
        return;
    }

    private void clearUser()
    {
        this.user_ = 0;
        this.bitField0_ = (this.bitField0_ & -3);
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$SocialMessage p0)
    {
        p0.clearPublicAreaCommon();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$SocialMessage p0)
    {
        p0.clearShareTarget();
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$SocialMessage p0)
    {
        p0.clearShareType();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$SocialMessage p0)
    {
        p0.clearUser();
        return;
    }

    public static com.yunke.dy.proto.DyProto$SocialMessage getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$SocialMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.mergeCommon(p1);
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$SocialMessage p0, com.yunke.dy.proto.DyProto$PublicAreaCommon p1)
    {
        p0.mergePublicAreaCommon(p1);
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$SocialMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.mergeUser(p1);
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$SocialMessage p0, long p1)
    {
        p0.setAction(p1);
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$SocialMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.setCommon(p1);
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$SocialMessage p0, long p1)
    {
        p0.setFollowCount(p1);
        return;
    }

    private void mergeCommon(com.yunke.dy.proto.DyProto$Common p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Common$Builder v0_0 = this.common_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Common.getDefaultInstance())) {
            this.common_ = p3;
        } else {
            this.common_ = ((com.yunke.dy.proto.DyProto$Common) ((com.yunke.dy.proto.DyProto$Common$Builder) com.yunke.dy.proto.DyProto$Common.newBuilder(this.common_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void mergePublicAreaCommon(com.yunke.dy.proto.DyProto$PublicAreaCommon p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder v0_0 = this.publicAreaCommon_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$PublicAreaCommon.getDefaultInstance())) {
            this.publicAreaCommon_ = p3;
        } else {
            this.publicAreaCommon_ = ((com.yunke.dy.proto.DyProto$PublicAreaCommon) ((com.yunke.dy.proto.DyProto$PublicAreaCommon$Builder) com.yunke.dy.proto.DyProto$PublicAreaCommon.newBuilder(this.publicAreaCommon_).mergeFrom(p3)).buildPartial());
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

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$SocialMessage p0, com.yunke.dy.proto.DyProto$PublicAreaCommon p1)
    {
        p0.setPublicAreaCommon(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$SocialMessage$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage$Builder) com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$SocialMessage$Builder newBuilder(com.yunke.dy.proto.DyProto$SocialMessage p1)
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage$Builder) com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$SocialMessage p0, String p1)
    {
        p0.setShareTarget(p1);
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$SocialMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setShareTargetBytes(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$SocialMessage parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$SocialMessage parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$SocialMessage parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$SocialMessage parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$SocialMessage parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$SocialMessage parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$SocialMessage parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$SocialMessage parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$SocialMessage parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$SocialMessage parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$SocialMessage parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$SocialMessage parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$SocialMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$SocialMessage p0, long p1)
    {
        p0.setShareType(p1);
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$SocialMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.setUser(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$SocialMessage s()
    {
        return com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE;
    }

    private void setAction(long p1)
    {
        this.action_ = p1;
        return;
    }

    private void setCommon(com.yunke.dy.proto.DyProto$Common p1)
    {
        p1.getClass();
        this.common_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setFollowCount(long p1)
    {
        this.followCount_ = p1;
        return;
    }

    private void setPublicAreaCommon(com.yunke.dy.proto.DyProto$PublicAreaCommon p1)
    {
        p1.getClass();
        this.publicAreaCommon_ = p1;
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void setShareTarget(String p1)
    {
        p1.getClass();
        this.shareTarget_ = p1;
        return;
    }

    private void setShareTargetBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.shareTarget_ = p1.toStringUtf8();
        return;
    }

    private void setShareType(long p1)
    {
        this.shareType_ = p1;
        return;
    }

    private void setUser(com.yunke.dy.proto.DyProto$User p1)
    {
        p1.getClass();
        this.user_ = p1;
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p9, Object p10, Object p11)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p9.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_9 = new com.yunke.dy.proto.DyProto$SocialMessage;
                v8_9();
                return v8_9;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_8 = new com.yunke.dy.proto.DyProto$SocialMessage$Builder;
                v8_8(0);
                return v8_8;
            case 3:
                String v2 = "user_";
                String v4 = "action_";
                String v6 = "followCount_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE, "     ဉ ဉȈဉ", new Object[] {"bitField0_", "publicAreaCommon_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_1 = com.yunke.dy.proto.DyProto$SocialMessage.PARSER;
                if (v8_1 != null) {
                    return v8_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v8_2 = com.yunke.dy.proto.DyProto$SocialMessage.PARSER;
                    if (v8_2 == null) {
                        v8_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v8_2(com.yunke.dy.proto.DyProto$SocialMessage.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$SocialMessage.PARSER = v8_2;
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

    public long getAction()
    {
        return this.action_;
    }

    public com.yunke.dy.proto.DyProto$Common getCommon()
    {
        com.yunke.dy.proto.DyProto$Common v0_1 = this.common_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Common.getDefaultInstance();
        }
        return v0_1;
    }

    public long getFollowCount()
    {
        return this.followCount_;
    }

    public com.yunke.dy.proto.DyProto$PublicAreaCommon getPublicAreaCommon()
    {
        com.yunke.dy.proto.DyProto$PublicAreaCommon v0_1 = this.publicAreaCommon_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$PublicAreaCommon.getDefaultInstance();
        }
        return v0_1;
    }

    public String getShareTarget()
    {
        return this.shareTarget_;
    }

    public com.google.protobuf.ByteString getShareTargetBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.shareTarget_);
    }

    public long getShareType()
    {
        return this.shareType_;
    }

    public com.yunke.dy.proto.DyProto$User getUser()
    {
        com.yunke.dy.proto.DyProto$User v0_1 = this.user_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$User.getDefaultInstance();
        }
        return v0_1;
    }

    public boolean hasCommon()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasPublicAreaCommon()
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
