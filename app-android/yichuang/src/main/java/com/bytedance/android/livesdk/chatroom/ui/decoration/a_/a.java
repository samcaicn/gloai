package com.bytedance.android.livesdk.chatroom.ui.decoration.a_;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.model.RoomDecorationList;
import com.bytedance.android.livesdk.chatroom.viewmodule.AnchorStickerWrapperWidget;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RoomDecorationListAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends RecyclerView.Adapter<AbstractC0072a<RoomDecoration>> {
    private List<RoomDecoration> a;
    private int b;
    private int c;
    private b d;
    private View.OnClickListener e;

    /* compiled from: RoomDecorationListAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    interface b {
        void a(RoomDecoration roomDecoration);
    }

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((AbstractC0072a<RoomDecoration>) ZeusTransformUtils.preCheckCast(viewHolder, AbstractC0072a.class, "com.byted.broadcast.lite"), i);
    }

    public a(RoomDecorationList roomDecorationList, b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        this.a = new ArrayList();
        this.b = -1;
        this.c = -1;
        this.e = new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.b.a.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view.getTag() == null || a.this.d == null) {
                    return;
                }
                RoomDecoration roomDecoration = (RoomDecoration) ZeusTransformUtils.preCheckCast(view.getTag(), RoomDecoration.class, "com.byted.broadcast.lite");
                if (roomDecoration.getId() == AnchorStickerWrapperWidget.j() || roomDecoration.getId() == AnchorStickerWrapperWidget.i()) {
                    return;
                }
                a.this.d.a(roomDecoration);
            }
        };
        b(roomDecorationList);
        this.d = bVar2;
    }

    public void a(RoomDecorationList roomDecorationList) {
        this.a.clear();
        b(roomDecorationList);
        notifyDataSetChanged();
    }

    private void b(RoomDecorationList roomDecorationList) {
        if (roomDecorationList == null) {
            return;
        }
        if (roomDecorationList.b() != null && roomDecorationList.b().size() > 0) {
            this.a.add(null);
            this.a.addAll(roomDecorationList.b());
            this.b = (this.a.size() - roomDecorationList.b().size()) - 1;
        }
        if (roomDecorationList.a() == null || roomDecorationList.a().size() <= 0) {
            return;
        }
        this.a.add(null);
        this.a.addAll(roomDecorationList.a());
        this.c = (this.a.size() - roomDecorationList.a().size()) - 1;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC0072a<RoomDecoration> onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new d(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_header_decoration_text_vcd, "layout", "ttlive_header_decoration_text_vcd"), viewGroup, false, "com.byted.broadcast.lite"));
        }
        if (i == 2) {
            return new c(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_header_decoration_vcd, "layout", "ttlive_header_decoration_vcd"), viewGroup, false, "com.byted.broadcast.lite"));
        }
        if (i == 3) {
            return new e(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_decoration_text_vcd, "layout", "ttlive_decoration_text_vcd"), viewGroup, false, "com.byted.broadcast.lite"), this.e);
        }
        if (i != 4) {
            return null;
        }
        return new f(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_decoration_vcd, "layout", "ttlive_decoration_vcd"), viewGroup, false, "com.byted.broadcast.lite"), this.e);
    }

    public void a(AbstractC0072a<RoomDecoration> abstractC0072a, int i) {
        abstractC0072a.a(this.a.get(i));
    }

    public int getItemCount() {
        return this.a.size();
    }

    public int getItemViewType(int i) {
        int i2 = this.b;
        if (i == i2) {
            return 1;
        }
        if (i <= i2 || i >= this.c) {
            return i == this.c ? 2 : 4;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoomDecorationListAdapter.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class AbstractC0072a<T> extends RecyclerView.ViewHolder {
        public abstract void a(T t);

        AbstractC0072a(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RoomDecorationListAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class c extends AbstractC0072a<RoomDecoration> {
        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(RoomDecoration roomDecoration) {
        }

        @Override // com.bytedance.android.livesdk.chatroom.ui.decoration.a_.a.AbstractC0072a
        public /* synthetic */ void a(RoomDecoration roomDecoration) {
            a2((RoomDecoration) ZeusTransformUtils.preCheckCast(roomDecoration, RoomDecoration.class, "com.byted.broadcast.lite"));
        }

        c(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RoomDecorationListAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class d extends AbstractC0072a<RoomDecoration> {
        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(RoomDecoration roomDecoration) {
        }

        @Override // com.bytedance.android.livesdk.chatroom.ui.decoration.a_.a.AbstractC0072a
        public /* synthetic */ void a(RoomDecoration roomDecoration) {
            a2((RoomDecoration) ZeusTransformUtils.preCheckCast(roomDecoration, RoomDecoration.class, "com.byted.broadcast.lite"));
        }

        d(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RoomDecorationListAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class f extends AbstractC0072a<RoomDecoration> {
        ImageView a;
        View.OnClickListener b;

        @Override // com.bytedance.android.livesdk.chatroom.ui.decoration.a_.a.AbstractC0072a
        public /* synthetic */ void a(RoomDecoration roomDecoration) {
            a2((RoomDecoration) ZeusTransformUtils.preCheckCast(roomDecoration, RoomDecoration.class, "com.byted.broadcast.lite"));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(View view, View.OnClickListener onClickListener) {
            super(view);
            View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
            this.a = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.decoration_image, "id", "decoration_image")), ImageView.class, "com.byted.broadcast.lite");
            this.b = onClickListener2;
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(RoomDecoration roomDecoration) {
            if (roomDecoration == null) {
                return;
            }
            this.itemView.setTag(roomDecoration);
            if (roomDecoration.getImage() != null && roomDecoration.getImage().getUrls() != null && roomDecoration.getImage().getUrls().size() > 0) {
                TTLiveSDKContext.getHostService().k().loadFirstAvailableImageBitmap(roomDecoration.getImage(), new IHostFrescoHelper.GetBitmapCallBack() { // from class: com.bytedance.android.livesdk.chatroom.ui.b.a.a.f.1
                    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                    public void fail(IHostFrescoHelper.BitmapDataSource bitmapDataSource) {
                    }

                    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                    public void onNewResultImpl(Bitmap bitmap) {
                        if (bitmap == null) {
                            return;
                        }
                        glide.this.a.setImageBitmap(bitmap.copy(Bitmap.Config.ARGB_8888, false));
                        glide.this.itemView.setOnClickListener(glide.this.b);
                    }
                });
            }
            this.a.setAlpha((roomDecoration.getId() > AnchorStickerWrapperWidget.j() ? 1 : (roomDecoration.getId() == AnchorStickerWrapperWidget.j() ? 0 : -1)) == 0 ? 0.3f : 1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RoomDecorationListAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class e extends AbstractC0072a<RoomDecoration> {
        ImageView a;
        View.OnClickListener b;

        @Override // com.bytedance.android.livesdk.chatroom.ui.decoration.a_.a.AbstractC0072a
        public /* synthetic */ void a(RoomDecoration roomDecoration) {
            a2((RoomDecoration) ZeusTransformUtils.preCheckCast(roomDecoration, RoomDecoration.class, "com.byted.broadcast.lite"));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(View view, View.OnClickListener onClickListener) {
            super(view);
            View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
            this.a = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.decoration_text_image, "id", "decoration_text_image")), ImageView.class, "com.byted.broadcast.lite");
            this.b = onClickListener2;
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(RoomDecoration roomDecoration) {
            if (roomDecoration == null) {
                return;
            }
            this.itemView.setTag(roomDecoration);
            if (roomDecoration.getImage() != null && roomDecoration.getImage().getUrls() != null && roomDecoration.getImage().getUrls().size() > 0) {
                TTLiveSDKContext.getHostService().k().loadFirstAvailableImageBitmap(roomDecoration.getImage(), new IHostFrescoHelper.GetBitmapCallBack() { // from class: com.bytedance.android.livesdk.chatroom.ui.b.a.a.e.1
                    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                    public void fail(IHostFrescoHelper.BitmapDataSource bitmapDataSource) {
                    }

                    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                    public void onNewResultImpl(Bitmap bitmap) {
                        if (bitmap == null) {
                            return;
                        }
                        e.this.a.setImageBitmap(bitmap.copy(Bitmap.Config.ARGB_8888, false));
                        e.this.itemView.setOnClickListener(e.this.b);
                    }
                });
            }
            this.a.setAlpha((roomDecoration.getId() > AnchorStickerWrapperWidget.i() ? 1 : (roomDecoration.getId() == AnchorStickerWrapperWidget.i() ? 0 : -1)) == 0 ? 0.3f : 1.0f);
        }
    }
}
