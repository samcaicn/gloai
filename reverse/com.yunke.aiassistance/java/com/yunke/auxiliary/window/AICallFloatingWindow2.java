package com.yunke.auxiliary.window;
public class AICallFloatingWindow2 extends com.yunke.auxiliary.window.BaseWindow {
    private float initialTouchX;
    private float initialTouchY;
    private int initialX;
    private int initialY;
    private boolean isCollapsed;
    private boolean isDragging;
    private boolean justFinishedDragging;
    private final com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver mCompObserver;

    static bridge synthetic float -$$Nest$fgetinitialTouchX(com.yunke.auxiliary.window.AICallFloatingWindow2 p0)
    {
        return p0.initialTouchX;
    }

    static bridge synthetic float -$$Nest$fgetinitialTouchY(com.yunke.auxiliary.window.AICallFloatingWindow2 p0)
    {
        return p0.initialTouchY;
    }

    static bridge synthetic int -$$Nest$fgetinitialX(com.yunke.auxiliary.window.AICallFloatingWindow2 p0)
    {
        return p0.initialX;
    }

    static bridge synthetic int -$$Nest$fgetinitialY(com.yunke.auxiliary.window.AICallFloatingWindow2 p0)
    {
        return p0.initialY;
    }

    static bridge synthetic boolean -$$Nest$fgetisCollapsed(com.yunke.auxiliary.window.AICallFloatingWindow2 p0)
    {
        return p0.isCollapsed;
    }

    static bridge synthetic boolean -$$Nest$fgetisDragging(com.yunke.auxiliary.window.AICallFloatingWindow2 p0)
    {
        return p0.isDragging;
    }

    static bridge synthetic com.yunke.enterprise.service.common.usage.YkUsageObserver$CompObserver -$$Nest$fgetmCompObserver(com.yunke.auxiliary.window.AICallFloatingWindow2 p0)
    {
        return p0.mCompObserver;
    }

    static bridge synthetic void -$$Nest$fputinitialTouchX(com.yunke.auxiliary.window.AICallFloatingWindow2 p0, float p1)
    {
        p0.initialTouchX = p1;
        return;
    }

    static bridge synthetic void -$$Nest$fputinitialTouchY(com.yunke.auxiliary.window.AICallFloatingWindow2 p0, float p1)
    {
        p0.initialTouchY = p1;
        return;
    }

    static bridge synthetic void -$$Nest$fputinitialX(com.yunke.auxiliary.window.AICallFloatingWindow2 p0, int p1)
    {
        p0.initialX = p1;
        return;
    }

    static bridge synthetic void -$$Nest$fputinitialY(com.yunke.auxiliary.window.AICallFloatingWindow2 p0, int p1)
    {
        p0.initialY = p1;
        return;
    }

    static bridge synthetic void -$$Nest$fputisDragging(com.yunke.auxiliary.window.AICallFloatingWindow2 p0, boolean p1)
    {
        p0.isDragging = p1;
        return;
    }

    static bridge synthetic void -$$Nest$fputjustFinishedDragging(com.yunke.auxiliary.window.AICallFloatingWindow2 p0, boolean p1)
    {
        p0.justFinishedDragging = p1;
        return;
    }

    static bridge synthetic int -$$Nest$mclampY(com.yunke.auxiliary.window.AICallFloatingWindow2 p0, int p1)
    {
        return p0.clampY(p1);
    }

    static bridge synthetic int -$$Nest$mgetRightEdgeX(com.yunke.auxiliary.window.AICallFloatingWindow2 p0)
    {
        return p0.getRightEdgeX();
    }

    static bridge synthetic void -$$Nest$mhandleTap(com.yunke.auxiliary.window.AICallFloatingWindow2 p0, float p1)
    {
        p0.handleTap(p1);
        return;
    }

    public AICallFloatingWindow2(android.content.Context p2)
    {
        super(p2);
        super.initialX = 0;
        super.initialY = 0;
        super.initialTouchX = 0;
        super.initialTouchY = 0;
        super.isDragging = 0;
        super.justFinishedDragging = 0;
        super.isCollapsed = 0;
        super.mCompObserver = new com.yunke.auxiliary.window.AICallFloatingWindow2$1(super);
        return;
    }

    private void applyPhoneSupportUi()
    {
        if ((this.getMViewBinding() != null) && (((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding()).ivIcon != null)) {
            int v0_1;
            if (!com.yunke.auxiliary.AuxiliaryUtil.isPhoneSupport()) {
                v0_1 = com.yunke.auxiliary.R$mipmap.ic_full_btn_no_supported;
            } else {
                v0_1 = com.yunke.auxiliary.R$mipmap.ic_full_btn;
            }
            ((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding()).ivIcon.setImageResource(v0_1);
        }
        return;
    }

    private int clampY(int p4)
    {
        int v1_2;
        int v0_3 = com.yunke.auxiliary.util.DisplayUtil.getHeight(this.getContext());
        if ((this.getMViewBinding() == null) || (((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding()).getRoot() == null)) {
            v1_2 = 0;
        } else {
            v1_2 = ((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding()).getRoot().getHeight();
        }
        return Math.min(Math.max(0, p4), Math.max(0, (v0_3 - v1_2)));
    }

    private int getRightEdgeX()
    {
        int v1_2;
        int v0_3 = com.yunke.auxiliary.util.DisplayUtil.getWidth(this.getContext());
        if ((this.getMViewBinding() == null) || (((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding()).getRoot() == null)) {
            v1_2 = 0;
        } else {
            v1_2 = ((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding()).getRoot().getWidth();
        }
        return Math.max(0, (v0_3 - v1_2));
    }

    private void handleTap(float p4)
    {
        if (!this.isCollapsed) {
            if (p4 > ((float) com.yunke.auxiliary.util.DisplayUtil.dip2px(this.getContext(), 1103101952))) {
                com.yunke.auxiliary.util.WindowManage.showAuxiliaryWindow(com.yunke.auxiliary.AuxiliaryUtil.getContext());
                return;
            } else {
                this.setCollapsed(1, 1);
                return;
            }
        } else {
            this.setCollapsed(0, 1);
            return;
        }
    }

    private void setCollapsed(boolean p5, boolean p6)
    {
        this.isCollapsed = p5;
        if (this.getMViewBinding() != null) {
            int v1 = 8;
            if (((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding()).ivIcon != null) {
                int v3;
                android.widget.ImageView v0_0 = this.getMViewBinding();
                if (p5 == 0) {
                    v3 = 0;
                } else {
                    v3 = 8;
                }
                ((com.yunke.auxiliary.databinding.WindowCallAiBinding) v0_0).ivIcon.setVisibility(v3);
            }
            if (((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding()).ivHalfIcon != null) {
                android.widget.ImageView v0_7 = this.getMViewBinding();
                if (p5 != 0) {
                    v1 = 0;
                }
                ((com.yunke.auxiliary.databinding.WindowCallAiBinding) v0_7).ivHalfIcon.setVisibility(v1);
            }
        }
        if ((p6) && (this.getLayoutParams() != null)) {
            this.snapToRightEdge(this.clampY(this.getLayoutParams().y));
        }
        return;
    }

    private void snapToRightEdge(int p3)
    {
        if ((this.getMViewBinding() != null) && (((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding()).getRoot() != null)) {
            ((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding()).getRoot().post(new com.yunke.auxiliary.window.AICallFloatingWindow2$3(this, p3));
            return;
        } else {
            this.updateWindowPosition(this.getRightEdgeX(), p3);
            return;
        }
    }

    public void initData()
    {
        this.setWindow(com.yunke.auxiliary.util.WindowManage.aiFloating(this.getContext()));
        com.yunke.enterprise.service.common.usage.YkUsageObservable.getInstance(this.getContext()).register(this.mCompObserver);
        this.applyPhoneSupportUi();
        this.setCollapsed(1, 0);
        return;
    }

    public void onDismiss()
    {
        com.yunke.enterprise.service.common.usage.YkUsageObservable.getInstance(this.getContext()).unregister(this.mCompObserver);
        return;
    }

    public void onShow()
    {
        this.setCollapsed(1, 1);
        this.applyPhoneSupportUi();
        return;
    }

    public void setListener()
    {
        if ((this.getMViewBinding() != null) && (((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding()).getRoot() != null)) {
            ((com.yunke.auxiliary.databinding.WindowCallAiBinding) this.getMViewBinding()).getRoot().setOnTouchListener(new com.yunke.auxiliary.window.AICallFloatingWindow2$2(this));
        }
        return;
    }
}
