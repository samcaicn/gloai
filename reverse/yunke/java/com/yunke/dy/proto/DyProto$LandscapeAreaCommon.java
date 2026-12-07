package com.yunke.dy.proto;
public final class DyProto$LandscapeAreaCommon extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$LandscapeAreaCommonOrBuilder {
    public static final int COLORVALUELIST_FIELD_NUMBER = 4;
    public static final int COMMENTTYPETAGSLIST_FIELD_NUMBER = 5;
    private static final com.yunke.dy.proto.DyProto$LandscapeAreaCommon DEFAULT_INSTANCE = None;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int SHOWFONTCOLOR_FIELD_NUMBER = 3;
    public static final int SHOWHEAD_FIELD_NUMBER = 1;
    public static final int SHOWNICKNAME_FIELD_NUMBER = 2;
    private static final com.google.protobuf.Internal$ListAdapter$Converter commentTypeTagsList_converter_;
    private com.google.protobuf.Internal$ProtobufList colorValueList_;
    private int commentTypeTagsListMemoizedSerializedSize;
    private com.google.protobuf.Internal$IntList commentTypeTagsList_;
    private boolean showFontColor_;
    private boolean showHead_;
    private boolean showNickname_;

    static DyProto$LandscapeAreaCommon()
    {
        com.yunke.dy.proto.DyProto$LandscapeAreaCommon.commentTypeTagsList_converter_ = new com.yunke.dy.proto.DyProto$LandscapeAreaCommon$1();
        com.yunke.dy.proto.DyProto$LandscapeAreaCommon v0_3 = new com.yunke.dy.proto.DyProto$LandscapeAreaCommon();
        com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE = v0_3;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$LandscapeAreaCommon, v0_3);
        return;
    }

    private DyProto$LandscapeAreaCommon()
    {
        this.colorValueList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        this.commentTypeTagsList_ = com.google.protobuf.GeneratedMessageLite.emptyIntList();
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0, Iterable p1)
    {
        p0.addAllColorValueList(p1);
        return;
    }

    private void addAllColorValueList(Iterable p1)
    {
        this.ensureColorValueListIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.colorValueList_);
        return;
    }

    private void addAllCommentTypeTagsList(Iterable p3)
    {
        this.ensureCommentTypeTagsListIsMutable();
        java.util.Iterator v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            this.commentTypeTagsList_.addInt(((com.yunke.dy.proto.DyProto$CommentTypeTag) v3_1.next()).getNumber());
        }
        return;
    }

    private void addAllCommentTypeTagsListValue(Iterable p3)
    {
        this.ensureCommentTypeTagsListIsMutable();
        java.util.Iterator v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            this.commentTypeTagsList_.addInt(((Integer) v3_1.next()).intValue());
        }
        return;
    }

    private void addColorValueList(String p1)
    {
        p1.getClass();
        this.ensureColorValueListIsMutable();
        this.colorValueList_.add(p1);
        return;
    }

    private void addColorValueListBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.ensureColorValueListIsMutable();
        this.colorValueList_.add(p1.toStringUtf8());
        return;
    }

    private void addCommentTypeTagsList(com.yunke.dy.proto.DyProto$CommentTypeTag p1)
    {
        p1.getClass();
        this.ensureCommentTypeTagsListIsMutable();
        this.commentTypeTagsList_.addInt(p1.getNumber());
        return;
    }

    private void addCommentTypeTagsListValue(int p1)
    {
        this.ensureCommentTypeTagsListIsMutable();
        this.commentTypeTagsList_.addInt(p1);
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0, Iterable p1)
    {
        p0.addAllCommentTypeTagsList(p1);
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0, Iterable p1)
    {
        p0.addAllCommentTypeTagsListValue(p1);
        return;
    }

    private void clearColorValueList()
    {
        this.colorValueList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        return;
    }

    private void clearCommentTypeTagsList()
    {
        this.commentTypeTagsList_ = com.google.protobuf.GeneratedMessageLite.emptyIntList();
        return;
    }

    private void clearShowFontColor()
    {
        this.showFontColor_ = 0;
        return;
    }

    private void clearShowHead()
    {
        this.showHead_ = 0;
        return;
    }

    private void clearShowNickname()
    {
        this.showNickname_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0, String p1)
    {
        p0.addColorValueList(p1);
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0, com.google.protobuf.ByteString p1)
    {
        p0.addColorValueListBytes(p1);
        return;
    }

    private void ensureColorValueListIsMutable()
    {
        com.google.protobuf.Internal$ProtobufList v0_0 = this.colorValueList_;
        if (!v0_0.isModifiable()) {
            this.colorValueList_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    private void ensureCommentTypeTagsListIsMutable()
    {
        com.google.protobuf.Internal$IntList v0_0 = this.commentTypeTagsList_;
        if (!v0_0.isModifiable()) {
            this.commentTypeTagsList_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0, com.yunke.dy.proto.DyProto$CommentTypeTag p1)
    {
        p0.addCommentTypeTagsList(p1);
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0, int p1)
    {
        p0.addCommentTypeTagsListValue(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$LandscapeAreaCommon getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0)
    {
        p0.clearColorValueList();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0)
    {
        p0.clearCommentTypeTagsList();
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0)
    {
        p0.clearShowFontColor();
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0)
    {
        p0.clearShowHead();
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0)
    {
        p0.clearShowNickname();
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0, int p1, String p2)
    {
        p0.setColorValueList(p1, p2);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0, int p1, com.yunke.dy.proto.DyProto$CommentTypeTag p2)
    {
        p0.setCommentTypeTagsList(p1, p2);
        return;
    }

    public static com.yunke.dy.proto.DyProto$LandscapeAreaCommon$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$LandscapeAreaCommon$Builder) com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$LandscapeAreaCommon$Builder newBuilder(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p1)
    {
        return ((com.yunke.dy.proto.DyProto$LandscapeAreaCommon$Builder) com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0, int p1, int p2)
    {
        p0.setCommentTypeTagsListValue(p1, p2);
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0, boolean p1)
    {
        p0.setShowFontColor(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$LandscapeAreaCommon parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$LandscapeAreaCommon) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$LandscapeAreaCommon parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$LandscapeAreaCommon) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$LandscapeAreaCommon parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$LandscapeAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$LandscapeAreaCommon parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$LandscapeAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$LandscapeAreaCommon parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$LandscapeAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$LandscapeAreaCommon parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$LandscapeAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$LandscapeAreaCommon parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$LandscapeAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$LandscapeAreaCommon parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$LandscapeAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$LandscapeAreaCommon parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$LandscapeAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$LandscapeAreaCommon parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$LandscapeAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$LandscapeAreaCommon parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$LandscapeAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$LandscapeAreaCommon parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$LandscapeAreaCommon) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0, boolean p1)
    {
        p0.setShowHead(p1);
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$LandscapeAreaCommon p0, boolean p1)
    {
        p0.setShowNickname(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$LandscapeAreaCommon s()
    {
        return com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE;
    }

    private void setColorValueList(int p1, String p2)
    {
        p2.getClass();
        this.ensureColorValueListIsMutable();
        this.colorValueList_.set(p1, p2);
        return;
    }

    private void setCommentTypeTagsList(int p1, com.yunke.dy.proto.DyProto$CommentTypeTag p2)
    {
        p2.getClass();
        this.ensureCommentTypeTagsListIsMutable();
        this.commentTypeTagsList_.setInt(p1, p2.getNumber());
        return;
    }

    private void setCommentTypeTagsListValue(int p1, int p2)
    {
        this.ensureCommentTypeTagsListIsMutable();
        this.commentTypeTagsList_.setInt(p1, p2);
        return;
    }

    private void setShowFontColor(boolean p1)
    {
        this.showFontColor_ = p1;
        return;
    }

    private void setShowHead(boolean p1)
    {
        this.showHead_ = p1;
        return;
    }

    private void setShowNickname(boolean p1)
    {
        this.showNickname_ = p1;
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p2, Object p3, Object p4)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p2.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_10 = new com.yunke.dy.proto.DyProto$LandscapeAreaCommon;
                v1_10();
                return v1_10;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_9 = new com.yunke.dy.proto.DyProto$LandscapeAreaCommon$Builder;
                v1_9(0);
                return v1_9;
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE, "     Ț,", new Object[] {"showHead_", "showNickname_", "showFontColor_", "colorValueList_", "commentTypeTagsList_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_1 = com.yunke.dy.proto.DyProto$LandscapeAreaCommon.PARSER;
                if (v1_1 != null) {
                    return v1_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_2 = com.yunke.dy.proto.DyProto$LandscapeAreaCommon.PARSER;
                    if (v1_2 == null) {
                        v1_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v1_2(com.yunke.dy.proto.DyProto$LandscapeAreaCommon.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$LandscapeAreaCommon.PARSER = v1_2;
                    }
                    return v1_2;
                }
            case 6:
                return Byte.valueOf(1);
            case 7:
                return 0;
            default:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_11 = new UnsupportedOperationException;
                v1_11();
                throw v1_11;
        }
    }

    public String getColorValueList(int p1)
    {
        return ((String) this.colorValueList_.get(p1));
    }

    public com.google.protobuf.ByteString getColorValueListBytes(int p1)
    {
        return com.google.protobuf.ByteString.copyFromUtf8(((String) this.colorValueList_.get(p1)));
    }

    public int getColorValueListCount()
    {
        return this.colorValueList_.size();
    }

    public java.util.List getColorValueListList()
    {
        return this.colorValueList_;
    }

    public com.yunke.dy.proto.DyProto$CommentTypeTag getCommentTypeTagsList(int p1)
    {
        com.yunke.dy.proto.DyProto$CommentTypeTag v0_3 = com.yunke.dy.proto.DyProto$CommentTypeTag.forNumber(this.commentTypeTagsList_.getInt(p1));
        if (v0_3 == null) {
            v0_3 = com.yunke.dy.proto.DyProto$CommentTypeTag.UNRECOGNIZED;
        }
        return v0_3;
    }

    public int getCommentTypeTagsListCount()
    {
        return this.commentTypeTagsList_.size();
    }

    public java.util.List getCommentTypeTagsListList()
    {
        return new com.google.protobuf.Internal$ListAdapter(this.commentTypeTagsList_, com.yunke.dy.proto.DyProto$LandscapeAreaCommon.commentTypeTagsList_converter_);
    }

    public int getCommentTypeTagsListValue(int p1)
    {
        return this.commentTypeTagsList_.getInt(p1);
    }

    public java.util.List getCommentTypeTagsListValueList()
    {
        return this.commentTypeTagsList_;
    }

    public boolean getShowFontColor()
    {
        return this.showFontColor_;
    }

    public boolean getShowHead()
    {
        return this.showHead_;
    }

    public boolean getShowNickname()
    {
        return this.showNickname_;
    }
}
