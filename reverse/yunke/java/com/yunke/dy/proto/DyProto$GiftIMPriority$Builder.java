package com.yunke.dy.proto;
public final class DyProto$GiftIMPriority$Builder extends com.google.protobuf.GeneratedMessageLite$Builder implements com.yunke.dy.proto.DyProto$GiftIMPriorityOrBuilder {

    private DyProto$GiftIMPriority$Builder()
    {
        super(com.yunke.dy.proto.DyProto$GiftIMPriority.i());
        return;
    }

    public synthetic DyProto$GiftIMPriority$Builder(com.yunke.dy.proto.a p1)
    {
        return;
    }

    public com.yunke.dy.proto.DyProto$GiftIMPriority$Builder addAllQueueSizesList(Iterable p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$GiftIMPriority.a(((com.yunke.dy.proto.DyProto$GiftIMPriority) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$GiftIMPriority$Builder addQueueSizesList(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$GiftIMPriority.b(((com.yunke.dy.proto.DyProto$GiftIMPriority) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$GiftIMPriority$Builder clearPriority()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$GiftIMPriority.c(((com.yunke.dy.proto.DyProto$GiftIMPriority) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$GiftIMPriority$Builder clearQueueSizesList()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$GiftIMPriority.d(((com.yunke.dy.proto.DyProto$GiftIMPriority) this.instance));
        return this;
    }

    public com.yunke.dy.proto.DyProto$GiftIMPriority$Builder clearSelfQueuePriority()
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$GiftIMPriority.e(((com.yunke.dy.proto.DyProto$GiftIMPriority) this.instance));
        return this;
    }

    public long getPriority()
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority) this.instance).getPriority();
    }

    public long getQueueSizesList(int p1)
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority) this.instance).getQueueSizesList(p1);
    }

    public int getQueueSizesListCount()
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority) this.instance).getQueueSizesListCount();
    }

    public java.util.List getQueueSizesListList()
    {
        return java.util.Collections.unmodifiableList(((com.yunke.dy.proto.DyProto$GiftIMPriority) this.instance).getQueueSizesListList());
    }

    public long getSelfQueuePriority()
    {
        return ((com.yunke.dy.proto.DyProto$GiftIMPriority) this.instance).getSelfQueuePriority();
    }

    public com.yunke.dy.proto.DyProto$GiftIMPriority$Builder setPriority(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$GiftIMPriority.f(((com.yunke.dy.proto.DyProto$GiftIMPriority) this.instance), p2);
        return this;
    }

    public com.yunke.dy.proto.DyProto$GiftIMPriority$Builder setQueueSizesList(int p2, long p3)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$GiftIMPriority.g(((com.yunke.dy.proto.DyProto$GiftIMPriority) this.instance), p2, p3);
        return this;
    }

    public com.yunke.dy.proto.DyProto$GiftIMPriority$Builder setSelfQueuePriority(long p2)
    {
        this.copyOnWrite();
        com.yunke.dy.proto.DyProto$GiftIMPriority.h(((com.yunke.dy.proto.DyProto$GiftIMPriority) this.instance), p2);
        return this;
    }
}
