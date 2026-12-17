package com.bytedance.android.livesdk.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.utils.u;
import com.bytedance.android.livesdk.utils.w;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveCoverOptView extends FrameLayout {
    private HSImageView a;
    private HSImageView b;
    private HSImageView c;
    private TextView d;
    private HSImageView e;
    private ViewGroup f;
    private TextView g;
    private TextView h;
    private ViewGroup i;
    private TextView j;
    private View k;
    private int l;
    private boolean m;
    private boolean n;
    private Runnable o;

    public int getStyle() {
        return this.l;
    }

    public LiveCoverOptView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
    }

    public LiveCoverOptView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        this.l = 0;
        this.n = true;
        this.o = new Runnable() { // from class: com.bytedance.android.livesdk.widget.-$$Lambda$LiveCoverOptView$mlopwIsogscJHcMXPrN6LvK04rA
            @Override // java.lang.Runnable
            public final void run() {
                LiveCoverOptView.this.b();
            }
        };
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        if (this.m) {
            ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.k.getLayoutParams(), RelativeLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).height = getMeasuredWidth() / 2;
        }
    }

    private void a() {
        inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ZeusTransformUtils.mapRes(R.layout.ttlive_item_cover_style_opt, "layout", "ttlive_item_cover_style_opt"), this);
        this.a = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_operation_label, "id", "live_operation_label")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_content_label_left, "id", "live_content_label_left")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_content_label_right, "id", "live_content_label_right")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_nickname, "id", "live_nickname")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_avatar, "id", "live_avatar")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_avatar_container, "id", "live_avatar_container")), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.g = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_locate, "id", "live_locate")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.h = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_audience_count, "id", "live_audience_count")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.i = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_cover_opt_container, "id", "live_cover_opt_container")), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.j = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.live_title, "id", "live_title")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.k = findViewById(ZeusTransformUtils.mapRes(R.id.cover_mask, "id", "cover_mask"));
    }

    public void a(Room room, boolean z, boolean z2, boolean z3) {
        a(room);
        this.n = z;
        if (!z3 && this.b.getVisibility() == 0) {
            this.b.setVisibility(8);
        }
        if (z2 || this.a.getVisibility() != 0) {
            return;
        }
        this.a.setVisibility(8);
    }

    public void a(Room room) {
        boolean z = false;
        UIUtils.setViewVisibility(this.i, 0);
        if (room.operationLabel != null) {
            UIUtils.setViewVisibility(this.a, 0);
            x.a(room.operationLabel).a(new z.a() { // from class: com.bytedance.android.livesdk.widget.LiveCoverOptView.1
                public void a(ImageModel imageModel) {
                }

                public void a(ImageModel imageModel, Exception exc) {
                }

                public void a(ImageModel imageModel, int i, int i2, boolean z2) {
                    ViewGroup.LayoutParams layoutParams = LiveCoverOptView.this.a.getLayoutParams();
                    layoutParams.width = (int) (layoutParams.height * (i / i2));
                    LiveCoverOptView.this.a.setLayoutParams(layoutParams);
                }
            }).a(this.a);
        } else {
            UIUtils.setViewVisibility(this.a, 8);
        }
        User owner = room.getOwner();
        String title = room.getTitle();
        this.l = 1;
        UIUtils.setViewVisibility(this.b, 0);
        UIUtils.setViewVisibility(this.c, 8);
        UIUtils.setViewVisibility(this.f, 0);
        UIUtils.setViewVisibility(this.g, 8);
        if (owner != null) {
            com.bytedance.android.livesdk.chatroom.utils.l.b(this.e, owner.getAvatarThumbByRoomAuth(room.mRoomAuthStatus));
            this.d.setText(owner.getRealNickNameByRoomAuth(room.mRoomAuthStatus));
        } else {
            UIUtils.setViewVisibility(this.f, 8);
        }
        if (room.contentLabel != null) {
            x.a(room.contentLabel).a(new z.a() { // from class: com.bytedance.android.livesdk.widget.LiveCoverOptView.2
                public void a(ImageModel imageModel) {
                }

                public void a(ImageModel imageModel, Exception exc) {
                }

                public void a(ImageModel imageModel, int i, int i2, boolean z2) {
                    ViewGroup.LayoutParams layoutParams = LiveCoverOptView.this.b.getLayoutParams();
                    layoutParams.width = (int) (layoutParams.height * (i / i2));
                    LiveCoverOptView.this.b.setLayoutParams(layoutParams);
                }
            }).a(this.b);
        } else {
            UIUtils.setViewVisibility(this.b, 8);
        }
        if (TextUtils.isEmpty(title)) {
            title = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getString(ZeusTransformUtils.mapRes(R.string.ttlive_live_default_title, "string", "ttlive_live_default_title"));
        }
        String str = room.contentTag;
        if (!TextUtils.isEmpty(str)) {
            this.j.setText(w.a("%s#%s", title, str));
        } else {
            this.j.setText(title);
        }
        String a = u.a(room);
        RoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
        if (roomAuthStatus != null && roomAuthStatus.countType == 1) {
            z = true;
        }
        if (z) {
            a = u.b(room);
        }
        this.h.setText(a);
        post(this.o);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.o);
        this.o = null;
        this.m = false;
    }
}
