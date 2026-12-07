package com.yunke.dy.proto;
public interface DyProto$ChatMessageOrBuilder implements com.google.protobuf.MessageLiteOrBuilder {

    public abstract long getAgreeMsgId();

    public abstract com.yunke.dy.proto.DyProto$Image getBackgroundImage();

    public abstract com.yunke.dy.proto.DyProto$Image getBackgroundImageV2();

    public abstract String getChatBy();

    public abstract com.google.protobuf.ByteString getChatByBytes();

    public abstract com.yunke.dy.proto.DyProto$Common getCommon();

    public abstract String getContent();

    public abstract com.google.protobuf.ByteString getContentBytes();

    public abstract long getEventTime();

    public abstract boolean getFromIntercom();

    public abstract String getFullScreenTextColor();

    public abstract com.google.protobuf.ByteString getFullScreenTextColorBytes();

    public abstract com.yunke.dy.proto.DyProto$Image getGiftImage();

    public abstract int getIndividualChatPriority();

    public abstract boolean getIntercomHideUserCard();

    public abstract com.yunke.dy.proto.DyProto$LandscapeAreaCommon getLandscapeAreaCommon();

    public abstract int getPriorityLevel();

    public abstract com.yunke.dy.proto.DyProto$PublicAreaCommon getPublicAreaCommon();

    public abstract com.yunke.dy.proto.DyProto$Text getRtfContent();

    public abstract boolean getSendReview();

    public abstract com.yunke.dy.proto.DyProto$User getUser();

    public abstract boolean getVisibleToSender();

    public abstract boolean hasBackgroundImage();

    public abstract boolean hasBackgroundImageV2();

    public abstract boolean hasCommon();

    public abstract boolean hasGiftImage();

    public abstract boolean hasLandscapeAreaCommon();

    public abstract boolean hasPublicAreaCommon();

    public abstract boolean hasRtfContent();

    public abstract boolean hasUser();
}
