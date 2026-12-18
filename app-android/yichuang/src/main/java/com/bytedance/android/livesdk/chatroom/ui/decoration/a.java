package com.bytedance.android.livesdk.chatroom.ui.decoration;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.arch.core.util.Function;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.AnchorStickerWrapperWidget;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.List;

/* compiled from: RoomDecorationListAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends RecyclerView.Adapter<AbstractC0071a<RoomDecoration>> {
    private List<RoomDecoration> a;
    private int b;
    private Function<RoomDecoration, Void> c;
    private View.OnClickListener d;

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((AbstractC0071a<RoomDecoration>) ZeusTransformUtils.preCheckCast(viewHolder, AbstractC0071a.class, "com.byted.broadcast.lite"), i);
    }

    public a(int i, Function<RoomDecoration, Void> function) {
        Function<RoomDecoration, Void> function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        this.a = Collections.emptyList();
        this.d = new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.b.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view.getTag() == null || a.this.c == null) {
                    return;
                }
                a.this.c.apply((RoomDecoration) ZeusTransformUtils.preCheckCast(view.getTag(), RoomDecoration.class, "com.byted.broadcast.lite"));
            }
        };
        this.b = i;
        this.c = function2;
    }

    public void a(List<RoomDecoration> list) {
        this.a = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        notifyDataSetChanged();
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC0071a<RoomDecoration> onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new b(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_decoration_text_vcd, "layout", "ttlive_decoration_text_vcd"), viewGroup, false, "com.byted.broadcast.lite"), this.d);
        }
        if (i == 1) {
            return new c(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_decoration_vcd, "layout", "ttlive_decoration_vcd"), viewGroup, false, "com.byted.broadcast.lite"), this.d);
        }
        throw new IllegalArgumentException("view type should be one of DECORATION and DECORATION_TEXT");
    }

    public void a(AbstractC0071a<RoomDecoration> abstractC0071a, int i) {
        abstractC0071a.a(this.a.get(i));
    }

    public int getItemCount() {
        return this.a.size();
    }

    public int getItemViewType(int i) {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RoomDecorationListAdapter.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class AbstractC0071a<T> extends RecyclerView.ViewHolder {
        public abstract void a(T t);

        AbstractC0071a(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RoomDecorationListAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class c extends AbstractC0071a<RoomDecoration> {
        ImageView a;
        View.OnClickListener b;

        @Override // com.bytedance.android.livesdk.chatroom.ui.decoration.a_.AbstractC0071a
        public /* synthetic */ void a(RoomDecoration roomDecoration) {
            a2((RoomDecoration) ZeusTransformUtils.preCheckCast(roomDecoration, RoomDecoration.class, "com.byted.broadcast.lite"));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(View view, View.OnClickListener onClickListener) {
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
                TTLiveSDKContext.getHostService().k().loadFirstAvailableImageBitmap(roomDecoration.getImage(), new IHostFrescoHelper.GetBitmapCallBack() { // from class: com.bytedance.android.livesdk.chatroom.ui.b.a.c.1
                    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                    public void fail(IHostFrescoHelper.BitmapDataSource bitmapDataSource) {
                    }

                    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                    public void onNewResultImpl(Bitmap bitmap) {
                        if (bitmap == null) {
                            return;
                        }
                        c.this.a.setImageBitmap(bitmap.copy(Bitmap.Config.ARGB_8888, false));
                        c.this.itemView.setOnClickListener(c.this.b);
                    }
                });
            }
            this.a.setBackgroundResource((roomDecoration.getId() > AnchorStickerWrapperWidget.j() ? 1 : (roomDecoration.getId() == AnchorStickerWrapperWidget.j() ? 0 : -1)) == 0 ? ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_solid_grey_corner4, "drawable", "ttlive_bg_solid_grey_corner4") : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RoomDecorationListAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class b extends AbstractC0071a<RoomDecoration> {
        ImageView a;
        View.OnClickListener b;

        @Override // com.bytedance.android.livesdk.chatroom.ui.decoration.a_.AbstractC0071a
        public /* synthetic */ void a(RoomDecoration roomDecoration) {
            a2((RoomDecoration) ZeusTransformUtils.preCheckCast(roomDecoration, RoomDecoration.class, "com.byted.broadcast.lite"));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(View view, View.OnClickListener onClickListener) {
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
                TTLiveSDKContext.getHostService().k().loadFirstAvailableImageBitmap(roomDecoration.getImage(), new IHostFrescoHelper.GetBitmapCallBack() { // from class: com.bytedance.android.livesdk.chatroom.ui.b.a.b.1
                    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                    public void fail(IHostFrescoHelper.BitmapDataSource bitmapDataSource) {
                    }

                    @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
                    public void onNewResultImpl(Bitmap bitmap) {
                        if (bitmap == null) {
                            return;
                        }
                        b.this.a.setImageBitmap(bitmap.copy(Bitmap.Config.ARGB_8888, false));
                        b.this.itemView.setOnClickListener(b.this.b);
                    }
                });
            }
            this.a.setBackgroundResource((roomDecoration.getId() > AnchorStickerWrapperWidget.i() ? 1 : (roomDecoration.getId() == AnchorStickerWrapperWidget.i() ? 0 : -1)) == 0 ? ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_solid_grey_corner4, "drawable", "ttlive_bg_solid_grey_corner4") : 0);
        }
    }
}
