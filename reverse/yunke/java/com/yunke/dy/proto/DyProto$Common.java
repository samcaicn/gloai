package com.yunke.dy.proto;
public final class DyProto$Common extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$CommonOrBuilder {
    public static final int ANCHORFOLDDURATION_FIELD_NUMBER = 23;
    public static final int ANCHORFOLDTYPEV2_FIELD_NUMBER = 17;
    public static final int ANCHORFOLDTYPE_FIELD_NUMBER = 10;
    public static final int CHANNELID_FIELD_NUMBER = 21;
    public static final int CREATETIME_FIELD_NUMBER = 4;
    private static final com.yunke.dy.proto.DyProto$Common DEFAULT_INSTANCE = None;
    public static final int DESCRIBE_FIELD_NUMBER = 7;
    public static final int DIFFSEI2ABSSECOND_FIELD_NUMBER = 22;
    public static final int FOLDTYPE_FIELD_NUMBER = 9;
    public static final int ISDISPATCH_FIELD_NUMBER = 20;
    public static final int ISSHOWMSG_FIELD_NUMBER = 6;
    public static final int LOGID_FIELD_NUMBER = 12;
    public static final int METHOD_FIELD_NUMBER = 1;
    public static final int MONITOR_FIELD_NUMBER = 5;
    public static final int MSGID_FIELD_NUMBER = 2;
    public static final int MSGPROCESSFILTERK_FIELD_NUMBER = 13;
    public static final int MSGPROCESSFILTERV_FIELD_NUMBER = 14;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int PRIORITYSCORE_FIELD_NUMBER = 11;
    public static final int PROCESSATSEITIMEMS_FIELD_NUMBER = 18;
    public static final int RANDOMDISPATCHMS_FIELD_NUMBER = 19;
    public static final int ROOMID_FIELD_NUMBER = 3;
    public static final int USER_FIELD_NUMBER = 15;
    private long anchorFoldDuration_;
    private long anchorFoldTypeV2_;
    private long anchorFoldType_;
    private int bitField0_;
    private long channelId_;
    private long createTime_;
    private String describe_;
    private long diffSei2AbsSecond_;
    private long foldType_;
    private boolean isDispatch_;
    private boolean isShowMsg_;
    private String logId_;
    private String method_;
    private int monitor_;
    private long msgId_;
    private String msgProcessFilterK_;
    private String msgProcessFilterV_;
    private long priorityScore_;
    private long processAtSeiTimeMs_;
    private long randomDispatchMs_;
    private long roomId_;
    private com.yunke.dy.proto.DyProto$User user_;

    static DyProto$Common()
    {
        com.yunke.dy.proto.DyProto$Common v0_1 = new com.yunke.dy.proto.DyProto$Common();
        com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$Common, v0_1);
        return;
    }

    private DyProto$Common()
    {
        this.method_ = "";
        this.describe_ = "";
        this.logId_ = "";
        this.msgProcessFilterK_ = "";
        this.msgProcessFilterV_ = "";
        return;
    }

    public static bridge synthetic void A(com.yunke.dy.proto.DyProto$Common p0, long p1)
    {
        p0.setCreateTime(p1);
        return;
    }

    public static bridge synthetic void B(com.yunke.dy.proto.DyProto$Common p0, String p1)
    {
        p0.setDescribe(p1);
        return;
    }

    public static bridge synthetic void C(com.yunke.dy.proto.DyProto$Common p0, com.google.protobuf.ByteString p1)
    {
        p0.setDescribeBytes(p1);
        return;
    }

    public static bridge synthetic void D(com.yunke.dy.proto.DyProto$Common p0, long p1)
    {
        p0.setDiffSei2AbsSecond(p1);
        return;
    }

    public static bridge synthetic void E(com.yunke.dy.proto.DyProto$Common p0, long p1)
    {
        p0.setFoldType(p1);
        return;
    }

    public static bridge synthetic void F(com.yunke.dy.proto.DyProto$Common p0, boolean p1)
    {
        p0.setIsDispatch(p1);
        return;
    }

    public static bridge synthetic void G(com.yunke.dy.proto.DyProto$Common p0, boolean p1)
    {
        p0.setIsShowMsg(p1);
        return;
    }

    public static bridge synthetic void H(com.yunke.dy.proto.DyProto$Common p0, String p1)
    {
        p0.setLogId(p1);
        return;
    }

    public static bridge synthetic void I(com.yunke.dy.proto.DyProto$Common p0, com.google.protobuf.ByteString p1)
    {
        p0.setLogIdBytes(p1);
        return;
    }

    public static bridge synthetic void J(com.yunke.dy.proto.DyProto$Common p0, String p1)
    {
        p0.setMethod(p1);
        return;
    }

    public static bridge synthetic void K(com.yunke.dy.proto.DyProto$Common p0, com.google.protobuf.ByteString p1)
    {
        p0.setMethodBytes(p1);
        return;
    }

    public static bridge synthetic void L(com.yunke.dy.proto.DyProto$Common p0, int p1)
    {
        p0.setMonitor(p1);
        return;
    }

    public static bridge synthetic void M(com.yunke.dy.proto.DyProto$Common p0, long p1)
    {
        p0.setMsgId(p1);
        return;
    }

    public static bridge synthetic void N(com.yunke.dy.proto.DyProto$Common p0, String p1)
    {
        p0.setMsgProcessFilterK(p1);
        return;
    }

    public static bridge synthetic void O(com.yunke.dy.proto.DyProto$Common p0, com.google.protobuf.ByteString p1)
    {
        p0.setMsgProcessFilterKBytes(p1);
        return;
    }

    public static bridge synthetic void P(com.yunke.dy.proto.DyProto$Common p0, String p1)
    {
        p0.setMsgProcessFilterV(p1);
        return;
    }

    public static bridge synthetic void Q(com.yunke.dy.proto.DyProto$Common p0, com.google.protobuf.ByteString p1)
    {
        p0.setMsgProcessFilterVBytes(p1);
        return;
    }

    public static bridge synthetic void R(com.yunke.dy.proto.DyProto$Common p0, long p1)
    {
        p0.setPriorityScore(p1);
        return;
    }

    public static bridge synthetic void S(com.yunke.dy.proto.DyProto$Common p0, long p1)
    {
        p0.setProcessAtSeiTimeMs(p1);
        return;
    }

    public static bridge synthetic void T(com.yunke.dy.proto.DyProto$Common p0, long p1)
    {
        p0.setRandomDispatchMs(p1);
        return;
    }

    public static bridge synthetic void U(com.yunke.dy.proto.DyProto$Common p0, long p1)
    {
        p0.setRoomId(p1);
        return;
    }

    public static bridge synthetic void V(com.yunke.dy.proto.DyProto$Common p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.setUser(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$Common W()
    {
        return com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearAnchorFoldDuration();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearAnchorFoldType();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearAnchorFoldTypeV2();
        return;
    }

    private void clearAnchorFoldDuration()
    {
        this.anchorFoldDuration_ = 0;
        return;
    }

    private void clearAnchorFoldType()
    {
        this.anchorFoldType_ = 0;
        return;
    }

    private void clearAnchorFoldTypeV2()
    {
        this.anchorFoldTypeV2_ = 0;
        return;
    }

    private void clearChannelId()
    {
        this.channelId_ = 0;
        return;
    }

    private void clearCreateTime()
    {
        this.createTime_ = 0;
        return;
    }

    private void clearDescribe()
    {
        this.describe_ = com.yunke.dy.proto.DyProto$Common.getDefaultInstance().getDescribe();
        return;
    }

    private void clearDiffSei2AbsSecond()
    {
        this.diffSei2AbsSecond_ = 0;
        return;
    }

    private void clearFoldType()
    {
        this.foldType_ = 0;
        return;
    }

    private void clearIsDispatch()
    {
        this.isDispatch_ = 0;
        return;
    }

    private void clearIsShowMsg()
    {
        this.isShowMsg_ = 0;
        return;
    }

    private void clearLogId()
    {
        this.logId_ = com.yunke.dy.proto.DyProto$Common.getDefaultInstance().getLogId();
        return;
    }

    private void clearMethod()
    {
        this.method_ = com.yunke.dy.proto.DyProto$Common.getDefaultInstance().getMethod();
        return;
    }

    private void clearMonitor()
    {
        this.monitor_ = 0;
        return;
    }

    private void clearMsgId()
    {
        this.msgId_ = 0;
        return;
    }

    private void clearMsgProcessFilterK()
    {
        this.msgProcessFilterK_ = com.yunke.dy.proto.DyProto$Common.getDefaultInstance().getMsgProcessFilterK();
        return;
    }

    private void clearMsgProcessFilterV()
    {
        this.msgProcessFilterV_ = com.yunke.dy.proto.DyProto$Common.getDefaultInstance().getMsgProcessFilterV();
        return;
    }

    private void clearPriorityScore()
    {
        this.priorityScore_ = 0;
        return;
    }

    private void clearProcessAtSeiTimeMs()
    {
        this.processAtSeiTimeMs_ = 0;
        return;
    }

    private void clearRandomDispatchMs()
    {
        this.randomDispatchMs_ = 0;
        return;
    }

    private void clearRoomId()
    {
        this.roomId_ = 0;
        return;
    }

    private void clearUser()
    {
        this.user_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearChannelId();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearCreateTime();
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearDescribe();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearDiffSei2AbsSecond();
        return;
    }

    public static com.yunke.dy.proto.DyProto$Common getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearFoldType();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearIsDispatch();
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearIsShowMsg();
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearLogId();
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearMethod();
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearMonitor();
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
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearMsgId();
        return;
    }

    public static com.yunke.dy.proto.DyProto$Common$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$Common$Builder) com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$Common$Builder newBuilder(com.yunke.dy.proto.DyProto$Common p1)
    {
        return ((com.yunke.dy.proto.DyProto$Common$Builder) com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearMsgProcessFilterK();
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearMsgProcessFilterV();
        return;
    }

    public static com.yunke.dy.proto.DyProto$Common parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Common) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Common parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Common) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Common parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$Common) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Common parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Common) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Common parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Common) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Common parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Common) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Common parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Common) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Common parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Common) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Common parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$Common) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Common parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Common) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Common parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$Common) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Common parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Common) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearPriorityScore();
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearProcessAtSeiTimeMs();
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearRandomDispatchMs();
        return;
    }

    private void setAnchorFoldDuration(long p1)
    {
        this.anchorFoldDuration_ = p1;
        return;
    }

    private void setAnchorFoldType(long p1)
    {
        this.anchorFoldType_ = p1;
        return;
    }

    private void setAnchorFoldTypeV2(long p1)
    {
        this.anchorFoldTypeV2_ = p1;
        return;
    }

    private void setChannelId(long p1)
    {
        this.channelId_ = p1;
        return;
    }

    private void setCreateTime(long p1)
    {
        this.createTime_ = p1;
        return;
    }

    private void setDescribe(String p1)
    {
        p1.getClass();
        this.describe_ = p1;
        return;
    }

    private void setDescribeBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.describe_ = p1.toStringUtf8();
        return;
    }

    private void setDiffSei2AbsSecond(long p1)
    {
        this.diffSei2AbsSecond_ = p1;
        return;
    }

    private void setFoldType(long p1)
    {
        this.foldType_ = p1;
        return;
    }

    private void setIsDispatch(boolean p1)
    {
        this.isDispatch_ = p1;
        return;
    }

    private void setIsShowMsg(boolean p1)
    {
        this.isShowMsg_ = p1;
        return;
    }

    private void setLogId(String p1)
    {
        p1.getClass();
        this.logId_ = p1;
        return;
    }

    private void setLogIdBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.logId_ = p1.toStringUtf8();
        return;
    }

    private void setMethod(String p1)
    {
        p1.getClass();
        this.method_ = p1;
        return;
    }

    private void setMethodBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.method_ = p1.toStringUtf8();
        return;
    }

    private void setMonitor(int p1)
    {
        this.monitor_ = p1;
        return;
    }

    private void setMsgId(long p1)
    {
        this.msgId_ = p1;
        return;
    }

    private void setMsgProcessFilterK(String p1)
    {
        p1.getClass();
        this.msgProcessFilterK_ = p1;
        return;
    }

    private void setMsgProcessFilterKBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.msgProcessFilterK_ = p1.toStringUtf8();
        return;
    }

    private void setMsgProcessFilterV(String p1)
    {
        p1.getClass();
        this.msgProcessFilterV_ = p1;
        return;
    }

    private void setMsgProcessFilterVBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.msgProcessFilterV_ = p1.toStringUtf8();
        return;
    }

    private void setPriorityScore(long p1)
    {
        this.priorityScore_ = p1;
        return;
    }

    private void setProcessAtSeiTimeMs(long p1)
    {
        this.processAtSeiTimeMs_ = p1;
        return;
    }

    private void setRandomDispatchMs(long p1)
    {
        this.randomDispatchMs_ = p1;
        return;
    }

    private void setRoomId(long p1)
    {
        this.roomId_ = p1;
        return;
    }

    private void setUser(com.yunke.dy.proto.DyProto$User p1)
    {
        p1.getClass();
        this.user_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearRoomId();
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$Common p0)
    {
        p0.clearUser();
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$Common p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.mergeUser(p1);
        return;
    }

    public static bridge synthetic void w(com.yunke.dy.proto.DyProto$Common p0, long p1)
    {
        p0.setAnchorFoldDuration(p1);
        return;
    }

    public static bridge synthetic void x(com.yunke.dy.proto.DyProto$Common p0, long p1)
    {
        p0.setAnchorFoldType(p1);
        return;
    }

    public static bridge synthetic void y(com.yunke.dy.proto.DyProto$Common p0, long p1)
    {
        p0.setAnchorFoldTypeV2(p1);
        return;
    }

    public static bridge synthetic void z(com.yunke.dy.proto.DyProto$Common p0, long p1)
    {
        p0.setChannelId(p1);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p25, Object p26, Object p27)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p25.ordinal()]) {
            case 1:
                return new com.yunke.dy.proto.DyProto$Common();
            case 2:
                return new com.yunke.dy.proto.DyProto$Common$Builder(0);
            case 3:
                String v4 = "msgId_";
                String v6 = "createTime_";
                String v8 = "isShowMsg_";
                String v10 = "foldType_";
                String v12 = "priorityScore_";
                String v14 = "msgProcessFilterK_";
                String v16 = "user_";
                String v18 = "processAtSeiTimeMs_";
                String v20 = "isDispatch_";
                String v22 = "diffSei2AbsSecond_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE, "     ȈȈ\t\nȈ\rȈȈဉ ", new Object[] {"bitField0_", "anchorFoldDuration_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$Common.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$Common.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser(com.yunke.dy.proto.DyProto$Common.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$Common.PARSER = v0_2;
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

    public long getAnchorFoldDuration()
    {
        return this.anchorFoldDuration_;
    }

    public long getAnchorFoldType()
    {
        return this.anchorFoldType_;
    }

    public long getAnchorFoldTypeV2()
    {
        return this.anchorFoldTypeV2_;
    }

    public long getChannelId()
    {
        return this.channelId_;
    }

    public long getCreateTime()
    {
        return this.createTime_;
    }

    public String getDescribe()
    {
        return this.describe_;
    }

    public com.google.protobuf.ByteString getDescribeBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.describe_);
    }

    public long getDiffSei2AbsSecond()
    {
        return this.diffSei2AbsSecond_;
    }

    public long getFoldType()
    {
        return this.foldType_;
    }

    public boolean getIsDispatch()
    {
        return this.isDispatch_;
    }

    public boolean getIsShowMsg()
    {
        return this.isShowMsg_;
    }

    public String getLogId()
    {
        return this.logId_;
    }

    public com.google.protobuf.ByteString getLogIdBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.logId_);
    }

    public String getMethod()
    {
        return this.method_;
    }

    public com.google.protobuf.ByteString getMethodBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.method_);
    }

    public int getMonitor()
    {
        return this.monitor_;
    }

    public long getMsgId()
    {
        return this.msgId_;
    }

    public String getMsgProcessFilterK()
    {
        return this.msgProcessFilterK_;
    }

    public com.google.protobuf.ByteString getMsgProcessFilterKBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.msgProcessFilterK_);
    }

    public String getMsgProcessFilterV()
    {
        return this.msgProcessFilterV_;
    }

    public com.google.protobuf.ByteString getMsgProcessFilterVBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.msgProcessFilterV_);
    }

    public long getPriorityScore()
    {
        return this.priorityScore_;
    }

    public long getProcessAtSeiTimeMs()
    {
        return this.processAtSeiTimeMs_;
    }

    public long getRandomDispatchMs()
    {
        return this.randomDispatchMs_;
    }

    public long getRoomId()
    {
        return this.roomId_;
    }

    public com.yunke.dy.proto.DyProto$User getUser()
    {
        com.yunke.dy.proto.DyProto$User v0_1 = this.user_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$User.getDefaultInstance();
        }
        return v0_1;
    }

    public boolean hasUser()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
