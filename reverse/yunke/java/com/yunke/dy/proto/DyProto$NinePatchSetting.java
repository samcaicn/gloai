package com.yunke.dy.proto;
public final class DyProto$NinePatchSetting extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$NinePatchSettingOrBuilder {
    private static final com.yunke.dy.proto.DyProto$NinePatchSetting DEFAULT_INSTANCE = None;
    private static volatile com.google.protobuf.Parser PARSER = None;
    public static final int SETTINGLISTLIST_FIELD_NUMBER = 1;
    private com.google.protobuf.Internal$ProtobufList settingListList_;

    static DyProto$NinePatchSetting()
    {
        com.yunke.dy.proto.DyProto$NinePatchSetting v0_1 = new com.yunke.dy.proto.DyProto$NinePatchSetting();
        com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$NinePatchSetting, v0_1);
        return;
    }

    private DyProto$NinePatchSetting()
    {
        this.settingListList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$NinePatchSetting p0, Iterable p1)
    {
        p0.addAllSettingListList(p1);
        return;
    }

    private void addAllSettingListList(Iterable p1)
    {
        this.ensureSettingListListIsMutable();
        com.google.protobuf.AbstractMessageLite.addAll(p1, this.settingListList_);
        return;
    }

    private void addSettingListList(String p1)
    {
        p1.getClass();
        this.ensureSettingListListIsMutable();
        this.settingListList_.add(p1);
        return;
    }

    private void addSettingListListBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.ensureSettingListListIsMutable();
        this.settingListList_.add(p1.toStringUtf8());
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$NinePatchSetting p0, String p1)
    {
        p0.addSettingListList(p1);
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$NinePatchSetting p0, com.google.protobuf.ByteString p1)
    {
        p0.addSettingListListBytes(p1);
        return;
    }

    private void clearSettingListList()
    {
        this.settingListList_ = com.google.protobuf.GeneratedMessageLite.emptyProtobufList();
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$NinePatchSetting p0)
    {
        p0.clearSettingListList();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$NinePatchSetting p0, int p1, String p2)
    {
        p0.setSettingListList(p1, p2);
        return;
    }

    private void ensureSettingListListIsMutable()
    {
        com.google.protobuf.Internal$ProtobufList v0_0 = this.settingListList_;
        if (!v0_0.isModifiable()) {
            this.settingListList_ = com.google.protobuf.GeneratedMessageLite.mutableCopy(v0_0);
        }
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$NinePatchSetting f()
    {
        return com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE;
    }

    public static com.yunke.dy.proto.DyProto$NinePatchSetting getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE;
    }

    public static com.yunke.dy.proto.DyProto$NinePatchSetting$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$NinePatchSetting$Builder) com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$NinePatchSetting$Builder newBuilder(com.yunke.dy.proto.DyProto$NinePatchSetting p1)
    {
        return ((com.yunke.dy.proto.DyProto$NinePatchSetting$Builder) com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static com.yunke.dy.proto.DyProto$NinePatchSetting parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$NinePatchSetting) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$NinePatchSetting parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$NinePatchSetting) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$NinePatchSetting parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$NinePatchSetting) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$NinePatchSetting parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$NinePatchSetting) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$NinePatchSetting parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$NinePatchSetting) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$NinePatchSetting parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$NinePatchSetting) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$NinePatchSetting parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$NinePatchSetting) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$NinePatchSetting parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$NinePatchSetting) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$NinePatchSetting parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$NinePatchSetting) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$NinePatchSetting parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$NinePatchSetting) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$NinePatchSetting parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$NinePatchSetting) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$NinePatchSetting parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$NinePatchSetting) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE.getParserForType();
    }

    private void setSettingListList(int p1, String p2)
    {
        p2.getClass();
        this.ensureSettingListListIsMutable();
        this.settingListList_.set(p1, p2);
        return;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p1, Object p2, Object p3)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p1.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_10 = new com.yunke.dy.proto.DyProto$NinePatchSetting;
                v0_10();
                return v0_10;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_9 = new com.yunke.dy.proto.DyProto$NinePatchSetting$Builder;
                v0_9(0);
                return v0_9;
            case 3:
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE, "     Ț", new Object[] {"settingListList_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_1 = com.yunke.dy.proto.DyProto$NinePatchSetting.PARSER;
                if (v0_1 != null) {
                    return v0_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v0_2 = com.yunke.dy.proto.DyProto$NinePatchSetting.PARSER;
                    if (v0_2 == null) {
                        v0_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v0_2(com.yunke.dy.proto.DyProto$NinePatchSetting.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$NinePatchSetting.PARSER = v0_2;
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

    public String getSettingListList(int p1)
    {
        return ((String) this.settingListList_.get(p1));
    }

    public com.google.protobuf.ByteString getSettingListListBytes(int p1)
    {
        return com.google.protobuf.ByteString.copyFromUtf8(((String) this.settingListList_.get(p1)));
    }

    public int getSettingListListCount()
    {
        return this.settingListList_.size();
    }

    public java.util.List getSettingListListList()
    {
        return this.settingListList_;
    }
}
