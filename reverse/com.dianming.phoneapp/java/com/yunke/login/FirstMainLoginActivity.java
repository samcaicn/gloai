package com.yunke.login;
public class FirstMainLoginActivity extends com.yunke.view.YunkeBaseActivity {

    public FirstMainLoginActivity()
    {
        return;
    }

    public static void J(android.app.Activity p2)
    {
        if (p2 == null) {
            android.content.Intent v2_2 = new android.content.Intent(com.yunke.login.l0.B().provideContext(), com.yunke.login.FirstMainLoginActivity);
            v2_2.addFlags(268435456);
            com.yunke.login.l0.B().provideContext().startActivity(v2_2);
            return;
        } else {
            p2.startActivity(new android.content.Intent(p2, com.yunke.login.FirstMainLoginActivity));
            p2.overridePendingTransition(0, 0);
            return;
        }
    }

    protected void initView()
    {
        return;
    }

    protected void onResume()
    {
        super.onResume();
        if (com.hjq.permissions.g0.j(this, new String[] {"android.permission.READ_PHONE_STATE"}))) {
            com.yunke.login.OneKeyLoginCheckActivity.O(this);
            this.finish();
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return com.yunke.login.R$layout.activity_frist_main;
    }
}
