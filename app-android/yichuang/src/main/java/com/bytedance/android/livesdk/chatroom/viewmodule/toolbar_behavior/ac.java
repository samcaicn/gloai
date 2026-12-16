package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ao;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.j;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.g;
import com.bytedance.android.livesdkapi.model.RecreationItem;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.a;
import com.ss.ugc.live.b.a.c.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: ToolbarRecreationItemBehavior.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class ac implements n.b {
    protected View a;
    protected View b;
    protected View c;
    protected TextView d;
    protected a e;
    protected d f;
    protected RecreationItem g;
    private boolean h;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    public abstract void b();

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    public abstract void c();

    public ac(RecreationItem recreationItem) {
        this.g = recreationItem;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, a aVar) {
        this.h = true;
        this.a = view;
        this.e = aVar;
        this.f = (d) ZeusTransformUtils.preCheckCast(aVar.b("data_message_manager", (Object) null), d.class, "com.byted.broadcast.lite");
        a();
        b();
    }

    public void a() {
        this.b = this.a.findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon"));
        this.c = this.a.findViewById(ZeusTransformUtils.mapRes(R.id.red_dot, "id", "red_dot"));
        this.d = (TextView) ZeusTransformUtils.preCheckCast(this.a.findViewById(ZeusTransformUtils.mapRes(R.id.name, "id", "name")), TextView.class, "com.byted.broadcast.lite");
        if (!TextUtils.isEmpty(this.g.getDescription())) {
            this.d.setText(this.g.getDescription());
        }
        if (TextUtils.isEmpty(this.g.getIconUrl()) || TextUtils.isEmpty(this.g.getSchemaUrl())) {
            com.bytedance.android.live.core.b.a.e("ToolbarRecreationItemBehavior", "item icon url or schema url is null!");
            UIUtils.setViewVisibility(this.a, 8);
        }
        d();
    }

    public void d() {
        long redDotId = this.g.getRedDotId();
        if (redDotId != 0) {
            String str = (String) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(b.bX.getValue(), Map.class, "com.byted.broadcast.lite")).get(String.valueOf(this.g.getId())), String.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty(str) || !TextUtils.equals(String.valueOf(redDotId), String.valueOf(str))) {
                a(true);
            }
        }
    }

    public void a(final String str) {
        if (this.b == null) {
            return;
        }
        x.a(str, 0, 0, new z.b() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.ac.1
            public void a(Bitmap bitmap) {
                ac.this.b.setBackgroundDrawable(new BitmapDrawable(bitmap));
            }

            public void a(Exception exc) {
                com.bytedance.android.live.core.b.a.e("ToolbarRecreationItemBehavior", "item icon load failed, url=" + String.valueOf(str));
            }
        });
    }

    public void a(final ImageModel imageModel) {
        ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).loadFirstAvailableImageBitmap(imageModel, new IHostFrescoHelper.GetBitmapCallBack() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.ac.2
            @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
            public void onNewResultImpl(Bitmap bitmap) {
                ac.this.b.setBackgroundDrawable(new BitmapDrawable(bitmap));
            }

            @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
            public void fail(IHostFrescoHelper.BitmapDataSource bitmapDataSource) {
                StringBuilder sb = new StringBuilder();
                sb.append("item icon load failed, model=");
                ImageModel imageModel2 = imageModel;
                sb.append(imageModel2 == null ? "null" : imageModel2.toString());
                com.bytedance.android.live.core.b.a.e("ToolbarRecreationItemBehavior", sb.toString());
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        e();
        if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            b(this.g.getSchemaUrl());
            c();
        } else {
            ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_login_dialog_2_1_live_comment, "string", "ttlive_login_dialog_2_1_live_comment"))).setSource("turntable").setFromType(0).build()).subscribe(new g());
        }
        if (ao.b()) {
            return;
        }
        al.a().a(ToolbarButton.RECREATION_CENTER, new j(false));
    }

    public void b(String str) {
        ((com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite")).handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Uri.parse(new UrlBuilder(str).build()));
    }

    public void e() {
        if (this.g.getRedDotId() != 0) {
            Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(b.bX.getValue(), Map.class, "com.byted.broadcast.lite");
            map.put(String.valueOf(this.g.getId()), String.valueOf(this.g.getRedDotId()));
            b.bX.setValue(map);
        }
        a(false);
    }

    public void a(boolean z) {
        UIUtils.setViewVisibility(this.c, z ? 0 : 8);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, a aVar) {
        this.h = false;
    }

    public boolean f() {
        return this.h;
    }
}
