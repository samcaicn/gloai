package com.yunke.dy.proto;
public final class DyProto$GiftIMPriority extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$GiftIMPriorityOrBuilder {
    private static final com.yunke.dy.proto.DyProto$GiftIMPriority DEFAULT_INSTANCE = None;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int PRIORITY_FIELD_NUMBER = 3;
    public static final int QUEUESIZESLIST_FIELD_NUMBER = 1;
    public static final int SELFQUEUEPRIORITY_FIELD_NUMBER = 2;
    private long priority_;
    private int queueSizesListMemoizedSerializedSize;
    private com.google.protobuf.Internal$LongList queueSizesList_;
    private long selfQueuePriority_;

    static DyProto$GiftIMPriority()
    {
        com.yunke.dy.proto.DyProto$GiftIMPriority v0_1 = new com.yunke.dy.proto.DyProto$GiftIMPriority();
        com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$GiftIMPriority, v0_1);
        return;
    }

    private DyProto$GiftIMPriority()
    {
        this.queueSizesListMemoizedSerializedSize = -1;
        this.queueSizesList_ = com.google.protobuf.GeneratedMessageLite.emptyLongList();
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$GiftIMPriority p0, Iterable p1)
    {
        p0.addAllQueueSizesList(p1);
        return;
    }

    private void addAllQueueSizesList(Iterable p1)
    {
        this.ensureQueueSizesListIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.queueSizesList_);
        return;
    }

    private void addQueueSizesList(long p1)
    {
        this.ensureQueueSizesListIsMutable();
        this.queueSizesList_.addLong(p1);
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$GiftIMPriority p0, long p1)
    {
        p0.addQueueSizesList(p1);
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$GiftIMPriority p0)
    {
        p0.clearPriority();
        return;
    }

    private void clearPriority()
    {
        this.priority_ = 0;
        return;
    }

    private void clearQueueSizesList()
    {
        this.queueSizesList_ = com.google.protobuf.GeneratedMessageLite.emptyLongList();
        return;
    }

    private void clearSelfQueuePriority()
    {
        this.selfQueuePriority_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$GiftIMPriority p0)
    {
        p0.clearQueueSizesList();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$GiftIMPriority p0)
    {
        p0.clearSelfQueuePriority();
        return;
    }

    private void ensureQueueSizesListIsMutable()
    {
        com.google.protobuf.Internal$LongList v0_0 = this.queueSizesList_;
        if (!v0_0.isModifiable()) {
            this.queueSizesList_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$GiftIMPriority p0, long p1)
    {
        p0.setPriority(p1);
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$GiftIMPriority p0, int p1, long p2)
    {
        p0.setQueueSizesList(p1, p2);
        return;
    }

    public static com.yunke.dy.proto.DyProto$GiftIMPriority getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$GiftIMPriority p0, long p1)
    {
        p0.setSelfQueuePriority(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$GiftIMPriority i()
    {
        return com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE;
    }

    public static com.yunke.dy.proto.DyProto$GiftIMPriority$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority$Builder) com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$GiftIMPriority$Builder newBuilder(com.yunke.dy.proto.DyProto$GiftIMPriority p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority$Builder) com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftIMPriority parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftIMPriority parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$GiftIMPriority parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftIMPriority parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$GiftIMPriority parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftIMPriority parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$GiftIMPriority parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftIMPriority parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$GiftIMPriority parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftIMPriority parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$GiftIMPriority parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$GiftIMPriority parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE.getParserForType();
    }

    private void setPriority(long p1)
    {
        this.priority_ = p1;
        return;
    }

    private void setQueueSizesList(int p1, long p2)
    {
        this.ensureQueueSizesListIsMutable();
        this.queueSizesList_.setLong(p1, p2);
        return;
    }

    private void setSelfQueuePriority(long p1)
    {
        this.selfQueuePriority_ = p1;
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p1, Object p2, Object p3)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p1.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_10 = new com.yunke.dy.proto.DyProto$GiftIMPriority;
                v0_10();
                return v0_10;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_9 = new com.yunke.dy.proto.DyProto$GiftIMPriority$Builder;
                v0_9(0);
                return v0_9;
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE, "     &", new Object[] {"queueSizesList_", "selfQueuePriority_", "priority_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$GiftIMPriority.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$GiftIMPriority.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v0_2(com.yunke.dy.proto.DyProto$GiftIMPriority.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$GiftIMPriority.PARSER = v0_2;
                    }
                    return v0_2;
                }
            case 6:
                return Byte.valueOf(1);
            case 7:
                return 0;
            default:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_11 = new UnsupportedOperationException;
                v0_11();
                throw v0_11;
        }
    }

    public long getPriority()
    {
        return this.priority_;
    }

    public long getQueueSizesList(int p1)
    {
        return this.queueSizesList_.getLong(p1);
    }

    public int getQueueSizesListCount()
    {
        return this.queueSizesList_.size();
    }

    public java.util.List getQueueSizesListList()
    {
        return this.queueSizesList_;
    }

    public long getSelfQueuePriority()
    {
        return this.selfQueuePriority_;
    }
}
