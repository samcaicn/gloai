package com.yunke.dy.proto;
public final class DyProto$FollowInfo extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$FollowInfoOrBuilder {
    private static final com.yunke.dy.proto.DyProto$FollowInfo DEFAULT_INSTANCE = None;
    public static final int FOLLOWERCOUNTSTR_FIELD_NUMBER = 6;
    public static final int FOLLOWERCOUNT_FIELD_NUMBER = 2;
    public static final int FOLLOWINGCOUNTSTR_FIELD_NUMBER = 7;
    public static final int FOLLOWINGCOUNT_FIELD_NUMBER = 1;
    public static final int FOLLOWSTATUS_FIELD_NUMBER = 3;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int PUSHSTATUS_FIELD_NUMBER = 4;
    public static final int REMARKNAME_FIELD_NUMBER = 5;
    private long followStatus_;
    private String followerCountStr_;
    private long followerCount_;
    private String followingCountStr_;
    private long followingCount_;
    private long pushStatus_;
    private String remarkName_;

    static DyProto$FollowInfo()
    {
        com.yunke.dy.proto.DyProto$FollowInfo v0_1 = new com.yunke.dy.proto.DyProto$FollowInfo();
        com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$FollowInfo, v0_1);
        return;
    }

    private DyProto$FollowInfo()
    {
        this.remarkName_ = "";
        this.followerCountStr_ = "";
        this.followingCountStr_ = "";
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$FollowInfo p0)
    {
        p0.clearFollowStatus();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$FollowInfo p0)
    {
        p0.clearFollowerCount();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$FollowInfo p0)
    {
        p0.clearFollowerCountStr();
        return;
    }

    private void clearFollowStatus()
    {
        this.followStatus_ = 0;
        return;
    }

    private void clearFollowerCount()
    {
        this.followerCount_ = 0;
        return;
    }

    private void clearFollowerCountStr()
    {
        this.followerCountStr_ = com.yunke.dy.proto.DyProto$FollowInfo.getDefaultInstance().getFollowerCountStr();
        return;
    }

    private void clearFollowingCount()
    {
        this.followingCount_ = 0;
        return;
    }

    private void clearFollowingCountStr()
    {
        this.followingCountStr_ = com.yunke.dy.proto.DyProto$FollowInfo.getDefaultInstance().getFollowingCountStr();
        return;
    }

    private void clearPushStatus()
    {
        this.pushStatus_ = 0;
        return;
    }

    private void clearRemarkName()
    {
        this.remarkName_ = com.yunke.dy.proto.DyProto$FollowInfo.getDefaultInstance().getRemarkName();
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$FollowInfo p0)
    {
        p0.clearFollowingCount();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$FollowInfo p0)
    {
        p0.clearFollowingCountStr();
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$FollowInfo p0)
    {
        p0.clearPushStatus();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$FollowInfo p0)
    {
        p0.clearRemarkName();
        return;
    }

    public static com.yunke.dy.proto.DyProto$FollowInfo getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$FollowInfo p0, long p1)
    {
        p0.setFollowStatus(p1);
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$FollowInfo p0, long p1)
    {
        p0.setFollowerCount(p1);
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$FollowInfo p0, String p1)
    {
        p0.setFollowerCountStr(p1);
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$FollowInfo p0, com.google.protobuf.ByteString p1)
    {
        p0.setFollowerCountStrBytes(p1);
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$FollowInfo p0, long p1)
    {
        p0.setFollowingCount(p1);
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$FollowInfo p0, String p1)
    {
        p0.setFollowingCountStr(p1);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$FollowInfo p0, com.google.protobuf.ByteString p1)
    {
        p0.setFollowingCountStrBytes(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$FollowInfo$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$FollowInfo$Builder) com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$FollowInfo$Builder newBuilder(com.yunke.dy.proto.DyProto$FollowInfo p1)
    {
        return ((com.yunke.dy.proto.DyProto$FollowInfo$Builder) com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$FollowInfo p0, long p1)
    {
        p0.setPushStatus(p1);
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$FollowInfo p0, String p1)
    {
        p0.setRemarkName(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$FollowInfo parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$FollowInfo) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$FollowInfo parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$FollowInfo) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$FollowInfo parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$FollowInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$FollowInfo parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$FollowInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$FollowInfo parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$FollowInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$FollowInfo parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$FollowInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$FollowInfo parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$FollowInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$FollowInfo parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$FollowInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$FollowInfo parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$FollowInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$FollowInfo parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$FollowInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$FollowInfo parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$FollowInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$FollowInfo parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$FollowInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$FollowInfo p0, com.google.protobuf.ByteString p1)
    {
        p0.setRemarkNameBytes(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$FollowInfo r()
    {
        return com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE;
    }

    private void setFollowStatus(long p1)
    {
        this.followStatus_ = p1;
        return;
    }

    private void setFollowerCount(long p1)
    {
        this.followerCount_ = p1;
        return;
    }

    private void setFollowerCountStr(String p1)
    {
        p1.getClass();
        this.followerCountStr_ = p1;
        return;
    }

    private void setFollowerCountStrBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.followerCountStr_ = p1.toStringUtf8();
        return;
    }

    private void setFollowingCount(long p1)
    {
        this.followingCount_ = p1;
        return;
    }

    private void setFollowingCountStr(String p1)
    {
        p1.getClass();
        this.followingCountStr_ = p1;
        return;
    }

    private void setFollowingCountStrBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.followingCountStr_ = p1.toStringUtf8();
        return;
    }

    private void setPushStatus(long p1)
    {
        this.pushStatus_ = p1;
        return;
    }

    private void setRemarkName(String p1)
    {
        p1.getClass();
        this.remarkName_ = p1;
        return;
    }

    private void setRemarkNameBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.remarkName_ = p1.toStringUtf8();
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p8, Object p9, Object p10)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p8.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v7_9 = new com.yunke.dy.proto.DyProto$FollowInfo;
                v7_9();
                return v7_9;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v7_8 = new com.yunke.dy.proto.DyProto$FollowInfo$Builder;
                v7_8(0);
                return v7_8;
            case 3:
                String v2 = "followStatus_";
                String v4 = "remarkName_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE, "      ȈȈȈ", new Object[] {"followingCount_", "followingCountStr_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v7_1 = com.yunke.dy.proto.DyProto$FollowInfo.PARSER;
                if (v7_1 != null) {
                    return v7_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v7_2 = com.yunke.dy.proto.DyProto$FollowInfo.PARSER;
                    if (v7_2 == null) {
                        v7_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v7_2(com.yunke.dy.proto.DyProto$FollowInfo.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$FollowInfo.PARSER = v7_2;
                    }
                    return v7_2;
                }
            case 6:
                return Byte.valueOf(1);
            case 7:
                return 0;
            default:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v7_10 = new UnsupportedOperationException;
                v7_10();
                throw v7_10;
        }
    }

    public long getFollowStatus()
    {
        return this.followStatus_;
    }

    public long getFollowerCount()
    {
        return this.followerCount_;
    }

    public String getFollowerCountStr()
    {
        return this.followerCountStr_;
    }

    public com.google.protobuf.ByteString getFollowerCountStrBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.followerCountStr_);
    }

    public long getFollowingCount()
    {
        return this.followingCount_;
    }

    public String getFollowingCountStr()
    {
        return this.followingCountStr_;
    }

    public com.google.protobuf.ByteString getFollowingCountStrBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.followingCountStr_);
    }

    public long getPushStatus()
    {
        return this.pushStatus_;
    }

    public String getRemarkName()
    {
        return this.remarkName_;
    }

    public com.google.protobuf.ByteString getRemarkNameBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.remarkName_);
    }
}
