package com.yunke.aioutbound.view.guide;
public final class GuideActivity extends com.yunke.module_base.view.activity.BaseAppCompatActivity {
    private int currPosition;
    private final java.util.ArrayList scriptList;
    private final java.util.ArrayList taskList;
    public String type;

    public GuideActivity()
    {
        this.type = "";
        this.scriptList = kotlin.collections.CollectionsKt.arrayListOf(new Integer[] {Integer.valueOf(ep3.ic_guide_script1), Integer.valueOf(ep3.ic_guide_script2), Integer.valueOf(ep3.ic_guide_script3), Integer.valueOf(ep3.ic_guide_script4)}));
        this.taskList = kotlin.collections.CollectionsKt.arrayListOf(new Integer[] {Integer.valueOf(ep3.ic_guide_task1)}));
        return;
    }

    public static synthetic kotlin.Unit h(com.yunke.aioutbound.view.guide.GuideActivity p0)
    {
        return com.yunke.aioutbound.view.guide.GuideActivity.setListener$lambda$0(p0);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.guide.GuideActivity p2)
    {
        p2.currPosition = (p2.currPosition + 1);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2.type, p2.getString(com.yunke.lib_common.R$string.how_to_create_ai_tasks))) {
            p2.setScript();
        } else {
            p2.setTask();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void setScript()
    {
        if (this.currPosition >= this.scriptList.size()) {
            ee.z(this.getContext(), "/App/MainActivity", 0, this.getContext());
            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_main_tab").postLiveData(Integer.valueOf(3));
            this.onBackPressed();
            return;
        } else {
            android.widget.ImageView v0_4 = ((com.yunke.aioutbound.databinding.ActivityGuideBinding) this.viewBinding());
            if (v0_4 != null) {
                android.widget.ImageView v0_5 = v0_4.ivImage;
                if (v0_5 != null) {
                    int v3_2 = this.scriptList.get(this.currPosition);
                    v3_2.getClass();
                    v0_5.setImageResource(((Number) v3_2).intValue());
                }
            }
            return;
        }
    }

    private final void setTask()
    {
        if (this.currPosition >= this.taskList.size()) {
            ee.z(this.getContext(), "/App/MainActivity", 0, this.getContext());
            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_main_tab").postLiveData(Integer.valueOf(2));
            this.onBackPressed();
            return;
        } else {
            android.widget.ImageView v0_4 = ((com.yunke.aioutbound.databinding.ActivityGuideBinding) this.viewBinding());
            if (v0_4 != null) {
                android.widget.ImageView v0_5 = v0_4.ivImage;
                if (v0_5 != null) {
                    int v3_2 = this.taskList.get(this.currPosition);
                    v3_2.getClass();
                    v0_5.setImageResource(((Number) v3_2).intValue());
                }
            }
            return;
        }
    }

    public void initData()
    {
        boolean v0_0 = this.getTAG();
        v0_0.getClass();
        qq0.r("GuideActivity initData type = ", this.type, v0_0);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.type, this.getString(com.yunke.lib_common.R$string.how_to_create_ai_tasks))) {
            this.setScript();
            return;
        } else {
            this.setTask();
            return;
        }
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public void setListener()
    {
        int v1_2;
        int v1_1 = ((com.yunke.aioutbound.databinding.ActivityGuideBinding) this.viewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.ivImage;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnClickListener(v1_2, new f(this, 27));
        return;
    }
}
