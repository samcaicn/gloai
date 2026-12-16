package com.bytedance.android.live.liveinteract.multianchor.pk;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.plantform.base.IMultiAnchorService;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class MultiAnchorLinkInfoTopSelectSubView extends FrameLayout {
    private VHeadView a;
    private TextView b;
    private TextView c;
    private ImageView d;
    private VHeadView e;
    private TextView f;
    private RadioButton g;
    private IMultiAnchorService h;
    private Room i;
    private com.bytedance.ies.sdk.widgets.a j;
    private boolean k;
    private a l;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(MultiAnchorLinkInfoTopSelectSubView multiAnchorLinkInfoTopSelectSubView, boolean z);
    }

    public MultiAnchorLinkInfoTopSelectSubView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.h = IMultiAnchorService.f.a();
        this.i = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        b();
    }

    private void b() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_multi_anchor_link_info_top_select_sub, "layout", "ttlive_view_multi_anchor_link_info_top_select_sub"), this, true, "com.byted.broadcast.lite");
        this.a = (VHeadView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), VHeadView.class, "com.byted.broadcast.lite");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_status, "id", "tv_status")), TextView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_label, "id", "anchor_label")), TextView.class, "com.byted.broadcast.lite");
        this.d = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_living, "id", "iv_living")), ImageView.class, "com.byted.broadcast.lite");
        this.e = (VHeadView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.iv_gender, "id", "iv_gender")), VHeadView.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_nickname, "id", "tv_nickname")), TextView.class, "com.byted.broadcast.lite");
        this.g = (RadioButton) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.check_pk, "id", "check_pk")), RadioButton.class, "com.byted.broadcast.lite");
        setSelected(true);
    }

    public void a(com.bytedance.android.live.liveinteract.multianchor.g.e eVar, com.bytedance.ies.sdk.widgets.a aVar) {
        int i;
        String str;
        this.j = aVar;
        this.k = eVar.d == 1;
        this.d.setVisibility(0);
        l.b(this.a, eVar.a().getAvatarThumb(), this.a.getWidth(), this.a.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_multi_anchor_link_placeholder, "drawable", "ttlive_ic_multi_anchor_link_placeholder"));
        if (eVar.a().getGender() == 1) {
            this.e.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_male_icon, "drawable", "ttlive_gender_male_icon"));
            this.e.setVisibility(0);
        } else if (eVar.a().getGender() == 2) {
            this.e.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_gender_female_icon, "drawable", "ttlive_gender_female_icon"));
            this.e.setVisibility(0);
        } else {
            this.e.setVisibility(8);
        }
        this.f.setText(eVar.a().getNickName());
        this.f.setVisibility(0);
        if (this.k) {
            this.b.setVisibility(0);
            TextView textView = this.b;
            if (eVar.j == 4) {
                i = R.string.ttlive_anchor_link_window_applying;
                str = "ttlive_anchor_link_window_applying";
            } else {
                i = R.string.ttlive_anchor_link_window_inviting;
                str = "ttlive_anchor_link_window_inviting";
            }
            textView.setText(ZeusTransformUtils.mapRes(i, "string", str));
            this.c.setVisibility(8);
            this.g.setVisibility(8);
        } else {
            this.b.setVisibility(8);
            this.b.setText("");
            this.g.setVisibility(0);
        }
        setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.multianchor.pk.-$$Lambda$MultiAnchorLinkInfoTopSelectSubView$y8C0Cx5Anj94EPTyJ24KL971PJk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiAnchorLinkInfoTopSelectSubView.this.a(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        setSelected(!isSelected());
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        if (this.k) {
            return;
        }
        super.setSelected(z);
        boolean isSelected = isSelected();
        this.c.setVisibility(isSelected ? 4 : 0);
        a aVar = this.l;
        if (aVar != null) {
            aVar.a(this, isSelected);
        }
    }

    public boolean a() {
        return this.k;
    }

    public void setOnSelectedListener(a aVar) {
        this.l = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }
}
