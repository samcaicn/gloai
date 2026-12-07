package com.yunke.dy.proto;
public final class DyProto$Text extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$TextOrBuilder {
    public static final int DEFAULTFORMAT_FIELD_NUMBER = 3;
    public static final int DEFAULTPATTER_FIELD_NUMBER = 2;
    private static final com.yunke.dy.proto.DyProto$Text DEFAULT_INSTANCE = None;
    public static final int KEY_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int PIECESLIST_FIELD_NUMBER = 4;
    private int bitField0_;
    private com.yunke.dy.proto.DyProto$TextFormat defaultFormat_;
    private String defaultPatter_;
    private String key_;
    private com.google.protobuf.Internal$ProtobufList piecesList_;

    static DyProto$Text()
    {
        com.yunke.dy.proto.DyProto$Text v0_1 = new com.yunke.dy.proto.DyProto$Text();
        com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$Text, v0_1);
        return;
    }

    private DyProto$Text()
    {
        this.key_ = "";
        this.defaultPatter_ = "";
        this.piecesList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$Text p0, Iterable p1)
    {
        p0.addAllPiecesList(p1);
        return;
    }

    private void addAllPiecesList(Iterable p1)
    {
        this.ensurePiecesListIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.piecesList_);
        return;
    }

    private void addPiecesList(int p1, com.yunke.dy.proto.DyProto$TextPiece p2)
    {
        p2.getClass();
        this.ensurePiecesListIsMutable();
        this.piecesList_.add(p1, p2);
        return;
    }

    private void addPiecesList(com.yunke.dy.proto.DyProto$TextPiece p1)
    {
        p1.getClass();
        this.ensurePiecesListIsMutable();
        this.piecesList_.add(p1);
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$Text p0, int p1, com.yunke.dy.proto.DyProto$TextPiece p2)
    {
        p0.addPiecesList(p1, p2);
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$Text p0, com.yunke.dy.proto.DyProto$TextPiece p1)
    {
        p0.addPiecesList(p1);
        return;
    }

    private void clearDefaultFormat()
    {
        this.defaultFormat_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearDefaultPatter()
    {
        this.defaultPatter_ = com.yunke.dy.proto.DyProto$Text.getDefaultInstance().getDefaultPatter();
        return;
    }

    private void clearKey()
    {
        this.key_ = com.yunke.dy.proto.DyProto$Text.getDefaultInstance().getKey();
        return;
    }

    private void clearPiecesList()
    {
        this.piecesList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$Text p0)
    {
        p0.clearDefaultFormat();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$Text p0)
    {
        p0.clearDefaultPatter();
        return;
    }

    private void ensurePiecesListIsMutable()
    {
        com.google.protobuf.Internal$ProtobufList v0_0 = this.piecesList_;
        if (!v0_0.isModifiable()) {
            this.piecesList_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$Text p0)
    {
        p0.clearKey();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$Text p0)
    {
        p0.clearPiecesList();
        return;
    }

    public static com.yunke.dy.proto.DyProto$Text getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$Text p0, com.yunke.dy.proto.DyProto$TextFormat p1)
    {
        p0.mergeDefaultFormat(p1);
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$Text p0, int p1)
    {
        p0.removePiecesList(p1);
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$Text p0, com.yunke.dy.proto.DyProto$TextFormat p1)
    {
        p0.setDefaultFormat(p1);
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$Text p0, String p1)
    {
        p0.setDefaultPatter(p1);
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$Text p0, com.google.protobuf.ByteString p1)
    {
        p0.setDefaultPatterBytes(p1);
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$Text p0, String p1)
    {
        p0.setKey(p1);
        return;
    }

    private void mergeDefaultFormat(com.yunke.dy.proto.DyProto$TextFormat p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$TextFormat$Builder v0_0 = this.defaultFormat_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$TextFormat.getDefaultInstance())) {
            this.defaultFormat_ = p3;
        } else {
            this.defaultFormat_ = ((com.yunke.dy.proto.DyProto$TextFormat) ((com.yunke.dy.proto.DyProto$TextFormat$Builder) com.yunke.dy.proto.DyProto$TextFormat.newBuilder(this.defaultFormat_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$Text p0, com.google.protobuf.ByteString p1)
    {
        p0.setKeyBytes(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$Text$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$Text$Builder) com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$Text$Builder newBuilder(com.yunke.dy.proto.DyProto$Text p1)
    {
        return ((com.yunke.dy.proto.DyProto$Text$Builder) com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$Text p0, int p1, com.yunke.dy.proto.DyProto$TextPiece p2)
    {
        p0.setPiecesList(p1, p2);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$Text p()
    {
        return com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE;
    }

    public static com.yunke.dy.proto.DyProto$Text parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Text) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Text parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Text) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Text parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$Text) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Text parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Text) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Text parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Text) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Text parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Text) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Text parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Text) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Text parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Text) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Text parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$Text) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Text parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Text) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Text parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$Text) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Text parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Text) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE.getParserForType();
    }

    private void removePiecesList(int p1)
    {
        this.ensurePiecesListIsMutable();
        this.piecesList_.remove(p1);
        return;
    }

    private void setDefaultFormat(com.yunke.dy.proto.DyProto$TextFormat p1)
    {
        p1.getClass();
        this.defaultFormat_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setDefaultPatter(String p1)
    {
        p1.getClass();
        this.defaultPatter_ = p1;
        return;
    }

    private void setDefaultPatterBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.defaultPatter_ = p1.toStringUtf8();
        return;
    }

    private void setKey(String p1)
    {
        p1.getClass();
        this.key_ = p1;
        return;
    }

    private void setKeyBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.key_ = p1.toStringUtf8();
        return;
    }

    private void setPiecesList(int p1, com.yunke.dy.proto.DyProto$TextPiece p2)
    {
        p2.getClass();
        this.ensurePiecesListIsMutable();
        this.piecesList_.set(p1, p2);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p7, Object p8, Object p9)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p7.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v6_9 = new com.yunke.dy.proto.DyProto$Text;
                v6_9();
                return v6_9;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v6_8 = new com.yunke.dy.proto.DyProto$Text$Builder;
                v6_8(0);
                return v6_8;
            case 3:
                String v2 = "defaultPatter_";
                String v4 = "piecesList_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE, "    ȈȈဉ ", new Object[] {"bitField0_", com.yunke.dy.proto.DyProto$TextPiece}));
            case 4:
                return com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v6_1 = com.yunke.dy.proto.DyProto$Text.PARSER;
                if (v6_1 != null) {
                    return v6_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v6_2 = com.yunke.dy.proto.DyProto$Text.PARSER;
                    if (v6_2 == null) {
                        v6_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v6_2(com.yunke.dy.proto.DyProto$Text.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$Text.PARSER = v6_2;
                    }
                    return v6_2;
                }
            case 6:
                return Byte.valueOf(1);
            case 7:
                return 0;
            default:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v6_10 = new UnsupportedOperationException;
                v6_10();
                throw v6_10;
        }
    }

    public com.yunke.dy.proto.DyProto$TextFormat getDefaultFormat()
    {
        com.yunke.dy.proto.DyProto$TextFormat v0_1 = this.defaultFormat_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$TextFormat.getDefaultInstance();
        }
        return v0_1;
    }

    public String getDefaultPatter()
    {
        return this.defaultPatter_;
    }

    public com.google.protobuf.ByteString getDefaultPatterBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.defaultPatter_);
    }

    public String getKey()
    {
        return this.key_;
    }

    public com.google.protobuf.ByteString getKeyBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.key_);
    }

    public com.yunke.dy.proto.DyProto$TextPiece getPiecesList(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPiece) this.piecesList_.get(p1));
    }

    public int getPiecesListCount()
    {
        return this.piecesList_.size();
    }

    public java.util.List getPiecesListList()
    {
        return this.piecesList_;
    }

    public com.yunke.dy.proto.DyProto$TextPieceOrBuilder getPiecesListOrBuilder(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$TextPieceOrBuilder) this.piecesList_.get(p1));
    }

    public java.util.List getPiecesListOrBuilderList()
    {
        return this.piecesList_;
    }

    public boolean hasDefaultFormat()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
