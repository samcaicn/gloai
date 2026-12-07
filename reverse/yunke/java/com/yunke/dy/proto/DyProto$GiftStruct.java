package com.yunke.dy.proto;
public final class DyProto$GiftStruct extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$GiftStructOrBuilder {
    public static final int ACTIONTYPE_FIELD_NUMBER = 22;
    public static final int COMBO_FIELD_NUMBER = 10;
    private static final com.yunke.dy.proto.DyProto$GiftStruct DEFAULT_INSTANCE = None;
    public static final int DESCRIBE_FIELD_NUMBER = 2;
    public static final int DIAMONDCOUNT_FIELD_NUMBER = 12;
    public static final int DOODLE_FIELD_NUMBER = 8;
    public static final int DURATION_FIELD_NUMBER = 4;
    public static final int FORCUSTOM_FIELD_NUMBER = 19;
    public static final int FORFANSCLUB_FIELD_NUMBER = 9;
    public static final int FORLINKMIC_FIELD_NUMBER = 7;
    public static final int GIFTLABELICON_FIELD_NUMBER = 15;
    public static final int ICON_FIELD_NUMBER = 21;
    public static final int ID_FIELD_NUMBER = 5;
    public static final int IMAGE_FIELD_NUMBER = 1;
    public static final int ISDISPLAYEDONPANEL_FIELD_NUMBER = 13;
    public static final int MANUAL_FIELD_NUMBER = 18;
    public static final int NAME_FIELD_NUMBER = 16;
    public static final int NOTIFY_FIELD_NUMBER = 3;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int PRIMARYEFFECTID_FIELD_NUMBER = 14;
    public static final int REGION_FIELD_NUMBER = 17;
    public static final int TYPE_FIELD_NUMBER = 11;
    private int actionType_;
    private int bitField0_;
    private boolean combo_;
    private String describe_;
    private int diamondCount_;
    private boolean doodle_;
    private long duration_;
    private boolean forCustom_;
    private boolean forFansclub_;
    private boolean forLinkmic_;
    private com.yunke.dy.proto.DyProto$Image giftLabelIcon_;
    private com.yunke.dy.proto.DyProto$Image icon_;
    private long id_;
    private com.yunke.dy.proto.DyProto$Image image_;
    private boolean isDisplayedOnPanel_;
    private String manual_;
    private String name_;
    private boolean notify_;
    private long primaryEffectId_;
    private String region_;
    private int type_;

    static DyProto$GiftStruct()
    {
        com.yunke.dy.proto.DyProto$GiftStruct v0_1 = new com.yunke.dy.proto.DyProto$GiftStruct();
        com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$GiftStruct, v0_1);
        return;
    }

    private DyProto$GiftStruct()
    {
        this.describe_ = "";
        this.name_ = "";
        this.region_ = "";
        this.manual_ = "";
        return;
    }

    public static bridge synthetic void A(com.yunke.dy.proto.DyProto$GiftStruct p0, com.google.protobuf.ByteString p1)
    {
        p0.setDescribeBytes(p1);
        return;
    }

    public static bridge synthetic void B(com.yunke.dy.proto.DyProto$GiftStruct p0, int p1)
    {
        p0.setDiamondCount(p1);
        return;
    }

    public static bridge synthetic void C(com.yunke.dy.proto.DyProto$GiftStruct p0, boolean p1)
    {
        p0.setDoodle(p1);
        return;
    }

    public static bridge synthetic void D(com.yunke.dy.proto.DyProto$GiftStruct p0, long p1)
    {
        p0.setDuration(p1);
        return;
    }

    public static bridge synthetic void E(com.yunke.dy.proto.DyProto$GiftStruct p0, boolean p1)
    {
        p0.setForCustom(p1);
        return;
    }

    public static bridge synthetic void F(com.yunke.dy.proto.DyProto$GiftStruct p0, boolean p1)
    {
        p0.setForFansclub(p1);
        return;
    }

    public static bridge synthetic void G(com.yunke.dy.proto.DyProto$GiftStruct p0, boolean p1)
    {
        p0.setForLinkmic(p1);
        return;
    }

    public static bridge synthetic void H(com.yunke.dy.proto.DyProto$GiftStruct p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setGiftLabelIcon(p1);
        return;
    }

    public static bridge synthetic void I(com.yunke.dy.proto.DyProto$GiftStruct p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setIcon(p1);
        return;
    }

    public static bridge synthetic void J(com.yunke.dy.proto.DyProto$GiftStruct p0, long p1)
    {
        p0.setId(p1);
        return;
    }

    public static bridge synthetic void K(com.yunke.dy.proto.DyProto$GiftStruct p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setImage(p1);
        return;
    }

    public static bridge synthetic void L(com.yunke.dy.proto.DyProto$GiftStruct p0, boolean p1)
    {
        p0.setIsDisplayedOnPanel(p1);
        return;
    }

    public static bridge synthetic void M(com.yunke.dy.proto.DyProto$GiftStruct p0, String p1)
    {
        p0.setManual(p1);
        return;
    }

    public static bridge synthetic void N(com.yunke.dy.proto.DyProto$GiftStruct p0, com.google.protobuf.ByteString p1)
    {
        p0.setManualBytes(p1);
        return;
    }

    public static bridge synthetic void O(com.yunke.dy.proto.DyProto$GiftStruct p0, String p1)
    {
        p0.setName(p1);
        return;
    }

    public static bridge synthetic void P(com.yunke.dy.proto.DyProto$GiftStruct p0, com.google.protobuf.ByteString p1)
    {
        p0.setNameBytes(p1);
        return;
    }

    public static bridge synthetic void Q(com.yunke.dy.proto.DyProto$GiftStruct p0, boolean p1)
    {
        p0.setNotify(p1);
        return;
    }

    public static bridge synthetic void R(com.yunke.dy.proto.DyProto$GiftStruct p0, long p1)
    {
        p0.setPrimaryEffectId(p1);
        return;
    }

    public static bridge synthetic void S(com.yunke.dy.proto.DyProto$GiftStruct p0, String p1)
    {
        p0.setRegion(p1);
        return;
    }

    public static bridge synthetic void T(com.yunke.dy.proto.DyProto$GiftStruct p0, com.google.protobuf.ByteString p1)
    {
        p0.setRegionBytes(p1);
        return;
    }

    public static bridge synthetic void U(com.yunke.dy.proto.DyProto$GiftStruct p0, int p1)
    {
        p0.setType(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$GiftStruct V()
    {
        return com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearActionType();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearCombo();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearDescribe();
        return;
    }

    private void clearActionType()
    {
        this.actionType_ = 0;
        return;
    }

    private void clearCombo()
    {
        this.combo_ = 0;
        return;
    }

    private void clearDescribe()
    {
        this.describe_ = com.yunke.dy.proto.DyProto$GiftStruct.getDefaultInstance().getDescribe();
        return;
    }

    private void clearDiamondCount()
    {
        this.diamondCount_ = 0;
        return;
    }

    private void clearDoodle()
    {
        this.doodle_ = 0;
        return;
    }

    private void clearDuration()
    {
        this.duration_ = 0;
        return;
    }

    private void clearForCustom()
    {
        this.forCustom_ = 0;
        return;
    }

    private void clearForFansclub()
    {
        this.forFansclub_ = 0;
        return;
    }

    private void clearForLinkmic()
    {
        this.forLinkmic_ = 0;
        return;
    }

    private void clearGiftLabelIcon()
    {
        this.giftLabelIcon_ = 0;
        this.bitField0_ = (this.bitField0_ & -3);
        return;
    }

    private void clearIcon()
    {
        this.icon_ = 0;
        this.bitField0_ = (this.bitField0_ & -5);
        return;
    }

    private void clearId()
    {
        this.id_ = 0;
        return;
    }

    private void clearImage()
    {
        this.image_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearIsDisplayedOnPanel()
    {
        this.isDisplayedOnPanel_ = 0;
        return;
    }

    private void clearManual()
    {
        this.manual_ = com.yunke.dy.proto.DyProto$GiftStruct.getDefaultInstance().getManual();
        return;
    }

    private void clearName()
    {
        this.name_ = com.yunke.dy.proto.DyProto$GiftStruct.getDefaultInstance().getName();
        return;
    }

    private void clearNotify()
    {
        this.notify_ = 0;
        return;
    }

    private void clearPrimaryEffectId()
    {
        this.primaryEffectId_ = 0;
        return;
    }

    private void clearRegion()
    {
        this.region_ = com.yunke.dy.proto.DyProto$GiftStruct.getDefaultInstance().getRegion();
        return;
    }

    private void clearType()
    {
        this.type_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearDiamondCount();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearDoodle();
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearDuration();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearForCustom();
        return;
    }

    public static com.yunke.dy.proto.DyProto$GiftStruct getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearForFansclub();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearForLinkmic();
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearGiftLabelIcon();
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearIcon();
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearId();
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearImage();
        return;
    }

    private void mergeGiftLabelIcon(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.giftLabelIcon_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.giftLabelIcon_ = p3;
        } else {
            this.giftLabelIcon_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.giftLabelIcon_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    private void mergeIcon(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.icon_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.icon_ = p3;
        } else {
            this.icon_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.icon_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void mergeImage(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.image_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.image_ = p3;
        } else {
            this.image_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.image_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearIsDisplayedOnPanel();
        return;
    }

    public static com.yunke.dy.proto.DyProto$GiftStruct$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$GiftStruct$Builder) com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$GiftStruct$Builder newBuilder(com.yunke.dy.proto.DyProto$GiftStruct p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftStruct$Builder) com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearManual();
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearName();
        return;
    }

    public static com.yunke.dy.proto.DyProto$GiftStruct parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftStruct) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftStruct parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftStruct) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$GiftStruct parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftStruct) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftStruct parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftStruct) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$GiftStruct parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftStruct) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftStruct parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftStruct) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$GiftStruct parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftStruct) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftStruct parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftStruct) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$GiftStruct parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftStruct) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftStruct parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftStruct) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$GiftStruct parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftStruct) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftStruct parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftStruct) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearNotify();
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearPrimaryEffectId();
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearRegion();
        return;
    }

    private void setActionType(int p1)
    {
        this.actionType_ = p1;
        return;
    }

    private void setCombo(boolean p1)
    {
        this.combo_ = p1;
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

    private void setDiamondCount(int p1)
    {
        this.diamondCount_ = p1;
        return;
    }

    private void setDoodle(boolean p1)
    {
        this.doodle_ = p1;
        return;
    }

    private void setDuration(long p1)
    {
        this.duration_ = p1;
        return;
    }

    private void setForCustom(boolean p1)
    {
        this.forCustom_ = p1;
        return;
    }

    private void setForFansclub(boolean p1)
    {
        this.forFansclub_ = p1;
        return;
    }

    private void setForLinkmic(boolean p1)
    {
        this.forLinkmic_ = p1;
        return;
    }

    private void setGiftLabelIcon(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.giftLabelIcon_ = p1;
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    private void setIcon(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.icon_ = p1;
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void setId(long p1)
    {
        this.id_ = p1;
        return;
    }

    private void setImage(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.image_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setIsDisplayedOnPanel(boolean p1)
    {
        this.isDisplayedOnPanel_ = p1;
        return;
    }

    private void setManual(String p1)
    {
        p1.getClass();
        this.manual_ = p1;
        return;
    }

    private void setManualBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.manual_ = p1.toStringUtf8();
        return;
    }

    private void setName(String p1)
    {
        p1.getClass();
        this.name_ = p1;
        return;
    }

    private void setNameBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.name_ = p1.toStringUtf8();
        return;
    }

    private void setNotify(boolean p1)
    {
        this.notify_ = p1;
        return;
    }

    private void setPrimaryEffectId(long p1)
    {
        this.primaryEffectId_ = p1;
        return;
    }

    private void setRegion(String p1)
    {
        p1.getClass();
        this.region_ = p1;
        return;
    }

    private void setRegionBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.region_ = p1.toStringUtf8();
        return;
    }

    private void setType(int p1)
    {
        this.type_ = p1;
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$GiftStruct p0)
    {
        p0.clearType();
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$GiftStruct p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeGiftLabelIcon(p1);
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$GiftStruct p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeIcon(p1);
        return;
    }

    public static bridge synthetic void w(com.yunke.dy.proto.DyProto$GiftStruct p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeImage(p1);
        return;
    }

    public static bridge synthetic void x(com.yunke.dy.proto.DyProto$GiftStruct p0, int p1)
    {
        p0.setActionType(p1);
        return;
    }

    public static bridge synthetic void y(com.yunke.dy.proto.DyProto$GiftStruct p0, boolean p1)
    {
        p0.setCombo(p1);
        return;
    }

    public static bridge synthetic void z(com.yunke.dy.proto.DyProto$GiftStruct p0, String p1)
    {
        p0.setDescribe(p1);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p24, Object p25, Object p26)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p24.ordinal()]) {
            case 1:
                return new com.yunke.dy.proto.DyProto$GiftStruct();
            case 2:
                return new com.yunke.dy.proto.DyProto$GiftStruct$Builder(0);
            case 3:
                String v4 = "describe_";
                String v6 = "duration_";
                String v8 = "forLinkmic_";
                String v10 = "forFansclub_";
                String v12 = "type_";
                String v14 = "isDisplayedOnPanel_";
                String v16 = "giftLabelIcon_";
                String v18 = "region_";
                String v20 = "forCustom_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE, "     ဉ Ȉ\t\n\rဉȈȈȈဉ", new Object[] {"bitField0_", "actionType_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$GiftStruct.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$GiftStruct.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser(com.yunke.dy.proto.DyProto$GiftStruct.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$GiftStruct.PARSER = v0_2;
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

    public int getActionType()
    {
        return this.actionType_;
    }

    public boolean getCombo()
    {
        return this.combo_;
    }

    public String getDescribe()
    {
        return this.describe_;
    }

    public com.google.protobuf.ByteString getDescribeBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.describe_);
    }

    public int getDiamondCount()
    {
        return this.diamondCount_;
    }

    public boolean getDoodle()
    {
        return this.doodle_;
    }

    public long getDuration()
    {
        return this.duration_;
    }

    public boolean getForCustom()
    {
        return this.forCustom_;
    }

    public boolean getForFansclub()
    {
        return this.forFansclub_;
    }

    public boolean getForLinkmic()
    {
        return this.forLinkmic_;
    }

    public com.yunke.dy.proto.DyProto$Image getGiftLabelIcon()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.giftLabelIcon_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$Image getIcon()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.icon_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public long getId()
    {
        return this.id_;
    }

    public com.yunke.dy.proto.DyProto$Image getImage()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.image_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public boolean getIsDisplayedOnPanel()
    {
        return this.isDisplayedOnPanel_;
    }

    public String getManual()
    {
        return this.manual_;
    }

    public com.google.protobuf.ByteString getManualBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.manual_);
    }

    public String getName()
    {
        return this.name_;
    }

    public com.google.protobuf.ByteString getNameBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.name_);
    }

    public boolean getNotify()
    {
        return this.notify_;
    }

    public long getPrimaryEffectId()
    {
        return this.primaryEffectId_;
    }

    public String getRegion()
    {
        return this.region_;
    }

    public com.google.protobuf.ByteString getRegionBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.region_);
    }

    public int getType()
    {
        return this.type_;
    }

    public boolean hasGiftLabelIcon()
    {
        if ((this.bitField0_ & 2) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasIcon()
    {
        if ((this.bitField0_ & 4) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasImage()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
