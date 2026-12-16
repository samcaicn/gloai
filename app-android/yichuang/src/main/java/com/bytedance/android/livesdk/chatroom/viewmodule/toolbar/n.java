package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Maybe;

/* compiled from: IToolbarManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface n {

    /* compiled from: IToolbarManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a extends b {
        Maybe<String> a();

        Maybe<Drawable> b();
    }

    /* compiled from: IToolbarManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b extends View.OnClickListener {

        /* compiled from: IToolbarManager.java */
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n$b$-CC, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public final /* synthetic */ class CC {
            public static void $default$a(b bVar, View view, com.bytedance.ies.sdk.widgets.a aVar) {
            }

            public static void $default$a(b bVar, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
            }

            public static void $default$a(b bVar, NewToolbarModel newToolbarModel) {
            }

            public static void $default$b(b bVar, View view, com.bytedance.ies.sdk.widgets.a aVar) {
            }

            public static void $default$b(b bVar, boolean z) {
            }
        }

        void a(View view, com.bytedance.ies.sdk.widgets.a aVar);

        void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar);

        void a(NewToolbarModel newToolbarModel);

        void b(View view, com.bytedance.ies.sdk.widgets.a aVar);

        void b(boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface c extends b {
    }

    @Deprecated
    void a(ToolbarButton toolbarButton, int i);

    void a(ToolbarButton toolbarButton, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar);

    @Deprecated
    void a(ToolbarButton toolbarButton, b bVar);

    void a(ExtendedToolbarButton extendedToolbarButton);

    @Deprecated
    void a(ExtendedToolbarButton extendedToolbarButton, int i);

    void a(ExtendedToolbarButton extendedToolbarButton, b bVar);

    boolean a(ToolbarButton toolbarButton);

    @Deprecated
    void b(ToolbarButton toolbarButton, b bVar);

    void b(ExtendedToolbarButton extendedToolbarButton);

    /* compiled from: IToolbarManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class d {
        final ExtendedToolbarButton a;
        final b b;
        final boolean c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public d(ExtendedToolbarButton extendedToolbarButton, b bVar, boolean z) {
            b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
            this.a = extendedToolbarButton;
            this.b = bVar2;
            this.c = z;
        }
    }

    /* compiled from: IToolbarManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class e {
        final ExtendedToolbarButton a;
        final boolean b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public e(ExtendedToolbarButton extendedToolbarButton, boolean z) {
            this.a = extendedToolbarButton;
            this.b = z;
        }
    }
}
