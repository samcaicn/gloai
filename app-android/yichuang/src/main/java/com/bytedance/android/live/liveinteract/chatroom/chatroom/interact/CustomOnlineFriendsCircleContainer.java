package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.n.l;
import com.bytedance.android.livesdk.utils.bs;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CustomOnlineFriendsCircleContainer extends RelativeLayout {

    /* renamed from: a, reason: collision with root package name */
    private int f4836a;

    /* renamed from: b, reason: collision with root package name */
    private int f4837b;

    /* renamed from: c, reason: collision with root package name */
    private int f4838c;
    private int d;

    public CustomOnlineFriendsCircleContainer(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    public CustomOnlineFriendsCircleContainer(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        a();
    }

    private void a() {
        this.f4837b = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 18.0f);
        this.f4836a = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4.0f);
        this.f4838c = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 12.0f);
        this.d = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 3.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [com.bytedance.android.live.core.widget.HSImageView, android.view.View] */
    public boolean a(List<com.bytedance.android.live.liveinteract.chatroom.chatroom.f.a> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        removeAllViews();
        int size = list2.size();
        if (size >= 3) {
            size = 3;
        }
        int i = 0;
        int i2 = 0;
        boolean z = false;
        while (i2 < size) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.f.a aVar = (com.bytedance.android.live.liveinteract.chatroom.chatroom.f.a) ZeusTransformUtils.preCheckCast(list2.get(i2), com.bytedance.android.live.liveinteract.chatroom.chatroom.f.a.class, "com.byted.broadcast.lite");
            RelativeLayout relativeLayout = new RelativeLayout((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            int i3 = this.f4837b;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i3, i3);
            layoutParams.leftMargin = (this.f4838c * i2) + i;
            addView(relativeLayout, layoutParams);
            SimpleDraweeView hSImageView = new HSImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            int i4 = this.f4837b;
            relativeLayout.addView((View) hSImageView, (ViewGroup.LayoutParams) new RelativeLayout.LayoutParams(i4, i4));
            l.a(hSImageView, aVar.f4769a.getAvatarThumb(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_withdraw_default_avatar, "drawable", "ttlive_ic_withdraw_default_avatar"), ContextCompat.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.color.white, "color", "white")), bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1.0f), (z.a) null);
            if (aVar.f4770b) {
                ?? hSImageView2 = new HSImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                int i5 = this.f4836a;
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i5, i5);
                layoutParams2.addRule(12);
                layoutParams2.addRule(11);
                layoutParams2.rightMargin = this.d;
                hSImageView2.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_online_friends_thumb, "drawable", "ttlive_bg_online_friends_thumb"));
                relativeLayout.addView((View) hSImageView2, layoutParams2);
                z = true;
            }
            i2++;
            i = 0;
        }
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            getChildAt(childCount).bringToFront();
        }
        return z;
    }
}
