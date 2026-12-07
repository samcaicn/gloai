package com.yunke.aioutbound.view;
public final class TestActivity extends com.yunke.module_base.view.activity.BaseAppCompatActivity implements yc4 {
    public fj2 a;
    public lt2 b;

    public TestActivity()
    {
        return;
    }

    public final void d(int p7, String p8, boolean p9)
    {
        p8.getClass();
        int v7_2 = new StringBuilder("isFinal=");
        v7_2.append(p9);
        v7_2.append("     ");
        v7_2.append(p8);
        com.yunke.lib_common.util.LogUtil.i("SpeechToTextLog", v7_2.toString());
        if (p9) {
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, kotlinx.coroutines.Dispatchers.getMain(), 0, new kk4(this, 0), 2, 0);
        }
        return;
    }

    public final void e(com.yunke.lib_speech.bean.CodeEnum p1, String p2)
    {
        p1.getClass();
        com.yunke.lib_common.util.LogUtil.e("SpeechToTextLog", "onErrorResult()");
        return;
    }

    public final void initData()
    {
        fj2 v0_4 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
        v0_4.getClass();
        if ((!com.yunke.lib_http.account.AccountManage.INSTANCE.isTutuMode()) || (!gp4.h)) {
            try {
                fj2 v0_1 = v0_4.getSystemService("audio");
                v0_1.getClass();
                ((android.media.AudioManager) v0_1).setMicrophoneMute(0);
            } catch (fj2 v0_3) {
                v0_3.printStackTrace();
            }
        } else {
            com.yunke.lib_common.util.LogUtil.w("AudioSetting", "图图智控模式：通过 TCP 命令设置静音 mute=false");
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, kotlinx.coroutines.Dispatchers.getIO(), 0, new ni(0, 0), 2, 0);
        }
        this.b = new lt2();
        int v1_3 = this.getContext();
        lt2 v3_0 = this.b;
        v3_0.getClass();
        fj2 v0_9 = new fj2(v1_3, v3_0);
        this.a = v0_9;
        v0_9.j(1, 0);
        fj2 v0_10 = this.a;
        if (v0_10 != null) {
            v0_10.n(this);
        }
        return;
    }

    public final void setListener()
    {
        android.widget.TextView v0_4 = ((com.yunke.aioutbound.databinding.ActivityTestBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_11 = v0_4.tvCheck;
            if (v0_11 != null) {
                v0_11.setOnClickListener(new jk4(this, 0));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityTestBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvStart;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new jk4(this, 1));
            }
        }
        android.widget.TextView v0_6 = ((com.yunke.aioutbound.databinding.ActivityTestBinding) this.viewBinding());
        if (v0_6 != null) {
            android.widget.TextView v0_7 = v0_6.tvStop;
            if (v0_7 != null) {
                v0_7.setOnClickListener(new jk4(this, 2));
            }
        }
        android.widget.TextView v0_9 = ((com.yunke.aioutbound.databinding.ActivityTestBinding) this.viewBinding());
        if (v0_9 != null) {
            android.widget.TextView v0_10 = v0_9.tvDestroy;
            if (v0_10 != null) {
                v0_10.setOnClickListener(new jk4(this, 3));
            }
        }
        return;
    }
}
