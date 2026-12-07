package com.yunke.dy.proto;
public final class DyProto$PicoDisplayInfo extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$PicoDisplayInfoOrBuilder {
    public static final int COMBOSUMCOUNT_FIELD_NUMBER = 1;
    private static final com.yunke.dy.proto.DyProto$PicoDisplayInfo DEFAULT_INSTANCE = None;
    public static final int EMOJIICON_FIELD_NUMBER = 3;
    public static final int EMOJITEXT_FIELD_NUMBER = 4;
    public static final int EMOJI_FIELD_NUMBER = 2;
    private static volatile com.google.protobuf.Parser PARSER;
    private int bitField0_;
    private long comboSumCount_;
    private com.yunke.dy.proto.DyProto$Image emojiIcon_;
    private String emojiText_;
    private String emoji_;

    static DyProto$PicoDisplayInfo()
    {
        com.yunke.dy.proto.DyProto$PicoDisplayInfo v0_1 = new com.yunke.dy.proto.DyProto$PicoDisplayInfo();
        com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$PicoDisplayInfo, v0_1);
        return;
    }

    private DyProto$PicoDisplayInfo()
    {
        this.emoji_ = "";
        this.emojiText_ = "";
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$PicoDisplayInfo p0)
    {
        p0.clearComboSumCount();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$PicoDisplayInfo p0)
    {
        p0.clearEmoji();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$PicoDisplayInfo p0)
    {
        p0.clearEmojiIcon();
        return;
    }

    private void clearComboSumCount()
    {
        this.comboSumCount_ = 0;
        return;
    }

    private void clearEmoji()
    {
        this.emoji_ = com.yunke.dy.proto.DyProto$PicoDisplayInfo.getDefaultInstance().getEmoji();
        return;
    }

    private void clearEmojiIcon()
    {
        this.emojiIcon_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearEmojiText()
    {
        this.emojiText_ = com.yunke.dy.proto.DyProto$PicoDisplayInfo.getDefaultInstance().getEmojiText();
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$PicoDisplayInfo p0)
    {
        p0.clearEmojiText();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$PicoDisplayInfo p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.mergeEmojiIcon(p1);
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$PicoDisplayInfo p0, long p1)
    {
        p0.setComboSumCount(p1);
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$PicoDisplayInfo p0, String p1)
    {
        p0.setEmoji(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$PicoDisplayInfo getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$PicoDisplayInfo p0, com.google.protobuf.ByteString p1)
    {
        p0.setEmojiBytes(p1);
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$PicoDisplayInfo p0, com.yunke.dy.proto.DyProto$Image p1)
    {
        p0.setEmojiIcon(p1);
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$PicoDisplayInfo p0, String p1)
    {
        p0.setEmojiText(p1);
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$PicoDisplayInfo p0, com.google.protobuf.ByteString p1)
    {
        p0.setEmojiTextBytes(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$PicoDisplayInfo l()
    {
        return com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE;
    }

    private void mergeEmojiIcon(com.yunke.dy.proto.DyProto$Image p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Image$Builder v0_0 = this.emojiIcon_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Image.getDefaultInstance())) {
            this.emojiIcon_ = p3;
        } else {
            this.emojiIcon_ = ((com.yunke.dy.proto.DyProto$Image) ((com.yunke.dy.proto.DyProto$Image$Builder) com.yunke.dy.proto.DyProto$Image.newBuilder(this.emojiIcon_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$PicoDisplayInfo$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$PicoDisplayInfo$Builder) com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$PicoDisplayInfo$Builder newBuilder(com.yunke.dy.proto.DyProto$PicoDisplayInfo p1)
    {
        return ((com.yunke.dy.proto.DyProto$PicoDisplayInfo$Builder) com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static com.yunke.dy.proto.DyProto$PicoDisplayInfo parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$PicoDisplayInfo) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PicoDisplayInfo parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PicoDisplayInfo) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PicoDisplayInfo parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$PicoDisplayInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PicoDisplayInfo parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PicoDisplayInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PicoDisplayInfo parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$PicoDisplayInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PicoDisplayInfo parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PicoDisplayInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PicoDisplayInfo parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$PicoDisplayInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PicoDisplayInfo parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PicoDisplayInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PicoDisplayInfo parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$PicoDisplayInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PicoDisplayInfo parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PicoDisplayInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$PicoDisplayInfo parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$PicoDisplayInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$PicoDisplayInfo parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$PicoDisplayInfo) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE.getParserForType();
    }

    private void setComboSumCount(long p1)
    {
        this.comboSumCount_ = p1;
        return;
    }

    private void setEmoji(String p1)
    {
        p1.getClass();
        this.emoji_ = p1;
        return;
    }

    private void setEmojiBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.emoji_ = p1.toStringUtf8();
        return;
    }

    private void setEmojiIcon(com.yunke.dy.proto.DyProto$Image p1)
    {
        p1.getClass();
        this.emojiIcon_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setEmojiText(String p1)
    {
        p1.getClass();
        this.emojiText_ = p1;
        return;
    }

    private void setEmojiTextBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.emojiText_ = p1.toStringUtf8();
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p2, Object p3, Object p4)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p2.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_10 = new com.yunke.dy.proto.DyProto$PicoDisplayInfo;
                v1_10();
                return v1_10;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_9 = new com.yunke.dy.proto.DyProto$PicoDisplayInfo$Builder;
                v1_9(0);
                return v1_9;
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE, "     Ȉဉ Ȉ", new Object[] {"bitField0_", "comboSumCount_", "emoji_", "emojiIcon_", "emojiText_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_1 = com.yunke.dy.proto.DyProto$PicoDisplayInfo.PARSER;
                if (v1_1 != null) {
                    return v1_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v1_2 = com.yunke.dy.proto.DyProto$PicoDisplayInfo.PARSER;
                    if (v1_2 == null) {
                        v1_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v1_2(com.yunke.dy.proto.DyProto$PicoDisplayInfo.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$PicoDisplayInfo.PARSER = v1_2;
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

    public long getComboSumCount()
    {
        return this.comboSumCount_;
    }

    public String getEmoji()
    {
        return this.emoji_;
    }

    public com.google.protobuf.ByteString getEmojiBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.emoji_);
    }

    public com.yunke.dy.proto.DyProto$Image getEmojiIcon()
    {
        com.yunke.dy.proto.DyProto$Image v0_1 = this.emojiIcon_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Image.getDefaultInstance();
        }
        return v0_1;
    }

    public String getEmojiText()
    {
        return this.emojiText_;
    }

    public com.google.protobuf.ByteString getEmojiTextBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.emojiText_);
    }

    public boolean hasEmojiIcon()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
