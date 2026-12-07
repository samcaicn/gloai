package com.yunke.material;
public class LookPhotoActivity extends com.yunke.view.YunkeBaseActivity {
    private static final String e = "extra_current_position";
    private static final String f = "extra_look_photo";
    private androidx.viewpager.widget.ViewPager a;
    private com.yunke.material.LookPhotoActivity$b b;
    private java.util.ArrayList c;
    private int d;

    public LookPhotoActivity()
    {
        return;
    }

    protected void initView()
    {
        return;
    }

    protected void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        androidx.viewpager.widget.ViewPager v3_7 = this.getIntent();
        this.c = v3_7.getStringArrayListExtra("extra_look_photo");
        this.d = v3_7.getIntExtra("extra_current_position", 0);
        this.a = ((androidx.viewpager.widget.ViewPager) this.findViewById(com.yunke.helper.material.R$id.view_pager));
        androidx.viewpager.widget.ViewPager v3_6 = new com.yunke.material.LookPhotoActivity$b(this, this);
        this.b = v3_6;
        this.a.setAdapter(v3_6);
        this.b.a(this.c);
        this.a.setCurrentItem(this.d);
        this.a.setOnClickListener(new com.yunke.material.LookPhotoActivity$a(this));
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return com.yunke.helper.material.R$layout.activity_look_photo;
    }
}
