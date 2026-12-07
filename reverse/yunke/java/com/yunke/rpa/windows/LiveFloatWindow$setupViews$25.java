package com.yunke.rpa.windows;
final class LiveFloatWindow$setupViews$25 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.live.databinding.FloatWindowBinding $binding;
    final synthetic android.content.Context $context;

    public LiveFloatWindow$setupViews$25(android.content.Context p1, com.yunke.live.databinding.FloatWindowBinding p2)
    {
        this.$context = p1;
        this.$binding = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p12)
    {
        String v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "it");
        kotlinx.coroutines.m0 v12_1 = com.yunke.live.YKLiveService.Companion;
        String v0_6 = v12_1.getInstance().getLivingInfo();
        if (v0_6 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_6.getHumanRoomId();
        }
        if ((v0_1 != null) && (v0_1.length() != 0)) {
            String v0_4 = v12_1.getInstance().getLivingInfo();
            if (v0_4 != null) {
                String v2 = v0_4.getHumanRoomId();
                if (v2 != null) {
                    com.yunke.api.live.model.LiveInfo v4 = v12_1.getInstance().getLivingInfo();
                    if (v4 != null) {
                        kotlinx.coroutines.m0 v12_5 = this.$binding.etInputDanmu.getText();
                        if ((v12_5 != null) && (v12_5.length() != 0)) {
                            String v3 = kotlin.text.StringsKt__StringsKt.T0(this.$binding.etInputDanmu.getText().toString()).toString();
                            if (v3.length() != 0) {
                                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.windows.LiveFloatWindow$setupViews$25$1(v2, v3, v4, this.$binding, this.$context, 0), 3, 0);
                                return;
                            }
                        } else {
                            com.android.lib.base.utils.l.a.d(this.$context, "请输入弹幕内容");
                        }
                    }
                }
            }
            return;
        } else {
            com.android.lib.base.utils.l.a.d(this.$context, "当前未获取到房间号，无法发送弹幕");
            return;
        }
    }
}
