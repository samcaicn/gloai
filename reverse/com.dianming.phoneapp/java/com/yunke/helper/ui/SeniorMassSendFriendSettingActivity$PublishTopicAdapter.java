package com.yunke.helper.ui;
 class SeniorMassSendFriendSettingActivity$PublishTopicAdapter extends android.widget.BaseAdapter {
    private final android.app.Activity a;
    private int b;
    java.util.ArrayList c;
    java.util.ArrayList d;
    private final android.graphics.BitmapFactory$Options e;
    final synthetic com.yunke.helper.ui.SeniorMassSendFriendSettingActivity f;

    public SeniorMassSendFriendSettingActivity$PublishTopicAdapter(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p1, android.app.Activity p2, int p3)
    {
        this.f = p1;
        this.b = p3;
        this.a = p2;
        this.c = new java.util.ArrayList();
        this.d = new java.util.ArrayList();
        android.graphics.BitmapFactory$Options v1_2 = new android.graphics.BitmapFactory$Options();
        this.e = v1_2;
        v1_2.inSampleSize = 4;
        v1_2.inPreferredConfig = android.graphics.Bitmap$Config.RGB_565;
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter p0, int p1, android.view.View p2)
    {
        if (p0.b != 0) {
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.R(p0.f).remove(p1);
            p0.d.remove(p1);
        } else {
            p0.c.remove(p1);
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.O(p0.f).remove(p1);
        }
        p0.notifyDataSetChanged();
        p0.c.size();
        return;
    }

    static bridge synthetic android.app.Activity b(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter p0)
    {
        return p0.a;
    }

    static bridge synthetic int c(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter p0)
    {
        return p0.b;
    }

    public void d(java.util.List p1, int p2)
    {
        this.b = p2;
        if (p2 != null) {
            this.d.clear();
            this.d.addAll(p1);
        } else {
            this.c.clear();
            this.c.addAll(p1);
        }
        this.notifyDataSetChanged();
        return;
    }

    public int getCount()
    {
        if (this.b != 0) {
            if (this.d.size() < 99) {
                return (this.d.size() + 1);
            } else {
                return this.d.size();
            }
        } else {
            if (this.c.size() < 99) {
                return (this.c.size() + 1);
            } else {
                return this.c.size();
            }
        }
    }

    public Object getItem(int p1)
    {
        return 0;
    }

    public long getItemId(int p3)
    {
        return ((long) p3);
    }

    public android.view.View getView(int p4, android.view.View p5, android.view.ViewGroup p6)
    {
        android.widget.RelativeLayout v5_3 = ((android.widget.RelativeLayout) android.view.LayoutInflater.from(p6.getContext()).inflate(2131559692, 0));
        android.widget.ImageView v6_2 = ((android.widget.ImageView) v5_3.findViewById(2131363766));
        com.bumptech.glide.request.i v0_2 = ((android.widget.ImageView) v5_3.findViewById(2131363534));
        v0_2.setOnClickListener(new com.yunke.helper.ui.h6(this, p4));
        if (this.b != 0) {
            if (p4 == this.d.size()) {
                v0_2.setVisibility(8);
                v6_2.setBackgroundResource(2131232270);
                v6_2.setOnClickListener(new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter$1(this));
                return v5_3;
            }
        } else {
            if (p4 == this.c.size()) {
                v0_2.setVisibility(8);
                v6_2.setBackgroundResource(2131232270);
                v6_2.setOnClickListener(new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter$1(this));
                return v5_3;
            }
        }
        java.util.ArrayList v2_1;
        v0_2.setVisibility(0);
        com.bumptech.glide.m v1_11 = com.bumptech.glide.b.I(this.f);
        if (this.b != 0) {
            v2_1 = this.d;
        } else {
            v2_1 = this.c;
        }
        v1_11.O(((com.luck.picture.lib.entity.LocalMedia) v2_1.get(p4)).getRealPath()).V0(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().x0(2131099811)).r(com.bumptech.glide.load.engine.j.a))).p1(v6_2);
        return v5_3;
    }
}
