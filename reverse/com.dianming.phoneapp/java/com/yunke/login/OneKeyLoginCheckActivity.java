package com.yunke.login;
public class OneKeyLoginCheckActivity extends com.yunke.view.YunkeBaseActivity {
    private static final int c = 1;
    private long a;
    private long b;

    public OneKeyLoginCheckActivity()
    {
        this.b = 0;
        return;
    }

    private void J()
    {
        if (androidx.core.content.ContextCompat.checkSelfPermission(this, "android.permission.READ_PHONE_STATE") == 0) {
            this.N();
            return;
        } else {
            androidx.core.app.ActivityCompat.requestPermissions(this, new String[] {"android.permission.READ_PHONE_STATE"}), 1);
            return;
        }
    }

    private void K(int p3, String p4)
    {
        this.a = System.currentTimeMillis();
        this.P(p3, p4);
        return;
    }

    private void L(String p1)
    {
        return;
    }

    private void M(String p1, String p2)
    {
        return;
    }

    private void N()
    {
        return;
    }

    public static void O(android.app.Activity p2)
    {
        if (p2 == null) {
            android.content.Intent v2_2 = new android.content.Intent(com.yunke.login.l0.B().provideContext(), com.yunke.login.OneKeyLoginCheckActivity);
            v2_2.addFlags(268435456);
            com.yunke.login.l0.B().provideContext().startActivity(v2_2);
            return;
        } else {
            p2.startActivity(new android.content.Intent(p2, com.yunke.login.OneKeyLoginCheckActivity));
            p2.overridePendingTransition(0, 0);
            return;
        }
    }

    private void P(int p1, String p2)
    {
        return;
    }

    public void finish()
    {
        super.finish();
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(com.yunke.login.R$color.bottom_menuq), 1);
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        com.yunke.common.utils.f.a();
        return;
    }

    public boolean onKeyDown(int p3, android.view.KeyEvent p4)
    {
        if ((p3 != 4) || (p4.getAction() != 0)) {
            return super.onKeyDown(p3, p4);
        } else {
            if ((System.currentTimeMillis() - this.b) <= 2000) {
                this.finish();
            } else {
                android.widget.Toast.makeText(this.getApplicationContext(), "再按一次退出程序", 0).show();
                this.b = System.currentTimeMillis();
            }
            return 1;
        }
    }

    protected void onStop()
    {
        super.onStop();
        com.yunke.common.utils.f.a();
        return;
    }

    protected void refresh()
    {
        if (com.yunke.login.m1.b() != null) {
            com.yunke.login.l0.B().loginOk(this);
            return;
        } else {
            this.J();
            return;
        }
    }

    protected int setContentId()
    {
        return com.yunke.login.R$layout.activity_one_key_check;
    }
}
