package com.bytedance.android.livesdk.dislike.layout;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.dislike.IMContactItem;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IMContactLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B#\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/dislike/layout/IMContactLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mDescLayout", "Lcom/bytedance/android/livesdk/dislike/layout/IMContactDescItemLayout;", "mOptionAction", "Lcom/bytedance/android/livesdk/dislike/action/OptionAction;", "update", "", "item", "Lcom/bytedance/android/livesdk/dislike/IMContactItem;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.dislike.layout.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class IMContactLayout extends FrameLayout {
    private IMContactDescItemLayout a;
    private OptionAction b;

    public IMContactLayout(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_item_mask_layer_im_contact, "layout", "ttlive_item_mask_layer_im_contact"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.desc_layout, "id", "desc_layout"));
        l.b(findViewById, "findViewById(R.id.desc_layout)");
        this.a = (IMContactDescItemLayout) ZeusTransformUtils.preCheckCast(findViewById, IMContactDescItemLayout.class, "com.byted.broadcast.lite");
        setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.dislike.layout.a.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OptionAction optionAction = IMContactLayout.this.b;
                if (optionAction != null) {
                    l.b(view, "it");
                    optionAction.b(view);
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    public final void update(IMContactItem iMContactItem) {
        l.d(iMContactItem, "item");
        this.b = (OptionAction) ZeusTransformUtils.preCheckCast(iMContactItem.getB(), OptionAction.class, "com.byted.broadcast.lite");
        this.a.update(iMContactItem.getA());
    }
}
