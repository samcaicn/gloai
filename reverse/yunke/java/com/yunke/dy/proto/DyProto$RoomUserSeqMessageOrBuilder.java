package com.yunke.dy.proto;
public interface DyProto$RoomUserSeqMessageOrBuilder implements com.google.protobuf.MessageLiteOrBuilder {

    public abstract com.yunke.dy.proto.DyProto$Common getCommon();

    public abstract String getOnlineUserForAnchor();

    public abstract com.google.protobuf.ByteString getOnlineUserForAnchorBytes();

    public abstract String getPopStr();

    public abstract com.google.protobuf.ByteString getPopStrBytes();

    public abstract long getPopularity();

    public abstract com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor getRanksList(int p0);

    public abstract int getRanksListCount();

    public abstract java.util.List getRanksListList();

    public abstract com.yunke.dy.proto.DyProto$RoomUserSeqMessageContributor getSeatsList(int p0);

    public abstract int getSeatsListCount();

    public abstract java.util.List getSeatsListList();

    public abstract long getTotal();

    public abstract String getTotalPvForAnchor();

    public abstract com.google.protobuf.ByteString getTotalPvForAnchorBytes();

    public abstract String getTotalStr();

    public abstract com.google.protobuf.ByteString getTotalStrBytes();

    public abstract long getTotalUser();

    public abstract String getTotalUserStr();

    public abstract com.google.protobuf.ByteString getTotalUserStrBytes();

    public abstract String getUpRightStatsStr();

    public abstract com.google.protobuf.ByteString getUpRightStatsStrBytes();

    public abstract String getUpRightStatsStrComplete();

    public abstract com.google.protobuf.ByteString getUpRightStatsStrCompleteBytes();

    public abstract boolean hasCommon();
}
