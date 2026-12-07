package com.yunke.auxiliary.window;
public final class AuxiliaryNotSupportedWindow extends com.yunke.auxiliary.window.BaseWindow {

    public static synthetic kotlin.Unit $r8$lambda$mv8Zb98saTelP4az2-TWu_-4Mtg()
    {
        return com.yunke.auxiliary.window.AuxiliaryNotSupportedWindow.setListener$lambda$0();
    }

    public AuxiliaryNotSupportedWindow(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    private static final kotlin.Unit setListener$lambda$0()
    {
        com.yunke.auxiliary.util.WindowManage.showFloat(com.yunke.auxiliary.AuxiliaryUtil.getContext());
        return kotlin.Unit.INSTANCE;
    }

    public void initData()
    {
        this.setWindow(com.yunke.auxiliary.util.WindowManage.fullScreen());
        return;
    }

    public void onDismiss()
    {
        com.yunke.auxiliary.util.LogUtil.i(this.getTAG(), "onDismiss");
        return;
    }

    public void onShow()
    {
        com.yunke.auxiliary.util.LogUtil.i(this.getTAG(), "onShow");
        return;
    }

    public void setListener()
    {
        android.view.View v0_2;
        android.view.View v0_1 = ((com.yunke.auxiliary.databinding.WindowAuxiliaryNotSupportedBinding) this.getMViewBinding());
        if (v0_1 == null) {
            v0_2 = 0;
        } else {
            v0_2 = v0_1.tvBackTitle;
        }
        com.yunke.auxiliary.util.ViewClick.setOnTouchListener(((android.view.View) v0_2), new com.yunke.auxiliary.window.AuxiliaryNotSupportedWindow$$ExternalSyntheticLambda0());
        return;
    }
}
