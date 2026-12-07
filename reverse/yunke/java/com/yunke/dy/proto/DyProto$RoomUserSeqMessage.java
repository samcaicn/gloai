package com.yunke.dy.proto;
public final class DyProto$RoomUserSeqMessage extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$RoomUserSeqMessageOrBuilder {
    public static final int COMMON_FIELD_NUMBER = 1;
    private static final com.yunke.dy.proto.DyProto$RoomUserSeqMessage DEFAULT_INSTANCE = None;
    public static final int ONLINEUSERFORANCHOR_FIELD_NUMBER = 10;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int POPSTR_FIELD_NUMBER = 4;
    public static final int POPULARITY_FIELD_NUMBER = 6;
    public static final int RANKSLIST_FIELD_NUMBER = 2;
    public static final int SEATSLIST_FIELD_NUMBER = 5;
    public static final int TOTALPVFORANCHOR_FIELD_NUMBER = 11;
    public static final int TOTALSTR_FIELD_NUMBER = 9;
    public static final int TOTALUSERSTR_FIELD_NUMBER = 8;
    public static final int TOTALUSER_FIELD_NUMBER = 7;
    public static final int TOTAL_FIELD_NUMBER = 3;
    public static final int UPRIGHTSTATSSTRCOMPLETE_FIELD_NUMBER = 13;
    public static final int UPRIGHTSTATSSTR_FIELD_NUMBER = 12;
    private int bitField0_;
    private com.yunke.dy.proto.DyProto$Common common_;
    private String onlineUserForAnchor_;
    private String popStr_;
    private long popularity_;
    private com.google.protobuf.Internal$ProtobufList ranksList_;
    private com.google.protobuf.Internal$ProtobufList seatsList_;
    private String totalPvForAnchor_;
    private String totalStr_;
    private String totalUserStr_;
    private long totalUser_;
    private long total_;
    private String upRightStatsStrComplete_;
    private String upRightStatsStr_;

    static DyProto$RoomUserSeqMessage()
    {
        com.yunke.dy.proto.DyProto$RoomUserSeqMessage v0_1 = new com.yunke.dy.proto.DyProto$RoomUserSeqMessage();
        com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$RoomUserSeqMessage, v0_1);
        return;
    }

    private DyProto$RoomUserSeqMessage()
    {
        this.ranksList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        this.popStr_ = "";
        this.seatsList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        this.totalUserStr_ = "";
        this.totalStr_ = "";
        this.onlineUserForAnchor_ = "";
        this.totalPvForAnchor_ = "";
        this.upRightStatsStr_ = "";
        this.upRightStatsStrComplete_ = "";
        return;
    }

    public static bridge synthetic void A(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setPopStrBytes(p1);
        return;
    }

    public static bridge synthetic void B(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, long p1)
    {
        p0.setPopularity(p1);
        return;
    }

    public static bridge synthetic void C(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, int p1, com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p2)
    {
        p0.setRanksList(p1, p2);
        return;
    }

    public static bridge synthetic void D(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, int p1, com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p2)
    {
        p0.setSeatsList(p1, p2);
        return;
    }

    public static bridge synthetic void E(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, long p1)
    {
        p0.setTotal(p1);
        return;
    }

    public static bridge synthetic void F(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, String p1)
    {
        p0.setTotalPvForAnchor(p1);
        return;
    }

    public static bridge synthetic void G(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setTotalPvForAnchorBytes(p1);
        return;
    }

    public static bridge synthetic void H(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, String p1)
    {
        p0.setTotalStr(p1);
        return;
    }

    public static bridge synthetic void I(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setTotalStrBytes(p1);
        return;
    }

    public static bridge synthetic void J(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, long p1)
    {
        p0.setTotalUser(p1);
        return;
    }

    public static bridge synthetic void K(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, String p1)
    {
        p0.setTotalUserStr(p1);
        return;
    }

    public static bridge synthetic void L(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setTotalUserStrBytes(p1);
        return;
    }

    public static bridge synthetic void M(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, String p1)
    {
        p0.setUpRightStatsStr(p1);
        return;
    }

    public static bridge synthetic void N(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setUpRightStatsStrBytes(p1);
        return;
    }

    public static bridge synthetic void O(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, String p1)
    {
        p0.setUpRightStatsStrComplete(p1);
        return;
    }

    public static bridge synthetic void P(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setUpRightStatsStrCompleteBytes(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$RoomUserSeqMessage Q()
    {
        return com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, Iterable p1)
    {
        p0.addAllRanksList(p1);
        return;
    }

    private void addAllRanksList(Iterable p1)
    {
        this.ensureRanksListIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.ranksList_);
        return;
    }

    private void addAllSeatsList(Iterable p1)
    {
        this.ensureSeatsListIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.seatsList_);
        return;
    }

    private void addRanksList(int p1, com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p2)
    {
        p2.getClass();
        this.ensureRanksListIsMutable();
        this.ranksList_.add(p1, p2);
        return;
    }

    private void addRanksList(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p1)
    {
        p1.getClass();
        this.ensureRanksListIsMutable();
        this.ranksList_.add(p1);
        return;
    }

    private void addSeatsList(int p1, com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p2)
    {
        p2.getClass();
        this.ensureSeatsListIsMutable();
        this.seatsList_.add(p1, p2);
        return;
    }

    private void addSeatsList(com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p1)
    {
        p1.getClass();
        this.ensureSeatsListIsMutable();
        this.seatsList_.add(p1);
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, Iterable p1)
    {
        p0.addAllSeatsList(p1);
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, int p1, com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p2)
    {
        p0.addRanksList(p1, p2);
        return;
    }

    private void clearCommon()
    {
        this.common_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearOnlineUserForAnchor()
    {
        this.onlineUserForAnchor_ = com.yunke.dy.proto.DyProto$RoomUserSeqMessage.getDefaultInstance().getOnlineUserForAnchor();
        return;
    }

    private void clearPopStr()
    {
        this.popStr_ = com.yunke.dy.proto.DyProto$RoomUserSeqMessage.getDefaultInstance().getPopStr();
        return;
    }

    private void clearPopularity()
    {
        this.popularity_ = 0;
        return;
    }

    private void clearRanksList()
    {
        this.ranksList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        return;
    }

    private void clearSeatsList()
    {
        this.seatsList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        return;
    }

    private void clearTotal()
    {
        this.total_ = 0;
        return;
    }

    private void clearTotalPvForAnchor()
    {
        this.totalPvForAnchor_ = com.yunke.dy.proto.DyProto$RoomUserSeqMessage.getDefaultInstance().getTotalPvForAnchor();
        return;
    }

    private void clearTotalStr()
    {
        this.totalStr_ = com.yunke.dy.proto.DyProto$RoomUserSeqMessage.getDefaultInstance().getTotalStr();
        return;
    }

    private void clearTotalUser()
    {
        this.totalUser_ = 0;
        return;
    }

    private void clearTotalUserStr()
    {
        this.totalUserStr_ = com.yunke.dy.proto.DyProto$RoomUserSeqMessage.getDefaultInstance().getTotalUserStr();
        return;
    }

    private void clearUpRightStatsStr()
    {
        this.upRightStatsStr_ = com.yunke.dy.proto.DyProto$RoomUserSeqMessage.getDefaultInstance().getUpRightStatsStr();
        return;
    }

    private void clearUpRightStatsStrComplete()
    {
        this.upRightStatsStrComplete_ = com.yunke.dy.proto.DyProto$RoomUserSeqMessage.getDefaultInstance().getUpRightStatsStrComplete();
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p1)
    {
        p0.addRanksList(p1);
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, int p1, com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p2)
    {
        p0.addSeatsList(p1, p2);
        return;
    }

    private void ensureRanksListIsMutable()
    {
        com.google.protobuf.Internal$ProtobufList v0_0 = this.ranksList_;
        if (!v0_0.isModifiable()) {
            this.ranksList_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    private void ensureSeatsListIsMutable()
    {
        com.google.protobuf.Internal$ProtobufList v0_0 = this.seatsList_;
        if (!v0_0.isModifiable()) {
            this.seatsList_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p1)
    {
        p0.addSeatsList(p1);
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0)
    {
        p0.clearCommon();
        return;
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessage getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0)
    {
        p0.clearOnlineUserForAnchor();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0)
    {
        p0.clearPopStr();
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0)
    {
        p0.clearPopularity();
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0)
    {
        p0.clearRanksList();
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0)
    {
        p0.clearSeatsList();
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0)
    {
        p0.clearTotal();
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

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0)
    {
        p0.clearTotalPvForAnchor();
        return;
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessage$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessage$Builder) com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessage$Builder newBuilder(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessage$Builder) com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0)
    {
        p0.clearTotalStr();
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0)
    {
        p0.clearTotalUser();
        return;
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessage parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessage parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessage parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessage parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessage parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessage parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessage parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessage parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessage parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessage parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessage parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$RoomUserSeqMessage parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0)
    {
        p0.clearTotalUserStr();
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0)
    {
        p0.clearUpRightStatsStr();
        return;
    }

    private void removeRanksList(int p1)
    {
        this.ensureRanksListIsMutable();
        this.ranksList_.remove(p1);
        return;
    }

    private void removeSeatsList(int p1)
    {
        this.ensureSeatsListIsMutable();
        this.seatsList_.remove(p1);
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0)
    {
        p0.clearUpRightStatsStrComplete();
        return;
    }

    private void setCommon(com.yunke.dy.proto.DyProto$Common p1)
    {
        p1.getClass();
        this.common_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setOnlineUserForAnchor(String p1)
    {
        p1.getClass();
        this.onlineUserForAnchor_ = p1;
        return;
    }

    private void setOnlineUserForAnchorBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.onlineUserForAnchor_ = p1.toStringUtf8();
        return;
    }

    private void setPopStr(String p1)
    {
        p1.getClass();
        this.popStr_ = p1;
        return;
    }

    private void setPopStrBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.popStr_ = p1.toStringUtf8();
        return;
    }

    private void setPopularity(long p1)
    {
        this.popularity_ = p1;
        return;
    }

    private void setRanksList(int p1, com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p2)
    {
        p2.getClass();
        this.ensureRanksListIsMutable();
        this.ranksList_.set(p1, p2);
        return;
    }

    private void setSeatsList(int p1, com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor p2)
    {
        p2.getClass();
        this.ensureSeatsListIsMutable();
        this.seatsList_.set(p1, p2);
        return;
    }

    private void setTotal(long p1)
    {
        this.total_ = p1;
        return;
    }

    private void setTotalPvForAnchor(String p1)
    {
        p1.getClass();
        this.totalPvForAnchor_ = p1;
        return;
    }

    private void setTotalPvForAnchorBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.totalPvForAnchor_ = p1.toStringUtf8();
        return;
    }

    private void setTotalStr(String p1)
    {
        p1.getClass();
        this.totalStr_ = p1;
        return;
    }

    private void setTotalStrBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.totalStr_ = p1.toStringUtf8();
        return;
    }

    private void setTotalUser(long p1)
    {
        this.totalUser_ = p1;
        return;
    }

    private void setTotalUserStr(String p1)
    {
        p1.getClass();
        this.totalUserStr_ = p1;
        return;
    }

    private void setTotalUserStrBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.totalUserStr_ = p1.toStringUtf8();
        return;
    }

    private void setUpRightStatsStr(String p1)
    {
        p1.getClass();
        this.upRightStatsStr_ = p1;
        return;
    }

    private void setUpRightStatsStrBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.upRightStatsStr_ = p1.toStringUtf8();
        return;
    }

    private void setUpRightStatsStrComplete(String p1)
    {
        p1.getClass();
        this.upRightStatsStrComplete_ = p1;
        return;
    }

    private void setUpRightStatsStrCompleteBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.upRightStatsStrComplete_ = p1.toStringUtf8();
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.mergeCommon(p1);
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, int p1)
    {
        p0.removeRanksList(p1);
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, int p1)
    {
        p0.removeSeatsList(p1);
        return;
    }

    public static bridge synthetic void w(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.setCommon(p1);
        return;
    }

    public static bridge synthetic void x(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, String p1)
    {
        p0.setOnlineUserForAnchor(p1);
        return;
    }

    public static bridge synthetic void y(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setOnlineUserForAnchorBytes(p1);
        return;
    }

    public static bridge synthetic void z(com.yunke.dy.proto.DyProto$RoomUserSeqMessage p0, String p1)
    {
        p0.setPopStr(p1);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p19, Object p20, Object p21)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p19.ordinal()]) {
            case 1:
                return new com.yunke.dy.proto.DyProto$RoomUserSeqMessage();
            case 2:
                return new com.yunke.dy.proto.DyProto$RoomUserSeqMessage$Builder(0);
            case 3:
                String v4 = "ranksList_";
                String v6 = "total_";
                String v8 = "seatsList_";
                String v10 = "popularity_";
                String v12 = "totalUserStr_";
                String v14 = "onlineUserForAnchor_";
                String v16 = "upRightStatsStr_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE, " \r \r\r  ဉ ȈȈ\tȈ\nȈȈȈ\rȈ", new Object[] {"bitField0_", "upRightStatsStrComplete_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$RoomUserSeqMessage.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$RoomUserSeqMessage.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser(com.yunke.dy.proto.DyProto$RoomUserSeqMessage.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$RoomUserSeqMessage.PARSER = v0_2;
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

    public com.yunke.dy.proto.DyProto$Common getCommon()
    {
        com.yunke.dy.proto.DyProto$Common v0_1 = this.common_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Common.getDefaultInstance();
        }
        return v0_1;
    }

    public String getOnlineUserForAnchor()
    {
        return this.onlineUserForAnchor_;
    }

    public com.google.protobuf.ByteString getOnlineUserForAnchorBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.onlineUserForAnchor_);
    }

    public String getPopStr()
    {
        return this.popStr_;
    }

    public com.google.protobuf.ByteString getPopStrBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.popStr_);
    }

    public long getPopularity()
    {
        return this.popularity_;
    }

    public com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor getRanksList(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor) this.ranksList_.get(p1));
    }

    public int getRanksListCount()
    {
        return this.ranksList_.size();
    }

    public java.util.List getRanksListList()
    {
        return this.ranksList_;
    }

    public com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributorOrBuilder getRanksListOrBuilder(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributorOrBuilder) this.ranksList_.get(p1));
    }

    public java.util.List getRanksListOrBuilderList()
    {
        return this.ranksList_;
    }

    public com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor getSeatsList(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor) this.seatsList_.get(p1));
    }

    public int getSeatsListCount()
    {
        return this.seatsList_.size();
    }

    public java.util.List getSeatsListList()
    {
        return this.seatsList_;
    }

    public com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributorOrBuilder getSeatsListOrBuilder(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributorOrBuilder) this.seatsList_.get(p1));
    }

    public java.util.List getSeatsListOrBuilderList()
    {
        return this.seatsList_;
    }

    public long getTotal()
    {
        return this.total_;
    }

    public String getTotalPvForAnchor()
    {
        return this.totalPvForAnchor_;
    }

    public com.google.protobuf.ByteString getTotalPvForAnchorBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.totalPvForAnchor_);
    }

    public String getTotalStr()
    {
        return this.totalStr_;
    }

    public com.google.protobuf.ByteString getTotalStrBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.totalStr_);
    }

    public long getTotalUser()
    {
        return this.totalUser_;
    }

    public String getTotalUserStr()
    {
        return this.totalUserStr_;
    }

    public com.google.protobuf.ByteString getTotalUserStrBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.totalUserStr_);
    }

    public String getUpRightStatsStr()
    {
        return this.upRightStatsStr_;
    }

    public com.google.protobuf.ByteString getUpRightStatsStrBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.upRightStatsStr_);
    }

    public String getUpRightStatsStrComplete()
    {
        return this.upRightStatsStrComplete_;
    }

    public com.google.protobuf.ByteString getUpRightStatsStrCompleteBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.upRightStatsStrComplete_);
    }

    public boolean hasCommon()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
