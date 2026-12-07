package com.yunke.aioutbound.view.setting.outbound;
public final class AxbCallSettingActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final synthetic int b;
    public boolean a;

    public AxbCallSettingActivity()
    {
        return;
    }

    public final void initData()
    {
        int v0_0 = this.getToolBarView();
        if (v0_0 != 0) {
            int v1_2 = this.getString(com.yunke.lib_common.R$string.outbound_assistant_transfer);
            v1_2.getClass();
            v0_0.setTitleText(v1_2);
        }
        int v0_2 = this.getToolBarView();
        if (v0_2 != 0) {
            v0_2.setMenuLayoutVisibility(8);
        }
        this.l();
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new zj(this, 0), 3, 0);
        return;
    }

    public final boolean isDefaultTitle()
    {
        return 1;
    }

    public final void l()
    {
        boolean v0_1 = com.yunke.lib_common.util.SharedManage.INSTANCE.getBoolean("key_call_proxy_axb", 0);
        android.widget.Switch v1_1 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("key_call_proxy_axb_phone", "");
        com.yunke.aioutbound.databinding.ActivityAxbCallSettingBinding v3_1 = ((com.yunke.aioutbound.databinding.ActivityAxbCallSettingBinding) this.viewBinding());
        if (v3_1 != null) {
            if (v1_1.length() == 0) {
                v1_1 = "--";
            }
            v3_1.tvPhoneNumber.setText(v1_1);
            v3_1.switchEnable.setEnabled((v0_1 ^ 1));
            v3_1.tvModify.setEnabled(v0_1);
            this.a = 1;
            v3_1.switchEnable.setChecked(v0_1);
            this.a = 0;
        }
        return;
    }

    public final void onResume()
    {
        super.onResume();
        this.l();
        return;
    }

    public final void setListener()
    {
        android.widget.TextView v0_4 = ((com.yunke.aioutbound.databinding.ActivityAxbCallSettingBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_5 = v0_4.switchEnable;
            if (v0_5 != null) {
                v0_5.setOnCheckedChangeListener(new xj(this, 0));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityAxbCallSettingBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvModify;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new i(this, 8));
            }
        }
        return;
    }
}
