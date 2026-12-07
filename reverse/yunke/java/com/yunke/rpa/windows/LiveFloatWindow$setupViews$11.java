package com.yunke.rpa.windows;
final class LiveFloatWindow$setupViews$11 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic android.content.Context $context;

    public LiveFloatWindow$setupViews$11(android.content.Context p1)
    {
        this.$context = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "it");
        com.android.lib.base.utils.l v4_2 = com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.a;
        String v0_2 = com.yunke.rpa.windows.t.a[((com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState) v4_2.b().getValue()).ordinal()];
        if (v0_2 == 1) {
            com.android.lib.base.utils.l.a.d(this.$context, "当前没有可控制的剧本口播");
            return;
        } else {
            if (v0_2 == 2) {
                if (!v4_2.e()) {
                    com.android.lib.base.utils.l.a.d(this.$context, "当前没有可控制的剧本口播");
                }
            } else {
                if (v0_2 == 3) {
                    com.android.lib.base.utils.l.a.d(this.$context, "当前句播完后会暂停");
                    return;
                } else {
                    if (v0_2 == 4) {
                        if (!v4_2.f()) {
                            com.android.lib.base.utils.l.a.d(this.$context, "恢复失败，请稍后重试");
                            return;
                        }
                    } else {
                        if (v0_2 == 5) {
                            com.android.lib.base.utils.l.a.d(this.$context, "正在恢复口播，请稍候");
                            return;
                        }
                    }
                }
            }
            return;
        }
    }
}
