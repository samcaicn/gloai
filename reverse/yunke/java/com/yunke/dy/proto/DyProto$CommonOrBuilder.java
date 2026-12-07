package com.yunke.dy.proto;
public interface DyProto$CommonOrBuilder implements com.google.protobuf.MessageLiteOrBuilder {

    public abstract long getAnchorFoldDuration();

    public abstract long getAnchorFoldType();

    public abstract long getAnchorFoldTypeV2();

    public abstract long getChannelId();

    public abstract long getCreateTime();

    public abstract String getDescribe();

    public abstract com.google.protobuf.ByteString getDescribeBytes();

    public abstract long getDiffSei2AbsSecond();

    public abstract long getFoldType();

    public abstract boolean getIsDispatch();

    public abstract boolean getIsShowMsg();

    public abstract String getLogId();

    public abstract com.google.protobuf.ByteString getLogIdBytes();

    public abstract String getMethod();

    public abstract com.google.protobuf.ByteString getMethodBytes();

    public abstract int getMonitor();

    public abstract long getMsgId();

    public abstract String getMsgProcessFilterK();

    public abstract com.google.protobuf.ByteString getMsgProcessFilterKBytes();

    public abstract String getMsgProcessFilterV();

    public abstract com.google.protobuf.ByteString getMsgProcessFilterVBytes();

    public abstract long getPriorityScore();

    public abstract long getProcessAtSeiTimeMs();

    public abstract long getRandomDispatchMs();

    public abstract long getRoomId();

    public abstract com.yunke.dy.proto.DyProto$User getUser();

    public abstract boolean hasUser();
}
