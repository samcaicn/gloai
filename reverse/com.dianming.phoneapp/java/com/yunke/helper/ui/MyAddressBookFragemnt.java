package com.yunke.helper.ui;
public class MyAddressBookFragemnt extends com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment {
    private final java.util.List A;
    private String B;
    private String C;

    public MyAddressBookFragemnt()
    {
        this.A = new java.util.ArrayList();
        return;
    }

    public static synthetic void W(com.yunke.helper.ui.MyAddressBookFragemnt p1, String p2, Void p3)
    {
        if (p1.A.size() <= 0) {
            com.yunke.common.utils.f.a();
            com.yunke.helper.ui.MyAddressBookFragemnt.d0(0, p1.b, p1.o);
        } else {
            com.yunke.common.net.d.with().F(p1.A).enqueue(new com.yunke.helper.ui.MyAddressBookFragemnt$1(p1));
        }
        com.yunke.helper.e.b(p2);
        return;
    }

    public static synthetic void X(com.yunke.helper.ui.MyAddressBookFragemnt p0, Void p1)
    {
        if (!android.text.TextUtils.isEmpty(p0.C)) {
            p0.b0(p0.C);
        }
        return;
    }

    public static synthetic void Y(com.yunke.helper.ui.MyAddressBookFragemnt p4, String p5)
    {
        p4.getClass();
        try {
            top.zibin.luban.f$b v0_2;
            if (new java.io.File(p5).length() != 0) {
                v0_2 = p5;
            } else {
                top.zibin.luban.f$b v0_1 = new StringBuilder();
                v0_1.append(p5);
                v0_1.append(".jpg");
                v0_2 = v0_1.toString();
                com.yunke.common.utils.m.c(p5, v0_2);
            }
        } catch (java.io.IOException) {
            return;
        }
        p4.C = top.zibin.luban.f.n(p4.b).p(v0_2).w(p4.B).j(p5).getAbsolutePath();
        return;
    }

    public static synthetic void Z(String p0)
    {
        android.text.TextUtils.isEmpty(p0);
        return;
    }

    static bridge synthetic void a0(int p0, android.content.Context p1, android.widget.LinearLayout p2)
    {
        com.yunke.helper.ui.MyAddressBookFragemnt.d0(p0, p1, p2);
        return;
    }

    private void b0(String p3)
    {
        com.yunke.common.utils.f.c(this.getActivity());
        com.yunke.material.g1.a().c(new com.yunke.helper.ui.h5(p3)).c(new com.yunke.helper.ui.i5(this, p3));
        return;
    }

    private void c0(String p3)
    {
        if (!new java.io.File(this.B).exists()) {
            new java.io.File(this.B).mkdirs();
        }
        com.yunke.material.g1.a().c(new com.yunke.helper.ui.j5(this, p3)).c(new com.yunke.helper.ui.k5(this));
        return;
    }

    private static void d0(int p2, android.content.Context p3, android.widget.LinearLayout p4)
    {
        com.yunke.helper.ui.MyAddressBookFragemnt$2 v0_0;
        if (p2 <= null) {
            v0_0 = "暂未发现新的手机号码";
        } else {
            com.yunke.helper.ui.MyAddressBookFragemnt$2 v0_4 = new StringBuilder();
            v0_4.append("系统识别到了");
            v0_4.append(p2);
            v0_4.append("个号码，已经帮您保存在通讯录!");
            v0_0 = v0_4.toString();
        }
        new android.app.AlertDialog$Builder(p3).setTitle("提示").setMessage(v0_0).setPositiveButton("确定", new com.yunke.helper.ui.MyAddressBookFragemnt$2(p2, p4)).create().show();
        return;
    }

    protected com.yunke.helper.card.AddressBookCard I(android.view.ViewGroup p1, int p2, android.app.Activity p3)
    {
        return new com.yunke.helper.card.AddressBookCard(p1, p3);
    }

    protected void S(int p4, int p5, com.yunke.net.a p6)
    {
        com.yunke.common.net.d.with().L0(new com.yunke.common.net.request.MyAddressBookListBody().setIsAdd("1").setPageNum(p4).setPageSize(p5)).enqueue(p6);
        return;
    }

    public android.view.View o()
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        android.view.View v0_1 = super.o();
        this.j.setVisibility(0);
        this.B = this.getActivity().getExternalCacheDir().getAbsolutePath();
        return v0_1;
    }

    public void onActivityResult(int p2, int p3, android.content.Intent p4)
    {
        super.onActivityResult(p2, p3, p4);
        if ((p3 == -1) && (p2 == null)) {
            String v2_1;
            String v2_4 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p4);
            if ((v2_4 == null) || (v2_4.size() <= 0)) {
                v2_1 = 0;
            } else {
                v2_1 = ((com.luck.picture.lib.entity.LocalMedia) v2_4.get(0));
            }
            if (v2_1 != null) {
                this.c0(v2_1.getCutPath());
            }
        }
        return;
    }

    public void onDestroy()
    {
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        super.onDestroy();
        return;
    }

    public void onVoiceCreated(com.yunke.helper.event.UpdateAddressBookEvent p1)
    {
        this.R();
        return;
    }
}
