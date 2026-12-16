package com.umeng.analytics.pro;

import com.umeng.analytics.pro.ck;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* compiled from: TDeserializer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class bu {
    private final cq a;
    private final dd b;

    public bu() {
        this(new ck.a());
    }

    private cl j(byte[] bArr, by byVar, by... byVarArr) {
        this.b.a(bArr);
        int length = byVarArr.length + 1;
        by[] byVarArr2 = new by[length];
        int i = 0;
        byVarArr2[0] = byVar;
        int i2 = 0;
        while (i2 < byVarArr.length) {
            int i3 = i2 + 1;
            byVarArr2[i3] = byVarArr[i2];
            i2 = i3;
        }
        this.a.j();
        cl clVar = null;
        while (i < length) {
            clVar = this.a.l();
            if (clVar.b == 0 || clVar.c > byVarArr2[i].a()) {
                return null;
            }
            if (clVar.c != byVarArr2[i].a()) {
                ct.a(this.a, clVar.b);
                this.a.m();
            } else {
                i++;
                if (i < length) {
                    this.a.j();
                }
            }
        }
        return clVar;
    }

    public void a(br brVar, byte[] bArr) {
        try {
            this.b.a(bArr);
            brVar.read(this.a);
        } finally {
            this.b.e();
            this.a.B();
        }
    }

    public Byte b(byte[] bArr, by byVar, by... byVarArr) {
        return (Byte) a((byte) 3, bArr, byVar, byVarArr);
    }

    public Double c(byte[] bArr, by byVar, by... byVarArr) {
        return (Double) a((byte) 4, bArr, byVar, byVarArr);
    }

    public Short d(byte[] bArr, by byVar, by... byVarArr) {
        return (Short) a((byte) 6, bArr, byVar, byVarArr);
    }

    public Integer e(byte[] bArr, by byVar, by... byVarArr) {
        return (Integer) a((byte) 8, bArr, byVar, byVarArr);
    }

    public Long f(byte[] bArr, by byVar, by... byVarArr) {
        return (Long) a((byte) 10, bArr, byVar, byVarArr);
    }

    public String g(byte[] bArr, by byVar, by... byVarArr) {
        return (String) a((byte) 11, bArr, byVar, byVarArr);
    }

    public ByteBuffer h(byte[] bArr, by byVar, by... byVarArr) {
        return (ByteBuffer) a((byte) 100, bArr, byVar, byVarArr);
    }

    public Short i(byte[] bArr, by byVar, by... byVarArr) {
        Short sh;
        try {
            try {
                if (j(bArr, byVar, byVarArr) != null) {
                    this.a.j();
                    sh = Short.valueOf(this.a.l().c);
                } else {
                    sh = null;
                }
                return sh;
            } catch (Exception e) {
                throw new bx(e);
            }
        } finally {
            this.b.e();
            this.a.B();
        }
    }

    public bu(cs csVar) {
        dd ddVar = new dd();
        this.b = ddVar;
        this.a = csVar.a(ddVar);
    }

    public void a(br brVar, String str, String str2) {
        try {
            try {
                a(brVar, str.getBytes(str2));
            } catch (UnsupportedEncodingException unused) {
                throw new bx("JVM DOES NOT SUPPORT ENCODING: " + str2);
            }
        } finally {
            this.a.B();
        }
    }

    public void a(br brVar, byte[] bArr, by byVar, by... byVarArr) {
        try {
            try {
                if (j(bArr, byVar, byVarArr) != null) {
                    brVar.read(this.a);
                }
            } catch (Exception e) {
                throw new bx(e);
            }
        } finally {
            this.b.e();
            this.a.B();
        }
    }

    public Boolean a(byte[] bArr, by byVar, by... byVarArr) {
        return (Boolean) a((byte) 2, bArr, byVar, byVarArr);
    }

    private Object a(byte b, byte[] bArr, by byVar, by... byVarArr) {
        Object obj;
        try {
            try {
                cl j = j(bArr, byVar, byVarArr);
                if (j != null) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b != 4) {
                                if (b != 6) {
                                    if (b != 8) {
                                        if (b != 100) {
                                            if (b != 10) {
                                                if (b == 11 && j.b == 11) {
                                                    obj = this.a.z();
                                                }
                                            } else if (j.b == 10) {
                                                obj = Long.valueOf(this.a.x());
                                            }
                                        } else if (j.b == 11) {
                                            obj = this.a.A();
                                        }
                                    } else if (j.b == 8) {
                                        obj = Integer.valueOf(this.a.w());
                                    }
                                } else if (j.b == 6) {
                                    obj = Short.valueOf(this.a.v());
                                }
                            } else if (j.b == 4) {
                                obj = Double.valueOf(this.a.y());
                            }
                        } else if (j.b == 3) {
                            obj = Byte.valueOf(this.a.u());
                        }
                    } else if (j.b == 2) {
                        obj = Boolean.valueOf(this.a.t());
                    }
                    return obj;
                }
                obj = null;
                return obj;
            } catch (Exception e) {
                throw new bx(e);
            }
        } finally {
            this.b.e();
            this.a.B();
        }
    }

    public void a(br brVar, String str) {
        a(brVar, str.getBytes());
    }
}
