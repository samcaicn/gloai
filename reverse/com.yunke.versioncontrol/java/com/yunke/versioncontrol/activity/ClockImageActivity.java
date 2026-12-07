package com.yunke.versioncontrol.activity;
public class ClockImageActivity extends androidx.appcompat.app.AppCompatActivity implements android.view.View$OnClickListener {
    private int index;
    private boolean isDelete;
    private com.yunke.versioncontrol.adapter.ClockImagerViewPagerAdapter mAdapter;
    private java.util.List photoList;
    private android.widget.TextView tv_delete;
    private android.widget.TextView tv_position;
    private int type;
    private final java.util.ArrayList vpData;
    private androidx.viewpager.widget.ViewPager vp_clock;

    public ClockImageActivity()
    {
        this.vpData = new java.util.ArrayList();
        this.index = 0;
        this.type = 0;
        this.photoList = new java.util.ArrayList();
        this.isDelete = 0;
        return;
    }

    public static synthetic java.util.ArrayList access$000(com.yunke.versioncontrol.activity.ClockImageActivity p0)
    {
        return p0.vpData;
    }

    public static synthetic android.widget.TextView access$100(com.yunke.versioncontrol.activity.ClockImageActivity p0)
    {
        return p0.tv_position;
    }

    public static synthetic void d(com.yunke.versioncontrol.activity.ClockImageActivity p0)
    {
        p0.lambda$setListener$0();
        return;
    }

    private void initViewPager()
    {
        java.util.ArrayList v0_1 = new com.yunke.versioncontrol.adapter.ClockImagerViewPagerAdapter(this);
        this.mAdapter = v0_1;
        this.vp_clock.setAdapter(v0_1);
        java.util.ArrayList v0_3 = this.vp_clock;
        com.yunke.versioncontrol.activity.ClockImageActivity$1 v1_2 = new com.yunke.versioncontrol.activity.ClockImageActivity$1(this);
        if (v0_3.R == null) {
            v0_3.R = new java.util.ArrayList();
        }
        v0_3.R.add(v1_2);
        return;
    }

    private synthetic void lambda$setListener$0()
    {
        if (this.photoList != null) {
            android.content.Intent v0_2 = new android.content.Intent();
            int v1_2 = new android.os.Bundle();
            v1_2.putStringArrayList("data", ((java.util.ArrayList) this.photoList));
            v0_2.putExtras(v1_2);
            this.setResult(-1, v0_2);
        }
        this.finish();
        return;
    }

    public void initData()
    {
        android.widget.TextView v0_0 = 0;
        while (v0_0 < this.photoList.size()) {
            if ((!android.text.TextUtils.isEmpty(((CharSequence) this.photoList.get(v0_0)))) && (!((String) this.photoList.get(v0_0)).equals("add"))) {
                android.widget.ImageView v1_15 = new android.widget.ImageView(this);
                v1_15.setScaleType(android.widget.ImageView$ScaleType.CENTER);
                com.bumptech.glide.Glide.with(this).load(((String) this.photoList.get(v0_0))).into(v1_15);
                this.vpData.add(v1_15);
            }
            v0_0++;
        }
        this.mAdapter.updateView(this.vpData);
        android.widget.TextView v0_3 = this.index;
        if (v0_3 > null) {
            this.vp_clock.setCurrentItem(v0_3);
        }
        android.widget.TextView v0_1 = this.tv_position;
        android.widget.ImageView v1_3 = new StringBuilder();
        v1_3.append((this.index + 1));
        v1_3.append("/");
        v1_3.append(this.vpData.size());
        v0_1.setText(v1_3.toString());
        return;
    }

    public void onClick(android.view.View p4)
    {
        if (p4.getId() == 2131231298) {
            this.isDelete = 1;
            this.vpData.remove(this.vp_clock.getCurrentItem());
            this.photoList.remove(this.vp_clock.getCurrentItem());
            this.mAdapter.updateView(this.vpData);
            int v0_2 = this.tv_position;
            java.util.ArrayList v1_4 = new StringBuilder();
            v1_4.append((this.vp_clock.getCurrentItem() + 1));
            v1_4.append("/");
            v1_4.append(this.vpData.size());
            v0_2.setText(v1_4.toString());
            android.widget.Toast.makeText(this, this.getString(2131755084), 0).show();
            if (this.vpData.size() == 0) {
                android.content.Intent v4_13 = new android.content.Intent();
                int v0_6 = new android.os.Bundle();
                v0_6.putStringArrayList("data", ((java.util.ArrayList) this.photoList));
                v4_13.putExtras(v0_6);
                this.setResult(-1, v4_13);
                this.finish();
            }
        }
        return;
    }

    public void onCreate(android.os.Bundle p4)
    {
        super.onCreate(p4);
        android.widget.TextView v4_13 = this.getIntent().getExtras();
        this.index = v4_13.getInt("index", 0);
        this.type = v4_13.getInt("type", 0);
        this.photoList = v4_13.getStringArrayList("data");
        this.setContentView(2131427357);
        this.vp_clock = ((androidx.viewpager.widget.ViewPager) this.findViewById(2131231364));
        android.widget.TextView v4_9 = ((android.widget.TextView) this.findViewById(2131231298));
        this.tv_delete = v4_9;
        if (this.type != 1) {
            v4_9.setVisibility(8);
        } else {
            v4_9.setVisibility(0);
        }
        this.tv_position = ((android.widget.TextView) this.findViewById(2131231323));
        this.initViewPager();
        this.setListener();
        this.initData();
        return;
    }

    public boolean onKeyDown(int p3, android.view.KeyEvent p4)
    {
        if (p3 == 4) {
            if (this.isDelete) {
                android.content.Intent v3_4 = new android.content.Intent();
                int v4_3 = new android.os.Bundle();
                v4_3.putStringArrayList("data", ((java.util.ArrayList) this.photoList));
                v3_4.putExtras(v4_3);
                this.setResult(-1, v3_4);
            }
            this.finish();
        }
        return 0;
    }

    public void setListener()
    {
        this.vp_clock.setOnClickListener(this);
        this.tv_delete.setOnClickListener(this);
        this.mAdapter.setListener(new com.yunke.versioncontrol.activity.d(this));
        return;
    }
}
