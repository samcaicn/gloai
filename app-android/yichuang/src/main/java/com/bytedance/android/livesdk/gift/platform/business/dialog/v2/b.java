package com.bytedance.android.livesdk.gift.platform.business.dialog.v2;

import android.text.TextUtils;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.g;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: GiftListDiffUtilCallbackV2.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends DiffUtil.Callback {
    private final List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> a;
    private final List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> b;

    public b(List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> list, List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> list2) {
        List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        this.a = list3;
        this.b = list4;
    }

    public int getOldListSize() {
        return this.a.size();
    }

    public int getNewListSize() {
        return this.b.size();
    }

    public boolean areItemsTheSame(int i, int i2) {
        return this.a.size() > i && this.b.size() > i2 && ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(this.a.get(i), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite")).s() == ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(this.b.get(i2), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite")).s();
    }

    public boolean areContentsTheSame(int i, int i2) {
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(this.a.get(i), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2 = (com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(this.b.get(i2), com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar, i.class) && ZeusTransformUtils.instanceOf(bVar2, i.class)) {
            return false;
        }
        if (ZeusTransformUtils.instanceOf(bVar, g.class) && ZeusTransformUtils.instanceOf(bVar2, g.class)) {
            if (((Prop) ZeusTransformUtils.preCheckCast(((g) ZeusTransformUtils.preCheckCast(bVar, g.class, "com.byted.broadcast.lite")).y(), Prop.class, "com.byted.broadcast.lite")).count != ((Prop) ZeusTransformUtils.preCheckCast(((g) ZeusTransformUtils.preCheckCast(bVar2, g.class, "com.byted.broadcast.lite")).y(), Prop.class, "com.byted.broadcast.lite")).count) {
                return false;
            }
        } else if (ZeusTransformUtils.instanceOf(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class) && ZeusTransformUtils.instanceOf(bVar2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class) && ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).a() != ((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a) ZeusTransformUtils.preCheckCast(bVar2, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class, "com.byted.broadcast.lite")).a()) {
            return false;
        }
        return a(bVar, bVar2);
    }

    private boolean a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar2) {
        return bVar.w() && bVar2.w() && TextUtils.equals(bVar.m(), bVar2.m()) && TextUtils.equals(bVar.o(), bVar2.o()) && bVar.u() == bVar2.u() && a(bVar.r(), bVar2.r()) && a(bVar.q(), bVar2.q());
    }

    private boolean a(ImageModel imageModel, ImageModel imageModel2) {
        if (imageModel == imageModel2) {
            return true;
        }
        return (imageModel == null || imageModel2 == null || !imageModel.getUri().equals(imageModel2.getUri())) ? false : true;
    }
}
