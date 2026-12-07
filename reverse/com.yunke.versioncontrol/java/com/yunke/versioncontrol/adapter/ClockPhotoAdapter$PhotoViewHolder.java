package com.yunke.versioncontrol.adapter;
public class ClockPhotoAdapter$PhotoViewHolder extends androidx.recyclerview.widget.x0 {
    private final android.widget.ImageView iv_delete;
    private final android.widget.ImageView iv_photo;
    final synthetic com.yunke.versioncontrol.adapter.ClockPhotoAdapter this$0;

    public ClockPhotoAdapter$PhotoViewHolder(com.yunke.versioncontrol.adapter.ClockPhotoAdapter p2, android.view.View p3)
    {
        this.this$0 = p2;
        super(p3);
        super.iv_photo = ((android.widget.ImageView) p3.findViewById(2131231007));
        android.widget.ImageView v3_1 = ((android.widget.ImageView) p3.findViewById(2131231008));
        super.iv_delete = v3_1;
        if (p2.listener != null) {
            v3_1.setOnClickListener(new com.yunke.versioncontrol.adapter.b(super));
        }
        return;
    }

    public static synthetic void a(com.yunke.versioncontrol.adapter.ClockPhotoAdapter$PhotoViewHolder p0, android.view.View p1)
    {
        p0.lambda$new$0(p1);
        return;
    }

    public static synthetic android.widget.ImageView access$000(com.yunke.versioncontrol.adapter.ClockPhotoAdapter$PhotoViewHolder p0)
    {
        return p0.iv_delete;
    }

    public static synthetic android.widget.ImageView access$100(com.yunke.versioncontrol.adapter.ClockPhotoAdapter$PhotoViewHolder p0)
    {
        return p0.iv_photo;
    }

    private synthetic void lambda$new$0(android.view.View p3)
    {
        this.this$0.listener.OnItemDelClickListener(p3, this.getAdapterPosition());
        return;
    }
}
