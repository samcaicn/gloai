package com.yunke.material;
public class g extends android.app.ProgressDialog {
    private String a;
    private String b;
    private boolean c;
    private int d;
    private String e;
    private java.util.ArrayList f;
    private int g;

    public g(android.content.Context p1, int p2)
    {
        super(p1, p2);
        super.g = 1;
        super.setMessage("正在处理,请等待...");
        return;
    }

    private void f()
    {
        com.liulishuo.filedownloader.w.i().y();
        return;
    }

    private void h(String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            com.liulishuo.filedownloader.w.i().f(p2).Q(i3.d.c(p2)).L(new com.yunke.material.g$a(this)).r("Range").start();
            return;
        } else {
            this.dismiss();
            return;
        }
    }

    public com.yunke.material.g a(java.util.ArrayList p1)
    {
        this.f = p1;
        return this;
    }

    public com.yunke.material.g b(boolean p1)
    {
        this.c = p1;
        return this;
    }

    public com.yunke.material.g c(String p1)
    {
        this.e = p1;
        return this;
    }

    public com.yunke.material.g d(String p1)
    {
        this.b = p1;
        return this;
    }

    public void dismiss()
    {
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        this.f();
        super.dismiss();
        return;
    }

    public com.yunke.material.g e(int p1)
    {
        this.d = p1;
        return this;
    }

    public com.yunke.material.g g(int p1)
    {
        this.g = p1;
        return this;
    }

    public com.yunke.material.g i(String p1)
    {
        this.a = p1;
        return this;
    }

    public void onVideoDownloadComplete(com.yunke.material.h1 p14)
    {
        if (this.a.equals(p14.c())) {
            if (this.g != 1) {
                com.yunke.helper.task.m4.h2(0, this.b, p14.b(), this.c, this.d);
            } else {
                com.yunke.helper.task.m4.f2(0, this.b, p14.b(), p14.c(), this.c, this.e, this.d, 0, this.f, 1, 0);
            }
            this.dismiss();
        }
        return;
    }

    public void show()
    {
        super.show();
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        this.h(this.a);
        return;
    }
}
