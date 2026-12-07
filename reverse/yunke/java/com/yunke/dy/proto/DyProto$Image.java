package com.yunke.dy.proto;
public final class DyProto$Image extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$ImageOrBuilder {
    public static final int AVGCOLOR_FIELD_NUMBER = 5;
    public static final int CONTENT_FIELD_NUMBER = 8;
    private static final com.yunke.dy.proto.DyProto$Image DEFAULT_INSTANCE = None;
    public static final int FLEXSETTINGLIST_FIELD_NUMBER = 10;
    public static final int HEIGHT_FIELD_NUMBER = 3;
    public static final int IMAGETYPE_FIELD_NUMBER = 6;
    public static final int ISANIMATED_FIELD_NUMBER = 9;
    public static final int OPENWEBURL_FIELD_NUMBER = 7;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int TEXTSETTINGLIST_FIELD_NUMBER = 11;
    public static final int URI_FIELD_NUMBER = 2;
    public static final int URLLISTLIST_FIELD_NUMBER = 1;
    public static final int WIDTH_FIELD_NUMBER = 4;
    private String avgColor_;
    private int bitField0_;
    private com.yunke.dy.proto.DyProto$ImageContent content_;
    private com.yunke.dy.proto.DyProto$NinePatchSetting flexSettingList_;
    private long height_;
    private int imageType_;
    private boolean isAnimated_;
    private String openWebUrl_;
    private com.yunke.dy.proto.DyProto$NinePatchSetting textSettingList_;
    private String uri_;
    private com.google.protobuf.Internal$ProtobufList urlListList_;
    private long width_;

    static DyProto$Image()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = new com.yunke.dy.proto.DyProto$Image();
        com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$Image, v0_1);
        return;
    }

    private DyProto$Image()
    {
        this.urlListList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        this.uri_ = "";
        this.avgColor_ = "";
        this.openWebUrl_ = "";
        return;
    }

    public static bridge synthetic void A(com.yunke.dy.proto.DyProto$Image p0, com.yunke.dy.proto.DyProto$NinePatchSetting p1)
    {
        p0.setTextSettingList(p1);
        return;
    }

    public static bridge synthetic void B(com.yunke.dy.proto.DyProto$Image p0, String p1)
    {
        p0.setUri(p1);
        return;
    }

    public static bridge synthetic void C(com.yunke.dy.proto.DyProto$Image p0, com.google.protobuf.ByteString p1)
    {
        p0.setUriBytes(p1);
        return;
    }

    public static bridge synthetic void D(com.yunke.dy.proto.DyProto$Image p0, int p1, String p2)
    {
        p0.setUrlListList(p1, p2);
        return;
    }

    public static bridge synthetic void E(com.yunke.dy.proto.DyProto$Image p0, long p1)
    {
        p0.setWidth(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$Image F()
    {
        return com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$Image p0, Iterable p1)
    {
        p0.addAllUrlListList(p1);
        return;
    }

    private void addAllUrlListList(Iterable p1)
    {
        this.ensureUrlListListIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.urlListList_);
        return;
    }

    private void addUrlListList(String p1)
    {
        p1.getClass();
        this.ensureUrlListListIsMutable();
        this.urlListList_.add(p1);
        return;
    }

    private void addUrlListListBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.ensureUrlListListIsMutable();
        this.urlListList_.add(p1.toStringUtf8());
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$Image p0, String p1)
    {
        p0.addUrlListList(p1);
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$Image p0, com.google.protobuf.ByteString p1)
    {
        p0.addUrlListListBytes(p1);
        return;
    }

    private void clearAvgColor()
    {
        this.avgColor_ = com.yunke.dy.proto.DyProto$Image.getDefaultInstance().getAvgColor();
        return;
    }

    private void clearContent()
    {
        this.content_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearFlexSettingList()
    {
        this.flexSettingList_ = 0;
        this.bitField0_ = (this.bitField0_ & -3);
        return;
    }

    private void clearHeight()
    {
        this.height_ = 0;
        return;
    }

    private void clearImageType()
    {
        this.imageType_ = 0;
        return;
    }

    private void clearIsAnimated()
    {
        this.isAnimated_ = 0;
        return;
    }

    private void clearOpenWebUrl()
    {
        this.openWebUrl_ = com.yunke.dy.proto.DyProto$Image.getDefaultInstance().getOpenWebUrl();
        return;
    }

    private void clearTextSettingList()
    {
        this.textSettingList_ = 0;
        this.bitField0_ = (this.bitField0_ & -5);
        return;
    }

    private void clearUri()
    {
        this.uri_ = com.yunke.dy.proto.DyProto$Image.getDefaultInstance().getUri();
        return;
    }

    private void clearUrlListList()
    {
        this.urlListList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        return;
    }

    private void clearWidth()
    {
        this.width_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$Image p0)
    {
        p0.clearAvgColor();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$Image p0)
    {
        p0.clearContent();
        return;
    }

    private void ensureUrlListListIsMutable()
    {
        com.google.protobuf.Internal$ProtobufList v0_0 = this.urlListList_;
        if (!v0_0.isModifiable()) {
            this.urlListList_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$Image p0)
    {
        p0.clearFlexSettingList();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$Image p0)
    {
        p0.clearHeight();
        return;
    }

    public static com.yunke.dy.proto.DyProto$Image getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$Image p0)
    {
        p0.clearImageType();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$Image p0)
    {
        p0.clearIsAnimated();
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$Image p0)
    {
        p0.clearOpenWebUrl();
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$Image p0)
    {
        p0.clearTextSettingList();
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$Image p0)
    {
        p0.clearUri();
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$Image p0)
    {
        p0.clearUrlListList();
        return;
    }

    private void mergeContent(com.yunke.dy.proto.DyProto$ImageContent p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$ImageContent$Builder v0_0 = this.content_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$ImageContent.getDefaultInstance())) {
            this.content_ = p3;
        } else {
            this.content_ = ((com.yunke.dy.proto.DyProto$ImageContent) ((com.yunke.dy.proto.DyProto$ImageContent$Builder) com.yunke.dy.proto.DyProto$ImageContent.newBuilder(this.content_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void mergeFlexSettingList(com.yunke.dy.proto.DyProto$NinePatchSetting p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$NinePatchSetting$Builder v0_0 = this.flexSettingList_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$NinePatchSetting.getDefaultInstance())) {
            this.flexSettingList_ = p3;
        } else {
            this.flexSettingList_ = ((com.yunke.dy.proto.DyProto$NinePatchSetting) ((com.yunke.dy.proto.DyProto$NinePatchSetting$Builder) com.yunke.dy.proto.DyProto$NinePatchSetting.newBuilder(this.flexSettingList_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    private void mergeTextSettingList(com.yunke.dy.proto.DyProto$NinePatchSetting p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$NinePatchSetting$Builder v0_0 = this.textSettingList_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$NinePatchSetting.getDefaultInstance())) {
            this.textSettingList_ = p3;
        } else {
            this.textSettingList_ = ((com.yunke.dy.proto.DyProto$NinePatchSetting) ((com.yunke.dy.proto.DyProto$NinePatchSetting$Builder) com.yunke.dy.proto.DyProto$NinePatchSetting.newBuilder(this.textSettingList_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$Image p0)
    {
        p0.clearWidth();
        return;
    }

    public static com.yunke.dy.proto.DyProto$Image$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$Image$Builder newBuilder(com.yunke.dy.proto.DyProto$Image p1)
    {
        return ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$Image p0, com.yunke.dy.proto.DyProto$ImageContent p1)
    {
        p0.mergeContent(p1);
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$Image p0, com.yunke.dy.proto.DyProto$NinePatchSetting p1)
    {
        p0.mergeFlexSettingList(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$Image parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Image) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Image parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Image) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Image parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$Image) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Image parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Image) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Image parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Image) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Image parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Image) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Image parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Image) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Image parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Image) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Image parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$Image) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Image parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Image) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Image parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$Image) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Image parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Image) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$Image p0, com.yunke.dy.proto.DyProto$NinePatchSetting p1)
    {
        p0.mergeTextSettingList(p1);
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$Image p0, String p1)
    {
        p0.setAvgColor(p1);
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$Image p0, com.google.protobuf.ByteString p1)
    {
        p0.setAvgColorBytes(p1);
        return;
    }

    private void setAvgColor(String p1)
    {
        p1.getClass();
        this.avgColor_ = p1;
        return;
    }

    private void setAvgColorBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.avgColor_ = p1.toStringUtf8();
        return;
    }

    private void setContent(com.yunke.dy.proto.DyProto$ImageContent p1)
    {
        p1.getClass();
        this.content_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setFlexSettingList(com.yunke.dy.proto.DyProto$NinePatchSetting p1)
    {
        p1.getClass();
        this.flexSettingList_ = p1;
        this.bitField0_ = (this.bitField0_ | 2);
        return;
    }

    private void setHeight(long p1)
    {
        this.height_ = p1;
        return;
    }

    private void setImageType(int p1)
    {
        this.imageType_ = p1;
        return;
    }

    private void setIsAnimated(boolean p1)
    {
        this.isAnimated_ = p1;
        return;
    }

    private void setOpenWebUrl(String p1)
    {
        p1.getClass();
        this.openWebUrl_ = p1;
        return;
    }

    private void setOpenWebUrlBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.openWebUrl_ = p1.toStringUtf8();
        return;
    }

    private void setTextSettingList(com.yunke.dy.proto.DyProto$NinePatchSetting p1)
    {
        p1.getClass();
        this.textSettingList_ = p1;
        this.bitField0_ = (this.bitField0_ | 4);
        return;
    }

    private void setUri(String p1)
    {
        p1.getClass();
        this.uri_ = p1;
        return;
    }

    private void setUriBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.uri_ = p1.toStringUtf8();
        return;
    }

    private void setUrlListList(int p1, String p2)
    {
        p2.getClass();
        this.ensureUrlListListIsMutable();
        this.urlListList_.set(p1, p2);
        return;
    }

    private void setWidth(long p1)
    {
        this.width_ = p1;
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$Image p0, com.yunke.dy.proto.DyProto$ImageContent p1)
    {
        p0.setContent(p1);
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$Image p0, com.yunke.dy.proto.DyProto$NinePatchSetting p1)
    {
        p0.setFlexSettingList(p1);
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$Image p0, long p1)
    {
        p0.setHeight(p1);
        return;
    }

    public static bridge synthetic void w(com.yunke.dy.proto.DyProto$Image p0, int p1)
    {
        p0.setImageType(p1);
        return;
    }

    public static bridge synthetic void x(com.yunke.dy.proto.DyProto$Image p0, boolean p1)
    {
        p0.setIsAnimated(p1);
        return;
    }

    public static bridge synthetic void y(com.yunke.dy.proto.DyProto$Image p0, String p1)
    {
        p0.setOpenWebUrl(p1);
        return;
    }

    public static bridge synthetic void z(com.yunke.dy.proto.DyProto$Image p0, com.google.protobuf.ByteString p1)
    {
        p0.setOpenWebUrlBytes(p1);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p13, Object p14, Object p15)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p13.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v12_9 = new com.yunke.dy.proto.DyProto$Image;
                v12_9();
                return v12_9;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v12_8 = new com.yunke.dy.proto.DyProto$Image$Builder;
                v12_8(0);
                return v12_8;
            case 3:
                String v2 = "uri_";
                String v4 = "width_";
                String v6 = "imageType_";
                String v8 = "content_";
                String v10 = "flexSettingList_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE, "    ȚȈȈȈဉ \t\nဉဉ", new Object[] {"bitField0_", "textSettingList_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v12_1 = com.yunke.dy.proto.DyProto$Image.PARSER;
                if (v12_1 != null) {
                    return v12_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v12_2 = com.yunke.dy.proto.DyProto$Image.PARSER;
                    if (v12_2 == null) {
                        v12_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v12_2(com.yunke.dy.proto.DyProto$Image.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$Image.PARSER = v12_2;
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

    public String getAvgColor()
    {
        return this.avgColor_;
    }

    public com.google.protobuf.ByteString getAvgColorBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.avgColor_);
    }

    public com.yunke.dy.proto.DyProto$ImageContent getContent()
    {
        com.yunke.dy.proto.DyProto$ImageContent v0_1 = this.content_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$ImageContent.getDefaultInstance();
        }
        return v0_1;
    }

    public com.yunke.dy.proto.DyProto$NinePatchSetting getFlexSettingList()
    {
        com.yunke.dy.proto.DyProto$NinePatchSetting v0_1 = this.flexSettingList_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$NinePatchSetting.getDefaultInstance();
        }
        return v0_1;
    }

    public long getHeight()
    {
        return this.height_;
    }

    public int getImageType()
    {
        return this.imageType_;
    }

    public boolean getIsAnimated()
    {
        return this.isAnimated_;
    }

    public String getOpenWebUrl()
    {
        return this.openWebUrl_;
    }

    public com.google.protobuf.ByteString getOpenWebUrlBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.openWebUrl_);
    }

    public com.yunke.dy.proto.DyProto$NinePatchSetting getTextSettingList()
    {
        com.yunke.dy.proto.DyProto$NinePatchSetting v0_1 = this.textSettingList_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$NinePatchSetting.getDefaultInstance();
        }
        return v0_1;
    }

    public String getUri()
    {
        return this.uri_;
    }

    public com.google.protobuf.ByteString getUriBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.uri_);
    }

    public String getUrlListList(int p1)
    {
        return ((String) this.urlListList_.get(p1));
    }

    public com.google.protobuf.ByteString getUrlListListBytes(int p1)
    {
        return com.google.protobuf.ByteString.copyFromUtf8(((String) this.urlListList_.get(p1)));
    }

    public int getUrlListListCount()
    {
        return this.urlListList_.size();
    }

    public java.util.List getUrlListListList()
    {
        return this.urlListList_;
    }

    public long getWidth()
    {
        return this.width_;
    }

    public boolean hasContent()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasFlexSettingList()
    {
        if ((this.bitField0_ & 2) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean hasTextSettingList()
    {
        if ((this.bitField0_ & 4) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
