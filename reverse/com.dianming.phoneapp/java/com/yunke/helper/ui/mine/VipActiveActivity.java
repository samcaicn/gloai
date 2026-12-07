package com.yunke.helper.ui.mine;
public class VipActiveActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {

    public VipActiveActivity()
    {
        return;
    }

    public static void J(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.mine.VipActiveActivity));
        return;
    }

    protected void initView()
    {
        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "会员激活");
        this.findViewById(2131361952).setOnClickListener(this);
        this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.helper.ui.mine.VipActiveActivity$1(this));
        return;
    }

    public void onClick(android.view.View p3)
    {
        if (p3.getId() == 2131361952) {
            String v3_2 = ((android.widget.EditText) this.findViewById(2131363047)).getText().toString();
            if (android.text.TextUtils.isEmpty(v3_2)) {
                com.yunke.common.utils.t.b(this, "请输入激活码");
                return;
            } else {
                com.yunke.common.net.d.with().d1(new com.yunke.common.net.request.SimpleBody().id(v3_2)).enqueue(new com.yunke.helper.ui.mine.VipActiveActivity$2(this));
                return;
            }
        } else {
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558694;
    }
}
