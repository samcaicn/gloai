package com.yunke.dy.proto;
public final class DyProto$Rsp extends com.google.protobuf.GeneratedMessageLite implements com.yunke.dy.proto.DyProto$RspOrBuilder {
    public static final int A_FIELD_NUMBER = 1;
    public static final int B_FIELD_NUMBER = 2;
    public static final int C_FIELD_NUMBER = 3;
    private static final com.yunke.dy.proto.DyProto$Rsp DEFAULT_INSTANCE = None;
    public static final int D_FIELD_NUMBER = 4;
    public static final int E_FIELD_NUMBER = 5;
    public static final int F_FIELD_NUMBER = 6;
    public static final int G_FIELD_NUMBER = 7;
    public static final int H_FIELD_NUMBER = 10;
    public static final int I_FIELD_NUMBER = 11;
    public static final int J_FIELD_NUMBER = 13;
    private static volatile com.google.protobuf.Parser PARSER;
    private int a_;
    private int b_;
    private int bitField0_;
    private int c_;
    private String d_;
    private int e_;
    private com.yunke.dy.proto.DyProto$Rsp$F f_;
    private String g_;
    private long h_;
    private long i_;
    private long j_;

    static DyProto$Rsp()
    {
        com.yunke.dy.proto.DyProto$Rsp v0_1 = new com.yunke.dy.proto.DyProto$Rsp();
        com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE = v0_1;
        com.google.protobuf.GeneratedMessageLite.registerDefaultInstance(com.yunke.dy.proto.DyProto$Rsp, v0_1);
        return;
    }

    private DyProto$Rsp()
    {
        this.d_ = "";
        this.g_ = "";
        return;
    }

    public static bridge synthetic void a(com.yunke.dy.proto.DyProto$Rsp p0)
    {
        p0.clearA();
        return;
    }

    public static bridge synthetic void b(com.yunke.dy.proto.DyProto$Rsp p0)
    {
        p0.clearB();
        return;
    }

    public static bridge synthetic void c(com.yunke.dy.proto.DyProto$Rsp p0)
    {
        p0.clearC();
        return;
    }

    private void clearA()
    {
        this.a_ = 0;
        return;
    }

    private void clearB()
    {
        this.b_ = 0;
        return;
    }

    private void clearC()
    {
        this.c_ = 0;
        return;
    }

    private void clearD()
    {
        this.d_ = com.yunke.dy.proto.DyProto$Rsp.getDefaultInstance().getD();
        return;
    }

    private void clearE()
    {
        this.e_ = 0;
        return;
    }

    private void clearF()
    {
        this.f_ = 0;
        this.bitField0_ = (this.bitField0_ & -2);
        return;
    }

    private void clearG()
    {
        this.g_ = com.yunke.dy.proto.DyProto$Rsp.getDefaultInstance().getG();
        return;
    }

    private void clearH()
    {
        this.h_ = 0;
        return;
    }

    private void clearI()
    {
        this.i_ = 0;
        return;
    }

    private void clearJ()
    {
        this.j_ = 0;
        return;
    }

    public static bridge synthetic void d(com.yunke.dy.proto.DyProto$Rsp p0)
    {
        p0.clearD();
        return;
    }

    public static bridge synthetic void e(com.yunke.dy.proto.DyProto$Rsp p0)
    {
        p0.clearE();
        return;
    }

    public static bridge synthetic void f(com.yunke.dy.proto.DyProto$Rsp p0)
    {
        p0.clearF();
        return;
    }

    public static bridge synthetic void g(com.yunke.dy.proto.DyProto$Rsp p0)
    {
        p0.clearG();
        return;
    }

    public static com.yunke.dy.proto.DyProto$Rsp getDefaultInstance()
    {
        return com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE;
    }

    public static bridge synthetic void h(com.yunke.dy.proto.DyProto$Rsp p0)
    {
        p0.clearH();
        return;
    }

    public static bridge synthetic void i(com.yunke.dy.proto.DyProto$Rsp p0)
    {
        p0.clearI();
        return;
    }

    public static bridge synthetic void j(com.yunke.dy.proto.DyProto$Rsp p0)
    {
        p0.clearJ();
        return;
    }

    public static bridge synthetic void k(com.yunke.dy.proto.DyProto$Rsp p0, com.yunke.dy.proto.DyProto$Rsp$F p1)
    {
        p0.mergeF(p1);
        return;
    }

    public static bridge synthetic void l(com.yunke.dy.proto.DyProto$Rsp p0, int p1)
    {
        p0.setA(p1);
        return;
    }

    public static bridge synthetic void m(com.yunke.dy.proto.DyProto$Rsp p0, int p1)
    {
        p0.setB(p1);
        return;
    }

    private void mergeF(com.yunke.dy.proto.DyProto$Rsp$F p3)
    {
        p3.getClass();
        com.yunke.dy.proto.DyProto$Rsp$F$Builder v0_0 = this.f_;
        if ((v0_0 == null) || (v0_0 == com.yunke.dy.proto.DyProto$Rsp$F.getDefaultInstance())) {
            this.f_ = p3;
        } else {
            this.f_ = ((com.yunke.dy.proto.DyProto$Rsp$F) ((com.yunke.dy.proto.DyProto$Rsp$F$Builder) com.yunke.dy.proto.DyProto$Rsp$F.newBuilder(this.f_).mergeFrom(p3)).buildPartial());
        }
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    public static bridge synthetic void n(com.yunke.dy.proto.DyProto$Rsp p0, int p1)
    {
        p0.setC(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$Rsp$Builder newBuilder()
    {
        return ((com.yunke.dy.proto.DyProto$Rsp$Builder) com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE.createBuilder());
    }

    public static com.yunke.dy.proto.DyProto$Rsp$Builder newBuilder(com.yunke.dy.proto.DyProto$Rsp p1)
    {
        return ((com.yunke.dy.proto.DyProto$Rsp$Builder) com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE.createBuilder(p1));
    }

    public static bridge synthetic void o(com.yunke.dy.proto.DyProto$Rsp p0, String p1)
    {
        p0.setD(p1);
        return;
    }

    public static bridge synthetic void p(com.yunke.dy.proto.DyProto$Rsp p0, com.google.protobuf.ByteString p1)
    {
        p0.setDBytes(p1);
        return;
    }

    public static com.yunke.dy.proto.DyProto$Rsp parseDelimitedFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Rsp) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Rsp parseDelimitedFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Rsp) com.google.protobuf.GeneratedMessageLite.parseDelimitedFrom(com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Rsp parseFrom(com.google.protobuf.ByteString p1)
    {
        return ((com.yunke.dy.proto.DyProto$Rsp) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Rsp parseFrom(com.google.protobuf.ByteString p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Rsp) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Rsp parseFrom(com.google.protobuf.CodedInputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Rsp) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Rsp parseFrom(com.google.protobuf.CodedInputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Rsp) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Rsp parseFrom(java.io.InputStream p1)
    {
        return ((com.yunke.dy.proto.DyProto$Rsp) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Rsp parseFrom(java.io.InputStream p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Rsp) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Rsp parseFrom(java.nio.ByteBuffer p1)
    {
        return ((com.yunke.dy.proto.DyProto$Rsp) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Rsp parseFrom(java.nio.ByteBuffer p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Rsp) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.yunke.dy.proto.DyProto$Rsp parseFrom(byte[] p1)
    {
        return ((com.yunke.dy.proto.DyProto$Rsp) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE, p1));
    }

    public static com.yunke.dy.proto.DyProto$Rsp parseFrom(byte[] p1, com.google.protobuf.ExtensionRegistryLite p2)
    {
        return ((com.yunke.dy.proto.DyProto$Rsp) com.google.protobuf.GeneratedMessageLite.parseFrom(com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE, p1, p2));
    }

    public static com.google.protobuf.Parser parser()
    {
        return com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE.getParserForType();
    }

    public static bridge synthetic void q(com.yunke.dy.proto.DyProto$Rsp p0, int p1)
    {
        p0.setE(p1);
        return;
    }

    public static bridge synthetic void r(com.yunke.dy.proto.DyProto$Rsp p0, com.yunke.dy.proto.DyProto$Rsp$F p1)
    {
        p0.setF(p1);
        return;
    }

    public static bridge synthetic void s(com.yunke.dy.proto.DyProto$Rsp p0, String p1)
    {
        p0.setG(p1);
        return;
    }

    private void setA(int p1)
    {
        this.a_ = p1;
        return;
    }

    private void setB(int p1)
    {
        this.b_ = p1;
        return;
    }

    private void setC(int p1)
    {
        this.c_ = p1;
        return;
    }

    private void setD(String p1)
    {
        p1.getClass();
        this.d_ = p1;
        return;
    }

    private void setDBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.d_ = p1.toStringUtf8();
        return;
    }

    private void setE(int p1)
    {
        this.e_ = p1;
        return;
    }

    private void setF(com.yunke.dy.proto.DyProto$Rsp$F p1)
    {
        p1.getClass();
        this.f_ = p1;
        this.bitField0_ = (this.bitField0_ | 1);
        return;
    }

    private void setG(String p1)
    {
        p1.getClass();
        this.g_ = p1;
        return;
    }

    private void setGBytes(com.google.protobuf.ByteString p1)
    {
        com.google.protobuf.AbstractMessageLite.checkByteStringIsUtf8(p1);
        this.g_ = p1.toStringUtf8();
        return;
    }

    private void setH(long p1)
    {
        this.h_ = p1;
        return;
    }

    private void setI(long p1)
    {
        this.i_ = p1;
        return;
    }

    private void setJ(long p1)
    {
        this.j_ = p1;
        return;
    }

    public static bridge synthetic void t(com.yunke.dy.proto.DyProto$Rsp p0, com.google.protobuf.ByteString p1)
    {
        p0.setGBytes(p1);
        return;
    }

    public static bridge synthetic void u(com.yunke.dy.proto.DyProto$Rsp p0, long p1)
    {
        p0.setH(p1);
        return;
    }

    public static bridge synthetic void v(com.yunke.dy.proto.DyProto$Rsp p0, long p1)
    {
        p0.setI(p1);
        return;
    }

    public static bridge synthetic void w(com.yunke.dy.proto.DyProto$Rsp p0, long p1)
    {
        p0.setJ(p1);
        return;
    }

    public static bridge synthetic com.yunke.dy.proto.DyProto$Rsp x()
    {
        return com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE;
    }

    public final Object dynamicMethod(com.google.protobuf.GeneratedMessageLite$MethodToInvoke p12, Object p13, Object p14)
    {
        switch (com.yunke.dy.proto.DyProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[p12.ordinal()]) {
            case 1:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v11_9 = new com.yunke.dy.proto.DyProto$Rsp;
                v11_9();
                return v11_9;
            case 2:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v11_8 = new com.yunke.dy.proto.DyProto$Rsp$Builder;
                v11_8(0);
                return v11_8;
            case 3:
                String v2 = "b_";
                String v4 = "d_";
                String v6 = "f_";
                String v8 = "h_";
                return com.google.protobuf.GeneratedMessageLite.newMessageInfo(com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE, " \n \r\n   Ȉဉ Ȉ\n\r", new Object[] {"bitField0_", "j_"}));
            case 4:
                return com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v11_1 = com.yunke.dy.proto.DyProto$Rsp.PARSER;
                if (v11_1 != null) {
                    return v11_1;
                } else {
                    com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v11_2 = com.yunke.dy.proto.DyProto$Rsp.PARSER;
                    if (v11_2 == null) {
                        v11_2 = new com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser;
                        v11_2(com.yunke.dy.proto.DyProto$Rsp.DEFAULT_INSTANCE);
                        com.yunke.dy.proto.DyProto$Rsp.PARSER = v11_2;
                    }
                    return v11_2;
                }
            case 6:
                return Byte.valueOf(1);
            case 7:
                return 0;
            default:
                com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser v11_10 = new UnsupportedOperationException;
                v11_10();
                throw v11_10;
        }
    }

    public int getA()
    {
        return this.a_;
    }

    public int getB()
    {
        return this.b_;
    }

    public int getC()
    {
        return this.c_;
    }

    public String getD()
    {
        return this.d_;
    }

    public com.google.protobuf.ByteString getDBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.d_);
    }

    public int getE()
    {
        return this.e_;
    }

    public com.yunke.dy.proto.DyProto$Rsp$F getF()
    {
        com.yunke.dy.proto.DyProto$Rsp$F v0_1 = this.f_;
        if (v0_1 == null) {
            v0_1 = com.yunke.dy.proto.DyProto$Rsp$F.getDefaultInstance();
        }
        return v0_1;
    }

    public String getG()
    {
        return this.g_;
    }

    public com.google.protobuf.ByteString getGBytes()
    {
        return com.google.protobuf.ByteString.copyFromUtf8(this.g_);
    }

    public long getH()
    {
        return this.h_;
    }

    public long getI()
    {
        return this.i_;
    }

    public long getJ()
    {
        return this.j_;
    }

    public boolean hasF()
    {
        if ((this.bitField0_ & 1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
