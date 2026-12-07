package com.yunke.helper.wechatimageslicer;
public class SliceNinePieceOfPhotoActivity extends com.yunke.view.YunkeBaseActivity {
    private static final int A = 3;
    private static final int B = 4;
    private static final String C = "";
    private static final java.io.File D = None;
    private static final int u = 0;
    private static final int v = 1;
    private static final int w = 2;
    private static final int x = 0;
    private static final int y = 1;
    private static final int z = 2;
    private com.yunke.helper.wechatimageslicer.slicer.d$a a;
    private com.yunke.helper.wechatimageslicer.slicer.d b;
    private com.yunke.helper.wechatimageslicer.slicer.d c;
    private com.yunke.helper.wechatimageslicer.slicer.d d;
    private com.yunke.helper.wechatimageslicer.slicer.d e;
    private com.yunke.helper.wechatimageslicer.slicer.d f;
    private com.yunke.helper.wechatimageslicer.slicer.d g;
    private java.util.List h;
    private java.util.List i;
    private java.util.List j;
    private java.util.List k;
    private java.util.List l;
    private java.util.List m;
    private java.util.List n;
    private android.view.View o;
    private android.view.View p;
    private android.widget.TextView q;
    private com.yunke.view.TitlebarUI r;
    private java.util.ArrayList s;
    private android.widget.Toast t;

    static SliceNinePieceOfPhotoActivity()
    {
        String v0_1 = new StringBuilder();
        v0_1.append(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES).getPath());
        v0_1.append(java.io.File.separator);
        v0_1.append(com.yunke.common.b.b());
        String v0_2 = v0_1.toString();
        com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.C = v0_2;
        com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.D = new java.io.File(v0_2, "crop_temp");
        return;
    }

    public SliceNinePieceOfPhotoActivity()
    {
        this.a = new com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity$a(this);
        this.b = new com.yunke.helper.wechatimageslicer.slicer.f();
        this.c = new com.yunke.helper.wechatimageslicer.slicer.i();
        this.d = new com.yunke.helper.wechatimageslicer.slicer.h();
        this.e = new com.yunke.helper.wechatimageslicer.slicer.e();
        this.f = new com.yunke.helper.wechatimageslicer.slicer.g();
        this.g = this.b;
        this.i = new java.util.ArrayList();
        this.j = new java.util.ArrayList();
        this.k = new java.util.ArrayList();
        this.l = new java.util.ArrayList();
        this.m = new java.util.ArrayList();
        this.n = this.i;
        return;
    }

    public static synthetic void J(com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity p1, Throwable p2)
    {
        p1.getClass();
        android.widget.Toast.makeText(p1, "导出失败", 0).show();
        p1.o.setVisibility(8);
        p1.p.setVisibility(8);
        return;
    }

    public static synthetic void K(com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity p6, java.io.File p7)
    {
        p6.getClass();
        int v0_3 = new java.io.File(com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.C);
        if (!v0_3.exists()) {
            v0_3.mkdirs();
        }
        int v0_2 = (p6.h.size() - 1);
        while (v0_2 >= 0) {
            try {
                java.util.ArrayList v2_1 = new StringBuilder();
                v2_1.append(System.currentTimeMillis());
                v2_1.append(".jpg");
                String v1_2 = new java.io.File(p7, v2_1.toString());
                v1_2.getPath();
                java.util.ArrayList v2_4 = new java.io.FileOutputStream(v1_2);
                ((android.graphics.Bitmap) p6.h.get(v0_2)).compress(android.graphics.Bitmap$CompressFormat.JPEG, 100, v2_4);
                v2_4.close();
                p6.s.add(v1_2);
                com.yunke.common.utils.m.D(p6, v1_2.getAbsolutePath());
            } catch (Exception) {
            }
            v0_2--;
        }
        return;
    }

    public static synthetic void L(com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity p2, java.io.File p3, Void p4)
    {
        p2.getClass();
        android.widget.Toast.makeText(p2, "导出成功", 0).show();
        p2.o.setVisibility(8);
        p2.p.setVisibility(0);
        android.widget.TextView v2_1 = p2.q;
        StringBuilder v4_2 = new StringBuilder();
        v4_2.append("<font color=\"#868686\">切片已保存在</font><font color=\"#33a24e\">");
        v4_2.append(p3.getAbsolutePath());
        v4_2.append("</font><font color=\"#868686\">，点击分享到朋友圈</font>");
        v2_1.setText(android.text.Html.fromHtml(v4_2.toString()));
        return;
    }

    static bridge synthetic com.yunke.helper.wechatimageslicer.slicer.d M(com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity p0)
    {
        return p0.g;
    }

    static bridge synthetic java.util.List N(com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity p0)
    {
        return p0.n;
    }

    static bridge synthetic java.util.List O(com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic java.util.List P(com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity p0)
    {
        return p0.i;
    }

    static bridge synthetic android.view.View Q(com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity p0)
    {
        return p0.o;
    }

    static bridge synthetic android.view.View R(com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity p0)
    {
        return p0.p;
    }

    static bridge synthetic void S(com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity p0, java.util.List p1)
    {
        p0.h = p1;
        return;
    }

    private void T()
    {
        this.i.add(((android.widget.ImageView) this.findViewById(2131363585)));
        this.i.add(((android.widget.ImageView) this.findViewById(2131363586)));
        this.i.add(((android.widget.ImageView) this.findViewById(2131363587)));
        this.i.add(((android.widget.ImageView) this.findViewById(2131363588)));
        this.i.add(((android.widget.ImageView) this.findViewById(2131363589)));
        this.i.add(((android.widget.ImageView) this.findViewById(2131363590)));
        this.i.add(((android.widget.ImageView) this.findViewById(2131363591)));
        this.i.add(((android.widget.ImageView) this.findViewById(2131363592)));
        this.i.add(((android.widget.ImageView) this.findViewById(2131363593)));
        this.j.add(((android.widget.ImageView) this.i.get(0)));
        this.j.add(((android.widget.ImageView) this.i.get(1)));
        this.k.add(((android.widget.ImageView) this.i.get(0)));
        this.k.add(((android.widget.ImageView) this.i.get(1)));
        this.k.add(((android.widget.ImageView) this.i.get(2)));
        this.l.add(((android.widget.ImageView) this.i.get(0)));
        this.l.add(((android.widget.ImageView) this.i.get(1)));
        this.l.add(((android.widget.ImageView) this.i.get(3)));
        this.l.add(((android.widget.ImageView) this.i.get(4)));
        this.m.add(((android.widget.ImageView) this.i.get(0)));
        this.m.add(((android.widget.ImageView) this.i.get(1)));
        this.m.add(((android.widget.ImageView) this.i.get(2)));
        this.m.add(((android.widget.ImageView) this.i.get(3)));
        this.m.add(((android.widget.ImageView) this.i.get(4)));
        this.m.add(((android.widget.ImageView) this.i.get(5)));
        return;
    }

    private void U(String p3)
    {
        android.widget.Toast v0 = this.t;
        if (v0 != null) {
            v0.setText(p3);
            this.t.setDuration(0);
        } else {
            this.t = android.widget.Toast.makeText(this, p3, 0);
        }
        this.t.show();
        return;
    }

    public void choose(android.view.View p1)
    {
        p1.showContextMenu();
        return;
    }

    protected void initView()
    {
        this.registerForContextMenu(this.findViewById(2131362000));
        this.o = this.findViewById(2131363887);
        this.p = this.findViewById(2131363889);
        this.q = ((android.widget.TextView) this.findViewById(2131365790));
        java.io.File v0_8 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.r = v0_8;
        v0_8.a(this, "九宫格切图");
        this.r.setRightText("视频教程");
        this.r.setRightColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.r.setTitleClickListener(new com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity$b(this));
        this.T();
        java.io.File v0_13 = new java.io.File(com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.C);
        if (!v0_13.exists()) {
            v0_13.mkdirs();
        }
        return;
    }

    protected void onActivityResult(int p4, int p5, android.content.Intent p6)
    {
        super.onActivityResult(p4, p5, p6);
        if (p5 == -1) {
            if (p4 != null) {
                if (p4 == 69) {
                    try {
                        int v6_12 = com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.D;
                        android.widget.Toast v4_1 = new java.io.FileInputStream(v6_12);
                        int v1_0 = android.graphics.BitmapFactory.decodeStream(v4_1);
                        v4_1.close();
                        v6_12.delete();
                        this.g.m(v1_0).l(this.a).n();
                        this.o.setVisibility(0);
                        return;
                    } catch (Exception) {
                        android.widget.Toast.makeText(this, "无法读取图片", 0).show();
                        this.o.setVisibility(8);
                    }
                }
            } else {
                android.widget.Toast v4_8 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p6);
                if ((v4_8 != null) && (v4_8.size() > 0)) {
                    android.widget.Toast v4_12 = com.yunke.common.utils.z.b(this, ((com.luck.picture.lib.entity.LocalMedia) v4_8.get(0)).getPath());
                    int v6_5 = android.net.Uri.fromFile(new java.io.File(v4_12));
                    try {
                        android.widget.Toast v4_13 = android.graphics.BitmapFactory.decodeFile(v4_12);
                        int v1_1 = v4_13.getHeight();
                        int v2 = v4_13.getWidth();
                        v4_13.recycle();
                        android.widget.Toast v4_14 = com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.D;
                        v4_14.delete();
                        android.widget.Toast v4_17 = com.yalantis.ucrop.b.i(v6_5, android.net.Uri.fromFile(v4_14)).v(((float) this.g.h()), ((float) this.g.i()));
                        int v5_7 = this.g.d(v2, v1_1);
                        v4_17.w(v5_7, this.g.e(v2, v1_1)).n(this);
                        return;
                    } catch (Exception) {
                        android.widget.Toast.makeText(this, v5_7, 0).show();
                        return;
                    }
                }
            }
        }
        return;
    }

    public boolean onContextItemSelected(android.view.MenuItem p4)
    {
        java.util.List v4_1 = p4.getItemId();
        if (v4_1 == null) {
            this.g = this.c;
            this.n = this.j;
        } else {
            if (v4_1 == 1) {
                this.g = this.d;
                this.n = this.k;
            } else {
                if (v4_1 == 2) {
                    this.g = this.e;
                    this.n = this.l;
                } else {
                    if (v4_1 == 3) {
                        this.g = this.f;
                        this.n = this.m;
                    } else {
                        if (v4_1 == 4) {
                            this.g = this.b;
                            this.n = this.i;
                        } else {
                            return 0;
                        }
                    }
                }
            }
        }
        com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})).s(new com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity$c(this));
        return 1;
    }

    public void onCreateContextMenu(android.view.ContextMenu p2, android.view.View p3, android.view.ContextMenu$ContextMenuInfo p4)
    {
        p2.setHeaderTitle("选择切图类型");
        p2.add(0, 0, 0, "二图");
        p2.add(0, 1, 0, "三图");
        p2.add(0, 2, 0, "四图");
        p2.add(0, 3, 0, "六图");
        p2.add(0, 4, 0, "九图");
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        return;
    }

    protected void refresh()
    {
        return;
    }

    public void save(android.view.View p3)
    {
        if (this.h != null) {
            com.yunke.common.thread.c$c v3_2 = this.s;
            if (v3_2 != null) {
                v3_2.clear();
            } else {
                this.s = new java.util.ArrayList();
            }
            com.yunke.common.thread.c$c v3_1 = new java.io.File(com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.C);
            if (!v3_1.exists()) {
                v3_1.mkdirs();
            }
            this.o.setVisibility(0);
            com.yunke.helper.w0.a().c(new com.yunke.helper.wechatimageslicer.a(this, v3_1)).c(new com.yunke.helper.wechatimageslicer.b(this, v3_1)).b(new com.yunke.helper.wechatimageslicer.c(this));
            return;
        } else {
            this.U("请先选择图片");
            return;
        }
    }

    protected int setContentId()
    {
        return 2131558665;
    }

    public void shareSlices(android.view.View p3)
    {
        android.graphics.Bitmap v3_0 = this.h;
        if ((v3_0 != null) && (v3_0.size() > 0)) {
            android.graphics.Bitmap v3_8 = this.s;
            if ((v3_8 != null) && (v3_8.size() > 0)) {
                com.yunke.helper.vip.d v0_0 = 0;
                while (v0_0 < this.s.size()) {
                    com.yunke.common.utils.m.D(this, ((java.io.File) this.s.get(v0_0)).getAbsolutePath());
                    v0_0++;
                }
                if (!com.yunke.helper.util.g.b(this)) {
                    com.yunke.helper.vip.d.b(this).e(this, ((android.graphics.Bitmap) this.h.get(0)), this.s.size());
                } else {
                    if (com.yunke.helper.task.m4.G4(this, this.s.size(), 1)) {
                        this.finish();
                        return;
                    }
                }
            }
        }
        return;
    }
}
