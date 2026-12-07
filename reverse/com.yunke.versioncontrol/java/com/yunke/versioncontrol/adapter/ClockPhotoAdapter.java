package com.yunke.versioncontrol.adapter;
public class ClockPhotoAdapter extends androidx.recyclerview.widget.S {
    public com.yunke.versioncontrol.adapter.ClockPhotoAdapter$OnItemClickListener listener;
    private final android.content.Context mContext;
    private final java.util.List photoPaths;
    public int size;
    private final int type;

    public ClockPhotoAdapter(android.content.Context p2, java.util.List p3, int p4)
    {
        this.size = 0;
        this.photoPaths = p3;
        this.mContext = p2;
        this.type = p4;
        return;
    }

    public static synthetic void a(com.yunke.versioncontrol.adapter.ClockPhotoAdapter p0, String p1, int p2, android.view.View p3)
    {
        p0.lambda$onBindViewHolder$0(p1, p2, p3);
        return;
    }

    public static synthetic java.util.List access$200(com.yunke.versioncontrol.adapter.ClockPhotoAdapter p0)
    {
        return p0.photoPaths;
    }

    private synthetic void lambda$onBindViewHolder$0(String p2, int p3, android.view.View p4)
    {
        if (!p2.equals("add")) {
            com.luck.picture.lib.basic.PictureSelectionModel v2_13 = new android.os.Bundle();
            v2_13.putStringArrayList("data", ((java.util.ArrayList) this.photoPaths));
            v2_13.putInt("index", p3);
            v2_13.putInt("type", this.type);
            com.yunke.versioncontrol.adapter.ClockPhotoAdapter$1 v3_3 = new android.content.Intent(com.yunke.versioncontrol.utils.UIUtils.getContext(), com.yunke.versioncontrol.activity.ClockImageActivity);
            v3_3.putExtras(v2_13);
            v3_3.setFlags(268435456);
            com.yunke.versioncontrol.utils.UIUtils.getContext().startActivity(v3_3);
            return;
        } else {
            com.luck.picture.lib.basic.PictureSelectionModel v2_6 = (this.photoPaths.size() - 1);
            this.size = v2_6;
            if (v2_6 < 9) {
                com.luck.picture.lib.basic.PictureSelector.create(this.mContext).openGallery(com.luck.picture.lib.config.SelectMimeType.ofImage()).setImageEngine(com.yunke.versioncontrol.utils.GlideEngine.createGlideEngine()).setMaxSelectNum((9 - this.size)).setRequestedOrientation(1).forResult(new com.yunke.versioncontrol.adapter.ClockPhotoAdapter$1(this));
                return;
            } else {
                com.luck.picture.lib.basic.PictureSelectionModel v2_15 = this.mContext;
                android.widget.Toast.makeText(v2_15, v2_15.getString(2131755317), 1).show();
                return;
            }
        }
    }

    public int getItemCount()
    {
        return this.photoPaths.size();
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.x0 p1, int p2)
    {
        this.onBindViewHolder(((com.yunke.versioncontrol.adapter.ClockPhotoAdapter$PhotoViewHolder) p1), p2);
        return;
    }

    public void onBindViewHolder(com.yunke.versioncontrol.adapter.ClockPhotoAdapter$PhotoViewHolder p5, int p6)
    {
        String v0_2 = ((String) this.photoPaths.get(p6));
        if (!android.text.TextUtils.isEmpty(v0_2)) {
            if (!v0_2.equals("add")) {
                if (this.type != 2) {
                    com.yunke.versioncontrol.adapter.ClockPhotoAdapter$PhotoViewHolder.access$000(p5).setVisibility(8);
                } else {
                    com.yunke.versioncontrol.adapter.ClockPhotoAdapter$PhotoViewHolder.access$000(p5).setVisibility(0);
                }
                com.bumptech.glide.Glide.with(this.mContext).load(v0_2).apply(com.bumptech.glide.request.RequestOptions.bitmapTransform(new com.bumptech.glide.load.resource.bitmap.RoundedCorners(12))).into(com.yunke.versioncontrol.adapter.ClockPhotoAdapter$PhotoViewHolder.access$100(p5));
            } else {
                com.yunke.versioncontrol.adapter.ClockPhotoAdapter$PhotoViewHolder.access$000(p5).setVisibility(8);
                if (this.type != 2) {
                    com.yunke.versioncontrol.adapter.ClockPhotoAdapter$PhotoViewHolder.access$100(p5).setImageDrawable(E.a.b(this.mContext, 2131558414));
                } else {
                    com.yunke.versioncontrol.adapter.ClockPhotoAdapter$PhotoViewHolder.access$100(p5).setImageDrawable(E.a.b(this.mContext, 2131558408));
                }
            }
        }
        com.yunke.versioncontrol.adapter.ClockPhotoAdapter$PhotoViewHolder.access$100(p5).setOnClickListener(new com.yunke.versioncontrol.adapter.a(this, v0_2, p6));
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.x0 onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.onCreateViewHolder(p1, p2);
    }

    public com.yunke.versioncontrol.adapter.ClockPhotoAdapter$PhotoViewHolder onCreateViewHolder(android.view.ViewGroup p4, int p5)
    {
        return new com.yunke.versioncontrol.adapter.ClockPhotoAdapter$PhotoViewHolder(this, android.view.LayoutInflater.from(this.mContext).inflate(2131427391, p4, 0));
    }

    public void setListener(com.yunke.versioncontrol.adapter.ClockPhotoAdapter$OnItemClickListener p1)
    {
        this.listener = p1;
        return;
    }
}
