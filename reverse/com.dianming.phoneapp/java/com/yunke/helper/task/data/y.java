package com.yunke.helper.task.data;
public class y {
    private int a;
    private java.util.List b;
    private int c;
    private int d;
    private String e;
    private com.yunke.helper.task.data.u f;
    private java.util.List g;
    private java.util.List h;
    private java.util.List i;

    public y()
    {
        return;
    }

    public com.yunke.helper.task.data.y A(int p1)
    {
        this.a = p1;
        return this;
    }

    public com.yunke.helper.task.data.y B(String p1)
    {
        this.e = p1;
        return this;
    }

    public com.yunke.helper.task.data.y a(java.util.List p3)
    {
        if (this.a != 1) {
            this.i = p3;
            return this;
        } else {
            this.b = p3;
            return this;
        }
    }

    public com.yunke.helper.task.data.y b(java.util.List p1)
    {
        this.g = p1;
        return this;
    }

    public java.util.List c()
    {
        return this.i;
    }

    public java.util.List d()
    {
        return this.g;
    }

    public com.yunke.helper.task.data.u e()
    {
        return this.f;
    }

    public java.util.List f()
    {
        return this.h;
    }

    public int g()
    {
        return this.c;
    }

    public int h()
    {
        return this.d;
    }

    public java.util.List i()
    {
        return this.b;
    }

    public int j()
    {
        return this.a;
    }

    public String k()
    {
        return this.e;
    }

    public com.yunke.helper.task.data.y l(com.yunke.helper.task.data.u p1)
    {
        this.f = p1;
        return this;
    }

    public com.yunke.helper.task.data.y m(java.util.List p1)
    {
        this.h = p1;
        return this;
    }

    public com.yunke.helper.task.data.y n(int p1)
    {
        this.c = p1;
        return this;
    }

    public com.yunke.helper.task.data.y o(int p1)
    {
        this.d = p1;
        return this;
    }

    public void p(java.util.List p1)
    {
        this.i = p1;
        return;
    }

    public void q(java.util.List p1)
    {
        this.g = p1;
        return;
    }

    public void r(com.yunke.helper.task.data.u p1)
    {
        this.f = p1;
        return;
    }

    public void s(java.util.List p1)
    {
        this.h = p1;
        return;
    }

    public void t(int p1)
    {
        this.c = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("MaterialMassSendEntity{type=");
        v0_1.append(this.a);
        v0_1.append(", text=");
        v0_1.append(this.b);
        v0_1.append(", picVideoCount=");
        v0_1.append(this.c);
        v0_1.append(", picVideoCountIndex=");
        v0_1.append(this.d);
        v0_1.append(", voiceTitle=\'");
        v0_1.append(this.e);
        v0_1.append(39);
        v0_1.append(", linkEntity=");
        v0_1.append(this.f);
        v0_1.append(", filePaths=");
        v0_1.append(this.g);
        v0_1.append(", materialKeys=");
        v0_1.append(this.h);
        v0_1.append(", datas=");
        v0_1.append(this.i);
        v0_1.append(125);
        return v0_1.toString();
    }

    public void u(int p1)
    {
        this.d = p1;
        return;
    }

    public void v(java.util.List p1)
    {
        this.b = p1;
        return;
    }

    public void w(int p1)
    {
        this.a = p1;
        return;
    }

    public void x(String p1)
    {
        this.e = p1;
        return;
    }

    public com.yunke.helper.task.data.y y(com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean p3)
    {
        if (this.a != 4) {
            return this;
        } else {
            return this.l(new com.yunke.helper.task.data.u().f(p3.getImagePath()).l(p3.getContent()).k(p3.getTitle()).a(p3.getRemark()));
        }
    }

    public com.yunke.helper.task.data.y z(java.util.List p1)
    {
        this.b = p1;
        return this;
    }
}
