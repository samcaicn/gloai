package android.view;

import android.graphics.RenderNode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusViewCompat {
    public static CharSequence getAccessibilityClassName(View view) {
        return view.getAccessibilityClassName();
    }

    public static RenderNode addRenderNode(View view) {
        RenderNode renderNode = RenderNode.create(view.getClass().getName(), new ViewAnimationHostBridge(view));
        view.getViewWrapper().getViewExt().addRenderNode(renderNode);
        return renderNode;
    }

    public static void removeRenderNode(View view, RenderNode renderNode) {
        if (renderNode != null) {
            renderNode.discardDisplayList();
            renderNode.forceEndAnimators();
            view.getViewWrapper().getViewExt().removeRenderNode(renderNode);
        }
    }
}
