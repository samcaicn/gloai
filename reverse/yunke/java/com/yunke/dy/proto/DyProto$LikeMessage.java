package com.yunke.dy.proto;
public final class DyProto$LikeMessage extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$LikeMessageOrBuilder {
    public static final int COLOR_FIELD_NUMBER = 4;
    public static final int COMMON_FIELD_NUMBER = 1;
    public static final int COUNT_FIELD_NUMBER = 2;
    private static final com.yunke.dy.proto.DyProto$LikeMessage DEFAULT_INSTANCE = None;
    public static final int DISPLAYCONTROLINFO_FIELD_NUMBER = 8;
    public static final int DOUBLELIKEDETAIL_FIELD_NUMBER = 7;
    public static final int ICON_FIELD_NUMBER = 6;
    public static final int LINKMICGUESTUID_FIELD_NUMBER = 9;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int PICODISPLAYINFO_FIELD_NUMBER = 11;
    public static final int SCENE_FIELD_NUMBER = 10;
    public static final int TOTAL_FIELD_NUMBER = 3;
    public static final int USER_FIELD_NUMBER = 5;
    private int bitField0_;
    private long color_;
    private com.yunke.dy.proto.DyProto$Common common_;
    private long count_;
    private com.yunke.dy.proto.DyProto$DisplayControlInfo displayControlInfo_;
    private com.yunke.dy.proto.DyProto$DoubleLikeDetail doubleLikeDetail_;
    private String icon_;
    private long linkmicGuestUid_;
    private com.yunke.dy.proto.DyProto$PicoDisplayInfo picoDisplayInfo_;
    private String scene_;
    private long total_;
    private com.yunke.dy.proto.DyProto$User user_;

    static DyProto$LikeMessage()
    {
        com.yunke.dy.proto.DyProto$LikeMessage v0_1 = new com.yunke.dy.proto.DyProto$LikeMessage();
        com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$LikeMessage, v0_1);
        return;
    }

    private DyProto$LikeMessage()
    {
        this.icon_ = "";
        this.scene_ = "";
        return;
    }

    public static bridge synthetic void A(com.yunke.dy.proto.DyProto$LikeMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setSceneBytes(p1);
        return;
    }

    public static bridge synthetic void B(com.yunke.dy.proto.DyProto$LikeMessage p0, long p1)
    {
        p0.setTotal(p1);
        return;
    }

    public static bridge synthetic void C(com.yunke.dy.proto.DyProto$LikeMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.setUser(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$LikeMessage D()
    {
        return com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$LikeMessage p0)
    {
        p0.clearColor();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$LikeMessage p0)
    {
        p0.clearCommon();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$LikeMessage p0)
    {
        p0.clearCount();
        return;
    }

    private void clearColor()
    {
        this.color_ = 0;
        return;
    }

    private void clearCommon()
    {
        this.common_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearCount()
    {
        this.count_ = 0;
        return;
    }

    private void clearDisplayControlInfo()
    {
        this.displayControlInfo_ = 0;
        this.bitField0_ = (this.bitField0_ & -9);
        return;
    }

    private void clearDoubleLikeDetail()
    {
        this.doubleLikeDetail_ = 0;
        this.bitField0_ = (this.bitField0_ & -5);
        return;
    }

    private void clearIcon()
    {
        this.icon_ = com.yunke.dy.proto.DyProto$LikeMessage.getDefaultInstance().getIcon();
        return;
    }

    private void clearLinkmicGuestUid()
    {
        this.linkmicGuestUid_ = 0;
        return;
    }

    private void clearPicoDisplayInfo()
    {
        this.picoDisplayInfo_ = 0;
        this.bitField0_ = (this.bitField0_ & -17);
        return;
    }

    private void clearScene()
    {
        this.scene_ = com.yunke.dy.proto.DyProto$LikeMessage.getDefaultInstance().getScene();
        return;
    }

    private void clearTotal()
    {
        this.total_ = 0;
        return;
    }

    private void clearUser()
    {
        this.user_ = 0;
        this.bitField0_ = (this.bitField0_ & -3);
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$LikeMessage p0)
    {
        p0.clearDisplayControlInfo();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$LikeMessage p0)
    {
        p0.clearDoubleLikeDetail();
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$LikeMessage p0)
    {
        p0.clearIcon();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$LikeMessage p0)
    {
        p0.clearLinkmicGuestUid();
        return;
    }

    public static com.yunke.dy.proto.DyProto$LikeMessage getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$LikeMessage p0)
    {
        p0.clearPicoDisplayInfo();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$LikeMessage p0)
    {
        p0.clearScene();
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$LikeMessage p0)
    {
        p0.clearTotal();
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$LikeMessage p0)
    {
        p0.clearUser();
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$LikeMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.mergeCommon(p1);
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$LikeMessage p0, com.yunke.dy.proto.DyProto$DisplayControlInfo p1)
    {
        p0.mergeDisplayControlInfo(p1);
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

    private void mergeDisplayControlInfo(com.yunke.dy.proto.DyProto$DisplayControlInfo p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$DisplayControlInfo$Builder v0_0 = this.displayControlInfo_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$DisplayControlInfo.getDefaultInstance())) {
            this.displayControlInfo_ = p3;
        } else {
            this.displayControlInfo_ = ((com.yunke.dy.proto.DyProto$DisplayControlInfo) ((com.yunke.dy.proto.DyProto$DisplayControlInfo$Builder) com.yunke.dy.proto.DyProto$DisplayControlInfo.newBuilder(this.displayControlInfo_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 8);
        return;
    }

    private void mergeDoubleLikeDetail(com.yunke.dy.proto.DyProto$DoubleLikeDetail p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$DoubleLikeDetail$Builder v0_0 = this.doubleLikeDetail_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$DoubleLikeDetail.getDefaultInstance())) {
            this.doubleLikeDetail_ = p3;
        } else {
            this.doubleLikeDetail_ = ((com.yunke.dy.proto.DyProto$DoubleLikeDetail) ((com.yunke.dy.proto.DyProto$DoubleLikeDetail$Builder) com.yunke.dy.proto.DyProto$DoubleLikeDetail.newBuilder(this.doubleLikeDetail_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void mergePicoDisplayInfo(com.yunke.dy.proto.DyProto$PicoDisplayInfo p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$PicoDisplayInfo$Builder v0_0 = this.picoDisplayInfo_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$PicoDisplayInfo.getDefaultInstance())) {
            this.picoDisplayInfo_ = p3;
        } else {
            this.picoDisplayInfo_ = ((com.yunke.dy.proto.DyProto$PicoDisplayInfo) ((com.yunke.dy.proto.DyProto$PicoDisplayInfo$Builder) com.yunke.dy.proto.DyProto$PicoDisplayInfo.newBuilder(this.picoDisplayInfo_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 16);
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

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$LikeMessage p0, com.yunke.dy.proto.DyProto$DoubleLikeDetail p1)
    {
        p0.mergeDoubleLikeDetail(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$LikeMessage$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$LikeMessage$Builder) com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$LikeMessage$Builder newBuilder(com.yunke.dy.proto.DyProto$LikeMessage p1)
    {
        return ((com.yunke.dy.proto.DyProto$LikeMessage$Builder) com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$LikeMessage p0, com.yunke.dy.proto.DyProto$PicoDisplayInfo p1)
    {
        p0.mergePicoDisplayInfo(p1);
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$LikeMessage p0, com.yunke.dy.proto.DyProto$User p1)
    {
        p0.mergeUser(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$LikeMessage parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$LikeMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$LikeMessage parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$LikeMessage) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$LikeMessage parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$LikeMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$LikeMessage parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$LikeMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$LikeMessage parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$LikeMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$LikeMessage parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$LikeMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$LikeMessage parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$LikeMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$LikeMessage parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$LikeMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$LikeMessage parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$LikeMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$LikeMessage parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$LikeMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$LikeMessage parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$LikeMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$LikeMessage parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$LikeMessage) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$LikeMessage p0, long p1)
    {
        p0.setColor(p1);
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$LikeMessage p0, com.yunke.dy.proto.DyProto$Common p1)
    {
        p0.setCommon(p1);
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$LikeMessage p0, long p1)
    {
        p0.setCount(p1);
        return;
    }

    private void setColor(long p1)
    {
        this.color_ = p1;
        return;
    }

    private void setCommon(com.yunke.dy.proto.DyProto$Common p1)
    {
        p1.getClass();
        this.common_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setCount(long p1)
    {
        this.count_ = p1;
        return;
    }

    private void setDisplayControlInfo(com.yunke.dy.proto.DyProto$DisplayControlInfo p1)
    {
        p1.getClass();
        this.displayControlInfo_ = p1;
        this.bitField0_ = (this.bitField0_ | 8);
        return;
    }

    private void setDoubleLikeDetail(com.yunke.dy.proto.DyProto$DoubleLikeDetail p1)
    {
        p1.getClass();
        this.doubleLikeDetail_ = p1;
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void setIcon(String p1)
    {
        p1.getClass();
        this.icon_ = p1;
        return;
    }

    private void setIconBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.icon_ = p1.toStringUtf8();
        return;
    }

    private void setLinkmicGuestUid(long p1)
    {
        this.linkmicGuestUid_ = p1;
        return;
    }

    private void setPicoDisplayInfo(com.yunke.dy.proto.DyProto$PicoDisplayInfo p1)
    {
        p1.getClass();
        this.picoDisplayInfo_ = p1;
        this.bitField0_ = (this.bitField0_ | 16);
        return;
    }

    private void setScene(String p1)
    {
        p1.getClass();
        this.scene_ = p1;
        return;
    }

    private void setSceneBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.scene_ = p1.toStringUtf8();
        return;
    }

    private void setTotal(long p1)
    {
        this.total_ = p1;
        return;
    }

    private void setUser(com.yunke.dy.proto.DyProto$User p1)
    {
        p1.getClass();
        this.user_ = p1;
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$LikeMessage p0, com.yunke.dy.proto.DyProto$DisplayControlInfo p1)
    {
        p0.setDisplayControlInfo(p1);
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$LikeMessage p0, com.yunke.dy.proto.DyProto$DoubleLikeDetail p1)
    {
        p0.setDoubleLikeDetail(p1);
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$LikeMessage p0, String p1)
    {
        p0.setIcon(p1);
        return;
    }

    public static bridge synthetic void w(com.yunke.dy.proto.DyProto$LikeMessage p0, com.google.protobuf.ByteString p1)
    {
        p0.setIconBytes(p1);
        return;
    }

    public static bridge synthetic void x(com.yunke.dy.proto.DyProto$LikeMessage p0, long p1)
    {
        p0.setLinkmicGuestUid(p1);
        return;
    }

    public static bridge synthetic void y(com.yunke.dy.proto.DyProto$LikeMessage p0, com.yunke.dy.proto.DyProto$PicoDisplayInfo p1)
    {
        p0.setPicoDisplayInfo(p1);
        return;
    }

    public static bridge synthetic void z(com.yunke.dy.proto.DyProto$LikeMessage p0, String p1)
    {
        p0.setScene(p1);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p13, Object p14, Object p15)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p13.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v12_9 = new com.yunke.dy.proto.DyProto$LikeMessage;
                v12_9();
                return v12_9;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v12_8 = new com.yunke.dy.proto.DyProto$LikeMessage$Builder;
                v12_8(0);
                return v12_8;
            case 3:
                String v2 = "count_";
                String v4 = "color_";
                String v6 = "icon_";
                String v8 = "displayControlInfo_";
                String v10 = "scene_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE, "     ဉ ဉȈဉဉ\t\nȈဉ", new Object[] {"bitField0_", "picoDisplayInfo_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v12_1 = com.yunke.dy.proto.DyProto$LikeMessage.PARSER;
                if (v12_1 != null) {
                    return v12_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v12_2 = com.yunke.dy.proto.DyProto$LikeMessage.PARSER;
                    if (v12_2 == null) {
                        v12_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v12_2(com.yunke.dy.proto.DyProto$LikeMessage.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$LikeMessage.PARSER = v12_2;
                    }
                    return v12_2;
                }
            case 6:
                return Byte.valueOf(1);
            case 7:
                return 0;
            default:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v12_10 = new UnsupportedOperationException;
                v12_10();
                throw v12_10;
        }
    }

    public long getColor()
    {
        return this.color_;
    }

    public com.yunke.dy.proto.DyProto$Common getCommon()
    {
        com.yunke.dy.proto.DyProto$Common v0_1 = this.common_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Common.getDefaultInstance();
        }
        return v0_1;
    }

    public long getCount()
    {
        return this.count_;
    }

    public com.yunke.dy.proto.DyProto$DisplayControlInfo getDisplayControlInfo()
    {
        com.yunke.dy.proto.DyProto$DisplayControlInfo v0_1 = this.displayControlInfo_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$DisplayControlInfo.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$DoubleLikeDetail getDoubleLikeDetail()
    {
        com.yunke.dy.proto.DyProto$DoubleLikeDetail v0_1 = this.doubleLikeDetail_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$DoubleLikeDetail.getDefaultInstance();
        }
        return v0_1;
    }

    public String getIcon()
    {
        return this.icon_;
    }

    public com.google.protobuf.ByteString getIconBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.icon_);
    }

    public long getLinkmicGuestUid()
    {
        return this.linkmicGuestUid_;
    }

    public com.yunke.dy.proto.DyProto$PicoDisplayInfo getPicoDisplayInfo()
    {
        com.yunke.dy.proto.DyProto$PicoDisplayInfo v0_1 = this.picoDisplayInfo_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$PicoDisplayInfo.getDefaultInstance();
        }
        return v0_1;
    }

    public String getScene()
    {
        return this.scene_;
    }

    public com.google.protobuf.ByteString getSceneBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.scene_);
    }

    public long getTotal()
    {
        return this.total_;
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

    public boolean hasDisplayControlInfo()
    {
        if ((this.bitField0_ & 8) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasDoubleLikeDetail()
    {
        if ((this.bitField0_ & 4) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasPicoDisplayInfo()
    {
        if ((this.bitField0_ & 16) == 0) {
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
