package com.yunke.dy.proto;
public final class DyProto$EffectConfig extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$EffectConfigOrBuilder {
    public static final int ALIGNMENTOFFSET_FIELD_NUMBER = 22;
    public static final int ALIGNMENT_FIELD_NUMBER = 21;
    public static final int ANIMASSETID_FIELD_NUMBER = 7;
    public static final int ANIMATEDBADGE_FIELD_NUMBER = 11;
    public static final int AVATARPOS_FIELD_NUMBER = 3;
    public static final int BADGE_FIELD_NUMBER = 8;
    public static final int CENTERANIMASSETID_FIELD_NUMBER = 14;
    private static final com.yunke.dy.proto.DyProto$EffectConfig DEFAULT_INSTANCE = None;
    public static final int DRESSID_FIELD_NUMBER = 20;
    public static final int DYNAMICIMAGE_FIELD_NUMBER = 15;
    public static final int EXTRAMAP_FIELD_NUMBER = 16;
    public static final int FLEXSETTINGARRAYLIST_FIELD_NUMBER = 9;
    public static final int HASSWEEPLIGHT_FIELD_NUMBER = 12;
    public static final int ICON_FIELD_NUMBER = 2;
    public static final int MAXWAITTIME_FIELD_NUMBER = 19;
    public static final int MP4ANIMASSETID_FIELD_NUMBER = 17;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int PRIORITY_FIELD_NUMBER = 18;
    public static final int STAYTIME_FIELD_NUMBER = 6;
    public static final int TEXTFLEXSETTINGARRAYLIST_FIELD_NUMBER = 13;
    public static final int TEXTICONOVERLAY_FIELD_NUMBER = 10;
    public static final int TEXTICON_FIELD_NUMBER = 5;
    public static final int TEXT_FIELD_NUMBER = 4;
    public static final int TYPE_FIELD_NUMBER = 1;
    private long alignmentOffset_;
    private long alignment_;
    private long animAssetId_;
    private com.yunke.dy.proto.DyProto$Image animatedBadge_;
    private long avatarPos_;
    private com.yunke.dy.proto.DyProto$Image badge_;
    private int bitField0_;
    private long centerAnimAssetId_;
    private String dressId_;
    private com.yunke.dy.proto.DyProto$Image dynamicImage_;
    private com.google.protobuf.MapFieldLite extraMap_;
    private int flexSettingArrayListMemoizedSerializedSize;
    private com.google.protobuf.Internal$LongList flexSettingArrayList_;
    private boolean hasSweepLight_;
    private com.yunke.dy.proto.DyProto$Image icon_;
    private long maxWaitTime_;
    private long mp4AnimAssetId_;
    private long priority_;
    private int stayTime_;
    private int textFlexSettingArrayListMemoizedSerializedSize;
    private com.google.protobuf.Internal$LongList textFlexSettingArrayList_;
    private com.yunke.dy.proto.DyProto$Image textIconOverlay_;
    private com.yunke.dy.proto.DyProto$Image textIcon_;
    private com.yunke.dy.proto.DyProto$Text text_;
    private long type_;

    static DyProto$EffectConfig()
    {
        com.yunke.dy.proto.DyProto$EffectConfig v0_1 = new com.yunke.dy.proto.DyProto$EffectConfig();
        com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$EffectConfig, v0_1);
        return;
    }

    private DyProto$EffectConfig()
    {
        this.flexSettingArrayListMemoizedSerializedSize = -1;
        this.textFlexSettingArrayListMemoizedSerializedSize = -1;
        this.extraMap_ = com.google.protobuf.MapFieldLite.emptyMapField();
        this.flexSettingArrayList_ = com.google.protobuf.GeneratedMessageLite.emptyLongList();
        this.textFlexSettingArrayList_ = com.google.protobuf.GeneratedMessageLite.emptyLongList();
        this.dressId_ = "";
        return;
    }

    public static bridge synthetic void A(com.yunke.dy.proto.DyProto$EffectConfig p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeAnimatedBadge(p1);
        return;
    }

    public static bridge synthetic void B(com.yunke.dy.proto.DyProto$EffectConfig p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeBadge(p1);
        return;
    }

    public static bridge synthetic void C(com.yunke.dy.proto.DyProto$EffectConfig p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeDynamicImage(p1);
        return;
    }

    public static bridge synthetic void D(com.yunke.dy.proto.DyProto$EffectConfig p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeIcon(p1);
        return;
    }

    public static bridge synthetic void E(com.yunke.dy.proto.DyProto$EffectConfig p0, com.yunke.dy.proto.DyProto$Text p1)
    {
        p0.mergeText(p1);
        return;
    }

    public static bridge synthetic void F(com.yunke.dy.proto.DyProto$EffectConfig p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeTextIcon(p1);
        return;
    }

    public static bridge synthetic void G(com.yunke.dy.proto.DyProto$EffectConfig p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeTextIconOverlay(p1);
        return;
    }

    public static bridge synthetic void H(com.yunke.dy.proto.DyProto$EffectConfig p0, long p1)
    {
        p0.setAlignment(p1);
        return;
    }

    public static bridge synthetic void I(com.yunke.dy.proto.DyProto$EffectConfig p0, long p1)
    {
        p0.setAlignmentOffset(p1);
        return;
    }

    public static bridge synthetic void J(com.yunke.dy.proto.DyProto$EffectConfig p0, long p1)
    {
        p0.setAnimAssetId(p1);
        return;
    }

    public static bridge synthetic void K(com.yunke.dy.proto.DyProto$EffectConfig p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setAnimatedBadge(p1);
        return;
    }

    public static bridge synthetic void L(com.yunke.dy.proto.DyProto$EffectConfig p0, long p1)
    {
        p0.setAvatarPos(p1);
        return;
    }

    public static bridge synthetic void M(com.yunke.dy.proto.DyProto$EffectConfig p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setBadge(p1);
        return;
    }

    public static bridge synthetic void N(com.yunke.dy.proto.DyProto$EffectConfig p0, long p1)
    {
        p0.setCenterAnimAssetId(p1);
        return;
    }

    public static bridge synthetic void O(com.yunke.dy.proto.DyProto$EffectConfig p0, String p1)
    {
        p0.setDressId(p1);
        return;
    }

    public static bridge synthetic void P(com.yunke.dy.proto.DyProto$EffectConfig p0, com.google.protobuf.ByteString p1)
    {
        p0.setDressIdBytes(p1);
        return;
    }

    public static bridge synthetic void Q(com.yunke.dy.proto.DyProto$EffectConfig p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setDynamicImage(p1);
        return;
    }

    public static bridge synthetic void R(com.yunke.dy.proto.DyProto$EffectConfig p0, int p1, long p2)
    {
        p0.setFlexSettingArrayList(p1, p2);
        return;
    }

    public static bridge synthetic void S(com.yunke.dy.proto.DyProto$EffectConfig p0, boolean p1)
    {
        p0.setHasSweepLight(p1);
        return;
    }

    public static bridge synthetic void T(com.yunke.dy.proto.DyProto$EffectConfig p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setIcon(p1);
        return;
    }

    public static bridge synthetic void U(com.yunke.dy.proto.DyProto$EffectConfig p0, long p1)
    {
        p0.setMaxWaitTime(p1);
        return;
    }

    public static bridge synthetic void V(com.yunke.dy.proto.DyProto$EffectConfig p0, long p1)
    {
        p0.setMp4AnimAssetId(p1);
        return;
    }

    public static bridge synthetic void W(com.yunke.dy.proto.DyProto$EffectConfig p0, long p1)
    {
        p0.setPriority(p1);
        return;
    }

    public static bridge synthetic void X(com.yunke.dy.proto.DyProto$EffectConfig p0, int p1)
    {
        p0.setStayTime(p1);
        return;
    }

    public static bridge synthetic void Y(com.yunke.dy.proto.DyProto$EffectConfig p0, com.yunke.dy.proto.DyProto$Text p1)
    {
        p0.setText(p1);
        return;
    }

    public static bridge synthetic void Z(com.yunke.dy.proto.DyProto$EffectConfig p0, int p1, long p2)
    {
        p0.setTextFlexSettingArrayList(p1, p2);
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$EffectConfig p0, Iterable p1)
    {
        p0.addAllFlexSettingArrayList(p1);
        return;
    }

    public static bridge synthetic void a0(com.yunke.dy.proto.DyProto$EffectConfig p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setTextIcon(p1);
        return;
    }

    private void addAllFlexSettingArrayList(Iterable p1)
    {
        this.ensureFlexSettingArrayListIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.flexSettingArrayList_);
        return;
    }

    private void addAllTextFlexSettingArrayList(Iterable p1)
    {
        this.ensureTextFlexSettingArrayListIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.textFlexSettingArrayList_);
        return;
    }

    private void addFlexSettingArrayList(long p1)
    {
        this.ensureFlexSettingArrayListIsMutable();
        this.flexSettingArrayList_.addLong(p1);
        return;
    }

    private void addTextFlexSettingArrayList(long p1)
    {
        this.ensureTextFlexSettingArrayListIsMutable();
        this.textFlexSettingArrayList_.addLong(p1);
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$EffectConfig p0, Iterable p1)
    {
        p0.addAllTextFlexSettingArrayList(p1);
        return;
    }

    public static bridge synthetic void b0(com.yunke.dy.proto.DyProto$EffectConfig p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setTextIconOverlay(p1);
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$EffectConfig p0, long p1)
    {
        p0.addFlexSettingArrayList(p1);
        return;
    }

    public static bridge synthetic void c0(com.yunke.dy.proto.DyProto$EffectConfig p0, long p1)
    {
        p0.setType(p1);
        return;
    }

    private void clearAlignment()
    {
        this.alignment_ = 0;
        return;
    }

    private void clearAlignmentOffset()
    {
        this.alignmentOffset_ = 0;
        return;
    }

    private void clearAnimAssetId()
    {
        this.animAssetId_ = 0;
        return;
    }

    private void clearAnimatedBadge()
    {
        this.animatedBadge_ = 0;
        this.bitField0_ = (this.bitField0_ & -33);
        return;
    }

    private void clearAvatarPos()
    {
        this.avatarPos_ = 0;
        return;
    }

    private void clearBadge()
    {
        this.badge_ = 0;
        this.bitField0_ = (this.bitField0_ & -9);
        return;
    }

    private void clearCenterAnimAssetId()
    {
        this.centerAnimAssetId_ = 0;
        return;
    }

    private void clearDressId()
    {
        this.dressId_ = com.yunke.dy.proto.DyProto$EffectConfig.getDefaultInstance().getDressId();
        return;
    }

    private void clearDynamicImage()
    {
        this.dynamicImage_ = 0;
        this.bitField0_ = (this.bitField0_ & -65);
        return;
    }

    private void clearFlexSettingArrayList()
    {
        this.flexSettingArrayList_ = com.google.protobuf.GeneratedMessageLite.emptyLongList();
        return;
    }

    private void clearHasSweepLight()
    {
        this.hasSweepLight_ = 0;
        return;
    }

    private void clearIcon()
    {
        this.icon_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearMaxWaitTime()
    {
        this.maxWaitTime_ = 0;
        return;
    }

    private void clearMp4AnimAssetId()
    {
        this.mp4AnimAssetId_ = 0;
        return;
    }

    private void clearPriority()
    {
        this.priority_ = 0;
        return;
    }

    private void clearStayTime()
    {
        this.stayTime_ = 0;
        return;
    }

    private void clearText()
    {
        this.text_ = 0;
        this.bitField0_ = (this.bitField0_ & -3);
        return;
    }

    private void clearTextFlexSettingArrayList()
    {
        this.textFlexSettingArrayList_ = com.google.protobuf.GeneratedMessageLite.emptyLongList();
        return;
    }

    private void clearTextIcon()
    {
        this.textIcon_ = 0;
        this.bitField0_ = (this.bitField0_ & -5);
        return;
    }

    private void clearTextIconOverlay()
    {
        this.textIconOverlay_ = 0;
        this.bitField0_ = (this.bitField0_ & -17);
        return;
    }

    private void clearType()
    {
        this.type_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$EffectConfig p0, long p1)
    {
        p0.addTextFlexSettingArrayList(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$EffectConfig d0()
    {
        return com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearAlignment();
        return;
    }

    private void ensureFlexSettingArrayListIsMutable()
    {
        com.google.protobuf.Internal$LongList v0_0 = this.flexSettingArrayList_;
        if (!v0_0.isModifiable()) {
            this.flexSettingArrayList_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    private void ensureTextFlexSettingArrayListIsMutable()
    {
        com.google.protobuf.Internal$LongList v0_0 = this.textFlexSettingArrayList_;
        if (!v0_0.isModifiable()) {
            this.textFlexSettingArrayList_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearAlignmentOffset();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearAnimAssetId();
        return;
    }

    public static com.yunke.dy.proto.DyProto$EffectConfig getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE;
    }

    private java.util.Map getMutableExtraMapMap()
    {
        return this.internalGetMutableExtraMap();
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearAnimatedBadge();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearAvatarPos();
        return;
    }

    private com.google.protobuf.MapFieldLite internalGetExtraMap()
    {
        return this.extraMap_;
    }

    private com.google.protobuf.MapFieldLite internalGetMutableExtraMap()
    {
        if (!this.extraMap_.isMutable()) {
            this.extraMap_ = this.extraMap_.mutableCopy();
        }
        return this.extraMap_;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearBadge();
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearCenterAnimAssetId();
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearDressId();
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearDynamicImage();
        return;
    }

    private void mergeAnimatedBadge(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.animatedBadge_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.animatedBadge_ = p3;
        } else {
            this.animatedBadge_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.animatedBadge_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 32);
        return;
    }

    private void mergeBadge(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.badge_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.badge_ = p3;
        } else {
            this.badge_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.badge_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 8);
        return;
    }

    private void mergeDynamicImage(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.dynamicImage_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.dynamicImage_ = p3;
        } else {
            this.dynamicImage_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.dynamicImage_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 64);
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
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void mergeText(com.yunke.dy.proto.DyProto$Text p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Text$Builder v0_0 = this.text_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Text.getDefaultInstance())) {
            this.text_ = p3;
        } else {
            this.text_ = ((com.yunke.dy.proto.DyProto$Text) ((com.yunke.dy.proto.DyProto$Text$Builder) com.yunke.dy.proto.DyProto$Text.newBuilder(this.text_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    private void mergeTextIcon(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.textIcon_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.textIcon_ = p3;
        } else {
            this.textIcon_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.textIcon_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void mergeTextIconOverlay(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.textIconOverlay_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.textIconOverlay_ = p3;
        } else {
            this.textIconOverlay_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.textIconOverlay_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 16);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearFlexSettingArrayList();
        return;
    }

    public static com.yunke.dy.proto.DyProto$EffectConfig$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$EffectConfig$Builder) com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$EffectConfig$Builder newBuilder(com.yunke.dy.proto.DyProto$EffectConfig p1)
    {
        return ((com.yunke.dy.proto.DyProto$EffectConfig$Builder) com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearHasSweepLight();
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearIcon();
        return;
    }

    public static com.yunke.dy.proto.DyProto$EffectConfig parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$EffectConfig) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$EffectConfig parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$EffectConfig) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$EffectConfig parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$EffectConfig) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$EffectConfig parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$EffectConfig) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$EffectConfig parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$EffectConfig) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$EffectConfig parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$EffectConfig) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$EffectConfig parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$EffectConfig) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$EffectConfig parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$EffectConfig) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$EffectConfig parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$EffectConfig) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$EffectConfig parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$EffectConfig) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$EffectConfig parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$EffectConfig) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$EffectConfig parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$EffectConfig) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearMaxWaitTime();
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearMp4AnimAssetId();
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearPriority();
        return;
    }

    private void setAlignment(long p1)
    {
        this.alignment_ = p1;
        return;
    }

    private void setAlignmentOffset(long p1)
    {
        this.alignmentOffset_ = p1;
        return;
    }

    private void setAnimAssetId(long p1)
    {
        this.animAssetId_ = p1;
        return;
    }

    private void setAnimatedBadge(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.animatedBadge_ = p1;
        this.bitField0_ = (this.bitField0_ | 32);
        return;
    }

    private void setAvatarPos(long p1)
    {
        this.avatarPos_ = p1;
        return;
    }

    private void setBadge(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.badge_ = p1;
        this.bitField0_ = (this.bitField0_ | 8);
        return;
    }

    private void setCenterAnimAssetId(long p1)
    {
        this.centerAnimAssetId_ = p1;
        return;
    }

    private void setDressId(String p1)
    {
        p1.getClass();
        this.dressId_ = p1;
        return;
    }

    private void setDressIdBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.dressId_ = p1.toStringUtf8();
        return;
    }

    private void setDynamicImage(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.dynamicImage_ = p1;
        this.bitField0_ = (this.bitField0_ | 64);
        return;
    }

    private void setFlexSettingArrayList(int p1, long p2)
    {
        this.ensureFlexSettingArrayListIsMutable();
        this.flexSettingArrayList_.setLong(p1, p2);
        return;
    }

    private void setHasSweepLight(boolean p1)
    {
        this.hasSweepLight_ = p1;
        return;
    }

    private void setIcon(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.icon_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setMaxWaitTime(long p1)
    {
        this.maxWaitTime_ = p1;
        return;
    }

    private void setMp4AnimAssetId(long p1)
    {
        this.mp4AnimAssetId_ = p1;
        return;
    }

    private void setPriority(long p1)
    {
        this.priority_ = p1;
        return;
    }

    private void setStayTime(int p1)
    {
        this.stayTime_ = p1;
        return;
    }

    private void setText(com.yunke.dy.proto.DyProto$Text p1)
    {
        p1.getClass();
        this.text_ = p1;
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    private void setTextFlexSettingArrayList(int p1, long p2)
    {
        this.ensureTextFlexSettingArrayListIsMutable();
        this.textFlexSettingArrayList_.setLong(p1, p2);
        return;
    }

    private void setTextIcon(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.textIcon_ = p1;
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void setTextIconOverlay(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.textIconOverlay_ = p1;
        this.bitField0_ = (this.bitField0_ | 16);
        return;
    }

    private void setType(long p1)
    {
        this.type_ = p1;
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearStayTime();
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearText();
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearTextFlexSettingArrayList();
        return;
    }

    public static bridge synthetic void w(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearTextIcon();
        return;
    }

    public static bridge synthetic void x(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearTextIconOverlay();
        return;
    }

    public static bridge synthetic void y(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        p0.clearType();
        return;
    }

    public static bridge synthetic java.util.Map z(com.yunke.dy.proto.DyProto$EffectConfig p0)
    {
        return p0.getMutableExtraMapMap();
    }

    public boolean containsExtraMap(String p1)
    {
        p1.getClass();
        return this.internalGetExtraMap().containsKey(p1);
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p27, Object p28, Object p29)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p27.ordinal()]) {
            case 1:
                return new com.yunke.dy.proto.DyProto$EffectConfig();
            case 2:
                return new com.yunke.dy.proto.DyProto$EffectConfig$Builder(0);
            case 3:
                String v4 = "icon_";
                String v6 = "text_";
                String v8 = "stayTime_";
                String v10 = "badge_";
                String v12 = "textIconOverlay_";
                String v14 = "hasSweepLight_";
                String v16 = "centerAnimAssetId_";
                String v18 = "extraMap_";
                String v20 = "mp4AnimAssetId_";
                String v22 = "maxWaitTime_";
                String v24 = "alignment_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE, "   ဉ ဉဉဉ\t&\nဉဉ\r&ဉ2Ȉ", new Object[] {"bitField0_", "alignmentOffset_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$EffectConfig.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$EffectConfig.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser(com.yunke.dy.proto.DyProto$EffectConfig.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$EffectConfig.PARSER = v0_2;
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

    public long getAlignment()
    {
        return this.alignment_;
    }

    public long getAlignmentOffset()
    {
        return this.alignmentOffset_;
    }

    public long getAnimAssetId()
    {
        return this.animAssetId_;
    }

    public com.yunke.dy.proto.DyProto$Image getAnimatedBadge()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.animatedBadge_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public long getAvatarPos()
    {
        return this.avatarPos_;
    }

    public com.yunke.dy.proto.DyProto$Image getBadge()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.badge_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public long getCenterAnimAssetId()
    {
        return this.centerAnimAssetId_;
    }

    public String getDressId()
    {
        return this.dressId_;
    }

    public com.google.protobuf.ByteString getDressIdBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.dressId_);
    }

    public com.yunke.dy.proto.DyProto$Image getDynamicImage()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.dynamicImage_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public java.util.Map getExtraMap()
    {
        return this.getExtraMapMap();
    }

    public int getExtraMapCount()
    {
        return this.internalGetExtraMap().size();
    }

    public java.util.Map getExtraMapMap()
    {
        return java.util.Collections.unmodifiableMap(this.internalGetExtraMap());
    }

    public String getExtraMapOrDefault(String p2, String p3)
    {
        p2.getClass();
        String v1_1 = this.internalGetExtraMap();
        if (!v1_1.containsKey(p2)) {
            return p3;
        } else {
            return ((String) v1_1.get(p2));
        }
    }

    public String getExtraMapOrThrow(String p2)
    {
        p2.getClass();
        IllegalArgumentException v1_3 = this.internalGetExtraMap();
        if (!v1_3.containsKey(p2)) {
            IllegalArgumentException v1_4 = new IllegalArgumentException;
            v1_4();
            throw v1_4;
        } else {
            return ((String) v1_3.get(p2));
        }
    }

    public long getFlexSettingArrayList(int p1)
    {
        return this.flexSettingArrayList_.getLong(p1);
    }

    public int getFlexSettingArrayListCount()
    {
        return this.flexSettingArrayList_.size();
    }

    public java.util.List getFlexSettingArrayListList()
    {
        return this.flexSettingArrayList_;
    }

    public boolean getHasSweepLight()
    {
        return this.hasSweepLight_;
    }

    public com.yunke.dy.proto.DyProto$Image getIcon()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.icon_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public long getMaxWaitTime()
    {
        return this.maxWaitTime_;
    }

    public long getMp4AnimAssetId()
    {
        return this.mp4AnimAssetId_;
    }

    public long getPriority()
    {
        return this.priority_;
    }

    public int getStayTime()
    {
        return this.stayTime_;
    }

    public com.yunke.dy.proto.DyProto$Text getText()
    {
        com.yunke.dy.proto.DyProto$Text v0_1 = this.text_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Text.getDefaultInstance();
        }
        return v0_1;
    }

    public long getTextFlexSettingArrayList(int p1)
    {
        return this.textFlexSettingArrayList_.getLong(p1);
    }

    public int getTextFlexSettingArrayListCount()
    {
        return this.textFlexSettingArrayList_.size();
    }

    public java.util.List getTextFlexSettingArrayListList()
    {
        return this.textFlexSettingArrayList_;
    }

    public com.yunke.dy.proto.DyProto$Image getTextIcon()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.textIcon_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$Image getTextIconOverlay()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.textIconOverlay_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public long getType()
    {
        return this.type_;
    }

    public boolean hasAnimatedBadge()
    {
        if ((this.bitField0_ & 32) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasBadge()
    {
        if ((this.bitField0_ & 8) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasDynamicImage()
    {
        if ((this.bitField0_ & 64) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasIcon()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasText()
    {
        if ((this.bitField0_ & 2) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasTextIcon()
    {
        if ((this.bitField0_ & 4) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasTextIconOverlay()
    {
        if ((this.bitField0_ & 16) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
